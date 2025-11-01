package p000X;

import com.meta.metaai.imagine.video.p128ui.LoadingComponentWithProgress$render$2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IL3 extends C1H4 {
    public Long A00;
    public Long A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA00 = AbstractC22359AkK.A00(c479229a, C43760Kki.A01(c479229a, 17), AbstractC22352AkD.A1a());
        C2JG c2jgA00 = C2JB.A00(c479229a, C43760Kki.A01(this, 18));
        C2JI.A00(c479229a, C43752Kka.A00(c2jgA00, this, 48), new Object[]{this.A00, Long.valueOf(AnonymousClass001.A07(c2jgA00.A00()))});
        C2JG c2jgA002 = C2JB.A00(c479229a, C43639Kij.A00);
        Long lValueOf = Long.valueOf(AnonymousClass001.A07(c2jgA00.A00()));
        Long l = this.A01;
        AbstractC51102Nw.A00(c479229a, new LoadingComponentWithProgress$render$2(c2jgA00, c2jgA002, this, null), new Object[]{lValueOf, l});
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, new C43362KeA(iA00, 6), AnonymousClass001.A1Z(iA00));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(null, num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6);
        float fA00 = l == null ? 0.0f : C18N.A00(c2jgA002.A00());
        C29X c29xA0Q2 = AbstractC165637oT.A0Q(AbstractC120875mq.A00(AbstractC22361AkM.A0L(null, 1), l != null ? 1.0f : 0.0f), num, AbstractC42038JuL.A03(c2h4A0O, EnumC40033Iyx.A3J, null), 2);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(68.0d);
        C38449ILu c38449ILu = new C38449ILu();
        c38449ILu.A00 = fA00;
        c38449ILu.A01 = jDoubleToRawLongBits;
        c38449ILu.A02 = c29xA0Q2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0b(c38449ILu, c41681s6, c2h4A0O, c29xA0Q);
    }
}
