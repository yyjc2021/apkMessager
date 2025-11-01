package p000X;

import com.meta.metaai.shared.feedback.model.FeedbackMedia;

/* loaded from: classes8.dex */
public final class ILD extends C1H4 {
    public FeedbackMedia A00;
    public Integer A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Integer num = this.A00.A00;
        float f = (num == null || 1 - num.intValue() == 0) ? 1.0f : 0.5625f;
        C29Y c29y = C29X.A02;
        long jA0C = AbstractC165627oS.A0C();
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A09, 0, jA0F), AbstractC165607oQ.A0s(C0RG.A0B, 0, jA0F), 0, jA0C), C0RG.A00, 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(null, C0RG.A15, 0, Double.doubleToRawLongBits(180.0d)), C0RG.A0Y, f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC165627oS.A1I(new IPD(c29y, null, C43765Kkn.A03(this, 23), AbstractC22358AkJ.A08()), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA00);
        return C2H5.A0l(c41681s6, c2h4A0V, c29xA0P, c28u, enumC49622Gn);
    }
}
