package p000X;

import com.facebook.forker.Process;

/* loaded from: classes9.dex */
public abstract class N6B {
    public static final int A00(MGn mGn) {
        switch (mGn.ordinal()) {
            case 0:
                return 3;
            case 1:
                return 5;
            case 2:
                return 6;
            case 3:
                return -2;
            case 4:
                return 7;
            case 5:
                return 8;
            case 6:
                return 4;
            case 7:
                return 12;
            case 8:
                return 0;
            case 9:
                return -1;
            case 10:
                return -3;
            case 11:
                return 2;
            default:
                return 1;
        }
    }

    public static final MGn A01(int i) {
        if (i == 12) {
            return MGn.A09;
        }
        switch (i) {
            case Process.SD_BLACK_HOLE /* -3 */:
                return MGn.A0C;
            case -2:
                return MGn.A05;
            case -1:
                return MGn.A0B;
            case 0:
                return MGn.A0A;
            case 1:
                return MGn.A0E;
            case 2:
                return MGn.A0D;
            case 3:
                return MGn.A02;
            case 4:
                return MGn.A08;
            case 5:
                return MGn.A03;
            case 6:
                return MGn.A04;
            case 7:
                return MGn.A06;
            case 8:
                return MGn.A07;
            default:
                throw AbstractC10760Rg.A03("Unknown GoogleBillingResponseCode: ", i);
        }
    }
}
