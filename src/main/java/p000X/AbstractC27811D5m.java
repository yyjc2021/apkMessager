package p000X;

/* renamed from: X.D5m, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27811D5m {
    public static Integer A00(int i) {
        if (i == 0) {
            return C0RG.A00;
        }
        if (i == 1) {
            return C0RG.A01;
        }
        if (i == 2) {
            return C0RG.A0C;
        }
        if (i == 3) {
            return C0RG.A0N;
        }
        throw AbstractC10760Rg.A03("Unknown enum value: ", i);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "LEFT";
            case 1:
                return "TOP";
            case 2:
                return "RIGHT";
            default:
                return "BOTTOM";
        }
    }

    public static void A02(String str, StringBuilder sb, float[] fArr, int i) {
        Integer numA00 = A00((int) fArr[i + 1]);
        float f = fArr[i + 2];
        sb.append(str);
        sb.append(A01(numA00));
        sb.append(": ");
        sb.append(f);
    }
}
