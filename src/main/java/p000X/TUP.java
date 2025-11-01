package p000X;

/* loaded from: classes11.dex */
public abstract class TUP {
    public static final TH7 A00;
    public static final S6Z A01;
    public static final S6Z A02;
    public static final TGo A03;
    public static final TGo A04;
    public static final float[] A05;
    public static final float[] A06;
    public static final TH7[] A07;
    public static final TH7 A08;
    public static final TH7 A09;
    public static final S6Z A0A;
    public static final S6Z A0B;
    public static final S6Z A0C;
    public static final S6Z A0D;
    public static final S6Z A0E;
    public static final S6Z A0F;
    public static final S6Z A0G;
    public static final S6Z A0H;
    public static final S6Z A0I;
    public static final S6Z A0J;
    public static final S6Z A0K;
    public static final S6Z A0L;
    public static final S6Z A0M;
    public static final S6Z A0N;
    public static final S6Z A0O;
    public static final TGo A0P;
    public static final TGo A0Q;
    public static final float[] A0R;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        A06 = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        A05 = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        A0R = fArr3;
        TGo tGo = new TGo(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d);
        A0Q = tGo;
        TGo tGo2 = new TGo(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d);
        A0P = tGo2;
        TGo tGo3 = new TGo(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        A03 = tGo3;
        TGo tGo4 = new TGo(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        A04 = tGo4;
        C58454TGv c58454TGv = T9O.A03;
        S6Z s6z = new S6Z(tGo, c58454TGv, "sRGB IEC61966-2.1", fArr, 0);
        A01 = s6z;
        S6Z s6z2 = new S6Z(c58454TGv, "sRGB IEC61966-2.1 (Linear)", fArr, 1.0d, 0.0f, 1.0f, 1);
        A0L = s6z2;
        S6Z s6z3 = new S6Z(new C58663Taa(0), new C58663Taa(1), tGo, c58454TGv, "scRGB-nl IEC 61966-2-2:2003", fArr, null, -0.799f, 2.399f, 2);
        A0J = s6z3;
        S6Z s6z4 = new S6Z(c58454TGv, "scRGB IEC 61966-2-2:2003", fArr, 1.0d, -0.5f, 7.499f, 3);
        A0K = s6z4;
        S6Z s6z5 = new S6Z(new TGo(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d), c58454TGv, "Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, 4);
        A0G = s6z5;
        S6Z s6z6 = new S6Z(new TGo(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, 0.0d, 0.0d), c58454TGv, "Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, 5);
        A0D = s6z6;
        S6Z s6z7 = new S6Z(new C58454TGv(0.314f, 0.351f), "SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, 2.6d, 0.0f, 1.0f, 6);
        A0H = s6z7;
        S6Z s6z8 = new S6Z(tGo, c58454TGv, "Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, 7);
        A0I = s6z8;
        S6Z s6z9 = new S6Z(new TGo(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d), T9O.A00, "NTSC (1953)", fArr2, 8);
        A0M = s6z9;
        S6Z s6z10 = new S6Z(new TGo(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d), c58454TGv, "SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, 9);
        A0O = s6z10;
        S6Z s6z11 = new S6Z(c58454TGv, "Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, 2.2d, 0.0f, 1.0f, 10);
        A0C = s6z11;
        C58454TGv c58454TGv2 = T9O.A01;
        S6Z s6z12 = new S6Z(new TGo(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d, 0.0d, 0.0d), c58454TGv2, "ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, 11);
        A0N = s6z12;
        C58454TGv c58454TGv3 = T9O.A02;
        S6Z s6z13 = new S6Z(c58454TGv3, "SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, 1.0d, -65504.0f, 65504.0f, 12);
        A0A = s6z13;
        S6Z s6z14 = new S6Z(c58454TGv3, "Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, 1.0d, -65504.0f, 65504.0f, 13);
        A0B = s6z14;
        S6X s6x = new S6X("Generic XYZ", AbstractC58507TKb.A02, 14);
        A09 = s6x;
        long j = AbstractC58507TKb.A00;
        S6W s6w = new S6W("Generic L*a*b*", j, 15);
        A08 = s6w;
        S6Z s6z15 = new S6Z(tGo2, c58454TGv, "None", fArr, 16);
        A02 = s6z15;
        S6Z s6z16 = new S6Z(new C58663Taa(2), new C58663Taa(3), tGo3, c58454TGv, "Hybrid Log Gamma encoding", fArr3, null, 0.0f, 1.0f, 17);
        A0E = s6z16;
        S6Z s6z17 = new S6Z(new C58663Taa(4), new C58663Taa(5), tGo4, c58454TGv, "Perceptual Quantizer encoding", fArr3, null, 0.0f, 1.0f, 18);
        A0F = s6z17;
        S6Y s6y = new S6Y("Oklab", j, 19);
        A00 = s6y;
        A07 = new TH7[]{s6z, s6z2, s6z3, s6z4, s6z5, s6z6, s6z7, s6z8, s6z9, s6z10, s6z11, s6z12, s6z13, s6z14, s6x, s6w, s6z15, s6z16, s6z17, s6y};
    }

    public static final double A00(TGo tGo, double d) {
        double d2 = d < 0.0d ? -1.0d : 1.0d;
        double d3 = d * d2;
        double d4 = tGo.A00;
        double d5 = tGo.A01;
        double d6 = tGo.A02;
        double d7 = tGo.A03;
        double d8 = tGo.A04;
        double d9 = d3 * d4;
        return (tGo.A05 + 1.0d) * d2 * (d9 <= 1.0d ? Math.pow(d9, d5) : Math.exp((d3 - d8) * d6) + d7);
    }

    public static final double A01(TGo tGo, double d) {
        double d2 = d < 0.0d ? -1.0d : 1.0d;
        double d3 = 1.0d / tGo.A00;
        double d4 = 1.0d / tGo.A01;
        double d5 = 1.0d / tGo.A02;
        double d6 = tGo.A03;
        double d7 = tGo.A04;
        double d8 = (d * d2) / (tGo.A05 + 1.0d);
        return d2 * (d8 <= 1.0d ? d3 * Math.pow(d8, d4) : (d5 * Math.log(d8 - d6)) + d7);
    }

    public static final double A02(TGo tGo, double d) {
        double d2 = d < 0.0d ? -1.0d : 1.0d;
        double d3 = tGo.A00;
        double d4 = tGo.A01;
        double dPow = Math.pow(d * d2, tGo.A02);
        double d5 = d3 + (d4 * dPow);
        if (d5 < 0.0d) {
            d5 = 0.0d;
        }
        return d2 * Math.pow(d5 / (tGo.A03 + (tGo.A04 * dPow)), tGo.A05);
    }

    public static final double A03(TGo tGo, double d) {
        double d2 = d < 0.0d ? -1.0d : 1.0d;
        double d3 = -tGo.A00;
        double d4 = tGo.A03;
        double d5 = 1.0d / tGo.A05;
        double d6 = tGo.A01;
        double d7 = -tGo.A04;
        double d8 = 1.0d / tGo.A02;
        double dPow = Math.pow(d * d2, d5);
        return d2 * Math.pow(Math.max(d3 + (d4 * dPow), 0.0d) / (d6 + (d7 * dPow)), d8);
    }
}
