package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Qh3 */
/* loaded from: classes10.dex */
public abstract class AbstractC53838Qh3 {
    public static final int[] A01 = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] A00 = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static int A00(C133336Oj c133336Oj) throws C152217Ae {
        int i;
        int iA03 = c133336Oj.A03(4);
        if (iA03 == 15) {
            if (c133336Oj.A01() >= 24) {
                return c133336Oj.A03(24);
            }
            i = 564;
        } else {
            if (iA03 < 13) {
                return A01[iA03];
            }
            i = 565;
        }
        throw C152217Ae.A00(AbstractC93724aA.A00(i));
    }

    public static C52564PpX A01(C133336Oj c133336Oj, boolean z) throws C152217Ae {
        StringBuilder sbA0k;
        int iA03 = c133336Oj.A03(5);
        if (iA03 == 31) {
            iA03 = c133336Oj.A03(6) + 32;
        }
        int iA00 = A00(c133336Oj);
        int iA032 = c133336Oj.A03(4);
        String strA0V = AbstractC10760Rg.A0V("mp4a.40.", iA03);
        if (iA03 == 5 || iA03 == 29) {
            iA00 = A00(c133336Oj);
            iA03 = c133336Oj.A03(5);
            if (iA03 == 31) {
                iA03 = c133336Oj.A03(6) + 32;
            }
            if (iA03 == 22) {
                iA032 = c133336Oj.A03(4);
            }
        }
        if (z) {
            if (iA03 != 1 && iA03 != 2 && iA03 != 3 && iA03 != 4 && iA03 != 6 && iA03 != 7 && iA03 != 17) {
                switch (iA03) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unsupported audio object type: ");
                        sbA0k.append(iA03);
                        throw C152217Ae.A01(sbA0k.toString());
                }
            }
            if (c133336Oj.A0C()) {
                AbstractC116545dq.A04("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (c133336Oj.A0C()) {
                c133336Oj.A07(14);
            }
            boolean zA0C = c133336Oj.A0C();
            if (iA032 == 0) {
                throw AnonymousClass001.A0p();
            }
            if (iA03 == 6 || iA03 == 20) {
                c133336Oj.A07(3);
            }
            if (zA0C) {
                if (iA03 == 22) {
                    c133336Oj.A07(16);
                } else if (iA03 == 17 || iA03 == 19 || iA03 == 20 || iA03 == 23) {
                    c133336Oj.A07(3);
                }
                c133336Oj.A07(1);
            }
            switch (iA03) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iA033 = c133336Oj.A03(2);
                    if (iA033 == 2 || iA033 == 3) {
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unsupported epConfig: ");
                        sbA0k.append(iA033);
                        throw C152217Ae.A01(sbA0k.toString());
                    }
            }
        }
        int i = A00[iA032];
        if (i == -1) {
            throw C152217Ae.A00(null);
        }
        C52564PpX c52564PpX = new C52564PpX();
        c52564PpX.A01 = iA00;
        c52564PpX.A00 = i;
        c52564PpX.A02 = strA0V;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52564PpX;
    }
}
