package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.9NG */
/* loaded from: classes5.dex */
public final class C9NG extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public C1GB A02;
    public C200279dr A03;
    public boolean A04;

    public C9NG(FbUserSession fbUserSession, C1GB c1gb, C200279dr c200279dr, boolean z) {
        C24750yX.A0G(fbUserSession, 3);
        this.A02 = c1gb;
        this.A03 = c200279dr;
        this.A00 = fbUserSession;
        this.A04 = z;
        this.A01 = AbstractC165607oQ.A0M();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Drawable drawableA0B;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A04;
        EnumC49622Gn enumC49622Gn = z ? EnumC49622Gn.FLEX_END : EnumC49622Gn.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A02);
        EnumC49622Gn enumC49622Gn2 = z ? EnumC49622Gn.FLEX_START : EnumC49622Gn.FLEX_END;
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA01, num, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
        c62o.setColor(C41601rw.A02.A03(AbstractC41929Jru.A01(AbstractC480329m.A00(c2h4A0V2)), EnumC41571rt.A18));
        C41681s6 c41681s63 = c2h4A0V2.A00;
        c62o.setCornerRadius(AbstractC165607oQ.A09(c41681s63).getDimension(C01882._name_removed__res_0x7f190014));
        C29X c29xA002 = C61672qw.A00(C61692qy.A01(null, num, c62o, 2), C0RG.A0N, 100.0f, 0);
        long jA03 = AbstractC480029j.A03(c2h4A0V2);
        long jA032 = AbstractC480029j.A03(c2h4A0V2);
        long jA00 = AbstractC480029j.A00(c2h4A0V2);
        C29X c29xA003 = C61682qx.A00(c29xA002, C0RG.A07, 0, jA03);
        Integer num2 = C0RG.A1G;
        C29X c29xA0M = AbstractC165637oT.A0M(C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA003, num2, 0, jA032), C0RG.A02, 0, jA00), C0RG.A0H, 0, AbstractC480029j.A04(c2h4A0V2)), AbstractC165607oQ.A0s(C0RG.A09, 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190009)), 0, AbstractC480029j.A04(c2h4A0V2));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C200279dr c200279dr = this.A03;
        EnumC34131dQ enumC34131dQ = c200279dr instanceof C197499Rx ? ((C197499Rx) c200279dr).A00 : c200279dr.A00;
        try {
            C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A01);
            if (enumC34131dQ == null) {
                enumC34131dQ = EnumC34131dQ.A4U;
            }
            drawableA0B = c45761zkA0D.A0B(enumC34131dQ, EnumC45771zl.SIZE_16, -1);
            C24750yX.A0F(drawableA0B);
        } catch (IllegalArgumentException unused) {
            drawableA0B = AbstractC165617oR.A0D(this.A01).A0B(EnumC34131dQ.A4U, EnumC45771zl.SIZE_16, -1);
            C24750yX.A0F(drawableA0B);
        }
        C41681s6 c41681s64 = c2h4A0V3.A00;
        AbstractC165607oQ.A1Q(c2h4A0V3, AbstractC165637oT.A0X(drawableA0B, c41681s64));
        C29X c29xA004 = C61682qx.A00(null, num2, 0, AbstractC480029j.A03(c2h4A0V3));
        String str = c200279dr instanceof C197499Rx ? ((C197499Rx) c200279dr).A02 : c200279dr.A02;
        C29T c29t = C29T.A05;
        long jA05 = AbstractC480029j.A05(c2h4A0V3, AbstractC49822Hj.A03(c29t).textSizeResId);
        Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(C41681s6.A00(c41681s64));
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s64, str, 0, -1);
        AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, jA05);
        AbstractC165647oU.A0r(typefaceA00, c2h4A0V3, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A16(c2imA0Y, 2, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V3, c2imA0Y, jA04), true, false);
        AbstractC165637oT.A14(null, c2h4A0V3, c29xA004, c2imA0Y);
        c2h4A0V2.A00(C2H5.A0W(c41681s63, c2h4A0V3, c29xA0M));
        c2h4A0V.A00(C2H5.A0o(c41681s62, c2h4A0V2, c29xA00, enumC49622Gn2));
        return C2H5.A0M(c41681s6, c2h4A0V, null, enumC49622Gn);
    }
}
