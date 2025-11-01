package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AJ6 implements InterfaceC163917lH {
    public FbUserSession A00;
    public C89744Gn A01;
    public LithoView A02;
    public C146356sR A03;

    @Override // p000X.InterfaceC163917lH
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        boolean zA0V = C24750yX.A0V(c137236bs, interfaceC1518978u);
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
        C147186tn c147186tn = (C147186tn) interfaceC1518978u.AW9(C147186tn.class);
        LithoView lithoView = this.A02;
        FbUserSession fbUserSession = this.A00;
        C146356sR c146356sR = this.A03;
        C89744Gn c89744Gn = this.A01;
        AbstractC93764aE.A0k(zA0V ? 1 : 0, fbUserSession, c146356sR, anonymousClass705);
        AbstractC93754aD.A1M(c147186tn, c89744Gn);
        C195829Ld c195829Ld = new C195829Ld();
        c195829Ld.A00 = fbUserSession;
        c195829Ld.A02 = c137236bs;
        c195829Ld.A04 = c146356sR;
        c195829Ld.A03 = anonymousClass705;
        c195829Ld.A05 = c147186tn;
        c195829Ld.A01 = c89744Gn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c195829Ld);
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
