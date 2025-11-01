package p000X;

/* loaded from: classes9.dex */
public abstract class N6C {
    public static final MI9 A00(MGn mGn, MI9 mi9) {
        int iA0D = AbstractC36436HSr.A0D(mGn, 0);
        return iA0D != 0 ? iA0D != 8 ? iA0D != 12 ? iA0D != 4 ? iA0D == 1 ? MI9.A08 : mi9 : MI9.A0L : MI9.A0T : MI9.A0P : MI9.A03;
    }

    public static final Integer A01(MGn mGn) {
        if (mGn == null) {
            return null;
        }
        switch (mGn.ordinal()) {
            case 0:
            case 3:
                return C0RG.A0u;
            case 1:
            case 2:
            case 11:
                return C0RG.A0C;
            case 4:
                return C0RG.A0Y;
            case 5:
                return C0RG.A0j;
            case 6:
                return C0RG.A01;
            case 7:
            case 9:
                return C0RG.A0N;
            case 8:
            case 10:
            default:
                return null;
            case 12:
                return C0RG.A00;
        }
    }
}
