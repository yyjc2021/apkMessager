package p000X;

import android.graphics.Typeface;

/* renamed from: X.Bde, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24305Bde extends C1H4 {
    public int A00;
    public Integer A01;
    public String A02;

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        String strA08 = this.A02;
        if (strA08 == null) {
            Integer num = this.A01;
            int iA00 = AbstractC203569l1.A00(C0RG.A01);
            if (num == null || num.intValue() != iA00) {
                int iA002 = AbstractC203569l1.A00(C0RG.A0C);
                if (num == null || num.intValue() != iA002) {
                    int iA003 = AbstractC203569l1.A00(C0RG.A0j);
                    if (num == null || num.intValue() != iA003) {
                        int iA004 = AbstractC203569l1.A00(C0RG.A0u);
                        if (num == null || num.intValue() != iA004) {
                            int iA005 = AbstractC203569l1.A00(C0RG.A15);
                            if (num == null || num.intValue() != iA005) {
                                int iA006 = AbstractC203569l1.A00(C0RG.A1G);
                                if (num != null) {
                                    i = 2132033887;
                                    if (num.intValue() != iA006) {
                                        i = 2132033881;
                                    }
                                }
                            } else {
                                i = 2132033886;
                            }
                        } else {
                            i = 2132033883;
                        }
                    } else {
                        i = 2132033885;
                    }
                } else {
                    i = 2132033884;
                }
            } else {
                i = 2132033882;
            }
            strA08 = AbstractC480029j.A08(c479229a, i);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2GO c2goA00 = C2GL.A00(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0N(null, 8.0d, 0), C0RG.A00, C28u.CENTER, 1);
        int i2 = this.A00;
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, strA08, 0, i2);
        AbstractC165637oT.A1D(c479229a, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typeface, c479229a, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c479229a, c2imA0Y, jA04), true, false);
        c2goA00.A2P(AbstractC165627oS.A0Z(c29xA01, c2imA0Y));
        return c2goA00.A2N();
    }
}
