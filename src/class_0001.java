import javax.microedition.media.Manager;
import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Player;
import java.util.Random;
import java.io.InputStream;

// 
// Decompiled by Procyon v0.6.0
// 

final class class_0001
{
    private static byte[] field_0036;
    private static InputStream field_0037;
    private static String field_0038;
    private static int field_0039;
    private static int[] field_0040;
    private static int field_0041;
    private static int[] field_0042;
    private static int field_0043;
    static int field_0044;
    static final String[] field_0045;
    static Random field_0046;
    static short[] field_0047;
    static boolean field_0048;
    static int field_0049;
    private static byte[][] field_0050;
    private static int[] field_0051;
    private static int[] field_0052;
    private static int[] field_0053;
    public static int[] field_0054;
    private static int[] field_0055;
    private static long[] field_0056;
    private static int[] field_0057;
    public static Player[] field_0058;
    static boolean field_0059;
    
    static boolean method_0024(final int i) throws Exception {
        final String string;
        if ((string = "/" + i) == class_0001.field_0038) {
            return true;
        }
        if (class_0001.field_0037 != null) {
            class_0001.field_0037.close();
        }
        class_0001.field_0038 = string;
        class_0001.field_0037 = class_0001.field_0038.getClass().getResourceAsStream(string);
        class_0001.field_0043 = 0;
        class_0001.field_0039 = method_0035();
        class_0001.field_0041 = 4;
        class_0001.field_0040 = new int[class_0001.field_0039 + 1];
        class_0001.field_0042 = new int[class_0001.field_0039];
        class_0001.field_0040[0] = 0;
        for (int j = 0; j < class_0001.field_0039; ++j) {
            class_0001.field_0040[j + 1] = method_0035();
            class_0001.field_0041 += 4;
            class_0001.field_0042[j] = class_0001.field_0040[j + 1] - class_0001.field_0040[j] - 1;
        }
        class_0001.field_0037.close();
        class_0001.field_0037 = class_0001.field_0038.getClass().getResourceAsStream(string);
        class_0001.field_0043 = 0;
        method_0026(class_0001.field_0041);
        System.gc();
        return true;
    }
    
    static void method_0025(final int n) throws Exception {
        int n2 = class_0001.field_0040[n] + class_0001.field_0041;
        if (class_0001.field_0043 == n2) {
            class_0001.field_0044 = method_0029();
            return;
        }
        if (class_0001.field_0043 > n2) {
            class_0001.field_0037 = class_0001.field_0038.getClass().getResourceAsStream(class_0001.field_0038);
            class_0001.field_0043 = 0;
        }
        else {
            n2 -= class_0001.field_0043;
        }
        method_0026(n2);
        class_0001.field_0044 = method_0029();
    }
    
    static void method_0026(int i) throws Exception {
        class_0001.field_0036 = new byte[256];
        while (i > 256) {
            class_0001.field_0037.read(class_0001.field_0036, 0, 256);
            class_0001.field_0043 += 256;
            i -= 256;
        }
        if (i > 0) {
            class_0001.field_0037.read(class_0001.field_0036, 0, i);
            class_0001.field_0043 += i;
        }
    }
    
    static int method_0027() {
        return class_0001.field_0039;
    }
    
    static void method_0028() throws Exception {
        if (class_0001.field_0038 != null) {
            if (class_0001.field_0037 != null) {
                class_0001.field_0037.close();
                class_0001.field_0037 = null;
            }
            class_0001.field_0043 = -1;
            class_0001.field_0038 = null;
            System.gc();
        }
    }
    
    static int method_0029() throws Exception {
        final int read;
        if ((read = class_0001.field_0037.read()) >= 0) {
            ++class_0001.field_0043;
        }
        return read;
    }
    
    static int method_0030(final byte[] b, final int off, final int len) throws Exception {
        final int read = class_0001.field_0037.read(b, off, len);
        class_0001.field_0043 += read;
        return read;
    }
    
    static byte[] method_0031(final int n) throws Exception {
        if (n < 0 || n >= class_0001.field_0039) {
            return null;
        }
        method_0025(n);
        final byte[] b = new byte[class_0001.field_0042[n]];
        class_0001.field_0043 += class_0001.field_0037.read(b);
        return b;
    }
    
    static int method_0032() throws Exception {
        return method_0029() & 0xFF;
    }
    
    static int method_0033() throws Exception {
        return method_0034();
    }
    
    private static int method_0034() throws Exception {
        return (method_0029() & 0xFF) | (method_0029() & 0xFF) << 8;
    }
    
    static int method_0035() throws Exception {
        return method_0036();
    }
    
    private static int method_0036() throws Exception {
        return (method_0029() & 0xFF) | (method_0029() & 0xFF) << 8 | ((method_0029() & 0xFF) << 16 | (method_0029() & 0xFF) << 24);
    }
    
    static Image method_0037(final int n) throws Exception {
        final byte[] method_0031 = method_0031(n);
        return Image.createImage(method_0031, 0, method_0031.length);
    }
    
    static void method_0038(final int n, final int n2) throws Exception {
        method_0024(n);
        if (n2 >= 0) {
            method_0025(n2);
            class_0001.field_0047 = new short[2048];
            for (int i = 0; i < 2048; ++i) {
                class_0001.field_0047[i] = (short)((method_0029() & 0xFF) | (method_0029() & 0xFF) << 8);
            }
        }
        method_0028();
    }
    
    static int method_0039(final int n, final int n2) {
        if (n2 != n) {
            int nextInt;
            if ((nextInt = class_0001.field_0046.nextInt()) < 0) {
                nextInt *= -1;
            }
            return n + nextInt % (n2 - n);
        }
        return n2;
    }
    
    static int method_0040(long n) {
        long n2 = 0L;
        long n3 = 32768L;
        long n4 = 15L;
        do {
            final long n5 = (n2 << 1) + n3 << (int)(n4--);
            if (n >= n5) {
                n2 += n3;
                n -= n5;
            }
        } while ((n3 >>= 1) > 0L);
        return (int)n2;
    }
    
    static int method_0041(final int n, final int n2, final int n3) {
        if (n <= n3 >> 1) {
            return n * n2 / (n3 >> 1);
        }
        return (n3 - n) * n2 / (n3 >> 1);
    }
    
    static void method_0042(final int n) throws Exception {
        class_0001.field_0058 = new Player[2];
        class_0001.field_0052 = new int[2];
        class_0001.field_0053 = new int[2];
        class_0001.field_0054 = new int[2];
        class_0001.field_0055 = new int[2];
        class_0001.field_0056 = new long[2];
        class_0001.field_0057 = new int[2];
        for (int i = 0; i < 2; ++i) {
            class_0001.field_0054[i] = 0;
            class_0001.field_0055[i] = 100;
            class_0001.field_0056[i] = 0L;
            class_0001.field_0057[i] = -1;
        }
        class_0001.field_0049 = n;
        class_0001.field_0050 = new byte[class_0001.field_0049][];
        class_0001.field_0051 = new int[class_0001.field_0049];
    }
    
    static void method_0043() throws Exception {
        method_0062();
        if (class_0001.field_0050 != null) {
            for (int i = 0; i < class_0001.field_0049; ++i) {
                class_0001.field_0050[i] = null;
            }
        }
        class_0001.field_0050 = null;
        class_0001.field_0051 = null;
        for (int j = 0; j < 2; ++j) {
            method_0060(j);
        }
        class_0001.field_0058 = null;
        class_0001.field_0052 = null;
        class_0001.field_0053 = null;
        class_0001.field_0054 = null;
        class_0001.field_0055 = null;
        class_0001.field_0056 = null;
        class_0001.field_0057 = null;
        System.gc();
    }
    
    static void method_0044(final int n) throws Exception {
        if (n < 0) {
            return;
        }
        class_0001.field_0050[n] = method_0031(n);
        class_0001.field_0051[n] = class_0001.field_0044;
    }
    
    static void method_0045(final int n) throws Exception {
        method_0051(n);
        if (n < 0) {
            return;
        }
        if (class_0001.field_0050[n] != null) {
            class_0001.field_0050[n] = null;
            class_0001.field_0051[n] = 0;
        }
    }
    
    static void method_0046(final int n, final int n2) throws Exception {
        method_0047(n, n2);
    }
    
    private static void method_0047(final int n, final int n2) throws Exception {
        class_0001.field_0058[n2] = Manager.createPlayer(new ByteArrayInputStream(class_0001.field_0050[n]), class_0001.field_0045[class_0001.field_0051[n]]);
        if (class_0001.field_0058[n2] == null) {
            return;
        }
        class_0001.field_0058[n2].realize();
        class_0001.field_0058[n2].prefetch();
        class_0001.field_0054[n2] = 1;
        class_0001.field_0052[n2] = n;
    }
    
    static void method_0048(final int n, final int n2, final int n3) throws Exception {
        method_0049(n, n2, n3);
    }
    
    private static void method_0049(final int n, final int n2, int loopCount) throws Exception {
        if (!class_0001.field_0048) {
            return;
        }
        if (class_0001.field_0052[n2] != n || class_0001.field_0054[n2] != 1 || class_0001.field_0059) {
            method_0061(n2);
            method_0047(n, n2);
            try {
                Thread.sleep(50L);
            }
            catch (final Throwable t) {}
        }
        class_0001.field_0059 = false;
        if (loopCount == 0) {
            loopCount = -1;
        }
        class_0001.field_0058[n2].setLoopCount(loopCount);
        class_0001.field_0058[n2].start();
        class_0001.field_0054[n2] = 2;
        class_0001.field_0057[n2] = loopCount;
    }
    
    static void method_0050(final int n) throws Exception {
        method_0052(n);
    }
    
    private static void method_0051(final int n) {
        for (int i = 0; i < 2; ++i) {
            if (class_0001.field_0052[i] == n) {
                try {
                    if (method_0059(n, i)) {
                        method_0052(i);
                    }
                    method_0061(i);
                }
                catch (final Throwable t) {}
            }
        }
    }
    
    private static void method_0052(final int n) throws Exception {
        if (class_0001.field_0058[n] == null) {
            return;
        }
        class_0001.field_0058[n].stop();
        try {
            Thread.sleep(150L);
        }
        catch (final Throwable t) {}
        class_0001.field_0054[n] = 1;
    }
    
    static void method_0053(final int n) throws Exception {
        method_0054(n);
    }
    
    private static void method_0054(final int n) throws Exception {
        if (class_0001.field_0058[n] == null) {
            return;
        }
        class_0001.field_0058[n].stop();
        try {
            Thread.sleep(100L);
        }
        catch (final Throwable t) {}
        class_0001.field_0054[n] = 3;
    }
    
    static boolean method_0055(final int n) {
        return class_0001.field_0054 != null && class_0001.field_0054[n] == 3;
    }
    
    static boolean method_0056(final int n, final int n2) {
        return class_0001.field_0054 != null && class_0001.field_0052[n2] == n;
    }
    
    static void method_0057(final int n) throws Exception {
        method_0058(n);
    }
    
    private static void method_0058(final int n) throws Exception {
        if (!class_0001.field_0048) {
            return;
        }
        if (class_0001.field_0058[n] == null) {
            return;
        }
        if (class_0001.field_0054[n] != 3 || class_0001.field_0059) {
            method_0052(n);
            method_0049(class_0001.field_0052[n], n, class_0001.field_0057[n]);
            return;
        }
        class_0001.field_0058[n].start();
        class_0001.field_0054[n] = 2;
    }
    
    private static boolean method_0059(final int n, final int n2) throws Exception {
        return n >= 0 && class_0001.field_0054[n2] == 2 && class_0001.field_0052[n2] == n && class_0001.field_0058[n2].getState() == 400;
    }
    
    static void method_0060(final int n) throws Exception {
        method_0061(n);
    }
    
    private static void method_0061(final int n) throws Exception {
        if (class_0001.field_0058 != null && class_0001.field_0058[n] != null) {
            class_0001.field_0058[n].stop();
            class_0001.field_0058[n].deallocate();
            class_0001.field_0058[n].close();
            try {
                Thread.sleep(150L);
            }
            catch (final Throwable t) {}
            class_0001.field_0058[n] = null;
            System.gc();
        }
        if (class_0001.field_0054 != null) {
            class_0001.field_0054[n] = 0;
        }
    }
    
    private static void method_0062() throws Exception {
        for (int i = 0; i < 2; ++i) {
            method_0050(i);
        }
    }
    
    static void method_0063(final int n, final int n2) {
        try {
            method_0061(n);
        }
        catch (final Throwable t) {}
        class_0001.field_0050[n] = class_0001.field_0050[n2];
        class_0001.field_0051[n] = class_0001.field_0051[n2];
        class_0001.field_0052[n] = class_0001.field_0052[n2];
        class_0001.field_0053[n] = class_0001.field_0053[n2];
        class_0001.field_0054[n] = class_0001.field_0054[n2];
        class_0001.field_0055[n] = class_0001.field_0055[n2];
        class_0001.field_0056[n] = class_0001.field_0056[n2];
        class_0001.field_0057[n] = class_0001.field_0057[n2];
        class_0001.field_0058[n] = class_0001.field_0058[n2];
    }
    
    static {
        field_0045 = new String[] { null, null, "audio/midi", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null };
        //final int[] array = { 27, 7, 2, 1, 4, 51, 61, 47, 54, 41, 49, 38, 31 };
        class_0001.field_0059 = false;
    }
}
