package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9LA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LA extends C1H4 {
    public int A00;
    public BT1 A01;
    public C1GB A02;
    public InterfaceC164647mX A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        CallerContext callerContextA05 = CallerContext.A05((ContextChain) c41681s6A0I.A0M(ContextChain.class), "ProfilePictureDecoratorComponentSpec");
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        C186158pX c186158pXA05 = C186148pW.A05(c2h4A0V.A00);
        c186158pXA05.A0L();
        c186158pXA05.A1y(AnonymousClass277.BOTTOM, this.A00);
        c186158pXA05.A0H();
        c186158pXA05.A1L(C01882._name_removed__res_0x7f19001b);
        c186158pXA05.A2P(callerContextA05);
        BT1 bt1 = this.A01;
        c186158pXA05.A2Q(bt1.A01);
        AbstractC165617oR.A1L(c186158pXA05, C187128rE.A00(this, c2h4A0V, 23));
        c186158pXA05.A1x(AnonymousClass277.ALL, 0.0f);
        c186158pXA05.A2L(bt1.A00);
        c186158pXA05.A2D(true);
        AbstractC165607oQ.A1M(c186158pXA05);
        C186148pW c186148pW = c186158pXA05.A00;
        C41731sB c41731sB = ((AbstractC88894Cm) c186158pXA05).A02;
        c186148pW.A05 = c41731sB.A05(C01882._name_removed__res_0x7f190015);
        c186158pXA05.A00.A03 = c41731sB.A05(C01882._name_removed__res_0x7f19000a);
        c2h4A0V.A00(c186158pXA05.A2N());
        return new C2YA(AbstractC165617oR.A0J(this.A02, c41681s6A0I, c2h4A0V, c29xA0d), null, c03rArrA1R);
    }
}
