package p000X;

import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38438ILj extends C1H4 {
    public C29X A00;
    public AnonymousClass473 A01;
    public CanvasIcebreakersViewModel A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC44182KsQ interfaceC44182KsQ;
        C24750yX.A0G(c479229a, 0);
        CanvasIcebreakersViewModel canvasIcebreakersViewModel = this.A02;
        JAS jas = (JAS) AbstractC51082Nu.A00(c479229a, canvasIcebreakersViewModel.A0C);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        InterfaceC44180KsO interfaceC44180KsO = jas.A01;
        boolean z = jas.A04;
        if (interfaceC44180KsO instanceof C42847KNs) {
            C42847KNs c42847KNs = (C42847KNs) interfaceC44180KsO;
            List list = c42847KNs.A01;
            J90 j90 = c42847KNs.A00;
            C18P.A1I(list, j90);
            C42853KNy c42853KNy = new C42853KNy();
            c42853KNy.A01 = list;
            c42853KNy.A00 = j90;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC44182KsQ = c42853KNy;
        } else {
            interfaceC44182KsQ = interfaceC44180KsO instanceof C42849KNu ? KO0.A00 : C42854KNz.A00;
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, C43587Khs.A00);
        C0Es c0Es = C0Es.A00;
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43750KkY.A00(c479229a, 31), new Object[]{c0Es});
        C2JI.A00(c479229a, C43753Kkb.A00(c479229a, c2jgA00, 0), new Object[]{c0Es});
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            jA0C = 9221401712017801216L;
        }
        C29X c29x = this.A00;
        C43992Kon c43992KonA01 = C43992Kon.A01(this, 27);
        Integer num = C0RG.A00;
        C50192Ix c50192Ix = new C50192Ix(num, c43992KonA01);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0K = AbstractC165637oT.A0K(c29x, c50192Ix, 0, jA0C);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C39508IqB c39508IqB = new C39508IqB(interfaceC44182KsQ);
        AnonymousClass473 anonymousClass473 = this.A01;
        ImageAspectRatio imageAspectRatio = jas.A00;
        boolean z2 = canvasIcebreakersViewModel.A0E;
        C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(canvasIcebreakersViewModel, 26);
        C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(canvasIcebreakersViewModel, 27);
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, C0RG.A01, num, 100.0f, 0);
        C24750yX.A0J(anonymousClass473, imageAspectRatio);
        C38482INb c38482INb = new C38482INb();
        c38482INb.A02 = c39508IqB;
        c38482INb.A01 = anonymousClass473;
        c38482INb.A03 = imageAspectRatio;
        c38482INb.A06 = z2;
        c38482INb.A07 = z;
        c38482INb.A04 = c43345KdpA1L;
        c38482INb.A05 = c43345KdpA1L2;
        c38482INb.A00 = c29xA0Q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38482INb);
        if (canvasIcebreakersViewModel.A0H) {
            c2h4A0V.A00(new IQU(AbstractC22362AkN.A0f(C61672qw.A00(null, num, 100.0f, 0), num, AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A1i, null)), c36894Hf4A00, EnumC40024Iyo.A06, "", jas.A02, null, null, null, C43992Kon.A01(this, 28), AbstractC165617oR.A04(), true, false));
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0K);
    }
}
