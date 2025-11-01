package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AJ7 implements InterfaceC163917lH {
    public FbUserSession A00;
    public C89744Gn A01;
    public LithoView A02;
    public HighlightsFeedContent A03;
    public C4H5 A04;
    public C146356sR A05;

    @Override // p000X.InterfaceC163917lH
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        boolean zA0V = C24750yX.A0V(c137236bs, interfaceC1518978u);
        LithoView lithoView = this.A02;
        FbUserSession fbUserSession = this.A00;
        C146356sR c146356sR = this.A05;
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
        C147186tn c147186tn = (C147186tn) interfaceC1518978u.AW9(C147186tn.class);
        C1509170k c1509170k = (C1509170k) interfaceC1518978u.AW9(C1509170k.class);
        DX6 dx6 = (DX6) interfaceC1518978u.AW9(DX6.class);
        C89744Gn c89744Gn = this.A01;
        HighlightsFeedContent highlightsFeedContent = this.A03;
        C4H5 c4h5 = this.A04;
        AbstractC93764aE.A0k(zA0V ? 1 : 0, fbUserSession, c146356sR, anonymousClass705);
        AbstractC93754aD.A1M(c147186tn, c1509170k);
        AbstractC165637oT.A1O(c89744Gn, highlightsFeedContent);
        C24750yX.A0G(c4h5, 10);
        C196439Nm c196439Nm = new C196439Nm();
        c196439Nm.A00 = fbUserSession;
        c196439Nm.A04 = c137236bs;
        c196439Nm.A08 = c146356sR;
        c196439Nm.A07 = anonymousClass705;
        c196439Nm.A09 = c147186tn;
        c196439Nm.A06 = c1509170k;
        c196439Nm.A03 = dx6;
        c196439Nm.A01 = c89744Gn;
        c196439Nm.A02 = highlightsFeedContent;
        c196439Nm.A05 = c4h5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c196439Nm);
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
