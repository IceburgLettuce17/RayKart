// 
// Decompiled by Procyon v0.6.0
// 

final class class_0002
{
    int field_0060;
    int field_0061;
    boolean field_0062;
    int field_0063;
    int field_0064;
    int field_0065;
    short[] field_0066;
    int[] field_0067;
    int[] field_0068;
    int field_0069;
    int field_0070;
    int field_0071;
    int field_0072;
    int field_0073;
    int field_0074;
    int field_0075;
    int field_0076;
    int field_0077;
    int field_0078;
    int field_0079;
    int field_0080;
    int field_0081;
    int field_0082;
    int field_0083;
    int field_0084;
    int field_0085;
    int field_0086;
    int field_0087;
    int field_0088;
    int field_0089;
    int field_0090;
    int field_0091;
    int field_0092;
    int field_0093;
    int field_0094;
    int field_0095;
    int field_0096;
    int field_0097;
    int field_0098;
    int field_0099;
    int field_0100;
    int field_0101;
    int field_0102;
    boolean field_0103;
    int field_0104;
    int field_0105;
    int field_0106;
    boolean field_0107;
    boolean field_0108;
    boolean field_0109;
    int field_0110;
    int field_0111;
    int field_0112;
    int field_0113;
    int field_0114;
    int field_0115;
    int field_0116;
    int field_0117;
    int field_0118;
    int field_0119;
    int field_0120;
    int field_0121;
    int field_0122;
    int field_0123;
    int field_0124;
    int field_0125;
    int field_0126;
    int[] field_0127;
    int field_0128;
    int field_0129;
    int field_0130;
    boolean field_0131;
    int field_0132;
    int field_0133;
    int field_0134;
    int field_0135;
    int field_0136;
    boolean field_0137;
    short[] field_0138;
    byte[] field_0139;
    short[] field_0140;
    short[] field_0141;
    int[] field_0142;
    byte[] field_0143;
    int field_0144;
    int field_0145;
    int field_0146;
    int field_0147;
    int field_0148;
    int field_0149;
    int field_0150;
    int field_0151;
    int field_0152;
    int field_0153;
    int field_0154;
    int field_0155;
    boolean field_0156;
    int field_0157;
    int field_0158;
    int field_0159;
    int field_0160;
    int field_0161;
    int field_0162;
    boolean field_0163;
    
    class_0002(final int field_0060) {
        this.field_0060 = field_0060;
        this.field_0067 = new int[4];
        this.field_0068 = new int[4];
        this.field_0127 = new int[cGame.field_0419 + 1];
    }
    
    final void method_0064() {
        cGame.method_0215(3, 0, this.field_0134, this.field_0132, this.field_0133, 0);
    }
    
    private void method_0065(final class_0002 class_0002, final boolean b) {
        class_0002.method_0097();
        if (this.field_0060 == 0) {
            cGame.field_0254 = 4096;
        }
        ++this.field_0115;
        if (!b) {
            --cGame.field_0430;
            cGame.field_0430 = Math.max(cGame.field_0430, 0);
        }
        cGame.field_0204 = true;
    }
    
    final void method_0066(final int n) {
        if (!this.field_0062) {
            return;
        }
        if (this.field_0105 > 0) {
            this.field_0105 = Math.max(0, this.field_0105 - n);
        }
        if (this.field_0063 == 0) {
            return;
        }
        if (this.field_0063 != 6) {
            this.field_0088 += n;
            int abs;
            if (this.field_0088 > this.field_0086 >> 1) {
                abs = -Math.abs(n * n >> 12);
            }
            else {
                abs = Math.abs(n * n << 1 >> 12);
            }
            this.field_0085 += abs;
            if (this.field_0085 > this.field_0087) {
                this.field_0085 = this.field_0087;
            }
            final int abs2 = Math.abs(abs);
            switch (this.field_0063) {
                case 1: {
                    this.field_0081 -= abs2;
                    break;
                }
                case 2: {
                    this.field_0081 += abs2;
                    break;
                }
                case 3: {
                    this.method_0171(-abs2);
                    break;
                }
            }
            if (this.field_0088 >= this.field_0086) {
                this.field_0063 = 0;
                this.field_0085 = 0;
            }
            return;
        }
        final class_0002 class_0002 = cGame.field_0409[this.field_0065];
        if (this.field_0112 <= n) {
            class_0002.method_0065(this, true);
            return;
        }
        if (this.field_0112 > 2048) {
            this.field_0085 += (250 - this.field_0085) * (4096 - this.field_0112) / 2048;
        }
        else {
            this.field_0085 += -this.field_0085 * (2048 - this.field_0112) / 2048;
        }
        this.field_0081 -= (this.field_0081 - class_0002.field_0081) * (4096 - this.field_0112) / 4096;
        this.method_0171(-(method_0168(this.field_0079, this.field_0083, class_0002.field_0079, class_0002.field_0083) * (4096 - this.field_0112) / 4096));
        this.field_0112 -= n;
    }
    
    private void method_0067(final int n, final int n2) {
        if (this.field_0115 > 0) {
            if (this.field_0115 >= 3 && n != 6 && this.field_0115 >= cGame.field_0429 * 51 >> 7) {
                this.method_0068(1, n2);
                this.method_0068(2, n2);
                this.method_0068(3, n2);
                return;
            }
            this.method_0068(n, n2);
        }
    }
    
    private void method_0068(final int n0, final int n) {
        final class_0002 method_0069;
        (method_0069 = method_0069()).method_0160(this.field_0079, this.field_0083, this.field_0081, false);
        method_0069.field_0065 = -1;
        if (n0 == 6) {
            this.field_0085 = 0;
            method_0069.field_0112 = 4096;
            method_0069.field_0065 = n;
            method_0069.field_0064 = n;
            method_0069.field_0105 = 0;
        }
        else {
            method_0069.field_0105 = 4096;
            ++cGame.field_0430;
        }
        --this.field_0115;
        method_0069.field_0063 = n0;
        method_0069.field_0086 = 4096;
        method_0069.field_0087 = 100;
        method_0069.field_0088 = 0;
        method_0069.field_0062 = true;
    }
    
    private static class_0002 method_0069() {
        final class_0002[] field_0428 = cGame.field_0428;
        for (int i = 0; i < field_0428.length; ++i) {
            if (!field_0428[i].field_0062) {
                return field_0428[i];
            }
        }
        return field_0428[0];
    }
    
    private void method_0070(final int n) {
        class_0002 class_0002;
        if (this.field_0064 >= 0) {
            class_0002 = cGame.field_0409[this.field_0064];
        }
        else {
            class_0002 = null;
        }
        if (this.field_0090 != 0) {
            this.field_0079 = class_0002.field_0079;
            this.field_0081 = class_0002.field_0081;
            this.field_0083 = class_0002.field_0083;
            return;
        }
        final class_0002 class_3 = cGame.field_0409[this.field_0065];
        this.field_0070 = 22755;
        if (this.field_0063 == 5) {
            final int min = Math.min(Math.abs(method_0169(this, class_3)), 128);
            this.field_0070 = class_3.field_0070 + (724992 * min >> 12);
            this.field_0070 = Math.max(this.field_0070, class_3.field_0070 + 2275);
            this.field_0070 = Math.min(this.field_0070, class_3.field_0070 + 22755);
            this.method_0171(this.field_0072 = this.field_0070 * n >> 12 << 9 >> 12);
            if (min == 128) {
                this.field_0063 = 3;
            }
        }
        else if (this.field_0063 == 3) {
            this.field_0072 = this.field_0070 * n >> 12 << 9 >> 12;
            this.field_0085 += this.field_0072;
            this.field_0083 += this.field_0072 >> 1;
            if (this.field_0085 > 3000) {
                this.field_0085 = 3000;
                this.field_0063 = 4;
                if (this.field_0064 < 0) {
                    this.method_0097();
                }
            }
        }
        else {
            this.field_0079 = class_0002.field_0079;
            this.field_0081 = class_0002.field_0081;
            this.field_0083 = class_0002.field_0083;
            if (this.field_0085 > 0) {
                this.field_0085 -= this.field_0070 * n >> 12 << 9 >> 12;
            }
        }
    }
    
    private void method_0071(final int n) {
        boolean b = true;
        if (this.field_0090 != 0) {
            if (this.field_0102 >= 105 && this.field_0102 <= 107) {
                method_0098(this.field_0065, 105, 107);
                this.method_0097();
            }
            return;
        }
        final class_0002 class_0002 = cGame.field_0409[this.field_0065];
        if (this.field_0063 == 2) {
            this.field_0070 = 0;
            this.field_0078 = class_0002.field_0078;
            this.field_0072 = class_0002.field_0072;
            this.field_0076 = class_0002.field_0076;
        }
        else if (this.field_0063 == 6) {
            this.field_0070 = 3413;
            this.field_0072 = this.field_0070 * n >> 12 << 9 >> 12;
            final int method_0169;
            if (Math.abs(method_0169 = method_0169(cGame.field_0409[this.field_0065], this)) <= this.field_0072) {
                this.field_0072 = method_0169;
            }
            else {
                this.field_0072 = -this.field_0072;
            }
            b = false;
        }
        else if (this.field_0064 == -1) {
            this.field_0070 = 34133;
            this.field_0072 = this.field_0070 * n >> 12 << 9 >> 12;
            b = false;
        }
        else if (this.field_0102 == 22 || this.field_0102 == 1 || (this.field_0102 >= 105 && this.field_0102 <= 107)) {
            final class_0002 class_3 = cGame.field_0409[this.field_0064];
            this.field_0070 = 34133;
            this.field_0072 = this.field_0070 * n >> 12 << 9 >> 12;
            int field_00721;
            if ((field_00721 = method_0169(class_3, this)) < 0 && Math.abs(field_00721) > 1024) {
                field_00721 = Math.abs(field_00721);
            }
            if (field_00721 < this.field_0072) {
                this.field_0072 = field_00721;
            }
            if (field_00721 == 0) {
                field_00721 = 1;
            }
            this.field_0078 = 0;
            int n2 = (this.field_0072 << 12) / field_00721;
            this.field_0076 = class_3.field_0081 - this.field_0081;
            if (this.field_0102 == 1) {
                if (this.field_0076 > 200) {
                    this.field_0076 = 200;
                }
                else if (this.field_0076 < -200) {
                    this.field_0076 = -200;
                }
            }
            if (n2 == 0) {
                n2 = 4096;
            }
            this.field_0076 = (this.field_0076 << 12) / n;
            this.field_0076 = this.field_0076 * n2 >> 12;
        }
        this.method_0072();
        if (this.field_0063 == 2) {
            this.field_0079 = class_0002.field_0079;
            this.field_0081 = class_0002.field_0081;
            this.field_0083 = class_0002.field_0083;
            this.field_0085 = class_0002.field_0085;
            int field_73;
            if (this.field_0103) {
                field_73 = this.field_0130;
            }
            else {
                field_73 = 360 - this.field_0130;
            }
            final int n3 = 150 * class_0001.field_0047[(field_73 << 11) / 360 & 0x7FF] >> 12;
            final int n4 = 150 * class_0001.field_0047[512 - (field_73 << 11) / 360 & 0x7FF] >> 12;
            if (b) {
                this.field_0081 += n3;
            }
            this.method_0171(n4);
            this.field_0072 += n4;
            this.field_0076 += n3;
            this.field_0130 += 25;
            if (this.field_0130 >= 2048) {
                this.field_0130 -= 2048;
            }
        }
        else {
            if (b) {
                this.field_0081 += (this.field_0076 + this.field_0078) * n >> 12;
            }
            this.method_0171(this.field_0072);
        }
    }
    
    private void method_0072() {
        this.field_0084 = this.field_0083;
        this.field_0080 = this.field_0079;
        this.field_0082 = this.field_0081;
    }
    
    private void method_0073(final int n) {
        if (this.field_0063 == 2) {
            this.method_0071(n);
            return;
        }
        if (this.field_0063 == 0) {
            this.method_0071(n);
            method_0098(this.field_0065, 106, 107);
            if (this.field_0105 <= 7168 && this.field_0102 == 105) {
                this.field_0063 = 6;
                this.field_0064 = this.field_0065;
                this.field_0113 = this.method_0081(cGame.field_0409[this.field_0065].field_0124, false);
                this.field_0114 = this.method_0089();
            }
        }
        else if (this.field_0063 == 6) {
            this.field_0081 = cGame.field_0409[this.field_0065].field_0081;
            this.method_0071(n);
        }
    }
    
    private void method_0074() {
        this.field_0072 = 0;
        this.field_0076 = 0;
        this.field_0078 = 0;
        this.method_0072();
    }
    
    private void method_0075(final int n) {
        if (this.field_0105 == 0) {
            this.method_0097();
            return;
        }
        if (this.field_0105 > 8192) {
            this.field_0085 = class_0001.method_0041(this.field_0105 - 8192, 800, 4096);
            this.field_0070 = 22755;
            this.method_0171(this.field_0072 = this.field_0070 * n >> 12 << 9 >> 12);
            return;
        }
        this.field_0085 = 0;
    }
    
    final void method_0076(final int n) {
        final int n2 = this.field_0102;
        if (this.field_0063 == 0) {
            this.field_0105 -= n;
            this.field_0105 = Math.max(this.field_0105, 0);
        }
        if (this.field_0105 == 0 && this.field_0064 == -1 && n2 != 101) {
            this.method_0097();
            return;
        }
        if (n2 == 4) {
            this.method_0070(n);
            return;
        }
        if (n2 == 1) {
            this.method_0071(n);
            return;
        }
        if (n2 >= 105 && n2 <= 107) {
            this.method_0073(n);
            return;
        }
        if (n2 == 101) {
            this.method_0074();
            return;
        }
        if (n2 == 102) {
            this.method_0075(n);
        }
    }
    
    private static class_0002 method_0077(final int field_0102, final class_0002 class_0002, final int field_103, final int field_104, final boolean field_105, final int field_106, final int field_107) {
        final class_0002 method_0080;
        (method_0080 = method_0080()).method_0160(class_0002.field_0079, class_0002.field_0083, class_0002.field_0081, false);
        method_0080.field_0094 = field_106;
        method_0080.field_0095 = field_107;
        method_0080.field_0063 = field_103;
        method_0080.field_0062 = true;
        method_0080.field_0102 = field_0102;
        method_0080.field_0103 = field_105;
        method_0080.field_0065 = class_0002.field_0065;
        method_0080.field_0130 = field_104;
        method_0080.method_0136(class_0002.field_0079, class_0002.field_0083, 0);
        method_0080.field_0085 = class_0002.field_0085;
        method_0080.field_0105 = 14336;
        if (field_0102 == 4) {
            method_0080.field_0105 = 40960;
        }
        else if (field_0102 == 102) {
            method_0080.field_0105 = 12288;
        }
        if (class_0002.field_0064 == -1) {
            method_0080.field_0078 = class_0001.field_0047[512 - cGame.field_0319[method_0080.field_0079] & 0x7FF];
        }
        else {
            method_0080.field_0078 = 0;
        }
        method_0080.field_0064 = class_0002.field_0064;
        if (method_0080.field_0102 == 101) {
            method_0080.method_0171(-150);
        }
        return method_0080;
    }
    
    private boolean method_0078() {
        if (this.field_0104 <= 0) {
            return false;
        }
        if (this.field_0105 > 0) {
            return false;
        }
        if (this.field_0110 != 0) {
            return false;
        }
        if (this.field_0102 == 0) {
            this.method_0091(true, true);
            --this.field_0104;
            if (this.field_0104 <= 0) {
                this.field_0104 = 0;
                this.field_0102 = -1;
            }
        }
        else if (this.field_0102 == 1) {
            for (int i = 0; i < 2; ++i) {
                method_0077(this.field_0102, this, 2, i * 180, (i & 0x1) == 0x0, 100, 100);
            }
        }
        else if (this.field_0102 == 2) {
            for (int j = 0; j < cGame.field_0409.length; ++j) {
                if (j != this.field_0065 && cGame.field_0409[j].field_0110 != 1) {
                    cGame.field_0409[j].method_0104(9, true);
                }
            }
        }
        else if (this.field_0102 == 3) {
            this.method_0084(1, 36864);
        }
        else if (this.field_0102 == 4) {
            if (this.field_0124 == 0) {
                this.field_0064 = -1;
            }
            else {
                int n;
                for (n = 0; n < cGame.field_0410.length && cGame.field_0409[cGame.field_0410[n]].field_0126 > cGame.field_0419; ++n) {}
                if (n >= this.field_0124) {
                    this.field_0064 = -1;
                }
                else {
                    this.field_0064 = cGame.field_0410[n];
                }
            }
            method_0077(this.field_0102, this, 5, 0, true, 100, 100);
        }
        else if (this.field_0102 == 101) {
            final class_0002 method_0077 = method_0077(101, this, 0, 0, true, 100, 100);
            method_0077.field_0081 -= 128;
            method_0077(101, this, 0, 0, true, 100, 100);
            final class_0002 method_78 = method_0077(101, this, 0, 0, true, 100, 100);
            method_78.field_0081 += 128;
        }
        else if (this.field_0102 == 104) {
            for (int k = 0; k < cGame.field_0409.length; ++k) {
                if (cGame.field_0409[k] != this && cGame.field_0409[k].field_0110 != 3) {
                    cGame.field_0409[k].method_0084(2, 16384);
                }
            }
            cGame.field_0200 = true;
        }
        else if (this.field_0102 == 105) {
            for (int l = 0; l < 3; ++l) {
                method_0077(this.field_0102 + l, this, 2, -l * 20, true, 100, 100);
            }
        }
        else if (this.field_0102 == 102) {
            method_0077(102, this, 0, 0, true, 512, 512);
        }
        else if (this.field_0102 == 100) {
            this.method_0084(4, 36864);
        }
        else if (this.field_0102 == 103) {
            this.method_0084(3, 11878);
            this.field_0106 = 0;
            this.field_0077 = 0;
            if (this.field_0060 == 0) {
                cGame.method_0452();
            }
        }
        if (this.field_0102 != 0) {
            this.field_0104 = 0;
            this.field_0102 = -1;
        }
        if (this.field_0060 == 1) {
            if (cGame.field_0218[5] == 3) {
                cGame.field_0427 = 24576;
            }
            else {
                cGame.field_0427 = 9420;
            }
        }
        return true;
    }
    
    private void method_0079(final int n) {
        if (this.field_0105 <= 0) {
            return;
        }
        this.field_0105 -= n;
        if (this.field_0105 <= 0) {
            this.field_0105 = 0;
            boolean b = true;
            if (this.field_0060 == 1) {
                b = false;
            }
            this.field_0102 = this.method_0081(this.field_0124, b);
            this.field_0104 = this.method_0089();
            return;
        }
        if ((this.field_0105 >> 5 & 0x1) == 0x0) {
            ++this.field_0102;
            if (this.field_0102 >= 6) {
                this.field_0102 = 0;
            }
        }
    }
    
    private static class_0002 method_0080() {
        final class_0002[] field_0413 = cGame.field_0413;
        final class_0002 field_414 = cGame.field_0411;
        for (int i = 0; i < field_0413.length; ++i) {
            if (!field_0413[i].field_0062) {
                return field_0413[i];
            }
        }
        int n = 0;
        for (int j = 0; j < field_0413.length; ++j) {
            final int method_0167;
            if ((method_0167 = method_0167(field_0413[j], field_414)) > 0 && method_0167 > 8) {
                return field_0413[j];
            }
            if (method_0167 << 9 < -850) {
                return field_0413[j];
            }
            if (method_0167 > 0) {
                n = j;
            }
        }
        return field_0413[n];
    }
    
    private int method_0081(final int n, final boolean b) {
        final int n2 = (this.field_0065 != 0) ? 1 : 0;
        int n3;
        do {
            n3 = this.method_0082(n2, n);
        } while (!b && n3 == 5);
        if (n3 == 5) {
            n3 = this.field_0129;
        }
        return n3;
    }
    
    private int method_0082(final int n, int n2) {
        int n3 = -1;
        int i = 0;
        final int method_0039 = class_0001.method_0039(1, 100);
        if (n2 > cGame.field_0348[n].length - 1) {
            n2 = cGame.field_0348[n].length - 1;
        }
        while (i < method_0039) {
            if (++n3 >= 6) {
                n3 = 0;
            }
            int n4 = cGame.field_0348[n][n2][n3];
            if (cGame.field_0218[0] == 2 && this.field_0060 == 1) {
                if (n3 == 4) {
                    n4 += 4;
                }
                else if (n3 == 1) {
                    n4 -= 4;
                }
            }
            if (this.field_0060 == 0) {
                if (this.field_0066[1] > 3) {
                    if (n3 == 5) {
                        n4 += 3 * (8 - this.field_0066[1]);
                    }
                    else if (n3 == 1 && (n4 -= 3 * (8 - this.field_0066[1])) < 0) {
                        n4 = 0;
                    }
                }
                else if (this.field_0066[1] < 3) {
                    if (n3 == 5) {
                        if ((n4 -= 3 * (3 - this.field_0066[1])) < 0) {
                            n4 = 0;
                        }
                    }
                    else if (n3 == 1) {
                        n4 += 3 * (3 - this.field_0066[1]);
                    }
                }
            }
            i += n4;
        }
        return n3;
    }
    
    static int method_0083(final class_0002 class_0002) {
        if (class_0002.field_0124 > 0) {
            return cGame.field_0410[class_0002.field_0124 - 1];
        }
        return -1;
    }
    
    private void method_0084(final int n, final int field_111) {
        if (this.field_0110 == 1 && n != 1) {
            return;
        }
        this.field_0110 = n;
        this.field_0111 = field_111;
    }
    
    private void method_0085() {
        if (this.field_0110 == 2) {
            cGame.field_0200 = true;
        }
        this.field_0110 = 0;
        final int n = 0;
        this.field_0112 = n;
        this.field_0111 = n;
        this.field_0131 = false;
    }
    
    private void method_0086(final int n) {
        if (this.field_0112 > 0) {
            this.field_0112 -= n;
        }
        if (this.field_0111 > 0) {
            this.field_0111 = Math.max(this.field_0111 - n, 0);
            if (this.field_0111 == 0) {
                this.method_0085();
            }
        }
    }
    
    static int method_0087(final int n) {
        if (n < 5) {
            return n;
        }
        return n - 100 + 5;
    }
    
    static byte[] method_0088(final int n) {
        return cGame.field_0256[28 + method_0087(n)];
    }
    
    final byte method_0089() {
        if (this.field_0102 == 1) {
            return 2;
        }
        if (this.field_0102 == 105) {
            return 3;
        }
        if (this.field_0102 == 0) {
            return 2;
        }
        if (this.field_0102 == 101) {
            return 3;
        }
        return 1;
    }
    
    private void method_0090() {
        final class_0002[] field_0413 = cGame.field_0413;
        for (int i = 0; i < field_0413.length; ++i) {
            if (field_0413[i].field_0062 && field_0413[i].field_0065 == this.field_0065 && field_0413[i].field_0063 == 2) {
                field_0413[i].method_0097();
            }
        }
    }
    
    final void method_0091(final boolean b, final boolean b2) {
        this.field_0069 = 2;
        this.field_0106 = 7372;
        this.field_0108 = true;
        this.field_0109 = b2;
        if (b && this == cGame.field_0411 && !this.field_0107) {
            cGame.method_0451(this.field_0106, 1, 1, 2);
        }
    }
    
    private void method_0092() {
        if ((this.field_0061 & 0x2) == 0x0) {
            this.field_0061 |= 0x80;
        }
    }
    
    private void method_0093(int max, int max2) {
        max = Math.max(max, 1679);
        max2 = Math.max(max2, 300);
        this.method_0174(max2, max);
    }
    
    private void method_0094(final short[] array, final int n, final int n2, final int n3, final int n4) {
        if (array[0] != 1 || array[4] < 0) {
            return;
        }
        if (!(this.field_0083 <= 150)) {
            return;
        }
        int n6;
        int n5 = (n6 = array[1]) + array[3];
        final short n7 = array[2];
        if (n != 0) {
            final int n8 = n6;
            n6 = -n5;
            n5 = -n8;
        }
        if (n7 == 0 && method_0096(n2, n3, n6, n5)) {
            int n9;
            if (this.field_0081 > 0) {
                this.field_0081 = n6 - n4 - (array[3] >> 1);
                n9 = 2;
            }
            else {
                this.field_0081 = n5 + n4 + (array[3] >> 1);
                n9 = 1;
            }
            this.field_0082 = this.field_0081;
            this.method_0099(2, n9);
        }
    }
    
    private static boolean method_0095(final int n, final int n2, final int n3, final int n4, final int n5, final int n6, final int n7) {
        final int n8;
        return (((n8 = n - n3) <= 0 && n8 + n2 >= 0) || (n8 >= 0 && n8 - n4 <= 0)) && ((n5 >= 0 && n5 - n6 <= 0) || (n5 <= 0 && n5 + n7 >= 0));
    }
    
    private static boolean method_0096(int n, int n2, int n3, int n4) {
        if (n > n2) {
            final int n5 = n;
            n = n2;
            n2 = n5;
        }
        if (n3 > n4) {
            final int n6 = n3;
            n3 = n4;
            n4 = n6;
        }
        boolean b = true;
        if (n >= n4 || n2 < n3) {
            b = false;
        }
        return b;
    }
    
    final void method_0097() {
        this.field_0062 = false;
        if (cGame.field_0218[5] == 3 && this.field_0060 == 2 && this.field_0102 == 1) {
            if (this.field_0065 < 0) {
                return;
            }
            cGame.field_0409[this.field_0065].field_0117 = 12288;
            for (int i = 0; i < cGame.field_0413.length; ++i) {
                final class_0002 class_0002;
                if ((class_0002 = cGame.field_0413[i]).field_0062 && class_0002.field_0065 == this.field_0065 && class_0002.field_0102 == 1 && class_0002.field_0063 != 0) {
                    cGame.field_0409[this.field_0065].field_0117 = 0;
                    return;
                }
            }
        }
    }
    
    private static void method_0098(final int n, final int n2, final int n3) {
        final class_0002[] field_0413 = cGame.field_0413;
        for (int i = 0; i < field_0413.length; ++i) {
            final class_0002 class_0002;
            if ((class_0002 = field_0413[i]).field_0062 && class_0002.field_0065 == n && class_0002.field_0102 >= n2 && class_0002.field_0102 <= n3) {
                class_0002.method_0097();
            }
        }
    }
    
    private void method_0099(int n, final int n2) {
        if (this.field_0060 == 2) {
            n = 5;
        }
        if (n == this.field_0090) {
            return;
        }
        this.field_0076 = 0;
        if (this.field_0060 == 0 || this.field_0060 == 1) {
            this.field_0075 = this.field_0066[4];
        }
        this.method_0102(n, n2);
    }
    
    private void method_0100(final int n) {
        this.method_0099(n, 0);
    }
    
    private void method_0101(int n, int n2, final int field_93, final boolean b) {
        if (this.field_0110 == 1) {
            n = cGame.field_0342[n];
            n2 = cGame.field_0345[n];
            if (n == 0) {
                return;
            }
        }
        if (n == 6 && this.field_0110 == 5) {
            this.field_0110 = 0;
        }
        if (n == this.field_0090) {
            return;
        }
        if (cGame.field_0341[n] < cGame.field_0341[this.field_0090]) {
            if (n == 9 && this.field_0110 == 4) {
                this.method_0085();
            }
            this.field_0090 = (byte)n;
            this.field_0091 = cGame.field_0343[n];
            this.field_0092 = n2;
            this.field_0093 = field_93;
            this.field_0085 = 0;
            if (b) {
                this.method_0090();
            }
        }
    }
    
    private void method_0102(final int n, final int n2) {
        this.method_0101(n, cGame.field_0345[n], n2, false);
    }
    
    private void method_0103(final int n) {
        this.method_0101(n, cGame.field_0345[n], 0, false);
    }
    
    private void method_0104(final int n, final boolean b) {
        this.method_0101(n, cGame.field_0345[n], 0, b);
    }
    
    private boolean method_0105(final class_0002 class_0002, final class_0002 class_3) {
        final int method_0169 = method_0169(class_0002, class_3);
        method_0170(class_0002, class_3);
        return method_0095(class_0002.field_0081, class_0002.field_0094, class_3.field_0081, class_3.field_0094, method_0169, class_0002.field_0095, class_3.field_0095);
    }
    
    final boolean method_0106(final class_0002 class_0002) {
        if (this.method_0105(this, class_0002)) {
            if (class_0002.field_0102 > 105 && class_0002.field_0102 <= 107) {
                return false;
            }
            if (class_0002.field_0102 == 105) {
                if (class_0002.field_0064 == this.field_0065 && class_0002.field_0063 == 0) {
                    class_0002.field_0063 = 6;
                    class_0002.field_0064 = class_0002.field_0065;
                    class_0002.field_0113 = this.method_0081(this.field_0124, false);
                    class_0002.field_0114 = this.method_0089();
                    method_0098(this.field_0065, 106, 107);
                }
                if (class_0002.field_0063 == 6 && this.field_0065 == class_0002.field_0065) {
                    this.field_0102 = class_0002.field_0113;
                    this.field_0104 = class_0002.field_0114;
                    class_0002.method_0097();
                }
            }
            if (class_0002.field_0060 == 7 && class_0002.field_0065 < 0 && (this.field_0061 & 0x2) == 0x0) {
                this.method_0065(class_0002, false);
                return false;
            }
            if (this.field_0110 == 1) {
                class_0002.method_0103(5);
                return false;
            }
            if (class_0002.field_0102 == 1) {
                boolean b = false;
                final class_0002[] field_0413 = cGame.field_0413;
                for (int i = 0; i < field_0413.length; ++i) {
                    if (field_0413[i].field_0062 && field_0413[i].field_0065 == this.field_0065 && field_0413[i].field_0102 == 1 && field_0413[i].field_0063 == 2) {
                        field_0413[i].method_0097();
                        class_0002.method_0103(5);
                        b = true;
                        break;
                    }
                }
                if (!b) {
                    class_0002.method_0097();
                    this.method_0103(5);
                    if (this.field_0110 == 4) {
                        this.method_0085();
                    }
                    if (cGame.field_0218[5] == 3 && this.field_0126 <= cGame.field_0419) {
                        this.method_0067(3, -1);
                    }
                }
                return true;
            }
            if (class_0002.field_0102 == 4) {
                if (class_0002.field_0063 == 4 && class_0002.field_0085 <= 0) {
                    this.field_0085 = 0;
                    this.method_0104(6, true);
                    if (this.field_0110 == 4) {
                        this.method_0085();
                    }
                    cGame.method_0537();
                    class_0002.method_0097();
                    cGame.method_0451(1600, 0, 1, 2);
                    return true;
                }
                return false;
            }
            else if (class_0002.field_0102 == 102) {
                if (class_0002.field_0065 != this.field_0065 && class_0002.field_0105 <= 8192) {
                    this.method_0103(12);
                    if (this.field_0110 == 4) {
                        this.method_0085();
                    }
                    return true;
                }
                return false;
            }
            else if (class_0002.field_0102 == 101) {
                if (this.field_0110 == 4) {
                    class_0002.method_0097();
                    return true;
                }
                boolean b2 = false;
                final class_0002[] field_414 = cGame.field_0413;
                for (int j = 0; j < field_414.length; ++j) {
                    if (field_414[j].field_0062 && field_414[j].field_0065 == this.field_0065 && field_414[j].field_0102 == 1 && field_414[j].field_0063 == 2) {
                        field_414[j].method_0097();
                        class_0002.method_0103(5);
                        b2 = true;
                        break;
                    }
                }
                if (!b2) {
                    class_0002.method_0097();
                    this.method_0103(7);
                }
                return true;
            }
        }
        return false;
    }
    
    final boolean method_0107(final class_0002 class_0002) {
        if (this.method_0105(this, class_0002)) {
            this.method_0103(5);
            class_0002.method_0103(5);
            return true;
        }
        return false;
    }
    
    final boolean method_0108(final class_0002 class_0002) {
        if (this.method_0105(this, class_0002)) {
            if (class_0002.field_0060 == 3 || class_0002.field_0060 == 6) {
                if (class_0002.field_0085 - 400 < 0) {
                    this.method_0103(7);
                    return true;
                }
            }
            else if (class_0002.field_0060 == 4) {
                if (this.field_0110 == 4) {
                    class_0002.method_0097();
                    return false;
                }
                this.method_0084(5, 12288);
                this.method_0090();
                return true;
            }
            else if (class_0002.field_0060 == 5) {
                this.method_0103(10);
                return true;
            }
        }
        return false;
    }
    
    private static class_0002 method_0109(final class_0002 class_0002, final class_0002 class_3) {
        if (class_0002.field_0060 == 0 && class_0002.field_0106 > 0 && class_0002.field_0109) {
            return class_0002;
        }
        if (class_3.field_0060 == 0 && class_3.field_0106 > 0 && class_3.field_0109) {
            return class_3;
        }
        if (class_0002.field_0066[0] > class_3.field_0066[0]) {
            return class_0002;
        }
        return class_3;
    }
    
    final boolean method_0110(final class_0002 class_0002) {
        final boolean b = (this.field_0061 & 0x2) != 0x0;
        final boolean b2 = (class_0002.field_0061 & 0x2) != 0x0;
        if ((b && !b2) || (!b && b2)) {
            return false;
        }
        if (!method_0105(this, class_0002)) {
            return false;
        }
        if (this.field_0110 == 4) {
            class_0002.method_0102(14, (this.field_0081 > class_0002.field_0081) ? 2 : 1);
            return true;
        }
        if (class_0002.field_0110 == 4) {
            this.method_0102(14, (this.field_0081 > class_0002.field_0081) ? 2 : 1);
            return true;
        }
        class_0002 method_106;
        class_0002 class_3;
        if ((method_106 = method_0109(this, class_0002)) == this) {
            class_3 = class_0002;
        }
        else {
            class_3 = this;
        }
        if (class_3.field_0110 == 1 && method_106.field_0110 != 1) {
            final class_0002 class_4 = class_3;
            class_3 = method_106;
            method_106 = class_4;
        }
        if (method_106.field_0110 != 1) {
            int n = 0;
            int n2 = 0;
            if (method_106.field_0060 == 0 && method_106.field_0106 > 0 && method_106.field_0109) {
                n2 = 500;
            }
            else if (method_106.field_0066[0] > class_3.field_0066[0]) {
                n2 = Math.abs(method_106.field_0066[0] - class_3.field_0066[0]) * 100;
            }
            else if (method_106.field_0066[0] == class_3.field_0066[0]) {
                n2 = 300;
                n = 300;
            }
            if (n2 > 500) {
                n2 = 500;
            }
            if (n2 < 300) {
                n2 = 300;
            }
            if (class_3.field_0060 == 0) {
                n2 = 83 * n2 >> 7;
            }
            class_3.method_0101(1, n2, (class_3.field_0082 > method_106.field_0082) ? 1 : 2, false);
            method_106.method_0101(1, n, (class_3.field_0082 <= method_106.field_0082) ? 1 : 2, false);
        }
        else {
            class_3.method_0104(13, true);
        }
        int n3 = method_106.field_0094;
        if (method_106.field_0094 < class_3.field_0094) {
            n3 = class_3.field_0094;
        }
        if (method_106.field_0082 > class_3.field_0082) {
            class_3.field_0081 = method_106.field_0081 - n3 - 40;
        }
        else {
            class_3.field_0081 = method_106.field_0081 + n3 + 40;
        }
        class_3.field_0082 = class_3.field_0081;
        if (cGame.field_0218[5] == 3 && class_3.field_0126 <= cGame.field_0419) {
            class_3.method_0067(6, method_106.field_0065);
        }
        return true;
    }
    
    final void method_0111(final int n) {
        if ((this.field_0061 & 0x10) != 0x0) {
            return;
        }
        final int n2 = this.field_0094 >> 1;
        final int n3;
        final boolean b = (n3 = (cGame.field_0322[this.field_0079] & 0xC)) == 12 || n3 == 8;
        final boolean b2 = n3 == 12 || n3 == 4;
        int n4 = 128;
        if (b || b2) {
            n4 = (cGame.field_0323[this.field_0079] & 0xFF00) >> 8;
        }
        final int n6;
        final int n5 = -(n6 = n4 * cGame.field_0311 >> 7) + n2;
        final int n7 = n6 - n2;
        if (this.field_0081 < n5 && b) {
            this.field_0081 = n5 + n2;
            this.method_0099(2, 1);
            return;
        }
        if (this.field_0081 > n7 && b2) {
            this.field_0081 = n7 - n2;
            this.method_0099(2, 2);
            return;
        }
        int n8;
        int n9;
        if (this.field_0081 == this.field_0082) {
            n8 = this.field_0081 - n2;
            n9 = this.field_0081 + n2;
        }
        else if (this.field_0081 > this.field_0082) {
            n8 = this.field_0082 - n2;
            n9 = this.field_0081 + n2;
        }
        else {
            n8 = this.field_0081 - n2;
            n9 = this.field_0082 + n2;
        }
        for (int field_0432 = cGame.field_0364[this.field_0079] & 0x7FF, n10 = cGame.field_0364[this.field_0079] >> 11, i = field_0432; i < field_0432 + n10; ++i) {
            final short n11;
            if ((n11 = cGame.field_0363[i]) != 0) {
                final short n13;
                final int n12 = (n13 = n11) & 0x7000;
                final int n14 = n13 & 0x800;
                final int n15 = n13 & 0x7FF;
                if (n12 == 20480) {
                    final int n17;
                    final int n16 = ((n17 = cGame.field_0351[n15]) & 0x7F) >> 0;
                    final int n18 = (n17 & 0x3F80) >> 7;
                    final int length = cGame.field_0350[n15].length;
                    if (n16 >= 0 && n16 <= length) {
                        this.method_0094(cGame.field_0350[n15][n16], n14, n8, n9, n2);
                    }
                    if (n18 >= 0 && n18 <= length) {
                        this.method_0094(cGame.field_0350[n15][n18], n14, n8, n9, n2);
                    }
                }
                else if (n13 == 4096 && this.field_0083 < 256) {
                    final int method_0478 = cGame.method_0478(this.field_0079, n13);
                    if (this.field_0081 - n2 < -method_0478 && this.field_0081 < 0) {
                        this.method_0099(2, 1);
                    }
                    else if (this.field_0081 > method_0478 - n2 && this.field_0081 > 0) {
                        this.method_0099(2, 2);
                    }
                }
                else if (n13 == 4097 || (n13 == 4096 && this.field_0083 >= 256) || (n13 == 4098 && this.field_0083 < 170)) {
                    final int method_479 = cGame.method_0478(this.field_0079, n13);
                    if (this.field_0081 > method_479 - n2 && this.field_0081 > 0) {
                        this.field_0081 = method_479 - n2;
                        this.method_0099(2, 2);
                    }
                    else if (this.field_0081 - n2 < -method_479 && this.field_0081 < 0) {
                        this.field_0081 = -method_479 + n2;
                        this.method_0099(2, 1);
                    }
                }
                else if (n12 == 16384 && (this.field_0060 == 0 || this.field_0060 == 1)) {
                    final int n19 = cGame.field_0361[n15] & 0xFF;
                    final short n20 = cGame.field_0362[n15];
                    final short n21 = cGame.field_0386[n19];
                    final short n22 = cGame.field_0387[n19];
                    boolean b3 = false;
                    if (this.field_0083 - n2 < n22 && method_0096(this.field_0081 - n2, this.field_0081 + n2, n20 - (n21 >> 1), n20 + (n21 >> 1))) {
                        b3 = true;
                    }
                    if (b3) {
                        if ((cGame.field_0388[n19] & 0x1) != 0x0) {
                            this.method_0093((cGame.field_0389[n19][0] << 12) / 1000, cGame.field_0389[n19][1]);
                        }
                        if ((cGame.field_0388[n19] & 0x2) != 0x0) {
                            this.method_0091(true, true);
                        }
                        if ((cGame.field_0388[n19] & 0x4) != 0x0) {
                            this.method_0092();
                        }
                        if ((cGame.field_0388[n19] & 0x20) != 0x0 && this.field_0060 == 0) {
                            this.method_0091(true, true);
                        }
                    }
                }
                else if ((n12 == 12288 || n12 == 24576) && (this.field_0060 == 0 || this.field_0060 == 1 || (this.field_0060 == 2 && n12 != 24576)) && cGame.field_0365[i] == 0) {
                    if ((cGame.field_0363[i] & 0x8000) == 0x0) {
                        final int n23 = cGame.field_0361[n15] & 0xFF;
                        final int n24 = cGame.field_0362[n15] + cGame.method_0481(n23);
                        if (cGame.field_0353[n23] + cGame.method_0482(n23, cGame.field_0209) >= 0) {
                            final int n25 = cGame.field_0354[n23];
                            if (this.field_0083 - this.field_0072 <= n25 >> 1) {
                                final short n26;
                                if (((n26 = cGame.field_0355[n23]) & 0x1) != 0x0 && method_0096(this.field_0081 - n2, this.field_0081 + n2, n24 - (n25 >> 1), n24 + (n25 >> 1))) {
                                    if (n12 == 24576) {
                                        if (this.field_0102 != -1 || this.field_0105 > 0) {
                                            continue;
                                        }
                                        this.field_0105 = 8192;
                                    }
                                    if ((n26 & 0x1000) != 0x0 && (this.field_0060 == 0 || this.field_0060 == 1)) {
                                        cGame.field_0432 = field_0432;
                                        cGame.field_0433 = 3276;
                                    }
                                    if ((n26 & 0x2) != 0x0) {
                                        if ((n26 & 0x20) != 0x0) {
                                            cGame.field_0365[i] = 12288;
                                        }
                                        else {
                                            final short[] field_433 = cGame.field_0363;
                                            final int n27 = i;
                                            field_433[n27] |= 0xFFFF8000;
                                        }
                                    }
                                    if ((n26 & 0x8) != 0x0 || (n26 & 0x10) != 0x0) {
                                        if ((cGame.field_0356[n23] & 0x1F) == 0x7) {
                                            if (this.field_0060 == 2) {
                                                final short[] field_434 = cGame.field_0363;
                                                final int n28 = i;
                                                field_434[n28] |= (short)32768;
                                                cGame.field_0423[cGame.field_0425] = 32768;
                                                cGame.field_0424[cGame.field_0425] = (short)i;
                                                ++cGame.field_0425;
                                            }
                                            if (this.field_0110 != 1) {
                                                this.method_0100(4);
                                            }
                                        }
                                        else if ((cGame.field_0356[n23] & 0x1F) == 0x10) {
                                            this.method_0100(11);
                                        }
                                        else if ((cGame.field_0356[n23] & 0x1F) == 0xD) {
                                            if (this.field_0110 != 1) {
                                                this.method_0100(10);
                                            }
                                        }
                                        else if (this.field_0110 != 1) {
                                            this.method_0100(7);
                                        }
                                    }
                                    else if ((cGame.field_0356[n23] & 0x1F) == 0xF) {
                                        this.method_0100(7);
                                    }
                                    else if ((cGame.field_0356[n23] & 0x1F) == 0x11) {
                                        this.method_0100(7);
                                    }
                                    else if ((n26 & 0x2) == 0x0) {
                                        int n29;
                                        if (n24 >= 0) {
                                            this.field_0081 = n24 - (n25 >> 1) - n2;
                                            n29 = 2;
                                        }
                                        else {
                                            this.field_0081 = n24 + (n25 >> 1) + n2;
                                            n29 = 1;
                                        }
                                        this.method_0099(2, n29);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void method_0112() {
        this.field_0090 = 0;
        this.field_0091 = 0;
        this.field_0093 = 0;
    }
    
    final boolean method_0113(final int n) {
        final int n2;
        if ((n2 = (cGame.field_0372[n] * this.field_0083 >> 12) + cGame.field_0369[n]) <= 0) {
            return false;
        }
        final int n3 = (cGame.field_0371[n] * this.field_0083 >> 12) + this.field_0081 + cGame.field_0368[n];
        final int n4 = (cGame.field_0373[n] * this.field_0083 >> 12) + cGame.field_0370[n];
        final int n67 = cGame.field_0263 / n2;
        final int field_137 = 88 + (n3 * n67 >> 12);
        final int field_138 = 110 - (n4 * n67 >> 12);
        int field_139;
        if (this.field_0085 == 0) {
            field_139 = field_138;
        }
        else {
            field_139 = 110 - ((n4 + this.field_0085) * n67 >> 12);
        }
        final int field_140 = 3481600 / n2;
        this.field_0132 = field_137;
        this.field_0133 = field_139;
        this.field_0135 = field_138;
        this.field_0134 = field_140;
        this.field_0136 = n67;
        return true;
    }
    
    static boolean method_0114(final class_0000 class_0000, final int n, final int n2, final int n3, final int n4, final int n5) {
        boolean b = false;
        final int method_0009;
        int n6;
        if ((n6 = (method_0009 = class_0000.method_0009(n)) * (n4 * n5 >> 12) >> 12) > method_0009 - 1) {
            n6 = method_0009 - 1;
            b = true;
        }
        class_0000.method_0014(cGame.field_0179, n, n6, n2, n3, 0, 0, 0);
        return b;
    }
    
    final void method_0115() {
        final int n = this.field_0132 + this.field_0096;
        final int n2 = this.field_0133 + this.field_0097;
        int n3;
        if (this.field_0077 == 0 && (this.field_0061 & 0x1) != 0x0) {
            n3 = 0;
        }
        else {
            n3 = this.field_0077 + 5;
        }
        if (this.method_0120(n, n2)) {
            return;
        }
        cGame.field_0238[12].method_0014(cGame.field_0179, 7, 0, n, this.field_0135, 0, 0, 0);
        if ((this.field_0061 & 0x20) != 0x0 && this.field_0077 == 0) {
            n3 = 10;
        }
        if (cGame.field_0218[5] == 3 && cGame.field_0254 > 0) {
            method_0114(cGame.field_0238[26], 0, n, n2, 4096 - cGame.field_0254, 4096);
        }
        this.method_0125(n, n2);
        this.method_0118(this.method_0123(n3), n, n2, field_0091);
        if (this.field_0090 != 0) {
            this.method_0117(n, n2);
        }
        if (this.field_0110 == 5) {
            method_0196(n, n2 + 2, 4096);
        }
        if (!cGame.field_0417 && cGame.field_0226 && cGame.field_0227 > 0L) {
            int n4;
            if (this.field_0120 == 8) {
                n4 = 12;
            }
            else {
                n4 = 11;
            }
            final int n5;
            int n6;
            int n7;
            if ((n5 = (int)(cGame.field_0186 - cGame.field_0227)) < 1000) {
                n6 = (n5 << 12) / 1000;
                n7 = 4096;
            }
            else {
                n6 = ((n5 - 1000) % 500 << 12) / 1000;
                n7 = 2048;
            }
            method_0114(cGame.field_0238[12], n4, n, n2, n6, 16777216 / n7);
        }
        this.method_0128(n, n2);
        if (this.field_0070 > 0 && this.field_0090 == 0 && (this.field_0061 & 0x2) == 0x0 && this.field_0110 != 4) {
            this.method_0121(n, n2);
            this.method_0122(n, n2);
        }
        if (this.field_0070 > 0 && this.field_0110 != 4) {
            this.method_0124(n, n2);
        }
        if (this.field_0090 == 4) {
            method_0116(88, 101);
        }
        if (this.field_0090 == 6) {
            method_0114(cGame.field_0238[17], 0, n, n2, cGame.field_0343[this.field_0090] - field_0091, cGame.field_0344[this.field_0090]);
        }
    }
    
    private static void method_0116(final int n, final int n2) {
        cGame.field_0179.setColor(16777215);
        for (int i = 42; i <= 2048; i += 170) {
            cGame.field_0179.drawLine(n, n2, n + (153 * class_0001.field_0047[i & 0x7FF] >> 12), n2 + (153 * class_0001.field_0047[512 - i & 0x7FF] >> 12));
        }
        int n3 = n;
        int n4 = n2;
        int j = 10;
        int method_0039 = 0;
        int n5 = 42;
        while (j < 153) {
            n5 += 170;
            final int n6 = ++j - method_0039;
            method_0039 = class_0001.method_0039(0, 2);
            j = n6 + method_0039;
            final int n7 = n + (j * class_0001.field_0047[n5 & 0x7FF] >> 12);
            final int n8 = n2 + (j * class_0001.field_0047[512 - n5 & 0x7FF] >> 12);
            cGame.field_0179.drawLine(n3, n4, n7, n8);
            n3 = n7;
            n4 = n8;
        }
    }
    
    private void method_0117(final int n, final int n2) {
        int n3 = -1;
        if ((this.field_0061 & 0x2) != 0x0 || (this.field_0061 & 0x10) != 0x0) {
            return;
        }
        if (this.field_0093 == 1) {
            n3 = 16;
        }
        else if (this.field_0093 == 2) {
            n3 = 15;
        }
        if (this.field_0090 == 5) {
            n3 = 13;
        }
        else if (this.field_0090 == 6) {
            n3 = 10;
        }
        else if (this.field_0090 == 9) {
            n3 = 17;
        }
        else if (this.field_0090 == 10) {
            n3 = 13;
        }
        if (n3 >= 0) {
            method_0114(cGame.field_0238[12], n3, n, n2, cGame.field_0343[this.field_0090] - this.field_0091, cGame.field_0344[this.field_0090]);
        }
    }
    
    private void method_0118(final int n, final int n2, int n3, final int n4) {
        if (this.field_0110 == 4) {
            this.method_0119(n2, n3);
            return;
        }
        if (this.field_0091 > 0) {
            method_0114(cGame.field_0238[this.field_0118], n, n2, n3, cGame.field_0343[this.field_0090] - n4, cGame.field_0344[this.field_0090]);
            method_0114(cGame.field_0238[field_0119], n, n2, n3, cGame.field_0343[this.field_0090] - n4, cGame.field_0344[this.field_0090]);
            if (this.field_0120 != -1) {
                method_0114(cGame.field_0238[this.field_0120], n, n2, n3, cGame.field_0343[this.field_0090] - n4, cGame.field_0344[this.field_0090]);
            }
        }
        else {
            if (this.field_0110 == 3) {
                if (this.field_0111 <= 9625 && this.field_0111 > 9216) {
                    n3 += -20 - -20 * ((this.field_0111 - 9216) / 409);
                }
                else if (this.field_0111 <= 2662 && this.field_0111 > 2253) {
                    n3 += -20 * ((this.field_0111 - 2253) / 409);
                }
                else if (this.field_0111 <= 9216 && this.field_0111 > 2662) {
                    return;
                }
            }
            final int n5 = (int)(cGame.field_0194 % 1024L);
            method_0114(cGame.field_0238[this.field_0118], n, n2, n3, 1024 - n5, 16384);
            method_0114(cGame.field_0238[field_0119], n, n2, n3, 1024 - n5, 16384);
            if (this.field_0120 != -1) {
                method_0114(cGame.field_0238[this.field_0120], n, n2, n3, 1024 - n5, 16384);
            }
        }
    }
    
    private void method_0119(final int n, final int n2) {
        method_0114(cGame.field_0238[20], 2 + this.field_0077 * 2 / 4, n, n2, this.field_0111 % 819, 20485);
    }
    
    private boolean method_0120(final int n, final int n2) {
        int n3 = -1;
        int n4 = -1;
        int n5 = -1;
        if ((this.field_0061 & 0x10) == 0x0) {
            return false;
        }
        boolean b = false;
        final int n8;
        int n6;
        if ((n8 = this.field_0160) == 0) {
            if ((n6 = cGame.field_0338[cGame.field_0321[this.field_0079]]) == 15) {
                n3 = n6;
                n4 = 14;
            }
            else {
                n5 = n6;
                n6 = -1;
            }
            b = true;
        }
        else if (n8 == 1) {
            n6 = 18;
        }
        else if (n8 == 2) {
            n6 = 17;
        }
        else {
            n6 = 16;
            n3 = 16;
        }
        final int n7 = 16777216 / cGame.field_0347[n8];
        if (n6 >= 0) {
            method_0114(cGame.field_0238[this.field_0118], n6, n, n2, cGame.field_0347[n8] - this.field_0159, n7);
        }
        if (n3 >= 0) {
            method_0114(cGame.field_0238[this.field_0119], n3, n, n2, cGame.field_0347[n8] - this.field_0159, n7);
        }
        if (n4 >= 0) {
            method_0114(cGame.field_0238[12], n4, n, n2, cGame.field_0347[n8] - this.field_0159, n7);
        }
        if (n5 >= 0) {
            method_0114(cGame.field_0238[13], n5, n, n2, cGame.field_0347[n8] - this.field_0159, n7);
        }
        if (!b) {
            method_0114(cGame.field_0238[11], 0, n, n2, cGame.field_0347[n8] - this.field_0159, n7);
            method_0114(cGame.field_0238[11], 1, n, n2, cGame.field_0347[n8] - this.field_0159, n7);
        }
        return true;
    }
    
    private void method_0121(final int n, final int n2) {
        if ((this.field_0061 & 0x12) != 0x0 || (this.field_0061 & 0x80) != 0x0 || Math.abs(this.field_0077) != 4) {
            return;
        }
        int n3;
        if ((this.field_0061 & 0x200) != 0x0 || (this.field_0073 > 15 && (this.field_0061 & 0x4) == 0x0)) {
            n3 = ((this.field_0077 > 0) ? 20 : 19);
        }
        else {
            n3 = ((this.field_0077 > 0) ? 9 : 8);
        }
        cGame.field_0238[12].method_0014(cGame.field_0179, n3, cGame.field_0195 & 0x1, n, n2, 0, 0, 0);
    }
    
    private void method_0122(final int n, final int n2) {
        if (Math.abs(this.field_0077) >= 4) {
            return;
        }
        int n3 = 0;
        final int abs = Math.abs(this.field_0081);
        for (int i = 0; i < 3; ++i) {
            final short n4 = cGame.field_0335[i][cGame.field_0321[this.field_0079]];
            if (abs < n3 || abs > n3 + n4) {
                n3 += n4;
            }
            else {
                n3 += n4;
                int n5 = -1;
                if (cGame.field_0334[i][cGame.field_0321[this.field_0079]] > 0 || (this.field_0061 & 0x80) != 0x0) {
                    n5 = 3 + this.field_0077;
                }
                if (n5 > 0) {
                    cGame.field_0238[14].method_0014(cGame.field_0179, n5, cGame.field_0195 % cGame.field_0238[14].method_0009(n5), n, n2 + (((this.field_0061 & 0x1) != 0x0) ? 3 : 0), 0, 0, 0);
                }
            }
        }
    }
    
    private int method_0123(int n) {
        if (this.field_0090 == 6 || this.field_0090 == 12) {
            n = 14;
        }
        else if (this.field_0090 == 5) {
            n = 11;
        }
        else if (this.field_0090 == 7) {
            n = 13;
        }
        else if (this.field_0090 == 14) {
            n = 13;
        }
        else if (this.field_0090 == 13) {
            n = 12;
        }
        else if (this.field_0090 == 9 || this.field_0090 == 10) {
            n = 13;
            if (cGame.field_0195 % cGame.field_0409.length == this.field_0065) {
                cGame.method_0532(this.field_0132 + class_0001.method_0039(0, 30) - 15, this.field_0133, this.field_0132 + class_0001.method_0039(0, 30) - 15, this.field_0133 - 30, false);
            }
        }
        return n;
    }
    
    private void method_0124(final int n, final int n2) {
        if (!cGame.field_0417) {
            return;
        }
        if (Math.abs(this.field_0077) == 4 && this.field_0106 > 1228) {
            return;
        }
        if (this.field_0106 <= 1228 || this.field_0069 != 2 || this.field_0090 != 0) {
            return;
        }
        if (this.field_0077 == 0) {
            method_0114(cGame.field_0238[12], (this.field_0120 == 8) ? 12 : 11, n, n2, this.field_0106 % 500, 33554);
        }
        final int n3 = 3 + this.field_0077;
        cGame.field_0238[12].method_0014(cGame.field_0179, n3, cGame.field_0195 % cGame.field_0238[12].method_0009(n3), n, n2, 0, 0, 0);
    }
    
    private void method_0125(final int n, int n2) {
        if (this.field_0110 == 3) {
            n2 -= 20;
            if (this.field_0111 > 9625) {
                method_0114(cGame.field_0238[21], 0, n, n2, 2253 - (this.field_0111 - 9625), 7446);
                return;
            }
            if (this.field_0111 > 9216) {
                method_0114(cGame.field_0238[21], 1, n, n2, 409 - (this.field_0111 - 9216), 41020);
                return;
            }
            if (this.field_0111 > 6963) {
                method_0114(cGame.field_0238[21], 2, n, n2, 2253 - (this.field_0111 - 6963), 7446);
                return;
            }
            if (this.field_0111 > 4915) {
                return;
            }
            if (this.field_0111 > 2662) {
                method_0114(cGame.field_0238[21], 0, n, n2, 2253 - (this.field_0111 - 2662), 7446);
                return;
            }
            if (this.field_0111 > 2253) {
                method_0114(cGame.field_0238[21], 1, n, n2, 409 - (this.field_0111 - 2253), 41020);
                return;
            }
            if (this.field_0111 > 0) {
                method_0114(cGame.field_0238[21], 2, n, n2, 2253 - (this.field_0111 - 0), 7446);
            }
        }
    }
    
    final void method_0126() {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        final int field_92 = this.field_0132;
        final int n4 = this.field_0133 + this.field_0098;
        int min = Math.min(this.field_0134, 4096);
        final int field_93 = this.field_0136;
        int n5 = 0;
        if (this.field_0090 == 6 || this.field_0090 == 12) {
            final int n6 = cGame.field_0343[this.field_0090] >> 3;
            n2 = class_0001.method_0041(field_0091, 800 * field_93 >> 12, cGame.field_0343[this.field_0090]);
            final int n7 = cGame.field_0343[this.field_0090] >> 1;
            if (field_0091 <= n7) {
                n3 = class_0001.method_0041(field_0091, 300 * field_93 >> 12, n7);
            }
            else {
                n3 = -class_0001.method_0041(field_0091 - n7, 300 * field_93 >> 12, n7);
            }
            if (field_0091 > n6 * 6 && field_0091 <= n6 * 7) {
                n5 = 2;
            }
            else if (field_0091 > n6 * 5 && field_0091 <= n6 * 6) {
                n5 = 1;
            }
            else if (field_0091 > n6 * 4 && field_0091 <= n6 * 5) {
                n = 1;
            }
            else if (field_0091 > n6 * 3 && field_0091 <= n6 * 4) {
                n5 = 1;
                n = 2;
            }
        }
        else if (this.field_0090 == 9 || this.field_0090 == 10 || this.field_0090 == 7 || this.field_0090 == 14 || this.field_0090 == 13) {
            final int n8 = cGame.field_0343[this.field_0090] >> 3;
            n2 = class_0001.method_0041(field_0091, 300 * field_93 >> 12, cGame.field_0343[this.field_0090]);
            if (field_0091 <= cGame.field_0343[this.field_0090] >> 1) {
                n3 = -class_0001.method_0041(field_0091, 300 * field_93 >> 12, cGame.field_0343[this.field_0090] >> 1);
            }
            else {
                n3 = class_0001.method_0041(field_0091 - (cGame.field_0343[this.field_0090] >> 1), 300 * field_93 >> 12, cGame.field_0343[this.field_0090] >> 1);
            }
            if (field_0091 > n8 * 6 && field_0091 <= n8 * 7) {
                n5 = 2;
            }
            else if (field_0091 > n8 * 5 && field_0091 <= n8 * 6) {
                n5 = 1;
            }
            else if (field_0091 > n8 * 4 && field_0091 <= n8 * 5) {
                n = 1;
            }
            else if (field_0091 > n8 * 3 && field_0091 <= n8 * 4) {
                n5 = 1;
                n = 2;
            }
        }
        if (this.field_0090 == 9 && cGame.field_0195 % cGame.field_0409.length == this.field_0065) {
            cGame.method_0532(field_92 + class_0001.method_0039(0, 30) - 15, n4, field_92 + class_0001.method_0039(0, 30) - 15, n4 - 30, false);
        }
        if ((this.field_0061 & 0x10) == 0x0) {
            this.method_0127(this.field_0100, this.field_0099, n5, min, field_92 + n3, n4 - n2, n);
        }
        if (this.field_0090 == 6) {
            int n9;
            if ((n9 = 2 - (3 * Math.min(min, 4096) - 1 >> 12) - 1) < 0) {
                n9 = 0;
            }
            method_0114(cGame.field_0238[12], 10, field_92, n4, cGame.field_0343[this.field_0090] - field_0091, cGame.field_0344[this.field_0090]);
            method_0114(cGame.field_0238[17], n9, field_92, n4, cGame.field_0343[this.field_0090] - field_0091, cGame.field_0344[this.field_0090]);
        }
        else if (this.field_0090 == 5) {
            method_0114(cGame.field_0238[12], 13, field_92, n4, cGame.field_0343[this.field_0090] - field_0091, cGame.field_0344[this.field_0090]);
        }
        else if (this.field_0090 == 9) {
            method_0114(cGame.field_0238[12], 17, field_92, n4, cGame.field_0343[this.field_0090] - field_0091, cGame.field_0344[this.field_0090]);
        }
        if (this.field_0110 == 5) {
            method_0196(field_92, n4 + 2, min);
        }
        if ((this.field_0061 & 0x10) == 0x0) {
            this.method_0128(field_92, n4);
        }
        if (!this.field_0107 && this.field_0106 > 1228 && this.field_0069 == 2 && this.field_0090 == 0) {
            if ((cGame.field_0195 & 0x1) == 0x0) {
                min >>= 1;
            }
            cGame.method_0215(2, 0, min, field_92, n4, 0);
        }
    }
    
    private void method_0127(final int n, int n2, final int n3, int min, final int n4, final int n5, final int n6) {
        if (this.field_0110 == 4) {
            cGame.method_0215(7, 0, min, n4, n5, 0);
            return;
        }
        if (this.field_0111 > 0 && this.field_0110 == 2) {
            n2 = 4;
        }
        int height = 0;
        if (n6 == 1) {
            final int length = cGame.field_0241[n][n3].length;
            min = Math.min(min, 4096);
            height = cGame.field_0241[n][n3][length * min - 1 >> 12].getHeight();
        }
        cGame.method_0215(n, n3, min, n4, n5 - height, n6);
        if (n3 != 1 && n3 != 2) {
            cGame.method_0215(n2, n3, min, n4, n5 + height, n6);
            if (this.field_0120 != -1) {
                cGame.method_0215(this.field_0101, n3, min, n4, n5 + height, n6);
            }
        }
    }
    
    private void method_0128(final int n, final int n2) {
        if (this.field_0110 == 1) {
            method_0114(cGame.field_0238[22], 0, n, n2, this.field_0111 % 1638, 10242);
        }
    }
    
    final void method_0129() {
        final int field_133 = this.field_0133;
        final int field_134 = this.field_0134;
        int n = 0;
        int n2 = 1;
        boolean b = false;
        int n3 = 0;
        if (this.field_0102 == 105) {
            n = (((this.field_0063 != 2 || cGame.field_0409[this.field_0065].field_0081 <= this.field_0081) && this.field_0063 != 6) ? 1 : 0);
            n2 = 5;
        }
        else if (this.field_0102 == 106) {
            n = 2;
            n2 = 5;
        }
        else if (this.field_0102 == 107) {
            n = 3;
            n2 = 5;
        }
        else if (this.field_0102 == 1) {
            n = 0;
            if (this.field_0063 == 0) {
                b = true;
            }
        }
        else if (this.field_0102 == 4) {
            int field_135 = 0;
            n = 2;
            final class_0002 class_0002;
            if ((this.field_0063 == 3 || this.field_0063 == 4) && this.field_0064 >= 0 && (class_0002 = cGame.field_0409[this.field_0064]).field_0137) {
                int i = (this.field_0063 == 3) ? (class_0002.field_0133 * this.field_0085 / 3000) : class_0002.field_0133;
                if (this.field_0063 == 4 && i > this.field_0133) {
                    field_135 = this.field_0133;
                }
                while (i >= field_135) {
                    cGame.field_0238[10].method_0015(cGame.field_0179, 0, class_0002.field_0132, i, ((cGame.field_0195 & 0x1) == 0x0) ? 1 : 0, 0, 0);
                    i -= 9;
                }
                if (this.field_0063 == 4) {
                    n3 = 1;
                }
            }
        }
        else if (this.field_0102 == 101) {
            n = 1;
        }
        else if (this.field_0102 == 102) {
            if (this.field_0105 > 8192) {
                final int min = Math.min(field_134, 4096);
                cGame.method_0215(6, 0, min, field_0132, field_133, 0);
                if (this.field_0105 % 819 > 409) {
                    cGame.method_0215(6, 1, min, field_0132, field_133, 0);
                }
            }
            else {
                int n4;
                if ((n4 = 2 - (3 * Math.min(field_134, 4096) - 1 >> 12) + 3 - 1) < 2) {
                    n4 = 2;
                }
                method_0114(cGame.field_0238[17], n4, field_0132, field_133, 8192 - this.field_0105, 2048);
            }
            return;
        }
        if (this.field_0090 == 5) {
            method_0114(cGame.field_0238[12], 13, field_0132, field_133, cGame.field_0343[this.field_0090] - this.field_0091, cGame.field_0344[this.field_0090]);
            return;
        }
        cGame.method_0215(n2, n, field_134, field_0132, field_133, n3);
        if (b) {
            final int min2 = Math.min(field_134, 4096);
            cGame.field_0238[12].method_0014(cGame.field_0179, 21, cGame.field_0195 & 0x1, field_0132, field_133, 0, 0, 0);
            cGame.method_0215(1, 3, min2, field_0132, field_133, 0);
        }
    }
    
    private int method_0130() {
        return cGame.field_0311 - (this.field_0094 >> 1);
    }
    
    private boolean method_0131() { return this.field_0081 > method_0130() || this.field_0081 < -method_0130(); }
    
    private boolean method_0132() {
        boolean b = false;
        final byte b2 = cGame.field_0321[this.field_0079];
        final short n;
        if (((n = cGame.field_0333[b2]) & 0x2) != 0x0 || (n & 0x4) != 0x0) {
            final short n2 = cGame.field_0339[b2];
            final int n3 = this.field_0094 >> 1;
            if (n2 == 0) {
                return true;
            }
            final int n4 = n2 + n3;
            if (this.field_0081 > n4 && (n & 0x2) != 0x0) {
                b = true;
            }
            if (this.field_0081 < -n4 && (n & 0x4) != 0x0) {
                b = true;
            }
        }
        return b;
    }
    
    final void method_0133() {
        if (this.field_0090 != 0 || (this.field_0061 & 0x2) != 0x0) {
            return;
        }
        if ((this.field_0061 & 0x10) != 0x0) {
            return;
        }
        if (this.method_0131()) {
            this.field_0061 |= 0x4;
        }
        else {
            this.field_0061 &= 0xFFFFFFFB;
        }
        if (this.method_0132() && (this.field_0061 & 0x10) == 0x0) {
            this.method_0134();
            this.field_0106 = 0;
            this.field_0108 = false;
            this.field_0070 = 0;
            this.field_0102 = -1;
            this.field_0104 = 0;
            this.method_0090();
            if (this.field_0110 == 4) {
                this.method_0085();
            }
        }
    }
    
    private void method_0134() {
        this.field_0077 = 0;
        this.field_0061 |= 0x10;
        this.field_0160 = 0;
        this.field_0159 = cGame.field_0347[this.field_0160];
        this.field_0162 = this.field_0081;
        this.field_0161 = this.method_0163();
    }
    
    private void method_0135(final int n) {
        if (this.field_0159 != 0) {
            if (this.field_0160 == 2) {
                this.field_0081 = this.field_0162 * this.field_0159 / cGame.field_0347[this.field_0160];
                this.method_0171(this.field_0161 * n / cGame.field_0347[this.field_0160]);
            }
            this.field_0159 = Math.max(0, this.field_0159 - n);
            return;
        }
        if (this.field_0160 + 1 == 4) {
            this.field_0061 &= 0xFFFFFFEF;
            this.method_0160(this.field_0079, this.field_0083, 0, true);
            return;
        }
        ++this.field_0160;
        this.field_0159 = cGame.field_0347[this.field_0160];
    }
    
    final void method_0136(final int n0, final int field_80, final int n) {
        this.field_0079 = n0;
        this.field_0083 = field_80;
        this.method_0171(n);
        this.field_0072 = this.field_0083 - this.field_0084;
    }
    
    private int method_0137(final int n, int n2, final int n3) {
        if (n3 == 0) {
            return 0;
        }
        n2 = n2 * n3 >> 12;
        if (Math.abs(this.field_0081 - n) < 0) {
            return 0;
        }
        int n4;
        if (this.field_0081 < n) {
            if (n - this.field_0081 > n2) {
                n4 = n2;
            }
            else {
                n4 = n - this.field_0081;
            }
        }
        else if (this.field_0081 - n > n2) {
            n4 = -n2;
        }
        else {
            n4 = -(this.field_0081 - n);
        }
        return (n4 << 12) / n3;
    }
    
    final void method_0138(final int n) {
        if ((this.field_0061 & 0x10) != 0x0) {
            this.method_0135(n);
            return;
        }
        if (field_0063 == -1) {
            this.field_0063 = 0;
        }
        if (cGame.field_0434 >= this.field_0065 && cGame.field_0434 < this.field_0065 + 2) {
            this.method_0159(n);
        }
        this.method_0156();
        this.method_0178(n, this.field_0075 = this.method_0137(this.method_0153(), this.field_0066[4], n), false);
        this.field_0098 ^= -1;
    }
    
    final void method_0139() {
        this.field_0138 = new short[15];
        this.field_0139 = new byte[15];
        this.field_0140 = new short[15];
        this.field_0141 = new short[15];
        this.field_0142 = new int[15];
        this.field_0143 = new byte[15];
        final int n = -1000;
        this.field_0146 = n;
        this.field_0145 = n;
        this.field_0156 = false;
        this.field_0150 = (Math.max(3000, 13000 - this.field_0149 * 2000) << 12) / 1000;
        this.field_0151 = this.field_0150;
        this.field_0153 = (this.field_0149 * 2000 << 12) / 1000;
        this.field_0152 = 0;
        this.field_0063 = 0;
        this.field_0157 = -1;
        this.field_0155 = 0;
        this.field_0154 = -1;
        this.field_0144 = -99;
    }
    
    private void method_0140() {
        this.field_0158 = 0;
        final int method_0172 = method_0172(this.field_0079, 4);
        this.field_0155 = 0;
        this.field_0154 = -1;
        this.method_0141();
        final int method_174;
        int method_173 = method_174 = method_0172(this.field_0079, -4);
        do {
            this.method_0142(method_173);
        } while ((method_173 = method_0172(method_173, 1)) != method_0172);
        for (int i = 0; i < cGame.field_0413.length; ++i) {
            final class_0002 class_0002;
            if ((class_0002 = cGame.field_0413[i]).field_0062 && class_0002.field_0065 != this.field_0065 && cGame.method_0527(class_0002.field_0079, method_174, method_0172)) {
                this.method_0143(-3000 - i, class_0002.field_0079, class_0002.field_0083, class_0002.field_0081, cGame.field_0411.field_0094, (short)2);
            }
        }
        if (cGame.field_0218[5] == 3) {
            final class_0002[] field_0428 = cGame.field_0428;
            for (int j = 0; j < field_0428.length; ++j) {
                final class_0002 class_3;
                if ((class_3 = field_0428[j]).field_0062 && cGame.method_0527(class_3.field_0079, method_174, method_0172)) {
                    this.method_0143(-2000 - j, class_3.field_0079, class_3.field_0083, class_3.field_0081, 150, (short)1);
                }
            }
        }
        this.field_0145 = this.method_0146(this.field_0146);
        if (this.field_0145 == -1000 && this.field_0063 != 0) {
            this.method_0148();
        }
    }
    
    private void method_0141() {
        final int method_0172 = method_0172(this.field_0079, -4);
        final int method_173 = method_0172(this.field_0079, 4);
        for (int i = 0; i < cGame.field_0409.length; ++i) {
            final class_0002 class_0002;
            if ((class_0002 = cGame.field_0409[i]) != this) {
                if (cGame.method_0527(class_0002.field_0079, method_0172, method_173) || i == 0) {
                    this.method_0143(-1 - i, class_0002.field_0079, class_0002.field_0083, class_0002.field_0081, class_0002.field_0094, (short)4);
                }
            }
        }
    }
    
    private void method_0142(final int n) {
        short n2 = 3;
        try {
            for (int n3 = cGame.field_0364[n] & 0x7FF, n4 = cGame.field_0364[n] >> 11, i = n3; i < n3 + n4; ++i) {
                if (cGame.field_0363[i] != 0) {
                    final int n5;
                    if ((n5 = (cGame.field_0363[i] & 0x7000)) != 16384) {
                        if (n5 != 24576) {
                            continue;
                        }
                        if (cGame.field_0365[i] > 0) {
                            continue;
                        }
                    }
                    final int n6 = cGame.field_0363[i] & 0x7FF;
                    final int n7 = cGame.field_0361[n6] & 0xFF;
                    final short n8 = cGame.field_0362[n6];
                    if (n5 == 24576) {
                        n2 = 0;
                    }
                    int n9;
                    if (n5 == 16384) {
                        if ((cGame.field_0388[n7] & 0x2) != 0x0 || (cGame.field_0388[n7] & 0x1) != 0x0) {
                            n2 = 1;
                        }
                        else {
                            n2 = 2;
                        }
                        n9 = cGame.field_0386[n7];
                    }
                    else {
                        n9 = cGame.field_0354[n7];
                    }
                    this.method_0143(i, n, 0, n8, n9, n2);
                }
            }
        }
        catch (final Throwable t) {}
    }
    
    private void method_0143(final int n, final int n2, final int n3, final int n4, final int n5, final short n6) {
        if (this.field_0158 >= 14) {
            return;
        }
        this.field_0138[this.field_0158] = (short)n;
        this.field_0139[this.field_0158] = (byte)n2;
        this.field_0140[this.field_0158] = (short)n3;
        this.field_0141[this.field_0158] = (short)n4;
        this.field_0142[this.field_0158] = n5;
        this.field_0143[this.field_0158] = (byte)n6;
        final int method_0168 = method_0168(n2, n3, this.field_0079, this.field_0083);
        if ((n6 == 4 || n6 == 5) && (Math.abs(method_0168) < Math.abs(this.field_0155) || this.field_0155 == 0)) {
            this.field_0155 = method_0168;
        }
        if (n6 == 1 && (method_0168 < this.field_0154 || this.field_0154 < 0)) {
            this.field_0154 = method_0168;
        }
        ++this.field_0158;
    }
    
    private static int method_0144(final int n) {
        return cGame.field_0361[cGame.field_0363[n] & 0x7FF] & 0xFF;
    }
    
    private int method_0145(final int n) {
        return method_0168(this.field_0139[n], this.field_0140[n], this.field_0079, this.field_0083);
    }
    
    private short method_0146(final int n) {
        for (short n2 = 0; n2 < this.field_0158; ++n2) {
            if (this.field_0138[n2] == n) {
                return n2;
            }
        }
        return -1000;
    }
    
    private void method_0147(final int n, final int n2, final int field_149) {
        this.field_0146 = (short)n;
        this.field_0145 = this.method_0146(this.field_0146);
        this.field_0148 = n2;
        this.field_0147 = field_149;
        if (this.field_0145 == -1000) {
            this.field_0063 = 0;
            this.field_0157 = -1;
        }
    }
    
    private void method_0148() {
        if (this.field_0152 > this.field_0153) {
            this.field_0151 = this.field_0150;
            this.field_0152 = 0;
            this.field_0063 = 0;
            this.field_0157 = -1;
        }
        this.method_0147(-1000, 0, 0);
    }
    
    private void method_0149() {
        int n = this.method_0153();
        final int n2 = this.field_0094 >> 1;
        if (this.field_0063 == 1 && !this.field_0156) {
            this.method_0148();
        }
        for (int i = 0; i < this.field_0158; ++i) {
            final int method_0145;
            if ((method_0145 = this.method_0145(i)) >= 0 && method_0145 <= 1024 && this.field_0143[i] != 1 && this.field_0143[i] != 0 && this.field_0143[i] != 3) {
                if (this.field_0143[i] != 4) {
                    if (n + n2 > this.field_0141[i] && n - n2 <= this.field_0141[i] + this.field_0142[i]) {
                        this.method_0147(this.field_0138[i], n2 + this.field_0142[i], -128);
                        this.field_0063 = 1;
                        n = this.method_0153();
                    }
                    if (n - n2 < this.field_0141[i] && n + n2 >= this.field_0141[i]) {
                        this.method_0147(this.field_0138[i], -this.field_0094 - n2, -128);
                        this.field_0063 = 1;
                        n = this.method_0153();
                    }
                }
            }
        }
        if (field_0063 == 1 && this.field_0063 == 0) {
            this.method_0148();
        }
    }
    
    private void method_0150() {
        int n = -1;
        int abs = 9999999;
        class_0001.method_0039(0, 3);
        if (this.field_0063 == 2 && (this.field_0146 < 0 || cGame.field_0365[method_0144(this.field_0146)] <= 0)) {
            if (!this.field_0156) {
                this.method_0148();
            }
            return;
        }
        for (int i = 0; i < this.field_0158; ++i) {
            final int method_0145;
            if ((method_0145 = this.method_0145(i)) >= 0) {
                if (method_0145 <= 1024) {
                    if (this.field_0143[i] != 1) {
                        if (this.field_0143[i] != 0) {
                            continue;
                        }
                        if (cGame.field_0365[i] > 0) {
                            continue;
                        }
                    }
                    final int n2;
                    if (Math.abs((n2 = this.method_0151(i) + this.field_0148) - this.field_0081) < abs) {
                        abs = Math.abs(n2 - this.field_0081);
                        n = i;
                    }
                }
            }
        }
        if (n >= 0) {
            this.method_0147(this.field_0138[n], (this.field_0142[n] >> 1) - (this.field_0094 >> 1), 0);
            this.field_0063 = 2;
        }
    }
    
    private int method_0151(final int n) {
        final boolean b = this.field_0143[n] == 1 || this.field_0143[n] == 2;
        return this.field_0141[n] + ((this.field_0138[n] >= 0 && !b) ? cGame.method_0481(method_0144(this.field_0138[n])) : 0);
    }
    
    private static int method_0152(final int n) {
        final byte b = cGame.field_0321[n];
        final short n2;
        if (((n2 = cGame.field_0333[b]) & 0x2) != 0x0 || (n2 & 0x4) != 0x0) {
            return cGame.field_0339[b];
        }
        return cGame.field_0311 >> 1;
    }
    
    private int method_0153() {
        int method_0152 = method_0152(this.field_0079);
        for (int i = 1; i <= 2; ++i) {
            final int method_153;
            if ((method_153 = method_0152(method_0172(this.field_0079, i))) < method_0152) {
                method_0152 = method_153;
            }
        }
        int n;
        if (this.field_0145 == -1000) {
            n = this.field_0081;
        }
        else {
            n = this.method_0151(this.field_0145) + this.field_0148;
        }
        if (n > method_0152 || n < -method_0152) {
            if (this.field_0144 == -99) {
                this.field_0144 = (byte)(class_0001.method_0039(0, 4) - 2);
            }
            n = (method_0152 >> 1) * this.field_0144;
        }
        else {
            this.field_0144 = -99;
        }
        return n;
    }
    
    private static int method_0154(int n) {
        while (n - 1 >= 0) {
            if (cGame.field_0409[cGame.field_0410[n - 1]].field_0060 == 1) {
                return cGame.field_0410[n - 1];
            }
            --n;
        }
        return -1;
    }
    
    private int method_0155() {
        final class_0002 field_0411 = cGame.field_0411;
        final int[] field_412 = cGame.field_0410;
        final class_0002[] field_413 = cGame.field_0409;
        if (field_0411.field_0124 == 0 && field_0411.field_0090 == 0 && field_0411.field_0074 >= this.field_0074 && Math.abs(method_0169(field_0411, field_413[field_412[field_0411.field_0124 + 1]])) > 3584) {
            return field_0411.field_0074;
        }
        if (field_0411.field_0124 == field_413.length - 1 && (Math.abs(method_0169(field_413[field_412[field_0411.field_0124 - 1]], field_0411))) > 1024) {
            return 64 * this.field_0074 >> 7;
        }
        if (method_0154(this.field_0124) != -1 && field_413[method_0154(this.field_0124)].field_0090 == 0) {
            final int abs3;
            if ((abs3 = Math.abs(method_0169(field_413[method_0154(this.field_0124)], this))) < 1024) {
                return 64 * this.field_0074 >> 7;
            }
            if (abs3 > 2048) {
                return 192 * this.field_0074 >> 7;
            }
        }
        return this.field_0074;
    }
    
    private void method_0156() {
        if (this.field_0069 == -1 || this.field_0106 <= 0) {
            this.field_0069 = 0;
        }
        this.method_0176();
        if (this.field_0145 != -1000 && this.field_0090 != 1) {
            int method_0145 = this.method_0145(this.field_0145);
            this.field_0156 = (method_0145 > 0);
            if (Math.abs(method_0145) < this.field_0095 >> 1 && this.field_0063 == 3) {
                this.field_0074 = cGame.field_0409[this.field_0157].field_0070;
                return;
            }
            if (method_0145 > this.field_0147 && this.field_0069 == -1) {
                this.field_0069 = 0;
            }
            if (this.field_0063 == 3 && Math.abs(method_0145) < this.field_0095 >> 1) {
                this.method_0171(method_0145);
                method_0145 = 0;
            }
            if (method_0145 < this.field_0147 && this.field_0069 == 0) {
                this.field_0074 = 0;
                this.field_0069 = -1;
            }
        }
        if (this.field_0070 < this.field_0068[1] && this.field_0069 < 0) {
            this.field_0069 = 0;
            this.field_0074 = this.field_0068[this.field_0069 + 1];
        }
        this.field_0074 = this.method_0155();
    }
    
    private void method_0157() {
        if (this.field_0151 <= 0 && !this.method_0164()) {
            if (this.field_0104 <= 0) {
                return;
            }
            final int method_0166;
            if (this.field_0102 >= 5 && this.field_0102 == 103 && ((method_0166 = method_0166(this.field_0079, cGame.field_0411.field_0079)) < -1 || method_0166 > 7)) {
                return;
            }
            this.method_0078();
        }
    }
    
    private void method_0158(final int n) {
        int n2 = 0;
        if (this.field_0151 > 0) {
            this.field_0151 -= n;
            return;
        }
        final int method_0168;
        if ((method_0168 = method_0168(cGame.field_0411.field_0079, cGame.field_0411.field_0083, this.field_0079, this.field_0083)) > 1024) {
            return;
        }
        if (method_0168 <= 0) {
            while (n2 < this.field_0158 && this.field_0143[n2] == 4) {
                if (Math.abs(this.method_0145(n2)) < this.field_0095 >> 1) {
                    this.field_0157 = Math.abs(this.field_0138[n2] + 1);
                    this.method_0147(this.field_0138[n2], this.field_0094 >> 1, this.field_0095 >> 1);
                    this.field_0063 = 3;
                    break;
                }
                ++n2;
            }
        }
        else {
            this.field_0063 = 1;
            this.method_0147(this.field_0138[0], 400, 0);
        }
        if (this.field_0063 == 3) {
            if (this.field_0152 > this.field_0153 || this.field_0106 > 0) {
                this.method_0148();
            }
            this.field_0152 += n;
        }
    }
    
    private void method_0159(final int n) {
        if (!cGame.field_0417) {
            return;
        }
        this.method_0140();
        this.method_0158(n);
        this.method_0149();
        this.method_0150();
        if (this.field_0105 == 0 && cGame.field_0427 == 0) {
            this.method_0157();
        }
    }
    
    final void method_0160(final int n, final int field_80, final int field_81, final boolean b) {
        this.field_0081 = field_81;
        this.field_0082 = this.field_0081;
        this.field_0079 = n;
        this.field_0080 = this.field_0079;
        this.field_0083 = field_80;
        this.field_0084 = this.field_0083;
        this.field_0085 = 0;
        this.field_0086 = 0;
        this.field_0088 = 0;
        this.field_0070 = 0;
        this.field_0071 = 0;
        this.field_0072 = 0;
        this.field_0061 = 0;
        this.field_0069 = 0;
        this.field_0074 = this.field_0068[this.field_0069 + 1];
        this.method_0112();
        this.field_0076 = 0;
        this.field_0077 = 0;
        this.field_0096 = 0;
        this.field_0097 = 0;
        this.field_0098 = class_0001.method_0039(0, 1);
        this.field_0063 = -1;
        this.field_0064 = -1;
        this.field_0106 = 0;
        this.field_0107 = true;
        this.field_0108 = false;
        if (b) {
            this.field_0102 = -1;
            this.field_0105 = 0;
            this.field_0104 = 0;
            this.field_0113 = -1;
            if (cGame.field_0218[5] == 3) {
                this.field_0117 = 12288;
            }
        }
        this.method_0085();
        if (this.field_0060 == 0) {
            cGame.field_0418[1] = cGame.field_0186;
            cGame.field_0418[0] = cGame.field_0186;
        }
        this.field_0131 = false;
    }
    
    final void method_0161() {
        this.field_0067 = null;
        this.field_0068 = null;
        this.field_0066 = null;
        this.field_0127 = null;
        this.field_0138 = null;
        this.field_0139 = null;
        this.field_0140 = null;
        this.field_0141 = null;
        this.field_0142 = null;
        this.field_0143 = null;
    }
    
    final void method_0162(final int n) {
        if ((this.field_0061 & 0x10) != 0x0) {
            this.method_0135(n);
            return;
        }
        if (this.field_0105 <= 0) {
            this.field_0163 = false;
        }
        if (this.field_0126 > cGame.field_0419) {
            this.field_0070 = this.field_0068[1] >> 1;
            this.field_0077 = 0;
            this.method_0178(n, -this.field_0081, false);
            return;
        }
        if (this.field_0110 == 3) {
            this.method_0086(n);
            this.method_0165();
            return;
        }
        if (this.field_0090 == 2) {
            this.method_0178(n, 0, false);
            return;
        }
        cGame.field_0226 = false;
        cGame.field_0227 = 0L;
        int n2 = 0;
        if (cGame.field_0417 && (this.field_0090 == 0 || this.field_0090 == 4)) {
            int n3 = (this.field_0066[2] >> 1) * 1000 >> 12;
            boolean b = false;
            if (cGame.field_0182[3] > 0) {
                b = true;
                if (cGame.field_0182[3] > 1) {
                    n2 = -this.field_0075;
                }
                if ((this.field_0061 & 0x2) != 0x0 && (this.field_0061 & 0x8) == 0x0) {
                    n2 = -this.field_0075;
                }
                else if (cGame.field_0182[3] == 1) {
                    cGame.field_0418[0] = cGame.field_0186;
                }
            }
            else if (cGame.field_0182[4] > 0) {
                b = true;
                if (cGame.field_0182[4] > 1) {
                    n2 = this.field_0075;
                }
                if ((this.field_0061 & 0x2) != 0x0 && (this.field_0061 & 0x8) == 0x0) {
                    n2 = this.field_0075;
                }
                else if (cGame.field_0182[4] == 1) {
                    cGame.field_0418[1] = cGame.field_0186;
                }
            }
            else if (cGame.field_0182[7] > 1) {
                b = true;
                n2 = -this.field_0075;
                n3 = 100;
                this.field_0061 |= 0x200;
                if ((this.field_0061 & 0x2) == 0x0 && (this.field_0061 & 0x8) == 0x0) {
                    this.method_0174(100, 1638);
                    this.field_0061 |= 0x100;
                }
            }
            else if (cGame.field_0182[8] > 1) {
                b = true;
                n2 = this.field_0075;
                n3 = 100;
                this.field_0061 |= 0x200;
                if ((this.field_0061 & 0x2) == 0x0 && (this.field_0061 & 0x8) == 0x0) {
                    this.method_0174(100, 1638);
                    this.field_0061 |= 0x100;
                }
            }
            this.field_0077 = this.field_0076 / n3;
            this.field_0077 = Math.min(Math.max(this.field_0077, -4), 4);
            if ((cGame.field_0182[3] <= 0 || cGame.field_0182[4] <= 0) && !b) {
                n2 = 0;
            }
            if (Math.abs(this.field_0077) == 4) {
                this.field_0061 |= 0x8;
                this.field_0075 = this.field_0066[5];
            }
            else if ((this.field_0061 & 0x8) != 0x0 || (this.field_0061 & 0x200) != 0x0) {
                this.field_0061 &= 0xFFFFFFF7;
                this.field_0061 &= 0xFFFFFDFF;
                this.field_0075 = this.field_0066[4];
            }
            if (cGame.field_0182[2] > 0 && (this.field_0061 & 0x2) == 0x0) {
                this.field_0074 = 0;
                this.field_0069 = -1;
                this.field_0061 |= 0x1;
                this.field_0106 = 0;
                this.field_0108 = false;
            }
            else {
                this.field_0061 &= 0xFFFFFFFE;
                if (this.field_0069 == -1) {
                    this.field_0069 = 0;
                }
            }
            if (cGame.field_0182[1] == 1 && (this.field_0061 & 0x2) == 0x0 && (this.field_0061 & 0x8) == 0x0) {
                this.method_0174(100, 1638);
                this.field_0061 |= 0x100;
            }
            if (cGame.field_0182[5] < 0) {
                if (!this.method_0164()) {
                    final boolean method_0078 = this.method_0078();
                    if (!this.field_0163 && !method_0078 && this.field_0105 > 2) {
                        this.field_0105 >>= 1;
                        this.field_0163 = true;
                    }
                }
                if ((this.field_0061 & 0x8) != 0x0) {
                    this.field_0061 &= 0xFFFFFFF7;
                    this.field_0075 = this.field_0066[4];
                }
                cGame.field_0182[5] = 0;
            }
        }
        if (this.field_0106 < 5324 && this.field_0069 == 2) {
            this.field_0069 = 1;
        }
        this.method_0178(n, n2, true);
    }
    
    private int method_0163() {
        int n = 0;
        int n2 = this.field_0079;
        byte b = cGame.field_0321[n2];
        for (short n3 = cGame.field_0333[b]; ((n3 & 0x4) != 0x0 || (n3 & 0x2) != 0x0) && cGame.field_0339[b] == 0; b = cGame.field_0321[n2], n3 = cGame.field_0333[b], n += 512) {
            n2 = cGame.method_0486(n2);
        }
        return n + ((n > 0) ? (512 - this.field_0083 - 256) : 0);
    }
    
    private boolean method_0164() {
        boolean b = false;
        if (this.field_0110 != 0) {
            return true;
        }
        for (int i = 0; i < cGame.field_0413.length; ++i) {
            final class_0002 class_0002;
            if ((class_0002 = cGame.field_0413[i]).field_0062 && class_0002.field_0065 == this.field_0065 && class_0002.field_0063 == 2) {
                if (this.field_0060 == 1) {
                    if (cGame.field_0218[5] == 3) {
                        cGame.field_0427 = 24576;
                    }
                    else {
                        cGame.field_0427 = 9420;
                    }
                }
                b = true;
                class_0002.field_0063 = 0;
                if (class_0002.field_0102 == 1) {
                    class_0002.field_0081 = this.field_0081;
                    class_0002.method_0136(this.field_0079, this.field_0083, 10);
                    return true;
                }
            }
        }
        return b;
    }
    
    private void method_0165() {
        if (this.field_0111 > 4915 && this.field_0111 <= 6963 && !this.field_0131) {
            final class_0002 class_0002 = cGame.field_0409[cGame.field_0410[0]];
            final int field_0318 = cGame.field_0318;
            final int method_0468 = cGame.method_0468(this);
            int n = cGame.method_0468(class_0002) - method_0468 + 4096;
            if (method_0468 + n >= field_0318 && (n = field_0318 - method_0468 - 100) < 0) {
                n = 0;
            }
            this.method_0171(n);
            this.field_0081 = 0;
            this.field_0131 = true;
        }
    }
    
    private static int method_0166(final int n, final int n2) {
        int n3;
        if (Math.abs(n3 = n - n2) > cGame.field_0317 >> 1) {
            if (n3 > 0) {
                n3 -= cGame.field_0317;
            }
            else {
                n3 += cGame.field_0317;
            }
        }
        return n3;
    }
    
    private static int method_0167(final class_0002 class_0002, final class_0002 class_3) {
        return method_0166(class_0002.field_0079, class_3.field_0079);
    }
    
    private static int method_0168(final int n, final int n2, final int n3, final int n4) {
        int n5;
        if (Math.abs(n5 = n - n3) > cGame.field_0317 >> 1) {
            if (n5 > 0) {
                n5 -= cGame.field_0317;
            }
            else {
                n5 += cGame.field_0317;
            }
        }
        return (n5 << 9) + n2 - n4;
    }
    
    static int method_0169(final class_0002 class_0002, final class_0002 class_3) {
        return method_0168(class_0002.field_0079, class_0002.field_0083, class_3.field_0079, class_3.field_0083);
    }
    
    private static int method_0170(final class_0002 class_0002, final class_0002 class_3) {
        int n;
        if (Math.abs(n = class_0002.field_0080 - class_3.field_0080) > cGame.field_0317 >> 1) {
            if (n > 0) {
                n -= cGame.field_0317;
            }
            else {
                n += cGame.field_0317;
            }
        }
        return (n << 9) + class_0002.field_0084 - class_3.field_0084;
    }
    
    private void method_0171(final int n) {
        this.field_0083 += n;
        while (this.field_0083 >= 512) {
            if (this.field_0060 == 0) {
                cGame.field_0271 += cGame.field_0319[this.field_0079];
                cGame.field_0272 += cGame.field_0320[this.field_0079];
            }
            this.field_0083 -= 512;
            ++this.field_0079;
            while (this.field_0079 >= cGame.field_0317) {
                this.field_0079 -= cGame.field_0317;
                if (this.field_0060 == 0 || this.field_0060 == 1) {
                    this.method_0179();
                }
            }
        }
        while (this.field_0083 < 0) {
            this.field_0083 += 512;
            --this.field_0079;
            while (this.field_0079 < 0) {
                this.field_0079 += cGame.field_0317;
                if (this.field_0060 == 0 || this.field_0060 == 1) {
                    this.method_0180();
                }
            }
            if (this.field_0060 == 0) {
                cGame.field_0271 -= cGame.field_0319[this.field_0079];
                cGame.field_0272 -= cGame.field_0320[this.field_0079];
            }
        }
    }
    
    static int method_0172(int n, final int n2) {
        if ((n += n2) >= cGame.field_0317) {
            return n -= cGame.field_0317;
        }
        if (n < 0) {
            n += cGame.field_0317;
        }
        return n;
    }
    
    private int method_0173(final int n, final int n2) {
        return 44 * (((class_0001.field_0047[512 - cGame.field_0319[n] & 0x7FF] * n2 >> 12) * this.field_0083 >> 9) + ((class_0001.field_0047[512 - cGame.field_0319[cGame.method_0485(n)] & 0x7FF] * n2 >> 12) * (512 - this.field_0083) >> 9)) >> 7;
    }
    
    private void method_0174(final int n, final int n2) {
        if ((this.field_0061 & 0x2) == 0x0) {
            this.field_0061 |= 0x2;
            this.field_0086 = n2;
            this.field_0087 = n;
            this.field_0088 = 0;
        }
    }
    
    private void method_0175(final int n) {
        this.field_0088 += n;
        int abs;
        if (this.field_0088 > this.field_0086 * 3 >> 2) {
            abs = -Math.abs(n * n << 1 >> 12);
        }
        else {
            abs = Math.abs(n * n >> 12);
        }
        this.field_0085 += abs;
        if (this.field_0085 > this.field_0087) {
            this.field_0085 = this.field_0087;
        }
        if (this.field_0085 <= 0) {
            this.field_0085 = 0;
            this.field_0061 &= 0xFFFFFFFD;
            this.field_0088 = 0;
            if (this.field_0086 >= 1679 && !this.method_0132()) {
                this.method_0174(100, 1638);
                this.field_0061 |= 0x20;
                if (this.field_0060 == 0) {
                    cGame.method_0451(1600, 1, 1, 2);
                }
            }
            else {
                this.field_0086 = 0;
                this.field_0087 = 0;
                this.field_0061 &= 0xFFFFFEFF;
                this.field_0061 &= 0xFFFFFFDF;
            }
        }
    }
    
    private void method_0176() {
        if (this.field_0069 + 1 < this.field_0068.length) {
            this.field_0074 = this.field_0068[this.field_0069 + 1];
        }
    }
    
    private void method_0177() {
        if ((this.field_0061 & 0x80) != 0x0) {
            this.field_0074 = this.field_0068[this.field_0069 + 1] - 4551;
            this.field_0061 &= 0xFFFFFF7F;
        }
        if ((this.field_0061 & 0x4) != 0x0 && (this.field_0061 & 0x1) == 0x0) {
            if (this.field_0069 >= 1) {
                this.field_0074 = this.field_0074 * 3 >> 2;
            }
            else {
                this.field_0074 = 7964;
            }
        }
        if (this.field_0090 != 0 && cGame.field_0346[this.field_0090] > 0) {
            this.method_0181(cGame.field_0346[this.field_0090]);
        }
        if (this.field_0110 == 5) {
            this.field_0074 = this.field_0068[this.field_0069 + 1] - 3413;
        }
        if (this.field_0110 == 2) {
            this.field_0074 = this.field_0068[this.field_0069 + 1] - 6826;
        }
        if (this.field_0110 == 4 && this.field_0069 != -1) {
            this.field_0074 = this.field_0068[this.field_0069 + 1] + 4551;
        }
        if (this.field_0110 == 1 && this.field_0069 != -1) {
            this.field_0074 = this.field_0068[this.field_0069 + 1] + 5688;
        }
        if (this.field_0060 == 0) {
            if ((this.field_0061 & 0x4) != 0x0 || this.field_0110 == 3) {
                this.field_0106 = 0;
                this.field_0108 = false;
                this.field_0109 = false;
                return;
            }
            int n = -((this.field_0081 << 7) * class_0001.field_0047[512 - cGame.field_0319[this.field_0079] & 0x7FF] / ((cGame.field_0311 + cGame.field_0312) * class_0001.field_0047[cGame.field_0319[this.field_0079] & 0x7FF]));
            if ((this.field_0073 = n) > 11) {
                n = 11;
            }
            if (n > 7) {
                this.method_0091(false, false);
            }
            this.field_0074 += n * this.field_0074 >> 7;
        }
    }
    
    private void method_0178(final int n, final int n2, final boolean b) {
        this.field_0082 = this.field_0081;
        this.field_0084 = this.field_0083;
        this.field_0080 = this.field_0079;
        if (this.field_0060 == 0) {
            this.method_0176();
        }
        this.method_0177();
        if (this.field_0074 == 0) {
            this.field_0071 = this.field_0067[0] * n >> 12;
            this.field_0070 += this.field_0071;
            if (this.field_0070 < 0) {
                this.field_0070 = 0;
            }
        }
        else {
            this.field_0071 = 0 + (Math.min(Math.max(n * this.field_0067[this.field_0069 + 1] >> 12, 0), 4096) * (this.field_0074 - this.field_0070 - 0) >> 12);
            this.field_0070 += this.field_0071;
        }
        this.field_0072 = this.field_0070 * n >> 12 << 9 >> 12;
        final boolean b2 = this.field_0090 == 1 || this.field_0090 == 2;
        Label_0364: {
            if (this.field_0070 == 0 || b2) {
                this.field_0077 = 0;
                this.field_0076 = 0;
            }
            else {
                this.field_0076 += n * n2 / this.field_0066[2];
                if (n2 != 0) {
                    this.field_0076 = ((n2 > 0) ? Math.min(this.field_0076, n2) : Math.max(this.field_0076, n2));
                }
                if (this.field_0060 == 0) {
                    this.field_0076 += Math.min(Math.max(n << 1, 0), 4096) * (0 - this.field_0076) >> 12;
                }
                else if (n2 == 0) {
                    this.field_0076 = 0;
                }
                if (b && (this.field_0061 & 0x200) == 0x0) {
                    this.field_0078 = this.method_0173(this.field_0079, this.field_0070);
                    break Label_0364;
                }
            }
            this.field_0078 = 0;
        }
        if ((this.field_0061 & 0x2) == 0x0) {
            this.field_0081 += (this.field_0076 + this.field_0078) * n >> 12;
        }
        if (this.field_0081 >= 0) {
            this.field_0081 = Math.min(this.field_0081, cGame.field_0311 + cGame.field_0312);
        }
        else {
            this.field_0081 = Math.max(this.field_0081, -cGame.field_0311 - cGame.field_0312);
        }
        this.method_0171(this.field_0072);
        if ((this.field_0061 & 0x2) != 0x0) {
            this.method_0175(n);
        }
        this.method_0086(n);
        this.method_0079(n);
        if (cGame.field_0218[5] == 3 && this.field_0117 > 0) {
            this.field_0117 -= n;
            if (this.field_0117 <= 0) {
                this.field_0102 = 1;
                this.field_0104 = this.method_0089();
                this.field_0117 = 0;
            }
        }
        if (this.field_0106 >= 0) {
            this.field_0106 -= n;
            if (this.field_0106 < 0) {
                this.field_0069 = 0;
                this.field_0108 = false;
                this.field_0106 = 0;
                this.field_0107 = false;
            }
        }
        final short n3 = cGame.field_0333[cGame.field_0321[this.field_0079]];
        if (this.field_0070 != 0 && (n3 & 0x100) != 0x0) {
            this.method_0185(n, 0, 4);
            return;
        }
        final int n4 = 0;
        this.field_0097 = n4;
        this.field_0096 = n4;
    }
    
    private void method_0179() {
        if (this.field_0060 == 0 && this.field_0126 >= 0 && this.field_0126 <= cGame.field_0419) {
            cGame.field_0340 = 24576;
            cGame.field_0200 = true;
            cGame.field_0228 = 8192;
            cGame.field_0229 = this.field_0127[this.field_0126];
            int n = this.field_0127[0];
            for (int i = 0; i <= this.field_0126; ++i) {
                if (this.field_0127[i] < n) {
                    n = this.field_0127[i];
                }
            }
            cGame.field_0230 = false;
            if (n == this.field_0127[this.field_0126]) {
                cGame.field_0230 = true;
            }
            if (cGame.field_0218[5] == 2 && this.field_0126 < cGame.field_0419) {
                cGame.field_0212 += cGame.field_0213;
                cGame.field_0214 = 16384;
            }
        }
        ++this.field_0126;
    }
    
    private void method_0180() {
        --this.field_0126;
    }
    
    private void method_0181(int n) {
        if (this.field_0060 == 0 || this.field_0060 == 1) {
            n += (8 - this.field_0066[0]) * 5;
            this.field_0074 = Math.min(this.field_0074, this.field_0068[1] - (this.field_0068[1] * n >> 7));
        }
    }
    
    final int method_0182(final int n) {
        int n2 = 0;
        for (int i = 0; i <= n; ++i) {
            n2 += this.field_0127[i];
        }
        return n2;
    }
    
    final int method_0183(final int n) {
        int n2 = this.field_0127[0];
        if (this.field_0126 > n) {
            field_0126 = n;
        }
        for (int i = 1; i < field_0126; ++i) {
            if (n2 > this.field_0127[i]) {
                n2 = this.field_0127[i];
            }
        }
        return n2;
    }
    
    private static int method_0184(final int n, final int n2, final int n3) {
        return n2 * n3 / n;
    }
    
    private void method_0185(final int n, final int n2, final int n3) {
        if (n == 0) {
            return;
        }
        Label_0062: {
            if (n2 > 0) {
                byte b;
                for (b = 0; b == 0; b = (byte)class_0001.method_0039(0, n2)) {}
                if (this.field_0096 != 0) {
                    if (this.field_0096 > 0) {
                        this.field_0096 = (byte)(-b);
                        break Label_0062;
                    }
                }
                this.field_0096 = b;
            }
        }
        if (n3 > 0) {
            this.field_0097 = (byte)class_0001.method_0039(-n3, n3);
        }
    }
    
    final void method_0186(final int n) {
        boolean b = false;
        boolean b2 = false;
        final int field_91 = this.field_0091;
        this.field_0091 = Math.max(this.field_0091 - n, 0);
        if (field_0090 != 0 && field_91 > 0) {
            final int field_92;
            if ((field_92 = this.field_0092) != 0) {
                this.field_0081 += method_0184(cGame.field_0343[field_0090], (this.field_0093 == 2) ? (-field_92) : field_92, n);
            }
            if (this.field_0060 == 0) {
                b2 = true;
            }
            final int n2 = 0;
            this.field_0097 = n2;
            this.field_0096 = n2;
            if (this.field_0060 == 2) {
                b = true;
            }
        }
        if (this.field_0091 == 0) {
            this.method_0112();
            if (b) {
                if (this.field_0060 == 2) {
                    this.method_0097();
                }
                else {
                    this.method_0160(this.field_0079, this.field_0083, 0, false);
                }
            }
            if (b2) {
                this.field_0077 = 0;
            }
            if (field_91 > 0) {
                final int n3 = 0;
                this.field_0097 = n3;
                this.field_0096 = n3;
            }
        }
    }
    
    final void method_0187(final int n) {
        if (!this.field_0062) {
            return;
        }
        if (this.field_0085 > 0) {
            this.field_0085 -= 85;
            if (this.field_0085 <= 0) {
                this.field_0085 = 0;
                this.method_0103(3);
            }
        }
        if (this.field_0090 != 0) {
            this.field_0091 = Math.max(this.field_0091 - n, 0);
            if (this.field_0091 <= 0) {
                this.method_0112();
                this.method_0097();
                cGame.field_0365[this.field_0089] = 2048 + class_0001.method_0039(-819, 819);
            }
        }
    }
    
    static void method_0188(final short field_0081, final int field_82, final int field_83) {
        final class_0002[] field_84 = cGame.field_0415;
        class_0002 class_0002 = null;
        final short[] field_85 = cGame.field_0364;
        final short[] field_86 = cGame.field_0363;
        for (int i = 0; i < field_84.length; ++i) {
            if (!field_84[i].field_0062) {
                class_0002 = field_84[i];
                break;
            }
        }
        if (class_0002 != null) {
            class_0002.field_0065 = -1;
            class_0002.field_0060 = 3;
            class_0002.field_0062 = true;
            class_0002.field_0094 = 150;
            class_0002.field_0095 = 200;
            class_0002.field_0085 = field_82;
            class_0002.field_0081 = field_0081;
            class_0002.field_0089 = field_83;
            class_0002.field_0083 = 0;
            class_0002.field_0079 = method_0172(cGame.field_0411.field_0079, 2);
            for (int j = 0; j < field_85.length; ++j) {
                for (int n = field_85[j] & 0x7FF, n2 = field_85[j] >> 11, k = n; k < n + n2; ++k) {
                    if ((field_86[k] & 0x7000) == 0x3000 && k == field_83) {
                        class_0002.field_0079 = j;
                        return;
                    }
                }
            }
        }
    }
    
    final void method_0189() {
        final int field_133 = this.field_0133;
        final int field_134 = this.field_0135;
        final int field_135 = this.field_0134;
        if (this.field_0090 == 0) {
            cGame.field_0238[35].method_0014(cGame.field_0179, 6 + (3 * Math.min(field_135, 4096) - 1 >> 12), 0, field_0132, field_133, 0, 0, 0);
            cGame.field_0238[35].method_0014(cGame.field_0179, 9 + (3 * Math.min(field_135, 4096) - 1 >> 12), 0, field_0132, field_134, 0, 0, 0);
            return;
        }
        method_0114(cGame.field_0238[35], 0 + (3 * Math.min(field_135, 4096) - 1 >> 12), field_0132, field_133, cGame.field_0343[this.field_0090] - this.field_0091, cGame.field_0344[this.field_0090]);
        method_0114(cGame.field_0238[35], 3 + (3 * Math.min(field_135, 4096) - 1 >> 12), field_0132, field_134, cGame.field_0343[this.field_0090] - this.field_0091, cGame.field_0344[this.field_0090]);
    }
    
    final void method_0190(final int n) {
        if (!this.field_0062) {
            return;
        }
        if (this.field_0085 > 0) {
            this.field_0085 -= 85;
            if (this.field_0085 <= 0) {
                this.field_0085 = 0;
                this.method_0103(3);
            }
        }
        if (this.field_0090 != 0) {
            this.field_0091 = Math.max(this.field_0091 - n, 0);
            if (this.field_0091 <= 0) {
                this.method_0112();
                this.method_0097();
                cGame.field_0365[this.field_0089] = 6144;
            }
        }
    }
    
    static void method_0191(final short field_0081, final int field_82, final int field_83) {
        final class_0002[] field_84 = cGame.field_0415;
        class_0002 class_0002 = null;
        final short[] field_85 = cGame.field_0364;
        final short[] field_86 = cGame.field_0363;
        for (int i = 0; i < field_84.length; ++i) {
            if (!field_84[i].field_0062) {
                class_0002 = field_84[i];
                break;
            }
        }
        if (class_0002 != null) {
            class_0002.field_0065 = -1;
            class_0002.field_0060 = 6;
            class_0002.field_0062 = true;
            class_0002.field_0094 = 350;
            class_0002.field_0095 = 350;
            class_0002.field_0085 = field_82;
            class_0002.field_0081 = field_0081;
            class_0002.field_0089 = field_83;
            class_0002.field_0083 = 0;
            for (int j = 0; j < field_85.length; ++j) {
                for (int n = field_85[j] & 0x7FF, n2 = field_85[j] >> 11, k = n; k < n + n2; ++k) {
                    if ((field_86[k] & 0x7000) == 0x3000 && k == field_83) {
                        class_0002.field_0079 = j;
                        return;
                    }
                }
            }
        }
    }
    
    final void method_0192() {
        final int field_133 = this.field_0133;
        final int field_134 = this.field_0134;
        final int n = cGame.field_0361[cGame.field_0363[this.field_0089] & 0x7FF] & 0xFF;
        cGame.method_0215(18 + n, (cGame.field_0195 >> 1) % ((cGame.field_0356[n] & 0xE0) >> 5), field_134, field_0132, field_133, 0);
    }
    
    final void method_0193(final int n) {
        if (!this.field_0062) {
            return;
        }
        this.field_0070 = -5688;
        this.method_0171(this.field_0072 = this.field_0070 * n >> 12 << 9 >> 12);
        if (method_0167(this, cGame.field_0411) <= -2) {
            cGame.field_0365[this.field_0089] = (((cGame.field_0355[cGame.field_0361[cGame.field_0363[this.field_0089] & 0x7FF] & 0xFF] & 0x200) != 0x0) ? method_0194(8192) : 8192);
            this.method_0097();
        }
    }
    
    private static int method_0194(final int n) {
        return (n * 50 >> 7) + (n * class_0001.method_0039(0, 77) >> 7);
    }
    
    static boolean method_0195(final int n, final int field_0089) {
        final class_0002[] field_90 = cGame.field_0415;
        class_0002 class_0002 = null;
        final short[] field_91 = cGame.field_0364;
        final short[] field_92 = cGame.field_0363;
        final short field_93 = cGame.field_0362[field_92[field_0089] & 0x7FF];
        for (int i = 0; i < field_90.length; ++i) {
            if (!field_90[i].field_0062) {
                class_0002 = field_90[i];
                break;
            }
        }
        if (class_0002 == null) {
            return false;
        }
        boolean b = false;
        for (int j = 0; j < field_91.length; ++j) {
            for (int n2 = field_91[j] & 0x7FF, n3 = field_91[j] >> 11, k = n2; k < n2 + n3; ++k) {
                if ((field_92[k] & 0x7000) == 0x3000 && k == field_0089) {
                    class_0002.field_0079 = j;
                    b = true;
                    break;
                }
            }
            if (b) {
                break;
            }
        }
        if (!b) {
            return false;
        }
        final int method_0166 = method_0166(class_0002.field_0079, cGame.field_0411.field_0079);
        if (((cGame.field_0355[n] & 0x100) != 0x0 && method_0166 < 6) || method_0166 > 10) {
            if ((cGame.field_0355[n] & 0x200) != 0x0 && (field_0089 & 0x1) != 0x0) {
                cGame.field_0365[field_0089] = method_0194(32768);
            }
            return false;
        }
        class_0002.field_0094 = 200;
        class_0002.field_0095 = 200;
        class_0002.field_0065 = -1;
        if ((cGame.field_0356[n] & 0x1F) == 0xA) {
            class_0002.field_0060 = 4;
        }
        else {
            class_0002.field_0060 = 5;
        }
        class_0002.field_0062 = true;
        class_0002.field_0085 = 0;
        class_0002.field_0081 = field_93;
        class_0002.field_0089 = field_0089;
        class_0002.field_0083 = 0;
        return true;
    }
    
    static void method_0196(final int n, final int n2, final int a) {
        cGame.field_0238[38].method_0014(cGame.field_0179, 0 + (4 * Math.min(a, 4096) - 1 >> 12), cGame.field_0195 >> 1 & 0x1, n, n2, 0, 0, 0);
    }
    
    static void method_0197(final int n, final int n2, final int a) {
        cGame.field_0238[43].method_0014(cGame.field_0179, 0 + (4 * Math.min(a, 4096) - 1 >> 12), cGame.field_0195 >> 1 & 0x1, n, n2, 0, 0, 0);
    }
}
