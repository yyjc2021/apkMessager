package p000X;

/* renamed from: X.6Oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC133326Oi {
    public static final int[] A01 = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] A00 = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static int A00(C133336Oj c133336Oj) throws C152217Ae {
        String str;
        int iA03 = c133336Oj.A03(4);
        if (iA03 == 15) {
            if (c133336Oj.A01() >= 24) {
                return c133336Oj.A03(24);
            }
            str = "AAC header insufficient data";
        } else {
            if (iA03 < 13) {
                return A01[iA03];
            }
            str = "AAC header wrong Sampling Frequency Index";
        }
        throw C152217Ae.A00(str);
    }

    public static C133346Ok A01(byte[] bArr) throws C152217Ae {
        C133336Oj c133336Oj = new C133336Oj(bArr);
        int iA03 = c133336Oj.A03(5);
        if (iA03 == 31) {
            iA03 = c133336Oj.A03(6) + 32;
        }
        int iA00 = A00(c133336Oj);
        int iA032 = c133336Oj.A03(4);
        String strA0V = AbstractC10760Rg.A0V("mp4a.40.", iA03);
        if (iA03 == 5 || iA03 == 29) {
            iA00 = A00(c133336Oj);
            int iA033 = c133336Oj.A03(5);
            if (iA033 == 31) {
                iA033 = c133336Oj.A03(6) + 32;
            }
            if (iA033 == 22) {
                iA032 = c133336Oj.A03(4);
            }
        }
        int i = A00[iA032];
        if (i != -1) {
            return new C133346Ok(iA00, i, strA0V);
        }
        throw C152217Ae.A00(null);
    }
}
