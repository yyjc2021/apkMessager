package p000X;

/* renamed from: X.Aqp */
/* loaded from: classes6.dex */
public final class C22741Aqp {
    public static final C22742Aqq A00 = new C22742Aqq();

    public static float A00(HTZ htz, float f, int i, boolean z) {
        String string = htz.getString(i);
        if (string == null || (z && string.equals("auto"))) {
            return Float.NaN;
        }
        try {
            return string.endsWith("%") ? AbstractC22737Aql.A01(string) * 0.01f * f : AbstractC22737Aql.A02(string);
        } catch (C39712Ith e) {
            AbstractC36971HgL.A00(null, "BloksFlexLayoutProvider", "Error parsing size dimension value", e);
            return Float.NaN;
        }
    }

    public static float A01(HTZ htz, int i) {
        String string = htz.getString(i);
        float fA02 = Float.NaN;
        if (string == null) {
            return Float.NaN;
        }
        try {
            fA02 = AbstractC22737Aql.A02(string);
            return fA02;
        } catch (C39712Ith e) {
            AbstractC36971HgL.A00(null, "BloksFlexLayoutProvider", "Error parsing padding value", e);
            return fA02;
        }
    }

    public static int A02(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 3;
        }
    }

    public static HTZ A03(InterfaceC89304El interfaceC89304El) {
        if (!(interfaceC89304El instanceof HTZ)) {
            return null;
        }
        HTZ htz = (HTZ) interfaceC89304El;
        if (htz.B0l(132) == null || htz.B0l(132).A05 != 13368) {
            return null;
        }
        return htz.B0l(132);
    }

    public static void A04(C22742Aqq c22742Aqq, Integer num, String str) {
        try {
            C24750yX.A0G(str, 0);
            if (str.endsWith("%")) {
                float fA01 = AbstractC22737Aql.A01(str);
                if (C22742Aqq.A01(fA01)) {
                    return;
                }
                C22742Aqq.A00(c22742Aqq, 3);
                float[] fArr = c22742Aqq.A01;
                int i = c22742Aqq.A00;
                int i2 = i + 1;
                c22742Aqq.A00 = i2;
                fArr[i] = 25.0f;
                A06(c22742Aqq, num, fArr, fA01, i2);
                return;
            }
            if (str.equals("auto")) {
                C22742Aqq.A00(c22742Aqq, 2);
                float[] fArr2 = c22742Aqq.A01;
                int i3 = c22742Aqq.A00;
                int i4 = i3 + 1;
                c22742Aqq.A00 = i4;
                fArr2[i3] = 26.0f;
                c22742Aqq.A00 = i4 + 1;
                fArr2[i4] = A02(num);
                return;
            }
            float fA02 = AbstractC22737Aql.A02(str);
            if (C22742Aqq.A01(fA02)) {
                return;
            }
            C22742Aqq.A00(c22742Aqq, 3);
            float[] fArr3 = c22742Aqq.A01;
            int i5 = c22742Aqq.A00;
            int i6 = i5 + 1;
            c22742Aqq.A00 = i6;
            fArr3[i5] = 24.0f;
            A06(c22742Aqq, num, fArr3, fA02, i6);
        } catch (C39712Ith e) {
            AbstractC36971HgL.A00(null, "BloksFlexLayoutProvider", "Error parsing margin value", e);
        }
    }

    public static void A05(C22742Aqq c22742Aqq, Integer num, String str) {
        try {
            C24750yX.A0G(str, 0);
            if (str.endsWith("%")) {
                float fA01 = AbstractC22737Aql.A01(str);
                if (C22742Aqq.A01(fA01)) {
                    return;
                }
                C22742Aqq.A00(c22742Aqq, 3);
                float[] fArr = c22742Aqq.A01;
                int i = c22742Aqq.A00;
                int i2 = i + 1;
                c22742Aqq.A00 = i2;
                fArr[i] = 28.0f;
                A06(c22742Aqq, num, fArr, fA01, i2);
                return;
            }
            float fA02 = AbstractC22737Aql.A02(str);
            if (C22742Aqq.A01(fA02)) {
                return;
            }
            C22742Aqq.A00(c22742Aqq, 3);
            float[] fArr2 = c22742Aqq.A01;
            int i3 = c22742Aqq.A00;
            int i4 = i3 + 1;
            c22742Aqq.A00 = i4;
            fArr2[i3] = 27.0f;
            A06(c22742Aqq, num, fArr2, fA02, i4);
        } catch (C39712Ith e) {
            AbstractC36971HgL.A00(null, "BloksFlexLayoutProvider", "Error parsing position value", e);
        }
    }

    public static void A06(C22742Aqq c22742Aqq, Integer num, float[] fArr, float f, int i) {
        int i2 = i + 1;
        c22742Aqq.A00 = i2;
        fArr[i] = A02(num);
        c22742Aqq.A00 = i2 + 1;
        fArr[i2] = f;
    }
}
