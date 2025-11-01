package p000X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bkp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24750Bkp extends C1H4 {
    public int A00;
    public int A01;
    public C1GB A02;
    public C26822Ck7 A03;
    public CXI A04;
    public Float A05;
    public List A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0153  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        boolean z2 = this.A07;
        if (z2) {
            z = this.A06.size() > 1;
        }
        C24447Bfw c24447Bfw = null;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC22357AkI.A06()), 0, AbstractC165627oS.A0G());
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0L, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(c29xA00, num2, 100.0f, 0), num2, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA003 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num3 = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(c29xA003, num3, true, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s63);
        c22594AoDA05.A2S(this.A00);
        c22594AoDA05.A2P();
        c22594AoDA05.A2R(24.0f);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        Uri uri = this.A04.A00;
        Float f = this.A05;
        Float fValueOf = Float.valueOf(24.0f);
        C24930Bnj c24930Bnj = new C24930Bnj();
        c24930Bnj.A00 = uri;
        c24930Bnj.A02 = fValueOf;
        c24930Bnj.A01 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(c24930Bnj);
        boolean z3 = this.A07;
        c2h4A0V3.A00(z3 ? new C24963BoG(GradientDrawable.Orientation.BOTTOM_TOP, AbstractC22352AkD.A0f(AbstractC165617oR.A04()), null, new int[]{0, this.A01}) : null);
        AbstractC22359AkK.A1K(C22594AoD.A06(c22594AoDA05, AbstractC165607oQ.A0Z(z3 ? new C24963BoG(GradientDrawable.Orientation.TOP_BOTTOM, null, AbstractC22352AkD.A0f(AbstractC165617oR.A04()), new int[]{0, this.A01}) : null, c41681s63, c2h4A0V3, c29xA0d)), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        c2h4A0V.A00(z2 ? AbstractC165617oR.A0J(this.A02, c41681s62, AbstractC165627oS.A0V(c41681s62), AbstractC165637oT.A0Q(AbstractC165637oT.A0R(C61692qy.A01(AbstractC22362AkN.A0R(C61682qx.A00(null, C0RG.A0N, 1, AbstractC22358AkJ.A08()), AbstractC165607oQ.A0s(C0RG.A15, 1, AbstractC165627oS.A0E())), num, C28u.FLEX_END, 1), num3, 2, false), num, 0, 2)) : null);
        if (z) {
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(34.0d);
            Uri uri2 = this.A04.A01;
            List list = this.A06;
            C26822Ck7 c26822Ck7 = this.A03;
            C2H6 c2h6A0f = AbstractC22352AkD.A0f(jDoubleToRawLongBits);
            AbstractC22360AkL.A1O(list, c26822Ck7);
            c24447Bfw = new C24447Bfw();
            c24447Bfw.A00 = uri2;
            c24447Bfw.A02 = c2h6A0f;
            c24447Bfw.A03 = list;
            c24447Bfw.A01 = c26822Ck7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return AbstractC165607oQ.A0a(c24447Bfw, c41681s6, c2h4A0V, c29xA002);
    }
}
