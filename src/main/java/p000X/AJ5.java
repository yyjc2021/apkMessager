package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AJ5 implements InterfaceC163917lH {
    public C89744Gn A00;
    public LithoView A01;
    public BOZ A02;
    public C146356sR A03;

    @Override // p000X.InterfaceC163917lH
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        boolean zA0V = C24750yX.A0V(c137236bs, interfaceC1518978u);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c137236bs.A00);
        LithoView lithoView = this.A01;
        C146356sR c146356sR = this.A03;
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
        C147186tn c147186tn = (C147186tn) interfaceC1518978u.AW9(C147186tn.class);
        BOZ boz = this.A02;
        C89744Gn c89744Gn = this.A00;
        AbstractC93764aE.A0k(zA0V ? 1 : 0, fbUserSessionA0M, c146356sR, anonymousClass705);
        AbstractC93764aE.A14(c147186tn, boz, c89744Gn);
        C196039Ly c196039Ly = new C196039Ly();
        c196039Ly.A00 = fbUserSessionA0M;
        c196039Ly.A03 = c137236bs;
        c196039Ly.A05 = c146356sR;
        c196039Ly.A04 = anonymousClass705;
        c196039Ly.A06 = c147186tn;
        c196039Ly.A02 = boz;
        c196039Ly.A01 = c89744Gn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c196039Ly);
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
