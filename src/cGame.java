import javax.microedition.lcdui.Displayable;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordStore;
import java.util.Random;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Canvas;

// 
// Decompiled by Procyon v0.6.0
// 

public final class cGame extends Canvas implements Runnable
{
    static final int[] field_0164;
    static final int[] field_0165;
    static final int[] field_0166;
    static final byte[] field_0167;
    static int[][] field_0168;
    static int[] field_0169;
    static int[] field_0170;
    static int[] field_0171;
    static int[] field_0172;
    static boolean field_0173;
    static Image field_0174;
    static Graphics field_0175;
    static int[] field_0176;
    static int[] field_0177;
    static Graphics field_0178;
    static Graphics field_0179;
    static Graphics field_0180;
    private long field_0181;
    static byte[] field_0182;
    static byte[] field_0183;
    static int field_0184;
    static volatile boolean field_0185;
    static long field_0186;
    private boolean field_0187;
    static int field_0188;
    static int field_0189;
    static int field_0190;
    private static long field_0191;
    static long field_0192;
    static long field_0193;
    static long field_0194;
    static int field_0195;
    static long field_0196;
    static long field_0197;
    static boolean field_0198;
    static int field_0199;
    static boolean field_0200;
    static int field_0201;
    static int field_0202;
    static int field_0203;
    static boolean field_0204;
    static int[] field_0205;
    static int[] field_0206;
    static boolean field_0207;
    static byte[] field_0208;
    static int field_0209;
    static int field_0210;
    static int field_0211;
    static int field_0212;
    static int field_0213;
    static int field_0214;
    static int field_0215;
    static int field_0216;
    static int field_0217;
    static byte[] field_0218;
    static int[] field_0219;
    static boolean field_0220;
    static long field_0221;
    static boolean field_0222;
    static boolean field_0223;
    static boolean field_0224;
    static byte field_0225;
    static boolean field_0226;
    static long field_0227;
    static int field_0228;
    static int field_0229;
    static boolean field_0230;
    static int field_0231;
    static int field_0232;
    static int field_0233;
    static class_0000 field_0234;
    static class_0000 field_0235;
    static class_0000 field_0236;
    static class_0000 field_0237;
    static class_0000[] field_0238;
    static int[] field_0239;
    static byte[][][] field_0240;
    static Image[][][] field_0241;
    static byte[] field_0242;
    static class_0000[] field_0243;
    static class_0000 field_0244;
    static class_0000 field_0245;
    static class_0000 field_0246;
    static class_0000 field_0247;
    static class_0000 field_0248;
    static class_0000 field_0249;
    static class_0000 field_0250;
    static class_0000 field_0251;
    static class_0000 field_0252;
    static class_0000 field_0253;
    static int field_0254;
    static byte[][] field_0255;
    static byte[][] field_0256;
    static byte[][] field_0257;
    static int[] field_0258;
    static byte[] field_0259;
    static byte[] field_0260;
    static class_0000 field_0261;
    static int field_0262;
    static int field_0263;
    static int field_0264;
    static int field_0265;
    static int field_0266;
    static int field_0267;
    static int field_0268;
    static int field_0269;
    static int field_0270;
    static int field_0271;
    static int field_0272;
    static int[] field_0273;
    static int[] field_0274;
    static int field_0275;
    static int field_0276;
    static Image[] field_0277;
    static int[] field_0278;
    static int[] field_0279;
    static boolean[] field_0280;
    static int[] field_0281;
    static int[] field_0282;
    static short[] field_0283;
    static byte[] field_0284;
    static short[] field_0285;
    static short[] field_0286;
    static boolean[] field_0287;
    static Image[] field_0288;
    static int[] field_0289;
    static int[] field_0290;
    static int[] field_0291;
    static int[] field_0292;
    static short[] field_0293;
    static boolean field_0294;
    static byte[] field_0295;
    static int[][] field_0296;
    static byte[][] field_0297;
    static byte[] field_0298;
    static short[] field_0299;
    static short[] field_0300;
    static byte[] field_0301;
    static int field_0302;
    static byte field_0303;
    static byte field_0304;
    static int field_0305;
    static int field_0306;
    static int field_0307;
    static int field_0308;
    static int field_0309;
    static int field_0310;
    static int field_0311;
    static int field_0312;
    static byte field_0313;
    static int field_0314;
    static int field_0315;
    static int field_0316;
    static int field_0317;
    static int field_0318;
    static int[] field_0319;
    static int[] field_0320;
    static byte[] field_0321;
    static byte[] field_0322;
    static short[] field_0323;
    static byte[] field_0324;
    static byte[] field_0325;
    static int field_0326;
    static class_0000 field_0327;
    static boolean field_0328;
    static int field_0329;
    static Image[][] field_0330;
    static byte field_0331;
    static byte[][] field_0332;
    static short[] field_0333;
    static byte[][] field_0334;
    static short[][] field_0335;
    static int[] field_0336;
    static int[] field_0337;
    static byte[] field_0338;
    static short[] field_0339;
    static int field_0340;
    static byte[] field_0341;
    static byte[] field_0342;
    static int[] field_0343;
    static int[] field_0344;
    static int[] field_0345;
    static int[] field_0346;
    static int[] field_0347;
    static byte[][][] field_0348;
    static short field_0349;
    static short[][][] field_0350;
    static int[] field_0351;
    static short[][] field_0352;
    static int[] field_0353;
    static int[] field_0354;
    static short[] field_0355;
    static byte[] field_0356;
    static short[] field_0357;
    static byte[] field_0358;
    static short field_0359;
    static short field_0360;
    static byte[] field_0361;
    static short[] field_0362;
    static short[] field_0363;
    static short[] field_0364;
    static int[] field_0365;
    static int field_0366;
    static int[] field_0367;
    static int[] field_0368;
    static int[] field_0369;
    static int[] field_0370;
    static int[] field_0371;
    static int[] field_0372;
    static int[] field_0373;
    static int[] field_0374;
    static int[] field_0375;
    static int[] field_0376;
    static short[] field_0377;
    static class_0002[][] field_0378;
    static int field_0379;
    static int[] field_0380;
    static int[] field_0381;
    static int[] field_0382;
    static int[] field_0383;
    static int[] field_0384;
    static int field_0385;
    static short[] field_0386;
    static short[] field_0387;
    static byte[] field_0388;
    static short[][] field_0389;
    static int field_0390;
    static int field_0391;
    static int field_0392;
    static int field_0393;
    static int field_0394;
    static int field_0395;
    static int field_0396;
    static int field_0397;
    static int field_0398;
    static int field_0399;
    static int field_0400;
    static int field_0401;
    static int[] field_0402;
    static int[] field_0403;
    static int[] field_0404;
    static int[] field_0405;
    static int[] field_0406;
    static boolean field_0407;
    static int field_0408;
    static class_0002[] field_0409;
    static int[] field_0410;
    static class_0002 field_0411;
    static class_0002[] field_0412;
    static class_0002[] field_0413;
    static byte[] field_0414;
    static class_0002[] field_0415;
    static int field_0416;
    static boolean field_0417;
    static long[] field_0418;
    static int field_0419;
    static int field_0420;
    static int[][] field_0421;
    static short[][] field_0422;
    static int[] field_0423;
    static short[] field_0424;
    static int field_0425;
    static boolean[] field_0426;
    static int field_0427;
    static class_0002[] field_0428;
    static int field_0429;
    static int field_0430;
    static int field_0431;
    static int field_0432;
    static int field_0433;
    static int field_0434;
    static boolean field_0435;
    static boolean field_0436;
    static byte[] field_0437;
    static int field_0438;
    static StringBuffer field_0439;
    static byte[] field_0440;
    static int[][] field_0441;
    static int field_0442;
    static int field_0443;
    static int[] field_0444;
    static int field_0445;
    static boolean field_0446;
    static boolean field_0447;
    static int field_0448;
    static int field_0449;
    static int field_0450;
    static byte[] field_0451;
    static int field_0452;
    static int field_0453;
    static int field_0454;
    static int field_0455;
    static int field_0456;
    static int field_0457;
    static boolean field_0458;
    static boolean field_0459;
    static Image field_0460;
    static Graphics field_0461;
    static int field_0462;
    static int field_0463;
    static boolean field_0464;
    static long field_0465;
    static boolean field_0466;
    static int field_0467;
    static int field_0468;
    static int field_0469;
    static int field_0470;
    static int[] field_0471;
    static int[] field_0472;
    static boolean[] field_0473;
    static int field_0474;
    static int field_0475;
    static int field_0476;
    static int field_0477;
    static int field_0478;
    static int field_0479;
    static int[] field_0480;
    static int[] field_0481;
    static int[] field_0482;
    static int field_0483;
    static int field_0484;
    static int field_0485;
    static int field_0486;
    static int field_0487;
    static int field_0488;
    static int field_0489;
    static int field_0490;
    static int field_0491;
    static boolean field_0492;
    static boolean field_0493;
    static Image[] field_0494;
    static Image field_0495;
    static class_0000 field_0496;
    static boolean field_0497;
    static int field_0498;
    static int field_0499;
    static int field_0500;
    static boolean field_0501;
    static int field_0502;
    static int field_0503;
    static int field_0504;
    static int field_0505;
    static String field_0506;
    static int field_0507;
    static int field_0508;
    static int field_0509;
    static int field_0510;
    static int field_0511;
    static int field_0512;
    static int field_0513;
    static int field_0514;
    static int field_0515;
    static int field_0516;
    static int field_0517;
    static int field_0518;
    static int field_0519;
    static int field_0520;
    static int field_0521;
    static int field_0522;
    static int field_0523;
    static int[] field_0524;
    static int[] field_0525;
    static int[] field_0526;
    static int[] field_0527;
    static class_0000 field_0528;
    static int[][] field_0529;
    static int[][] field_0530;
    static int[][] field_0531;
    static int[] field_0532;
    static int[] field_0533;
    static int[] field_0534;
    static int[] field_0535;
    static int field_0536;
    static boolean field_0537;
    static int field_0538;
    static int field_0539;
    static int[] field_0540;
    static int field_0541;
    static int field_0542;
    static int field_0543;
    static int field_0544;
    static boolean field_0545;
    static int[] field_0546;
    static int field_0547;
    static byte[][] field_0548;
    static int field_0549;
    static int field_0550;
    static int[] field_0551;
    static int[] field_0552;
    static int field_0553;
    static int field_0554;
    static boolean field_0555;
    static boolean field_0556;
    static int[] field_0557;
    static int[] field_0558;
    static int[][] field_0559;
    static int field_0560;
    static int field_0561;
    static int field_0562;
    static int field_0563;
    static int field_0564;
    static int field_0565;
    static int field_0566;
    static int field_0567;
    static int field_0568;
    static int field_0569;
    static boolean[] field_0570;
    static int field_0571;
    static int field_0572;
    static int field_0573;
    static int field_0574;
    static int field_0575;
    static int field_0576;
    static int[] field_0577;
    static int field_0578;
    static int field_0579;
    static int[] field_0580;
    static int[] field_0581;
    static int field_0582;
    static int field_0583;
    static int field_0584;
    static int field_0585;
    static int field_0586;
    static boolean field_0587;
    static boolean field_0588;
    static int field_0589;
    static int[] field_0590;
    static int field_0591;
    static boolean field_0592;
    static boolean field_0593;
    static class_0000 field_0594;
    static class_0000 field_0595;
    static int field_0596;
    static int field_0597;
    static int field_0598;
    static int field_0599;
    static int field_0600;
    static int field_0601;
    static int field_0602;
    static int field_0603;
    static int field_0604;
    static int field_0605;
    static long field_0606;
    static long field_0607;
    static short[] field_0608;
    static int field_0609;
    static int field_0610;
    static int field_0611;
    static int field_0612;
    static int field_0613;
    static int field_0614;
    static int field_0615;
    static int field_0616;
    static boolean field_0617;
    static boolean field_0618;
    static int[] field_0619;
    static int[] field_0620;
    static int field_0621;
    static int field_0622;
    static int field_0623;
    static int field_0624;
    static int field_0625;
    static int[] field_0626;
    static int field_0627;
    static int[] field_0628;
    
    cGame() {
        this.field_0187 = false;
        cGame.field_0182 = new byte[15];
        cGame.field_0183 = new byte[15];
        method_0206(0);
        cGame.field_0200 = true;
        cGame.field_0174 = Image.createImage(176, 208);
        cGame.field_0175 = cGame.field_0174.getGraphics();
        cGame.field_0176 = new int[36608];
        cGame.field_0177 = new int[146432];
    }
    
    public final void hideNotify() {
        cGame.field_0185 = true;
        cGame.field_0200 = true;
        method_0205();
        cGame.field_0200 = true;
        if (cGame.field_0199 == 3 || cGame.field_0199 == 4 || cGame.field_0199 == 5) {
            cGame.field_0198 = true;
        }
        class_0001.field_0059 = true;
        try {
            if (cGame.field_0199 != 7) {
                class_0001.method_0053(0);
                return;
            }
            method_0241();
            if (cGame.field_0442 == 23) {
                cGame.field_0443 = 1;
            }
            cGame.field_0200 = true;
        }
        catch (final Throwable t) {}
    }
    
    public final void showNotify() {
        cGame.field_0200 = true;
        cGame.field_0207 = true;
        final long l = cGame.field_0186 = System.currentTimeMillis();
        this.field_0181 = l;
        cGame.field_0196 = l;
        cGame.field_0197 = l;
        cGame.field_0435 = true;
        cGame.field_0450 = 0;
        if (cGame.field_0185) {
            cGame.field_0185 = false;
            this.setFullScreenMode(true);
        }
    }
    
    static void method_0198() {
        if (cGame.field_0185) {
            return;
        }
        method_0205();
        if (cGame.field_0199 == 3 || cGame.field_0199 == 4 || cGame.field_0199 == 5) {
            cGame.field_0198 = true;
        }
        cGame.field_0185 = true;
    }
    
    final void method_0199() {
        if (!cGame.field_0185) {
            return;
        }
        method_0205();
        cGame.field_0200 = true;
        cGame.field_0207 = true;
        final long n = cGame.field_0186 = System.currentTimeMillis();
        this.field_0181 = n;
        cGame.field_0196 = n;
        cGame.field_0197 = n;
        cGame.field_0450 = 0;
        cGame.field_0185 = false;
    }
    
    static void method_0200() {
        cGame.field_0199 = -1;
    }
    
    public final void run() {
        try {
            ((Displayable)this).setCommandListener((CommandListener)null);
            this.setFullScreenMode(true);
            method_0207();
            this.field_0187 = true;
            while (cGame.field_0199 != -1) {
                this.field_0181 = System.currentTimeMillis();
                try {
                    if (!cGame.field_0185) {
                        this.repaint();
                        this.serviceRepaints();
                        if (cGame.field_0199 == -1) {
                            break;
                        }
                        if (cGame.field_0196 != 0L && System.currentTimeMillis() - cGame.field_0196 > 1200L) {
                            cGame.field_0196 = 0L;
                            try {
                                if (cGame.field_0199 == 2 && class_0001.method_0055(0)) {
                                    class_0001.method_0057(0);
                                }
                            }
                            catch (final Throwable obj) {
                                new StringBuffer().append("showNotify: ").append(obj).toString();
                            }
                        }
                    }
                }
                catch (final Throwable obj2) {
                    new StringBuffer().append("run: ").append(obj2).toString();
                }
                try {
                    Thread.sleep(10L);
                    Thread.yield();
                }
                catch (final Exception ex) {}
                while (System.currentTimeMillis() - this.field_0181 < 100L) {
                    try {
                        Thread.sleep(10L);
                        Thread.yield();
                    }
                    catch (final Exception ex2) {}
                }
            }
        }
        catch (final Exception ex3) {
            cGame.field_0199 = -1;
            try {
                Thread.sleep(25L);
            }
            catch (final Exception ex4) {}
        }
        method_0248();
        try {
            class_0001.method_0043();
        }
        catch (final Throwable t) {}
        GloftRKRT.s_midlet.destroyApp(true);
    }
    
    public final void paint(final Graphics graphics) {
        try {
            this.method_0201(graphics);
        }
        catch (final Throwable obj) {
            new StringBuffer().append("paint: ").append(obj).toString();
        }
    }
    
    private void method_0201(Graphics g) {
        if (!this.field_0187) {
            return;
        }
        if (cGame.field_0185) {
            return;
        }
        cGame.field_0178 = g;
        g = cGame.field_0175;
        cGame.field_0186 = System.currentTimeMillis();
        if (cGame.field_0435) {
            cGame.field_0435 = false;
            cGame.field_0191 = cGame.field_0186;
            return;
        }
        if (cGame.field_0189 < 0) {
            cGame.field_0189 = 0;
        }
        cGame.field_0189 = (int)(cGame.field_0186 - cGame.field_0191);
        if (cGame.field_0189 < 0) {
            cGame.field_0189 = 0;
        }
        if (cGame.field_0417 && cGame.field_0186 - cGame.field_0193 < 4000L && cGame.field_0189 > 100) {
            cGame.field_0189 = 100;
        }
        else if (cGame.field_0199 == 7 && cGame.field_0417 && cGame.field_0189 > 250) {
            cGame.field_0189 = 250;
        }
        cGame.field_0191 = cGame.field_0186;
        cGame.field_0190 = (cGame.field_0189 << 12) / 1000;
        cGame.field_0192 += cGame.field_0189;
        ++cGame.field_0188;
        method_0204();
        if (cGame.field_0198 && (cGame.field_0199 == 3 || cGame.field_0199 == 4 || cGame.field_0199 == 5)) {
            cGame.field_0200 = true;
        }
        else {
            cGame.field_0198 = false;
        }
        try {
            cGame.field_0180 = (cGame.field_0179 = g);
            method_0501();
        }
        catch (final Exception obj) {
            new StringBuffer().append("Game_paint: ").append(obj).toString();
        }
        method_0449(cGame.field_0179, 0, 0, 176, 209);
        cGame.field_0179.setColor(0, 0, 0);
        method_0216(cGame.field_0179, 0, 208, 176, 1);
        System.currentTimeMillis();
        if (cGame.field_0185) {
            cGame.field_0179.setColor(255, 255, 255);
            method_0216(cGame.field_0179, 0, 0, 176, 209);
        }
        method_0202(cGame.field_0178);
        if (cGame.field_0207) {
            cGame.field_0200 = true;
            cGame.field_0207 = false;
        }
    }
    
    private static void method_0202(final Graphics graphics) {
        cGame.field_0174.getRGB(cGame.field_0176, 0, 176, 0, 0, 176, 208);
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < 208; ++i) {
            int n3 = n;
            for (int j = 0; j < 176; ++j) {
                final int n4 = cGame.field_0176[n2 + j];
                cGame.field_0177[n3] = n4;
                cGame.field_0177[n3 + 1] = n4;
                n3 += 2;
            }
            System.arraycopy(cGame.field_0177, n, cGame.field_0177, n + 352, 352);
            n += 704;
            n2 += 176;
        }
        graphics.setClip(0, 0, 352, 416);
        graphics.drawRGB(cGame.field_0177, 0, 352, 0, 0, 352, 416, false);
    }
    
    protected final void keyPressed(final int n) {
        final byte method_0203 = this.method_0203(n);
        if (cGame.field_0183[method_0203] > 0) {
            return;
        }
        for (byte b = 0; b < 15; ++b) {
            if (cGame.field_0183[b] > 0 && method_0203 != b) {
                field_0183[b] *= -1;
            }
        }
        cGame.field_0183[method_0203] = 1;
    }
    
    protected final void keyRepeated(final int n) {
    }
    
    protected final void keyReleased(final int n) {
        final byte method_0203 = this.method_0203(n);
        if (cGame.field_0183[method_0203] > 0) {
            field_0183[method_0203] *= -1;
        }
    }
    
    private byte method_0203(int abs) {
        try {
            final int gameAction;
            if ((gameAction = this.getGameAction(abs)) == 1) {
                return 1;
            }
            if (gameAction == 2) {
                return 3;
            }
            if (gameAction == 5) {
                return 4;
            }
            if (gameAction == 6) {
                return 2;
            }
            if (gameAction == 8) {
                return 5;
            }
        }
        catch (final Exception ex) {}
        if ((abs = Math.abs(abs)) == 35) {
            return 12;
        }
        if (abs == 42) {
            return 11;
        }
        if (abs == 48) {
            return 6;
        }
        if (abs == 49) {
            return 7;
        }
        if (abs == 50) {
            return 1;
        }
        if (abs == 51) {
            return 8;
        }
        if (abs == 52) {
            return 3;
        }
        if (abs == 53) {
            return 5;
        }
        if (abs == 54) {
            return 4;
        }
        if (abs == 55) {
            return 9;
        }
        if (abs == 56) {
            return 2;
        }
        if (abs == 57) {
            return 10;
        }
        if (abs == 6) {
            return 14;
        }
        if (abs == 7) {
            return 13;
        }
        return 0;
    }
    
    private static void method_0204() {
        cGame.field_0184 = -1;
        for (int i = 0; i < 15; ++i) {
            cGame.field_0182[i] = cGame.field_0183[i];
            if (cGame.field_0183[i] != 0) {
                if (cGame.field_0183[i] < 0) {
                    cGame.field_0183[i] = 0;
                    cGame.field_0184 = i;
                }
                else if (cGame.field_0183[i] < 126) {
                    ++field_0183[i];
                    if (i >= 13) field_0183[i] *= -1;
                }
            }
        }
    }
    
    private static void method_0205() {
        for (int i = 0; i < 15; ++i) {
            cGame.field_0182[i] = 0;
            cGame.field_0183[i] = 0;
        }
    }
    
    private static void method_0206(final int n) {
        cGame.field_0199 = n;
    }
    
    private static void method_0207() throws Exception {
        cGame.field_0440 = new byte[318];
        cGame.field_0239 = new int[4900];
        class_0000.field_0001 = cGame.field_0239;
        class_0001.method_0024(20);
        (cGame.field_0234 = new class_0000()).method_0000(class_0001.method_0031(0), 0);
        cGame.field_0234.method_0004(0, false);
        cGame.field_0216 = 0;
        cGame.field_0215 = -1;
        (cGame.field_0235 = new class_0000()).method_0000(class_0001.method_0031(1), 0);
        cGame.field_0235.method_0004(0, false);
        class_0001.method_0028();
        class_0001.field_0046 = new Random(System.currentTimeMillis());
        class_0001.method_0042(13);
    }
    
    private static void method_0208() throws Exception {
        cGame.field_0220 = false;
        cGame.field_0225 = 0;
        method_0219();
        class_0001.method_0038(0, 0);
        method_0211(0);
        cGame.field_0219 = new int[18];
        cGame.field_0551 = new int[5];
        cGame.field_0552 = new int[5];
        method_0210();
        cGame.field_0218[21] = 0;
        cGame.field_0218[22] = 0;
        cGame.field_0218[23] = 0;
    }
    
    private static void method_0209() throws Exception {
        cGame.field_0218 = new byte[302];
        cGame.field_0414 = new byte[11];
        cGame.field_0218[1] = 6;
        method_0232(false);
    }
    
    private static void method_0210() {
        cGame.field_0218[0] = 3;
        cGame.field_0218[2] = 0;
        cGame.field_0218[3] = 0;
        cGame.field_0218[4] = 0;
        cGame.field_0218[5] = 0;
        cGame.field_0218[6] = 0;
        cGame.field_0218[8] = 0;
        cGame.field_0218[23] = 0;
        cGame.field_0218[17] = 0;
        cGame.field_0218[18] = 0;
        cGame.field_0218[19] = 0;
        cGame.field_0218[20] = 0;
        for (int i = 0; i < 8; ++i) {
            cGame.field_0218[270 + i] = 5;
            cGame.field_0218[278 + i] = 5;
            cGame.field_0218[294 + i] = 5;
            cGame.field_0218[286 + i] = 5;
            cGame.field_0218[58 + i * 4] = 0;
            cGame.field_0218[58 + i * 4 + 1] = 0;
            cGame.field_0218[58 + i * 4 + 2] = 0;
            cGame.field_0218[58 + i * 4 + 3] = 0;
            cGame.field_0218[90 + i * 4] = 0;
            cGame.field_0218[90 + i * 4 + 1] = 0;
            cGame.field_0218[90 + i * 4 + 2] = 0;
            cGame.field_0218[90 + i * 4 + 3] = 0;
            cGame.field_0218[154 + i * 4] = 0;
            cGame.field_0218[154 + i * 4 + 1] = 0;
            cGame.field_0218[154 + i * 4 + 2] = 0;
            cGame.field_0218[154 + i * 4 + 3] = 0;
            cGame.field_0218[122 + i] = 0;
            cGame.field_0218[24 + i] = 0;
            cGame.field_0218[40 + i] = 0;
        }
        cGame.field_0218[14] = 0;
        cGame.field_0218[15] = 0;
        cGame.field_0218[16] = 0;
        for (int j = 0; j < 3; ++j) {
            method_0392(j);
        }
        method_0318();
        method_0319();
        method_0320();
        method_0321();
        method_0322();
        method_0325();
    }
    
    private static void method_0211(final int n) throws Exception {
        class_0001.method_0024(n);
        class_0001.method_0025(1);
        final int method_0032;
        cGame.field_0343 = new int[method_0032 = class_0001.method_0032()];
        cGame.field_0341 = new byte[method_0032];
        cGame.field_0344 = new int[method_0032];
        cGame.field_0345 = new int[method_0032];
        cGame.field_0346 = new int[method_0032];
        cGame.field_0342 = new byte[method_0032];
        for (int i = 0; i < method_0032; ++i) {
            cGame.field_0343[i] = (class_0001.method_0033() << 12) / 1000;
            cGame.field_0345[i] = class_0001.method_0033();
            cGame.field_0346[i] = (class_0001.method_0032() << 7) / 100;
            cGame.field_0341[i] = (byte)class_0001.method_0032();
            cGame.field_0344[i] = ((cGame.field_0343[i] != 0) ? (16777216 / cGame.field_0343[i]) : 0);
            cGame.field_0342[i] = (byte)class_0001.method_0032();
        }
        class_0001.method_0025(2);
        final int method_33 = class_0001.method_0032();
        cGame.field_0348 = new byte[2][4][method_33];
        for (int j = 0; j < method_33; ++j) {
            for (int k = 0; k < 2; ++k) {
                for (int l = 0; l < 4; ++l) {
                    cGame.field_0348[k][l][j] = (byte)class_0001.method_0032();
                }
            }
        }
        class_0001.method_0025(3);
        final int method_34;
        cGame.field_0168 = new int[method_34 = class_0001.method_0032()][5];
        cGame.field_0169 = new int[method_34];
        for (int n2 = 0; n2 < method_34; ++n2) {
            for (int n3 = 0; n3 < 5; ++n3) {
                cGame.field_0168[n2][n3] = class_0001.method_0033() * 1000;
            }
            cGame.field_0169[n2] = class_0001.method_0033() * 1000;
        }
        final int method_35;
        cGame.field_0171 = new int[method_35 = class_0001.method_0032()];
        for (int n4 = 0; n4 < method_35; ++n4) {
            cGame.field_0171[n4] = class_0001.method_0033() * 1000;
        }
        final int method_36;
        cGame.field_0172 = new int[method_36 = class_0001.method_0032()];
        for (int n5 = 0; n5 < method_36; ++n5) {
            cGame.field_0172[n5] = class_0001.method_0033() * 1000;
        }
        final int method_37;
        cGame.field_0170 = new int[method_37 = class_0001.method_0032()];
        for (int n6 = 0; n6 < method_37; ++n6) {
            cGame.field_0170[n6] = class_0001.method_0033() * 1000;
        }
        class_0001.method_0025(4);
        final int method_38;
        cGame.field_0441 = new int[method_38 = class_0001.method_0032()][];
        for (int n7 = 0; n7 < method_38; ++n7) {
            final int method_39 = class_0001.method_0032();
            cGame.field_0441[n7] = new int[method_39 + 3];
            for (int n8 = 0; n8 < method_39 + 3; ++n8) {
                cGame.field_0441[n7][n8] = class_0001.method_0033();
            }
        }
        class_0001.method_0025(5);
        cGame.field_0347 = new int[4];
        for (int n9 = 0; n9 < 4; ++n9) {
            cGame.field_0347[n9] = (class_0001.method_0033() << 12) / 1000;
        }
        class_0001.method_0025(6);
        cGame.field_0577 = method_0212();
        cGame.field_0628 = method_0212();
        class_0001.method_0028();
    }
    
    private static int[] method_0212() throws Exception {
        final int method_0032;
        final int[] array = new int[method_0032 = class_0001.method_0032()];
        for (int i = 0; i < method_0032; ++i) {
            array[i] = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
        }
        return array;
    }
    
    static void method_0213(final Graphics graphics, final Image image, final int n, final int n2, final int n3) {
        graphics.drawImage(image, n, n2, n3);
    }
    
    static void method_0214(final Graphics graphics, final Image image, final int n, final int n2, final int n3, final int n4, final int n5, final int n6, final int n7, final int n8) {
        graphics.drawRegion(image, n, n2, n3, n4, n5, n6, n7, n8);
    }
    
    static void method_0215(final int n, final int n2, int min, int n3, int n4, final int n5) {
        final Image[] array;
        final int length = (array = cGame.field_0241[n][n2]).length;
        min = Math.min(min, 4096);
        final int n7;
        final int n6 = (n7 = length * min - 1 >> 12) << 1;
        final byte[] array2 = cGame.field_0240[n][n2];
        final Image image = array[n7];
        if (n5 != 2) {
            n3 += array2[n6];
        }
        else {
            n3 -= array2[n6] + image.getWidth();
        }
        n4 += array2[n6 + 1];
        if (n5 == 0) {
            method_0213(cGame.field_0179, image, n3, n4, 0);
            return;
        }
        method_0214(cGame.field_0179, image, 0, 0, image.getWidth(), image.getHeight(), n5, n3, n4, 0);
    }
    
    private static void method_0216(final Graphics graphics, int n, int n2, int n3, int n4) {
        final int clipX;
        final int n5 = (clipX = graphics.getClipX()) + graphics.getClipWidth();
        final int clipY;
        final int n6 = (clipY = graphics.getClipY()) + graphics.getClipHeight();
        if (n >= n5 || n + n3 < clipX || n2 >= n6 || n2 + n4 < clipY) {
            return;
        }
        if (n < clipX) {
            final int n7 = clipX - n;
            n += n7;
            n3 -= n7;
        }
        if (n + n3 >= n5) {
            n3 -= n + n3 - n5;
        }
        if (n2 < clipY) {
            final int n8 = clipY - n2;
            n2 += n8;
            n4 -= n8;
        }
        if (n2 + n4 >= n6) {
            n4 -= n2 + n4 - n6;
        }
        graphics.fillRect(n, n2, n3, n4);
    }
    
    private static void method_0217(final Graphics graphics, final int n, final int n2, final int n3, final int n4) {
        graphics.drawRect(n, n2, n3, n4);
    }
    
    private static void method_0218(final Graphics graphics, final int n, final int n2, final int n3, final int n4, final int n5, final int n6) {
        final int clipX;
        final int n7 = (clipX = graphics.getClipX()) + graphics.getClipWidth();
        final int clipY;
        final int n8 = (clipY = graphics.getClipY()) + graphics.getClipHeight();
        if (n < clipX && n3 < clipX && n5 < clipX) {
            return;
        }
        if (n > n7 && n3 > n7 && n5 > n7) {
            return;
        }
        if (n2 < clipY && n4 < clipY && n6 < clipY) {
            return;
        }
        if (n2 > n8 && n4 > n8 && n6 > n8) {
            return;
        }
        graphics.fillTriangle(n, n2, n3, n4, n5, n6);
    }
    
    private static void method_0219() {
        cGame.field_0437 = new byte[180];
        method_0220(null);
        cGame.field_0439 = new StringBuffer(15);
    }
    
    private static void method_0220(final byte[] array) {
        cGame.field_0438 = 0;
        method_0221(array);
    }
    
    private static void method_0221(final byte[] array) {
        if (array != null) {
            System.arraycopy(array, 0, cGame.field_0437, cGame.field_0438, array.length);
            cGame.field_0438 += array.length;
        }
    }
    
    private static void method_0222(final int i, final boolean b) {
        if (i == 0) {
            cGame.field_0437[cGame.field_0438++] = 48;
            return;
        }
        cGame.field_0439.delete(0, 14);
        cGame.field_0439.append(i);
        for (int length = cGame.field_0439.length(), j = 0; j < length; ++j) {
            cGame.field_0437[cGame.field_0438++] = (byte)(cGame.field_0439.charAt(j) & '\u00ff');
            if (b && (length - j - 1) % 3 == 0 && j < length - 1) {
                cGame.field_0437[cGame.field_0438++] = cGame.field_0256[12][0];
            }
        }
    }
    
    private static void method_0223(final int n, final boolean b) {
        int n2 = 0;
        final int n3 = n / 60000;
        final int n4 = (n - n3 * 60000) / 1000;
        if (b) {
            n2 = n % 1000 / 10;
        }
        if (n3 < 10) {
            method_0222(0, false);
        }
        method_0222(n3, false);
        method_0224(':');
        if (n4 < 10) {
            method_0222(0, false);
        }
        method_0222(n4, false);
        if (b) {
            method_0224(':');
            if (n2 < 10) {
                method_0222(0, false);
            }
            method_0222(n2, false);
        }
    }
    
    private static void method_0224(final char c) {
        cGame.field_0437[cGame.field_0438++] = (byte)(c & '\u00ff');
    }
    
    private static void method_0225(final byte[] array, final int n, final int n2, final int n3, final int n4, final int n5) {
        if (array == cGame.field_0437) {
            cGame.field_0437[cGame.field_0438] = 0;
        }
        cGame.field_0243[method_0405(n)].method_0019(method_0406(n));
        cGame.field_0243[method_0405(n)].method_0022(cGame.field_0179, array, n2, n3, n4, n5);
    }
    
    private static int method_0226(final byte[] array, final int n, final int n2) {
        if (array == cGame.field_0437) {
            cGame.field_0437[cGame.field_0438] = 0;
        }
        cGame.field_0243[method_0405(n)].method_0021(array, 0, n2);
        return class_0000.field_0025;
    }
    
    private static int method_0227(final int n) {
        return class_0000.field_0025;
    }
    
    private static int method_0228(final byte[] array, final int n, final int n2) {
        if (array == cGame.field_0437) {
            cGame.field_0437[cGame.field_0438] = 0;
        }
        cGame.field_0243[method_0405(n)].method_0021(array, 0, n2);
        return class_0000.field_0026;
    }
    
    private static int method_0229(final int n) {
        return class_0000.field_0026;
    }
    
    private static String method_0230(final byte[] bytes) {
        try {
            return new String(bytes, "ISO-8859-1");
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    private static byte[] method_0231(final byte[] array) {
        final byte[] array2 = new byte[array.length];
        System.arraycopy(array, 0, array2, 0, array.length);
        return array2;
    }
    
    private static boolean method_0232(final boolean b) {
        RecordStore openRecordStore = null;
        RecordEnumeration enumerateRecords = null;
        try {
            cGame.field_0440 = new byte[318];
            enumerateRecords = (openRecordStore = RecordStore.openRecordStore("RaymanKart", false)).enumerateRecords((RecordFilter)null, (RecordComparator)null, false);
            if (b) {
                cGame.field_0440[0] = 17;
                cGame.field_0440[1] = 0;
                cGame.field_0440[2] = (byte)(class_0001.field_0048 ? 1 : 0);
                cGame.field_0440[4] = cGame.field_0225;
                cGame.field_0440[3] = (byte)(cGame.field_0173 ? 1 : 0);
                System.arraycopy(cGame.field_0218, 0, cGame.field_0440, 5, 302);
                System.arraycopy(cGame.field_0414, 0, cGame.field_0440, 307, 11);
                if (enumerateRecords.hasNextElement()) {
                    openRecordStore.setRecord(enumerateRecords.nextRecordId(), cGame.field_0440, 0, cGame.field_0440.length);
                }
                else {
                    openRecordStore.addRecord(cGame.field_0440, 0, cGame.field_0440.length);
                }
            }
            else {
                try {
                    cGame.field_0440 = openRecordStore.getRecord(enumerateRecords.nextRecordId());
                    if (cGame.field_0440[0] != 17 || cGame.field_0440.length != 318) {
                        throw new InvalidRecordIDException();
                    }
                    class_0001.field_0048 = (cGame.field_0440[2] != 0);
                    cGame.field_0173 = (cGame.field_0440[3] != 0);
                    cGame.field_0225 = cGame.field_0440[4];
                    System.arraycopy(cGame.field_0440, 5, cGame.field_0218, 0, 302);
                    System.arraycopy(cGame.field_0440, 307, cGame.field_0414, 0, 11);
                }
                catch (final InvalidRecordIDException ex) {
                    enumerateRecords.reset();
                    return false;
                }
            }
        }
        catch (final RecordStoreException ex2) {
            return false;
        }
        finally {
            if (enumerateRecords != null) {
                enumerateRecords.destroy();
            }
            if (openRecordStore != null) {
                try {
                    openRecordStore.closeRecordStore();
                }
                catch (final RecordStoreException ex3) {}
            }
        }
        return true;
    }
    
    private static void method_0233() throws Exception {
        cGame.field_0450 += cGame.field_0189;
        if (cGame.field_0450 < 0) {
            cGame.field_0450 = 0;
        }
        if (cGame.field_0197 != 0L && System.currentTimeMillis() - cGame.field_0197 < 1200L) {
            cGame.field_0200 = true;
        }
        if (cGame.field_0196 != 0L && System.currentTimeMillis() - cGame.field_0196 < 1200L) {
            cGame.field_0200 = true;
            return;
        }
        if (cGame.field_0450 < 550) {
            return;
        }
        if (cGame.field_0199 == 2 && method_0326()) {
            return;
        }
        if (cGame.field_0442 == 6) {
            method_0341();
            method_0234(1, false);
            return;
        }
        if (cGame.field_0442 == 8) {
            method_0234(3, true);
            return;
        }
        if (cGame.field_0442 == 14) {
            method_0234(15, true);
            return;
        }
        if (cGame.field_0442 == 13) {
            method_0234(11, true);
            return;
        }
        if (cGame.field_0442 == 15) {
            method_0361();
            method_0234(9, false);
            return;
        }
        if (cGame.field_0442 == 22) {
            method_0234(11, true);
            return;
        }
        if (cGame.field_0442 == 16 || cGame.field_0442 == 17) {
            method_0234(11, true);
            return;
        }
        if (cGame.field_0442 == 3 || cGame.field_0442 == 19) {
            method_0234(9, false);
            return;
        }
        if (cGame.field_0442 == 10) {
            method_0333();
            return;
        }
        method_0234(13, false);
    }
    
    private static void method_0234(final int n, final boolean b) throws Exception {
        if (cGame.field_0446 && cGame.field_0477 != cGame.field_0476) {
            return;
        }
        if (cGame.field_0478 > 0) {
            --cGame.field_0478;
        }
        else if (cGame.field_0478 == 0) {
            cGame.field_0478 = -2;
        }
        if (cGame.field_0447 && cGame.field_0478 >= 0) {
            return;
        }
        int i = 0;
        final int n2 = (cGame.field_0469 - 1) * cGame.field_0468;
        if ((n & 0x4) != 0x0 && cGame.field_0182[1] < 0) {
            if (!cGame.field_0446 || cGame.field_0476 >= cGame.field_0468) {
                i = -cGame.field_0468;
            }
            else if (cGame.field_0468 != 1) {
                i = n2;
            }
        }
        else if ((n & 0x2) != 0x0 && cGame.field_0182[3] < 0) {
            if (!cGame.field_0446 || cGame.field_0476 % cGame.field_0468 != 0) {
                i = -1;
            }
            else {
                i = cGame.field_0468 - 1;
            }
        }
        else if ((n & 0x4) != 0x0 && cGame.field_0182[2] < 0) {
            if (!cGame.field_0446 || cGame.field_0476 < n2) {
                i = cGame.field_0468;
            }
            else if (cGame.field_0468 != 1) {
                i = -n2;
            }
        }
        else if ((n & 0x2) != 0x0 && cGame.field_0182[4] < 0) {
            if (!cGame.field_0446 || cGame.field_0476 % cGame.field_0468 != cGame.field_0468 - 1) {
                i = 1;
            }
            else {
                i = -(cGame.field_0468 - 1);
            }
        }
        if (i != 0) {
            if (!cGame.field_0446) {
                cGame.field_0445 = cGame.field_0443;
                cGame.field_0443 = method_0235(i, !b, true);
            }
            else if (cGame.field_0470 > 1) {
                cGame.field_0477 = cGame.field_0476 + i;
            }
        }
        if (((n & 0x8) != 0x0 && cGame.field_0182[5] < 0) || cGame.field_0478 == -2) {
            int n3 = 65534;
            if (cGame.field_0444.length > 2) {
                n3 = cGame.field_0444[cGame.field_0444.length - 1];
            }
            if (n3 != 65534 && (n3 & 0x20000) == 0x0 && (n3 & 0x10000) == 0x0) {
                method_0244(n3);
            }
        }
        else if ((n & 0x1) != 0x0) {
            int n4 = 65534;
            if (cGame.field_0182[13] < 0) {
                n4 = cGame.field_0444[cGame.field_0444.length - 2];
            }
            else if (cGame.field_0182[14] < 0) {
                n4 = cGame.field_0444[cGame.field_0444.length - 1];
            }
            if (n4 != 65534 && (n4 & 0x20000) == 0x0) {
                method_0244(n4);
            }
        }
    }
    
    private static int method_0235(int i, final boolean b, final boolean b2) {
        int n0 = cGame.field_0443;
        if (b2) {
            for (int n = (i < 0) ? -1 : 1; i != 0; i -= n) {
                do {
                    if ((n0 += n) < 1) {
                        n0 = cGame.field_0444.length - 3;
                    }
                    else {
                        if (n0 <= cGame.field_0444.length - 3) {
                            continue;
                        }
                        n0 = 1;
                    }
                } while ((b && (cGame.field_0444[n0] & 0x10000) != 0x0) || (cGame.field_0444[n0] & 0x20000) != 0x0);
            }
            return n0;
        }
        final int n2;
        if ((n2 = n0 + i) == 0) {
            return cGame.field_0468;
        }
        if (n2 == cGame.field_0444.length - 2) {
            return (cGame.field_0469 - 1) * cGame.field_0468 + 1;
        }
        if (n2 < 1 || n2 > cGame.field_0444.length - 3) {
            return cGame.field_0443;
        }
        if ((cGame.field_0444[n2] & 0x20000) != 0x0) {
            return cGame.field_0443;
        }
        return n2;
    }
    
    private static void method_0236(final int n) {
        method_0296();
        method_0239(n, 1);
    }
    
    private static void method_0237(final boolean n, final boolean field_556) {
        cGame.field_0555 = n;
        cGame.field_0556 = field_556;
        cGame.field_0199 = 4;
        cGame.field_0200 = true;
        cGame.field_0217 = 0;
        method_0248();
    }
    
    private static void method_0238() {
        cGame.field_0199 = 5;
        cGame.field_0200 = true;
        cGame.field_0217 = 0;
        method_0248();
    }
    
    private static void method_0239(final int _n, final int n0) {
        if (cGame.field_0199 == 7 && _n != 23 && _n != 25) {
            return;
        }
        cGame.field_0200 = true;
        cGame.field_0445 = -1;
        cGame.field_0442 = _n;
        cGame.field_0444 = cGame.field_0441[_n];
        cGame.field_0443 = n0;
        cGame.field_0450 = 0;
        method_0288(-1);
        cGame.field_0448 = 0;
        cGame.field_0449 = 0;
        cGame.field_0446 = false;
        cGame.field_0447 = false;
        cGame.field_0478 = -1;
        cGame.field_0468 = 1;
        method_0276();
        if (cGame.field_0199 != 8 && cGame.field_0199 != 7) {
            method_0494();
        }
        switch (cGame.field_0442) {
            case 0: {
                method_0288(147);
                if (cGame.field_0218[1] == 6 && cGame.field_0459 && cGame.field_0493) {
                    cGame.field_0218[1] = 3;
                    method_0425(0);
                    method_0239(1, 1);
                    break;
                }
                break;
            }
            case 5: {
                method_0298();
                for (int i = 1; i < cGame.field_0444.length - 2; ++i) {
                    if ((cGame.field_0444[i] & 0xFFFF) == 0xD) {
                        if (cGame.field_0218[8] != 0) {
                            cGame.field_0444[i] &= 0xFFFDFFFF;
                        }
                        else {
                            cGame.field_0444[i] |= 0x20000;
                        }
                    }
                    else if ((cGame.field_0444[i] & 0xFFFF) == 0x2C && !cGame.field_0459) {
                        cGame.field_0444[i] |= 0x20000;
                    }
                }
                break;
            }
            case 9: {
                for (int j = 0; j < cGame.field_0444.length; ++j) {}
                break;
            }
            case 4: {
                method_0288(148);
                break;
            }
            case 6: {
                cGame.field_0518 = 208;
                cGame.field_0519 = 0;
                cGame.field_0520 = 0;
                for (int k = 219; k <= 309; ++k) {
                    cGame.field_0243[method_0405(32)].method_0021(cGame.field_0256[k], 17, 176);
                    cGame.field_0519 += class_0000.field_0026;
                    if (class_0000.field_0026 > cGame.field_0520) {
                        cGame.field_0520 = class_0000.field_0026;
                    }
                }
                break;
            }
            case 7: {
                method_0346();
                break;
            }
            case 14: {
                method_0350();
                break;
            }
            case 13: {
                method_0354();
                break;
            }
            case 15: {
                method_0360();
                break;
            }
            case 16: {
                method_0368();
                break;
            }
            case 22: {
                method_0357();
                if (cGame.field_0529[cGame.field_0218[4]] == null) {
                    method_0358(cGame.field_0218[4], 0);
                    method_0358(cGame.field_0218[4], 1);
                }
                method_0288(155);
                break;
            }
            case 17: {
                method_0381();
                break;
            }
            case 19: {
                method_0384();
                break;
            }
            case 18: {
                cGame.field_0444[0] = 127 + cGame.field_0218[6];
                method_0288(157);
                break;
            }
            case 12: {
                method_0373();
                break;
            }
            case 20: {
                method_0379();
                break;
            }
        }
        if (cGame.field_0442 == 23 || cGame.field_0442 == 9) {
            for (int l = 1; l < cGame.field_0444.length - 2; ++l) {
                if ((cGame.field_0444[l] & 0xFFFF) == 0x11) {
                    cGame.field_0444[l] |= 0x20000;
                }
            }
        }
        for (int n = 1; n <= cGame.field_0444.length - 3; ++n) {
            if ((cGame.field_0444[n] & 0x20000) == 0x0) {
                ++cGame.field_0448;
                if ((cGame.field_0444[n] & 0x10000) == 0x0) {
                    ++cGame.field_0449;
                }
            }
        }
        if ((cGame.field_0444[cGame.field_0443] & 0x20000) != 0x0) {
            cGame.field_0443 = method_0235(1, false, true);
        }
    }
    
    private static int method_0240(final int n) {
        int n2 = -1;
        switch (n & 0xFFFF) {
            case 13: {
                n2 = 130;
                break;
            }
            case 41: {
                n2 = 131;
                break;
            }
            case 42: {
                n2 = 132;
                break;
            }
            case 44: {
                n2 = 133;
                break;
            }
            case 43: {
                n2 = 134;
                break;
            }
            case 45: {
                n2 = 135;
                break;
            }
            case 15: {
                n2 = 136;
                break;
            }
            case 16: {
                n2 = 139;
                break;
            }
            case 28: {
                n2 = 142;
                break;
            }
            case 17: {
                n2 = 140;
                break;
            }
            case 50: {
                n2 = 141;
                break;
            }
            case 48: {
                n2 = 143;
                break;
            }
            case 49: {
                n2 = 144;
                break;
            }
            case 52: {
                n2 = 145;
                break;
            }
            case 47: {
                n2 = 137;
                break;
            }
            case 46: {
                n2 = 138;
                break;
            }
        }
        return n2;
    }
    
    private static void method_0241() throws Exception {
        method_0236(23);
        cGame.field_0199 = 8;
        if (!cGame.field_0417) {
            class_0001.method_0050(0);
        }
        else if (cGame.field_0411.field_0126 <= cGame.field_0419) {
            class_0001.method_0060(0);
        }
        else {
            class_0001.method_0053(0);
        }
        cGame.field_0196 = cGame.field_0186;
    }
    
    private static void method_0242() {
        try {
            if (!cGame.field_0417) {
                class_0001.method_0060(0);
                method_0508();
                method_0510();
                return;
            }
            if (class_0001.field_0048 && (!class_0001.method_0055(0) || !class_0001.method_0056(5 + cGame.field_0218[4], 0)) && cGame.field_0411.field_0126 <= cGame.field_0419) {
                class_0001.method_0048(5 + cGame.field_0218[4], 0, -1);
                return;
            }
            if (class_0001.method_0055(0)) {
                class_0001.method_0057(0);
            }
        }
        catch (final Throwable t) {}
    }
    
    private static boolean method_0243(final int n) {
        switch (n) {
            case 0: {
                cGame.field_0465 = 0L;
                cGame.field_0466 = true;
                method_0259();
                cGame.field_0236.method_0007(0);
                break;
            }
            case 1: {
                cGame.field_0236.method_0008(0, 1);
                break;
            }
            case 2: {
                cGame.field_0236.method_0005();
                break;
            }
            case 3: {
                method_0291();
                break;
            }
            default: {
                if (cGame.field_0218[0] == 3) {
                    method_0239(4, 2);
                }
                else {
                    method_0239(5, 1);
                }
                method_0205();
                cGame.field_0199 = 2;
                return true;
            }
        }
        return false;
    }
    
    private static void method_0244(int n) throws Exception {
        method_0205();
        if ((n & 0x10000) != 0x0) {
            return;
        }
        if (cGame.field_0478 > 0) {
            return;
        }
        n &= 0xFFFF;
        final int method_0299 = method_0299();
        if (!method_0245(n)) {
            if (cGame.field_0442 == 0) {
                cGame.field_0218[1] = (byte)(cGame.field_0443 - 1);
                if (cGame.field_0218[1] != 0) {
                    method_0425(0);
                }
                method_0239(1, 1);
                return;
            }
            if (cGame.field_0442 == 1) {
                switch (n) {
                    case 1: {
                        class_0001.field_0048 = true;
                        method_0237(false, false);
                        return;
                    }
                    case 2: {
                        method_0237(class_0001.field_0048 = false, false);
                        break;
                    }
                }
                return;
            }
            if (cGame.field_0442 == 2 || cGame.field_0442 == 24) {
                if (method_0300() == 19) {
                    switch (n) {
                        case 1: {
                            method_0392(cGame.field_0218[6]);
                            method_0297();
                            method_0297();
                            method_0236(14);
                            return;
                        }
                        case 2: {
                            method_0246();
                            break;
                        }
                    }
                    return;
                }
                switch (n) {
                    case 1: {
                        if (method_0299 == 14) {
                            method_0297();
                            method_0297();
                            method_0508();
                            method_0510();
                            cGame.field_0200 = true;
                            return;
                        }
                        if (method_0299 == 15) {
                            method_0250();
                            return;
                        }
                        if (method_0299 == 22) {
                            cGame.field_0219[5] = -1;
                            method_0237(true, false);
                            return;
                        }
                        if (method_0299 == 49) {
                            method_0210();
                            cGame.field_0218[0] = 1;
                            method_0232(true);
                        }
                        if (method_0299 == 50) {
                            method_0210();
                            method_0239(4, 2);
                            return;
                        }
                        break;
                    }
                    case 2: {
                        method_0246();
                        break;
                    }
                }
            }
            else {
                if (cGame.field_0442 == 25) {
                    switch (n) {
                        case 1: {
                            method_0297();
                            method_0508();
                            method_0510();
                            cGame.field_0200 = true;
                            return;
                        }
                        case 2: {
                            method_0297();
                            method_0237(true, false);
                            break;
                        }
                    }
                    return;
                }
                if (cGame.field_0442 == 3) {
                    switch (n) {
                        case 24: {
                            cGame.field_0199 = 6;
                            cGame.field_0217 = 0;
                            break;
                        }
                    }
                    return;
                }
                if (cGame.field_0442 == 4) {
                    switch (n) {
                        case 54:
                        case 55:
                        case 56: {
                            cGame.field_0218[0] = (byte)(cGame.field_0443 - 1);
                            method_0232(true);
                            method_0239(5, 1);
                            break;
                        }
                    }
                    return;
                }
                if (cGame.field_0442 == 5) {
                    cGame.field_0224 = false;
                    cGame.field_0222 = false;
                    cGame.field_0223 = false;
                    switch (n) {
                        case 13: {
                            cGame.field_0224 = true;
                            method_0254(cGame.field_0218[12], cGame.field_0218[9], cGame.field_0218[10], cGame.field_0218[11], cGame.field_0218[13]);
                            return;
                        }
                        case 42: {
                            method_0236(11);
                            return;
                        }
                        case 41: {
                            method_0236(14);
                            return;
                        }
                        case 44: {
                            method_0238();
                            return;
                        }
                        case 43: {
                            method_0236(9);
                            return;
                        }
                        case 15: {
                            method_0236(2);
                            return;
                        }
                        case 45: {
                            method_0236(6);
                            return;
                        }
                        case 52: {
                            method_0236(8);
                            break;
                        }
                    }
                    return;
                }
                if (cGame.field_0442 == 6) {
                    return;
                }
                if (cGame.field_0442 == 8) {
                    return;
                }
                if (cGame.field_0442 == 10) {
                    if (cGame.field_0506 != null) {
                        method_0251();
                    }
                }
                else {
                    if (cGame.field_0442 == 9) {
                        switch (n) {
                            case 50: {
                                method_0236(2);
                                return;
                            }
                            case 49: {
                                method_0236(2);
                                return;
                            }
                            case 45: {
                                method_0236(6);
                                return;
                            }
                            case 52: {
                                method_0236(8);
                                return;
                            }
                            case 48: {
                                method_0236(7);
                                break;
                            }
                        }
                        return;
                    }
                    if (cGame.field_0442 == 11) {
                        cGame.field_0222 = false;
                        cGame.field_0223 = false;
                        switch (n) {
                            case 47: {
                                cGame.field_0223 = true;
                                method_0236(17);
                                return;
                            }
                            case 46: {
                                cGame.field_0222 = true;
                                method_0236(14);
                                break;
                            }
                        }
                        return;
                    }
                    if (cGame.field_0442 == 14) {
                        if (n >= 99 && n < 105) {
                            method_0310(cGame.field_0218[2] = (byte)(cGame.field_0443 - 1));
                            method_0236(13);
                        }
                    }
                    else if (cGame.field_0442 == 13) {
                        if (n >= 105 && n < 111) {
                            cGame.field_0218[3] = (byte)(cGame.field_0443 - 1);
                            if (cGame.field_0489 == cGame.field_0218[3]) {
                                cGame.field_0489 = -1;
                            }
                            method_0297();
                            if (cGame.field_0223) {
                                cGame.field_0218[189 + cGame.field_0218[6]] = cGame.field_0218[2];
                                cGame.field_0218[192 + cGame.field_0218[6]] = cGame.field_0218[3];
                                method_0297();
                                method_0236(19);
                                return;
                            }
                            method_0236(15);
                        }
                    }
                    else if (cGame.field_0442 == 15) {
                        if (n >= 111 && n < 120) {
                            cGame.field_0218[4] = (byte)(cGame.field_0443 - 1);
                            method_0236(16);
                        }
                    }
                    else if (cGame.field_0442 == 16) {
                        if ((cGame.field_0444[cGame.field_0443] & 0x10000) == 0x0) {
                            final int n2;
                            if ((n2 = (cGame.field_0444[cGame.field_0443] & 0xFFFF)) == 119) {
                                cGame.field_0218[5] = 0;
                            }
                            else if (n2 == 120) {
                                cGame.field_0218[5] = 1;
                            }
                            else if (n2 == 121) {
                                cGame.field_0218[5] = 2;
                            }
                            else if (n2 == 122) {
                                cGame.field_0218[5] = 3;
                            }
                            if (cGame.field_0222) {
                                method_0236(22);
                                return;
                            }
                            method_0254(cGame.field_0218[5], cGame.field_0218[2], cGame.field_0218[3], cGame.field_0218[4], (byte)(-1));
                        }
                    }
                    else {
                        if (cGame.field_0442 == 22) {
                            cGame.field_0218[7] = (byte)(cGame.field_0443 - 1);
                            method_0254(cGame.field_0218[5], cGame.field_0218[2], cGame.field_0218[3], cGame.field_0218[4], cGame.field_0218[7]);
                            return;
                        }
                        if (cGame.field_0442 == 17) {
                            if (n >= 127 && n < 130) {
                                method_0308(cGame.field_0218[6] = (byte)(cGame.field_0443 - 1));
                                if (cGame.field_0218[189 + cGame.field_0218[6]] == -1) {
                                    method_0236(14);
                                    return;
                                }
                                method_0236(18);
                            }
                        }
                        else {
                            if (cGame.field_0442 == 18) {
                                method_0297();
                                switch (n) {
                                    case 91: {
                                        method_0392(cGame.field_0218[6]);
                                        method_0236(14);
                                        return;
                                    }
                                    case 90: {
                                        method_0236(19);
                                        break;
                                    }
                                }
                                return;
                            }
                            if (cGame.field_0442 == 19) {
                                final byte b = cGame.field_0218[6];
                                switch (n) {
                                    case 92: {
                                        final byte b2 = cGame.field_0218[186 + b];
                                        cGame.field_0218[2] = cGame.field_0218[189 + cGame.field_0218[6]];
                                        cGame.field_0218[4] = cGame.field_0548[b][b2 * 2];
                                        method_0254(cGame.field_0218[5] = cGame.field_0548[b][b2 * 2 + 1], cGame.field_0218[2], cGame.field_0218[3], cGame.field_0218[4], (byte)(-1));
                                        break;
                                    }
                                    case 93: {
                                        method_0236(2);
                                        break;
                                    }
                                }
                                cGame.field_0549 = -1;
                                cGame.field_0550 = 5;
                                cGame.field_0200 = true;
                                return;
                            }
                            if (cGame.field_0442 == 12) {
                                if (n == 6) {
                                    if (cGame.field_0545) {
                                        cGame.field_0545 = false;
                                    }
                                    else if (cGame.field_0484 != -1 || cGame.field_0488 != -1 || cGame.field_0486 != -1 || cGame.field_0489 != -1) {
                                        method_0276();
                                        cGame.field_0545 = true;
                                    }
                                    cGame.field_0200 = true;
                                    if (!cGame.field_0545) {
                                        if (cGame.field_0459 && cGame.field_0218[22] == 0 && ((cGame.field_0218[17] & 0xFF) << 24 | (cGame.field_0218[18] & 0xFF) << 16 | (cGame.field_0218[19] & 0xFF) << 8 | (cGame.field_0218[20] & 0xFF)) >= 1800000 && cGame.field_0218[4] >= 7 && cGame.field_0218[5] >= 2) {
                                            cGame.field_0218[22] = 1;
                                            method_0239(21, 1);
                                        }
                                        else {
                                            method_0297();
                                            method_0297();
                                            method_0247();
                                        }
                                    }
                                    cGame.field_0224 = false;
                                }
                            }
                            else if (cGame.field_0442 == 20) {
                                if (cGame.field_0222) {
                                    if (n == 97) {
                                        method_0297();
                                        method_0254(cGame.field_0218[5], cGame.field_0218[2], cGame.field_0218[3], cGame.field_0218[4], cGame.field_0218[7]);
                                    }
                                }
                                else if (n == 93) {
                                    method_0392(cGame.field_0218[6]);
                                    method_0297();
                                    method_0297();
                                    method_0247();
                                }
                            }
                            else if (cGame.field_0442 == 21) {
                                method_0239(5, 1);
                                if (n == 1) {
                                    method_0238();
                                    return;
                                }
                                method_0247();
                            }
                            else if (cGame.field_0442 == 23) {
                                switch (n) {
                                    case 13: {
                                        method_0246();
                                        return;
                                    }
                                    case 14:
                                    case 15:
                                    case 22: {
                                        method_0236(24);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private static boolean method_0245(final int n) throws Exception {
        switch (n) {
            case 0: {
                method_0246();
                break;
            }
            case 3:
            case 5:
            case 7: {
                method_0249();
                break;
            }
            case 16: {
                method_0253();
                break;
            }
            case 28: {
                method_0252();
                break;
            }
            case 17: {
                break;
            }
            default: {
                return false;
            }
        }
        return true;
    }
    
    private static void method_0246() throws Exception {
        if (cGame.field_0442 == 10) {
            method_0330();
            method_0237(false, true);
            return;
        }
        if (cGame.field_0442 == 23) {
            method_0242();
        }
        else if (cGame.field_0442 == 20) {
            method_0247();
        }
        cGame.field_0200 = true;
        method_0297();
    }
    
    private static void method_0247() {
        if (!class_0001.field_0048) {
            return;
        }
        if (cGame.field_0199 != 2) {
            return;
        }
        try {
            if (!cGame.field_0464) {
                class_0001.method_0048(0, 0, 3);
                cGame.field_0464 = true;
            }
        }
        catch (final Exception ex) {}
    }
    
    private static void method_0248() {
        try {
            cGame.field_0464 = false;
            class_0001.method_0060(0);
        }
        catch (final Exception ex) {}
    }
    
    private static void method_0249() throws Exception {
        int n;
        if (((n = cGame.field_0444[cGame.field_0443]) & 0x10000) != 0x0) {
            return;
        }
        if (cGame.field_0444.length <= 3) {
            n = 65534;
        }
        if (cGame.field_0447) {
            if (cGame.field_0478 != -2) {
                cGame.field_0478 = 8;
                return;
            }
            cGame.field_0478 = -1;
        }
        method_0244(n);
    }
    
    private static void method_0250() {
        cGame.field_0199 = -1;
        method_0232(true);
    }
    
    private static void method_0251() {
        method_0232(true);
        try {
            GloftRKRT.s_midlet.platformRequest(cGame.field_0506);
        }
        catch (final Exception ex) {}
        cGame.field_0199 = -1;
    }
    
    private static void method_0252() {
        final int n = 1;
        ++field_0218[n];
        if (cGame.field_0218[1] == 6) {
            cGame.field_0218[1] = 0;
        }
        method_0425(0);
        method_0288(-1);
        cGame.field_0200 = true;
    }
    
    private static void method_0253() throws Exception {
        class_0001.field_0048 = !class_0001.field_0048;
        method_0205();
        if (cGame.field_0199 == 2) {
            if (class_0001.field_0048) {
                if (!cGame.field_0464 && cGame.field_0442 == 9) {
                    method_0247();
                    cGame.field_0200 = true;
                    return;
                }
                class_0001.method_0057(0);
            }
            else {
                class_0001.method_0053(0);
            }
        }
        cGame.field_0200 = true;
    }
    
    private static void method_0254(final byte b, final byte b2, final byte b3, final byte b4, final byte b5) {
        method_0248();
        cGame.field_0218[5] = b;
        cGame.field_0218[2] = b2;
        cGame.field_0218[3] = b3;
        cGame.field_0218[4] = b4;
        cGame.field_0218[7] = b5 != -1 ? b5 : 2;
        cGame.field_0218[9] = cGame.field_0218[2];
        cGame.field_0218[10] = cGame.field_0218[3];
        cGame.field_0218[11] = cGame.field_0218[4];
        cGame.field_0218[12] = cGame.field_0218[5];
        cGame.field_0218[13] = cGame.field_0218[7];
        if (cGame.field_0222) {
            cGame.field_0218[8] = 1;
        }
        else if (cGame.field_0223) {
            cGame.field_0218[8] = 2;
        }
        else if (!cGame.field_0224) {
            cGame.field_0218[8] = 3;
        }
        else if (cGame.field_0218[8] == 1) {
            cGame.field_0222 = true;
            method_0236(11);
            method_0236(14);
            method_0236(15);
            method_0236(16);
            method_0236(22);
        }
        else if (cGame.field_0218[8] == 2) {
            cGame.field_0223 = true;
            method_0236(11);
            method_0236(17);
            method_0236(19);
        }
        else {
            method_0236(14);
            method_0236(15);
            method_0236(16);
        }
        method_0313(cGame.field_0218[4]);
        method_0315(cGame.field_0218[4], cGame.field_0218[5]);
        method_0296();
        cGame.field_0200 = true;
        cGame.field_0199 = 3;
        cGame.field_0217 = 0;
    }
    
    private static void method_0255() {
        if (cGame.field_0445 == 1 && cGame.field_0442 == 5) {
            cGame.field_0200 = true;
        }
        method_0277(8, 300);
        if (cGame.field_0442 == 1 || cGame.field_0442 == 24 || cGame.field_0442 == 25 || cGame.field_0442 == 2) {
            if (cGame.field_0200) {
                method_0257();
            }
        }
        else if (cGame.field_0442 == 3) {
            method_0259();
        }
        else if (cGame.field_0442 == 5) {
            method_0260();
        }
        else if (cGame.field_0442 == 23) {
            method_0256();
        }
        else if (cGame.field_0442 == 8) {
            method_0343();
        }
        else if (cGame.field_0442 == 6) {
            method_0342();
        }
        else if (cGame.field_0442 == 7) {
            method_0347();
        }
        else if (cGame.field_0442 == 10) {
            method_0336();
        }
        else if (cGame.field_0442 == 15) {
            method_0362();
        }
        else if (cGame.field_0442 == 14) {
            method_0351();
        }
        else if (cGame.field_0442 == 13) {
            method_0355();
        }
        else if (cGame.field_0442 == 16) {
            method_0369();
        }
        else if (cGame.field_0442 == 22) {
            method_0372();
        }
        else if (cGame.field_0442 == 17) {
            method_0382();
        }
        else if (cGame.field_0442 == 19) {
            method_0385();
        }
        else if (cGame.field_0442 == 20) {
            method_0380();
        }
        else if (cGame.field_0442 == 21) {
            method_0258();
        }
        else if (cGame.field_0442 == 12) {
            method_0374();
        }
        else {
            method_0261();
        }
        cGame.field_0200 = false;
        if (cGame.field_0445 != -1) {
            cGame.field_0445 = -1;
            cGame.field_0200 = true;
        }
    }
    
    private static void method_0256() {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        method_0287(0, 0, 176, 208);
        method_0262(88, 104, 64, 513, 64, 1, 4);
        method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 64);
    }
    
    private static void method_0257() {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        int n = 258;
        if (cGame.field_0442 == 24 || cGame.field_0442 == 25) {
            method_0287(0, 0, 176, 208);
            n = 64;
        }
        else {
            method_0286(0, 0, 176, 208);
        }
        byte[] bArr;
        if (method_0299() == 50) {
            bArr = cGame.field_0437;
            method_0220(cGame.field_0256[51]);
            method_0224(' ');
            method_0221(cGame.field_0256[cGame.field_0444[0]]);
        }
        else {
            bArr = cGame.field_0256[cGame.field_0444[0]];
        }
        method_0225(bArr, 64, 88, 104, 3, 170);
        method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, n);
    }
    
    private static void method_0258() {
        if (cGame.field_0200) {
            method_0449(cGame.field_0179, 0, 0, 176, 208);
            method_0286(0, 0, 176, 208);
            method_0225(cGame.field_0256[cGame.field_0444[0]], 513, 88, 104, 3, 170);
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
    }
    
    private static void method_0259() {
        if (cGame.field_0200) {
            method_0286(0, 0, 176, 208);
        }
        if (300L < cGame.field_0186 - cGame.field_0465 || cGame.field_0200) {
            if (300L < cGame.field_0186 - cGame.field_0465) {
                cGame.field_0466 = !cGame.field_0466;
                cGame.field_0465 = cGame.field_0186;
            }
            final int method_0226 = method_0226(cGame.field_0256[cGame.field_0444[1]], 64, 170);
            final int method_227 = method_0229(64);
            if (cGame.field_0466) {
                method_0225(cGame.field_0256[cGame.field_0444[1]], 64, 88, 166, 3, 170);
                return;
            }
            method_0286(88 - (method_0226 >> 1) - 1, 166 - (method_227 >> 1) - 1, method_0226 + 2, method_227 + 2);
        }
    }
    
    private static void method_0260() {
        if (cGame.field_0445 != -1 || cGame.field_0200) {
            method_0288(method_0240(cGame.field_0444[cGame.field_0443]));
        }
        if (cGame.field_0200) {
            method_0286(0, 0, 176, 208);
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        if (cGame.field_0459 && cGame.field_0218[21] == 0 && (cGame.field_0516 != 0 || cGame.field_0517 != 0)) {
            method_0275(cGame.field_0516, cGame.field_0517);
        }
        method_0262(4, 128 - (((cGame.field_0444[1] & 0x20000) == 0x0) ? 6 : 0), 64, 513, 64, 4, 4);
        if (cGame.field_0459 && cGame.field_0218[21] == 0) {
            method_0274(cGame.field_0516, cGame.field_0517, true);
        }
        method_0289(cGame.field_0200);
    }
    
    private static void method_0261() {
        final int method_0240;
        if ((cGame.field_0445 != -1 || cGame.field_0200) && (method_0240 = method_0240(cGame.field_0444[cGame.field_0443])) != -1) {
            method_0288(method_0240);
        }
        if (cGame.field_0200) {
            method_0449(cGame.field_0179, 0, 0, 176, 208);
            method_0286(0, 0, 176, 208);
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        method_0262(88, 104, 64, 513, 64, 1, 4);
        method_0289(cGame.field_0200);
    }
    
    private static void method_0262(final int n, final int n2, final int n3, final int n4, final int n5, final int n6, final int n7) {
        if (!cGame.field_0200 && cGame.field_0445 == -1) {
            return;
        }
        final int n8 = cGame.field_0243[method_0405(n3)].method_0010() + n7;
        final int n9 = (cGame.field_0448 - 1) * n8;
        final int n10 = n2 - (n9 >> 1);
        if (cGame.field_0200 && cGame.field_0444[0] != 65534) {
            method_0266(3, n10 - n8, 170, n9 + (n8 << 1), 513, cGame.field_0444[0] & 0xFFFF);
        }
        int n11 = -1;
        if (!cGame.field_0200) {
            for (int i = 1; i <= cGame.field_0444.length - 3; ++i) {
                if ((cGame.field_0444[i] & 0x20000) == 0x0) {
                    ++n11;
                    if (i == cGame.field_0443 || i == cGame.field_0445) {
                        method_0264(cGame.field_0444[i] & 0xFFFF);
                        method_0263(cGame.field_0437, (i == cGame.field_0445) ? n4 : n3, n, n10 + n11 * n8, n6);
                    }
                }
            }
        }
        int n12 = -1;
        for (int j = 1; j <= cGame.field_0444.length - 3; ++j) {
            final int n14;
            final int n13 = (n14 = cGame.field_0444[j]) & 0xFFFF;
            if ((n14 & 0x20000) == 0x0) {
                ++n12;
                if (cGame.field_0200 || j == cGame.field_0443 || j == cGame.field_0445) {
                    method_0264(n13);
                    int n15 = n4;
                    if (j != cGame.field_0443) {
                        if (n13 == 44) {
                            n15 = 512;
                        }
                        else if ((n14 & 0x10000) == 0x0) {
                            n15 = n3;
                        }
                        else {
                            n15 = n5;
                        }
                    }
                    final int n16 = n10 + n12 * n8;
                    method_0225(cGame.field_0437, n15, n, n16, n6 | 0x2, 0);
                    if (n13 == 44) {
                        cGame.field_0516 = n + method_0227(n15) + 10;
                        if (n6 == 1) {
                            cGame.field_0516 -= method_0227(n15) >> 1;
                        }
                        else if (n6 == 8) {
                            cGame.field_0516 -= method_0227(n15) << 1;
                        }
                        cGame.field_0517 = n16 - 4;
                    }
                }
            }
        }
        cGame.field_0445 = -1;
    }
    
    private static void method_0263(final byte[] array, final int n, final int n2, final int n3, final int n4) {
        final int method_0226 = method_0226(array, n, 0);
        final int method_227 = method_0229(n);
        int n5;
        if (n4 == 1) {
            n5 = -(method_0226 >> 1);
        }
        else if (n4 == 4) {
            n5 = 0;
        }
        else {
            n5 = -method_0226;
        }
        method_0286(n2 + n5 - 1, n3 - (method_227 >> 1) - 4, method_0226 + 2, method_227 + 4);
    }
    
    private static void method_0264(final int n) {
        int n2 = 0;
        switch (n) {
            case 16: {
                n2 = (class_0001.field_0048 ? 18 : 19);
                break;
            }
            case 17: {
                n2 = (cGame.field_0173 ? 18 : 19);
                break;
            }
            case 50: {
                n2 = 54 + cGame.field_0218[0];
                break;
            }
            case 28: {
                n2 = 29 + cGame.field_0218[1];
                break;
            }
            default: {
                method_0220(cGame.field_0256[n]);
                return;
            }
        }
        method_0220(cGame.field_0256[n]);
        method_0221(cGame.field_0256[11]);
        method_0221(cGame.field_0256[n2]);
    }
    
    private static void method_0265(int n, int n2, final int n3, final int n4, final int n5, final int n6) {
        final int n7 = n;
        n = n2;
        n2 = n7;
        if ((n & 0xFFFF) != 0xFFFE && (n & 0x20000) == 0x0) {
            method_0225(cGame.field_0256[n], n6, n3 + 3, n5 + 2, 36, 0);
        }
        if ((n2 & 0xFFFF) != 0xFFFE && (n2 & 0x20000) == 0x0) {
            method_0225(cGame.field_0256[n2], n6, n4 - 3, n5 + 2, 40, 0);
        }
    }
    
    private static void method_0266(final int n, final int n2, int n3, int n4, final int n5, final int n6) {
        n4 -= 2;
        n3 -= 2;
        cGame.field_0179.setColor(16252936);
        method_0268(n + 1, n + n3 - 1, n2);
        method_0268(n + 1, n + n3 - 1, n2 + n4);
        method_0269(n, n2 + 1, n2 + n4 - 1);
        method_0269(n + n3, n2 + 1, n2 + n4 - 1);
        if (n5 != -1 && n6 != 65534) {
            method_0226(cGame.field_0256[n6], n5, 0);
            method_0225(cGame.field_0256[n6], n5, n + (n3 >> 1), n2, 3, 0);
        }
    }
    
    private static void method_0267(final boolean b, final boolean b2, final int n, final int n2, final int n3, final int color, int n4) {
        final boolean b3;
        if (b3 = ((n4 & 0x10) != 0x0)) {
            n4 &= 0xFFFFFFEF;
        }
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        int n10;
        if (n4 == 3) {
            n5 = n;
            n6 = n;
            n7 = n2 - n3;
            n8 = n2 + n3;
            n9 = 4;
            n10 = 5;
        }
        else {
            n6 = n - n3;
            n5 = n + n3;
            n8 = n2;
            n7 = n2;
            if (n4 == 1) {
                n9 = 0;
                n10 = 1;
            }
            else {
                n9 = 2;
                n10 = 3;
            }
        }
        if (color != -1) {
            int n11 = 0;
            int n12 = 0;
            switch (n4) {
                case 1: {
                    n11 = 12;
                    n12 = 15;
                    break;
                }
                case 2: {
                    n11 = 13;
                    n12 = 18;
                    break;
                }
                case 3: {
                    n11 = 18;
                    n12 = 13;
                    break;
                }
            }
            int n14;
            int n13;
            int n15;
            int n16;
            if (n4 == 3) {
                n13 = (n14 = n - n11 / 2 - 1);
                n15 = n2 - n3 - n12 - 1;
                n16 = n2 + n3 - 1;
            }
            else {
                n14 = n - n3 - n11 - 1;
                n13 = n + n3 - 1;
                n16 = (n15 = n2 - n12 / 2 - 1);
            }
            final int n18;
            final int n17 = n18 = n11 + 2;
            final int n20;
            final int n19 = n20 = n12 + 2;
            if (color == -3) {
                method_0449(cGame.field_0179, n14, n15, n18, n20);
                method_0295(0, 0);
                method_0449(cGame.field_0179, n13, n16, n17, n19);
                method_0295(0, 0);
            }
            else if (color == -2) {
                method_0286(n14, n15, n18, n20);
                method_0286(n13, n16, n17, n19);
            }
            else {
                cGame.field_0179.setColor(color);
                method_0216(cGame.field_0179, n14, n15, n18, n20);
                method_0216(cGame.field_0179, n13, n16, n17, n19);
            }
        }
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        if (!b3) {
            if (cGame.field_0467 <= 0) {
                cGame.field_0467 = 2048;
            }
            if (b) {
                class_0002.method_0114(cGame.field_0244, n9, n6, n7, cGame.field_0467, 8192);
            }
            if (b2) {
                class_0002.method_0114(cGame.field_0244, n10, n5, n8, cGame.field_0467, 8192);
            }
            cGame.field_0467 -= cGame.field_0190;
        }
    }
    
    private static void method_0268(final int n, final int n2, final int n3) {
        cGame.field_0179.drawLine(n, n3, n2 + 1, n3);
        cGame.field_0179.drawLine(n, n3 + 1, n2 + 1, n3 + 1);
    }
    
    private static void method_0269(final int n, final int n2, final int n3) {
        cGame.field_0179.drawLine(n, n2, n, n3 + 1);
        cGame.field_0179.drawLine(n + 1, n2, n + 1, n3 + 1);
    }
    
    private static void method_0270(final int n, final int n2, final int n3) {
        if (cGame.field_0246 == null) {
            return;
        }
        cGame.field_0246.method_0019(0);
        for (int i = n; i < n2; i += 23) {
            cGame.field_0246.method_0015(cGame.field_0179, 1, i, n3, 0, 0, 0);
        }
    }
    
    private static void method_0271(final int color, final int n, final int n2, final boolean b) {
        if (color != -1) {
            cGame.field_0179.setColor(color);
            method_0216(cGame.field_0179, 0, n, 176, n2 - (b ? 0 : 2));
        }
        if (b) {
            method_0270(0, 176, n);
            method_0270(-5, 176, n + n2);
            return;
        }
        method_0270(0, 176, n);
    }
    
    private static void method_0272() {
        method_0273(175);
    }
    
    private static void method_0273(final int n) {
        method_0220(cGame.field_0256[20]);
        method_0221(cGame.field_0256[11]);
        method_0222((cGame.field_0218[17] & 0xFF) << 24 | (cGame.field_0218[18] & 0xFF) << 16 | (cGame.field_0218[19] & 0xFF) << 8 | (cGame.field_0218[20] & 0xFF), true);
        method_0225(cGame.field_0437, 258, 3, n, 20, 0);
        if (!cGame.field_0222 && !cGame.field_0223) {
            method_0220(cGame.field_0256[26]);
            method_0221(cGame.field_0256[11]);
            method_0222(method_0324(), false);
            method_0224('%');
            method_0225(cGame.field_0437, 258, 173, n, 24, 0);
        }
    }
    
    private static void method_0274(final int n, final int n2, final boolean b) {
        if ((cGame.field_0456 != 2 && !cGame.field_0458) || cGame.field_0200 || b) {
            cGame.field_0250.method_0019(0);
            cGame.field_0250.method_0015(cGame.field_0179, (cGame.field_0457 == 0 && !cGame.field_0458) ? 6 : 5, n, n2, 0, 0, 0);
        }
    }
    
    private static void method_0275(final int n, final int n2) {
        final int n3 = cGame.field_0250.field_0006[6] << 2;
        method_0286(n + cGame.field_0250.field_0008[n3 + 1] - 5, n2 + cGame.field_0250.field_0008[n3 + 2] - 1, 37, 17);
    }
    
    private static void method_0276() {
        cGame.field_0456 = 2;
        cGame.field_0457 = 1;
        cGame.field_0454 = 0;
        cGame.field_0455 = 0;
        cGame.field_0458 = false;
    }
    
    private static int method_0277(final int n, final int n2) {
        cGame.field_0456 = 2;
        if (cGame.field_0454 <= 0) {
            if (cGame.field_0455 / 2 >= n) {
                cGame.field_0458 = true;
            }
            cGame.field_0454 = n2 - cGame.field_0454;
            ++cGame.field_0455;
            if (cGame.field_0455 % 2 == 0) {
                cGame.field_0457 = (cGame.field_0456 = 1);
            }
            else {
                cGame.field_0457 = (cGame.field_0456 = 0);
            }
        }
        cGame.field_0454 -= cGame.field_0189;
        return cGame.field_0456;
    }
    
    private static void method_0278(final int n0, final int field_471, final int field_472, final int n, final int n2, final int n3, final int n4) {
        if (n0 <= 0) {
            final int max;
            cGame.field_0473 = new boolean[max = Math.max(Math.max(Math.max(Math.max(6, 6), 8), 4), 3)];
            cGame.field_0471 = new int[max];
            cGame.field_0472 = new int[max];
            return;
        }
        cGame.field_0446 = true;
        cGame.field_0447 = true;
        cGame.field_0478 = -1;
        cGame.field_0470 = n0;
        cGame.field_0468 = field_471;
        cGame.field_0469 = field_472;
        final int n5 = n - (field_471 - 1) * n3 / 2;
        for (int i = 0; i < n0; ++i) {
            cGame.field_0473[i] = false;
            cGame.field_0471[i] = n5 + i % field_471 * n3;
            cGame.field_0472[i] = n2 + i / field_471 * n4;
        }
        cGame.field_0476 = (cGame.field_0477 = cGame.field_0443 - 1);
        cGame.field_0474 = cGame.field_0471[cGame.field_0476];
        cGame.field_0475 = cGame.field_0472[cGame.field_0476];
    }
    
    private static void method_0279() {
        final int a = cGame.field_0471[cGame.field_0477] - cGame.field_0474;
        final int a2 = cGame.field_0472[cGame.field_0477] - cGame.field_0475;
        if (a == 0 && a2 == 0 && cGame.field_0476 != cGame.field_0477) {
            cGame.field_0476 = cGame.field_0477;
            cGame.field_0443 = cGame.field_0477 + 1;
            cGame.field_0200 = true;
        }
        if (a != 0) {
            if (Math.abs(a) <= 2) {
                cGame.field_0474 += a;
            }
            else {
                cGame.field_0474 += a * 3 / 4;
            }
        }
        if (a2 != 0) {
            if (Math.abs(a2) <= 2) {
                cGame.field_0475 += a2;
                return;
            }
            cGame.field_0475 += a2 * 3 / 4;
        }
    }
    
    private static void method_0280(final boolean b) {
        if (b) {
            if (cGame.field_0478 >= 0) {
                cGame.field_0246.method_0019((cGame.field_0478 % 2 == 0) ? 1 : 0);
            }
            else {
                cGame.field_0246.method_0019((cGame.field_0188 >> 1) % 3);
            }
            cGame.field_0246.method_0015(cGame.field_0179, 0, cGame.field_0474, cGame.field_0475, 0, 0, 0);
            return;
        }
        cGame.field_0246.method_0019(3);
        for (int i = 0; i < cGame.field_0470; ++i) {
            cGame.field_0246.method_0015(cGame.field_0179, 0, cGame.field_0471[i], cGame.field_0472[i], 0, 0, 0);
        }
    }
    
    private static void method_0281(final int n, final int n2, final int n3, final int n4) {
        if (cGame.field_0478 >= 0) {
            cGame.field_0246.method_0019((cGame.field_0478 % 2 == 0) ? 1 : 0);
        }
        else {
            cGame.field_0246.method_0019((cGame.field_0188 >> 1) % 3);
        }
        final int n5 = n3 >> 1;
        final int n6 = n4 >> 1;
        method_0449(cGame.field_0179, n - n5, 0, n3, 208);
        for (int i = n - n5; i < n + n5 + 4; i += 27) {
            cGame.field_0246.method_0015(cGame.field_0179, 3, i, n2 - n6, 0, 0, 0);
            cGame.field_0246.method_0015(cGame.field_0179, 3, i - 4, n2 + n6, 0, 0, 0);
        }
        method_0449(cGame.field_0179, 0, n2 - n6, 176, n4);
        for (int j = n2 - n6; j < n2 + n6 + 4; j += 25) {
            cGame.field_0246.method_0015(cGame.field_0179, 2, n - n5, j, 0, 0, 0);
            cGame.field_0246.method_0015(cGame.field_0179, 2, n + n5, j - 4, 0, 0, 0);
        }
        method_0449(cGame.field_0179, 0, 0, 176, 208);
    }
    
    private static void method_0282(final int n) {
        cGame.field_0246.method_0019(3);
        for (int i = 0; i < cGame.field_0470; ++i) {
            cGame.field_0246.method_0015(cGame.field_0179, 0, cGame.field_0471[i], cGame.field_0472[i], 0, 0, 0);
        }
        cGame.field_0246.method_0019(0);
        cGame.field_0246.method_0015(cGame.field_0179, 0, cGame.field_0471[n], cGame.field_0472[n], 0, 0, 0);
    }
    
    private static void method_0283() {
        final int n = cGame.field_0471[cGame.field_0476];
        final int n2 = cGame.field_0472[cGame.field_0476];
        if (cGame.field_0476 != cGame.field_0477) {
            final int n3 = cGame.field_0471[cGame.field_0477];
            final int n4 = cGame.field_0472[cGame.field_0477];
            final int min = Math.min(n, n3);
            final int min2 = Math.min(n2, n4);
            method_0449(cGame.field_0179, min - 20, min2 - 19, Math.max(n, n3) - min + 40, Math.max(n2, n4) - min2 + 38);
            return;
        }
        method_0449(cGame.field_0179, n - 20, n2 - 19, 40, 38);
    }
    
    private static void method_0284(final int n) {
        cGame.field_0473[n] = true;
    }
    
    private static void method_0285() {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        final int n = (cGame.field_0442 != 17) ? -16 : 10;
        for (int i = 0; i < cGame.field_0470; ++i) {
            if (cGame.field_0473[i]) {
                method_0274(cGame.field_0471[i] - 18, cGame.field_0472[i] + n, i == cGame.field_0477 || i == cGame.field_0476);
            }
        }
    }
    
    private static void method_0286(final int n, final int n2, final int n3, final int n4) {
        final boolean b = cGame.field_0442 == 5 || cGame.field_0442 == 3;
        final boolean b2 = cGame.field_0442 == 3;
        final int n5 = (cGame.field_0442 != 3) ? 1 : 0;
        method_0449(cGame.field_0179, n, n2, n3, n4);
        if (cGame.field_0236 == null) {
            cGame.field_0179.setColor(16314528);
            method_0216(cGame.field_0179, n, n2, n3, n4);
        }
        else {
            cGame.field_0236.method_0019(n5);
            cGame.field_0236.method_0015(cGame.field_0179, 0, 88, 104, 0, 0, 0);
            method_0449(cGame.field_0179, 0, 0, 176, 208);
        }
        if (cGame.field_0237 != null && b && n3 == 176) {
            cGame.field_0237.method_0015(cGame.field_0179, 0, 88, 104, 0, 0, 0);
        }
        if (b2 && n3 == 176) {
            method_0225(cGame.field_0256[228], 64, 88, 208, 33, 0);
        }
        method_0449(cGame.field_0179, 0, 0, 176, 208);
    }
    
    private static void method_0287(final int n, final int n2, final int n3, final int n4) {
        method_0449(cGame.field_0179, 0, 178, 58, 30);
        cGame.field_0238[15].method_0015(cGame.field_0179, 7, 88, 178, 0, 0, 0);
        method_0449(cGame.field_0179, 106, 178, 70, 30);
        cGame.field_0238[15].method_0015(cGame.field_0179, 7, 88, 178, 0, 0, 0);
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        cGame.field_0179.setColor(0);
        for (int i = n2; i < n2 + n4; i += 4) {
            method_0216(cGame.field_0179, n, i, n3, 2);
        }
    }
    
    private static void method_0288(final int n) {
        if (n == cGame.field_0479) {
            return;
        }
        if ((cGame.field_0479 = n) <= 0) {
            cGame.field_0451 = null;
            return;
        }
        cGame.field_0451 = cGame.field_0256[n];
        cGame.field_0452 = 105;
        if (cGame.field_0451 == null) {
            cGame.field_0453 = -1;
            return;
        }
        cGame.field_0453 = method_0226(cGame.field_0451, 258, 0);
    }
    
    private static void method_0289(final boolean b) {
        if (cGame.field_0451 == null) {
            return;
        }
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        method_0271(5878265, 183, 12, b);
        method_0449(cGame.field_0179, 3, 0, 170, 208);
        cGame.field_0452 -= 2;
        if (cGame.field_0452 + cGame.field_0453 < 3) {
            cGame.field_0452 += 40 + cGame.field_0453;
        }
        method_0225(cGame.field_0451, 258, cGame.field_0452, 187, 20, 0);
        final int n;
        if ((n = cGame.field_0452 + cGame.field_0453 + 40) < 173) {
            method_0225(cGame.field_0451, 258, n, 187, 20, 0);
            final int n2;
            if ((n2 = n + cGame.field_0453 + 40) < 173) {
                method_0225(cGame.field_0451, 258, n2, 187, 20, 0);
            }
        }
    }
    
    private static void method_0290(final int n, final int n2) {
        cGame.field_0460 = Image.createImage(n, n2);
        cGame.field_0461 = cGame.field_0460.getGraphics();
        cGame.field_0462 = (cGame.field_0463 = 0);
    }
    
    private static void method_0291() {
        method_0290(176, 78);
    }
    
    private static void method_0292() {
        cGame.field_0461 = null;
        cGame.field_0460 = null;
    }
    
    private static void method_0293(final int n, final int field_463) {
        (cGame.field_0179 = cGame.field_0461).translate(cGame.field_0462 - n, cGame.field_0463 - field_463);
        if (cGame.field_0462 != n) {
            cGame.field_0462 = n;
        }
        if (cGame.field_0463 != field_463) {
            cGame.field_0463 = field_463;
        }
    }
    
    private static void method_0294() {
        method_0449(cGame.field_0179 = cGame.field_0180, 0, 0, 176, 208);
    }
    
    private static void method_0295(final int n, final int n2) {
        method_0213(cGame.field_0180, cGame.field_0460, n, n2, 20);
    }
    
    private static void method_0296() {
        ++cGame.field_0483;
        cGame.field_0480[cGame.field_0483] = cGame.field_0199;
        cGame.field_0481[cGame.field_0483] = cGame.field_0442;
        cGame.field_0482[cGame.field_0483] = cGame.field_0443;
    }
    
    private static void method_0297() {
        cGame.field_0199 = cGame.field_0480[cGame.field_0483];
        method_0239(cGame.field_0481[cGame.field_0483], cGame.field_0482[cGame.field_0483]);
        if (cGame.field_0483 >= 0) {
            --cGame.field_0483;
        }
    }
    
    private static void method_0298() {
        cGame.field_0483 = -1;
    }
    
    private static int method_0299() {
        if (cGame.field_0483 < 0) {
            return -1;
        }
        return cGame.field_0441[cGame.field_0481[cGame.field_0483]][cGame.field_0482[cGame.field_0483]] & 0xFFFF;
    }
    
    private static int method_0300() {
        if (cGame.field_0483 < 0) {
            return -1;
        }
        return cGame.field_0481[cGame.field_0483];
    }
    
    private static int method_0301() {
        int n = 24;
        if (cGame.field_0222) {
            n = 40;
        }
        for (int i = 7; i >= 0; --i) {
            if (cGame.field_0218[n + i] != 0) {
                return i + 1;
            }
        }
        return 1;
    }
    
    private static boolean method_0302(final int n) {
        int n2 = 24;
        if (cGame.field_0222) {
            n2 = 40;
        }
        return cGame.field_0218[n2 + n] == 0;
    }
    
    private static boolean method_0303(final int n, final int n2) {
        return (cGame.field_0218[24 + n] & method_0316(n2)) == 0x0;
    }
    
    private static boolean method_0304(final int n) {
        return n >= cGame.field_0218[14];
    }
    
    private static boolean method_0305(final int n) {
        return n >= cGame.field_0218[15];
    }
    
    private static boolean method_0306(final int n) {
        return n >= cGame.field_0218[16];
    }
    
    private static boolean method_0307(final int n) {
        return (cGame.field_0218[57] & 1 << n) != 0x0;
    }
    
    private static void method_0308(final int n) {
        cGame.field_0218[57] &= (byte)~(1 << n);
        if (cGame.field_0490 == n) {
            cGame.field_0490 = -1;
        }
    }
    
    private static boolean method_0309(final int n) {
        return (cGame.field_0218[56] & 1 << n) != 0x0;
    }
    
    private static void method_0310(final int n) {
        cGame.field_0218[56] &= (byte)~(1 << n);
        if (cGame.field_0488 == n) {
            cGame.field_0488 = -1;
        }
    }
    
    private static boolean method_0311(final int n) {
        int n2 = 32;
        if (cGame.field_0222) {
            n2 = 48;
        }
        return (cGame.field_0218[n2 + n] & method_0316(4)) != 0x0;
    }
    
    private static boolean method_0312(final int n) {
        int n2 = 32;
        if (cGame.field_0222) {
            n2 = 48;
        }
        return (cGame.field_0218[n2 + n] & method_0316(5)) != 0x0;
    }
    
    private static void method_0313(final int n) {
        int n2 = 32;
        if (cGame.field_0222) {
            n2 = 48;
            if (cGame.field_0485 == n) {
                cGame.field_0485 = -1;
            }
        }
        else if (cGame.field_0484 == n) {
            cGame.field_0484 = -1;
        }
        cGame.field_0218[n2 + n] &= (byte)~method_0316(4);
    }
    
    private static boolean method_0314(final int n, final int n2) {
        return (cGame.field_0218[32 + n] & method_0316(n2)) != 0x0;
    }
    
    private static void method_0315(final int n, final int n2) {
        if (cGame.field_0222 || cGame.field_0223) {
            return;
        }
        cGame.field_0218[32 + n] &= (byte)~method_0316(n2);
        for (int i = 0; i < 4; ++i) {
            if (method_0314(n, i)) {
                return;
            }
        }
        cGame.field_0218[32 + n] &= (byte)~method_0316(5);
    }
    
    private static int method_0316(final int n) {
        if (n >= 0) {
            return 1 << n;
        }
        return 0;
    }
    
    private static boolean method_0317(final int n) {
        return n <= ((cGame.field_0218[17] & 0xFF) << 24 | (cGame.field_0218[18] & 0xFF) << 16 | (cGame.field_0218[19] & 0xFF) << 8 | (cGame.field_0218[20] & 0xFF));
    }
    
    private static boolean method_0318() {
        cGame.field_0484 = -1;
        boolean b = false;
        for (int i = 0; i < 8; ++i) {
            final int[] array = cGame.field_0168[i];
            if (method_0302(i) && method_0317(array[0])) {
                cGame.field_0484 = i;
                b = true;
                cGame.field_0218[24 + i] |= (byte)method_0316(4);
                cGame.field_0218[32 + i] |= (byte)method_0316(4);
            }
        }
        return b;
    }
    
    private static boolean method_0319() {
        cGame.field_0486 = -1;
        cGame.field_0487 = -1;
        boolean b = false;
        for (int i = 0; i < 8; ++i) {
            for (int j = 0; j < 4; ++j) {
                final int[] array = cGame.field_0168[i];
                final int n = j + 1;
                if (method_0303(i, j) && method_0317(array[n])) {
                    b = true;
                    cGame.field_0218[24 + i] |= (byte)method_0316(j);
                    cGame.field_0218[32 + i] |= (byte)method_0316(j);
                    int n2 = 32;
                    if (cGame.field_0222) {
                        n2 = 48;
                    }
                    cGame.field_0218[n2 + i] |= (byte)method_0316(5);
                    if (cGame.field_0486 == -1) {
                        cGame.field_0486 = i * 4 + j;
                    }
                    else if (cGame.field_0487 == -1) {
                        cGame.field_0487 = i * 4 + j;
                    }
                }
            }
        }
        return b;
    }
    
    private static boolean method_0320() {
        cGame.field_0488 = -1;
        boolean b = false;
        for (int i = 0; i < 6; ++i) {
            if (method_0304(i) && method_0317(cGame.field_0171[i])) {
                cGame.field_0488 = i;
                cGame.field_0218[56] |= (byte)(1 << i);
                final int n = 14;
                ++field_0218[n];
                b = true;
            }
        }
        return b;
    }
    
    private static boolean method_0321() {
        cGame.field_0489 = -1;
        for (int i = 0; i < 6; ++i) {
            if (method_0305(i) && method_0317(cGame.field_0172[i])) {
                if (cGame.field_0489 == -1) {
                    cGame.field_0489 = i;
                }
                ++field_0218[15];
                return true;
            }
        }
        return false;
    }
    
    private static boolean method_0322() {
        cGame.field_0490 = -1;
        cGame.field_0485 = -1;
        boolean b = false;
        for (int i = 0; i < 3; ++i) {
            if (method_0306(i) && method_0317(cGame.field_0170[i])) {
                if (cGame.field_0490 == -1) {
                    cGame.field_0490 = i;
                }
                ++field_0218[16];
                cGame.field_0218[57] |= (byte)(1 << i);
                b = true;
            }
        }
        final boolean field_219 = cGame.field_0222;
        cGame.field_0222 = true;
        for (int j = 0; j < 8; ++j) {
            if (method_0302(j) && method_0317(cGame.field_0169[j])) {
                cGame.field_0485 = j;
                b = true;
                cGame.field_0218[40 + j] = (byte)method_0316(4);
                cGame.field_0218[48 + j] = (byte)method_0316(4);
                cGame.field_0218[48 + j] = (byte)method_0316(5);
            }
        }
        cGame.field_0222 = field_219;
        return b;
    }
    
    private static int method_0323(final int n, final int n2) {
        switch (n2) {
            case 0: {
                return cGame.field_0218[270 + n];
            }
            case 1: {
                return cGame.field_0218[278 + n];
            }
            case 3: {
                return cGame.field_0218[294 + n];
            }
            case 2: {
                return cGame.field_0218[286 + n];
            }
            default: {
                return 0;
            }
        }
    }
    
    private static int method_0324() {
        return ((cGame.field_0218[17] & 0xFF) << 24 | (cGame.field_0218[18] & 0xFF) << 16 | (cGame.field_0218[19] & 0xFF) << 8 | (cGame.field_0218[20] & 0xFF)) * 100 / (32 * method_0378(0));
    }
    
    private static void method_0325() {
        cGame.field_0488 = -1;
        cGame.field_0489 = -1;
        cGame.field_0484 = -1;
        cGame.field_0485 = -1;
        cGame.field_0486 = -1;
        cGame.field_0487 = -1;
        cGame.field_0490 = -1;
        cGame.field_0218[56] = 0;
        cGame.field_0218[57] = 0;
        for (int i = 0; i < 8; ++i) {
            cGame.field_0218[32 + i] = 0;
            cGame.field_0218[48 + i] = 0;
        }
    }
    
    private static boolean method_0326() {
        if (cGame.field_0184 == -1) {
            return false;
        }
        if (cGame.field_0184 == cGame.field_0164[cGame.field_0491]) {
            ++cGame.field_0491;
            if (cGame.field_0491 == cGame.field_0164.length) {
                cGame.field_0492 = true;
                cGame.field_0491 = 0;
                cGame.field_0218[17] = (byte)(32 * method_0378(0) >>> 24);
                cGame.field_0218[18] = (byte)(32 * method_0378(0) >>> 16);
                cGame.field_0218[19] = (byte)(32 * method_0378(0) >>> 8);
                cGame.field_0218[20] = (byte)(32 * method_0378(0) & 0xFF);
                method_0318();
                method_0319();
                method_0320();
                method_0321();
                method_0322();
                method_0325();
                method_0232(true);
                method_0239(5, 1);
            }
            return true;
        }
        cGame.field_0491 = 0;
        return false;
    }
    
    private static void method_0327() {
        if (cGame.field_0182[11] < 0 && cGame.field_0218[5] != 2 && cGame.field_0218[5] != 3 && cGame.field_0411.field_0105 <= 0) {
            if (cGame.field_0411.field_0104 > 0 || cGame.field_0411.field_0102 == -1) {
                cGame.field_0411.field_0102 = ((cGame.field_0411.field_0102 > 6) ? 0 : ((byte)((cGame.field_0411.field_0102 + 1) % 6)));
            }
            if (cGame.field_0411.field_0102 == 5) {
                cGame.field_0411.field_0102 = cGame.field_0411.field_0129;
            }
            cGame.field_0411.field_0104 = cGame.field_0411.method_0089();
        }
    }
    
    private static boolean method_0328() {
        cGame.field_0493 = false;
        final String appProperty;
        if ((appProperty = GloftRKRT.s_midlet.getAppProperty(method_0230(cGame.field_0256[200]))) != null && appProperty.compareTo("1") == 0) {
            cGame.field_0493 = true;
        }
        int n = 0;
        cGame.field_0514 = 0;
        cGame.field_0515 = 0;
        for (int i = 0; i <= 3; ++i) {
            if (!method_0332(3, i)) {
                ++cGame.field_0514;
            }
            if (!method_0332(4, i)) {
                ++cGame.field_0515;
            }
        }
        if (cGame.field_0514 > 0) {
            ++n;
        }
        if (cGame.field_0515 > 0) {
            ++n;
        }
        int n2 = 0;
        for (int j = 0; j < 3; ++j) {
            if (!method_0332(j, 0)) {
                ++n2;
            }
        }
        int n3 = n + n2;
        if (!method_0332(5, 0)) {
            ++n3;
        }
        if (!method_0332(6, 0)) {
            ++n3;
        }
        cGame.field_0497 = (n3 > 1);
        return n3 != 0;
    }
    
    private static boolean method_0329(final int n) throws Exception {
        System.gc();
        switch (n) {
            case 0: {
                cGame.field_0198 = false;
                method_0397();
                method_0420(false);
                break;
            }
            case 1: {
                if (cGame.field_0218[21] == 0) {
                    cGame.field_0218[21] = 1;
                    method_0232(true);
                    break;
                }
                break;
            }
            case 2: {
                class_0001.method_0024(21);
                cGame.field_0494 = new Image[3];
                try {
                    cGame.field_0494[0] = class_0001.method_0037(0);
                }
                catch (final Exception ex) {}
                break;
            }
            case 3: {
                try {
                    cGame.field_0494[1] = class_0001.method_0037(1);
                }
                catch (final Exception ex2) {}
                break;
            }
            case 4: {
                try {
                    cGame.field_0494[2] = class_0001.method_0037(2);
                }
                catch (final Exception ex3) {}
                break;
            }
            case 5: {
                if (cGame.field_0493) {
                    cGame.field_0495 = class_0001.method_0037(4);
                    break;
                }
                break;
            }
            case 6: {
                (cGame.field_0496 = new class_0000()).method_0000(class_0001.method_0031(3), 0);
                class_0001.method_0028();
                cGame.field_0496.method_0004(0, false);
                break;
            }
            case 7: {
                method_0402(34);
                method_0403();
                break;
            }
            case 8: {
                cGame.field_0503 = 1;
                cGame.field_0504 = -1;
                method_0334(cGame.field_0503);
                cGame.field_0508 = 10 + method_0226(cGame.field_0256[194], 32, 104);
                cGame.field_0509 = 10 + method_0229(32);
                cGame.field_0510 = 10 + method_0226(cGame.field_0256[191], 32, 104);
                cGame.field_0511 = 10 + method_0229(32);
                cGame.field_0512 = method_0228(cGame.field_0256[192], 34, 124);
                cGame.field_0513 = cGame.field_0512;
                cGame.field_0512 += method_0228(cGame.field_0256[193], 512, 124);
                cGame.field_0513 += method_0228(cGame.field_0256[197], 512, 124);
                cGame.field_0513 += method_0228(cGame.field_0256[198], 34, 124);
                break;
            }
            default: {
                return cGame.field_0198 = false;
            }
        }
        return true;
    }
    
    private static void method_0330() {
        cGame.field_0496 = null;
        cGame.field_0494 = null;
        cGame.field_0495 = null;
    }
    
    private static String method_0331(int n, final int n2) {
        if (n == 3) {
            n = 206 + n2;
        }
        else if (n == 4) {
            n = 215 + n2;
        }
        else if (n < 3) {
            n += 188;
        }
        else if (n == 5) {
            n = 195;
        }
        else if (n == 6) {
            n = 199;
        }
        String appProperty;
        if ((appProperty = GloftRKRT.s_midlet.getAppProperty(method_0230(cGame.field_0256[n]))) != null && appProperty.length() < 6 && appProperty.compareTo("DEL") != 0) {
            appProperty = null;
        }
        return appProperty;
    }
    
    private static boolean method_0332(final int n, final int n2) {
        final String method_0331 = method_0331(n, n2);
        boolean b = false;
        if (method_0331 != null) {
            b = (method_0331.compareTo("DEL") == 0);
        }
        if (n < 3 || n == 6) {
            return b;
        }
        return method_0331 == null || b;
    }
    
    private static void method_0333() throws Exception {
        if (cGame.field_0182[3] < 0 && cGame.field_0503 != -1) {
            cGame.field_0502 = 0;
            cGame.field_0503 = -1;
            return;
        }
        if (cGame.field_0182[4] < 0 && cGame.field_0503 != 1) {
            cGame.field_0502 = 0;
            cGame.field_0503 = 1;
            return;
        }
        if (cGame.field_0182[5] < 0) {
            method_0249();
            return;
        }
        if (cGame.field_0182[1] < 0 && (cGame.field_0504 == 3 || cGame.field_0504 == 4)) {
            method_0335(-1);
            return;
        }
        if (cGame.field_0182[2] < 0 && (cGame.field_0504 == 3 || cGame.field_0504 == 4)) {
            method_0335(1);
            return;
        }
        int n = 65534;
        if (cGame.field_0182[13] < 0) {
            n = cGame.field_0444[cGame.field_0444.length - 2];
        }
        else if (cGame.field_0182[14] < 0) {
            n = cGame.field_0444[cGame.field_0444.length - 1];
        }
        if (n != 65534 && (n & 0x20000) == 0x0) {
            method_0244(n);
        }
    }
    
    private static void method_0334(final int n) {
        do {
            cGame.field_0504 = (7 + cGame.field_0504 + n) % 7;
        } while (cGame.field_0504 < 0 || cGame.field_0504 >= 7 || (cGame.field_0504 < 3 && method_0332(cGame.field_0504, 0)) || (cGame.field_0504 == 3 && cGame.field_0514 == 0) || (cGame.field_0504 == 4 && cGame.field_0515 == 0) || (cGame.field_0504 == 5 && method_0332(cGame.field_0504, 0)) || (cGame.field_0504 == 6 && method_0332(cGame.field_0504, 0)));
        cGame.field_0503 = 0;
        if (cGame.field_0504 == 3 || cGame.field_0504 == 4) {
            cGame.field_0505 = -1;
            method_0335(1);
        }
        else {
            cGame.field_0505 = 0;
        }
        cGame.field_0200 = true;
        cGame.field_0500 = 0;
        cGame.field_0501 = false;
    }
    
    private static void method_0335(final int n) {
        do {
            cGame.field_0505 = (4 + cGame.field_0505 + n) % 4;
        } while (cGame.field_0505 < 0 || cGame.field_0505 > 3 || method_0332(cGame.field_0504, cGame.field_0505));
        cGame.field_0200 = true;
    }
    
    private static void method_0336() {
        if (cGame.field_0503 != 0) {
            cGame.field_0502 += cGame.field_0189;
            if (cGame.field_0502 > 500) {
                method_0334(cGame.field_0503);
            }
        }
        if (cGame.field_0200) {
            cGame.field_0506 = method_0331(cGame.field_0504, cGame.field_0505);
        }
        final boolean b = cGame.field_0504 == 6 && cGame.field_0493;
        if (cGame.field_0500 <= 0) {
            cGame.field_0500 = 1000 - cGame.field_0500;
            cGame.field_0501 = !cGame.field_0501;
        }
        cGame.field_0500 -= cGame.field_0189;
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        if (cGame.field_0200 && !b) {
            method_0339(cGame.field_0179, 0, 0, 176, 208);
        }
        if (cGame.field_0504 < 3) {
            method_0337();
        }
        else {
            int n = -1;
            boolean b2 = false;
            cGame.field_0507 = -1;
            if (cGame.field_0504 == 3 || cGame.field_0504 == 4) {
                n = ((cGame.field_0504 == 3) ? 201 : 210);
                if (cGame.field_0200) {
                    method_0338();
                }
            }
            else if (cGame.field_0504 == 5) {
                b2 = true;
                final int n2 = 208 - cGame.field_0512 >> 1;
                method_0225(cGame.field_0256[192], 34, 88, n2, 17, 124);
                method_0225(cGame.field_0256[193], 512, 88, n2 + method_0229(34), 17, 124);
            }
            else if (cGame.field_0504 == 6 && cGame.field_0493) {
                cGame.field_0179.setColor(0);
                method_0216(cGame.field_0179, 0, 0, 176, 208);
                method_0213(cGame.field_0179, cGame.field_0495, 88, 104, 3);
                if (cGame.field_0506 != null && cGame.field_0501) {
                    cGame.field_0179.setColor(16711680);
                    method_0216(cGame.field_0179, 176 - cGame.field_0508 >> 1, 130 - (cGame.field_0509 >> 1), cGame.field_0508, cGame.field_0509);
                    method_0225(cGame.field_0256[194], 32, 88, 130, 3, 104);
                }
                n = -2;
            }
            else if (cGame.field_0504 == 6) {
                n = 196;
                b2 = true;
                final int n3 = 208 - cGame.field_0512 >> 1;
                method_0225(cGame.field_0256[192], 34, 88, n3, 17, 124);
                final int n4 = n3 + method_0229(34);
                method_0225(cGame.field_0256[197], 512, 88, n4, 17, 124);
                method_0225(cGame.field_0256[198], 34, 88, n4 + method_0229(512), 17, 124);
            }
            if (!b) {
                if (cGame.field_0200) {
                    if (n >= 0) {
                        cGame.field_0496.method_0015(cGame.field_0179, 6, 88, 3, 0, 0, 0);
                        method_0225(cGame.field_0256[n], 512, 88, 31, 17, 0);
                    }
                    else if (n == -1) {
                        cGame.field_0496.method_0015(cGame.field_0179, 7, 88, 3, 0, 0, 0);
                    }
                }
                else {
                    method_0340(27, false);
                }
                method_0449(cGame.field_0179, 0, 0, 176, 208);
                if (cGame.field_0507 >= 0) {
                    cGame.field_0179.setColor(16711680);
                    final int n5 = cGame.field_0507 - 19;
                    method_0217(cGame.field_0179, 28, n5, 120, 38);
                    method_0217(cGame.field_0179, 27, n5 - 1, 122, 40);
                }
                if (b2 && cGame.field_0506 != null) {
                    if (cGame.field_0501) {
                        cGame.field_0179.setColor(16711680);
                        method_0216(cGame.field_0179, 176 - cGame.field_0508 >> 1, 198 - cGame.field_0509, cGame.field_0508, cGame.field_0509);
                        method_0225(cGame.field_0256[194], 32, 88, 198 - (cGame.field_0509 >> 1), 3, 104);
                    }
                    else {
                        method_0449(cGame.field_0179, 176 - cGame.field_0508 >> 1, 198 - cGame.field_0509, cGame.field_0508, cGame.field_0509);
                        method_0339(cGame.field_0179, 0, 0, 176, 208);
                    }
                }
            }
        }
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        if (cGame.field_0497) {
            cGame.field_0498 = (cGame.field_0188 - cGame.field_0499) / 1;
            cGame.field_0498 %= 8;
            final int n6 = (cGame.field_0498 <= 4) ? cGame.field_0498 : (8 - cGame.field_0498);
            cGame.field_0496.method_0015(cGame.field_0179, (cGame.field_0503 == -1) ? 3 : 2, 2 + n6, 104, 0, 0, 0);
            cGame.field_0496.method_0015(cGame.field_0179, (cGame.field_0503 == 1) ? 1 : 0, 174 - n6 - 16, 104, 0, 0, 0);
        }
        if (cGame.field_0200 || b) {
            cGame.field_0496.method_0015(cGame.field_0179, 4, 162, 206, 0, 0, 0);
            if (cGame.field_0506 != null) {
                cGame.field_0496.method_0015(cGame.field_0179, 5, 1, 206, 0, 0, 0);
            }
        }
    }
    
    private static void method_0337() {
        if (!cGame.field_0200) {
            method_0340(Math.max(27, cGame.field_0511), true);
        }
        method_0213(cGame.field_0179, cGame.field_0494[cGame.field_0504], 88, 184, 33);
        if (cGame.field_0200) {
            method_0225(cGame.field_0256[185 + cGame.field_0504], 34, 88, 198, 3, 142);
        }
        if (cGame.field_0506 != null && cGame.field_0501) {
            cGame.field_0179.setColor(16711680);
            method_0216(cGame.field_0179, 176 - cGame.field_0510 >> 1, 208 - cGame.field_0511 >> 1, cGame.field_0510, cGame.field_0511);
            method_0225(cGame.field_0256[191], 32, 88, 104, 3, 104);
        }
    }
    
    private static void method_0338() {
        int n = cGame.field_0514;
        int n2 = 12;
        int n3 = 202;
        int n4 = 205;
        if (cGame.field_0504 == 4) {
            n = cGame.field_0515;
            n2 = 9;
            n3 = 211;
            n4 = 214;
        }
        int n5 = 119 - ((n - 1) * 36 >> 1);
        for (int i = 0; i < 3; ++i) {
            if (!method_0332(cGame.field_0504, i)) {
                cGame.field_0496.method_0015(cGame.field_0179, n2 + i, 42, n5, 0, 0, 0);
                method_0225(cGame.field_0256[n3 + i], 34, 60, n5 + 2, 6, 80);
                if (cGame.field_0505 == i) {
                    cGame.field_0507 = n5;
                }
                n5 += 36;
            }
        }
        if (!method_0332(cGame.field_0504, 3)) {
            cGame.field_0496.method_0015(cGame.field_0179, 8, 42, n5, 0, 0, 0);
            method_0225(cGame.field_0256[n4], 512, 60, n5 + 2, 6, 80);
            if (cGame.field_0505 == 3) {
                cGame.field_0507 = n5;
            }
        }
    }
    
    private static void method_0339(final Graphics graphics, final int n, final int n2, final int n3, final int n4) {
        final int n5 = (cGame.field_0504 == 5) ? 1376812 : 0;
        final int n6 = (cGame.field_0504 == 5) ? 5310631 : 250;
        final int n7 = n5 >> 16;
        final int n8 = n5 >> 8 & 0xFF;
        final int n9 = n5 & 0xFF;
        final int n10 = n6 >> 16;
        final int n11 = n6 >> 8 & 0xFF;
        final int n12 = n6 & 0xFF;
        final int n13 = n10 - n7;
        final int n14 = n11 - n8;
        final int n15 = n12 - n9;
        int n16 = n7;
        int n17 = n8;
        int n18 = n9;
        final int n19 = n4 >> 1;
        for (int i = n2; i < n2 + n4; ++i) {
            int n20;
            if (i < n19) {
                n20 = i;
            }
            else if (i == n19) {
                n16 = n10;
                n17 = n11;
                n18 = n12;
                n20 = 0;
            }
            else {
                n20 = (n4 >> 1) - i;
            }
            graphics.setColor(n16 + n13 * n20 / n19, n17 + n14 * n20 / n19, n18 + n15 * n20 / n19);
            graphics.drawLine(n, i, n + n3, i);
        }
    }
    
    private static void method_0340(final int n, final boolean b) {
        final int n2 = (208 - n >> 1) - 1;
        final int n3 = n + 2;
        if (b) {
            method_0449(cGame.field_0179, 0, n2, 176, n3);
            method_0339(cGame.field_0179, 0, 0, 176, 208);
            return;
        }
        method_0449(cGame.field_0179, 0, n2, 23, n3);
        method_0339(cGame.field_0179, 0, 0, 176, 208);
        method_0449(cGame.field_0179, 153, n2, 23, n3);
        method_0339(cGame.field_0179, 0, 0, 176, 208);
    }
    
    private static void method_0341() {
        if (cGame.field_0182[1] != 0) {
            cGame.field_0518 += 6;
            return;
        }
        if (cGame.field_0182[2] != 0) {
            cGame.field_0518 -= 4;
        }
    }
    
    private static void method_0342() {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        method_0286(0, 0, 176, 208);
        method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        method_0449(cGame.field_0179, 0, 0, 176, 195);
        for (int method_0010 = cGame.field_0243[method_0405(32)].method_0010(), n = 219, n2 = cGame.field_0518 + 0 * method_0010; n2 < 195 && n <= 309; n2 += ((cGame.field_0256[n].length > 5) ? class_0000.field_0026 : method_0010), ++n) {
            final int n3 = (cGame.field_0256[n][0] == 35) ? 512 : 32;
            cGame.field_0243[method_0405(n3)].method_0020(2);
            if (n2 + cGame.field_0520 > 0) {
                method_0225(cGame.field_0256[n], n3, 88, n2, 17, 172);
            }
            else {
                cGame.field_0243[method_0405(n3)].method_0021(cGame.field_0256[n], 17, 172);
            }
            cGame.field_0243[method_0405(n3)].method_0020(0);
        }
        cGame.field_0518 -= 2;
        if (cGame.field_0518 < -cGame.field_0519) {
            cGame.field_0518 = 208;
        }
        if (cGame.field_0518 > 208) {
            cGame.field_0518 = 208;
        }
    }
    
    private static void method_0343() {
        if (cGame.field_0200) {
            method_0449(cGame.field_0179, 0, 0, 176, 208);
            method_0286(0, 0, 176, 208);
            method_0419(cGame.field_0443 - 1);
            method_0345(cGame.field_0443 - 1, false);
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        method_0267(true, true, 88, 104, 72, -2, 2);
    }
    
    private static void method_0344(final int n, final boolean b, final int n2, final int n3) {
        if (b) {
            cGame.field_0261.method_0019(0);
        }
        else {
            cGame.field_0261.method_0019(1);
        }
        final int n4 = n2 - 40 + n % 3 * 40;
        final int n5 = n3 - 25 + n / 3 * 25;
        cGame.field_0261.method_0015(cGame.field_0179, 0, n4, n5, 0, 0, 0);
        cGame.field_0261.method_0015(cGame.field_0179, 1 + n, n4, n5, 0, 0, 0);
        cGame.field_0261.method_0019(0);
    }
    
    private static void method_0345(final int n, final boolean b) {
        final int n2 = b ? 99 : 106;
        final int n3 = (b ? 176 : 144) - 6;
        method_0225(cGame.field_0259, 513, 88, 5, 17, 0);
        switch (n) {
            case 0: {
                for (int i = 0; i < 9; ++i) {
                    method_0344(i, i == 3 || i == 5 || i == 7, 88, n2 - 25);
                }
                method_0225(cGame.field_0257[0], 258, 88, n2 + 37, 17, n3);
                method_0225(cGame.field_0257[1], 258, 88, n2 + 37 + method_0229(258) + 4, 17, n3);
                method_0225(cGame.field_0257[2], 258, 88, n2 - 61 - method_0228(cGame.field_0257[2], 258, n3), 17, n3);
                method_0225(cGame.field_0257[3], 258, 88, n2 + 16, 17, n3);
                return;
            }
            case 1: {
                for (int j = 0; j < 9; ++j) {
                    method_0344(j, j == 0 || j == 1 || j == 2 || j == 4, 88, n2 - 25);
                }
                method_0225(cGame.field_0257[0], 258, 88, n2 + 37, 17, n3);
                method_0225(cGame.field_0257[1], 258, 88, n2 + 37 + method_0229(258) + 4, 17, n3);
                method_0225(cGame.field_0257[2], 258, 88, n2 - 61 - method_0228(cGame.field_0257[2], 258, n3), 17, n3);
                method_0225(cGame.field_0257[3], 258, 88, n2 + 16, 17, n3);
                return;
            }
            case 2: {
                cGame.field_0261.method_0015(cGame.field_0179, 11, 88, n2 - 8, 0, 0, 0);
                method_0225(cGame.field_0257[0], 258, 88, n2 + 37, 17, n3);
                method_0225(cGame.field_0257[1], 258, 88, n2 + 37 + method_0229(258) + 4, 17, n3);
                method_0225(cGame.field_0257[2], 258, 88, n2 - 71, 17, n3);
                method_0225(cGame.field_0257[3], 258, 88, n2 - 42, 17, n3);
                method_0225(cGame.field_0257[4], 258, 59, n2 - 8, 10, 59 - (176 - n3 >> 1));
                method_0225(cGame.field_0257[5], 258, 117, n2 - 8, 6, (176 + n3 >> 1) - 117);
                method_0225(cGame.field_0257[6], 258, 88, n2 + 28, 33, n3);
                return;
            }
            case 3:
            case 4:
            case 5:
            case 6: {
                int n4 = 0;
                for (int k = 0; k < 3; ++k) {
                    if (cGame.field_0258[k] != -1) {
                        n4 += 31;
                    }
                    if (cGame.field_0257[k] != null) {
                        n4 += method_0228(cGame.field_0257[k], 258, n3);
                        if (k != 0) {
                            if (cGame.field_0258[k] != -1) {
                                n4 += 0;
                            }
                            else {
                                n4 += 31;
                            }
                        }
                    }
                }
                int n5 = n2 - (n4 >> 1);
                for (int l = 0; l < 3; ++l) {
                    if (cGame.field_0257[l] != null && l != 0) {
                        if (cGame.field_0258[l] != -1) {
                            n5 += 0;
                        }
                        else {
                            n5 += 31;
                        }
                    }
                    if (cGame.field_0258[l] != -1) {
                        if (n == 5 || n == 6) {
                            method_0225(cGame.field_0257[l + 3], 64, 88, n5 + 15, 17, 0);
                        }
                        else {
                            cGame.field_0247.method_0015(cGame.field_0179, cGame.field_0258[l], 88, n5 + 15, 0, 0, 0);
                        }
                        n5 += 31;
                    }
                    if (cGame.field_0257[l] != null) {
                        method_0225(cGame.field_0257[l], 258, 88, n5, 17, n3);
                        n5 += method_0229(258);
                    }
                }
                break;
            }
        }
    }
    
    private static void method_0346() {
        method_0367();
        final int method_0301 = method_0301();
        method_0278(method_0301, 1, method_0301, 88, 0, 1, 100);
        cGame.field_0521 = method_0228(cGame.field_0256[111], 64, 0) / 2;
        cGame.field_0522 = cGame.field_0443 - 1;
        cGame.field_0523 = -1;
    }
    
    private static void method_0347() {
        method_0279();
        int n = (cGame.field_0449 - 2) * 15;
        n += 39;
        final int n2;
        if ((n2 = 24 * (cGame.field_0472[cGame.field_0477] - cGame.field_0475) / 100) < 0) {
            cGame.field_0523 = cGame.field_0522;
        }
        else if (n2 > 0) {
            cGame.field_0523 = cGame.field_0522 + 1;
        }
        else if (cGame.field_0523 != -1 && n2 == 0) {
            if (cGame.field_0523 > cGame.field_0522) {
                ++cGame.field_0522;
            }
            else {
                --cGame.field_0522;
            }
            cGame.field_0523 = -1;
            cGame.field_0200 = true;
        }
        if (cGame.field_0200) {
            method_0286(0, 0, 176, 208);
            method_0225(cGame.field_0256[48], 513, 88, 5, 17, 0);
            int n3 = 109 - (n >> 1);
            for (int i = 0; i < cGame.field_0449; ++i) {
                if (i != cGame.field_0523) {
                    method_0225(cGame.field_0256[111 + i], 64, 88, n3, 3, 0);
                }
                if (i == cGame.field_0522) {
                    n3 += 11;
                    method_0220(cGame.field_0256[119]);
                    method_0221(cGame.field_0256[11]);
                    method_0225(cGame.field_0437, 258, 18, n3, 6, 0);
                    method_0220(null);
                    method_0371(0, i);
                    method_0225(cGame.field_0437, 258, 158, n3, 10, 0);
                    n3 += 10;
                    method_0220(cGame.field_0256[120]);
                    method_0221(cGame.field_0256[11]);
                    method_0225(cGame.field_0437, 258, 18, n3, 6, 0);
                    method_0220(null);
                    method_0371(1, i);
                    method_0225(cGame.field_0437, 258, 158, n3, 10, 0);
                    n3 += 18;
                }
                else {
                    n3 += 15;
                }
            }
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        if (n2 != 0) {
            final int n4 = 109 - (n >> 1) + cGame.field_0522 * 15;
            int n5;
            int n6;
            int n7;
            if (n2 < 0) {
                n5 = n4 - cGame.field_0521 - 2;
                n6 = n4 + 24 + cGame.field_0521 + 2;
                n7 = n4 + (24 + n2);
            }
            else {
                n5 = n4 + cGame.field_0521 + 2;
                n6 = n4 + 39 + cGame.field_0521 + 2;
                n7 = n4 + (15 + n2);
            }
            method_0286(0, n5, 176, n6 - n5);
            method_0225(cGame.field_0256[111 + cGame.field_0523], 64, 88, n7 + n2, 3, 0);
        }
        method_0267(cGame.field_0522 != 0, cGame.field_0522 < cGame.field_0449 - 1, 88, 109, (n >> 1) + cGame.field_0521 + 5, -2, 3);
        method_0289(cGame.field_0200);
    }
    
    private static void method_0348() {
        try {
            class_0001.method_0024(19);
            if (cGame.field_0524 == null) {
                cGame.field_0524 = new int[6];
                cGame.field_0525 = new int[6];
                cGame.field_0526 = new int[6];
                cGame.field_0527 = new int[6];
            }
            for (int i = 0; i < 6; ++i) {
                class_0001.method_0025(6 + i);
                cGame.field_0524[i] = class_0001.method_0032();
                cGame.field_0525[i] = class_0001.method_0032();
                cGame.field_0526[i] = class_0001.method_0032();
            }
            for (int j = 0; j < 6; ++j) {
                class_0001.method_0025(0 + j);
                cGame.field_0527[j] = class_0001.method_0032();
            }
            class_0001.method_0028();
        }
        catch (final Exception ex) {}
    }
    
    private static void method_0349() {
        cGame.field_0524 = null;
        cGame.field_0525 = null;
        cGame.field_0527 = null;
        cGame.field_0526 = null;
    }
    
    private static void method_0350() {
        for (int i = 1; i < cGame.field_0444.length - 2; ++i) {
            if (!method_0304(i - 1)) {
                cGame.field_0444[i] &= 0xFFFEFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x10000;
            }
            if (i < 7) {
                cGame.field_0444[i] &= 0xFFFDFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x20000;
            }
        }
        cGame.field_0444[cGame.field_0444.length - 1] = 65534;
        if (cGame.field_0218[2] >= 0) {
            cGame.field_0443 = cGame.field_0218[2] + 1;
        }
        method_0278(6, 3, 2, 88, 39, 47, 37);
        for (int j = 0; j < 6; ++j) {
            if (method_0309(j)) {
                method_0284(j);
            }
        }
    }
    
    private static void method_0351() {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        method_0279();
        final int n;
        final boolean method_0304 = method_0304(n = cGame.field_0443 - 1);
        if (cGame.field_0200) {
            method_0293(0, 17);
            method_0286(0, 0, 176, 208);
            method_0280(false);
            for (int i = 0; i < 6; ++i) {
                method_0352(cGame.field_0471[i], cGame.field_0472[i], i, i != n || method_0304);
            }
            method_0285();
            method_0294();
            method_0286(0, 0, 176, 208);
            method_0295(0, 17);
            method_0225(cGame.field_0256[57], 513, 88, 4, 17, 0);
            if (!method_0304) {
                method_0288(149);
                cGame.field_0444[cGame.field_0444.length - 1] = 3;
                method_0353(39, 130, n, false, 0, false, false);
                method_0220(cGame.field_0256[58]);
                method_0221(cGame.field_0256[11]);
                method_0225(cGame.field_0437, 64, 70, 114, 20, 0);
                method_0225(cGame.field_0256[165 + n], 258, 70, 125, 20, 103);
            }
            else {
                method_0288(146);
                cGame.field_0444[cGame.field_0444.length - 1] = 65534;
                cGame.field_0245.method_0015(cGame.field_0179, 7, 114, 136, 0, 0, 0);
                method_0225(cGame.field_0256[25], 258, 114, 114, 17, 160);
                final int n2 = 114 + method_0229(258);
                method_0220(null);
                method_0222(cGame.field_0171[n], true);
                method_0224(' ');
                method_0221(cGame.field_0256[20]);
                method_0225(cGame.field_0437, 64, 114, n2, 17, 0);
                method_0353(39, 130, 0, true, 0, true, false);
            }
            method_0225(cGame.field_0256[99 + n], 64, 70, 100, 20, 0);
            method_0272();
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        method_0283();
        method_0295(0, 17);
        method_0280(true);
        method_0352(cGame.field_0471[cGame.field_0476], cGame.field_0472[cGame.field_0476], cGame.field_0476, method_0304);
        if (cGame.field_0476 != cGame.field_0477) {
            method_0352(cGame.field_0471[cGame.field_0477], cGame.field_0472[cGame.field_0477], cGame.field_0477, true);
        }
        method_0285();
        method_0267(true, true, 88, 57, 73, -2, 2);
        method_0289(cGame.field_0200);
    }
    
    private static void method_0352(final int n, final int n2, final int n3, final boolean b) {
        cGame.field_0248.method_0019(b ? 1 : 0);
        cGame.field_0248.method_0015(cGame.field_0179, cGame.field_0527[n3], n, n2, 0, 0, 0);
    }
    
    private static void method_0353(final int n, final int n2, final int n3, final boolean b, final int n4, final boolean b2, final boolean b3) {
        int n5 = 0;
        if (b3) {
            n5 = 1;
        }
        int n6 = 2;
        int n7 = 12;
        if (n4 == 1) {
            n6 = 3;
            n7 = 13;
        }
        else if (n4 == 2) {
            n6 = 3;
            n7 = 14;
        }
        else if (n4 == 3) {
            n7 = 16;
        }
        else if (n4 == 4) {
            n6 = 5;
            n7 = 15;
        }
        else if (n4 == 5) {
            n6 = 4;
            n7 = 15;
        }
        if (b2) {
            n6 = 1;
        }
        cGame.field_0528.method_0019(n6);
        cGame.field_0528.method_0015(cGame.field_0179, n7, n, n2, n5, 0, 0);
        if (b) {
            cGame.field_0528.method_0019(1);
        }
        else {
            cGame.field_0528.method_0019(0);
        }
        cGame.field_0528.method_0015(cGame.field_0179, n3 * 2, n, n2, n5, 0, 0);
        cGame.field_0528.method_0019(n6);
        cGame.field_0528.method_0015(cGame.field_0179, n3 * 2 + 1, n, n2, n5, 0, 0);
    }
    
    private static void method_0354() {
        for (int i = 1; i < cGame.field_0444.length - 2; ++i) {
            if (!method_0305(i - 1)) {
                cGame.field_0444[i] &= 0xFFFEFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x10000;
            }
            if (i < 7) {
                cGame.field_0444[i] &= 0xFFFDFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x20000;
            }
        }
        cGame.field_0444[cGame.field_0444.length - 1] = 65534;
        if (cGame.field_0218[3] >= 0) {
            cGame.field_0443 = cGame.field_0218[3] + 1;
        }
        method_0278(6, 3, 2, 88, 39, 47, 37);
        cGame.field_0446 = false;
    }
    
    private static void method_0355() {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        method_0279();
        final byte b = cGame.field_0218[2];
        final int n;
        final boolean method_0305 = method_0305(n = cGame.field_0443 - 1);
        if (cGame.field_0200) {
            method_0286(0, 0, 176, 208);
            method_0282(b);
            for (byte b2 = 0; b2 < 6; ++b2) {
                method_0352(cGame.field_0471[b2], cGame.field_0472[b2], b2, b2 != b);
            }
            if (!method_0305) {
                method_0288(150);
                cGame.field_0444[cGame.field_0444.length - 1] = 3;
                method_0353(39, 130, b, false, n, false, false);
                final int n2 = 70 + Math.max(Math.max(method_0226(cGame.field_0256[60], 64, 0), method_0226(cGame.field_0256[61], 64, 0)), method_0226(cGame.field_0256[62], 64, 0)) + 5;
                method_0225(cGame.field_0256[60], 64, 70, 100, 20, 0);
                method_0356(cGame.field_0524[n], n2, 99);
                method_0225(cGame.field_0256[61], 64, 70, 114, 20, 0);
                method_0356(cGame.field_0525[n], n2, 113);
                method_0225(cGame.field_0256[62], 64, 70, 128, 20, 0);
                method_0356(cGame.field_0526[n], n2, 127);
            }
            else {
                method_0288(146);
                cGame.field_0444[cGame.field_0444.length - 1] = 65534;
                cGame.field_0245.method_0015(cGame.field_0179, 7, 114, 122, 0, 0, 0);
                method_0225(cGame.field_0256[25], 258, 114, 100, 17, 160);
                final int n3 = 100 + method_0229(258);
                method_0220(null);
                method_0222(cGame.field_0172[n], true);
                method_0224(' ');
                method_0221(cGame.field_0256[20]);
                method_0225(cGame.field_0437, 64, 114, n3, 17, 0);
                method_0353(39, 130, b, true, 0, true, false);
            }
            method_0225(cGame.field_0256[59], 513, 88, 4, 17, 0);
            method_0225(cGame.field_0256[105 + n], 64, 113, 164, 3, 0);
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        method_0267(true, true, 113, 163, 47, -2, 17);
        method_0281(113, 163, 110, 16);
        method_0267(true, true, 113, 163, 47, -1, 1);
        method_0289(cGame.field_0200);
    }
    
    private static void method_0356(final int n, final int n2, final int n3) {
        for (int i = 0; i < 4; ++i) {
            if (i < n >> 1) {
                cGame.field_0245.method_0015(cGame.field_0179, 5, n2 + i * 10, n3, 0, 0, 0);
            }
            else {
                cGame.field_0245.method_0015(cGame.field_0179, 4, n2 + i * 10, n3, 0, 0, 0);
            }
        }
        if ((n & 0x1) == 0x1) {
            final int n4 = n2 + (n >> 1) * 10;
            cGame.field_0245.method_0015(cGame.field_0179, 4, n4, n3, 0, 0, 0);
            cGame.field_0245.method_0015(cGame.field_0179, 6, n4, n3, 0, 0, 0);
        }
    }
    
    private static boolean method_0357() {
        if (cGame.field_0529 == null) {
            cGame.field_0529 = new int[16][];
            cGame.field_0530 = new int[16][];
            cGame.field_0531 = new int[16][];
            cGame.field_0535 = new int[16];
            return true;
        }
        return false;
    }
    
    private static void method_0358(int n, final int n2) {
        method_0440(n, n2, true);
        if (n2 == 1) {
            n += 8;
        }
        cGame.field_0535[n] = cGame.field_0429;
        cGame.field_0529[n] = new int[cGame.field_0317];
        cGame.field_0530[n] = new int[cGame.field_0317];
        cGame.field_0531[n] = new int[cGame.field_0317];
        if (cGame.field_0532 == null || cGame.field_0532.length < cGame.field_0317) {
            cGame.field_0532 = new int[cGame.field_0317];
            cGame.field_0533 = new int[cGame.field_0317];
            cGame.field_0534 = new int[cGame.field_0317];
        }
        byte b;
        int n3 = b = (byte)1000;
        byte b2;
        int n4 = b2 = (byte)(-1000);
        int n5 = 1000;
        int n6 = -1000;
        int n7 = 0;
        for (int i = 0; i < cGame.field_0317; ++i) {
            if (cGame.field_0324[i] < b) {
                b = cGame.field_0324[i];
            }
            if (cGame.field_0324[i] > b2) {
                b2 = cGame.field_0324[i];
            }
            if (cGame.field_0325[i] < n3) {
                n3 = cGame.field_0325[i];
            }
            if (cGame.field_0325[i] > n4) {
                n4 = cGame.field_0325[i];
            }
            n7 += 4096 * class_0001.field_0047[512 - cGame.field_0320[i] & 0x7FF] / class_0001.field_0047[cGame.field_0320[i] & 0x7FF];
            cGame.field_0531[n][i] = n7;
        }
        for (int j = 0; j < cGame.field_0317; ++j) {
            cGame.field_0531[n][j] -= n7 * j / cGame.field_0317;
            if (cGame.field_0531[n][j] < n5) {
                n5 = cGame.field_0531[n][j];
            }
            if (cGame.field_0531[n][j] > n6) {
                n6 = cGame.field_0531[n][j];
            }
        }
        final int n8 = b + b2 >> 1;
        final int n9 = n3 + n4 >> 1;
        int method_0040 = 0;
        for (int k = 0; k < cGame.field_0317; ++k) {
            final int n10;
            if ((n10 = (cGame.field_0324[k] - n8) * (cGame.field_0324[k] - n8) + (cGame.field_0325[k] - n9) * (cGame.field_0325[k] - n9)) > method_0040) {
                method_0040 = n10;
            }
        }
        try {
            method_0040 = class_0001.method_0040(method_0040);
        }
        catch (final Exception ex) {}
        final int n11 = 143360 / method_0040;
        int n12;
        if ((n12 = n6 - n5) == 0) {
            n12 = 1;
        }
        int n13;
        if (n12 < 12288) {
            n13 = 122880 / (n12 * 3);
        }
        else {
            n13 = 122880 / n12;
        }
        for (int l = 0; l < cGame.field_0317; ++l) {
            cGame.field_0529[n][l] = (cGame.field_0324[l] - n8) * n11 >> 12;
            cGame.field_0530[n][l] = (cGame.field_0325[l] - n9) * n11 >> 12;
            cGame.field_0531[n][l] = (cGame.field_0531[n][l] - n5) * n13 >> 12;
        }
    }
    
    private static void method_0359() {
        if (cGame.field_0529 != null) {
            for (int i = 0; i < 8; ++i) {
                cGame.field_0529[i] = null;
                cGame.field_0530[i] = null;
                cGame.field_0531[i] = null;
            }
            cGame.field_0529 = null;
            cGame.field_0530 = null;
            cGame.field_0531 = null;
            cGame.field_0532 = null;
            cGame.field_0533 = null;
            cGame.field_0534 = null;
            cGame.field_0535 = null;
        }
    }
    
    private static void method_0360() {
        if (method_0302(cGame.field_0218[4])) {
            cGame.field_0443 = cGame.field_0218[4] + 1;
        }
        if (cGame.field_0218[4] >= 0) {
            if (method_0302(cGame.field_0218[4])) {
                cGame.field_0218[4] = 0;
            }
            cGame.field_0443 = cGame.field_0218[4] + 1;
        }
        cGame.field_0537 = method_0302(0);
        cGame.field_0539 = 0;
        cGame.field_0538 = 2048;
        if (cGame.field_0537) {
            cGame.field_0444[cGame.field_0444.length - 1] = 65534;
            cGame.field_0444[cGame.field_0444.length - 2] = 0;
            method_0288(152);
            cGame.field_0443 = 1;
            return;
        }
        method_0288(151);
        if (cGame.field_0218[23] == 0 && ((cGame.field_0218[17] & 0xFF) << 24 | (cGame.field_0218[18] & 0xFF) << 16 | (cGame.field_0218[19] & 0xFF) << 8 | (cGame.field_0218[20] & 0xFF)) >= 500000) {
            cGame.field_0444[cGame.field_0444.length - 1] = 65534;
            cGame.field_0444[cGame.field_0444.length - 2] = 65534;
            cGame.field_0539 = 8192;
            return;
        }
        cGame.field_0444[cGame.field_0444.length - 1] = 3;
        cGame.field_0444[cGame.field_0444.length - 2] = 0;
    }
    
    private static void method_0361() {
        if (cGame.field_0539 > 0) {
            return;
        }
        int n = cGame.field_0443 - 1 << 2;
        if (cGame.field_0182[4] < 0) {
            ++n;
        }
        else if (cGame.field_0182[1] < 0) {
            n += 2;
        }
        else if (cGame.field_0182[2] < 0) {
            n += 3;
        }
        else if (cGame.field_0182[3] >= 0) {
            return;
        }
        if (cGame.field_0540[n] >= 0 && !method_0302(cGame.field_0540[n])) {
            cGame.field_0443 = cGame.field_0540[n] + 1;
            cGame.field_0200 = true;
        }
    }
    
    private static void method_0362() {
        final int n = cGame.field_0443 - 1;
        if (cGame.field_0200) {
            method_0286(0, 0, 176, 208);
            method_0364();
            method_0225(cGame.field_0256[63], 513, 88, 4, 17, 0);
            method_0273(170);
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        method_0365();
        method_0225(cGame.field_0256[111 + n], 64, 88, 19, 17, 0);
        method_0289(cGame.field_0200);
    }
    
    private static void method_0363(final int n) {
        final int clipX = cGame.field_0179.getClipX();
        final int clipY = cGame.field_0179.getClipY();
        final int clipWidth = cGame.field_0179.getClipWidth();
        final int clipHeight = cGame.field_0179.getClipHeight();
        method_0449(cGame.field_0179, 0, 23, 176, 143);
        cGame.field_0249.method_0015(cGame.field_0179, n, 88, 99, 0, 0, 0);
        method_0449(cGame.field_0179, clipX, clipY, clipWidth, clipHeight);
    }
    
    private static void method_0364() {
        cGame.field_0249.method_0019(0);
        method_0363((cGame.field_0218[23] != 0) ? 1 : 0);
        method_0271(-1, 23, 143, true);
        for (int i = 0; i < 8; ++i) {
            if (i != 7 || cGame.field_0218[23] == 1) {
                cGame.field_0249.method_0019(method_0302(i) ? 3 : 0);
                method_0363(2 + i);
            }
        }
    }
    
    private static void method_0365() {
        if (cGame.field_0539 > 0) {
            class_0002.method_0114(cGame.field_0249, 0, 88, 99, 8192 - cGame.field_0539, 2048);
            cGame.field_0539 -= cGame.field_0190;
            if (cGame.field_0539 <= 0) {
                cGame.field_0444[cGame.field_0444.length - 1] = 3;
                method_0265(cGame.field_0444[cGame.field_0444.length - 2] = 0, cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
                method_0276();
                cGame.field_0218[23] = 1;
                if (method_0302(7)) {
                    cGame.field_0249.method_0019(3);
                    method_0363(9);
                }
            }
        }
        if ((cGame.field_0456 != 2 || cGame.field_0200) && cGame.field_0539 <= 0) {
            for (int i = 0; i < 8; ++i) {
                if (!method_0302(i)) {
                    if (method_0312(i)) {
                        if (cGame.field_0457 == 1) {
                            cGame.field_0249.method_0019(0);
                        }
                        else if (method_0311(i)) {
                            cGame.field_0249.method_0019(1);
                        }
                        else {
                            cGame.field_0249.method_0019(2);
                        }
                        method_0363(2 + i);
                    }
                }
            }
        }
        cGame.field_0249.method_0019(0);
        if (cGame.field_0538 <= 0) {
            cGame.field_0538 = 2048;
        }
        class_0002.method_0114(cGame.field_0249, 1 + (cGame.field_0443 - 1), 88, 99, cGame.field_0538, 8192);
        cGame.field_0538 -= cGame.field_0190;
    }
    
    private static void method_0366(final int n, final int n2, final int n3) {
        int n4 = 0;
        int n5 = 0;
        final int length = cGame.field_0529[n].length;
        for (int i = 0; i <= length; ++i) {
            final short n6 = class_0001.field_0047[field_0536 & 0x7FF];
            final short n7 = class_0001.field_0047[512 - field_0536 & 0x7FF];
            final int n8 = cGame.field_0529[n][(i < length) ? i : 0];
            final int n9 = cGame.field_0530[n][(i < length) ? i : 0];
            final int n10 = cGame.field_0531[n][(i < length) ? i : 0];
            final int n11 = n8;
            final int a = n8 * n6 + n9 * n7 >> 12;
            final int n12 = -n11 * n7 + n9 * n6 >> 12;
            final int n13 = (190 + (n12 << 1) + Math.abs(a) << 12) / 280;
            final int n14 = a * n13 >> 12;
            final int n16;
            final int n15 = (n16 = n12 * n13 >> 12 >> 1) - (n10 * n13 >> 12) - 3;
            int n17;
            if ((n17 = n13) > 4096) {
                n17 = 4096;
            }
            if (i > 0) {
                cGame.field_0179.setColor(9535315);
                cGame.field_0179.drawLine(n2 + n4, n3 + n5, n2 + n14, n3 + n16);
                cGame.field_0179.drawLine(n2 + n4 + 1, n3 + n5, n2 + n14 + 1, n3 + n16);
                cGame.field_0532[i - 1] = n14;
                cGame.field_0533[i - 1] = n15;
                cGame.field_0534[i - 1] = n17;
            }
            n4 = n14;
            n5 = n16;
        }
        for (int j = 0; j < length; ++j) {
            final int n18 = j;
            int n19;
            if ((n19 = j + 1) == length) {
                n19 = 0;
            }
            final int n20 = cGame.field_0534[n19];
            cGame.field_0179.setColor((250 * n20 >> 12 << 16) + (0 * n20 >> 12 << 8) + (250 * n20 >> 12));
            cGame.field_0179.drawLine(n2 + cGame.field_0532[n18], n3 + cGame.field_0533[n18], n2 + cGame.field_0532[n19], n3 + cGame.field_0533[n19]);
            cGame.field_0179.drawLine(n2 + cGame.field_0532[n18] + 1, n3 + cGame.field_0533[n18], n2 + cGame.field_0532[n19] + 1, n3 + cGame.field_0533[n19]);
        }
        cGame.field_0536 += 34;
        cGame.field_0536 %= 2048;
    }
    
    private static void method_0367() {
        for (int i = 1; i < cGame.field_0444.length - 2; ++i) {
            if (!method_0302(i - 1)) {
                cGame.field_0444[i] &= 0xFFFEFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x10000;
            }
            if (i - 1 < 8) {
                cGame.field_0444[i] &= 0xFFFDFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x20000;
            }
        }
    }
    
    private static void method_0368() {
        method_0357();
        if (cGame.field_0529[cGame.field_0218[4]] == null) {
            method_0358(cGame.field_0218[4], 0);
            method_0358(cGame.field_0218[4], 1);
        }
        int n = 4;
        if (cGame.field_0222) {
            n = 2;
        }
        for (int i = 1; i < cGame.field_0444.length - 2; ++i) {
            int n2 = 0;
            switch (cGame.field_0444[i] & 0xFFFF) {
                case 119: {
                    n2 = 0;
                    break;
                }
                case 120: {
                    n2 = 1;
                    break;
                }
                case 121: {
                    n2 = 2;
                    break;
                }
                case 122: {
                    n2 = 3;
                    break;
                }
            }
            if (!method_0303(cGame.field_0218[4], n2)) {
                cGame.field_0444[i] &= 0xFFFEFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x10000;
            }
            if (i - 1 < n) {
                cGame.field_0444[i] &= 0xFFFDFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x20000;
            }
        }
        method_0278(n, n, 1, 88, 64, 42, 0);
        cGame.field_0444[cGame.field_0444.length - 1] = 65534;
        if (!cGame.field_0222) {
            for (int j = 0; j < 4; ++j) {
                if (method_0314(cGame.field_0218[4], j)) {
                    method_0284(j);
                }
            }
        }
    }
    
    private static void method_0369() {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        final byte b = cGame.field_0218[2];
        final byte b2 = cGame.field_0218[3];
        final byte b3 = cGame.field_0218[4];
        method_0279();
        final int n = cGame.field_0443 - 1;
        final boolean b4 = !method_0303(cGame.field_0218[4], n);
        if (cGame.field_0200) {
            method_0293(0, 36);
            if (cGame.field_0200) {
                method_0286(0, 0, 176, 208);
            }
            else {
                method_0286(0, 36, 176, 55);
            }
            method_0280(false);
            for (int i = 0; i < cGame.field_0470; ++i) {
                method_0370(cGame.field_0471[i], cGame.field_0472[i], i, i != n);
            }
            method_0294();
            method_0286(0, 0, 176, 208);
            method_0295(0, 36);
            if (cGame.field_0200) {
                method_0225(cGame.field_0256[64], 513, 88, 5, 17, 0);
                method_0353(31, 138, b, false, b2, false, true);
                method_0225(cGame.field_0256[111 + b3], 64, 88, 102, 3, -1);
                if (b4) {
                    if (cGame.field_0222) {
                        method_0288(154);
                        cGame.field_0444[cGame.field_0444.length - 1] = 3;
                    }
                    else {
                        method_0288(153);
                        cGame.field_0444[cGame.field_0444.length - 1] = 5;
                    }
                    method_0225(cGame.field_0256[123 + n], 258, 88, 31, 3, 170);
                    method_0220(cGame.field_0256[65]);
                    method_0221(cGame.field_0256[11]);
                    method_0371(n, b3);
                    method_0225(cGame.field_0437, 258, 108, 176, 17, 0);
                }
                else {
                    method_0288(146);
                    cGame.field_0444[cGame.field_0444.length - 1] = 65534;
                    cGame.field_0245.method_0015(cGame.field_0179, 7, 113, 121, 0, 0, 0);
                    method_0225(cGame.field_0256[25], 258, 113, 147, 17, 160);
                    final int n2 = 147 + method_0229(258);
                    method_0220(null);
                    method_0222(cGame.field_0168[b3][n + 1], true);
                    method_0224(' ');
                    method_0221(cGame.field_0256[20]);
                    method_0225(cGame.field_0437, 64, 113, n2, 17, 160);
                }
                method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
            }
        }
        method_0283();
        method_0295(0, 36);
        method_0280(true);
        method_0370(cGame.field_0471[cGame.field_0476], cGame.field_0472[cGame.field_0476], cGame.field_0476, false);
        if (cGame.field_0476 != cGame.field_0477) {
            method_0370(cGame.field_0471[cGame.field_0477], cGame.field_0472[cGame.field_0477], cGame.field_0477, true);
            cGame.field_0200 = true;
        }
        method_0285();
        method_0289(cGame.field_0200);
        if (b4) {
            method_0449(cGame.field_0179, 78, 116, 70, 55);
            method_0286(78, 116, 70, 55);
            method_0366((n != 1) ? b3 : (b3 + 8), 113, 143);
        }
    }
    
    private static void method_0370(final int n, final int n2, final int n3, final boolean b) {
        final byte b2;
        if (method_0303(b2 = cGame.field_0218[4], n3)) {
            cGame.field_0250.method_0019(1);
            cGame.field_0250.method_0015(cGame.field_0179, 4, n, n2, 0, 0, 0);
            return;
        }
        if (b) {
            cGame.field_0250.method_0019(1);
        }
        else {
            cGame.field_0250.method_0019(0);
        }
        cGame.field_0250.method_0015(cGame.field_0179, n3, n, n2, 0, 0, 0);
        if (method_0323(b2, n3) == 0) {
            cGame.field_0250.method_0019(0);
            cGame.field_0250.method_0015(cGame.field_0179, 7, n + 18, n2 + 17, 0, 0, 0);
        }
    }
    
    private static void method_0371(int n, final int n2) {
        int n3 = -1;
        if (n == 4) {
            int n4 = (cGame.field_0218[58 + n2 * 4] & 0xFF) << 24 | (cGame.field_0218[58 + n2 * 4 + 1] & 0xFF) << 16 | (cGame.field_0218[58 + n2 * 4 + 2] & 0xFF) << 8 | (cGame.field_0218[58 + n2 * 4 + 3] & 0xFF);
            int n5 = (cGame.field_0218[90 + n2 * 4] & 0xFF) << 24 | (cGame.field_0218[90 + n2 * 4 + 1] & 0xFF) << 16 | (cGame.field_0218[90 + n2 * 4 + 2] & 0xFF) << 8 | (cGame.field_0218[90 + n2 * 4 + 3] & 0xFF);
            if (n4 <= 0) {
                n4 = n5 + 1;
            }
            if (n5 <= 0) {
                n5 = n4 + 1;
            }
            if (n4 < n5) {
                n = 0;
            }
            else {
                n = 1;
            }
        }
        switch (n) {
            case 0: {
                n3 = 58;
            }
            case 1: {
                if (n3 == -1) {
                    n3 = 90;
                }
            }
            case 2: {
                if (n3 == -1) {
                    n3 = 154;
                }
                final int n6;
                if ((n6 = ((cGame.field_0218[n3 + n2 * 4] & 0xFF) << 24 | (cGame.field_0218[n3 + n2 * 4 + 1] & 0xFF) << 16 | (cGame.field_0218[n3 + n2 * 4 + 2] & 0xFF) << 8 | (cGame.field_0218[n3 + n2 * 4 + 3] & 0xFF))) > 0) {
                    method_0223(n6, true);
                    return;
                }
                method_0221(cGame.field_0256[66]);
                return;
            }
            case 3: {
                final byte b;
                if ((b = cGame.field_0218[122 + n2]) > 0) {
                    method_0222(b, false);
                    method_0224('/');
                    method_0222(cGame.field_0535[n2], true);
                    method_0224(' ');
                    method_0221(cGame.field_0256[20]);
                    return;
                }
                method_0221(cGame.field_0256[66]);
                break;
            }
        }
    }
    
    private static void method_0372() {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        method_0279();
        final byte b = cGame.field_0218[2];
        final byte b2 = cGame.field_0218[3];
        final byte b3 = cGame.field_0218[4];
        final byte b4 = cGame.field_0218[5];
        if (cGame.field_0200) {
            method_0286(0, 0, 176, 208);
            method_0225(cGame.field_0256[67], 513, 88, 5, 17, 0);
            method_0225(cGame.field_0256[cGame.field_0444[cGame.field_0443] & 0xFFFF], 513, 88, 50, 3, 0);
            method_0353(31, 138, b, false, b2, false, true);
            method_0225(cGame.field_0256[111 + b3], 64, 88, 85, 3, -1);
            method_0225(cGame.field_0256[123 + b4], 258, 88, 102, 3, 120);
            method_0220(cGame.field_0256[65]);
            method_0221(cGame.field_0256[11]);
            method_0371(b4, b3);
            method_0225(cGame.field_0437, 258, 108, 176, 17, 0);
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        method_0267(true, true, 88, 50, 30, -2, 2);
        method_0449(cGame.field_0179, 78, 116, 70, 55);
        method_0286(78, 116, 70, 55);
        method_0366((b4 != 1) ? b3 : (b3 + 8), 113, 143);
        method_0289(cGame.field_0200);
    }
    
    private static void method_0373() {
        cGame.field_0545 = false;
        cGame.field_0588 = false;
    }
    
    private static void method_0374() {
        final boolean b = cGame.field_0588 && cGame.field_0545;
        final boolean b2 = cGame.field_0200 || b;
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        if (b2) {
            method_0286(0, 0, 176, 208);
        }
        if (!cGame.field_0545 && cGame.field_0200) {
            method_0225(cGame.field_0256[75], 513, 88, 5, 17, 0);
            method_0220(cGame.field_0256[78]);
            method_0221(cGame.field_0256[11]);
            method_0225(cGame.field_0437, 64, 12, 33, 20, 0);
            final int n = 0 + cGame.field_0219[0];
            cGame.field_0253.method_0015(cGame.field_0179, n, 164 - cGame.field_0546[n], 33, 0, 0, 0);
            method_0220(null);
            int n2 = 0;
            switch (cGame.field_0218[5]) {
                case 0:
                case 1:
                case 2: {
                    method_0223(cGame.field_0219[5], true);
                    n2 = 21;
                    break;
                }
                case 3: {
                    method_0222(cGame.field_0219[16], true);
                    n2 = 20;
                    break;
                }
            }
            method_0225(cGame.field_0437, 258, 164, 63, 24, 0);
            method_0220(cGame.field_0256[n2]);
            method_0221(cGame.field_0256[11]);
            method_0225(cGame.field_0437, 64, 12, 63, 20, 0);
            if (cGame.field_0542 != 5) {
                method_0220(cGame.field_0256[80]);
                method_0221(cGame.field_0256[11]);
                method_0224(' ');
                method_0222(cGame.field_0544, true);
                method_0224(' ');
                method_0221(cGame.field_0256[20]);
                method_0225(cGame.field_0437, 258, 164, 85, 24, 0);
                if (cGame.field_0542 > cGame.field_0541) {
                    final int method_0227 = method_0227(258);
                    cGame.field_0179.setColor(0);
                    cGame.field_0179.drawLine(164 - method_0227 - 2, 87, 166, 87);
                }
            }
            method_0220(cGame.field_0256[79]);
            method_0221(cGame.field_0256[11]);
            method_0225(cGame.field_0437, 64, 12, 98, 20, 0);
            method_0220(null);
            method_0222((cGame.field_0543 == 0) ? 0 : (cGame.field_0543 + cGame.field_0544), true);
            method_0224(' ');
            method_0221(cGame.field_0256[20]);
            method_0225(cGame.field_0437, 258, 164, 98, 24, 0);
        }
        else if (cGame.field_0545) {
            if (b) {
                method_0496(cGame.field_0190);
                method_0495();
            }
            if (b2) {
                method_0225(cGame.field_0256[76], 513, 88, 5, 17, 0);
            }
            int n3 = 0;
            if (cGame.field_0484 != -1) {
                n3 = 0 + (method_0228(cGame.field_0256[82], 64, 126) + 7);
            }
            if (cGame.field_0488 != -1) {
                n3 += method_0228(cGame.field_0256[84], 64, 126) + 7;
            }
            if (cGame.field_0486 != -1) {
                n3 += method_0228(cGame.field_0256[85], 64, 126) + 7;
            }
            if (cGame.field_0489 != -1) {
                n3 += method_0228(cGame.field_0256[83], 64, 126) + 7;
            }
            if (cGame.field_0490 != -1) {
                n3 += method_0228(cGame.field_0256[86], 64, 126) + 7;
            }
            n3 -= 7;
            int n4 = 183 - n3 >> 1;
            if (cGame.field_0486 != -1) {
                n4 = method_0376(b2, 85, n4, 126);
            }
            if (cGame.field_0484 != -1) {
                n4 = method_0376(b2, 82, n4, 126);
            }
            if (cGame.field_0489 != -1) {
                n4 = method_0376(b2, 83, n4, 126);
            }
            if (cGame.field_0488 != -1) {
                n4 = method_0376(b2, 84, n4, 126);
            }
            if (cGame.field_0490 != -1) {
                method_0376(b2, 86, n4, 126);
            }
        }
        if (b2) {
            method_0375();
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
    }
    
    private static void method_0375() {
        if (!cGame.field_0545) {
            method_0271(9095161, 125, 65, true);
            method_0225(cGame.field_0256[77], 513, 88, 131, 17, 0);
        }
        else {
            method_0271(9095161, 150, 40, true);
        }
        method_0220(cGame.field_0256[20]);
        method_0221(cGame.field_0256[11]);
        method_0222((cGame.field_0218[17] & 0xFF) << 24 | (cGame.field_0218[18] & 0xFF) << 16 | (cGame.field_0218[19] & 0xFF) << 8 | (cGame.field_0218[20] & 0xFF), true);
        method_0225(cGame.field_0437, 64, 88, 161, 17, 0);
        method_0220(cGame.field_0256[26]);
        method_0221(cGame.field_0256[11]);
        method_0222(method_0324(), false);
        method_0224('%');
        method_0225(cGame.field_0437, 258, 88, 176, 17, 0);
    }
    
    private static int method_0376(final boolean b, final int n, int n2, final int n3) {
        method_0274(10, n2, true);
        if (b) {
            method_0225(cGame.field_0256[n], 64, 44, n2, 20, n3);
            n2 += method_0229(64) + 7;
        }
        else {
            n2 += method_0228(cGame.field_0256[n], 64, n3) + 7;
        }
        return n2;
    }
    
    private static void method_0377() {
        cGame.field_0541 = 5;
        cGame.field_0542 = 5;
        cGame.field_0543 = 0;
        cGame.field_0544 = 0;
        switch (cGame.field_0218[5]) {
            case 0:
            case 1:
            case 2: {
                cGame.field_0541 = cGame.field_0219[0];
                int n = 0;
                switch (cGame.field_0218[5]) {
                    case 0: {
                        n = 270;
                        break;
                    }
                    case 1: {
                        n = 278;
                        break;
                    }
                    case 2: {
                        n = 286;
                        break;
                    }
                }
                int n2 = n + cGame.field_0218[4];
                cGame.field_0542 = cGame.field_0218[n2];
                if (cGame.field_0541 < cGame.field_0542) {
                    cGame.field_0218[n2] = (byte)cGame.field_0541;
                }
                switch (cGame.field_0218[5]) {
                    case 0: {
                        n2 = 58;
                        break;
                    }
                    case 1: {
                        n2 = 90;
                        break;
                    }
                    case 2: {
                        n2 = 154;
                        break;
                    }
                }
                final int n3 = n2 + cGame.field_0218[4] * 4;
                if (cGame.field_0219[5] < ((cGame.field_0218[n3] & 0xFF) << 24 | (cGame.field_0218[n3 + 1] & 0xFF) << 16 | (cGame.field_0218[n3 + 2] & 0xFF) << 8 | (cGame.field_0218[n3 + 3] & 0xFF)) || ((cGame.field_0218[n3] & 0xFF) << 24 | (cGame.field_0218[n3 + 1] & 0xFF) << 16 | (cGame.field_0218[n3 + 2] & 0xFF) << 8 | (cGame.field_0218[n3 + 3] & 0xFF)) <= 0) {
                    cGame.field_0218[n3] = (byte)(cGame.field_0219[5] >>> 24);
                    cGame.field_0218[n3 + 1] = (byte)(cGame.field_0219[5] >>> 16);
                    cGame.field_0218[n3 + 2] = (byte)(cGame.field_0219[5] >>> 8);
                    cGame.field_0218[n3 + 3] = (byte)(cGame.field_0219[5] & 0xFF);
                    break;
                }
                break;
            }
            case 3: {
                if (cGame.field_0219[16] > cGame.field_0219[17] || (cGame.field_0219[16] == cGame.field_0219[17] && cGame.field_0219[0] == 0)) {
                    cGame.field_0541 = 0;
                }
                else {
                    cGame.field_0541 = 4;
                }
                final int n4 = 294 + cGame.field_0218[4];
                cGame.field_0542 = cGame.field_0218[n4];
                if (cGame.field_0541 < cGame.field_0542) {
                    cGame.field_0218[n4] = (byte)cGame.field_0541;
                }
                final int n5 = 122 + cGame.field_0218[4];
                if (cGame.field_0219[16] > cGame.field_0218[n5]) {
                    cGame.field_0218[n5] = (byte)cGame.field_0219[16];
                    break;
                }
                break;
            }
        }
        cGame.field_0543 = method_0378(cGame.field_0541);
        if (cGame.field_0542 != 5) {
            cGame.field_0544 = method_0378(cGame.field_0542);
            if (cGame.field_0542 > cGame.field_0541) {
                cGame.field_0543 -= cGame.field_0544;
            }
            else {
                cGame.field_0543 = 0;
            }
        }
        final int n6 = ((cGame.field_0218[17] & 0xFF) << 24 | (cGame.field_0218[18] & 0xFF) << 16 | (cGame.field_0218[19] & 0xFF) << 8 | (cGame.field_0218[20] & 0xFF)) + cGame.field_0543;
        cGame.field_0218[17] = (byte)(n6 >>> 24);
        cGame.field_0218[18] = (byte)(n6 >>> 16);
        cGame.field_0218[19] = (byte)(n6 >>> 8);
        cGame.field_0218[20] = (byte)(n6 & 0xFF);
        method_0318();
        method_0319();
        method_0320();
        method_0321();
        method_0322();
    }
    
    private static int method_0378(final int n) {
        if (n == 5) {
            return 0;
        }
        byte b;
        if ((b = cGame.field_0218[0]) == 3) {
            b = 1;
        }
        final int n2 = b * 2;
        return cGame.field_0165[n] * cGame.field_0166[n2] / cGame.field_0166[n2 + 1];
    }
    
    private static void method_0379() {
        if (cGame.field_0222) {
            cGame.field_0547 = cGame.field_0219[0];
            cGame.field_0444[cGame.field_0444.length - 1] = 97;
            return;
        }
        cGame.field_0547 = cGame.field_0551[0];
        cGame.field_0444[cGame.field_0444.length - 1] = 93;
        cGame.field_0588 = false;
    }
    
    private static void method_0380() {
        final byte b = cGame.field_0218[6];
        if (cGame.field_0200) {
            method_0449(cGame.field_0179, 0, 0, 176, 208);
            method_0286(0, 0, 176, 208);
            method_0225(cGame.field_0256[cGame.field_0222 ? (111 + cGame.field_0218[4]) : (127 + b)], 513, 88, 5, 17, 0);
            method_0353(88, 120, cGame.field_0218[2], false, cGame.field_0218[3], false, true);
            if (cGame.field_0222) {
                cGame.field_0253.method_0015(cGame.field_0179, 0 + cGame.field_0547, 52, 70, 0, 0, 0);
                method_0383(124, 79, 2 - cGame.field_0547, false);
                method_0220(cGame.field_0256[95]);
                method_0224(' ');
                method_0223(cGame.field_0219[10], true);
                method_0225(cGame.field_0437, 64, 88, 30, 3, 170);
            }
            else {
                cGame.field_0253.method_0015(cGame.field_0179, 0 + cGame.field_0547, 73, 70, 0, 0, 0);
                method_0220(cGame.field_0256[96]);
                method_0224(' ');
                method_0222(cGame.field_0218[method_0388(b, 0)], false);
                method_0224(' ');
                method_0221(cGame.field_0256[89]);
                method_0225(cGame.field_0437, 513, 88, 30, 3, 170);
            }
            method_0271(5878265, 160, 30, true);
            method_0225(cGame.field_0256[76], 513, 88, 177, 3, 0);
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
    }
    
    private static void method_0381() {
        for (int i = 1; i < cGame.field_0444.length - 2; ++i) {
            if (!method_0306(i - 1)) {
                cGame.field_0444[i] &= 0xFFFEFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x10000;
            }
            if (i < 4) {
                cGame.field_0444[i] &= 0xFFFDFFFF;
            }
            else {
                cGame.field_0444[i] |= 0x20000;
            }
        }
        if (cGame.field_0218[6] >= 0) {
            cGame.field_0443 = cGame.field_0218[6] + 1;
        }
        method_0278(3, 3, 1, 88, 53, 42, 0);
        for (int j = 0; j < 3; ++j) {
            if (method_0307(j)) {
                method_0284(j);
            }
        }
    }
    
    private static void method_0382() {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        method_0279();
        final int n;
        final boolean method_0306 = method_0306(n = cGame.field_0443 - 1);
        final byte b = cGame.field_0218[189 + n];
        final byte b2 = cGame.field_0218[192 + n];
        if (cGame.field_0200) {
            method_0293(0, 14);
            method_0286(0, 0, 176, 208);
            method_0280(false);
            for (int i = 0; i < 3; ++i) {
                method_0383(cGame.field_0471[i], cGame.field_0472[i], i, i != n || method_0306);
            }
            method_0285();
            method_0294();
            method_0286(0, 0, 176, 208);
            method_0295(0, 14);
            method_0225(cGame.field_0256[87], 513, 88, 5, 17, 0);
            if (b != -1) {
                method_0353(30, 130, b, false, b2, false, true);
            }
            else {
                method_0353(30, 130, 0, true, 0, true, true);
            }
            method_0225(cGame.field_0256[127 + n], 64, 123, 74, 17, 0);
            if (!method_0306) {
                method_0288(156);
                cGame.field_0444[cGame.field_0444.length - 1] = 3;
                int n2 = 87;
                for (int j = 0; j < cGame.field_0548[n].length / 2; ++j) {
                    final byte b3 = cGame.field_0548[n][j * 2];
                    final byte b4 = cGame.field_0548[n][j * 2 + 1];
                    method_0225(cGame.field_0256[111 + b3], 258, 123, n2, 17, 0);
                    final int n3 = n2 + method_0229(258);
                    method_0225(cGame.field_0256[119 + b4], 258, 123, n3, 17, 0);
                    n2 = n3 + method_0229(258);
                    n2 += 4;
                }
            }
            else {
                method_0288(146);
                cGame.field_0444[cGame.field_0444.length - 1] = 65534;
                cGame.field_0245.method_0015(cGame.field_0179, 7, 123, 87, 0, 0, 0);
                method_0225(cGame.field_0256[25], 258, 123, 113, 17, 0);
                final int n4 = 113 + method_0229(258);
                method_0220(null);
                method_0222(cGame.field_0170[n], true);
                method_0224(' ');
                method_0221(cGame.field_0256[20]);
                method_0225(cGame.field_0437, 64, 123, n4, 17, 0);
            }
            method_0272();
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        method_0283();
        method_0295(0, 14);
        method_0280(true);
        method_0383(cGame.field_0471[cGame.field_0476], cGame.field_0472[cGame.field_0476], cGame.field_0476, method_0306);
        if (cGame.field_0476 != cGame.field_0477) {
            method_0383(cGame.field_0471[cGame.field_0477], cGame.field_0472[cGame.field_0477], cGame.field_0477, true);
        }
        method_0285();
        method_0289(cGame.field_0200);
    }
    
    private static void method_0383(final int n, final int n2, final int n3, final boolean b) {
        if (b) {
            cGame.field_0251.method_0019(3);
            cGame.field_0252.method_0019(1);
        }
        else {
            cGame.field_0251.method_0019(n3);
            cGame.field_0252.method_0019(0);
        }
        cGame.field_0251.method_0015(cGame.field_0179, 0, n, n2, 0, 0, 0);
        cGame.field_0252.method_0015(cGame.field_0179, n3, n, n2, 0, 0, 0);
    }
    
    private static void method_0384() {
        cGame.field_0444[cGame.field_0444.length - 1] = 7;
        cGame.field_0444[cGame.field_0444.length - 2] = 65534;
        cGame.field_0588 = false;
        if (cGame.field_0218[186 + cGame.field_0218[6]] >= cGame.field_0548[cGame.field_0218[6]].length / 2) {
            method_0288(76);
        }
        else {
            method_0288(158);
        }
        cGame.field_0549 = 3500;
        cGame.field_0550 = -1;
        method_0390(cGame.field_0218[6]);
        method_0220(cGame.field_0256[89]);
        method_0224(' ');
        method_0222(99, false);
        cGame.field_0553 = 170 - method_0226(cGame.field_0437, 513, 0);
        cGame.field_0554 = 53 + cGame.field_0553 >> 1;
    }
    
    private static void method_0385() {
        final byte b = cGame.field_0218[6];
        if (cGame.field_0549 >= 0) {
            final int n;
            if ((n = cGame.field_0549 % 700) == 0) {
                --cGame.field_0549;
                ++cGame.field_0550;
            }
            else if (n <= cGame.field_0189) {
                cGame.field_0549 -= n;
            }
            else {
                cGame.field_0549 -= cGame.field_0189;
            }
        }
        if (cGame.field_0549 == -1) {
            cGame.field_0444[cGame.field_0444.length - 2] = 0;
            if (cGame.field_0218[186 + cGame.field_0218[6]] >= cGame.field_0548[cGame.field_0218[6]].length / 2) {
                cGame.field_0444[cGame.field_0444.length - 1] = 93;
            }
            else {
                cGame.field_0444[cGame.field_0444.length - 1] = 92;
            }
            cGame.field_0200 = true;
            --cGame.field_0549;
        }
        final boolean b2 = cGame.field_0588 && cGame.field_0549 < 0;
        if (cGame.field_0200 || b2) {
            method_0449(cGame.field_0179, 0, 0, 176, 208);
            method_0286(0, 0, 176, 208);
            if (b2) {
                method_0496(cGame.field_0190);
                method_0495();
            }
            method_0225(cGame.field_0256[127 + b], 513, 88, 5, 17, 0);
            method_0225(cGame.field_0256[88], 64, 88, 20, 17, 0);
            for (int i = 0; i <= 4; ++i) {
                if (i < cGame.field_0550) {
                    method_0386(i, 0, false);
                }
            }
            method_0265(cGame.field_0444[cGame.field_0444.length - 2], cGame.field_0444[cGame.field_0444.length - 1], 0, 176, 208, 258);
        }
        if (cGame.field_0549 >= 0) {
            method_0386(cGame.field_0550, -(176 * (cGame.field_0549 % 700)) / 700, true);
        }
        method_0289(cGame.field_0200 || b2);
    }
    
    private static void method_0386(final int n, final int n2, final boolean b) {
        final byte b2 = cGame.field_0218[6];
        final int n3 = cGame.field_0552[n];
        final int n4 = 47 + n * 25;
        if (b) {
            method_0286(0, n4 - 12, 176, 24);
            method_0449(cGame.field_0179, 0, 0, 176, 208);
        }
        if (n3 == 0) {
            cGame.field_0179.setColor(9095161);
            method_0216(cGame.field_0179, 2 + n2, n4 - 12, 172, 24);
        }
        method_0220(null);
        method_0222(n + 1, false);
        method_0225(cGame.field_0437, 513, 6 + n2, n4, 6, 0);
        method_0352(36 + n2, n4, method_0387(n3), false);
        method_0220(null);
        method_0223((cGame.field_0218[method_0389(b2, n3)] & 0xFF) << 24 | (cGame.field_0218[method_0389(b2, n3) + 1] & 0xFF) << 16 | (cGame.field_0218[method_0389(b2, n3) + 2] & 0xFF) << 8 | (cGame.field_0218[method_0389(b2, n3) + 3] & 0xFF), true);
        method_0225(cGame.field_0437, 64, cGame.field_0554 + n2, n4, 3, 0);
        final int n5 = (n3 == 0) ? 513 : 512;
        method_0220(null);
        method_0222(cGame.field_0218[method_0388(b2, n3)], false);
        method_0224(' ');
        method_0221(cGame.field_0256[89]);
        method_0225(cGame.field_0437, n5, cGame.field_0553 + n2, n4, 6, 0);
    }
    
    private static int method_0387(final int n) {
        return (cGame.field_0218[189 + cGame.field_0218[6]] + n) % 6;
    }
    
    private static int method_0388(final int n, final int n2) {
        return 195 + n * 5 + n2;
    }
    
    private static int method_0389(final int n, final int n2) {
        return 210 + 4 * n * 5 + n2 * 4;
    }
    
    private static void method_0390(final int n) {
        for (int i = 0; i <= 4; ++i) {
            final byte b = cGame.field_0218[method_0388(n, i)];
            final int n2 = (cGame.field_0218[method_0389(n, i)] & 0xFF) << 24 | (cGame.field_0218[method_0389(n, i) + 1] & 0xFF) << 16 | (cGame.field_0218[method_0389(n, i) + 2] & 0xFF) << 8 | (cGame.field_0218[method_0389(n, i) + 3] & 0xFF);
            int n3 = 0;
            for (int j = 0; j <= 4; ++j) {
                if (j != i) {
                    final byte b2 = cGame.field_0218[method_0388(n, j)];
                    final int n4 = (cGame.field_0218[method_0389(n, j)] & 0xFF) << 24 | (cGame.field_0218[method_0389(n, j) + 1] & 0xFF) << 16 | (cGame.field_0218[method_0389(n, j) + 2] & 0xFF) << 8 | (cGame.field_0218[method_0389(n, j) + 3] & 0xFF);
                    if (b2 > b) {
                        ++n3;
                    }
                    else if (b2 == b) {
                        if (n2 > n4) {
                            ++n3;
                        }
                        else if (n2 == n4 && j < i) {
                            ++n3;
                        }
                    }
                }
            }
            cGame.field_0551[i] = n3;
            cGame.field_0552[n3] = i;
        }
    }
    
    private static void method_0391() {
        final byte b;
        method_0390(b = cGame.field_0218[6]);
        final byte b2 = cGame.field_0167[cGame.field_0219[0]];
        final int n = cGame.field_0219[5];
        final int method_0388 = method_0388(b, 0);
        final int n2 = method_0388;
        field_0218[n2] += b2;
        final int method_389 = method_0389(b, 0);
        final int n3 = n + ((cGame.field_0218[method_389] & 0xFF) << 24 | (cGame.field_0218[method_389 + 1] & 0xFF) << 16 | (cGame.field_0218[method_389 + 2] & 0xFF) << 8 | (cGame.field_0218[method_389 + 3] & 0xFF));
        cGame.field_0218[method_389] = (byte)(n3 >>> 24);
        cGame.field_0218[method_389 + 1] = (byte)(n3 >>> 16);
        cGame.field_0218[method_389 + 2] = (byte)(n3 >>> 8);
        cGame.field_0218[method_389 + 3] = (byte)(n3 & 0xFF);
        for (int i = 1; i <= 4; ++i) {
            final byte b3 = cGame.field_0167[cGame.field_0219[0 + i]];
            final int method_390 = method_0388(b, i);
            final byte[] field_219 = cGame.field_0218;
            final int n4 = method_390;
            field_219[n4] += b3;
            final int n5 = cGame.field_0219[5 + i];
            final int method_391 = method_0389(b, i);
            final int n6 = n5 + ((cGame.field_0218[method_391] & 0xFF) << 24 | (cGame.field_0218[method_391 + 1] & 0xFF) << 16 | (cGame.field_0218[method_391 + 2] & 0xFF) << 8 | (cGame.field_0218[method_391 + 3] & 0xFF));
            cGame.field_0218[method_391] = (byte)(n6 >>> 24);
            cGame.field_0218[method_391 + 1] = (byte)(n6 >>> 16);
            cGame.field_0218[method_391 + 2] = (byte)(n6 >>> 8);
            cGame.field_0218[method_391 + 3] = (byte)(n6 & 0xFF);
        }
        final byte[] field_220 = cGame.field_0218;
        final int n7 = 186 + b;
        ++field_220[n7];
        method_0390(b);
    }
    
    private static void method_0392(final int n) {
        cGame.field_0218[186 + n] = 0;
        cGame.field_0218[189 + n] = -1;
        for (int i = 0; i <= 4; ++i) {
            cGame.field_0218[method_0388(n, i)] = 0;
            cGame.field_0218[method_0389(n, i)] = 0;
            cGame.field_0218[method_0389(n, i) + 1] = 0;
            cGame.field_0218[method_0389(n, i) + 2] = 0;
            cGame.field_0218[method_0389(n, i) + 3] = 0;
        }
    }
    
    private static void method_0393(final int n, final int n2) {
        cGame.field_0179.setColor(1849166);
        method_0216(cGame.field_0179, -1, n2, 178, 16);
        if (cGame.field_0217 > 0) {
            cGame.field_0179.setColor(5878265);
            method_0216(cGame.field_0179, -1, n2, cGame.field_0217 * 178 / n, 16);
        }
        cGame.field_0179.setColor(9095161);
        method_0217(cGame.field_0179, -1, n2, 178, 16);
    }
    
    private static void method_0394(final int n) {
        method_0449(cGame.field_0179, 0, 0, 176, 208);
        if (cGame.field_0200) {
            cGame.field_0179.setColor(16314528);
            method_0216(cGame.field_0179, 0, 0, 176, 208);
            if (cGame.field_0199 == 3 && cGame.field_0257 != null && cGame.field_0217 >= 1) {
                method_0345(cGame.field_0560, true);
            }
            if (cGame.field_0207) {
                cGame.field_0200 = true;
            }
            if (cGame.field_0217 > 1 && !cGame.field_0198) {
                cGame.field_0200 = false;
            }
        }
        method_0393(n, 183 - ((cGame.field_0199 != 6) ? 0 : 6));
        if (cGame.field_0260 != null && cGame.field_0199 != 1) {
            method_0225(cGame.field_0260, 64, 88, 188 - ((cGame.field_0199 != 6) ? 0 : 6), 17, 0);
        }
    }
    
    private static boolean method_0395(final int n) throws Exception {
        switch (n) {
            case 0: {
                cGame.field_0198 = false;
                if (cGame.field_0555) {
                    method_0417();
                    break;
                }
                break;
            }
            case 1: {
                if (cGame.field_0239 == null) {
                    cGame.field_0239 = new int[4900];
                    class_0000.field_0001 = cGame.field_0239;
                }
                if (cGame.field_0555) {
                    method_0425(0);
                    break;
                }
                break;
            }
            case 2: {
                if (cGame.field_0236 == null) {
                    class_0001.method_0024(3);
                    (cGame.field_0236 = new class_0000()).method_0000(class_0001.method_0031(0), 0);
                    (cGame.field_0237 = new class_0000()).method_0000(class_0001.method_0031(1), 0);
                    class_0001.method_0028();
                    break;
                }
                break;
            }
            case 5: {
                if (cGame.field_0236.method_0006()) {
                    if (cGame.field_0555 || cGame.field_0556) {
                        cGame.field_0236.method_0008(0, 1);
                        cGame.field_0236.method_0005();
                    }
                    else {
                        cGame.field_0236.method_0008(0, 0);
                    }
                }
                if (cGame.field_0237.method_0006()) {
                    cGame.field_0237.method_0004(0, false);
                    break;
                }
                break;
            }
            case 3: {
                class_0001.method_0024(17);
                class_0001.method_0044(0);
                cGame.field_0464 = false;
                class_0001.method_0028();
                break;
            }
            case 6: {
                method_0348();
                method_0278(0, 0, 0, 0, 0, 0, 0);
                break;
            }
            case 7: {
                class_0001.method_0024(4);
                if (cGame.field_0245 == null) {
                    (cGame.field_0245 = new class_0000()).method_0000(class_0001.method_0031(0), 0);
                }
                if (cGame.field_0246 == null) {
                    (cGame.field_0246 = new class_0000()).method_0000(class_0001.method_0031(1), 0);
                }
                if (cGame.field_0244 == null) {
                    (cGame.field_0244 = new class_0000()).method_0000(class_0001.method_0031(2), 0);
                }
                class_0001.method_0028();
                break;
            }
            case 8: {
                class_0001.method_0024(5);
                if (cGame.field_0248 == null) {
                    (cGame.field_0248 = new class_0000()).method_0000(class_0001.method_0031(2), 0);
                }
                if (cGame.field_0253 == null) {
                    (cGame.field_0253 = new class_0000()).method_0000(class_0001.method_0031(1), 0);
                }
                if (cGame.field_0528 == null) {
                    (cGame.field_0528 = new class_0000()).method_0000(class_0001.method_0031(0), 0);
                }
                class_0001.method_0028();
                break;
            }
            case 9: {
                class_0001.method_0024(7);
                if (cGame.field_0249 == null) {
                    (cGame.field_0249 = new class_0000()).method_0000(class_0001.method_0031(1), 0);
                }
                if (cGame.field_0250 == null) {
                    (cGame.field_0250 = new class_0000()).method_0000(class_0001.method_0031(0), 0);
                }
                class_0001.method_0028();
                break;
            }
            case 10: {
                class_0001.method_0024(6);
                if (cGame.field_0247 == null) {
                    (cGame.field_0247 = new class_0000()).method_0000(class_0001.method_0031(0), 0);
                }
                class_0001.method_0028();
                method_0419(0);
                break;
            }
            case 11: {
                class_0001.method_0024(8);
                if (cGame.field_0251 == null) {
                    (cGame.field_0251 = new class_0000()).method_0000(class_0001.method_0031(0), 0);
                }
                if (cGame.field_0252 == null) {
                    (cGame.field_0252 = new class_0000()).method_0000(class_0001.method_0031(1), 0);
                }
                class_0001.method_0028();
                break;
            }
            case 12: {
                if (cGame.field_0248.method_0006()) {
                    cGame.field_0248.method_0001(0, 0, -1, -1, false);
                    cGame.field_0248.method_0001(1, 0, -1, -1, false);
                    cGame.field_0248.method_0005();
                    break;
                }
                break;
            }
            case 13: {
                if (cGame.field_0247.method_0006()) {
                    cGame.field_0247.method_0004(0, false);
                    break;
                }
                break;
            }
            case 14: {
                if (cGame.field_0245.method_0006()) {
                    cGame.field_0245.method_0004(0, false);
                    cGame.field_0246.method_0008(0, 0);
                    break;
                }
                break;
            }
            case 15: {
                if (cGame.field_0246.method_0006()) {
                    cGame.field_0246.method_0008(0, 3);
                    break;
                }
                break;
            }
            case 16:
            case 17:
            case 18: {
                if (cGame.field_0246.method_0006()) {
                    cGame.field_0246.method_0008(0, n - 16);
                    break;
                }
                break;
            }
            case 19: {
                if (cGame.field_0246.method_0006()) {
                    cGame.field_0246.method_0008(1, 0);
                    cGame.field_0246.method_0005();
                    break;
                }
                break;
            }
            case 20: {
                if (cGame.field_0252.method_0006()) {
                    cGame.field_0252.method_0001(1, 0, -1, -1, false);
                    cGame.field_0252.method_0001(0, 0, -1, -1, false);
                    cGame.field_0252.method_0005();
                    break;
                }
                break;
            }
            case 21: {
                if (cGame.field_0244.method_0006()) {
                    cGame.field_0244.method_0001(0, 0, -1, -1, false);
                    cGame.field_0244.method_0005();
                }
                if (cGame.field_0253.method_0006()) {
                    cGame.field_0253.method_0004(0, false);
                    break;
                }
                break;
            }
            case 22: {
                break;
            }
            case 23: {
                if (cGame.field_0249.method_0006()) {
                    cGame.field_0249.method_0001(0, 0, -1, -1, false);
                    break;
                }
                break;
            }
            case 24: {
                if (cGame.field_0249.method_0006()) {
                    for (int i = 0; i < 8; ++i) {
                        cGame.field_0249.method_0008(2 + i, 1);
                        cGame.field_0249.method_0008(2 + i, 2);
                        cGame.field_0249.method_0008(2 + i, 3);
                    }
                    cGame.field_0249.method_0005();
                    break;
                }
                break;
            }
            case 25: {
                if (cGame.field_0250.method_0006()) {
                    for (int j = 0; j < 4; ++j) {
                        cGame.field_0250.method_0008(j, 0);
                        cGame.field_0250.method_0008(j, 1);
                    }
                    break;
                }
                break;
            }
            case 26: {
                if (cGame.field_0250.method_0006()) {
                    cGame.field_0250.method_0008(4, 1);
                    cGame.field_0250.method_0008(5, 0);
                    cGame.field_0250.method_0008(6, 0);
                    cGame.field_0250.method_0008(7, 0);
                    cGame.field_0250.method_0005();
                    break;
                }
                break;
            }
            case 4: {
                if (cGame.field_0556) {
                    method_0402(513);
                }
                method_0402(258);
                method_0402(576);
                method_0403();
                break;
            }
            case 27: {
                if (cGame.field_0555 || cGame.field_0556) {
                    method_0291();
                    break;
                }
                break;
            }
            default: {
                return cGame.field_0198 = false;
            }
        }
        return true;
    }
    
    private static void method_0396() throws Exception {
        class_0001.method_0045(0);
        cGame.field_0236 = null;
        cGame.field_0237 = null;
        method_0349();
        method_0359();
        method_0292();
        method_0494();
        cGame.field_0244 = null;
        cGame.field_0245 = null;
        cGame.field_0246 = null;
        cGame.field_0249 = null;
        cGame.field_0250 = null;
        cGame.field_0251 = null;
        cGame.field_0252 = null;
        cGame.field_0248 = null;
        cGame.field_0528 = null;
    }
    
    private static void method_0397() {
        method_0349();
        method_0359();
        method_0292();
        try {
            class_0001.method_0045(0);
        }
        catch (final Throwable t) {}
        cGame.field_0236 = null;
        cGame.field_0237 = null;
        method_0404(513);
        cGame.field_0244 = null;
        cGame.field_0245 = null;
        cGame.field_0248 = null;
        cGame.field_0246 = null;
        cGame.field_0249 = null;
        cGame.field_0250 = null;
        cGame.field_0251 = null;
        cGame.field_0252 = null;
        cGame.field_0248 = null;
        cGame.field_0247 = null;
        cGame.field_0528 = null;
        cGame.field_0253 = null;
    }
    
    private static boolean method_0398(final int n) throws Exception {
        switch (n) {
            case 0: {
                cGame.field_0234 = null;
                cGame.field_0235 = null;
                break;
            }
            case 1: {
                cGame.field_0480 = new int[16];
                cGame.field_0481 = new int[16];
                cGame.field_0482 = new int[16];
                cGame.field_0238 = new class_0000[64];
                method_0208();
                if (method_0232(false)) {
                    method_0232(true);
                    break;
                }
                break;
            }
            case 2: {
                method_0402(513);
                method_0402(64);
                method_0402(64);
                method_0402(258);
                method_0402(64);
                method_0403();
                break;
            }
            case 3: {
                cGame.field_0459 = method_0328();
                break;
            }
            default: {
                return false;
            }
        }
        return true;
    }
    
    private static void method_0399() {
        final byte[] bytes = GloftRKRT.s_midlet.getAppProperty("MIDlet-Version").getBytes();
        final int length;
        final byte[] array = new byte[(length = cGame.field_0256[221].length) + bytes.length + 1];
        System.arraycopy(cGame.field_0256[221], 0, array, 0, length);
        array[length] = 32;
        System.arraycopy(bytes, 0, array, length + 1, bytes.length);
        cGame.field_0256[221] = array;
    }
    
    private static void method_0400(final int n, final int n2, final class_0002 class_0002) {
        try {
            class_0001.method_0024(19);
            class_0001.method_0025(6 + n2);
            class_0002.method_0160(0, 0, 0, true);
            class_0002.field_0066 = new short[6];
            class_0001.method_0026(1);
            class_0002.field_0066[0] = (short)class_0001.method_0032();
            class_0002.field_0066[1] = (short)class_0001.method_0032();
            class_0002.field_0118 = class_0001.method_0032();
            class_0002.field_0120 = (byte)class_0001.method_0032();
            class_0002.field_0121 = class_0001.method_0032();
            class_0002.field_0149 = (byte)class_0001.method_0032();
            for (int i = 0; i <= 3; ++i) {
                class_0002.field_0067[i] = ((byte)class_0001.method_0032() << 12) / 10;
            }
            for (int j = 0; j <= 3; ++j) {
                class_0002.field_0068[j] = (class_0001.method_0032() << 12) / 36;
                if (j >= 1 && class_0002.field_0060 == 1) {
                    if (cGame.field_0218[0] == 0) {
                        class_0002.field_0068[j] = 117 * class_0002.field_0068[j] >> 7;
                    }
                    else if (cGame.field_0218[0] == 2) {
                        class_0002.field_0068[j] = 131 * class_0002.field_0068[j] >> 7;
                    }
                    else {
                        class_0002.field_0068[j] = 126 * class_0002.field_0068[j] >> 7;
                    }
                    class_0002.field_0068[j] = (97 + (class_0002.field_0065 % 4 - 1) * 2 << 7) / 100 * class_0002.field_0068[j] >> 7;
                }
            }
            class_0002.field_0066[2] = (short)((class_0001.method_0032() * 10 << 12) / 1000);
            class_0002.field_0066[3] = (short)((class_0001.method_0032() * 10 << 12) / 1000);
            class_0002.field_0066[4] = (short)(class_0001.method_0032() * 100);
            class_0002.field_0066[5] = (short)(class_0001.method_0032() * 100);
            class_0002.field_0075 = class_0002.field_0066[5];
            class_0002.field_0094 = (short)(class_0001.method_0032() * 10);
            class_0002.field_0095 = (short)(class_0001.method_0032() * 10);
            class_0001.method_0025(0 + n);
            class_0002.field_0128 = (byte)class_0001.method_0032();
            class_0002.field_0119 = class_0001.method_0032();
            class_0002.field_0129 = (byte)class_0001.method_0032();
            class_0002.field_0122 = class_0001.method_0032();
            class_0001.method_0028();
        }
        catch (final Exception ex) {}
    }
    
    private static void method_0401() {
        if (cGame.field_0255 == null) {
            cGame.field_0255 = new byte[3][];
        }
        try {
            class_0001.method_0024(16);
            for (int i = 0; i < 3; ++i) {
                class_0001.method_0025(i);
                final int method_0033 = class_0001.method_0033();
                cGame.field_0255[i] = new byte[class_0001.method_0033() + 1];
                for (int j = 0; j < 3; ++j) {
                    class_0001.method_0033();
                }
                for (int k = 0; k < cGame.field_0255[i].length; ++k) {
                    cGame.field_0255[i][k] = 0;
                }
                for (int l = 0; l < method_0033; ++l) {
                    cGame.field_0255[i][class_0001.method_0033()] = (byte)l;
                }
            }
            class_0001.method_0028();
        }
        catch (final Exception ex) {}
        cGame.field_0557 = new int[3];
        for (int n = 0; n < 3; ++n) {
            cGame.field_0557[n] = 0;
        }
        cGame.field_0558 = new int[3];
        for (int n2 = 0; n2 < 3; ++n2) {
            cGame.field_0558[n2] = 0;
        }
        cGame.field_0243 = new class_0000[3];
    }
    
    private static void method_0402(final int n) {
        final int method_0405 = method_0405(n);
        cGame.field_0558[method_0405] |= (n & 0x7E0);
    }
    
    private static void method_0403() throws Exception {
        try {
            class_0001.method_0024(16);
            for (int i = 0; i < 3; ++i) {
                if (cGame.field_0558[i] != 0) {
                    (cGame.field_0243[i] = new class_0000()).method_0000(class_0001.method_0031(3 + i), 0);
                    cGame.field_0243[i].field_0032 = cGame.field_0255[i];
                    final int n = cGame.field_0558[i];
                    for (int j = 0; j < cGame.field_0559[i].length; ++j) {
                        if ((cGame.field_0559[i][j] & n) != 0x0) {
                            cGame.field_0243[i].method_0001(j, 0, -1, -1, false);
                        }
                    }
                    cGame.field_0243[i].method_0005();
                    cGame.field_0557[i] = n;
                }
                cGame.field_0558[i] = 0;
            }
        }
        catch (final Exception ex) {}
        class_0001.method_0028();
    }
    
    private static void method_0404(int method_0405) {
        method_0405 = method_0405(method_0405);
        cGame.field_0243[method_0405] = null;
    }
    
    private static int method_0405(final int n) {
        return n & 0xFFFFF81F;
    }
    
    private static int method_0406(final int n) {
        final int method_0405 = method_0405(n);
        final int n2 = n & 0x7E0;
        for (int i = 0; i < cGame.field_0559[method_0405].length; ++i) {
            if ((cGame.field_0559[method_0405][i] & n2) != 0x0) {
                return i;
            }
        }
        return -1;
    }
    
    private static void method_0407(final int n) {
        cGame.field_0426[n] = true;
    }
    
    private static void method_0408(final int n, final int n2) throws Exception {
        (cGame.field_0238[n] = new class_0000()).method_0000(class_0001.method_0031(n2), 0);
    }
    
    private static void method_0409(final int n) {
        cGame.field_0238[n] = null;
    }
    
    private static void method_0410() {
        if (cGame.field_0426 != null) {
            for (int i = 0; i < cGame.field_0426.length; ++i) {
                if (cGame.field_0426[i]) {
                    method_0409(i);
                }
            }
        }
    }
    
    private static int method_0411(final int n) {
        if (n == 100) {
            return 20;
        }
        if (n == 102) {
            return 18;
        }
        if (n == 103) {
            return 21;
        }
        if (n == 105) {
            return 19;
        }
        return -1;
    }
    
    private static boolean method_0412(final class_0002 class_0002, final int n) {
        return class_0002.field_0129 == n;
    }
    
    private static boolean method_0413(final int n) throws Exception {
        System.gc();
        switch (n) {
            case 0: {
                cGame.field_0198 = false;
                method_0396();
                method_0420(false);
                return true;
            }
            case 1: {
                if (cGame.field_0239 == null) {
                    cGame.field_0239 = new int[4900];
                    class_0000.field_0001 = cGame.field_0239;
                }
                method_0419(cGame.field_0560 = method_0421(0));
                cGame.field_0200 = true;
                return true;
            }
            case 23: {
                method_0419(cGame.field_0560 = method_0421(1));
                cGame.field_0200 = true;
                return true;
            }
            case 2: {
                method_0232(true);
                return true;
            }
            case 3: {
                class_0001.method_0024(17);
                return true;
            }
            case 4: {
                class_0001.method_0044(5 + cGame.field_0218[4]);
                return true;
            }
            case 5: {
                class_0001.method_0044(1);
                return true;
            }
            case 6: {
                class_0001.method_0044(2);
                return true;
            }
            case 7: {
                class_0001.method_0044(3);
                return true;
            }
            case 8: {
                class_0001.method_0044(4);
                return true;
            }
            case 9: {
                method_0508();
                class_0001.method_0028();
                return true;
            }
            case 10: {
                cGame.field_0419 = cGame.field_0218[7];
                cGame.field_0418 = new long[2];
                cGame.field_0426 = new boolean[64];
                return true;
            }
            case 11: {
                method_0440(cGame.field_0218[4], cGame.field_0218[5], false);
                return true;
            }
            case 13: {
                cGame.field_0288 = new Image[cGame.field_0273.length - 3];
                class_0001.method_0024(1);
                for (int i = 0; i < cGame.field_0288.length; ++i) {
                    cGame.field_0288[i] = class_0001.method_0037(cGame.field_0273[3 + i]);
                }
                for (int j = 0; j < cGame.field_0276; ++j) {
                    cGame.field_0277[j] = class_0001.method_0037(cGame.field_0274[j]);
                }
                class_0001.method_0028();
                cGame.field_0273 = null;
                cGame.field_0274 = null;
                return true;
            }
            case 12: {
                method_0442();
                return true;
            }
            case 14: {
                method_0441(false);
                return true;
            }
            case 15: {
                if (cGame.field_0218[5] == 3) {
                    cGame.field_0420 = 1;
                }
                else {
                    cGame.field_0420 = 4;
                }
                final byte b = cGame.field_0218[3];
                int n2 = cGame.field_0218[2];
                cGame.field_0411 = new class_0002(0);
                cGame.field_0411.field_0065 = 0;
                method_0400(n2, b, cGame.field_0411);
                if (cGame.field_0420 > 0) {
                    cGame.field_0412 = new class_0002[cGame.field_0420];
                    for (int k = 0; k < cGame.field_0412.length; ++k) {
                        n2 = (n2 + 1) % 6;
                        cGame.field_0412[k] = new class_0002(1);
                        cGame.field_0412[k].field_0065 = k + 1;
                        method_0400(n2, 0, cGame.field_0412[k]);
                    }
                }
                else {
                    cGame.field_0412 = null;
                }
                cGame.field_0409 = new class_0002[cGame.field_0420 + 1];
                cGame.field_0410 = new int[cGame.field_0420 + 1];
                cGame.field_0409[0] = cGame.field_0411;
                for (int l = 1; l < cGame.field_0420 + 1; ++l) {
                    cGame.field_0409[l] = cGame.field_0412[l - 1];
                }
                cGame.field_0413 = new class_0002[15];
                for (int n3 = 0; n3 < 15; ++n3) {
                    cGame.field_0413[n3] = new class_0002(2);
                }
                cGame.field_0415 = new class_0002[6];
                for (int n4 = 0; n4 < 6; ++n4) {
                    cGame.field_0415[n4] = new class_0002(3);
                }
                return true;
            }
            case 16: {
                for (int n5 = 0; n5 < cGame.field_0409.length; ++n5) {
                    final int method_0411;
                    if ((method_0411 = method_0411(cGame.field_0409[n5].field_0129)) != -1) {
                        method_0407(method_0411);
                    }
                }
                method_0407(12);
                method_0407(62);
                method_0407(15);
                method_0407(11);
                method_0407(9);
                if ((cGame.field_0275 & 0x3) > 0) {
                    method_0407(13);
                }
                if ((cGame.field_0275 & 0x30) != 0x0) {
                    method_0407(14);
                }
                if (cGame.field_0589 == 3) {
                    method_0407(56);
                }
                cGame.field_0588 = true;
                method_0407(16);
                method_0407(17);
                method_0407(10);
                method_0407(22);
                if (cGame.field_0218[5] == 3) {
                    method_0407(26);
                }
                for (int n6 = 0; n6 < cGame.field_0409.length; ++n6) {
                    method_0407(cGame.field_0409[n6].field_0119);
                    method_0407(cGame.field_0409[n6].field_0118);
                    if (cGame.field_0409[n6].field_0120 != -1) {
                        method_0407(cGame.field_0409[n6].field_0120);
                    }
                }
                if (cGame.field_0239 == null) {
                    cGame.field_0239 = new int[4900];
                    class_0000.field_0001 = cGame.field_0239;
                    return true;
                }
                return true;
            }
            case 24: {
                final int[] array = new int[4];
                cGame.field_0327 = new class_0000();
                class_0001.method_0024(9);
                cGame.field_0327.method_0000(class_0001.method_0031(cGame.field_0326), 0);
                class_0001.method_0028();
                cGame.field_0327.method_0012(array, 0, 0, 0, 0, 32, 0, 0);
                final int[] array2 = array;
                final int n7 = 0;
                array2[n7] >>= 8;
                final int[] array3 = array;
                final int n8 = 1;
                array3[n8] >>= 8;
                final int[] array4 = array;
                final int n9 = 2;
                array4[n9] >>= 8;
                final int[] array5 = array;
                final int n10 = 3;
                array5[n10] >>= 8;
                cGame.field_0329 = array[2] - array[0];
                return true;
            }
            case 26: {
                cGame.field_0238[cGame.field_0411.field_0118].method_0001(cGame.field_0411.field_0121, 0, -1, -1, false);
                cGame.field_0238[cGame.field_0411.field_0119].method_0001(cGame.field_0411.field_0122, 0, -1, -1, false);
                if (cGame.field_0411.field_0120 != -1) {
                    cGame.field_0238[cGame.field_0411.field_0120].method_0004(0, false);
                }
                cGame.field_0238[12].method_0004(0, false);
                cGame.field_0238[62].method_0004(0, false);
                cGame.field_0238[17].method_0004(0, false);
                cGame.field_0238[15].method_0004(cGame.field_0218[5], false);
                cGame.field_0238[15].method_0019(cGame.field_0218[5]);
                return true;
            }
            case 27: {
                if (method_0412(cGame.field_0411, 100)) {
                    cGame.field_0238[20].method_0004(0, false);
                }
                boolean b2 = false;
                if (method_0412(cGame.field_0411, 103)) {
                    b2 = true;
                }
                if (b2) {
                    cGame.field_0238[21].method_0004(0, false);
                    return true;
                }
                return true;
            }
            case 25: {
                method_0441(true);
                return true;
            }
            case 28: {
                if (cGame.field_0218[5] == 3) {
                    final int[] array7;
                    final int[] array6 = array7 = new int[] { 0 };
                    array6[0] = 1;
                    method_0447(3, 26, array7, array7.length, 5, cGame.field_0307, true);
                    cGame.field_0238[26].method_0004(0, false);
                }
                final int[] array8;
                (array8 = new int[3])[0] = 5;
                array8[1] = 19;
                array8[2] = 20;
                if (cGame.field_0412 != null) {
                    method_0423(12, array8);
                }
                if (cGame.field_0412 != null) {
                    final int[] array10;
                    final int[] array9 = array10 = new int[] { 0 };
                    array9[0] = 5;
                    method_0422(8, array10);
                    method_0424(16, array10);
                    int field_0119 = -1;
                    if (cGame.field_0411.field_0129 == 104) {
                        field_0119 = cGame.field_0411.field_0119;
                    }
                    if (field_0119 != -1) {
                        method_0447(4, field_0119, array10, array10.length, 4, cGame.field_0307, true);
                    }
                    if (cGame.field_0412 != null) {
                        for (int n11 = 0; n11 < cGame.field_0412.length; ++n11) {
                            if (cGame.field_0412[n11].field_0118 != cGame.field_0411.field_0118) {
                                method_0409(cGame.field_0412[n11].field_0118);
                            }
                            if (cGame.field_0412[n11].field_0119 != cGame.field_0411.field_0119) {
                                method_0409(cGame.field_0412[n11].field_0119);
                            }
                        }
                    }
                }
                cGame.field_0238[cGame.field_0411.field_0118].method_0005();
                cGame.field_0238[cGame.field_0411.field_0119].method_0005();
                cGame.field_0238[cGame.field_0411.field_0118].method_0019(cGame.field_0411.field_0121);
                cGame.field_0238[cGame.field_0411.field_0119].method_0019(cGame.field_0411.field_0122);
                return true;
            }
            case 29: {
                method_0418();
                final int[] array12;
                final int[] array11 = array12 = new int[] { 0 };
                array11[0] = 3;
                method_0447(2, 12, array12, array12.length, 4, cGame.field_0307, true);
                return true;
            }
            case 30: {
                cGame.field_0238[11].method_0004(0, false);
                cGame.field_0238[9].method_0004(0, false);
                cGame.field_0238[9].method_0019(0);
                if ((cGame.field_0275 & 0x3) > 0) {
                    cGame.field_0238[13].method_0004((cGame.field_0275 & 0x3) - 1, false);
                    cGame.field_0238[13].method_0019((cGame.field_0275 & 0x3) - 1);
                }
                if ((cGame.field_0275 & 0x30) != 0x0) {
                    cGame.field_0238[14].method_0004(((cGame.field_0275 & 0x30) >> 4) - 1, false);
                    cGame.field_0238[14].method_0019(((cGame.field_0275 & 0x30) >> 4) - 1);
                }
                if (cGame.field_0589 == 3) {
                    cGame.field_0238[56].method_0004(0, false);
                    return true;
                }
                return true;
            }
            case 31: {
                cGame.field_0198 = false;
                cGame.field_0238[10].method_0004(0, false);
                cGame.field_0238[22].method_0004(0, false);
                cGame.field_0327.method_0004(0, false);
                return true;
            }
            case 32: {
                method_0426();
                method_0404(0);
                method_0402(64);
                method_0403();
                class_0000.field_0001 = null;
                cGame.field_0239 = null;
                method_0425(1);
                return true;
            }
            case 33: {
                method_0528();
                method_0542();
                cGame.field_0367 = new int[8];
                cGame.field_0368 = new int[10];
                cGame.field_0369 = new int[10];
                cGame.field_0370 = new int[10];
                cGame.field_0371 = new int[8];
                cGame.field_0372 = new int[8];
                cGame.field_0373 = new int[8];
                cGame.field_0374 = new int[8];
                cGame.field_0375 = new int[9];
                cGame.field_0376 = new int[9];
                cGame.field_0377 = new short[8];
                cGame.field_0378 = new class_0002[8][15];
                cGame.field_0380 = new int[9];
                cGame.field_0381 = new int[9];
                cGame.field_0382 = new int[9];
                cGame.field_0383 = new int[9];
                cGame.field_0384 = new int[9];
                cGame.field_0402 = new int[8];
                cGame.field_0403 = new int[8];
                cGame.field_0404 = new int[8];
                cGame.field_0405 = new int[8];
                cGame.field_0406 = new int[8];
                cGame.field_0421 = new int[5][2];
                cGame.field_0422 = new short[40][2];
                cGame.field_0208 = new byte[15];
                return true;
            }
            case 34: {
                method_0510();
                return true;
            }
            case 17: {
                cGame.field_0408 = 0;
                break;
            }
        }
        if (n >= 34) {
            return cGame.field_0198 = false;
        }
        class_0001.method_0024(10 + n - 17);
        int n12 = 10;
        if (n == 22) {
            n12 = 64 - cGame.field_0408;
        }
        for (int n13 = 0; n13 < n12; ++n13) {
            if (cGame.field_0426[cGame.field_0408]) {
                method_0408(cGame.field_0408, n13);
            }
            ++cGame.field_0408;
        }
        class_0001.method_0028();
        return true;
    }
    
    private static void method_0414() {
        cGame.field_0274 = null;
        if (cGame.field_0277 != null) {
            for (int i = 0; i < cGame.field_0277.length; ++i) {
                cGame.field_0277[i] = null;
            }
            cGame.field_0277 = null;
        }
        cGame.field_0278 = null;
        cGame.field_0279 = null;
        cGame.field_0280 = null;
        cGame.field_0283 = null;
        cGame.field_0281 = null;
        cGame.field_0282 = null;
        cGame.field_0284 = null;
        cGame.field_0285 = null;
        cGame.field_0286 = null;
        cGame.field_0287 = null;
    }
    
    private static void method_0415() {
        if (cGame.field_0288 != null) {
            for (int i = 0; i < cGame.field_0288.length; ++i) {
                cGame.field_0288[i] = null;
            }
            cGame.field_0288 = null;
        }
        cGame.field_0293 = null;
        cGame.field_0295 = null;
        cGame.field_0291 = null;
        cGame.field_0292 = null;
        cGame.field_0289 = null;
        cGame.field_0290 = null;
        cGame.field_0296 = null;
    }
    
    private static void method_0416() {
        cGame.field_0297 = null;
        cGame.field_0298 = null;
        cGame.field_0299 = null;
        cGame.field_0300 = null;
        cGame.field_0301 = null;
    }
    
    private static void method_0417() throws Exception {
        method_0410();
        class_0001.method_0045(5 + cGame.field_0218[4]);
        class_0001.method_0045(1);
        class_0001.method_0045(2);
        class_0001.method_0045(3);
        class_0001.method_0045(4);
        if (cGame.field_0240 != null) {
            for (int i = 0; i < cGame.field_0240.length; ++i) {
                if (cGame.field_0240[i] != null) {
                    for (int j = 0; j < cGame.field_0240[i].length; ++j) {
                        cGame.field_0240[i][j] = null;
                    }
                    cGame.field_0240[i] = null;
                }
            }
            cGame.field_0240 = null;
        }
        if (cGame.field_0241 != null) {
            for (int k = 0; k < cGame.field_0241.length; ++k) {
                if (cGame.field_0241[k] != null) {
                    for (int l = 0; l < cGame.field_0241[k].length; ++l) {
                        if (cGame.field_0241[k][l] != null) {
                            for (int n = 0; n < cGame.field_0241[k][l].length; ++n) {
                                if (cGame.field_0241[k][l][n] != null) {
                                    cGame.field_0241[k][l][n] = null;
                                }
                            }
                            cGame.field_0241[k][l] = null;
                        }
                    }
                    cGame.field_0241[k] = null;
                }
            }
            cGame.field_0241 = null;
        }
        cGame.field_0324 = null;
        cGame.field_0325 = null;
        method_0414();
        method_0415();
        method_0416();
        cGame.field_0273 = null;
        cGame.field_0274 = null;
        cGame.field_0426 = null;
        cGame.field_0367 = null;
        cGame.field_0368 = null;
        cGame.field_0369 = null;
        cGame.field_0370 = null;
        cGame.field_0371 = null;
        cGame.field_0372 = null;
        cGame.field_0373 = null;
        cGame.field_0374 = null;
        cGame.field_0375 = null;
        cGame.field_0376 = null;
        cGame.field_0377 = null;
        cGame.field_0380 = null;
        if (cGame.field_0378 != null) {
            for (int n2 = 0; n2 < cGame.field_0378.length; ++n2) {
                if (cGame.field_0378[n2] != null) {
                    for (int n3 = 0; n3 < cGame.field_0378[n2].length; ++n3) {
                        cGame.field_0378[n2][n3] = null;
                    }
                    cGame.field_0378[n2] = null;
                }
            }
            cGame.field_0378 = null;
        }
        cGame.field_0381 = null;
        cGame.field_0382 = null;
        cGame.field_0383 = null;
        cGame.field_0384 = null;
        cGame.field_0402 = null;
        cGame.field_0403 = null;
        cGame.field_0404 = null;
        cGame.field_0405 = null;
        cGame.field_0406 = null;
        cGame.field_0319 = null;
        cGame.field_0320 = null;
        cGame.field_0322 = null;
        cGame.field_0323 = null;
        cGame.field_0321 = null;
        cGame.field_0386 = null;
        cGame.field_0387 = null;
        cGame.field_0388 = null;
        cGame.field_0389 = null;
        cGame.field_0353 = null;
        cGame.field_0354 = null;
        cGame.field_0355 = null;
        cGame.field_0356 = null;
        cGame.field_0357 = null;
        cGame.field_0358 = null;
        if (cGame.field_0352 != null) {
            for (int n4 = 0; n4 < cGame.field_0352.length; ++n4) {
                cGame.field_0352[n4] = null;
            }
            cGame.field_0352 = null;
        }
        cGame.field_0361 = null;
        cGame.field_0362 = null;
        cGame.field_0363 = null;
        cGame.field_0364 = null;
        cGame.field_0365 = null;
        if (cGame.field_0330 != null) {
            for (int n5 = 0; n5 < cGame.field_0330.length; ++n5) {
                if (cGame.field_0330[n5] != null) {
                    for (int n6 = 0; n6 < cGame.field_0330[n5].length; ++n6) {
                        cGame.field_0330[n5][n6] = null;
                    }
                    cGame.field_0330[n5] = null;
                }
            }
            cGame.field_0330 = null;
        }
        cGame.field_0332 = null;
        cGame.field_0333 = null;
        cGame.field_0334 = null;
        cGame.field_0335 = null;
        cGame.field_0338 = null;
        cGame.field_0339 = null;
        cGame.field_0336 = null;
        cGame.field_0337 = null;
        cGame.field_0351 = null;
        if (cGame.field_0350 != null) {
            for (int n7 = 0; n7 < cGame.field_0350.length; ++n7) {
                if (cGame.field_0350[n7] != null) {
                    for (int n8 = 0; n8 < cGame.field_0350[n7].length; ++n8) {
                        cGame.field_0350[n7][n8] = null;
                    }
                    cGame.field_0350[n7] = null;
                }
            }
            cGame.field_0350 = null;
        }
        cGame.field_0421 = null;
        cGame.field_0422 = null;
        if (cGame.field_0412 != null) {
            cGame.field_0412 = null;
        }
        cGame.field_0410 = null;
        if (cGame.field_0411 != null) {
            cGame.field_0411 = null;
        }
        if (cGame.field_0409 != null) {
            for (int n9 = 0; n9 < cGame.field_0409.length; ++n9) {
                if (cGame.field_0409[n9] != null) {
                    cGame.field_0409[n9].method_0161();
                    cGame.field_0409[n9] = null;
                }
            }
            cGame.field_0409 = null;
        }
        if (cGame.field_0428 != null) {
            for (int n10 = 0; n10 < cGame.field_0428.length; ++n10) {
                if (cGame.field_0428[n10] != null) {
                    cGame.field_0428[n10].method_0161();
                    cGame.field_0428[n10] = null;
                }
            }
        }
        cGame.field_0428 = null;
        if (cGame.field_0413 != null) {
            for (int n11 = 0; n11 < cGame.field_0413.length; ++n11) {
                if (cGame.field_0413[n11] != null) {
                    cGame.field_0413[n11].method_0161();
                    cGame.field_0413[n11] = null;
                }
            }
            cGame.field_0413 = null;
        }
        if (cGame.field_0415 != null) {
            for (int n12 = 0; n12 < cGame.field_0415.length; ++n12) {
                if (cGame.field_0415[n12] != null) {
                    cGame.field_0415[n12].method_0161();
                    cGame.field_0415[n12] = null;
                }
            }
            cGame.field_0415 = null;
        }
        method_0494();
        cGame.field_0418 = null;
        cGame.field_0423 = null;
        cGame.field_0424 = null;
        cGame.field_0208 = null;
        method_0531();
        method_0426();
        method_0461();
        System.gc();
    }
    
    private static void method_0418() {
        final int[] array;
        (array = new int[4])[0] = 0;
        array[2] = 2;
        array[1] = 1;
        array[3] = 3;
        method_0447(1, 16, array, array.length, 3, cGame.field_0307, true);
        method_0409(16);
        if (method_0412(cGame.field_0411, 105)) {
            final int[] array2;
            (array2 = new int[4])[0] = 0;
            array2[1] = 1;
            array2[2] = 2;
            array2[3] = 3;
            method_0447(5, 19, array2, array2.length, 3, cGame.field_0307, true);
            method_0409(19);
        }
        if (!method_0412(cGame.field_0411, 102)) {
            return;
        }
        final int[] array3;
        (array3 = new int[2])[0] = 0;
        array3[1] = 1;
        method_0447(6, 18, array3, array3.length, 3, cGame.field_0307, true);
        method_0409(18);
    }
    
    private static void method_0419(final int n) {
        if (cGame.field_0261 == null) {
            try {
                class_0001.method_0024(6);
                (cGame.field_0261 = new class_0000()).method_0000(class_0001.method_0031(1), 0);
                class_0001.method_0028();
            }
            catch (final Exception ex) {}
        }
        int n2 = -1;
        final int[] array = new int[7];
        for (int i = 0; i < 7; ++i) {
            array[i] = -1;
        }
        cGame.field_0257 = new byte[7][];
        (cGame.field_0258 = new int[3])[0] = -1;
        cGame.field_0258[1] = -1;
        cGame.field_0258[2] = -1;
        switch (n) {
            case 0: {
                n2 = 182;
                array[0] = 180;
                array[1] = 181;
                array[2] = 179;
                array[3] = 177;
                break;
            }
            case 1: {
                n2 = 182;
                array[0] = 180;
                array[1] = 181;
                array[2] = 178;
                array[3] = 176;
                array[4] = 181;
                break;
            }
            case 2: {
                n2 = 182;
                array[0] = 180;
                array[1] = 181;
                array[2] = 175;
                array[3] = 171;
                array[4] = 173;
                array[5] = 172;
                array[6] = 174;
                break;
            }
            case 3: {
                n2 = 183;
                array[0] = 160;
                array[cGame.field_0258[0] = 1] = 161;
                cGame.field_0258[1] = 6;
                break;
            }
            case 4: {
                n2 = 183;
                array[0] = 162;
                cGame.field_0258[0] = 2;
                array[1] = 163;
                cGame.field_0258[1] = 4;
                array[2] = 164;
                cGame.field_0258[2] = 3;
                break;
            }
            case 5: {
                n2 = 184;
                array[0] = 165;
                array[3] = 99;
                cGame.field_0258[0] = 0;
                array[1] = 166;
                array[4] = 100;
                cGame.field_0258[1] = 0;
                array[2] = 169;
                array[5] = 103;
                cGame.field_0258[2] = 0;
                break;
            }
            case 6: {
                n2 = 184;
                array[0] = 168;
                array[3] = 102;
                cGame.field_0258[0] = 0;
                array[1] = 167;
                array[4] = 101;
                cGame.field_0258[1] = 0;
                array[2] = 170;
                array[5] = 104;
                cGame.field_0258[2] = 0;
                break;
            }
        }
        cGame.field_0259 = method_0231(cGame.field_0256[n2]);
        for (int j = 0; j < 7; ++j) {
            if (array[j] != -1) {
                cGame.field_0257[j] = method_0231(cGame.field_0256[array[j]]);
            }
            else {
                cGame.field_0257[j] = null;
            }
        }
    }
    
    private static void method_0420(final boolean b) {
        cGame.field_0259 = null;
        cGame.field_0257 = null;
        cGame.field_0258 = null;
        if (b) {
            cGame.field_0261 = null;
        }
    }
    
    private static int method_0421(final int n) {
        cGame.field_0225 %= 10;
        int n2;
        if (cGame.field_0225 < 6) {
            if (cGame.field_0225 % 2 == 0) {
                n2 = 0 + n % 2;
            }
            else {
                n2 = 2;
            }
        }
        else if (cGame.field_0225 < 8) {
            n2 = 3 + n % 2;
        }
        else {
            n2 = 5 + n % 2;
        }
        if (cGame.field_0561 >= 0) {
            n2 = cGame.field_0561;
        }
        return n2;
    }
    
    private static void method_0422(int field_0099, final int[] array) {
        int field_100 = field_0099;
        for (int i = 0; i < cGame.field_0412.length; ++i) {
            boolean b = false;
            for (int j = 0; j < i; ++j) {
                if (cGame.field_0412[i].field_0119 == cGame.field_0412[j].field_0119 && cGame.field_0412[i].field_0122 == cGame.field_0412[j].field_0122) {
                    b = true;
                    field_100 = cGame.field_0412[j].field_0099;
                    break;
                }
            }
            if (!b) {
                cGame.field_0238[cGame.field_0412[i].field_0119].method_0019(cGame.field_0412[i].field_0122);
                if (cGame.field_0412[i].field_0102 == 104) {
                    method_0447(4, cGame.field_0412[i].field_0119, array, array.length, 4, cGame.field_0307, true);
                    cGame.field_0412[i].field_0099 = 4;
                }
                else {
                    method_0447(field_0099, cGame.field_0412[i].field_0119, array, array.length, 4, cGame.field_0307, true);
                    cGame.field_0412[i].field_0099 = field_0099;
                }
                ++field_0099;
            }
            else {
                cGame.field_0412[i].field_0099 = field_100;
            }
        }
    }
    
    private static void method_0423(int field_0100, final int[] array) {
        int field_101 = field_0100;
        for (int i = 0; i < cGame.field_0412.length; ++i) {
            boolean b = false;
            for (int j = 0; j < i; ++j) {
                if (cGame.field_0412[i].field_0118 == cGame.field_0412[j].field_0118 && cGame.field_0412[i].field_0121 == cGame.field_0412[j].field_0121) {
                    b = true;
                    field_101 = cGame.field_0412[j].field_0100;
                    break;
                }
            }
            if (!b) {
                cGame.field_0238[cGame.field_0412[i].field_0118].method_0019(cGame.field_0412[i].field_0121);
                method_0447(field_0100, cGame.field_0412[i].field_0118, array, array.length, 4, cGame.field_0307, true);
                cGame.field_0412[i].field_0100 = field_0100;
                ++field_0100;
            }
            else {
                cGame.field_0412[i].field_0100 = field_101;
            }
        }
    }
    
    private static void method_0424(int field_0101, final int[] array) {
        int field_102 = field_0101;
        for (int i = 0; i < cGame.field_0412.length; ++i) {
            if (cGame.field_0412[i].field_0120 != -1) {
                boolean b = false;
                for (int j = 0; j < i; ++j) {
                    if (cGame.field_0412[i].field_0120 == cGame.field_0412[j].field_0120) {
                        b = true;
                        field_102 = cGame.field_0412[j].field_0101;
                        break;
                    }
                }
                if (!b) {
                    method_0447(field_0101, cGame.field_0412[i].field_0120, array, array.length, 4, cGame.field_0307, true);
                    cGame.field_0412[i].field_0101 = field_0101;
                    ++field_0101;
                }
                else {
                    cGame.field_0412[i].field_0101 = field_102;
                }
            }
        }
    }
    
    private static void method_0425(final int n) {
        byte b;
        if ((b = cGame.field_0218[1]) >= 6) {
            b = 0;
        }
        try {
            class_0001.method_0024(18);
            class_0001.method_0025(2 * b + n);
            final int method_0035;
            cGame.field_0256 = new byte[method_0035 = class_0001.method_0035()][];
            int n2 = 0;
            for (int i = 0; i < method_0035; ++i) {
                final int method_36 = class_0001.method_0035();
                cGame.field_0256[i] = new byte[method_36 - n2];
                n2 = method_36;
            }
            for (int j = 0; j < method_0035; ++j) {
                class_0001.method_0030(cGame.field_0256[j], 0, cGame.field_0256[j].length);
            }
            class_0001.method_0028();
        }
        catch (final Exception ex) {}
        if (n == 0) {
            method_0399();
            cGame.field_0260 = method_0231(cGame.field_0256[10]);
        }
    }
    
    private static void method_0426() {
        if (cGame.field_0256 != null) {
            for (int i = 0; i < cGame.field_0256.length; ++i) {
                cGame.field_0256[i] = null;
            }
            cGame.field_0256 = null;
        }
    }
    
    private static void method_0427() throws Exception {
        cGame.field_0390 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
        cGame.field_0391 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
        cGame.field_0392 = class_0001.method_0032();
        cGame.field_0393 = class_0001.method_0032();
    }
    
    private static void method_0428() throws Exception {
        cGame.field_0394 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
        cGame.field_0395 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
        cGame.field_0396 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
        cGame.field_0397 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
        cGame.field_0398 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
        cGame.field_0401 = class_0001.method_0033();
        cGame.field_0400 = class_0001.method_0033();
        cGame.field_0399 = class_0001.method_0033();
    }
    
    private static void method_0429() throws Exception {
        cGame.field_0276 = class_0001.method_0032();
        if (cGame.field_0276 > 0) {
            cGame.field_0274 = new int[cGame.field_0276];
            cGame.field_0277 = new Image[cGame.field_0276];
            cGame.field_0278 = new int[cGame.field_0276];
            cGame.field_0280 = new boolean[cGame.field_0276];
            cGame.field_0279 = new int[cGame.field_0276];
            cGame.field_0283 = new short[cGame.field_0276];
            cGame.field_0281 = new int[cGame.field_0276];
            cGame.field_0282 = new int[cGame.field_0276];
            cGame.field_0284 = new byte[cGame.field_0276];
            cGame.field_0285 = new short[cGame.field_0276];
            cGame.field_0286 = new short[cGame.field_0276];
            cGame.field_0287 = new boolean[cGame.field_0276];
            for (int i = 0; i < cGame.field_0276; ++i) {
                cGame.field_0274[i] = class_0001.method_0032();
                cGame.field_0284[i] = (byte)class_0001.method_0032();
                cGame.field_0279[i] = (short)class_0001.method_0033();
                cGame.field_0283[i] = (short)class_0001.method_0033();
                cGame.field_0282[i] = 4096 / (short)class_0001.method_0033();
                cGame.field_0285[i] = (short)class_0001.method_0033();
                cGame.field_0286[i] = (short)class_0001.method_0033();
            }
        }
    }
    
    private static void method_0430(final int n) throws Exception {
        cGame.field_0293 = new short[n];
        cGame.field_0295 = new byte[n];
        cGame.field_0291 = new int[n];
        cGame.field_0292 = new int[n];
        cGame.field_0289 = new int[n];
        cGame.field_0290 = new int[n];
        for (int i = 0; i < n; ++i) {
            cGame.field_0273[3 + i] = class_0001.method_0032();
            cGame.field_0293[i] = (short)class_0001.method_0033();
            cGame.field_0295[i] = (byte)class_0001.method_0032();
            cGame.field_0291[i] = 4096 / class_0001.method_0033();
            cGame.field_0292[i] = 4096 / class_0001.method_0033();
        }
    }
    
    private static void method_0431() throws Exception {
        final int method_0032;
        cGame.field_0297 = new byte[method_0032 = class_0001.method_0032()][cGame.field_0317];
        for (int i = 0; i < method_0032; ++i) {
            for (int j = 0; j < cGame.field_0317; ++j) {
                cGame.field_0297[i][j] = (byte)class_0001.method_0032();
            }
        }
    }
    
    private static void method_0432() throws Exception {
        final int method_0032;
        cGame.field_0296 = new int[method_0032 = class_0001.method_0032()][];
        for (int i = 0; i < method_0032; ++i) {
            final int method_33 = class_0001.method_0032();
            cGame.field_0296[i] = new int[method_33 * 2];
            int n = 0;
            for (int j = 0; j < method_33; ++j) {
                cGame.field_0296[i][n++] = (short)class_0001.method_0033();
                cGame.field_0296[i][n++] = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
            }
        }
    }
    
    private static void method_0433() throws Exception {
        final int method_0032;
        cGame.field_0298 = new byte[method_0032 = class_0001.method_0032()];
        cGame.field_0299 = new short[method_0032];
        cGame.field_0300 = new short[method_0032];
        cGame.field_0301 = new byte[method_0032];
        for (int i = 0; i < method_0032; ++i) {
            cGame.field_0298[i] = (byte)class_0001.method_0032();
            cGame.field_0299[i] = (short)class_0001.method_0032();
            cGame.field_0300[i] = (short)class_0001.method_0032();
            cGame.field_0301[i] = (byte)class_0001.method_0032();
        }
    }
    
    private static void method_0434() throws Exception {
        cGame.field_0385 = class_0001.method_0033();
        if (cGame.field_0385 != 0) {
            cGame.field_0386 = new short[cGame.field_0385];
            cGame.field_0387 = new short[cGame.field_0385];
            cGame.field_0388 = new byte[cGame.field_0385];
            cGame.field_0389 = new short[cGame.field_0385][];
            for (int i = 0; i < cGame.field_0385; ++i) {
                cGame.field_0386[i] = (short)class_0001.method_0033();
                cGame.field_0387[i] = (short)class_0001.method_0033();
                cGame.field_0388[i] = (byte)class_0001.method_0032();
                final int method_0032 = class_0001.method_0032();
                cGame.field_0389[i] = new short[method_0032];
                for (int j = 0; j < method_0032; ++j) {
                    cGame.field_0389[i][j] = (short)class_0001.method_0033();
                }
            }
        }
    }
    
    private static void method_0435() throws Exception {
        int n = 0;
        cGame.field_0349 = (short)class_0001.method_0033();
        if (cGame.field_0349 > 0) {
            cGame.field_0350 = new short[cGame.field_0349][][];
            cGame.field_0351 = new int[cGame.field_0349];
            for (short n2 = 0; n2 < cGame.field_0349; ++n2) {
                cGame.field_0350[n2] = new short[(byte)class_0001.method_0032()][];
                cGame.field_0351[n2] = class_0001.method_0033();
                for (int i = 0; i < cGame.field_0350[n2].length; ++i) {
                    final byte b;
                    if ((b = (byte)class_0001.method_0032()) == 0) {
                        n = 4;
                    }
                    else if (b == 1) {
                        n = 5;
                    }
                    else if (b == 5) {
                        n = 7;
                    }
                    else if (b == 2) {
                        n = 7;
                    }
                    else if (b == 3) {
                        n = 5;
                    }
                    (cGame.field_0350[n2][i] = new short[n])[0] = b;
                    for (int j = 1; j < cGame.field_0350[n2][i].length; ++j) {
                        if (b == 0) {
                            cGame.field_0350[n2][i][0 + j] = (short)class_0001.method_0032();
                        }
                        else {
                            cGame.field_0350[n2][i][0 + j] = (short)class_0001.method_0033();
                        }
                    }
                }
            }
        }
    }
    
    private static void method_0436() throws Exception {
        cGame.field_0324 = new byte[cGame.field_0317];
        cGame.field_0325 = new byte[cGame.field_0317];
        cGame.field_0326 = class_0001.method_0032();
        cGame.field_0328 = ((class_0001.method_0032() & 0x1) != 0x0);
        cGame.field_0324[0] = (byte)class_0001.method_0032();
        cGame.field_0325[0] = (byte)class_0001.method_0032();
        byte b = cGame.field_0324[0];
        byte b2 = cGame.field_0325[0];
        for (int i = 1; i < cGame.field_0317; ++i) {
            final byte b4;
            final byte b3 = (byte)((b4 = (byte)class_0001.method_0032()) & 0xFFFFFF80);
            byte b5 = (byte)((b4 & 0x38) >> 3);
            if (b3 != 0) {
                b5 *= -1;
            }
            cGame.field_0324[i] = (byte)(b + b5);
            b = cGame.field_0324[i];
            final byte b6 = (byte)(b4 & 0x40);
            byte b7 = (byte)(b4 & 0x7);
            if (b6 != 0) {
                b7 *= -1;
            }
            cGame.field_0325[i] = (byte)(b2 + b7);
            b2 = cGame.field_0325[i];
        }
    }
    
    private static void method_0437() throws Exception {
        final int method_0033;
        if ((method_0033 = class_0001.method_0033()) > 0) {
            cGame.field_0353 = new int[method_0033];
            cGame.field_0354 = new int[method_0033];
            cGame.field_0355 = new short[method_0033];
            cGame.field_0356 = new byte[method_0033];
            cGame.field_0352 = new short[method_0033][];
            cGame.field_0357 = new short[method_0033];
            cGame.field_0358 = new byte[method_0033];
            for (int i = 0; i < method_0033; ++i) {
                final byte b = (byte)class_0001.method_0032();
                final byte b2 = (byte)class_0001.method_0032();
                final short n = (byte)class_0001.method_0032();
                if (b != -1 || b2 != -1) {
                    (cGame.field_0352[i] = new short[3])[0] = b;
                    cGame.field_0352[i][1] = b2;
                    cGame.field_0352[i][2] = n >= 0 ? n : 0;
                }
                cGame.field_0353[i] = class_0001.method_0033();
                cGame.field_0354[i] = class_0001.method_0033();
                cGame.field_0355[i] = (short)class_0001.method_0033();
                cGame.field_0356[i] = (byte)class_0001.method_0032();
                cGame.field_0357[i] = (short)class_0001.method_0033();
                cGame.field_0358[i] = (byte)class_0001.method_0032();
            }
        }
        cGame.field_0241 = new Image[18 + method_0033][][];
        cGame.field_0240 = new byte[18 + method_0033][][];
    }
    
    private static void method_0438() throws Exception {
        cGame.field_0359 = (short)class_0001.method_0033();
        if (cGame.field_0359 > 0) {
            cGame.field_0361 = new byte[cGame.field_0359];
            cGame.field_0362 = new short[cGame.field_0359];
            for (short n = 0; n < cGame.field_0359; ++n) {
                cGame.field_0361[n] = (byte)class_0001.method_0032();
                cGame.field_0362[n] = (short)(1 * class_0001.method_0033());
            }
        }
        cGame.field_0360 = (short)class_0001.method_0033();
        if (cGame.field_0360 > 0) {
            cGame.field_0363 = new short[cGame.field_0360];
            cGame.field_0365 = new int[cGame.field_0360];
            for (short n2 = 0; n2 < cGame.field_0360; ++n2) {
                cGame.field_0363[n2] = (short)class_0001.method_0033();
                if (cGame.field_0218[5] == 2 && (cGame.field_0363[n2] & 0x7000) == 0x6000) {
                    cGame.field_0365[n2] = 12288;
                }
                if (cGame.field_0218[5] == 3 && (cGame.field_0363[n2] & 0x7000) == 0x6000) {
                    cGame.field_0365[n2] = 12288;
                }
            }
            cGame.field_0364 = new short[cGame.field_0317];
            for (int i = 0; i < cGame.field_0317; ++i) {
                cGame.field_0364[i] = (short)class_0001.method_0033();
            }
        }
    }
    
    private static void method_0439() throws Exception {
        cGame.field_0331 = (byte)class_0001.method_0032();
        cGame.field_0332 = new byte[2][cGame.field_0331];
        cGame.field_0333 = new short[cGame.field_0331];
        cGame.field_0334 = new byte[3][cGame.field_0331];
        cGame.field_0335 = new short[3][cGame.field_0331];
        cGame.field_0336 = new int[cGame.field_0331];
        cGame.field_0337 = new int[cGame.field_0331];
        cGame.field_0338 = new byte[cGame.field_0331];
        cGame.field_0339 = new short[cGame.field_0331];
        for (byte b = 0; b < cGame.field_0331; ++b) {
            cGame.field_0333[b] = (short)class_0001.method_0033();
            cGame.field_0332[0][b] = (byte)class_0001.method_0032();
            cGame.field_0332[1][b] = (byte)class_0001.method_0032();
            cGame.field_0334[0][b] = (byte)class_0001.method_0032();
            cGame.field_0335[0][b] = (short)class_0001.method_0033();
            cGame.field_0334[1][b] = (byte)class_0001.method_0032();
            cGame.field_0335[1][b] = (short)class_0001.method_0033();
            cGame.field_0334[2][b] = (byte)class_0001.method_0032();
            cGame.field_0335[2][b] = (short)class_0001.method_0033();
            cGame.field_0339[b] = (short)class_0001.method_0033();
            cGame.field_0338[b] = (byte)class_0001.method_0032();
            cGame.field_0336[b] = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
            cGame.field_0337[b] = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
        }
    }
    
    private static void method_0440(final int n, final int n2, final boolean b) {
        try {
            class_0001.method_0024(22 + n);
            class_0001.method_0025((n2 == 1) ? 1 : 0);
            cGame.field_0317 = class_0001.method_0033();
            cGame.field_0318 = (cGame.field_0419 + 1 << 9) * cGame.field_0317;
            cGame.field_0319 = new int[cGame.field_0317];
            cGame.field_0320 = new int[cGame.field_0317];
            cGame.field_0322 = new byte[cGame.field_0317];
            cGame.field_0323 = new short[cGame.field_0317];
            cGame.field_0321 = new byte[cGame.field_0317];
            for (int i = 0; i < cGame.field_0317; ++i) {
                cGame.field_0319[i] = ((byte)class_0001.method_0029() << 11) / 360;
                cGame.field_0320[i] = ((byte)class_0001.method_0029() << 11) / 360;
                cGame.field_0321[i] = (byte)class_0001.method_0029();
                cGame.field_0322[i] = (byte)class_0001.method_0029();
                cGame.field_0323[i] = (short)class_0001.method_0033();
            }
            cGame.field_0429 = (byte)class_0001.method_0032();
            method_0436();
            if (b) {
                class_0001.method_0028();
                return;
            }
            cGame.field_0275 = class_0001.method_0032();
            final int method_0032 = class_0001.method_0032();
            cGame.field_0273 = new int[3 + method_0032];
            class_0001.method_0032();
            class_0001.method_0032();
            class_0001.method_0032();
            class_0001.method_0032();
            cGame.field_0305 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
            class_0001.method_0032();
            class_0001.method_0032();
            class_0001.method_0032();
            cGame.field_0306 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
            cGame.field_0307 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
            cGame.field_0308 = class_0001.method_0033();
            cGame.field_0273[2] = class_0001.method_0033();
            cGame.field_0213 = class_0001.method_0032() * 1000;
            cGame.field_0589 = class_0001.method_0032();
            cGame.field_0294 = ((class_0001.method_0032() & 0x1) != 0x0);
            cGame.field_0311 = class_0001.method_0033();
            cGame.field_0312 = class_0001.method_0033();
            class_0001.method_0032();
            class_0001.method_0032();
            class_0001.method_0032();
            class_0001.method_0032();
            class_0001.method_0032();
            class_0001.method_0032();
            cGame.field_0313 = (byte)class_0001.method_0032();
            cGame.field_0314 = cGame.field_0311 * 16 / 100;
            cGame.field_0315 = (cGame.field_0311 - cGame.field_0314) * 2 / cGame.field_0313;
            cGame.field_0316 = -(cGame.field_0311 - cGame.field_0314);
            cGame.field_0309 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
            cGame.field_0310 = (0xFF000000 | class_0001.method_0032() << 16 | (class_0001.method_0032() & 0xFF) << 8 | (class_0001.method_0032() & 0xFF));
            cGame.field_0617 = (class_0001.method_0032() != 0);
            if ((cGame.field_0275 & 0x4) != 0x0) {
                method_0427();
            }
            method_0428();
            method_0434();
            method_0429();
            method_0430(method_0032);
            method_0431();
            method_0432();
            method_0433();
            method_0437();
            method_0435();
            method_0438();
            method_0439();
            if (n2 == 3) {
                cGame.field_0428 = new class_0002[cGame.field_0429];
                for (int j = 0; j < cGame.field_0429; ++j) {
                    cGame.field_0428[j] = new class_0002(7);
                    final byte field_0115 = (byte)class_0001.method_0032();
                    final short field_116 = (short)class_0001.method_0033();
                    cGame.field_0428[j].field_0115 = field_0115;
                    cGame.field_0428[j].field_0116 = field_116;
                    cGame.field_0428[j].method_0160(field_0115, 0, field_116, false);
                    cGame.field_0428[j].field_0065 = -1;
                    cGame.field_0428[j].field_0094 = 150;
                    cGame.field_0428[j].field_0095 = 150;
                }
            }
            else {
                class_0001.method_0026(cGame.field_0429 * 3);
            }
            class_0001.method_0028();
        }
        catch (final Exception ex) {}
    }
    
    private static void method_0441(final boolean b) {
        final int[] array = new int[5];
        for (int i = 0; i < cGame.field_0352.length; ++i) {
            if (cGame.field_0352[i] != null) {
                final short n = cGame.field_0352[i][0];
                final short n2 = cGame.field_0352[i][1];
                final short n3 = cGame.field_0352[i][2];
                if (cGame.field_0218[5] != 2 || n != 23) {
                    if (cGame.field_0218[5] != 3 || n != 23) {
                        if (b && (cGame.field_0355[i] & 0x80) != 0x0) {
                            int n4;
                            if ((cGame.field_0355[i] & 0x40) != 0x0) {
                                n4 = cGame.field_0306;
                            }
                            else {
                                n4 = cGame.field_0307;
                            }
                            final int n5 = (cGame.field_0356[i] & 0xE0) >> 5;
                            array[0] = n2;
                            for (int j = 1; j < n5; ++j) {
                                array[j] = array[j - 1] + 1;
                            }
                            for (int k = n5; k < 5; ++k) {
                                array[k] = 0;
                            }
                            cGame.field_0238[n].method_0019(n3);
                            method_0447(18 + i, n, array, n5, 3, n4, true);
                        }
                        else {
                            method_0407(n);
                        }
                    }
                }
            }
        }
        if (b) {
            for (int l = 0; l < cGame.field_0352.length; ++l) {
                if (cGame.field_0352[l] != null) {
                    final short n6 = cGame.field_0352[l][0];
                    final short n7 = cGame.field_0352[l][2];
                    if (cGame.field_0218[5] != 2 || n6 != 23) {
                        if (cGame.field_0218[5] != 3 || n6 != 23) {
                            if ((cGame.field_0355[l] & 0x80) != 0x0) {
                                method_0409(n6);
                            }
                            else {
                                cGame.field_0238[n6].method_0019(n7);
                                cGame.field_0238[n6].method_0004(n7, false);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private static void method_0442() {
        try {
            class_0001.method_0024(2);
            final int method_0027;
            final int[] array = new int[method_0027 = class_0001.method_0027()];
            for (int i = 0; i < method_0027; ++i) {
                array[i] = -1;
            }
            int n = 0;
            for (byte b = 0; b < cGame.field_0331; ++b) {
                for (int j = 0; j < cGame.field_0332.length; ++j) {
                    final byte b2 = cGame.field_0332[j][b];
                    if (array[b2] == -1) {
                        array[b2] = b;
                        ++n;
                    }
                }
            }
            for (int k = 0; k < method_0027; ++k) {
                array[k] = -1;
            }
            cGame.field_0330 = new Image[n][32];
            final int[] array2 = new int[n];
            int n2 = 0;
            for (byte b3 = 0; b3 < cGame.field_0331; ++b3) {
                for (int l = 0; l < cGame.field_0332.length; ++l) {
                    final byte b4 = cGame.field_0332[l][b3];
                    if (array[b4] == -1) {
                        array[b4] = 0;
                        method_0444(b4, cGame.field_0330[n2], 40, 418, 2, cGame.field_0305, cGame.field_0306, cGame.field_0273[2], 418);
                        array2[n2] = b4;
                        ++n2;
                    }
                }
            }
            for (byte b5 = 0; b5 < cGame.field_0331; ++b5) {
                for (int n3 = 0; n3 < cGame.field_0332.length; ++n3) {
                    for (int n4 = 0; n4 < n; ++n4) {
                        if (array2[n4] == cGame.field_0332[n3][b5]) {
                            cGame.field_0332[n3][b5] = (byte)n4;
                            break;
                        }
                    }
                }
            }
            class_0001.method_0028();
        }
        catch (final Exception ex) {}
    }
    
    private static int method_0443(final int n, final int n2, final int n3) {
        int i = 16711680;
        int n4 = n2 & 0xFF000000;
        if (n3 <= 0) {
            return n2;
        }
        if (n3 >= 256) {
            return n;
        }
        while (i > 0) {
            n4 |= ((n & i) * n3 + (n2 & i) * (256 - n3) >> 8 & i);
            i >>= 8;
        }
        return n4;
    }
    
    private static void method_0444(final int n, final Image[] array, final int n2, final int n3, final int n4, final int n5, final int n6, final int n7, final int n8) {
        int n9 = 0;
        int i = n2;
        final class_0000 class_0000 = new class_0000();
        try {
            class_0000.method_0000(class_0001.method_0031(n), 0);
        }
        catch (final Throwable t) {}
        final int[] method_0018 = class_0000.method_0018(0, 0);
        final int[] array2 = new int[n3 * n4];
        while (i <= n3) {
            int n10 = 0;
            int n11 = 0;
            if (i > n8) {
                n10 = (i - n8 << 8) / (n3 - n8);
                n11 = n5;
            }
            else if (i <= n7) {
                n10 = (i - n7 << 8) / (n2 - n7);
                n11 = n6;
            }
            int n12 = ((15 * ((i << 16) / 176) >> 16) - 1) % 16;
            array[n9++] = method_0445(method_0018, array2, i, n12, 2, n11, n10);
            i += 12;
            n12 += 2;
            if (n12 >= 16) {
                continue;
            }
        }
    }
    
    private static Image method_0445(final int[] array, final int[] array2, final int n, final int n2, final int n3, final int n4, final int n5) {
        Image rgbImage = null;
        try {
            final int n6 = 32768 / n;
            for (int i = 0; i < n3; ++i) {
                int j;
                for (j = n2 + i; j >= 16; j -= 16) {}
                int n7 = 64 * j << 8;
                final int n8 = i * n;
                for (int k = 0; k < n >> 1; ++k) {
                    int method_0443 = array[n7 >> 8];
                    if (((n7 >> 8) + 1) % 64 != 0) {
                        method_0443 = method_0443(array[(n7 >> 8) + 1], method_0443, n7 & 0xFF);
                    }
                    array2[n8 + (n - k - 1)] = (array2[n8 + k] = method_0443(n4, method_0443, n5));
                    n7 += n6;
                }
            }
            rgbImage = Image.createRGBImage(array2, n, 2, true);
        }
        catch (final Exception ex) {}
        return rgbImage;
    }
    
    private static void method_0446() {
        if (cGame.field_0219[5] == 0) {
            return;
        }
        method_0449(cGame.field_0179, 0, 25, 176, 153);
        method_0225(cGame.field_0256[24], 513, 88, 31, 17, 0);
        for (int i = 0; i < field_0409.length; ++i) {
            if (cGame.field_0219[5 + i] != 0) {
                final int n = 52 + cGame.field_0219[0 + i] * 21 + 5;
                if (field_0409[i].field_0060 == 0) {
                    cGame.field_0179.setColor(16711680);
                    method_0216(cGame.field_0179, 0, n - 10, 176, 20);
                }
                method_0220(null);
                method_0222(cGame.field_0219[0 + i] + 1, false);
                method_0225(cGame.field_0437, 513, 25, n, 6, 0);
                cGame.field_0238[9].method_0015(cGame.field_0179, field_0409[i].field_0128, 55, n, 0, 0, 0);
                int n2 = 64;
                if (field_0409[i].field_0060 == 0) {
                    n2 = 513;
                }
                method_0220(null);
                method_0223(cGame.field_0219[5 + i], true);
                method_0225(cGame.field_0437, n2, 95, n, 6, 0);
            }
        }
        if (cGame.field_0221 > 12288L && cGame.field_0233 > 1228) {
            method_0225(cGame.field_0256[25], 64, 88, 165, 3, 0);
        }
    }
    
    private static void method_0447(final int n, final int n2, final int[] array, final int n3, final int n4, final int n5, final boolean b) {
        if (cGame.field_0242 == null) {
            cGame.field_0242 = new byte[30];
        }
        for (int i = 0; i < 30; ++i) {
            cGame.field_0242[i] = -1;
        }
        final int[] array2 = new int[4];
        final class_0000 class_0000 = cGame.field_0238[n2];
        cGame.field_0240[n] = new byte[n3][];
        cGame.field_0241[n] = new Image[n3][];
        for (int j = 0; j < n3; ++j) {
            cGame.field_0240[n][j] = new byte[n4 << 1];
            cGame.field_0241[n][j] = new Image[n4];
        }
        int n7;
        int n6 = n7 = 0;
        for (int k = 0; k < n3; ++k) {
            class_0000.method_0012(array2, array[k], 0, 0, 0, 32, 0, 0);
            final int[] array3 = array2;
            final int n8 = 0;
            array3[n8] >>= 8;
            final int[] array4 = array2;
            final int n9 = 1;
            array4[n9] >>= 8;
            final int[] array5 = array2;
            final int n10 = 2;
            array5[n10] >>= 8;
            final int[] array6 = array2;
            final int n11 = 3;
            array6[n11] >>= 8;
            if (array2[2] - array2[0] > n7) {
                n7 = array2[2] - array2[0];
            }
            if (array2[3] - array2[1] > n6) {
                n6 = array2[3] - array2[1];
            }
        }
        final Image image;
        final Graphics graphics;
        (graphics = (image = Image.createImage(n7, n6)).getGraphics()).getDisplayColor(16711935);
        for (int l = 0; l < n3; ++l) {
            class_0000.method_0012(array2, array[l], 0, 0, 0, 32, 0, 0);
            final int[] array7 = array2;
            final int n12 = 0;
            array7[n12] >>= 8;
            final int[] array8 = array2;
            final int n13 = 1;
            array8[n13] >>= 8;
            final int[] array9 = array2;
            final int n14 = 2;
            array9[n14] >>= 8;
            final int[] array10 = array2;
            final int n15 = 3;
            array10[n15] >>= 8;
            final int n16 = array2[2] - array2[0];
            final int n17 = array2[3] - array2[1];
            graphics.setColor(16711935);
            method_0216(graphics, 0, 0, n16, n17);
            class_0000.method_0014(graphics, array[l], 0, -array2[0], -array2[1], 0, 0, 0);
            final int[] array11 = new int[n16 * n17];
            image.getRGB(cGame.field_0239, 0, n16, 0, 0, n16, n17);
            final int n18 = (4096 - cGame.field_0308) * n4 / 4096;
            for (int n19 = 0; n19 < n4; ++n19) {
                final int n20 = (n19 + 1 << 12) / n4;
                int n21 = n16 * n20 >> 12;
                int n22 = n17 * n20 >> 12;
                if (n21 < 1) {
                    n21 = 1;
                }
                if (n22 < 1) {
                    n22 = 1;
                }
                cGame.field_0240[n][l][n19 << 1] = (byte)(array2[0] * n20 >> 12);
                cGame.field_0240[n][l][(n19 << 1) + 1] = (byte)(array2[1] * n20 >> 12);
                int n23;
                if (n19 >= n18) {
                    n23 = 0;
                }
                else {
                    final int n24 = (n18 - n19 << 8) / n18;
                    n23 = (n24 * n24 >> 8) * 192 >> 8;
                }
                final int n25 = (n5 & 0xFF0000) >> 16;
                final int n26 = (n5 & 0xFF00) >> 8;
                final int n27 = n5 & 0xFF;
                final int n28 = 255 - n23;
                if (class_0000.field_0009[array[l]] == 1) {
                    final byte b2 = (byte)(class_0000.method_0011(array[l], 0) & 0xFF);
                    if (cGame.field_0242[b2] >= 0) {
                        cGame.field_0241[n][l] = cGame.field_0241[n][cGame.field_0242[b2]];
                        continue;
                    }
                    if (n19 == n4 - 1) {
                        cGame.field_0242[b2] = (byte)(l & 0xFF);
                    }
                }
                final int n29 = 16777216 / n20;
                for (int n30 = 0; n30 < n22; ++n30) {
                    for (int n31 = 0; n31 < n21; ++n31) {
                        int n32 = ((n30 - (n22 >> 1)) * n29 >> 12) + (n17 >> 1);
                        int n33;
                        if ((n33 = ((n31 - (n21 >> 1)) * n29 >> 12) + (n16 >> 1)) < 0) {
                            n33 = 0;
                        }
                        if (n33 >= n16) {
                            n33 = n16 - 1;
                        }
                        if (n32 < 0) {
                            n32 = 0;
                        }
                        if (n32 >= n17) {
                            n32 = n17 - 1;
                        }
                        int n34;
                        if (((n34 = cGame.field_0239[n33 + n32 * n16]) & 0xFFFFFF) == 0xFF00FF) {
                            n34 = 16711935;
                        }
                        else if (b && n23 != 0) {
                            n34 = ((n34 & 0xFF000000) | ((n34 & 0xFF0000) >> 16) * n28 + n25 * n23 >> 8 << 16 | ((n34 & 0xFF00) >> 8) * n28 + n26 * n23 >> 8 << 8 | (n34 & 0xFF) * n28 + n27 * n23 >> 8);
                        }
                        array11[n31 + n30 * n21] = n34;
                    }
                }
                cGame.field_0241[n][l][n19] = Image.createRGBImage(array11, n21, n22, true);
            }
        }
    }
    
    private static void method_0448() {
        method_0449(cGame.field_0179, 0, 25, 176, 153);
    }
    
    private static void method_0449(final Graphics graphics, final int n, final int n2, final int n3, final int n4) {
        graphics.setClip(n - cGame.field_0568, n2 - cGame.field_0569, n3, n4);
    }
    
    private static void method_0450(final Graphics graphics, final int n, final int n2, final int n3, final int n4) {
        graphics.clipRect(n - cGame.field_0568, n2 - cGame.field_0569, n3, n4);
    }
    
    static void method_0451(final int n, final int rioh, final int field_565, final int field_566) {
        if (cGame.field_0563 <= 0 || cGame.field_0567 <= field_566) {
            cGame.field_0562 = n;
            cGame.field_0564 = rioh;
            cGame.field_0565 = field_565;
            cGame.field_0567 = field_566;
            cGame.field_0566 = 1;
            cGame.field_0563 = n;
        }
    }
    
    static void method_0452() {
        cGame.field_0563 = 0;
        method_0454();
    }
    
    private static void method_0453(final int n) {
        if (cGame.field_0563 > 0) {
            final int n2 = (cGame.field_0563 * cGame.field_0567 << 12) / cGame.field_0562;
            method_0455((cGame.field_0564 * n2 >> 12) * cGame.field_0566, (cGame.field_0565 * n2 >> 12) * cGame.field_0566);
            cGame.field_0566 = -cGame.field_0566;
            cGame.field_0563 -= n;
            if (cGame.field_0563 <= 0) {
                method_0454();
            }
        }
    }
    
    private static void method_0454() {
        method_0455(0, 0);
    }
    
    private static void method_0455(final int n, final int field_569) {
        cGame.field_0179.translate(n - cGame.field_0568, field_569 - cGame.field_0569);
        cGame.field_0568 = n;
        cGame.field_0569 = field_569;
    }
    
    private static void method_0456() {
        for (int i = 0; i < 5; ++i) {
            cGame.field_0421[i][0] = class_0001.method_0039(0, 2048);
            cGame.field_0421[i][1] = class_0001.method_0039(0, 100);
        }
    }
    
    private static void method_0457() {
        if (cGame.field_0411.field_0070 <= 0) {
            return;
        }
        if (!cGame.field_0411.field_0109 && (cGame.field_0411.field_0110 != 4 || cGame.field_0411.field_0070 <= 0) && (cGame.field_0411.field_0073 <= 15 || (cGame.field_0411.field_0061 & 0x4) != 0x0)) {
            return;
        }
        if (cGame.field_0411.field_0110 == 4 || (cGame.field_0411.field_0108 && cGame.field_0411.field_0070 > cGame.field_0411.field_0068[1]) || (cGame.field_0411.field_0110 == 3 && ((cGame.field_0411.field_0111 <= 9625 && cGame.field_0411.field_0111 > 9216) || (cGame.field_0411.field_0111 <= 2662 && cGame.field_0411.field_0111 > 2253)))) {
            cGame.field_0179.setColor(16777215);
            for (int i = 0; i < 5; ++i) {
                final short n = class_0001.field_0047[512 - cGame.field_0421[i][0] & 0x7FF];
                final short n2 = class_0001.field_0047[cGame.field_0421[i][0] & 0x7FF];
                final int n3 = cGame.field_0421[i][1] + 20;
                cGame.field_0179.drawLine(88 + (n * n3 >> 12), 116 + (n2 * n3 >> 12), 88 + (n * (n3 + 67) >> 12), 116 + (n2 * (n3 + 41) >> 12));
            }
        }
    }
    
    private static void method_0458() {
        for (int i = 0; i < 40; ++i) {
            cGame.field_0422[i][0] = (short)class_0001.method_0039(0, 2048);
            cGame.field_0422[i][1] = (short)class_0001.method_0039(0, 60);
        }
    }
    
    private static void method_0459(final int n, final int n2) {
        final int field_0111 = cGame.field_0411.field_0111;
        if (cGame.field_0411.field_0110 == 3 && field_0111 <= 9625 && field_0111 > 6963) {
            method_0449(cGame.field_0179, 0, 25, 176, 153);
            method_0450(cGame.field_0179, 1, 26, 174, 151);
            cGame.field_0179.setColor(16777215);
            for (int i = 0; i < 40; ++i) {
                final short n3 = class_0001.field_0047[512 - cGame.field_0422[i][0] & 0x7FF];
                final short n4 = class_0001.field_0047[cGame.field_0422[i][0] & 0x7FF];
                final short n5 = cGame.field_0422[i][1];
                cGame.field_0179.drawLine(n + (n3 * n5 >> 12), n2 + (n4 * n5 >> 12), n + (n3 * (n5 + 20) >> 12), n2 + (n4 * (n5 + 20) >> 12));
            }
        }
    }
    
    private static void method_0460() {
        if (cGame.field_0218[5] == 3) {
            cGame.field_0571 = 2;
            cGame.field_0570 = new boolean[cGame.field_0571];
            cGame.field_0205 = new int[cGame.field_0571];
            cGame.field_0206 = new int[cGame.field_0571];
            for (int i = 0; i < cGame.field_0571; ++i) {
                cGame.field_0570[i] = false;
                cGame.field_0205[cGame.field_0409[i].field_0124] = i;
            }
            cGame.field_0206[0] = 79;
            cGame.field_0206[1] = 136;
            return;
        }
        cGame.field_0571 = 5;
        cGame.field_0205 = new int[cGame.field_0571];
        cGame.field_0206 = new int[cGame.field_0571];
        cGame.field_0570 = new boolean[5];
        cGame.field_0203 = 3;
        cGame.field_0572 = 0;
        cGame.field_0573 = -1;
        cGame.field_0575 = (cGame.field_0574 = -1);
        for (int j = 0; j < cGame.field_0571; ++j) {
            cGame.field_0205[cGame.field_0409[j].field_0124] = j;
            cGame.field_0570[j] = false;
        }
        cGame.field_0204 = false;
        method_0462();
    }
    
    private static void method_0461() {
        cGame.field_0205 = null;
        cGame.field_0206 = null;
        cGame.field_0570 = null;
    }
    
    private static void method_0462() {
        for (int i = 0; i < cGame.field_0571; ++i) {
            cGame.field_0206[i] = 68 + i * 24;
        }
    }
    
    private static void method_0463() {
        final int n = cGame.field_0205[cGame.field_0201];
        for (int i = cGame.field_0201; i > cGame.field_0202; --i) {
            cGame.field_0205[i] = cGame.field_0205[i - 1];
        }
        cGame.field_0205[cGame.field_0202] = n;
        cGame.field_0204 = true;
    }
    
    private static void method_0464() {
        boolean b = false;
        final class_0002 field_410 = cGame.field_0411;
        if (cGame.field_0218[5] != 3 && cGame.field_0203 == 3) {
            for (int i = 0; i < cGame.field_0571; ++i) {
                if (cGame.field_0205[field_0409[i].field_0124] != i) {
                    cGame.field_0201 = field_0409[i].field_0124;
                    for (int j = 0; j < cGame.field_0571; ++j) {
                        if (cGame.field_0205[j] == i) {
                            cGame.field_0202 = j;
                            break;
                        }
                    }
                    if (cGame.field_0201 < cGame.field_0202) {
                        final int field_411 = cGame.field_0202;
                        cGame.field_0202 = cGame.field_0201;
                        cGame.field_0201 = field_411;
                    }
                    method_0463();
                    break;
                }
            }
        }
        for (int k = 0; k < field_0409.length; ++k) {
            final class_0002 class_0002 = field_0409[k];
            if (cGame.field_0570[k] || class_0002.field_0090 == 5 || class_0002.field_0090 == 6 || class_0002.field_0090 == 9) {
                cGame.field_0570[k] = true;
                b = true;
            }
        }
        final boolean b2;
        if (!(b2 = (!cGame.field_0200 && !cGame.field_0204 && cGame.field_0203 == 3)) || b) {
            cGame.field_0204 = false;
            if (cGame.field_0218[5] != 3) {
                method_0462();
            }
            method_0449(cGame.field_0179, 0, 0, 176, 25);
            if (!b2) {
                cGame.field_0238[15].method_0015(cGame.field_0179, 0, 88, 0, 0, 0, 0);
                method_0449(cGame.field_0179, 0, 0, 176, 24);
            }
            if (b2) {
                for (int l = 0; l < cGame.field_0571; ++l) {
                    if (cGame.field_0570[cGame.field_0205[l]]) {
                        method_0449(cGame.field_0179, cGame.field_0206[l] - 12 - 1, 0, 25, 25);
                        cGame.field_0238[15].method_0015(cGame.field_0179, 0, 88, 0, 0, 0, 0);
                    }
                }
            }
            if (cGame.field_0218[5] == 3) {
                method_0449(cGame.field_0179, 0, 0, 176, 50);
                cGame.field_0238[15].method_0015(cGame.field_0179, 2, 79, 0, 0, 0, 0);
            }
            else {
                cGame.field_0238[15].method_0015(cGame.field_0179, 2, 68 + cGame.field_0411.field_0124 * 24, 0, 0, 0, 0);
            }
            method_0449(cGame.field_0179, 0, 0, 176, 50);
            if (cGame.field_0218[5] == 3) {
                for (int n = 0; n < field_0409.length; ++n) {
                    int n2;
                    int n3;
                    if (field_0409[n].field_0060 == 0) {
                        n2 = 79;
                        n3 = 116;
                    }
                    else {
                        n2 = 136;
                        n3 = 173;
                    }
                    method_0449(cGame.field_0179, n3 - 20, 8, 20, 10);
                    cGame.field_0238[15].method_0015(cGame.field_0179, 0, 88, 0, 0, 0, 0);
                    method_0449(cGame.field_0179, 0, 0, 176, 50);
                    int field_412 = field_0409[n].field_0128;
                    if (field_0409[n].field_0111 > 0 && field_0409[n].field_0110 == 2) {
                        field_412 = 5;
                    }
                    cGame.field_0238[9].method_0015(cGame.field_0179, field_412, n2, 13, 0, 0, 0);
                    if (field_0409[n].field_0090 == 5 || field_0409[n].field_0090 == 6 || field_0409[n].field_0090 == 9) {
                        method_0449(cGame.field_0179, n2 - 12 - 1, 0, 25, 25);
                        class_0002.method_0114(cGame.field_0238[62], 0, n2, 13, cGame.field_0343[field_0409[n].field_0090] - field_0409[n].field_0091, cGame.field_0344[field_0409[n].field_0090]);
                        method_0449(cGame.field_0179, 0, 0, 176, 50);
                    }
                    method_0220(null);
                    method_0222(field_0409[n].field_0115, false);
                    method_0225(cGame.field_0437, 64, n3, 13, 10, 0);
                }
            }
            else {
                for (int n4 = 0; n4 < field_0409.length; ++n4) {
                    if (!b2 || cGame.field_0570[cGame.field_0205[n4]]) {
                        final class_0002 class_3;
                        if ((class_3 = field_0409[cGame.field_0205[n4]]).field_0090 != 5 && class_3.field_0090 != 6 && class_3.field_0090 != 9) {
                            cGame.field_0570[cGame.field_0205[n4]] = false;
                        }
                        int field_413 = class_3.field_0128;
                        if (class_3.field_0111 > 0 && class_3.field_0110 == 2) {
                            field_413 = 5;
                        }
                        cGame.field_0238[9].method_0015(cGame.field_0179, field_413, cGame.field_0206[n4], 12, 0, 0, 0);
                        if (cGame.field_0570[cGame.field_0205[n4]]) {
                            method_0449(cGame.field_0179, cGame.field_0206[n4] - 12 - 1, 0, 25, 25);
                            class_0002.method_0114(cGame.field_0238[62], 0, cGame.field_0206[n4], 12, cGame.field_0343[class_3.field_0090] - class_3.field_0091, cGame.field_0344[class_3.field_0090]);
                            method_0449(cGame.field_0179, 0, 0, 176, 50);
                        }
                    }
                }
            }
            final int max = Math.max(Math.min(cGame.field_0411.field_0126, cGame.field_0419), 0);
            method_0220(null);
            method_0222(max + 1, true);
            method_0224('/');
            method_0222(cGame.field_0419 + 1, true);
            method_0225(cGame.field_0437, 513, 29, 13, 10, 0);
        }
        final int field_414 = field_410.field_0102;
        int field_415 = field_410.field_0102;
        if (cGame.field_0200 || cGame.field_0411.field_0124 != cGame.field_0411.field_0125) {
            if (!cGame.field_0200) {
                method_0449(cGame.field_0179, 12, 178, 37, 30);
            }
            else {
                method_0449(cGame.field_0179, 0, 178, 176, 30);
            }
            cGame.field_0238[15].method_0015(cGame.field_0179, 7, 88, 178, 0, 0, 0);
        }
        if (cGame.field_0411.field_0126 <= cGame.field_0419) {
            if (field_414 != -1) {
                if (cGame.field_0200 || cGame.field_0574 != field_414 || cGame.field_0575 != field_410.field_0104) {
                    cGame.field_0574 = field_415;
                    cGame.field_0575 = field_410.field_0104;
                    if (field_414 > 5) {
                        field_415 = 5;
                    }
                    if (field_410.field_0102 == 0 && field_410.field_0104 > 1) {
                        field_415 = 6;
                    }
                    method_0449(cGame.field_0179, 73, 178, 31, 31);
                    cGame.field_0238[15].method_0015(cGame.field_0179, 7, 88, 178, 0, 0, 0);
                    cGame.field_0247.method_0015(cGame.field_0179, field_415, 88, 193, 0, 0, 0);
                }
            }
            if (field_414 == -1) {
                if (cGame.field_0574 >= 0) {
                    method_0449(cGame.field_0179, 73, 178, 31, 31);
                    cGame.field_0238[15].method_0015(cGame.field_0179, 7, 88, 178, 0, 0, 0);
                    cGame.field_0574 = -1;
                    field_410.field_0104 = -1;
                }
                if (cGame.field_0573 >= 0 && cGame.field_0414[cGame.field_0573] < 5) {
                    final byte[] field_416 = cGame.field_0414;
                    final int field_417 = cGame.field_0573;
                    ++field_416[field_417];
                }
                cGame.field_0573 = -1;
                cGame.field_0572 = 0;
            }
            else {
                if (field_410.field_0105 <= 0 && cGame.field_0572 < 12288 && cGame.field_0414[cGame.field_0573 = class_0002.method_0087(field_414)] < 5) {
                    method_0449(cGame.field_0179, 0, 25, 176, 153);
                    method_0225(class_0002.method_0088(field_414), 64, 88, 171, 3, 0);
                }
                if (field_410.field_0105 <= 0) {
                    cGame.field_0572 += cGame.field_0190;
                }
            }
        }
        if ((cGame.field_0200 || cGame.field_0231 > 500 || cGame.field_0228 > 0) && cGame.field_0218[5] != 3) {
            method_0465();
            cGame.field_0231 = 0;
        }
        if (cGame.field_0218[5] == 3) {
            if (cGame.field_0200 || cGame.field_0430 != cGame.field_0431) {
                method_0449(cGame.field_0179, 106, 178, -107, 30);
                cGame.field_0238[15].method_0015(cGame.field_0179, 7, 88, 178, 0, 0, 0);
            }
            if (cGame.field_0200 || cGame.field_0430 != cGame.field_0431) {
                method_0449(cGame.field_0179, 0, 178, 176, 30);
                method_0225(cGame.field_0256[27], 64, -1, 199, 10, 0);
                cGame.field_0238[15].method_0015(cGame.field_0179, 3, -1, 187, 0, 0, 0);
            }
            if (cGame.field_0200 || cGame.field_0430 != cGame.field_0431) {
                method_0449(cGame.field_0179, 0, 0, 176, 208);
                method_0220(null);
                method_0222(cGame.field_0430, false);
                method_0225(cGame.field_0437, 64, -21, 187, 10, 0);
                cGame.field_0431 = cGame.field_0430;
            }
        }
        if (cGame.field_0340 > 0 && field_410.field_0126 <= cGame.field_0419 && field_410.field_0126 > 0) {
            method_0449(cGame.field_0179, 0, 25, 176, 153);
            final int method_0041 = class_0001.method_0041(24576 - cGame.field_0340, 44, 24576);
            class_0002.method_0114(cGame.field_0238[11], 2, 186 - method_0041, 112, cGame.field_0340 % 4096, 4096);
            cGame.field_0238[11].method_0015(cGame.field_0179, -1 + field_410.field_0126, 186 - method_0041, 112, 0, 0, 0);
        }
        if (cGame.field_0200 || cGame.field_0411.field_0124 != cGame.field_0411.field_0125) {
            method_0449(cGame.field_0179, 0, 178, 176, 30);
            cGame.field_0253.method_0015(cGame.field_0179, 0 + cGame.field_0411.field_0124, 12, 193, 0, 0, 0);
        }
        if (cGame.field_0200 || cGame.field_0231 == 0) {
            method_0449(cGame.field_0179, 1, 201, 8, 7);
            cGame.field_0238[15].method_0015(cGame.field_0179, 1, 1, 201, 0, 0, 0);
        }
    }
    
    private static void method_0465() {
        int a = cGame.field_0411.field_0126;
        int n = 64;
        int n2 = 0;
        boolean b = true;
        if (cGame.field_0218[5] == 2) {
            n2 = cGame.field_0212;
        }
        else {
            if (cGame.field_0228 > 0 && cGame.field_0228 % 2048 < 1024) {
                b = false;
            }
            if ((a = Math.max(a, 0)) > cGame.field_0419) {
                n2 = cGame.field_0219[5];
            }
            else {
                for (int i = 0; i <= a; ++i) {
                    n2 += cGame.field_0411.field_0127[i];
                }
            }
            if (cGame.field_0228 > 0) {
                n2 = cGame.field_0229;
                if (cGame.field_0230) {
                    n = 513;
                }
            }
        }
        if (cGame.field_0228 <= 0 && cGame.field_0411.field_0126 <= cGame.field_0419) {
            if (n2 / 1000 == cGame.field_0232 && !cGame.field_0200) {
                return;
            }
            cGame.field_0232 = n2 / 1000;
        }
        method_0449(cGame.field_0179, 128, 178, 48, 23);
        cGame.field_0238[15].method_0015(cGame.field_0179, 7, 88, 178, 0, 0, 0);
        method_0220(null);
        method_0223(n2, false);
        if (b) {
            method_0225(cGame.field_0437, n, 128, 194, 6, 0);
            cGame.field_0576 = method_0227(n);
        }
        if (cGame.field_0228 > 4096 && a > 1 && cGame.field_0230 && cGame.field_0218[5] != 2) {
            method_0449(cGame.field_0179, 128, 178, cGame.field_0576, 23);
            class_0002.method_0114(cGame.field_0238[22], 2, 128 + (cGame.field_0576 >> 1), 194, 8192 - cGame.field_0228, 4096);
        }
    }
    
    private static void method_0466() {
        if (cGame.field_0328) {
            cGame.field_0327.method_0014(cGame.field_0179, 0, 0, 124 + cGame.field_0329, 37, 1, 0, 0);
            cGame.field_0238[12].method_0015(cGame.field_0179, 55, 124 + cGame.field_0329 - cGame.field_0324[0], 37 + cGame.field_0325[0], 0, 0, 0);
        }
        else {
            cGame.field_0327.method_0014(cGame.field_0179, 0, 0, 124, 37, 0, 0, 0);
            cGame.field_0238[12].method_0015(cGame.field_0179, 55, 124 + cGame.field_0324[0], 37 + cGame.field_0325[0], 0, 0, 0);
        }
        cGame.field_0179.setColor(255);
        if (cGame.field_0412 != null) {
            for (int i = 0; i < cGame.field_0412.length; ++i) {
                method_0467(cGame.field_0412[i].field_0079, cGame.field_0412[i].field_0083);
            }
        }
        cGame.field_0179.setColor(16711680);
        method_0467(cGame.field_0411.field_0079, cGame.field_0411.field_0083);
    }
    
    private static void method_0467(final int n, final int n2) {
        final int method_0485 = method_0485(n);
        int n3 = cGame.field_0324[n];
        int n4 = cGame.field_0324[method_0485];
        if (cGame.field_0328) {
            n3 = cGame.field_0329 - n3;
            n4 = cGame.field_0329 - n4;
        }
        method_0216(cGame.field_0179, 124 + ((n3 - n4) * n2 >> 9) + n4 - 2, 37 + ((cGame.field_0325[n] - cGame.field_0325[method_0485]) * n2 >> 9) + cGame.field_0325[method_0485] - 2, 5, 5);
    }
    
    static int method_0468(final class_0002 class_0002) {
        return cGame.field_0317 * (class_0002.field_0126 << 9) + (class_0002.field_0079 << 9) + class_0002.field_0083;
    }
    
    private static void method_0469() {
        for (int i = 0; i < field_0409.length; ++i) {
            field_0409[i].field_0125 = field_0409[i].field_0124;
            if (field_0409[i].field_0126 <= cGame.field_0419) {
                field_0409[i].field_0123 = method_0468(field_0409[i]);
            }
        }
        for (int j = 0; j < field_0409.length; ++j) {
            final class_0002 class_0002;
            if ((class_0002 = field_0409[j]).field_0126 <= cGame.field_0419) {
                while (class_0002.field_0124 > 0 && field_0409[cGame.field_0410[class_0002.field_0124 - 1]].field_0126 <= cGame.field_0419 && field_0409[cGame.field_0410[class_0002.field_0124 - 1]].field_0123 < class_0002.field_0123) {
                    final class_0002 class_3 = field_0409[cGame.field_0410[class_0002.field_0124 - 1]];
                    final class_0002 class_4 = class_0002;
                    --class_4.field_0124;
                    final class_0002 class_5 = class_3;
                    ++class_5.field_0124;
                    cGame.field_0410[class_0002.field_0124] = class_0002.field_0065;
                    cGame.field_0410[class_3.field_0124] = class_3.field_0065;
                }
                if (class_0002.field_0123 > cGame.field_0318 - 1024) {
                    while (class_0002.field_0124 < cGame.field_0410.length - 1 && field_0409[cGame.field_0410[class_0002.field_0124 + 1]].field_0126 > cGame.field_0419) {
                        final class_0002 class_6 = field_0409[cGame.field_0410[class_0002.field_0124 + 1]];
                        final class_0002 class_7 = class_0002;
                        ++class_7.field_0124;
                        final class_0002 class_8 = class_6;
                        --class_8.field_0124;
                        cGame.field_0410[class_0002.field_0124] = class_0002.field_0065;
                        cGame.field_0410[class_6.field_0124] = class_6.field_0065;
                    }
                }
            }
        }
    }
    
    private static void method_0470() {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int field_67 = cGame.field_0267;
        int field_367 = cGame.field_0265;
        int n5 = cGame.field_0320[field_67] - cGame.field_0266;
        int n6 = -cGame.field_0269;
        int n7 = -cGame.field_0268;
        final int n8 = -cGame.field_0264;
        int n9 = cGame.field_0411.field_0083 * class_0001.field_0047[512 - (cGame.field_0320[cGame.field_0411.field_0079] - cGame.field_0266) & 0x7FF] >> 12;
        if (cGame.field_0411.field_0079 != cGame.field_0267) {
            n9 += class_0001.field_0047[512 - (cGame.field_0320[cGame.field_0267] - cGame.field_0266) & 0x7FF] << 9 >> 12;
        }
        int field_368 = cGame.field_0411.field_0085;
        if ((cGame.field_0411.field_0061 & 0x100) != 0x0) {
            field_368 = 0;
        }
        int n10 = n8 - (n9 + field_368);
        cGame.field_0366 = field_67;
        final int n11 = cGame.field_0311 << 1;
        int i;
        for (i = 0; i < 8; ++i) {
            cGame.field_0377[i] = 0;
            final short n12 = (short)(-class_0001.field_0047[512 - field_367 & 0x7FF]);
            final int n13 = class_0001.field_0047[field_367 & 0x7FF] * class_0001.field_0047[n5 & 0x7FF] >> 12;
            final short n14 = class_0001.field_0047[512 - n5 & 0x7FF];
            cGame.field_0367[i] = field_67;
            cGame.field_0368[i] = n6;
            cGame.field_0369[i] = n7;
            cGame.field_0370[i] = n10;
            cGame.field_0371[i] = n12;
            cGame.field_0372[i] = n13;
            cGame.field_0373[i] = n14;
            int n15 = n6 - cGame.field_0311;
            int n16 = n7;
            int n17 = n10;
            n6 += n12 << 9 >> 12;
            n7 += n13 << 9 >> 12;
            n10 += n14 << 9 >> 12;
            n2 = n6 - cGame.field_0311;
            n3 = n7;
            n4 = n10;
            n = n16 + (n3 - n16 >> 1);
            cGame.field_0384[i] = 0;
            cGame.field_0380[i] = 0;
            if (n3 >= 370) {
                if (n16 < 370) {
                    final int n18 = (370 - n16 << 12) / (n3 - n16);
                    n15 += (n2 - n15) * n18 >> 12;
                    n17 += (n4 - n17) * n18 >> 12;
                    n16 = 370;
                }
                final int n19 = (cGame.field_0262 << 12) / n16;
                final int n20 = 110 - (n17 * n19 >> 12);
                int n21 = 88 + (n15 * n19 >> 12);
                int n22 = n11 * n19 >> 12;
                final int n23 = 110 - n17 * cGame.field_0262 / n;
                final int n24 = n20 + 1 & 0xFFFFFFFE;
                final int n25 = n23 + 1 & 0xFFFFFFFE;
                if (n22 < 40) {
                    n21 += n22 - 40 >> 1;
                    n22 = 40;
                }
                else if (n22 > 418) {
                    final int n26 = n22 - 418;
                    n21 += (n26 >> 1) + n26 * cGame.field_0269 / (cGame.field_0311 << 1);
                    n22 = 418;
                }
                cGame.field_0381[i] = n21;
                cGame.field_0382[i] = n24;
                cGame.field_0384[i] = n22;
                cGame.field_0383[i] = n25;
                cGame.field_0380[i] = n19;
            }
            field_67 = method_0486(field_67);
            field_367 += cGame.field_0319[field_67];
            n5 = cGame.field_0320[field_67] - cGame.field_0266;
        }
        final int n27 = (cGame.field_0262 << 12) / n3;
        final int n28 = 110 - (n4 * n27 >> 12);
        int n29 = 88 + (n2 * n27 >> 12);
        int n30 = n11 * n27 >> 12;
        final int n31 = 110 - n4 * cGame.field_0262 / n;
        final int n32 = n28 + 1 & 0xFFFFFFFE;
        final int n33 = n31 + 1 & 0xFFFFFFFE;
        cGame.field_0368[i] = n6;
        cGame.field_0369[i] = n7;
        cGame.field_0370[i] = n10;
        if (n30 < 40) {
            n29 += n30 - 40 >> 1;
            n30 = 40;
        }
        cGame.field_0381[i] = n29;
        cGame.field_0382[i] = n32;
        cGame.field_0384[i] = n30;
        cGame.field_0383[i] = n33;
        cGame.field_0380[i] = n27;
    }
    
    private static void method_0471() {
        boolean b = false;
        int n = 0;
        int n2;
        int method_0485 = method_0485(n2 = cGame.field_0267);
        cGame.field_0379 = 178 + ((cGame.field_0569 != 0) ? 2 : 0);
        int n3 = 178;
        int n4 = 0;
        int n5 = 176;
        int n6 = 176;
        method_0448();
        final int n7 = (cGame.field_0269 << 12) / (cGame.field_0311 << 1);
        for (int i = 0; i < 8; ++i) {
            boolean b2 = false;
            boolean b3 = false;
            if (cGame.field_0384[i] != 0) {
                cGame.field_0374[i] = n3;
                cGame.field_0375[i] = n4;
                cGame.field_0376[i] = n5;
                final int a = cGame.field_0381[i];
                final int n8 = cGame.field_0382[i];
                final int n9 = cGame.field_0384[i];
                final int b4 = cGame.field_0381[i + 1];
                int field_41 = cGame.field_0382[i + 1];
                final int n10 = cGame.field_0384[i + 1];
                final int n11 = cGame.field_0383[i];
                final int n12 = n9;
                final int n13 = n10;
                final byte b5 = cGame.field_0321[n2];
                final short n14 = cGame.field_0333[b5];
                final short n15 = cGame.field_0333[cGame.field_0321[method_0485]];
                if (n8 >= 25 && field_41 <= 178) {
                    final int n16;
                    int n17;
                    if ((n16 = cGame.field_0369[i]) > cGame.field_0308) {
                        n17 = (n16 - cGame.field_0308 << 8) / (4096 - cGame.field_0308);
                    }
                    else {
                        n17 = 0;
                    }
                    final boolean b6 = (n14 & 0x20) != 0x0;
                    final boolean b7 = (n14 & 0x10) != 0x0;
                    cGame.field_0179.setColor(method_0443(cGame.field_0307, ((n2 & 0x1) == 0x0) ? cGame.field_0309 : cGame.field_0310, n17));
                    final int field_380 = cGame.field_0379;
                    if (b6) {
                        int n18;
                        int n19;
                        if (a < b4) {
                            n18 = a;
                            n19 = b4;
                        }
                        else {
                            n18 = b4;
                            if ((n19 = a) > n4) {
                                final int[] field_381 = cGame.field_0376;
                                final int n20 = i;
                                field_381[n20] += cGame.field_0375[i] - n19;
                                cGame.field_0375[i] = n19;
                            }
                        }
                        if (n19 > n6) {
                            n19 = n6;
                        }
                        if (n19 > n4) {
                            if (n == 0 || i == 0) {
                                n18 = 0;
                            }
                            if ((n15 & 0x20) == 0x0) {
                                n18 = 0;
                            }
                            if (n18 < n4) {
                                n18 = n4;
                            }
                            method_0216(cGame.field_0179, n18, 25, n19 - n18, field_380 - 25);
                            n5 += n4 - n19;
                            n4 = n19;
                        }
                        b2 = true;
                    }
                    if (b7) {
                        int n21 = a + n12;
                        int n22;
                        if ((n22 = b4 + n13) > n21) {
                            final int n23 = n21;
                            n21 = n22;
                            if ((n22 = n23) < n6) {
                                cGame.field_0376[i] = n22 - cGame.field_0375[i];
                            }
                        }
                        if (n22 < n4) {
                            n22 = n4;
                        }
                        if (n22 < n6) {
                            if (n == 0 || i == 0) {
                                n21 = 176;
                            }
                            if ((n15 & 0x10) == 0x0) {
                                n21 = 176;
                            }
                            if (n21 > n6) {
                                n21 = n6;
                            }
                            method_0216(cGame.field_0179, n22, 25, n21 - n22, field_380 - 25);
                            n5 = n22 - n4;
                        }
                        b3 = true;
                    }
                    n = 1;
                    if ((n14 & 0x80) != 0x0) {
                        b2 = true;
                    }
                    if ((n14 & 0x40) != 0x0) {
                        b3 = true;
                    }
                    n6 = n4 + n5;
                    if (n8 < field_41) {
                        if (n8 < n3) {
                            n3 = n8 + 1;
                        }
                        cGame.field_0374[i] = n3;
                    }
                    else if (n8 >= field_41) {
                        int j;
                        if ((j = n8) >= cGame.field_0379) {
                            j = cGame.field_0379 - 2;
                        }
                        else if (j >= 178) {
                            j = 176;
                        }
                        if (field_41 < 25) {
                            field_41 = 25;
                        }
                        if (j >= field_41 && cGame.field_0376[i] > 0) {
                            final int method_486 = method_0443(cGame.field_0306, cGame.field_0336[b5], (cGame.field_0369[i] + 512 << 8) * 11 >> 16);
                            if (!b2 || !b3) {
                                b = false;
                                final int n24 = cGame.field_0367[i];
                                for (int n25 = cGame.field_0364[n24] & 0x7FF, n26 = cGame.field_0364[n24] >> 11, k = n25; k < n25 + n26; ++k) {
                                    if (cGame.field_0363[k] == 4097 || cGame.field_0363[k] == 4096) {
                                        b = true;
                                        break;
                                    }
                                }
                            }
                            if (!b2 && !b3 && (n14 & 0x1) != 0x0) {
                                cGame.field_0179.setColor(method_486);
                                method_0216(cGame.field_0179, n4, field_41, n6 - n4, n8 - field_41);
                            }
                            else {
                                if (!b2) {
                                    final int a2 = Math.max(a, b4) + 6;
                                    int max;
                                    if (b) {
                                        max = Math.max(a2 - (50 * Math.max(n9, n10) >> 7), n4);
                                    }
                                    else {
                                        max = n4;
                                    }
                                    final int min = Math.min(a2, n6);
                                    if (max < min) {
                                        cGame.field_0179.setColor(method_486);
                                        method_0216(cGame.field_0179, max, field_41, min - max, n8 - field_41);
                                    }
                                }
                                if (!b3) {
                                    final int a3 = Math.min(a + n12, b4 + n13) - 6;
                                    int a4;
                                    if (b) {
                                        a4 = a3 + (50 * Math.max(n9, n10) >> 7);
                                    }
                                    else {
                                        a4 = n6;
                                    }
                                    final int max2 = Math.max(a3, n4);
                                    final int min2 = Math.min(a4, n6);
                                    if (max2 < min2) {
                                        cGame.field_0179.setColor(method_486);
                                        method_0216(cGame.field_0179, max2, field_41, min2 - max2, n8 - field_41);
                                    }
                                }
                            }
                            final int n27 = 65536 / (field_41 - n8 - 1);
                            final int n28 = (b4 - a) * n27;
                            final int n29 = (n10 - n9) * n27;
                            int n30 = (a << 16) + (j - n8) * n28;
                            int n31 = (n9 << 16) + (j - n8) * n29;
                            final int n32 = n28 << 1;
                            final int n33 = n29 << 1;
                            if (i < 12) {
                                final Image[] array = cGame.field_0330[cGame.field_0332[0][b5]];
                                final Image[] array2 = cGame.field_0330[cGame.field_0332[1][b5]];
                                if ((n14 & 0x4) != 0x0 || (n14 & 0x2) != 0x0) {
                                    if ((n14 & 0x100) != 0x0 && (n14 & 0x1) != 0x0) {
                                        method_0491(cGame.field_0339[b5] << 1, 512, 0, i);
                                    }
                                    cGame.field_0179.setColor(method_0443(cGame.field_0306, cGame.field_0337[b5], (cGame.field_0369[i] + 512 << 8) * 11 >> 16));
                                }
                                int n34 = 0;
                                if ((n14 & 0x4) != 0x0 || (n14 & 0x2) != 0x0) {
                                    n34 = (cGame.field_0339[b5] << 12) / cGame.field_0311;
                                }
                                while (j >= field_41) {
                                    int n35;
                                    if ((n35 = n31 >> 16) < 40) {
                                        n35 = 40;
                                    }
                                    else if (n35 > 418) {
                                        n35 = 418;
                                    }
                                    final int n36 = n35;
                                    final int n37 = (n35 - 40) * 341 >> 12;
                                    int n39;
                                    final int n38 = (n39 = 40 + n37 * 12) - n36;
                                    int n40 = (n30 >> 16) - (n38 >> 1) - (n38 * n7 >> 12);
                                    if ((n14 & 0x4) != 0x0 || (n14 & 0x2) != 0x0) {
                                        final int n41 = n40 + (n39 >> 1);
                                        int n42 = n34 * n39 >> 12;
                                        if ((n14 & 0x8) != 0x0) {
                                            n42 += cGame.field_0208[j % cGame.field_0208.length];
                                        }
                                        if ((n14 & 0x4) != 0x0 && !b2) {
                                            method_0216(cGame.field_0179, n4, j, n41 - n4 - (n42 >> 1) + 1, 2);
                                        }
                                        if ((n14 & 0x2) != 0x0 && !b3) {
                                            method_0216(cGame.field_0179, n41 + (n42 >> 1) - 1, j, n6 - n41 - (n42 >> 1) + 1, 2);
                                        }
                                    }
                                    int n43 = 0;
                                    final int n44;
                                    if ((n44 = n40 - cGame.field_0375[i]) < 0) {
                                        n39 += n44;
                                        n43 = 0 - n44;
                                        n40 = cGame.field_0375[i];
                                    }
                                    final int n45;
                                    if ((n45 = cGame.field_0375[i] + cGame.field_0376[i] - (n40 + n39)) < 0) {
                                        n39 += n45;
                                    }
                                    if ((n14 & 0x1) != 0x0) {
                                        n39 = 0;
                                    }
                                    if (n39 > 0) {
                                        if (j < n11) {
                                            method_0472(array[n37], n43, n39, n40, j);
                                        }
                                        else {
                                            method_0472(array2[n37], n43, n39, n40, j);
                                        }
                                    }
                                    j -= 2;
                                    n30 -= n32;
                                    n31 -= n33;
                                }
                                cGame.field_0379 = j + 2;
                            }
                            else {
                                cGame.field_0379 = field_41;
                            }
                        }
                    }
                }
            }
            method_0485 = n2;
            n2 = method_0486(n2);
        }
        cGame.field_0375[8] = n4;
        cGame.field_0376[8] = n5;
    }
    
    private static void method_0472(final Image image, final int n, final int n2, final int n3, final int n4) {
        method_0214(cGame.field_0179, image, n + 0, 0, n2, 2, 0, n3, n4, 20);
    }
    
    private static void method_0473() {
        for (int i = 0; i < cGame.field_0208.length; ++i) {
            cGame.field_0208[i] = (byte)class_0001.method_0039(-3, 3);
        }
    }
    
    private static void method_0474(final int a) {
        cGame.field_0270 += Math.min(Math.max(a, 0), 4096) * ((-field_0411.field_0076 >> 4) - cGame.field_0270) >> 12;
        if (Math.abs(cGame.field_0270) > 150) {
            cGame.field_0270 = ((cGame.field_0270 >= 0) ? 1 : -1) * 150;
        }
        if (!cGame.field_0417) {
            if (cGame.field_0607 > 0L || cGame.field_0606 > 0L) {
                if (cGame.field_0607 > 0L) {
                    cGame.field_0264 = 350 + (int)(800L * cGame.field_0607 / 9420L);
                }
                else {
                    cGame.field_0264 = 350;
                }
            }
            else {
                cGame.field_0264 += Math.min(Math.max(cGame.field_0189 << 3, 0), 4096) * (350 - cGame.field_0264) >> 12;
            }
        }
        else if (field_0411.field_0106 > 0) {
            cGame.field_0262 += Math.min(Math.max(a << 3, 0), 4096) * (148 - cGame.field_0262) >> 12;
        }
        else {
            int field_412 = field_0411.field_0085;
            if ((field_0411.field_0061 & 0x100) != 0x0) {
                field_412 = 0;
            }
            cGame.field_0264 = Math.min(400, cGame.field_0264 + (Math.min(Math.max(a << 4, 0), 4096) * (field_412 + 350 - cGame.field_0264) >> 12));
            cGame.field_0262 = 128;
            cGame.field_0263 = cGame.field_0262 << 12;
        }
        cGame.field_0267 = field_0411.field_0079;
        cGame.field_0268 = field_0411.field_0083 - 850;
        if (cGame.field_0268 < 0) {
            cGame.field_0268 += 512;
            cGame.field_0267 = method_0485(cGame.field_0267);
            cGame.field_0265 = -(cGame.field_0319[field_0411.field_0079] * field_0411.field_0083 >> 9);
            cGame.field_0269 = field_0411.field_0081;
            cGame.field_0269 -= class_0001.field_0047[512 - cGame.field_0265 & 0x7FF] << 9 >> 12;
            cGame.field_0269 -= class_0001.field_0047[512 - (cGame.field_0265 + cGame.field_0319[cGame.field_0411.field_0079]) & 0x7FF] * field_0411.field_0083 >> 12;
        }
        else {
            cGame.field_0265 = cGame.field_0319[field_0411.field_0079] * (512 - field_0411.field_0083) >> 9;
            cGame.field_0269 = field_0411.field_0081 - (class_0001.field_0047[512 - cGame.field_0265 & 0x7FF] * field_0411.field_0083 >> 12);
        }
        cGame.field_0269 += cGame.field_0270;
        cGame.field_0266 += Math.min(Math.max(a << 3, 0), 4096) * (cGame.field_0320[cGame.field_0267] - cGame.field_0266) >> 12;
        final int n = cGame.field_0271 + (cGame.field_0319[field_0411.field_0079] * field_0411.field_0083 >> 9);
        final int n2 = cGame.field_0272 + (cGame.field_0320[field_0411.field_0079] * field_0411.field_0083 >> 9);
        for (int i = 0; i < cGame.field_0297.length; ++i) {
            final byte b;
            if ((b = cGame.field_0297[i][field_0411.field_0079]) >= 0) {
                cGame.field_0289[b] = 176 * ((n << 7) * cGame.field_0291[b] >> 12 & 0x7FF) >> 11;
                int n3 = cGame.field_0293[b];
                if ((cGame.field_0295[b] & 0x2) != 0x0) {
                    n3 = 110 - cGame.field_0288[b].getHeight() - n3;
                }
                if (cGame.field_0294 && i > 0) {
                    cGame.field_0290[b] = n3 + ((n2 << 7) * cGame.field_0292[b] >> 12);
                }
                else {
                    cGame.field_0290[b] = n3;
                }
            }
        }
        for (int j = 0; j < cGame.field_0276; ++j) {
            cGame.field_0278[j] = cGame.field_0279[j] + (176 * ((n - cGame.field_0281[j] << 7) * cGame.field_0282[j] >> 12 & 0x7FF) >> 11);
            if (cGame.field_0278[j] >= 176) {
                final int[] field_413 = cGame.field_0278;
                final int n4 = j;
                field_413[n4] -= 176;
            }
        }
        cGame.field_0586 = 176 * ((n << 7) * 256 >> 12 & 0x7FF) >> 11;
    }
    
    private static boolean method_0475(final class_0002 class_0002, final class_0002 class_3) {
        return Math.abs(class_0002.field_0079 - class_3.field_0079) <= 1;
    }
    
    private static void method_0476(final int n) {
        final class_0002[] field_410 = cGame.field_0412;
        final class_0002 field_411 = cGame.field_0411;
        final int[] field_412 = cGame.field_0365;
        final short field_413 = cGame.field_0360;
        final short[] field_414 = cGame.field_0363;
        if (cGame.field_0492) {
            method_0327();
        }
        if (cGame.field_0588) {
            cGame.field_0587 = ((cGame.field_0220 && cGame.field_0411.field_0124 == 0) || (cGame.field_0322[cGame.field_0411.field_0079] & 0x2) != 0x0);
            method_0496(n);
        }
        final class_0002[] field_415 = cGame.field_0415;
        for (short n2 = 0; n2 < field_413; ++n2) {
            if (field_412[n2] > 0) {
                if (cGame.field_0218[5] != 2 || (field_414[n2] & 0x7000) != 0x6000) {
                    if (cGame.field_0218[5] != 3 || (field_414[n2] & 0x7000) != 0x6000) {
                        final int[] array = field_412;
                        final short n3 = n2;
                        array[n3] -= n;
                        if (field_412[n2] <= 0) {
                            field_412[n2] = 0;
                            final int n4 = cGame.field_0361[field_414[n2] & 0x7FF] & 0xFF;
                            if ((field_414[n2] & 0x7000) == 12288 && (cGame.field_0355[n4] & 0x4) != 0x0) {
                                if ((cGame.field_0356[n4] & 0x1F) == 0x9) {
                                    class_0002.method_0188(cGame.field_0362[field_414[n2] & 0x7FF], cGame.field_0353[n4], n2);
                                }
                                else if ((cGame.field_0356[n4] & 0x1F) == 0xA || (cGame.field_0356[n4] & 0x1F) == 0xE) {
                                    if (!class_0002.method_0195(n4, n2)) {
                                        final int[] array2 = field_412;
                                        final short n6 = n2;
                                        array2[n6] += n;
                                    }
                                }
                                else if ((cGame.field_0356[n4] & 0x1F) == 0xB) {
                                    class_0002.method_0191(cGame.field_0362[field_414[n2] & 0x7FF], cGame.field_0353[n4], n2);
                                }
                            }
                        }
                    }
                }
            }
            else if (field_412[n2] < 0) {
                final int[] array3 = field_412;
                final short n7 = n2;
                array3[n7] += n;
                field_412[n2] = Math.min(field_412[n2], 0);
            }
        }
        for (int i = 0; i < field_415.length; ++i) {
            if (field_415[i].field_0062) {
                if (field_415[i].field_0060 == 3) {
                    field_415[i].method_0187(n);
                }
                else if (field_415[i].field_0060 == 4 || field_415[i].field_0060 == 5) {
                    field_415[i].method_0193(n);
                }
                else if (field_415[i].field_0060 == 6) {
                    field_415[i].method_0190(n);
                }
            }
        }
        field_411.method_0162(n);
        field_411.method_0186(n);
        if (field_410 != null) {
            for (int j = 0; j < field_410.length; ++j) {
                field_410[j].method_0138(n);
                field_410[j].method_0186(n);
            }
        }
        cGame.field_0434 += 2;
        if (cGame.field_0434 >= field_410.length) {
            cGame.field_0434 = 1;
        }
        final class_0002[] field_416 = cGame.field_0413;
        for (int k = 0; k < field_416.length; ++k) {
            if (field_416[k].field_0062) {
                field_416[k].method_0076(n);
                field_416[k].method_0186(n);
            }
        }
        if (cGame.field_0218[5] == 3) {
            final class_0002[] field_417 = cGame.field_0428;
            for (int l = 0; l < field_417.length; ++l) {
                if (field_417[l].field_0062) {
                    field_417[l].method_0066(n);
                    field_417[l].method_0186(n);
                }
            }
        }
        final class_0002[] field_418 = cGame.field_0413;
        for (int n8 = 0; n8 < field_418.length; ++n8) {
            if (field_418[n8].field_0062 && field_418[n8].field_0090 == 0) {
                if (field_418[n8].field_0102 != 4 && field_418[n8].field_0102 != 102 && (field_418[n8].field_0102 < 105 || field_418[n8].field_0102 > 107)) {
                    field_418[n8].method_0111(n);
                }
                for (int n9 = 0; n9 < field_418.length; ++n9) {
                    final boolean method_196 = method_0475(field_418[n8], field_418[n9]);
                    if (field_418[n9].field_0062 && field_418[n8].field_0090 == 0 && method_196) {
                        if (field_418[n8].field_0065 != field_418[n9].field_0065) {
                            if (field_418[n8].field_0102 != 1 || field_418[n8].field_0063 != 2) {
                                if (field_418[n9].field_0102 != 1 || field_418[n9].field_0063 != 2) {
                                    if (field_418[n8].field_0102 != 4) {
                                        if (field_418[n9].field_0102 != 4) {
                                            if (field_418[n8].field_0102 < 105 || field_418[n8].field_0102 > 107) {
                                                if (field_418[n9].field_0102 < 105 || field_418[n9].field_0102 > 107) {
                                                    if (field_418[n8].field_0102 != 102) {
                                                        if (field_418[n9].field_0102 != 102) {
                                                            field_418[n8].method_0107(field_418[n9]);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (field_418[n8].field_0062 && field_418[n8].field_0090 == 0) {
                    for (int n10 = 0; n10 < field_0409.length; ++n10) {
                        if (method_0475(field_418[n8], field_0409[n10])) {
                            if (field_418[n8].field_0063 != 6 || field_418[n8].field_0065 == field_0409[n10].field_0065) {
                                if ((field_418[n8].field_0063 == 6 || field_418[n8].field_0065 != field_0409[n10].field_0065 || field_418[n8].field_0102 == 101 || field_418[n8].field_0102 == 102 || (field_418[n8].field_0063 != 2 && class_0002.method_0169(field_0409[n10], field_418[n8]) > 200)) && (field_418[n8].field_0102 != 4 || field_418[n8].field_0064 == n10)) {
                                    field_0409[n10].method_0106(field_418[n8]);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (cGame.field_0218[5] == 3) {
            final class_0002[] field_419 = cGame.field_0428;
            for (int n11 = 0; n11 < field_419.length; ++n11) {
                if (field_419[n11].field_0062 && field_419[n11].field_0090 == 0 && field_419[n11].field_0105 == 0) {
                    for (int n12 = 0; n12 < field_0409.length; ++n12) {
                        if (field_0409[n12].field_0126 <= cGame.field_0419 && method_0475(field_419[n11], field_0409[n12])) {
                            field_0409[n12].method_0106(field_419[n11]);
                        }
                    }
                }
            }
        }
        for (int n13 = 0; n13 < field_415.length; ++n13) {
            if (field_415[n13].field_0062) {
                for (int n14 = 0; n14 < field_0409.length; ++n14) {
                    if (method_0475(field_415[n13], field_0409[n14])) {
                        field_0409[n14].method_0108(field_415[n13]);
                    }
                }
            }
        }
        for (int n15 = field_0409.length - 1; n15 >= 0; --n15) {
            field_0409[n15].method_0111(n);
            for (int n16 = field_0409.length - 1; n16 >= 0; --n16) {
                final boolean method_198 = method_0475(field_0409[n15], field_0409[n16]);
                if (n15 != n16 && method_198) {
                    field_0409[n15].method_0110(field_0409[n16]);
                }
            }
            field_0409[n15].method_0133();
        }
        method_0469();
        method_0477();
        if (cGame.field_0427 > 0) {
            cGame.field_0427 -= n;
            if (cGame.field_0427 < 0) {
                cGame.field_0427 = 0;
            }
        }
        method_0474(n * 1000 >> 12);
        method_0539(n);
        if (cGame.field_0617) {
            cGame.field_0615 -= n;
            if (cGame.field_0615 <= 0) {
                method_0535();
            }
        }
        if (cGame.field_0220 && !method_0504()) {
            method_0543(n);
        }
        method_0489();
    }
    
    private static void method_0477() {
        for (int i = 0; i < field_0413.length; ++i) {
            if (field_0413[i].field_0062) {
                if (field_0413[i].field_0102 != 0) {
                    if (field_0413[i].field_0102 == 1 || field_0413[i].field_0102 == 105) {
                        final int method_0083 = class_0002.method_0083(cGame.field_0409[field_0413[i].field_0065]);
                        field_0413[i].field_0064 = method_0083;
                        if (field_0413[i].field_0102 != 105) {
                            cGame.field_0409[field_0413[i].field_0065].field_0064 = method_0083;
                        }
                    }
                }
            }
        }
    }
    
    static int method_0478(final int n, final short n2) {
        final short n3;
        if (((n3 = cGame.field_0333[cGame.field_0321[(n2 != 4096) ? class_0002.method_0172(n, -1) : n]]) & 0x2) != 0x0 || (n3 & 0x4) != 0x0) {
            return 100 * cGame.field_0311 >> 7;
        }
        return 120 * cGame.field_0311 >> 7;
    }
    
    private static void method_0479() {
        cGame.field_0407 = false;
        for (int i = 7; i >= 0; --i) {
            cGame.field_0402[i] = 0;
            final int n = cGame.field_0367[i];
            final int n2 = cGame.field_0364[n] & 0x7FF;
            final int n3 = cGame.field_0364[n] >> 11;
            int j = 0;
            while (j < n3) {
                short n4;
                if ((n4 = cGame.field_0363[n2 + j]) == 4098) {
                    n4 = 4097;
                }
                if (n4 != 4096 && n4 != 4097) {
                    ++j;
                }
                else {
                    if (i == 0) {
                        cGame.field_0407 = true;
                    }
                    final int method_0478;
                    final int n5 = (method_0478 = method_0478(n, n4)) * -1 + cGame.field_0368[i];
                    final int n6 = method_0478 + cGame.field_0368[i];
                    final int n7 = 0 + cGame.field_0370[i];
                    final int n8 = cGame.field_0401 + cGame.field_0370[i];
                    final int n9 = cGame.field_0369[i];
                    final int n10 = cGame.field_0380[i];
                    if (n9 > 370) {
                        cGame.field_0402[i] = (n4 & 0x1) + 1;
                        int n11;
                        if (n9 >= cGame.field_0308) {
                            n11 = (n9 - cGame.field_0308) * 255 / (4096 - cGame.field_0308);
                        }
                        else {
                            n11 = 0;
                        }
                        final int n12 = i;
                        field_0402[n12] |= n11 << 8;
                        cGame.field_0403[i] = 88 + (n5 * n10 >> 12);
                        cGame.field_0404[i] = 88 + (n6 * n10 >> 12);
                        cGame.field_0405[i] = 110 - (n7 * n10 >> 12);
                        cGame.field_0406[i] = 110 - (n8 * n10 >> 12);
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    private static void method_0480() {
        final int[] field_03681 = cGame.field_0368;
        final int[] field_369 = cGame.field_0369;
        final int[] field_370 = cGame.field_0370;
        final int[] field_371 = cGame.field_0380;
        final int[] field_372 = cGame.field_0367;
        final short[] field_373 = cGame.field_0364;
        final short[] field_374 = cGame.field_0363;
        for (int i = 7; i >= 0; --i) {
            if (cGame.field_0376[i] > 0) {
                method_0449(cGame.field_0179, 0, 25, 176, 153);
                method_0450(cGame.field_0179, cGame.field_0375[i], 25, cGame.field_0376[i], cGame.field_0374[i] - 25);
                final int n = field_371[i];
                final int n2 = field_372[i];
                for (int field_375 = field_373[n2] & 0x7FF, n3 = field_373[n2] >> 11, j = field_375; j < field_375 + n3; ++j) {
                    final short n5;
                    final int n4 = (n5 = field_374[j]) & 0x7000;
                    boolean b = (n5 & 0x800) != 0x0;
                    final int n6 = n5 & 0x7FF;
                    if (n4 == 20480 && i != 0 && i < 15) {
                        final int n7 = field_369[i];
                        int method_0443 = 0;
                        if (n7 > 370) {
                            int n8;
                            if (n7 >= cGame.field_0308) {
                                n8 = (n7 - cGame.field_0308 << 8) / (4096 - cGame.field_0308);
                            }
                            else {
                                n8 = 0;
                            }
                            for (int k = 0; k < cGame.field_0350[n6].length; ++k) {
                                final short[] array;
                                if ((array = cGame.field_0350[n6][k])[0] == 0) {
                                    method_0443 = array[3] + (array[2] << 8) + (array[1] << 16);
                                    if (n8 != 0) {
                                        method_0443 = method_0443(cGame.field_0307, method_0443, n8);
                                    }
                                }
                                else if (array[0] == 1 || array[0] == 5) {
                                    int n10;
                                    int n9;
                                    if (b) {
                                        n9 = (n10 = -array[1] + field_03681[i]) - array[3];
                                    }
                                    else {
                                        n10 = (n9 = array[1] + field_03681[i]) + array[3];
                                    }
                                    final int n12;
                                    final int n11 = (n12 = array[2] + field_370[i]) + array[4];
                                    final int n13 = 88 + (n9 * n >> 12);
                                    final int n14 = 88 + (n10 * n >> 12);
                                    final int n15 = 110 - (n11 * n >> 12);
                                    final int n16 = 110 - (n12 * n >> 12);
                                    cGame.field_0179.setColor(method_0443);
                                    if (array[0] == 5) {
                                        cGame.field_0179.fillArc(n13, n15, n14 - n13, n16 - n15, array[5], array[6]);
                                    }
                                    else {
                                        method_0216(cGame.field_0179, n13, n15, n14 - n13, n16 - n15);
                                    }
                                }
                                else if (array[0] == 2) {
                                    final int n17 = i + (array[2] >> 14);
                                    final int n18 = i + (array[4] >> 14);
                                    final int n19 = i + (array[6] >> 14);
                                    if (n17 < 8 && n18 < 8) {
                                        if (n19 < 8) {
                                            final int n20 = field_371[n17];
                                            final int n21 = field_371[n18];
                                            final int n22 = field_371[n19];
                                            if (n20 != 0 && n21 != 0) {
                                                if (n22 != 0) {
                                                    final int n23 = (array[2] & 0x1FFF) + field_370[n17];
                                                    final int n24 = (array[4] & 0x1FFF) + field_370[n18];
                                                    final int n25 = (array[6] & 0x1FFF) + field_370[n19];
                                                    int n26;
                                                    int n27;
                                                    int n28;
                                                    if (b) {
                                                        n26 = -array[1] + field_03681[n17];
                                                        n27 = -array[3] + field_03681[n18];
                                                        n28 = -array[5] + field_03681[n19];
                                                    }
                                                    else {
                                                        n26 = array[1] + field_03681[n17];
                                                        n27 = array[3] + field_03681[n18];
                                                        n28 = array[5] + field_03681[n19];
                                                    }
                                                    final int n29 = 88 + (n26 * n20 >> 12);
                                                    final int n30 = 88 + (n27 * n21 >> 12);
                                                    final int n31 = 88 + (n28 * n22 >> 12);
                                                    final int n32 = 110 - (n23 * n20 >> 12);
                                                    final int n33 = 110 - (n24 * n21 >> 12);
                                                    final int n34 = 110 - (n25 * n22 >> 12);
                                                    cGame.field_0179.setColor(method_0443);
                                                    method_0218(cGame.field_0179, n29, n32, n30, n33, n31, n34);
                                                }
                                            }
                                        }
                                    }
                                }
                                else if (array[0] == 3) {
                                    final int n35 = i + (array[2] >> 14);
                                    final int n36 = i + (array[4] >> 14);
                                    if (n35 <= 8) {
                                        if (n36 <= 8) {
                                            final int n37 = field_371[n35];
                                            final int n38 = field_371[n36];
                                            if (n37 != 0) {
                                                if (n38 != 0) {
                                                    final int n39 = (array[2] & 0x1FFF) + field_370[n35];
                                                    final int n40 = (array[4] & 0x1FFF) + field_370[n36];
                                                    int n41;
                                                    int n42;
                                                    if (b) {
                                                        n41 = -array[1] + field_03681[n35];
                                                        n42 = -array[3] + field_03681[n36];
                                                    }
                                                    else {
                                                        n41 = array[1] + field_03681[n35];
                                                        n42 = array[3] + field_03681[n36];
                                                    }
                                                    final int n43 = 88 + (n41 * n37 >> 12);
                                                    final int n44 = 88 + (n42 * n38 >> 12);
                                                    final int n45 = 110 - (n39 * n37 >> 12);
                                                    final int n46 = 110 - (n40 * n38 >> 12);
                                                    cGame.field_0179.setColor(method_0443);
                                                    cGame.field_0179.drawLine(n43, n45, n44, n46);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (n4 == 4096) {
                        if ((cGame.field_0402[i] & 0x3) == 0x2) {
                            final int n47 = cGame.field_0403[i];
                            final int n48 = cGame.field_0404[i];
                            final int n49 = cGame.field_0405[i];
                            final int n50 = cGame.field_0406[i];
                            int n51;
                            int color;
                            int color2;
                            if ((cGame.field_0367[i] & 0x1) == 0x0) {
                                n51 = cGame.field_0394;
                                color = cGame.field_0395;
                                color2 = cGame.field_0396;
                            }
                            else {
                                n51 = cGame.field_0396;
                                color = cGame.field_0397;
                                color2 = cGame.field_0394;
                            }
                            final int n52;
                            if ((n52 = (cGame.field_0402[i] >> 8 & 0xFF)) != 0) {
                                n51 = method_0443(cGame.field_0307, n51, n52);
                                color = method_0443(cGame.field_0307, color, n52);
                                color2 = method_0443(cGame.field_0307, color2, n52);
                            }
                            cGame.field_0179.setColor(n51);
                            if (i > 0 && cGame.field_0402[i - 1] != 0) {
                                final int n53 = cGame.field_0406[i];
                                final int n54 = cGame.field_0406[i - 1];
                                if (i != 0) {
                                    cGame.field_0179.setColor(color2);
                                    final int n55 = cGame.field_0403[i - 1];
                                    method_0216(cGame.field_0179, n55, n54, cGame.field_0404[i - 1] - n55, n53 - n54);
                                }
                                final int n56 = cGame.field_0403[i];
                                final int n57 = cGame.field_0404[i];
                                final int n58 = cGame.field_0406[i];
                                final int n59 = cGame.field_0403[i - 1];
                                final int n60 = cGame.field_0404[i - 1];
                                final int n61 = cGame.field_0405[i - 1];
                                final int n62 = cGame.field_0406[i - 1];
                                cGame.field_0179.setColor(n51);
                                int n63 = n61 - n49 << 12;
                                final int n64 = ((n56 - n59 > 0) ? (n63 / (n56 - n59)) : 0) * 8;
                                int n65 = n58 - n62 << 12;
                                final int n66 = ((n56 - n59 > 0) ? (n65 / (n56 - n59)) : 0) * 8;
                                for (int l = n59; l < n56; l += 8) {
                                    final int n67 = n58 - (n65 >> 12);
                                    method_0216(cGame.field_0179, l, n67, 8, n49 - n67 + (n63 >> 12));
                                    n65 -= n66;
                                    n63 -= n64;
                                }
                                int n68 = n61 - n49 << 12;
                                final int n69 = ((n60 - n57 > 0) ? (n68 / (n60 - n57)) : 0) * 8;
                                int n70 = n58 - n62 << 12;
                                final int n71 = ((n60 - n57 > 0) ? (n70 / (n60 - n57)) : 0) * 8;
                                for (int n72 = n60 - 1; n72 >= n57; n72 -= 8) {
                                    final int n73 = n58 - (n70 >> 12);
                                    method_0216(cGame.field_0179, n72, n73, 8, n49 - n73 + (n68 >> 12));
                                    n70 -= n71;
                                    n68 -= n69;
                                }
                            }
                            else {
                                method_0216(cGame.field_0179, 0, 25, n47, n49 - 25);
                                method_0216(cGame.field_0179, n48, 25, 176 - n48, n49 - 25);
                                cGame.field_0179.setColor(color);
                                method_0216(cGame.field_0179, n47, 25, n48 - n47, n50 - 25);
                            }
                        }
                        else if ((cGame.field_0402[i] & 0x3) == 0x1) {
                            final int n74 = cGame.field_0403[i];
                            final int n75 = cGame.field_0404[i];
                            final int n76 = cGame.field_0405[i];
                            final int n77 = cGame.field_0406[i];
                            final short n78;
                            int field_376;
                            if (((n78 = cGame.field_0333[cGame.field_0321[field_372[i]]]) & 0x2) != 0x0 || (n78 & 0x4) != 0x0) {
                                field_376 = (cGame.field_0311 >> 1) * 27 >> 7;
                            }
                            else {
                                field_376 = cGame.field_0399;
                            }
                            final int n79 = (n75 - n74) * field_376 / 512;
                            final int n80 = (n76 - n77) * cGame.field_0400 / cGame.field_0401;
                            final int n81 = n74 - n79;
                            final int n82 = n75 + n79;
                            final int n83 = n76 - n80;
                            int color3 = cGame.field_0398;
                            final int n84;
                            if ((n84 = (cGame.field_0402[i] >> 8 & 0xFF)) != 0) {
                                color3 = method_0443(cGame.field_0307, color3, n84);
                            }
                            cGame.field_0179.setColor(color3);
                            method_0216(cGame.field_0179, n81, n83, n74 - n81, n76 - n83);
                            method_0216(cGame.field_0179, n75, n83, n82 - n75, n76 - n83);
                            method_0216(cGame.field_0179, n74, n83, n75 - n74, n77 - n83);
                        }
                    }
                    if (n4 == 16384) {
                        final short n85 = cGame.field_0362[n6];
                        final int n86 = cGame.field_0361[n6] & 0xFF;
                        if ((cGame.field_0388[n86] & 0x2) != 0x0) {
                            method_0487(cGame.field_0386[n86], cGame.field_0387[n86], n85, i);
                        }
                        if ((cGame.field_0388[n86] & 0x8) != 0x0) {
                            method_0490(cGame.field_0389[n86], i);
                        }
                    }
                    final int n87;
                    if ((n4 == 12288 || n4 == 24576) && cGame.field_0365[j] <= 0 && (cGame.field_0363[j] & 0x8000) == 0x0 && ((n87 = (cGame.field_0361[n6] & 0xFF)) & 0x80) == 0x0 && (cGame.field_0355[n87] & 0x4) == 0x0) {
                        final int n88 = cGame.field_0368[i] + cGame.field_0362[n6] + method_0481(n87);
                        final int n89 = cGame.field_0369[i];
                        final int n90 = cGame.field_0370[i] + cGame.field_0353[n87] + method_0482(n87, cGame.field_0209);
                        if (n89 > 370) {
                            final int min = Math.min(4096, 3481600 / n89);
                            final int n91 = 88 + (n88 * n >> 12);
                            final int n92 = 110 - (n90 * n >> 12);
                            if ((cGame.field_0355[n87] & 0x2000) == 0x0 || Math.abs(method_0484(n87, cGame.field_0209)) <= 200) {
                                if (cGame.field_0199 == 7) {
                                    if ((cGame.field_0355[n87] & 0x1000) != 0x0 && cGame.field_0432 <= 0) {
                                        cGame.field_0432 = field_375;
                                        cGame.field_0433 = 3276;
                                    }
                                    if (cGame.field_0432 == field_375 && cGame.field_0433 > 0) {
                                        cGame.field_0433 -= cGame.field_0190;
                                        final int n93 = 88 + ((n88 + 150) * n >> 12);
                                        final int n94 = 88 + ((n88 - 150) * n >> 12);
                                        final int n95 = 110 - ((n90 - 200) * n >> 12);
                                        method_0532(n91, n92, n91, n95, false);
                                        method_0533(n91, n92, n93, n95, false);
                                        method_0533(n91, n92, n94, n95, false);
                                        method_0529(16777215, 5592575, 7829367, 2237047);
                                        cGame.field_0610 = 0;
                                    }
                                    if (cGame.field_0433 <= 0 && cGame.field_0432 >= 0) {
                                        cGame.field_0432 = -1;
                                        method_0537();
                                    }
                                }
                                if ((Math.abs(cGame.field_0357[n87] - method_0483(n87, cGame.field_0209)) < 50 || method_0483(n87, cGame.field_0210) > method_0483(n87, cGame.field_0209)) && (cGame.field_0355[n87] & 0x800) != 0x0) {
                                    b = !b;
                                }
                                class_0000 class_0000 = null;
                                Graphics graphics = null;
                                int n96 = 0;
                                int n97 = 0;
                                int n98 = 0;
                                int n99 = 0;
                                int n103 = 0;
                                Label_2898: {
                                    if ((cGame.field_0356[n87] & 0x1F) == 0x10 && method_0482(n87, cGame.field_0209) < 0) {
                                        if (3 * Math.min(min, 4096) - 1 >> 12 < 1) {
                                            continue;
                                        }
                                        class_0000 = cGame.field_0238[13];
                                        graphics = cGame.field_0179;
                                        n96 = cGame.field_0338[cGame.field_0321[cGame.field_0411.field_0079]];
                                        n97 = (cGame.field_0195 >> 1) % 5;
                                        n98 = n91;
                                        n99 = 110 - ((cGame.field_0370[i] + cGame.field_0353[n87]) * n >> 12);
                                    }
                                    else if ((cGame.field_0355[n87] & 0x80) != 0x0) {
                                        if ((cGame.field_0356[n87] & 0x1F) == 0x7) {
                                            final int n100 = 110 - ((800 + cGame.field_0370[i]) * n >> 12);
                                            cGame.field_0179.setColor(16777215);
                                            cGame.field_0179.drawLine(n91, n100, n91, n92);
                                        }
                                        final int n101;
                                        if ((n101 = (cGame.field_0356[n87] & 0xE0) >> 5) == 1) {
                                            method_0215(18 + n87, 0, min, n91, n92, b ? 2 : 0);
                                            continue;
                                        }
                                        if ((cGame.field_0356[n87] & 0x1F) != 0xC) {
                                            method_0215(18 + n87, (cGame.field_0195 >> 1) % n101, min, n91, n92, b ? 2 : 0);
                                            continue;
                                        }
                                        if (Math.abs(method_0481(cGame.field_0211) - cGame.field_0362[n6]) < 270) {
                                            method_0215(18 + n87, 1, min, n91, n92, b ? 2 : 0);
                                            continue;
                                        }
                                        method_0215(18 + n87, 0, min, n91, n92, b ? 2 : 0);
                                        continue;
                                    }
                                    else {
                                        if ((cGame.field_0356[n87] & 0x1F) != 0xD) {
                                            continue;
                                        }
                                        final int n102 = 0 + (4 * Math.min(min, 4096) - 1 >> 12);
                                        class_0000 = cGame.field_0238[43];
                                        graphics = cGame.field_0179;
                                        n96 = n102;
                                        n97 = (cGame.field_0195 >> 1) % 2;
                                        n98 = n91;
                                        n99 = n92;
                                        if (b) {
                                            n103 = 1;
                                            break Label_2898;
                                        }
                                    }
                                    n103 = 0;
                                }
                                class_0000.method_0014(graphics, n96, n97, n98, n99, n103, 0, 0);
                            }
                        }
                    }
                }
                if (i <= 12) {
                    final short n104 = cGame.field_0377[i];
                    final class_0002[] array2 = cGame.field_0378[i];
                    for (short n105 = 0; n105 < n104; ++n105) {
                        final int field_377;
                        if ((field_377 = array2[n105].field_0060) == 0) {
                            array2[n105].method_0115();
                        }
                        else if (field_377 == 1) {
                            array2[n105].method_0126();
                        }
                        else if (field_377 == 2) {
                            array2[n105].method_0129();
                        }
                        else if (field_377 == 7) {
                            array2[n105].method_0064();
                        }
                        else if (field_377 == 3) {
                            array2[n105].method_0189();
                        }
                        else if (field_377 == 4) {
                            class_0002.method_0196(array2[n105].field_0132, array2[n105].field_0133, array2[n105].field_0134);
                        }
                        else if (field_377 == 5) {
                            class_0002.method_0197(array2[n105].field_0132, array2[n105].field_0133, array2[n105].field_0134);
                        }
                        else if (field_377 == 6) {
                            array2[n105].method_0192();
                        }
                    }
                }
            }
        }
        method_0449(cGame.field_0179, 0, 25, 176, 153);
    }
    
    static int method_0481(final int n) {
        if ((cGame.field_0355[n] & 0x8) != 0x0) {
            return cGame.field_0357[n] * class_0001.field_0047[512 - (cGame.field_0209 << cGame.field_0358[n] >> 12) & 0x7FF] >> 12;
        }
        return 0;
    }
    
    static int method_0482(final int n, final int n2) {
        if ((cGame.field_0355[n] & 0x10) != 0x0) {
            return cGame.field_0357[n] * class_0001.field_0047[512 - (n2 << cGame.field_0358[n] >> 12) & 0x7FF] >> 12;
        }
        return 0;
    }
    
    private static int method_0483(final int n, final int n2) {
        if ((cGame.field_0355[n] & 0x10) != 0x0 || (cGame.field_0355[n] & 0x8) != 0x0) {
            return cGame.field_0357[n] * class_0001.field_0047[512 - (n2 << cGame.field_0358[n] >> 12) & 0x7FF] >> 12;
        }
        return 0;
    }
    
    private static int method_0484(final int n, final int n2) {
        if ((cGame.field_0355[n] & 0x2000) != 0x0) {
            return cGame.field_0357[n] * class_0001.field_0047[512 - ((n2 << cGame.field_0358[n] >> 12) + 1024) & 0x7FF] >> 12;
        }
        return 0;
    }
    
    static int method_0485(int n) {
        if (--n >= 0) {
            return n;
        }
        return n + cGame.field_0317;
    }
    
    static int method_0486(int n) {
        if (++n < cGame.field_0317) {
            return n;
        }
        return n - cGame.field_0317;
    }
    
    private static void method_0487(final int n, final int n2, final int n3, final int n4) {
        final int n5 = cGame.field_0368[n4];
        final int n6 = cGame.field_0368[n4 + 1];
        final int n7 = cGame.field_0369[n4];
        final int n8 = cGame.field_0369[n4 + 1];
        final int n9 = cGame.field_0370[n4];
        final int n10 = cGame.field_0370[n4 + 1];
        final int n11 = n5 - n6 << 12 >> 9;
        final int n12 = n7 - n8 << 12 >> 9;
        final int n13 = n9 - n10 << 12 >> 9;
        final int n14 = n5;
        final int n15 = n7;
        final int n16 = n9;
        final int n17 = n5 - (n11 * 80 >> 12);
        final int n18 = n7 - (n12 * 80 >> 12);
        final int n19 = n9 - (n13 * 80 >> 12);
        final int n20 = n5 - (n11 * (n2 - 80) >> 12);
        final int n21 = n7 - (n12 * (n2 - 80) >> 12);
        final int n22 = n9 - (n13 * (n2 - 80) >> 12);
        final int n23 = n5 - (n11 * n2 >> 12);
        final int n24 = n7 - (n12 * n2 >> 12);
        final int n25 = n9 - (n13 * n2 >> 12);
        final int n26 = n >> 1;
        final int n27 = n3 - n26 + n20;
        final int n28 = n3 + n26 + n20;
        final int n29 = n3 + n23;
        final int n30 = n3 - n26 + n14;
        final int n31 = n3 + n26 + n14;
        final int n32 = n3 + n17;
        if (n24 > 370 && n15 != 0 && n21 != 0 && n18 != 0) {
            cGame.field_0579 = cGame.field_0578;
            final int n33 = (cGame.field_0262 << 12) / n15;
            final int n34 = (cGame.field_0262 << 12) / n24;
            final int n35 = (cGame.field_0262 << 12) / n21;
            final int n36 = (cGame.field_0262 << 12) / n18;
            final int n37 = 88 + (n27 * n35 >> 12);
            final int n38 = 88 + (n28 * n35 >> 12);
            final int n39 = 88 + (n29 * n34 >> 12);
            final int n40 = 88 + (n30 * n33 >> 12);
            final int n41 = 88 + (n31 * n33 >> 12);
            final int n42 = 88 + (n32 * n36 >> 12);
            final int n43 = 110 - (n16 * n33 >> 12);
            final int n44 = 110 - (n25 * n34 >> 12);
            final int n45 = 110 - (n19 * n36 >> 12);
            final int n46 = 110 - (n22 * n35 >> 12);
            if (n43 > n44) {
                if (n46 > n44) {
                    final int n47 = (n39 - n37 << 12) / (n46 - n44);
                    final int n48 = (n39 - n38 << 12) / (n46 - n44);
                    for (int i = n44; i < n46; ++i) {
                        if (i > 178) {
                            break;
                        }
                        final int n49 = n37 + (n47 * (n46 - i) >> 12);
                        final int n50 = n38 + (n48 * (n46 - i) >> 12);
                        cGame.field_0179.setColor(method_0488());
                        cGame.field_0179.drawLine(n49, i, n50, i);
                    }
                }
                if (n45 > n46 && n43 > n46) {
                    final int n51 = (n37 - n40 << 12) / (n43 - n46);
                    final int n52 = (n38 - n41 << 12) / (n43 - n46);
                    for (int j = n46; j < n45; ++j) {
                        if (j > 178) {
                            break;
                        }
                        final int n53 = n40 + (n51 * (n43 - j) >> 12);
                        final int n54 = n41 + (n52 * (n43 - j) >> 12);
                        cGame.field_0179.setColor(method_0488());
                        cGame.field_0179.drawLine(n53, j, n54, j);
                    }
                }
                if (n43 > n45 && n43 > n46) {
                    final int n55 = (n37 - n40 << 12) / (n43 - n46);
                    final int n56 = (n42 - n40 << 12) / (n43 - n45);
                    final int n57 = (n42 - n41 << 12) / (n43 - n45);
                    final int n58 = (n38 - n41 << 12) / (n43 - n46);
                    for (int k = n45; k < n43; ++k) {
                        if (k > 178) {
                            break;
                        }
                        final int n59 = n40 + (n55 * (n43 - k) >> 12);
                        final int n60 = n40 + (n56 * (n43 - k) >> 12);
                        cGame.field_0179.setColor(method_0488());
                        cGame.field_0179.drawLine(n59, k, n60, k);
                        cGame.field_0179.drawLine(n41 + (n57 * (n43 - k) >> 12), k, n41 + (n58 * (n43 - k) >> 12), k);
                    }
                }
                cGame.field_0179.setColor(7388927);
                cGame.field_0179.drawLine(n37 - 1, n46, n39, n44);
                cGame.field_0179.drawLine(n38, n46, n39, n44);
                cGame.field_0179.drawLine(n37 - 1, n46, n40 - 1, n43);
                cGame.field_0179.drawLine(n38, n46, n41, n43);
                cGame.field_0179.drawLine(n40 - 1, n43, n42, n45);
                cGame.field_0179.drawLine(n41, n43, n42, n45);
            }
        }
    }
    
    private static int method_0488() {
        ++cGame.field_0579;
        if (cGame.field_0579 >= cGame.field_0577.length) {
            cGame.field_0579 = 0;
        }
        return cGame.field_0577[cGame.field_0579];
    }
    
    private static void method_0489() {
        cGame.field_0578 += 3;
        if (cGame.field_0578 >= cGame.field_0577.length) {
            cGame.field_0578 -= cGame.field_0577.length;
        }
    }
    
    private static void method_0490(final short[] array, final int n) {
        final int n2;
        if ((n2 = n + array[2]) <= 0 || n2 >= 8) {
            return;
        }
        final int n3;
        if ((n3 = n + array[5]) <= 0 || n3 >= 8) {
            return;
        }
        final int n4 = array[0] + cGame.field_0368[n2] + (array[6] * class_0001.field_0047[512 - (cGame.field_0209 << array[8] >> 12) & 0x7FF] >> 12);
        final int n5 = array[1] + cGame.field_0370[n2];
        final int n6 = array[3] + cGame.field_0368[n3] + (array[7] * class_0001.field_0047[512 - (cGame.field_0209 << array[9] >> 12) & 0x7FF] >> 12);
        final int n7 = array[4] + cGame.field_0370[n3];
        final int n8 = cGame.field_0380[n2];
        final int n9 = cGame.field_0380[n3];
        final int n10 = 88 + (n4 * n8 >> 12);
        final int n11 = 110 - (n5 * n8 >> 12);
        final int n12 = 88 + (n6 * n9 >> 12);
        final int n13 = 110 - (n7 * n9 >> 12);
        cGame.field_0179.setColor(16646144);
        cGame.field_0179.drawLine(n10, n11, n12, n13);
        cGame.field_0179.setColor(16675584);
        cGame.field_0179.drawLine(n10 + 1, n11, n12 + 1, n13);
        cGame.field_0179.drawLine(n10 - 1, n11, n12 - 1, n13);
    }
    
    private static void method_0491(final int n, final int n2, final int n3, final int n4) {
        if (n <= 0) {
            return;
        }
        final int n5 = cGame.field_0368[n4];
        final int n6 = cGame.field_0368[n4 + 1];
        final int n7 = cGame.field_0369[n4];
        final int n8 = cGame.field_0369[n4 + 1];
        final int n9 = cGame.field_0370[n4];
        final int n10 = cGame.field_0370[n4 + 1];
        final int n11 = n5 - n6 << 12 >> 9;
        final int n12 = n7 - n8 << 12 >> 9;
        final int n13 = n9 - n10 << 12 >> 9;
        final int n14 = n >> 1;
        final int n15 = cGame.field_0393 << 1;
        int n16 = n6;
        int n17 = n8;
        int n18 = n10;
        final int n20;
        final int n19 = (n20 = n2 / cGame.field_0393) * cGame.field_0392 >> 7;
        final int n21 = n20 - n19;
        int n22 = n19;
        int n23 = 0;
        for (int i = 0; i <= n15; ++i) {
            final int n24 = n6 + (n11 * (n22 + n23) >> 12);
            final int n25 = n8 + (n12 * (n22 + n23) >> 12);
            final int n26 = n10 + (n13 * (n22 + n23) >> 12);
            final int n27;
            if ((n27 = (((i & 0x1) == 0x0) ? cGame.field_0390 : cGame.field_0391)) != -65281) {
                final int n28 = n3 - n14 + n24;
                final int n29 = n3 + n14 + n24;
                final int n30 = n3 - n14 + n16;
                final int n31 = n3 + n14 + n16;
                if (n17 > 370 && n25 != 0) {
                    final int n32 = (cGame.field_0262 << 12) / n25;
                    final int n33 = (cGame.field_0262 << 12) / n17;
                    final int n34 = 88 + (n28 * n32 >> 12);
                    final int n35 = 88 + (n29 * n32 >> 12);
                    final int n36 = 88 + (n30 * n33 >> 12);
                    final int n37 = 88 + (n31 * n33 >> 12);
                    final int n38 = 110 - (n26 * n32 >> 12);
                    final int n39 = 110 - (n18 * n33 >> 12);
                    if (n38 >= n39) {
                        method_0492(n34, n35, n36, n37, n38, n39, n27);
                    }
                }
            }
            n16 = n24;
            n17 = n25;
            n18 = n26;
            if ((i & 0x1) == 0x0) {
                n23 += n21;
            }
            else {
                n22 += n19;
            }
        }
    }
    
    private static void method_0492(final int n, final int n2, final int n3, final int n4, final int n5, final int n6, final int color) {
        cGame.field_0179.setColor(color);
        if (n5 == n6) {
            cGame.field_0179.drawLine(n, n6, n2, n6);
            return;
        }
        final int n7 = (n3 - n << 12) / (n5 - n6);
        final int n8 = (n4 - n2 << 12) / (n5 - n6);
        for (int i = n6; i < n5; ++i) {
            if (i > 178) {
                return;
            }
            cGame.field_0179.drawLine(n + (n7 * (n5 - i) >> 12), i, n2 + (n8 * (n5 - i) >> 12), i);
        }
    }
    
    private static void method_0493(final int n, final boolean field_592, final boolean field_593, final class_0000 field_594, final int field_595, final int field_596, final int field_597, final int field_598, final int field_599, final int field_600, final int field_601, final int field_602, final int field_603) {
        cGame.field_0580 = new int[350];
        cGame.field_0581 = new int[4];
        cGame.field_0582 = 0;
        cGame.field_0583 = 0;
        cGame.field_0584 = 0;
        cGame.field_0585 = 0;
        cGame.field_0587 = false;
        cGame.field_0591 = n;
        cGame.field_0592 = field_592;
        cGame.field_0593 = field_593;
        cGame.field_0594 = field_594;
        cGame.field_0596 = field_596;
        cGame.field_0597 = field_597;
        cGame.field_0598 = field_595;
        cGame.field_0599 = field_598;
        cGame.field_0600 = field_599;
        cGame.field_0601 = field_600;
        cGame.field_0602 = field_601;
        cGame.field_0603 = field_602;
        cGame.field_0604 = field_603;
        cGame.field_0595 = cGame.field_0238[56];
        cGame.field_0605 = 0;
    }
    
    private static void method_0494() {
        cGame.field_0587 = false;
        cGame.field_0580 = null;
        cGame.field_0581 = null;
        cGame.field_0594 = null;
        cGame.field_0595 = null;
    }
    
    private static void method_0495() {
        if (!cGame.field_0588) {
            return;
        }
        int n = 0;
        final byte b = (byte)(155 / (cGame.field_0600 >> 12) & 0xFF);
        final int n2 = (cGame.field_0411 == null) ? 0 : (cGame.field_0586 - ((cGame.field_0411.field_0081 >= 0) ? 1 : -1) * (Math.abs(cGame.field_0411.field_0081) >> 4));
        for (int i = 0; i < cGame.field_0582; ++i) {
            int n3 = cGame.field_0580[n + 0] >> 12;
            int n4 = cGame.field_0580[n + 1] >> 12;
            if (cGame.field_0592) {
                n4 = 178 - (n4 - 25);
            }
            if (cGame.field_0593) {
                n3 += n2;
            }
            if (n3 >= 0 && n3 <= 176 && n4 >= 25 && n4 <= 178) {
                final int n5 = cGame.field_0580[n + 2];
                cGame.field_0179.setColor(16777215);
                if (cGame.field_0594 != null) {
                    cGame.field_0594.method_0015(cGame.field_0179, n5, n3, n4, 0, 0, 0);
                }
                else if (cGame.field_0598 == 1) {
                    cGame.field_0179.fillArc(n3, n4, n5, n5, 0, 360);
                }
                else if (cGame.field_0598 == 3) {
                    final byte b2 = (byte)(((cGame.field_0580[n + 3] & 0xFF) * b & 0xFF) + 100);
                    cGame.field_0179.setColor((b2 << 16) + (b2 << 8) + b2);
                    cGame.field_0179.drawLine((cGame.field_0580[n + 5] >> 12) + n2, cGame.field_0580[n + 6] >> 12, n3, n4);
                }
                else if (cGame.field_0598 == 2) {
                    cGame.field_0179.drawArc(n3, n4, n5, n5, 0, 360);
                }
                else if (cGame.field_0598 == 4) {
                    cGame.field_0179.setColor(cGame.field_0590[cGame.field_0580[n + 3] % 3]);
                    final int n6 = n5 >> 1;
                    final int n7 = ((((cGame.field_0199 == 2) ? cGame.field_0188 : cGame.field_0195)) & 0x1) != 0x0 ? n6 : (-n6);
                    method_0218(cGame.field_0179, n3, n4 - n6, n3, n4 + n6, n3 + n6, n4 + n7);
                    method_0218(cGame.field_0179, n3, n4 - n6, n3, n4 + n6, n3 - n6, n4 - n7);
                }
            }
            n += 7;
        }
        if (cGame.field_0595 != null) {
            int n9 = 0;
            for (int j = 0; j < Math.min(cGame.field_0582, 2); ++j) {
                cGame.field_0595.method_0015(cGame.field_0179, cGame.field_0605, cGame.field_0581[0 + n9], cGame.field_0581[1 + n9], 0, 0, 0);
                n9 += 2;
            }
        }
    }
    
    private static void method_0496(final int n) {
        if (!cGame.field_0588) {
            return;
        }
        cGame.field_0583 += n;
        cGame.field_0584 += n;
        cGame.field_0585 += n;
        if (cGame.field_0587 && cGame.field_0582 < cGame.field_0591 && cGame.field_0583 >= cGame.field_0604) {
            method_0499();
        }
        method_0497();
        method_0498();
    }
    
    private static void method_0497() {
        if (!cGame.field_0588) {
            return;
        }
        int n = 0;
        if (cGame.field_0584 <= 409) {
            return;
        }
        cGame.field_0584 = 0;
        for (int i = 0; i < cGame.field_0582; ++i) {
            field_0580[n + 4] += ((cGame.field_0598 == 3) ? (cGame.field_0580[n + 3] * cGame.field_0603) : cGame.field_0603);
            if (cGame.field_0580[n + 4] > cGame.field_0602) {
                cGame.field_0580[n + 4] = cGame.field_0602;
            }
            n += 7;
        }
    }
    
    private static void method_0498() {
        if (!cGame.field_0588) {
            return;
        }
        if (cGame.field_0585 <= 204) {
            return;
        }
        int n = 0;
        cGame.field_0585 = 0;
        int i = 0;
        while (i < cGame.field_0582) {
            cGame.field_0580[n + 5] = cGame.field_0580[n + 0];
            cGame.field_0580[n + 6] = cGame.field_0580[n + 1];
            final int n2 = cGame.field_0580[n + 4];
            if (cGame.field_0598 == 3) {
                field_0580[n + 0] += 819 * n2 >> 12;
            }
            else {
                field_0580[n] += cGame.field_0580[n + 3] * ((class_0001.method_0039(0, 100) > 50) ? 1 : -1);
            }
            final int[] field_582 = cGame.field_0580;
            final int n5 = n + 1;
            field_582[n5] += n2;
            if (cGame.field_0580[n + 1] > 851968 || cGame.field_0580[n + 0] <= -1638400 || cGame.field_0580[n + 0] >= 2359296) {
                method_0500(i);
                if (!cGame.field_0587) {
                    continue;
                }
                method_0499();
            }
            else {
                n += 7;
                ++i;
            }
        }
        if (cGame.field_0595 != null) {
            int n6 = 0;
            for (int j = 0; j < Math.min(cGame.field_0582, 2); ++j) {
                cGame.field_0581[0 + n6] = class_0001.method_0039(0, 176);
                cGame.field_0581[1 + n6] = class_0001.method_0039(cGame.field_0379 + 10, 178);
                n6 += 2;
            }
            ++cGame.field_0605;
            if (cGame.field_0605 > 2) {
                cGame.field_0605 = 0;
            }
        }
    }
    
    private static void method_0499() {
        if (!cGame.field_0588) {
            return;
        }
        final int n = cGame.field_0582 * 7;
        cGame.field_0583 = 0;
        cGame.field_0580[n + 0] = class_0001.method_0039(-1638400, 2359296);
        cGame.field_0580[n + 1] = class_0001.method_0039(-20480, -40960);
        cGame.field_0580[n + 2] = class_0001.method_0039(cGame.field_0596, cGame.field_0597);
        cGame.field_0580[n + 3] = class_0001.method_0039(cGame.field_0599, cGame.field_0600);
        cGame.field_0580[n + 4] = cGame.field_0601;
        cGame.field_0580[n + 5] = cGame.field_0580[n + 0];
        cGame.field_0580[n + 6] = cGame.field_0580[n + 1];
        if (cGame.field_0598 == 3) {
            cGame.field_0580[n + 3] >>= 12;
        }
        ++cGame.field_0582;
    }
    
    private static void method_0500(final int n) {
        if (!cGame.field_0588) {
            return;
        }
        int n2 = (cGame.field_0582 - 1) * 7;
        int n3 = n * 7;
        for (int i = 0; i < 7; ++i) {
            cGame.field_0580[n3++] = cGame.field_0580[n2++];
        }
        --cGame.field_0582;
    }
    
    private static void method_0501() throws Exception {
        switch (cGame.field_0199) {
            case 0: {
                method_0514();
                return;
            }
            case 1: {
                method_0515();
                return;
            }
            case 2: {
                method_0516();
                return;
            }
            case 3: {
                method_0517();
                return;
            }
            case 4: {
                method_0518();
                return;
            }
            case 5: {
                method_0519();
                return;
            }
            case 6: {
                if (!method_0243(cGame.field_0217++)) {
                    method_0394(4);
                    return;
                }
                break;
            }
            case 7: {
                method_0512();
                return;
            }
            case 8: {
                method_0513();
                break;
            }
        }
    }
    
    private static void method_0502(final int n) {
        if (cGame.field_0409[n].field_0124 <= 0) {
            return;
        }
        final int n2 = cGame.field_0410[cGame.field_0409[n].field_0124 - 1];
        if (cGame.field_0219[5 + n] <= cGame.field_0219[5 + n2]) {
            cGame.field_0219[5 + n] = cGame.field_0219[5 + n2] + 115 + 10 * n;
        }
    }
    
    private static boolean method_0503() {
        if (cGame.field_0218[5] == 2) {
            return true;
        }
        if (cGame.field_0218[5] == 3) {
            if (cGame.field_0219[16] > cGame.field_0219[17]) {
                return true;
            }
            if (cGame.field_0219[16] < cGame.field_0219[17]) {
                return false;
            }
        }
        return cGame.field_0411.field_0124 == 0;
    }
    
    private static boolean method_0504() {
        if (cGame.field_0218[5] == 3) {
            if (cGame.field_0219[16] < cGame.field_0219[17]) {
                return true;
            }
            if (cGame.field_0219[16] > cGame.field_0219[17]) {
                return false;
            }
        }
        return cGame.field_0411.field_0124 == cGame.field_0409.length - 1;
    }
    
    private static int method_0505() {
        if (method_0503()) {
            return 2;
        }
        if (method_0504()) {
            return 4;
        }
        return 3;
    }
    
    private static void method_0506() {
        cGame.field_0416 = 0;
        cGame.field_0417 = false;
    }
    
    private static boolean method_0507() throws Exception {
        final int field_191 = cGame.field_0189;
        cGame.field_0194 += field_0190;
        ++cGame.field_0195;
        cGame.field_0233 += field_0190;
        if (cGame.field_0233 > 2457) {
            cGame.field_0233 -= 2457;
        }
        if (cGame.field_0411.field_0126 > cGame.field_0419 && !cGame.field_0220) {
            for (int i = 0; i < cGame.field_0410.length; ++i) {
                final int n = cGame.field_0410[i];
                if (cGame.field_0218[5] == 3) {
                    cGame.field_0219[16 + n] = cGame.field_0409[n].field_0115;
                }
                if (cGame.field_0409[n].field_0126 > cGame.field_0419) {
                    cGame.field_0219[0 + n] = cGame.field_0409[n].field_0124;
                    cGame.field_0219[5 + n] = cGame.field_0409[n].method_0182(cGame.field_0419);
                    if (cGame.field_0409[n] == cGame.field_0411) {
                        cGame.field_0219[10] = cGame.field_0411.method_0183(cGame.field_0419);
                    }
                    method_0502(n);
                }
                else {
                    cGame.field_0219[5 + n] = 0;
                }
            }
            cGame.field_0220 = true;
            class_0001.method_0048(method_0505(), 0, 1);
            if (cGame.field_0411.field_0124 == 0) {
                method_0494();
                method_0493(50, false, false, null, 4, 7, 7, 4096, 20480, 20480, 61440, 409, 40);
            }
        }
        else if (cGame.field_0220) {
            for (int j = 0; j < cGame.field_0410.length; ++j) {
                final int n2 = cGame.field_0410[j];
                if (cGame.field_0409[n2].field_0126 > cGame.field_0419 && cGame.field_0219[5 + n2] == 0) {
                    cGame.field_0219[0 + n2] = cGame.field_0409[n2].field_0124;
                    cGame.field_0219[5 + n2] = cGame.field_0409[n2].method_0182(cGame.field_0419);
                    method_0502(n2);
                }
            }
            if (cGame.field_0221 > 12288L && cGame.field_0182[5] < 0) {
                for (int k = 1; k < cGame.field_0410.length; ++k) {
                    final int n3 = cGame.field_0410[k];
                    if (cGame.field_0409[n3].field_0126 <= cGame.field_0419) {
                        cGame.field_0219[5 + n3] = cGame.field_0219[5 + cGame.field_0410[k - 1]] + 200;
                        cGame.field_0219[0 + n3] = k;
                        method_0502(n3);
                    }
                }
                method_0237(true, false);
                return false;
            }
            cGame.field_0221 += field_0190;
        }
        if (cGame.field_0417) {
            for (int l = 0; l < cGame.field_0409.length; ++l) {
                int field_192;
                if ((field_192 = cGame.field_0409[l].field_0126) < 0) {
                    field_192 = 0;
                }
                if (field_192 <= cGame.field_0419) {
                    final int[] field_193 = cGame.field_0409[l].field_0127;
                    final int n4 = field_192;
                    field_193[n4] += field_191;
                }
                if (cGame.field_0409[l].field_0060 == 0) {
                    cGame.field_0231 += field_191;
                }
            }
            if (cGame.field_0228 > 0) {
                cGame.field_0228 = Math.max(cGame.field_0228 - field_0190, 0);
            }
            if (cGame.field_0218[5] == 3 && cGame.field_0254 > 0) {
                cGame.field_0254 = Math.max(0, cGame.field_0254 - field_0190);
            }
            for (int n5 = cGame.field_0425 - 1; n5 >= 0; --n5) {
                if (cGame.field_0423[n5] != 0) {
                    final int[] field_194 = cGame.field_0423;
                    final int n6 = n5;
                    field_194[n6] -= field_0190;
                    if (cGame.field_0423[n5] <= 0) {
                        final short[] field_195 = cGame.field_0363;
                        final short n7 = cGame.field_0424[n5];
                        field_195[n7] &= (short)(-32769);
                        if (cGame.field_0425 > 1) {
                            final int n8 = cGame.field_0423[n5];
                            cGame.field_0423[n5] = cGame.field_0423[cGame.field_0425 - 1];
                            cGame.field_0423[cGame.field_0425 - 1] = n8;
                            final short n9 = cGame.field_0424[n5];
                            cGame.field_0424[n5] = cGame.field_0424[cGame.field_0425 - 1];
                            cGame.field_0424[cGame.field_0425 - 1] = n9;
                        }
                        --cGame.field_0425;
                    }
                }
            }
            if (cGame.field_0340 > 0) {
                cGame.field_0340 = Math.max(cGame.field_0340 - field_0190, 0);
            }
            cGame.field_0210 = cGame.field_0209;
            cGame.field_0209 += field_0190;
            if (cGame.field_0218[5] == 2 && cGame.field_0411.field_0126 <= cGame.field_0419) {
                cGame.field_0212 -= field_191;
                if (cGame.field_0214 > 0) {
                    cGame.field_0214 -= field_0190;
                    cGame.field_0214 = Math.max(cGame.field_0214, 0);
                }
                if (cGame.field_0212 <= 0) {
                    cGame.field_0212 = 0;
                    method_0520();
                    return false;
                }
            }
            method_0473();
            method_0476(field_0190);
            method_0453(field_0190);
            method_0456();
            if (cGame.field_0411.field_0110 == 3) {
                method_0458();
            }
            return true;
        }
        if (cGame.field_0416 <= 0 && !cGame.field_0436) {
            cGame.field_0606 = 0L;
            cGame.field_0607 = 0L;
            class_0001.method_0048(1, 0, 1);
            cGame.field_0435 = true;
            cGame.field_0436 = true;
            return false;
        }
        if (cGame.field_0264 == 350) {
            cGame.field_0416 += cGame.field_0190;
        }
        if (cGame.field_0416 > 17611) {
            cGame.field_0193 = cGame.field_0186;
            class_0001.method_0063(0, 1);
            class_0001.method_0048(5 + cGame.field_0218[4], 0, -1);
            cGame.field_0264 = 350;
            cGame.field_0417 = true;
            ++cGame.field_0225;
            cGame.field_0610 = 0;
            cGame.field_0436 = false;
        }
        for (int n10 = 0; n10 < cGame.field_0412.length; ++n10) {
            if (cGame.field_0416 >= 17411) {
                cGame.field_0412[n10].method_0091(false, true);
            }
            cGame.field_0412[n10].field_0098 ^= -1;
        }
        if (cGame.field_0182[5] > 0) {
            if (cGame.field_0416 >= 11877 && cGame.field_0416 <= 17611 && cGame.field_0182[5] == 1) {
                cGame.field_0411.method_0091(true, true);
            }
            cGame.field_0226 = true;
            if (cGame.field_0182[5] == 1) {
                cGame.field_0227 = cGame.field_0186;
            }
        }
        else {
            cGame.field_0226 = false;
            cGame.field_0227 = 0L;
        }
        method_0474(field_0190 * 1000 >> 12);
        method_0453(0);
        return true;
    }
    
    private static void method_0508() {
        try {
            if (class_0001.method_0056(1, 0)) {
                class_0001.method_0050(0);
            }
            else {
                class_0001.method_0060(0);
                class_0001.method_0046(1, 0);
                class_0001.method_0046(5 + cGame.field_0218[4], 1);
            }
            cGame.field_0436 = false;
        }
        catch (final Throwable t) {}
    }
    
    private static void method_0509() {
        method_0493(50, false, false, null, 4, 7, 7, 4096, 20480, 20480, 61440, 409, 40);
    }
    
    private static void method_0510() {
        cGame.field_0228 = 0;
        cGame.field_0379 = 178;
        cGame.field_0193 = 0L;
        cGame.field_0436 = false;
        method_0452();
        method_0537();
        cGame.field_0194 = 0L;
        cGame.field_0195 = 0;
        cGame.field_0411.method_0160(0, 0, 0, true);
        cGame.field_0411.field_0163 = false;
        cGame.field_0302 = -1;
        for (int i = 0; i < cGame.field_0413.length; ++i) {
            cGame.field_0413[i].method_0097();
            cGame.field_0413[i].method_0160(0, 0, 0, true);
        }
        if (cGame.field_0412 != null) {
            for (int j = 0; j < cGame.field_0412.length; ++j) {
                cGame.field_0412[j].method_0139();
                cGame.field_0412[j].method_0160(0, 0, 0, true);
            }
        }
        for (int k = 0; k < cGame.field_0409.length; ++k) {
            cGame.field_0409[k].field_0062 = true;
            for (int l = 0; l < cGame.field_0409[k].field_0127.length; ++l) {
                cGame.field_0409[k].field_0127[l] = 0;
            }
        }
        cGame.field_0228 = 0;
        cGame.field_0230 = false;
        if (cGame.field_0218[5] == 3) {
            for (int n = 0; n < field_0428.length; ++n) {
                field_0428[n].field_0062 = true;
                field_0428[n].method_0160(field_0428[n].field_0115, 0, field_0428[n].field_0116, false);
                field_0428[n].field_0065 = -1;
                field_0428[n].field_0105 = 0;
            }
            cGame.field_0430 = cGame.field_0429;
            cGame.field_0431 = cGame.field_0429;
            cGame.field_0254 = 0;
        }
        for (int n2 = 0; n2 < cGame.field_0415.length; ++n2) {
            cGame.field_0415[n2].method_0097();
        }
        if (cGame.field_0588) {
            if (cGame.field_0589 == 1) {
                method_0493(50, false, true, null, 1, 1, 5, 4096, 16384, 8192, 40960, 409, 204);
            }
            else if (cGame.field_0589 == 3) {
                method_0493(50, false, true, null, 3, 1, 5, 4096, 135168, 8192, 204800, 4096, 204);
            }
            else {
                method_0509();
            }
        }
        cGame.field_0423 = new int[3];
        cGame.field_0424 = new short[3];
        cGame.field_0425 = 0;
        for (int n3 = 0; n3 < 3; ++n3) {
            cGame.field_0423[n3] = 0;
            cGame.field_0424[n3] = -1;
        }
        cGame.field_0411.field_0079 = 0;
        cGame.field_0411.field_0083 = 0;
        if (cGame.field_0223) {
            method_0511(cGame.field_0551);
        }
        else {
            method_0511(null);
        }
        cGame.field_0262 = 128;
        cGame.field_0263 = cGame.field_0262 << 12;
        cGame.field_0264 = 1150;
        cGame.field_0265 = 0;
        cGame.field_0266 = 0;
        cGame.field_0267 = cGame.field_0411.field_0079;
        cGame.field_0268 = cGame.field_0411.field_0083 - 850;
        cGame.field_0269 = cGame.field_0411.field_0081;
        cGame.field_0270 = 0;
        cGame.field_0271 = 0;
        cGame.field_0272 = 0;
        if (cGame.field_0268 < 0) {
            cGame.field_0268 += 512;
            cGame.field_0267 = method_0485(cGame.field_0267);
        }
        for (int n4 = 0; n4 < cGame.field_0375.length; ++n4) {
            cGame.field_0375[n4] = 0;
        }
        for (int n5 = 0; n5 < cGame.field_0376.length; ++n5) {
            cGame.field_0376[n5] = 176;
        }
        for (int n6 = 0; n6 < cGame.field_0374.length; ++n6) {
            cGame.field_0374[n6] = 178;
        }
        for (int n7 = 0; n7 < cGame.field_0288.length; ++n7) {
            cGame.field_0289[n7] = 0;
            if ((cGame.field_0295[n7] & 0x2) != 0x0) {
                cGame.field_0290[n7] = 110 - cGame.field_0288[n7].getHeight() - cGame.field_0293[n7];
            }
            else {
                cGame.field_0290[n7] = cGame.field_0293[n7];
            }
        }
        for (int n8 = 0; n8 < cGame.field_0276; ++n8) {
            cGame.field_0287[n8] = false;
            cGame.field_0280[n8] = false;
            cGame.field_0281[n8] = 0;
            cGame.field_0278[n8] = 0;
        }
        cGame.field_0220 = false;
        method_0506();
        cGame.field_0221 = 0L;
        cGame.field_0210 = (cGame.field_0209 = 0);
        if (cGame.field_0218[5] == 3) {
            for (int n9 = 0; n9 < cGame.field_0409.length; ++n9) {
                cGame.field_0409[n9].field_0115 = 0;
                cGame.field_0409[n9].field_0116 = 0;
                cGame.field_0409[n9].field_0117 = 0;
                cGame.field_0409[n9].field_0102 = 1;
                cGame.field_0409[n9].field_0104 = cGame.field_0409[n9].method_0089();
            }
        }
        cGame.field_0340 = 0;
        for (int n10 = 0; n10 < cGame.field_0219.length; ++n10) {
            cGame.field_0219[n10] = 0;
        }
        method_0456();
        method_0458();
        for (int n11 = 0; n11 < cGame.field_0363.length; ++n11) {
            final short[] field_429 = cGame.field_0363;
            final int n12 = n11;
            field_429[n12] &= (short)(-32769);
        }
        for (int n13 = 0; n13 < cGame.field_0365.length; ++n13) {
            final int n14 = cGame.field_0363[n13] & 0x7000;
            if (cGame.field_0218[5] != 2 || n14 != 24576) {
                if (cGame.field_0218[5] != 3 || n14 != 24576) {
                    if (n14 == 12288) {
                        if ((cGame.field_0355[cGame.field_0361[cGame.field_0363[n13] & 0x7FF] & 0xFF] & 0x4) != 0x0) {
                            cGame.field_0365[n13] = 12288;
                        }
                        else {
                            cGame.field_0365[n13] = 0;
                        }
                    }
                    else {
                        cGame.field_0365[n13] = 0;
                    }
                }
            }
        }
        for (int n15 = 0; n15 < cGame.field_0418.length; ++n15) {
            cGame.field_0418[n15] = cGame.field_0186;
        }
        cGame.field_0231 = 0;
        cGame.field_0232 = 0;
        method_0460();
        if (cGame.field_0218[5] == 2) {
            cGame.field_0411.field_0102 = 0;
            cGame.field_0411.field_0104 = cGame.field_0411.method_0089();
            cGame.field_0212 = cGame.field_0213;
            cGame.field_0214 = 0;
        }
        cGame.field_0427 = 0;
        method_0205();
    }
    
    private static void method_0511(int[] array) {
        final int n;
        final int field_0081 = (n = cGame.field_0316 + (cGame.field_0315 * cGame.field_0313 >> 1)) - 200;
        final int field_82 = n + 200;
        if (array == null) {
            array = new int[cGame.field_0409.length];
            for (int i = 0; i < cGame.field_0409.length; ++i) {
                array[i] = cGame.field_0409.length - i - 1;
            }
        }
        for (int j = 0; j < cGame.field_0409.length; j = (byte)(j + 1)) {
            final class_0002 class_0002 = cGame.field_0409[j];
            final int field_83 = array[j];
            class_0002.field_0065 = j;
            class_0002.field_0070 = 0;
            class_0002.field_0126 = -1;
            if ((field_83 & 0x1) != 0x0) {
                class_0002.field_0081 = field_0081;
            }
            else {
                class_0002.field_0081 = field_82;
            }
            class_0002.method_0136(cGame.field_0317 - 1, 312, -200 * field_83);
            class_0002.field_0124 = field_83;
            cGame.field_0410[class_0002.field_0124] = j;
            if (class_0002.field_0060 == 1) {
                class_0002.field_0063 = 0;
            }
        }
    }
    
    private static void method_0512() throws Exception {
        if (!cGame.field_0435 && method_0507()) {
            method_0522();
            cGame.field_0200 = false;
        }
        if (cGame.field_0182[14] < 0) {
            method_0241();
            if (cGame.field_0442 == 23) {
                cGame.field_0443 = 1;
            }
            cGame.field_0200 = true;
        }
    }
    
    private static void method_0513() throws Exception {
        if (cGame.field_0200 || cGame.field_0445 != -1) {
            if (cGame.field_0207) {
                cGame.field_0443 = 1;
            }
            cGame.field_0200 = true;
            method_0522();
            method_0255();
        }
        method_0233();
    }
    
    private static void method_0514() {
        if (cGame.field_0200) {
            method_0449(cGame.field_0179, 0, 0, 176, 208);
            cGame.field_0179.setColor(0);
            method_0216(cGame.field_0179, 0, 0, 176, 208);
        }
        if (cGame.field_0215 == -1) {
            cGame.field_0215 = 0;
            return;
        }
        if (cGame.field_0216 == 0) {
            class_0002.method_0114(cGame.field_0234, 0, 88, 104, cGame.field_0215, 1024);
        }
        else {
            cGame.field_0235.method_0015(cGame.field_0179, 0, 88, 69, 0, 0, 0);
            method_0225(cGame.field_0256[22], 34, 88, 140, 17, 170);
        }
        cGame.field_0215 += cGame.field_0190;
        if (cGame.field_0215 > 40960) {
            cGame.field_0199 = 1;
            cGame.field_0217 = 0;
            return;
        }
        if (cGame.field_0215 > 20480) {
            cGame.field_0216 = 1;
            cGame.field_0200 = true;
            return;
        }
        if (cGame.field_0215 > 16384 && cGame.field_0256 == null) {
            try {
                method_0209();
                cGame.field_0239 = new int[4900];
                class_0000.field_0001 = cGame.field_0239;
                method_0401();
                method_0402(34);
                method_0403();
                method_0425(0);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    
    private static void method_0515() throws Exception {
        if (method_0398(cGame.field_0217++)) {
            method_0394(4);
            return;
        }
        method_0298();
        cGame.field_0199 = 2;
        if (cGame.field_0218[1] == 6) {
            method_0239(0, 1);
            return;
        }
        method_0239(1, 1);
    }
    
    private static void method_0516() throws Exception {
        method_0255();
        method_0233();
    }
    
    private static void method_0517() throws Exception {
        final boolean method_0413 = method_0413(cGame.field_0217);
        ++cGame.field_0217;
        if (!method_0413) {
            cGame.field_0199 = 7;
            cGame.field_0200 = true;
            return;
        }
        method_0394(35);
    }
    
    private static void method_0518() throws Exception {
        if (method_0395(cGame.field_0217++)) {
            method_0394(28);
            return;
        }
        cGame.field_0199 = 2;
        if (cGame.field_0555) {
            if (cGame.field_0219[5] > 0) {
                cGame.field_0218[8] = 0;
                if (cGame.field_0222) {
                    if (cGame.field_0219[0] <= 1) {
                        method_0239(20, 1);
                    }
                    else {
                        method_0297();
                        method_0297();
                        method_0297();
                        method_0247();
                    }
                }
                else if (cGame.field_0223) {
                    method_0391();
                    if (cGame.field_0218[186 + cGame.field_0218[6]] >= cGame.field_0548[cGame.field_0218[6]].length / 2 && cGame.field_0551[0] <= 2) {
                        method_0239(20, 1);
                    }
                    else {
                        method_0297();
                        method_0247();
                    }
                }
                else {
                    method_0377();
                    method_0239(12, 1);
                }
                method_0232(true);
                return;
            }
            if (cGame.field_0219[5] == -1) {
                method_0239(5, 1);
                method_0247();
                return;
            }
            Label_0208: {
                if (cGame.field_0222) {
                    method_0297();
                }
                else if (cGame.field_0223) {
                    method_0297();
                    break Label_0208;
                }
                method_0297();
                method_0297();
            }
            method_0247();
        }
        else {
            if (cGame.field_0556) {
                method_0239(5, 1);
                method_0247();
                return;
            }
            method_0239(3, 1);
            method_0247();
        }
    }
    
    private static void method_0519() throws Exception {
        if (!method_0329(cGame.field_0217++)) {
            cGame.field_0199 = 2;
            method_0236(10);
            return;
        }
        method_0394(9);
    }
    
    private static void method_0520() throws Exception {
        cGame.field_0200 = true;
        method_0236(25);
        cGame.field_0199 = 8;
        class_0001.method_0048(4, 0, 1);
    }
    
    private static void method_0521(final class_0002 class_0002) {
        class_0002.field_0137 = false;
        if (!class_0002.field_0062) {
            return;
        }
        int n;
        if ((n = class_0002.field_0079 - cGame.field_0366) < 0) {
            n += cGame.field_0317;
        }
        if ((n < 7 || (n == 7 && class_0002.field_0083 < cGame.field_0268)) && class_0002.method_0113(n)) {
            final short n2 = cGame.field_0377[n];
            final class_0002[] array = cGame.field_0378[n];
            short n3 = 0;
            if (n2 < array.length) {
                while (n3 < n2 && array[n3].field_0083 >= class_0002.field_0083) {
                    ++n3;
                }
                for (short n4 = n2; n4 > n3; --n4) {
                    array[n4] = array[n4 - 1];
                }
                array[n3] = class_0002;
                ++field_0377[n];
                class_0002.field_0137 = true;
            }
        }
    }
    
    private static void method_0522() {
        method_0470();
        method_0479();
        for (int i = 0; i < cGame.field_0415.length; ++i) {
            method_0521(cGame.field_0415[i]);
        }
        for (int j = 0; j < cGame.field_0413.length; ++j) {
            method_0521(cGame.field_0413[j]);
        }
        if (cGame.field_0218[5] == 3) {
            for (int k = 0; k < field_0428.length; ++k) {
                method_0521(field_0428[k]);
            }
        }
        for (int l = 0; l < cGame.field_0409.length; ++l) {
            method_0521(cGame.field_0409[l]);
        }
        method_0525();
        method_0471();
        method_0480();
        method_0457();
        method_0459(cGame.field_0411.field_0132, cGame.field_0411.field_0133 - 20);
        if (cGame.field_0588) {
            method_0495();
        }
        if (cGame.field_0220 && !method_0504()) {
            method_0545();
        }
        if (!cGame.field_0417 && cGame.field_0264 == 350) {
            method_0449(cGame.field_0179, 0, 25, 176, 153);
            final int n;
            if ((n = cGame.field_0416 / 4402) < 3) {
                cGame.field_0253.method_0015(cGame.field_0179, 5 + n, 88, 85, 0, 0, 0);
            }
            else {
                cGame.field_0238[15].method_0015(cGame.field_0179, 6, 88, 85, 0, 0, 0);
            }
            if (cGame.field_0416 >= 11877 && cGame.field_0416 <= 14744) {
                method_0225(cGame.field_0256[23], 64, 88, 148, 33, 0);
            }
        }
        if (cGame.field_0218[5] == 2 && cGame.field_0214 > 0) {
            method_0225(cGame.field_0256[39], 64, 88, 101, 33, 0);
            method_0220(null);
            method_0224('+');
            method_0224(' ');
            method_0223(cGame.field_0213, true);
            method_0225(cGame.field_0437, 64, 88, 126, 33, 0);
        }
        method_0454();
        method_0524();
        method_0466();
        if (cGame.field_0411.field_0126 <= cGame.field_0419) {
            method_0523();
        }
        method_0464();
        if (!cGame.field_0617) {
            method_0540();
        }
        if (cGame.field_0411.field_0126 > cGame.field_0419) {
            method_0446();
        }
    }
    
    private static void method_0523() {
        if (cGame.field_0218[5] == 2 && cGame.field_0214 > 0) {
            return;
        }
        if ((cGame.field_0411.field_0061 & 0x10) != 0x0) {
            return;
        }
        if ((cGame.field_0322[cGame.field_0411.field_0079] & 0x40) != 0x0) {
            try {
                if ((cGame.field_0322[cGame.field_0411.field_0079] & 0x40) != 0x0) {
                    class_0002.method_0114(cGame.field_0238[15], 0, 88, 71, (int)(cGame.field_0194 % 819L), 20485);
                }
                if ((cGame.field_0322[cGame.field_0411.field_0079] & 0x20) != 0x0) {
                    class_0002.method_0114(cGame.field_0238[15], 1, 88, 71, (int)(cGame.field_0194 % 819L), 20485);
                }
            }
            catch (final Throwable t) {}
        }
    }
    
    private static void method_0524() {
        class_0002 class2 = null;
        final class_0002[] field_412 = cGame.field_0413;
        for (int i = 0; i < field_412.length; ++i) {
            if (field_412[i].field_0062 && field_412[i].field_0064 == field_0411.field_0065) {
                class2 = field_412[i];
                break;
            }
        }
        if (class2 != null && class_0002.method_0169(class2, field_0411) <= 0 && (cGame.field_0195 >> 2 & 0x1) != 0x0) {
            int n;
            if ((n = (cGame.field_0371[1] * class2.field_0083 >> 12) + class2.field_0081 + cGame.field_0368[1]) < 0) {
                n = 0;
            }
            if (n > 176) {
                n = 176;
            }
            method_0449(cGame.field_0179, 0, 25, 176, 153);
            cGame.field_0179.setColor(16711680);
            method_0218(cGame.field_0179, n + 88 - 6, 172, n + 88 + 6, 172, n + 88, 178);
        }
    }
    
    private static void method_0525() {
        if (cGame.field_0376[8] <= 0) {
            return;
        }
        if (cGame.field_0411.field_0079 != cGame.field_0302) {
            cGame.field_0303 = -1;
            for (int i = 0; i < cGame.field_0298.length; ++i) {
                if (method_0527(field_0411.field_0079, cGame.field_0299[i], cGame.field_0300[i])) {
                    cGame.field_0303 = cGame.field_0298[i];
                    cGame.field_0302 = field_0411.field_0079;
                    cGame.field_0304 = cGame.field_0301[i];
                    break;
                }
            }
        }
        method_0448();
        if (cGame.field_0303 >= 0) {
            int n = 25;
            int n2 = 0;
            for (int j = 0; j < cGame.field_0296[cGame.field_0303].length >> 1; ++j) {
                int n3 = cGame.field_0296[cGame.field_0303][n2++];
                final int color = cGame.field_0296[cGame.field_0303][n2++];
                if ((cGame.field_0304 & 0x1) != 0x0) {
                    if (n > cGame.field_0382[cGame.field_0382.length - 1]) {
                        break;
                    }
                    if (n > 178) {
                        break;
                    }
                    if (n + n3 > cGame.field_0382[cGame.field_0382.length - 1]) {
                        n3 = cGame.field_0382[cGame.field_0382.length - 1] - n;
                    }
                    if (n + n3 > 178) {
                        n3 = 178 - n;
                    }
                }
                cGame.field_0179.setColor(color);
                method_0216(cGame.field_0179, 0, n, 176, n3);
                n += n3;
            }
        }
        for (int k = 0; k < cGame.field_0297.length; ++k) {
            final byte b;
            if ((b = cGame.field_0297[k][field_0411.field_0079]) >= 0) {
                method_0526(cGame.field_0288[b], cGame.field_0289[b], cGame.field_0290[b], 178, cGame.field_0295[b]);
                if (cGame.field_0618 && k == 0) {
                    method_0540();
                }
            }
        }
        final Image[] field_412 = cGame.field_0277;
        for (int l = 0; l < cGame.field_0276; ++l) {
            final short n4 = cGame.field_0285[l];
            final short n5 = cGame.field_0286[l];
            int n6;
            int n7;
            if (!method_0527(field_0411.field_0079, n4, n5)) {
                n6 = 0;
                n7 = 0;
                if (method_0527(field_0411.field_0079, class_0002.method_0172(n4, -3), class_0002.method_0172(n5, 3))) {
                    if (cGame.field_0319[field_0411.field_0079] > 0) {
                        n6 = 1;
                    }
                    else {
                        n7 = 1;
                    }
                    if (method_0527(field_0411.field_0079, n5, class_0002.method_0172(n5, 3))) {
                        n6 = ((n6 == 0) ? 1 : 0);
                        n7 = ((n7 == 0) ? 1 : 0);
                        cGame.field_0280[l] = false;
                    }
                }
                if (n6 == 0 && n7 == 0) {
                    cGame.field_0281[l] = 0;
                    continue;
                }
                if (cGame.field_0281[l] == 0) {
                    cGame.field_0281[l] = cGame.field_0271;
                }
            }
            else {
                n6 = 1;
                n7 = 1;
            }
            final int height = field_412[l].getHeight();
            final int width = field_412[l].getWidth();
            int n8 = 0;
            if (cGame.field_0283[l] < 0) {
                n8 = -cGame.field_0283[l];
            }
            int n9;
            if (cGame.field_0283[l] > 0) {
                n9 = 25 + cGame.field_0283[l];
            }
            else {
                n9 = 25;
            }
            int n10 = height - n8;
            if (n9 + n10 > 178) {
                n10 -= n9 + n10 - 178;
            }
            if (n10 > 0 && n8 >= 0) {
                int n11 = width;
                final int n12;
                if ((n12 = 0 + cGame.field_0278[l]) + n11 > 176) {
                    n11 -= n12 + n11 - 176;
                }
                if (n11 == width) {
                    cGame.field_0280[l] = true;
                }
                if (cGame.field_0280[l]) {
                    n7 = 1;
                    n6 = 1;
                }
                if (n7 != 0) {
                    method_0214(cGame.field_0179, field_412[l], 0, n8, n11, n10, 0, n12, n9, 0);
                }
                if (n11 != width && n6 != 0) {
                    final int n13 = 0 + n11;
                    method_0214(cGame.field_0179, field_412[l], n13, n8, width - n13, n10, 0, 0, n9, 0);
                }
            }
        }
    }
    
    private static void method_0526(final Image image, final int n, final int n2, final int n3, final int n4) {
        int n5 = 0;
        boolean b = false;
        final int height = image.getHeight();
        final int width = image.getWidth();
        int n6 = 0;
        if (n2 < 0) {
            n6 = -n2;
        }
        int n7;
        if (n2 > 0) {
            n7 = 25 + n2;
        }
        else {
            n7 = 25;
        }
        int n8 = height - n6;
        if (n7 + n8 > n3) {
            n8 -= n7 + n8 - n3;
        }
        if (n8 > 0 && n6 >= 0) {
            int n9 = n;
            int i = 176 - n9;
            while (i > 0) {
                final int n10 = 0 + n9;
                int n11;
                if (i < width) {
                    n11 = (n5 = i);
                }
                else {
                    n11 = width;
                }
                if ((n4 & 0x1) != 0x0 && b) {
                    method_0214(cGame.field_0179, image, width - 0 - n11, n6, n11, n8, 2, n10, n7, 0);
                }
                else {
                    method_0214(cGame.field_0179, image, 0, n6, n11, n8, 0, n10, n7, 0);
                }
                i -= n11;
                n9 += n11;
                if (n5 <= 0) {
                    b = !b;
                }
            }
            int min;
            for (int n12 = 0, j = n; j > 0; j -= min, n12 += min, n5 = 0, b = !b) {
                final int n13 = n5;
                final int n14 = 0 + n12;
                int a;
                if (j < width) {
                    a = j;
                }
                else {
                    a = width;
                }
                min = Math.min(a, width - n5);
                if ((n4 & 0x1) != 0x0 && b) {
                    method_0214(cGame.field_0179, image, width - n13 - min, n6, min, n8, 2, n14, n7, 0);
                }
                else {
                    method_0214(cGame.field_0179, image, n13, n6, min, n8, 0, n14, n7, 0);
                }
            }
        }
    }
    
    static boolean method_0527(final int n, final int n2, final int n3) {
        return (n2 <= n3 && n >= n2 && n <= n3) || (n2 > n3 && (n > n2 || n < n3));
    }
    
    private static void method_0528() {
        cGame.field_0608 = new short[500];
        cGame.field_0619 = new int[2];
        cGame.field_0620 = new int[2];
        cGame.field_0609 = 0;
        cGame.field_0614 = 0;
        cGame.field_0432 = -1;
        method_0530();
    }
    
    private static void method_0529(final int n, final int field_622, final int field_623, final int field_624) {
        cGame.field_0621 = n;
        cGame.field_0622 = field_622;
        cGame.field_0623 = field_623;
        cGame.field_0624 = field_624;
    }
    
    private static void method_0530() {
        cGame.field_0615 = class_0001.method_0039(6144, 12288);
        cGame.field_0616 = class_0001.method_0039(1, 1);
    }
    
    private static void method_0531() {
        cGame.field_0608 = null;
        cGame.field_0619 = null;
        cGame.field_0620 = null;
    }
    
    static void method_0532(final int n, final int n2, final int n3, final int n4, final boolean b) {
        method_0534(n, n2, n3, n4, b, true);
    }
    
    private static void method_0533(final int n, final int n2, final int n3, final int n4, final boolean b) {
        method_0534(n, n2, n3, n4, b, false);
    }
    
    private static void method_0534(final int n, final int n2, final int field_06121, final int field_613, final boolean b, final boolean b2) {
        if (b2) {
            method_0537();
        }
        cGame.field_0625 = n2 + Math.abs(field_613 - n2) / 3;
        method_0536(1, 1, n, n2, field_06121, field_613, b);
        cGame.field_0612 = field_06121;
        cGame.field_0613 = field_613;
        cGame.field_0611 = class_0001.method_0039(614, 1228);
        method_0529(16777215, 5592575, 7829367, 2237047);
    }
    
    private static void method_0535() {
        if (!cGame.field_0617) {
            return;
        }
        if (cGame.field_0616 <= 0) {
            method_0530();
            return;
        }
        --cGame.field_0616;
        method_0532(class_0001.method_0039(44, 132), 25, class_0001.method_0039(44, 132), class_0001.method_0039(98, 100), true);
        method_0529(16777215, 5592575, 7829367, 2237047);
        cGame.field_0618 = true;
    }
    
    private static void method_0536(final int n, final int n2, final int n3, final int n4, final int n5, final int n6, final boolean b) {
        if (cGame.field_0609 >= 100) {
            return;
        }
        if (n > 2 || n2 >= 2 || (Math.abs(n3 - n5) < 10 && Math.abs(n4 - n6) < 10)) {
            int n7 = cGame.field_0609 * 5;
            cGame.field_0608[n7++] = (short)n3;
            cGame.field_0608[n7++] = (short)n4;
            cGame.field_0608[n7++] = (short)n5;
            cGame.field_0608[n7++] = (short)n6;
            cGame.field_0608[n7] = (short)(n2 - 1);
            ++cGame.field_0609;
            return;
        }
        final int abs = Math.abs(n3 - n5);
        final int abs2 = Math.abs(n4 - n6);
        final int max = Math.max(abs, abs2);
        final int n8 = n5 + (n3 - n5 >> 1);
        final int n9 = n6 + (n4 - n6 >> 1);
        final int n10 = max >> 2;
        final int n11 = max >> 2;
        if (abs < abs2) {}
        final int method_0039 = class_0001.method_0039(n10, n11);
        final int method_40 = class_0001.method_0039(n10, n11);
        int n12;
        if (class_0001.method_0039(0, 100) > 50) {
            n12 = n8 - method_0039;
        }
        else {
            n12 = n8 + method_0039;
        }
        int n13;
        if (class_0001.method_0039(0, 100) > 50) {
            n13 = n9 - method_40;
        }
        else {
            n13 = n9 + method_40;
        }
        method_0536(n + 1, n2, n3, n4, n12, n13, b);
        method_0536(n + 1, n2, n12, n13, n5, n6, b);
        if (b && cGame.field_0614 < 4 && class_0001.method_0039(0, 100) < 0 / n) {
            ++cGame.field_0614;
            int n14;
            int n15;
            if (Math.abs(n3 - n5) < Math.abs(n4 - n6)) {
                if (n2 < 1) {
                    n14 = class_0001.method_0039(n3 - (cGame.field_0612 - n3), cGame.field_0612 + (cGame.field_0612 - n3));
                    n15 = class_0001.method_0039(n13, cGame.field_0613);
                }
                else {
                    n14 = class_0001.method_0039(n3, n5);
                    n15 = class_0001.method_0039(n13, n6);
                }
            }
            else if (n2 < 1) {
                n14 = class_0001.method_0039(n12, cGame.field_0612);
                n15 = class_0001.method_0039(n4 - (cGame.field_0613 - n4), cGame.field_0613 + (cGame.field_0613 - n4));
            }
            else {
                n14 = class_0001.method_0039(n12, n5);
                n15 = class_0001.method_0039(n4, n6);
            }
            method_0536(1, n2 + 1, n12, n13, n14, n15, b);
        }
    }
    
    static void method_0537() {
        cGame.field_0609 = 0;
        cGame.field_0614 = 0;
        cGame.field_0610 = 0;
        cGame.field_0618 = false;
    }
    
    private static void method_0538() {
        int n;
        if ((n = cGame.field_0610 % 409 * 255 / 204) > 255) {
            n = 255 - (n - 255);
        }
        for (int i = 0; i < 2; ++i) {
            cGame.field_0619[i] = method_0443(cGame.field_0623, cGame.field_0621, n / (2 - i << 1));
            cGame.field_0620[i] = method_0443(cGame.field_0624, cGame.field_0622, n / (2 - i << 1));
        }
        method_0449(cGame.field_0179, 0, 25, 176, 153);
        int j = 0;
        while (j < cGame.field_0609 * 5) {
            final short n2 = cGame.field_0608[j++];
            final short n3 = cGame.field_0608[j++];
            final short n4 = cGame.field_0608[j++];
            final short n5 = cGame.field_0608[j++];
            final short n6 = cGame.field_0608[j++];
            method_0541(n2, n3, n4, n5, true, cGame.field_0619[n6], cGame.field_0620[n6]);
        }
    }
    
    private static void method_0539(final int n) {
        if (cGame.field_0609 <= 0) {
            return;
        }
        cGame.field_0610 += n;
        if (cGame.field_0610 > cGame.field_0611) {
            method_0537();
            method_0535();
        }
    }
    
    private static void method_0540() {
        if (cGame.field_0610 % 409 < 204) {
            method_0538();
        }
    }
    
    private static void method_0541(final int n, final int n2, final int n3, final int n4, final boolean b, final int color, final int color2) {
        cGame.field_0179.setColor(color);
        cGame.field_0179.drawLine(n, n2, n3, n4);
        if (!b) {
            return;
        }
        int n5;
        int n6;
        if (Math.abs(n - n3) < Math.abs(n2 - n4)) {
            n5 = 1;
            n6 = 0;
        }
        else {
            n5 = 0;
            n6 = 1;
        }
        cGame.field_0179.setColor(color2);
        cGame.field_0179.drawLine(n - n5, n2 - n6, n3 - n5, n4 - n6);
        cGame.field_0179.drawLine(n + n5, n2 + n6, n3 + n5, n4 + n6);
    }
    
    private static void method_0542() {
        cGame.field_0626 = new int[48];
    }
    
    private static void method_0543(final int n) {
        for (int i = 0; i < 8; ++i) {
            final int n2 = i * 6;
            if (field_0626[n2 + 4] > 0) {
                final int[] array = field_0626;
                final int n3 = n2 + 4;
                array[n3] -= n;
                field_0626[n2 + 4] = Math.max(0, field_0626[n2 + 4]);
            }
        }
        if (cGame.field_0627 == 0) {
            method_0544();
            cGame.field_0627 = 819;
            return;
        }
        cGame.field_0627 = Math.max(0, cGame.field_0627 - n);
    }
    
    private static boolean method_0544() {
        for (int i = 0; i < 8; ++i) {
            final int n = i * 6;
            if (field_0626[n + 4] == 0) {
                field_0626[n + 4] = 5734;
                field_0626[n + 0] = class_0001.method_0039(30, 146);
                field_0626[n + 1] = 148;
                field_0626[n + 2] = class_0001.method_0039(78, 125);
                field_0626[n + 5] = cGame.field_0628[class_0001.method_0039(0, cGame.field_0628.length)];
                return true;
            }
        }
        return false;
    }
    
    private static void method_0545() {
        for (int i = 0; i < 8; ++i) {
            final int n = i * 6;
            final int n2;
            if ((n2 = field_0626[n + 4]) > 0) {
                boolean b = false;
                final int n3 = field_0626[n + 0];
                final int n4 = field_0626[n + 1];
                final int n5 = field_0626[n + 2];
                cGame.field_0179.setColor(field_0626[n + 5]);
                if (n2 >= 2867) {
                    cGame.field_0179.drawLine(n3, n4, n3, n4 + (n5 - n4) * (5734 - n2) / 2867);
                }
                else if (n2 >= 1433) {
                    cGame.field_0179.drawLine(n3, n5 - (n5 - n4) * (n2 - 1433) / 1433, n3, n5);
                    final int n6 = 20 * (2867 - n2) / 1433;
                    cGame.field_0179.drawLine(n3, n5, n3 + n6, n5);
                    cGame.field_0179.drawLine(n3, n5, n3 + n6, n5 + n6);
                    cGame.field_0179.drawLine(n3, n5, n3, n5 + n6);
                    cGame.field_0179.drawLine(n3, n5, n3 - n6, n5 + n6);
                    cGame.field_0179.drawLine(n3, n5, n3 - n6, n5);
                    cGame.field_0179.drawLine(n3, n5, n3 - n6, n5 - n6);
                    cGame.field_0179.drawLine(n3, n5, n3, n5 - n6);
                    cGame.field_0179.drawLine(n3, n5, n3 + n6, n5 - n6);
                    b = true;
                }
                else {
                    final int n7 = 20 * (1433 - n2) / 1433;
                    cGame.field_0179.drawLine(n3 + n7, n5, n3 + 20, n5);
                    cGame.field_0179.drawLine(n3 + n7, n5 + n7, n3 + 20, n5 + 20);
                    cGame.field_0179.drawLine(n3, n5 + n7, n3, n5 + 20);
                    cGame.field_0179.drawLine(n3 - n7, n5 + n7, n3 - 20, n5 + 20);
                    cGame.field_0179.drawLine(n3 - n7, n5, n3 - 20, n5);
                    cGame.field_0179.drawLine(n3 - n7, n5 - n7, n3 - 20, n5 - 20);
                    cGame.field_0179.drawLine(n3, n5 - n7, n3, n5 - 20);
                    cGame.field_0179.drawLine(n3 + n7, n5 - n7, n3 + 20, n5 - 20);
                    b = true;
                }
                if (b) {
                    class_0002.method_0114(cGame.field_0238[22], 1, n3, n5, 2867 - n2, 5851);
                }
            }
        }
    }
    
    static {
        field_0164 = new int[] { 9, 9, 7, 2 };
        field_0165 = new int[] { 70000, 55000, 30000, 15000, 5000, 0 };
        field_0166 = new int[] { 11, 10, 1, 1, 9, 10 };
        field_0167 = new byte[] { 10, 8, 6, 4, 2, 0 };
        cGame.field_0173 = true;
        cGame.field_0179 = null;
        cGame.field_0180 = null;
        cGame.field_0185 = false;
        cGame.field_0188 = 0;
        cGame.field_0189 = 0;
        cGame.field_0190 = 0;
        cGame.field_0191 = 0L;
        cGame.field_0192 = 0L;
        cGame.field_0193 = 0L;
        cGame.field_0194 = 0L;
        cGame.field_0195 = 0;
        cGame.field_0196 = 0L;
        cGame.field_0197 = 0L;
        cGame.field_0198 = false;
        cGame.field_0260 = null;
        cGame.field_0434 = 1;
        cGame.field_0436 = false;
        cGame.field_0440 = null;
        cGame.field_0454 = 0;
        cGame.field_0455 = 0;
        cGame.field_0456 = 2;
        cGame.field_0457 = 1;
        cGame.field_0458 = true;
        cGame.field_0459 = false;
        cGame.field_0460 = null;
        cGame.field_0461 = null;
        cGame.field_0462 = 0;
        cGame.field_0463 = 0;
        cGame.field_0464 = false;
        cGame.field_0465 = 0L;
        cGame.field_0466 = false;
        cGame.field_0467 = 0;
        cGame.field_0479 = -1;
        cGame.field_0484 = -1;
        cGame.field_0485 = -1;
        cGame.field_0486 = -1;
        cGame.field_0487 = -1;
        cGame.field_0488 = -1;
        cGame.field_0489 = -1;
        cGame.field_0490 = -1;
        cGame.field_0491 = 0;
        cGame.field_0492 = false;
        cGame.field_0493 = false;
        cGame.field_0494 = null;
        cGame.field_0495 = null;
        cGame.field_0496 = null;
        cGame.field_0498 = 0;
        cGame.field_0499 = 0;
        cGame.field_0500 = 0;
        cGame.field_0501 = false;
        cGame.field_0502 = 0;
        cGame.field_0503 = 0;
        cGame.field_0504 = 0;
        cGame.field_0505 = 0;
        cGame.field_0507 = 0;
        cGame.field_0508 = 0;
        cGame.field_0509 = 0;
        cGame.field_0510 = 0;
        cGame.field_0511 = 0;
        cGame.field_0512 = 0;
        cGame.field_0513 = 0;
        cGame.field_0514 = 0;
        cGame.field_0515 = 0;
        cGame.field_0516 = 0;
        cGame.field_0517 = 0;
        cGame.field_0536 = 0;
        cGame.field_0538 = 0;
        cGame.field_0539 = 0;
        cGame.field_0540 = new int[] { -1, 1, -1, -1, 0, 4, 2, 3, -1, 1, -1, 1, -1, 1, 1, -1, 1, 7, 6, 5, 4, -1, 4, -1, -1, 4, -1, 4, 4, -1, 4, -1 };
        cGame.field_0541 = 5;
        cGame.field_0542 = 5;
        cGame.field_0543 = 0;
        cGame.field_0544 = 0;
        cGame.field_0546 = new int[] { 30, 36, 34, 33, 33 };
        cGame.field_0547 = 0;
        cGame.field_0548 = new byte[][] { { 0, 0, 1, 0, 2, 0, 3, 0 }, { 4, 0, 1, 1, 0, 1, 5, 0 }, { 2, 1, 5, 1, 7, 0, 6, 1 } };
        cGame.field_0555 = false;
        cGame.field_0556 = false;
        cGame.field_0559 = new int[][] { { 96, 512 }, { 512 }, { 256, 32 } };
        cGame.field_0560 = 0;
        cGame.field_0561 = -1;
        cGame.field_0568 = 0;
        cGame.field_0569 = 0;
        //final int[] array = { 1024, 3276, 1024, 0 };
        cGame.field_0590 = new int[] { 16711680, 65280, 16776960 };
        cGame.field_0606 = 0L;
        cGame.field_0607 = 0L;
    }
}
