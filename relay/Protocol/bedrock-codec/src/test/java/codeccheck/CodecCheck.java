package codeccheck;

import java.io.File;
import java.lang.reflect.Field;

public class CodecCheck {
    public static void main(String[] args) throws Exception {
        File root = new File(args[0]);
        File[] dirs = root.listFiles(f -> f.isDirectory() && f.getName().matches("v\\d+"));
        java.util.Arrays.sort(dirs, (a, b) -> Integer.compare(
                Integer.parseInt(a.getName().substring(1)), Integer.parseInt(b.getName().substring(1))));
        int bad = 0;
        for (File d : dirs) {
            String v = d.getName();
            String cn = "org.cloudburstmc.protocol.bedrock.codec." + v + ".Bedrock_" + v;
            try {
                Class<?> c = Class.forName(cn);
                Field f = c.getField("CODEC");
                Object codec = f.get(null);
                System.out.println("OK   " + cn + " -> " + (codec != null));
            } catch (Throwable t) {
                bad++;
                System.out.println("FAIL " + cn);
                Throwable x = t;
                while (x != null) {
                    System.out.println("  caused by: " + x);
                    StackTraceElement[] st = x.getStackTrace();
                    for (int i = 0; i < Math.min(6, st.length); i++) System.out.println("      at " + st[i]);
                    x = x.getCause();
                }
            }
        }
        System.out.println("CODEC_CHECK_DONE failures=" + bad);
    }
}
