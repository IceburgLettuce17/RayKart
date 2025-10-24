import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

// 
// Decompiled by Procyon v0.6.0
// 

final class class_0000
{
    static int[] field_0000;
    static int[] field_0001;
    int field_0002;
    byte[] field_0003;
    byte[] field_0004;
    byte[] field_0005;
    short[] field_0006;
    byte[] field_0007;
    byte[] field_0008;
    byte[] field_0009;
    short[] field_0010;
    byte[] field_0011;
    int[][] field_0012;
    int field_0013;
    int field_0014;
    boolean field_0015;
    short field_0016;
    byte[] field_0017;
    short[] field_0018;
    Image[][] field_0019;
    Image[] field_0020;
    int[][] field_0021;
    int[][] field_0022;
    int[] field_0023;
    int[] field_0024;
    static int field_0025;
    static int field_0026;
    static int field_0027;
    static int[] field_0028;
    static int[] field_0029;
    static byte[] field_0030;
    static byte[] field_0031;
    byte[] field_0032;
    private int field_0033;
    static int field_0034;
    static int field_0035;
    
    class_0000() {
        this.field_0033 = 0;
    }
    
    final void method_0000(final byte[] array, int n) {
        try {
            ++n;
            ++n;
            ++n;
            ++n;
            ++n;
            ++n;
            this.field_0002 = (array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8);
            if (this.field_0002 > 0) {
                this.field_0003 = new byte[this.field_0002];
                this.field_0004 = new byte[this.field_0002];
                for (int i = 0; i < this.field_0002; ++i) {
                    this.field_0003[i] = array[n++];
                    if (this.field_0003[i] == -1) {
                        n += 6;
                    }
                    else {
                        this.field_0004[i] = array[n++];
                    }
                }
            }
            final int n2;
            if ((n2 = (array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8)) > 0) {
                System.arraycopy(array, n, this.field_0008 = new byte[n2 << 2], 0, this.field_0008.length);
                n += this.field_0008.length;
            }
            final int n3;
            if ((n3 = (array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8)) > 0) {
                this.field_0005 = new byte[n3];
                this.field_0006 = new short[n3];
                for (int j = 0; j < n3; ++j) {
                    this.field_0005[j] = array[n++];
                    ++n;
                    this.field_0006[j] = (short)((array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8));
                }
                final int n4 = n3 << 2;
                this.field_0007 = new byte[n4];
                for (int k = 0; k < n4; ++k) {
                    this.field_0007[k] = array[n++];
                }
            }
            final int n5;
            if ((n5 = (array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8)) > 0) {
                System.arraycopy(array, n, this.field_0011 = new byte[n5 * 5], 0, this.field_0011.length);
                n += this.field_0011.length;
            }
            final int n6;
            if ((n6 = (array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8)) > 0) {
                this.field_0009 = new byte[n6];
                this.field_0010 = new short[n6];
                for (int l = 0; l < n6; ++l) {
                    this.field_0009[l] = array[n++];
                    ++n;
                    this.field_0010[l] = (short)((array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8));
                }
            }
            if (this.field_0002 <= 0) {
                return;
            }
            final short n7 = (short)((array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8));
            this.field_0013 = (array[n++] & 0xFF);
            int n8;
            if ((n8 = (array[n++] & 0xFF)) == 0) {
                n8 = 256;
            }
            this.field_0012 = new int[16][];
            for (int n9 = 0; n9 < this.field_0013; ++n9) {
                this.field_0012[n9] = new int[n8];
                if (n7 == 21781) {
                    for (int n10 = 0; n10 < n8; ++n10) {
                        final int n11 = (array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8);
                        int n12 = -16777216;
                        if ((n11 & 0x8000) != 0x8000) {
                            n12 = 0;
                            this.field_0015 = true;
                        }
                        this.field_0012[n9][n10] = (n12 | (n11 & 0x7C00) << 9 | (n11 & 0x3E0) << 6 | (n11 & 0x1F) << 3);
                    }
                }
            }
            this.field_0016 = (short)((array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8));
            if (this.field_0002 > 0) {
                this.field_0018 = new short[this.field_0002];
                int n13 = 0;
                int n14 = n;
                for (int n15 = 0; n15 < this.field_0002; ++n15) {
                    final int n16 = (array[n14++] & 0xFF) + ((array[n14++] & 0xFF) << 8);
                    this.field_0018[n15] = (short)n13;
                    n14 += n16;
                    n13 += n16;
                }
                this.field_0017 = new byte[n13];
                for (int n17 = 0; n17 < this.field_0002; ++n17) {
                    final int n18 = (array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8);
                    System.arraycopy(array, n, this.field_0017, this.field_0018[n17] & 0xFFFF, n18);
                    n += n18;
                }
            }
        }
        catch (final Exception ex) {}
    }
    
    final void method_0001(final int n, final int n2, final int n3, final int n4, final boolean b) {
        if (b) {
            this.method_0002(n, n2, n3, n4);
            return;
        }
        this.method_0003(n, n2, n3, n4);
    }
    
    private void method_0002(final int n0, final int n, int n2, final int n3) {
        if (this.field_0002 == 0) {
            return;
        }
        if (n2 == -1) {
            n2 = this.field_0002 - 1;
        }
        if (this.field_0020 == null) {
            this.field_0020 = new Image[this.field_0013];
            this.field_0021 = new int[this.field_0013][];
            this.field_0022 = new int[this.field_0013][];
            this.field_0023 = new int[this.field_0013];
            this.field_0024 = new int[this.field_0013];
        }
        if (this.field_0020[n0] == null) {
            this.field_0021[n0] = new int[n2 - n + 1];
            this.field_0022[n0] = new int[n2 - n + 1];
            this.field_0023[n0] = n;
            this.field_0024[n0] = n2;
            final int field_15 = this.field_0014;
            this.field_0014 = n0;
            int n4 = 0;
            int n5 = 0;
            byte b = 0;
            final int[] array = new int[n2 - n + 1];
            for (int i = 0; i < array.length; ++i) {
                array[i] = i;
            }
            for (int j = 0; j < array.length - 1; ++j) {
                int n6 = j;
                for (int k = j + 1; k < array.length; ++k) {
                    if (this.field_0004[array[n6] + this.field_0023[n0]] < this.field_0004[array[k] + this.field_0023[n0]]) {
                        n6 = k;
                    }
                }
                if (n6 != j) {
                    final int n7 = array[j];
                    array[j] = array[n6];
                    array[n6] = n7;
                }
            }
            for (int l = 0; l < array.length; ++l) {
                final int n8 = array[l] + this.field_0023[n0];
                final byte b2 = this.field_0003[n8];
                final byte b3 = this.field_0004[n8];
                if (b2 > 0) {
                    if (b3 > 0) {
                        if (n4 + b2 >= 115) {
                            n5 += b;
                            n4 = 0;
                            b = 0;
                        }
                        this.field_0021[this.field_0014][n8 - this.field_0023[n0]] = n4;
                        this.field_0022[this.field_0014][n8 - this.field_0023[n0]] = n5;
                        n4 += b2;
                        if (b3 > b) {
                            b = b3;
                        }
                    }
                }
            }
            final int n9;
            final int[] array2 = new int[(n9 = n5 + b) * 115];
            for (int n10 = n; n10 <= n2; ++n10) {
                final byte b4 = this.field_0003[n10];
                final byte b5 = this.field_0004[n10];
                if (b4 > 0) {
                    if (b5 > 0) {
                        final int[] method_0018;
                        if ((method_0018 = this.method_0018(n10, 0)) != null) {
                            for (byte b6 = 0; b6 < b5; ++b6) {
                                for (byte b7 = 0; b7 < b4; ++b7) {
                                    array2[(this.field_0022[this.field_0014][n10 - this.field_0023[n0]] + b6) * 115 + this.field_0021[this.field_0014][n10 - this.field_0023[n0]] + b7] = method_0018[b6 * b4 + b7];
                                }
                            }
                        }
                    }
                }
            }
            this.field_0020[this.field_0014] = Image.createRGBImage(array2, 115, n9, true);
            this.field_0014 = field_15;
        }
    }
    
    private void method_0003(final int n0, final int n, int n2, final int n3) {
        if (this.field_0002 == 0) {
            return;
        }
        if (n2 == -1) {
            n2 = this.field_0002 - 1;
        }
        if (this.field_0019 == null) {
            this.field_0019 = new Image[this.field_0013][];
        }
        if (this.field_0019[n0] == null) {
            this.field_0019[n0] = new Image[this.field_0002];
        }
        if (n3 >= 0) {
            for (int i = n; i <= n2; ++i) {
                this.field_0019[n0][i] = this.field_0019[n3][i];
            }
        }
        else {
            final int field_15 = this.field_0014;
            this.field_0014 = n0;
            for (int j = n; j <= n2; ++j) {
                if (this.field_0003[j] != -1) {
                    if (this.field_0019[n0][j] == null) {
                        final int n4 = this.field_0003[j] & 0xFF;
                        final int n5 = this.field_0004[j] & 0xFF;
                        if (n4 != 0) {
                            if (n5 != 0) {
                                final int[] method_0018;
                                if ((method_0018 = this.method_0018(j, 0)) != null) {
                                    boolean b = false;
                                    for (int n6 = n4 * n5, k = 0; k < n6; ++k) {
                                        if ((method_0018[k] & 0xFF000000) != 0xFF000000) {
                                            b = true;
                                            break;
                                        }
                                    }
                                    this.field_0019[n0][j] = Image.createRGBImage(method_0018, n4, n5, b);
                                }
                            }
                        }
                    }
                }
            }
            this.field_0014 = field_15;
        }
    }
    
    final void method_0004(final int n, final boolean b) {
        this.method_0001(n, 0, -1, -1, b);
        this.method_0005();
    }
    
    final void method_0005() {
        this.field_0012 = null;
        this.field_0017 = null;
        this.field_0018 = null;
    }
    
    final boolean method_0006() {
        return this.field_0017 != null;
    }
    
    final void method_0007(final int n) {
        this.field_0019[n] = null;
    }
    
    final void method_0008(final int n, final int n2) {
        final int n3 = this.field_0005[n] & 0xFF;
        for (short n4 = 0; n4 < n3; ++n4) {
            final int n5 = this.field_0008[this.field_0006[n] + n4 << 2] & 0xFF;
            this.method_0003(n2, n5, n5, -1);
        }
    }
    
    final int method_0009(final int n) {
        return this.field_0009[n] & 0xFF;
    }
    
    final int method_0010() {
        return this.field_0033 + (this.field_0004[this.field_0008[0]] & 0xFF);
    }
    
    final int method_0011(final int n, final int n2) {
        return this.field_0011[(this.field_0010[n] + n2) * 5] & 0xFF;
    }
    
    final void method_0012(final int[] array, final int n, final int n2, final int n3, final int n4, final int n5, int n6, int n7) {
        final int n8 = (this.field_0010[n] + n2) * 5;
        final int n9 = this.field_0011[n8] & 0xFF;
        if ((n5 & 0x20) != 0x0) {
            if ((n5 & 0x1) != 0x0) {
                n6 += this.field_0011[n8 + 2];
            }
            else {
                n6 -= this.field_0011[n8 + 2];
            }
            if ((n5 & 0x2) != 0x0) {
                n7 += this.field_0011[n8 + 3];
            }
            else {
                n7 -= this.field_0011[n8 + 3];
            }
        }
        this.method_0013(array, n9, n3, n4, n5 ^ (this.field_0011[n8 + 4] & 0xF), n6, n7);
    }
    
    private void method_0013(final int[] array, final int n, final int n2, final int n3, final int n4, int n5, int n6) {
        int n7 = n << 2;
        final byte b = this.field_0007[n7++];
        final byte b2 = this.field_0007[n7++];
        final int n8 = this.field_0007[n7++] & 0xFF;
        final int n9 = this.field_0007[n7] & 0xFF;
        if ((n4 & 0x1) != 0x0) {
            n5 += b + n8;
        }
        else {
            n5 -= b;
        }
        if ((n4 & 0x2) != 0x0) {
            n6 += b2 + n9;
        }
        else {
            n6 -= b2;
        }
        array[0] = n2 - (n5 << 8);
        array[1] = n3 - (n6 << 8);
        array[2] = array[0] + (n8 << 8);
        array[3] = array[1] + (n9 << 8);
    }
    
    final void method_0014(final Graphics graphics, final int n, final int n2, final int n3, final int n4, final int n5, int n6, int n7) {
        final int n8 = (this.field_0010[n] + n2) * 5;
        final int n9 = this.field_0011[n8] & 0xFF;
        if ((n5 & 0x1) != 0x0) {
            n6 += this.field_0011[n8 + 2];
        }
        else {
            n6 -= this.field_0011[n8 + 2];
        }
        if ((n5 & 0x2) != 0x0) {
            n7 += this.field_0011[n8 + 3];
        }
        else {
            n7 -= this.field_0011[n8 + 3];
        }
        this.method_0015(graphics, n9, n3 - n6, n4 - n7, n5 ^ (this.field_0011[n8 + 4] & 0xF), n6, n7);
    }
    
    final void method_0015(final Graphics graphics, final int n, final int n2, final int n3, final int n4, final int n5, final int n6) {
        for (int n7 = this.field_0005[n] & 0xFF, i = 0; i < n7; ++i) {
            this.method_0016(graphics, n, i, n2, n3, n4);
        }
    }
    
    private void method_0016(final Graphics graphics, final int n, final int n2, int n3, int n4, final int n5) {
        final int n6 = this.field_0006[n] + n2 << 2;
        final int n7 = this.field_0008[n6 + 3] & 0xFF;
        final int n8 = this.field_0008[n6] & 0xFF;
        if ((n5 & 0x1) != 0x0) {
            n3 -= (this.field_0003[n8] & 0xFF) + this.field_0008[n6 + 1];
        }
        else {
            n3 += this.field_0008[n6 + 1];
        }
        if ((n5 & 0x2) != 0x0) {
            n4 -= (this.field_0004[n8] & 0xFF) + this.field_0008[n6 + 2];
        }
        else {
            n4 += this.field_0008[n6 + 2];
        }
        this.method_0017(graphics, n8, n3, n4, n5 ^ (n7 & 0xF));
    }
    
    private void method_0017(final Graphics graphics, final int n, final int n2, final int n3, final int n4) {
        boolean b = false;
        final int n5 = this.field_0003[n] & 0xFF;
        final int n6 = this.field_0004[n] & 0xFF;
        if (n5 == 255) {
            return;
        }
        int n7 = 0;
        int n8 = 0;
        final int clipX = graphics.getClipX();
        final int clipY = graphics.getClipY();
        final int clipWidth = graphics.getClipWidth();
        final int clipHeight = graphics.getClipHeight();
        if (n2 + n5 < clipX || n3 + n6 < clipY || n2 >= clipX + clipWidth || n3 >= clipY + clipHeight) {
            return;
        }
        Image image = null;
        if (this.field_0020 != null && this.field_0020[this.field_0014] != null && this.field_0023[this.field_0014] <= n && n <= this.field_0024[this.field_0014]) {
            image = this.field_0020[this.field_0014];
            n7 = this.field_0021[this.field_0014][n - this.field_0023[this.field_0014]];
            n8 = this.field_0022[this.field_0014][n - this.field_0023[this.field_0014]];
            b = true;
        }
        if (this.field_0019 != null && this.field_0019[this.field_0014] != null) {
            image = this.field_0019[this.field_0014][n];
        }
        if (image == null) {
            final int[] method_0018;
            if ((method_0018 = this.method_0018(n, 0)) == null) {
                return;
            }
            method_0023(graphics, method_0018, n2, n3, n5, n6, n4, this.field_0015);
        }
        else {
            if (n4 == 0 && !b) {
                cGame.method_0213(graphics, image, n2, n3, 0);
                return;
            }
            cGame.method_0214(graphics, image, n7, n8, n5, n6, class_0000.field_0000[n4], n2, n3, 0);
        }
    }
    
    final int[] method_0018(final int n, final int n2) {
        if (this.field_0017 == null || this.field_0018 == null) {
            return null;
        }
        final int n3 = this.field_0003[n] & 0xFF;
        final int n4 = this.field_0004[n] & 0xFF;
        final int[] array;
        if ((array = this.field_0012[this.field_0014]) == null) {
            return null;
        }
        final byte[] field_2 = this.field_0017;
        int n5 = this.field_0018[n] & 0xFFFF;
        int i = n2;
        final int n6 = n2 + n3 * n4;
        if (this.field_0016 == 10225) {
            while (i < n6) {
                int n7;
                if ((n7 = (field_2[n5++] & 0xFF)) > 127) {
                    final int n8 = array[field_2[n5++] & 0xFF];
                    n7 -= 128;
                    while (n7-- > 0) {
                        field_0001[i++] = n8;
                    }
                }
                else {
                    field_0001[i++] = array[n7];
                }
            }
        }
        else if (this.field_0016 == 5632) {
            while (i < n6) {
                field_0001[i++] = array[field_2[n5] >> 4 & 0xF];
                field_0001[i++] = array[field_2[n5] & 0xF];
                ++n5;
            }
        }
        else if (this.field_0016 == 1024) {
            while (i < n6) {
                field_0001[i++] = array[field_2[n5] >> 6 & 0x3];
                field_0001[i++] = array[field_2[n5] >> 4 & 0x3];
                field_0001[i++] = array[field_2[n5] >> 2 & 0x3];
                field_0001[i++] = array[field_2[n5] & 0x3];
                ++n5;
            }
        }
        else if (this.field_0016 == 512) {
            while (i < n6) {
                field_0001[i++] = array[field_2[n5] >> 7 & 0x1];
                field_0001[i++] = array[field_2[n5] >> 6 & 0x1];
                field_0001[i++] = array[field_2[n5] >> 5 & 0x1];
                field_0001[i++] = array[field_2[n5] >> 4 & 0x1];
                field_0001[i++] = array[field_2[n5] >> 3 & 0x1];
                field_0001[i++] = array[field_2[n5] >> 2 & 0x1];
                field_0001[i++] = array[field_2[n5] >> 1 & 0x1];
                field_0001[i++] = array[field_2[n5] & 0x1];
                ++n5;
            }
        }
        else if (this.field_0016 == 22018) {
            while (i < n6) {
                field_0001[i++] = array[field_2[n5++] & 0xFF];
            }
        }
        return field_0001;
    }
    
    final void method_0019(final int n) {
        if (n >= 0) {
            this.field_0014 = n;
        }
    }
    
    final void method_0020(final int n) {
        this.field_0033 = n;
    }
    
    final void method_0021(byte[] b, final int n, final int n2) {
        int n3 = b.length;
        if (b == cGame.field_0437) {
            n3 = cGame.field_0438;
        }
        class_0000.field_0025 = 0;
        class_0000.field_0026 = 0;
        int field_32 = 0;
        if (n2 > 0) {
            System.arraycopy(b, 0, class_0000.field_0031, 0, n3);
            b = class_0000.field_0031;
        }
        final int n4 = (class_0000.field_0034 >= 0) ? class_0000.field_0034 : 0;
        final int n5 = (class_0000.field_0035 >= 0) ? class_0000.field_0035 : n3;
        int field_33 = 0;
        int n6 = 0;
        int n7 = n4;
        int n8 = 0;
        int n9 = 0;
        int n10 = n7;
        for (int i = n4; i <= n5; ++i) {
            int n11 = 10;
            if (i < n5) {
                n11 = (b[i] & 0xFF);
            }
            if (n2 > 0 && field_32 > n2 && n7 != n10) {
                field_32 = n8;
                b[n7] = 10;
                i = n7 - 1;
                field_33 = n9;
                n10 = n7;
            }
            else if (n11 > 32) {
                final int n12 = this.field_0032[n11] & 0xFF;
                class_0000.field_0028[field_33] = field_32;
                class_0000.field_0029[field_33] = class_0000.field_0026;
                class_0000.field_0030[field_33] = (byte)n12;
                ++field_33;
                field_32 += this.field_0003[this.field_0008[this.field_0006[n12] << 2] & 0xFF] + this.field_0008[1];
            }
            else if (n11 == 32) {
                n7 = i;
                n8 = field_32;
                n9 = field_33;
                field_32 += (this.field_0003[this.field_0008[0]] & 0xFF);
            }
            else if (n11 == 10) {
                if ((n & 0x8) != 0x0) {
                    for (int j = n6; j < field_33; ++j) {
                        final int[] field_34 = class_0000.field_0028;
                        final int n13 = j;
                        field_34[n13] -= field_32;
                    }
                }
                else if ((n & 0x1) != 0x0) {
                    for (int k = n6; k < field_33; ++k) {
                        final int[] field_35 = class_0000.field_0028;
                        final int n14 = k;
                        field_35[n14] -= field_32 >> 1;
                    }
                }
                if (field_32 > class_0000.field_0025) {
                    class_0000.field_0025 = field_32;
                }
                field_32 = 0;
                class_0000.field_0026 += this.field_0033 + (this.field_0004[this.field_0008[0]] & 0xFF);
                n7 = i;
                n8 = 0;
                n6 = field_33;
            }
        }
        class_0000.field_0027 = field_33;
        if ((n & 0x20) != 0x0) {
            for (int l = 0; l < field_33; ++l) {
                final int[] field_36 = class_0000.field_0029;
                final int n15 = l;
                field_36[n15] -= class_0000.field_0026;
            }
        }
        else if ((n & 0x2) != 0x0) {
            for (int n16 = 0; n16 < field_33; ++n16) {
                final int[] field_37 = class_0000.field_0029;
                final int n17 = n16;
                field_37[n17] -= class_0000.field_0026 >> 1;
            }
        }
    }
    
    final void method_0022(final Graphics graphics, final byte[] array, final int n, final int n2, final int n3, final int n4) {
        this.method_0021(array, n3, n4);
        for (int i = 0; i < class_0000.field_0027; ++i) {
            this.method_0015(graphics, class_0000.field_0030[i] & 0xFF, n + class_0000.field_0028[i], n2 + class_0000.field_0029[i], 0, 0, 0);
        }
    }
    
    private static void method_0023(final Graphics graphics, final int[] array, final int n, final int n2, final int n3, final int n4, final int n5, final boolean b) {
        if ((n5 & 0x2) != 0x0) {
            int i = 0;
            final int n6 = n * n2;
            while (i < n4 / 2) {
                System.arraycopy(array, 0, array, n6, n3);
                System.arraycopy(array, n6 - (n4 - n2 + 1) * n3 - 1, array, 0, n3);
                System.arraycopy(array, n6, array, 0, n3);
                ++i;
            }
        }
        if ((n5 & 0x1) != 0x0) {
            int n7 = 0;
            int n8 = n3 - 1;
            final int n9 = n3 / 2;
            for (int j = 0; j < n4; ++j) {
                for (int k = 0; k < n9; ++k) {
                    final int n10 = array[n7];
                    array[n7] = array[n8];
                    array[n8] = n10;
                    ++n7;
                    --n8;
                }
                n8 = (n7 += n3 - n9) + n3 - 1;
            }
        }
        graphics.drawRGB(array, 0, n3, n, n2, n3, n4, b);
    }
    
    static {
        class_0000.field_0000 = new int[] { 0, 2, 1, 3 };
        class_0000.field_0028 = new int[180];
        class_0000.field_0029 = new int[180];
        class_0000.field_0030 = new byte[180];
        class_0000.field_0031 = new byte[180];
        class_0000.field_0034 = -1;
        class_0000.field_0035 = -1;
    }
}
