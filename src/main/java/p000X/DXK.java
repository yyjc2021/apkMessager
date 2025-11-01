package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.presence.api.model.Note;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DXK implements InterfaceC163917lH {
    public FbUserSession A00;
    public LithoView A01;
    public Note A02;
    public BRQ A03;
    public C27186CqH A04;
    public EB0 A05;
    public C146356sR A06;

    @Override // p000X.InterfaceC163917lH
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C24750yX.A0I(c137236bs, interfaceC1518978u);
        LithoView lithoView = this.A01;
        FbUserSession fbUserSession = this.A00;
        C146356sR c146356sR = this.A06;
        EB0 eb0 = this.A05;
        BRQ brq = this.A03;
        C27186CqH c27186CqH = this.A04;
        Note note = this.A02;
        C18O.A1M(fbUserSession, 2, c146356sR);
        C24750yX.A0G(brq, 6);
        C24748Bkn c24748Bkn = new C24748Bkn();
        c24748Bkn.A06 = c137236bs;
        c24748Bkn.A00 = fbUserSession;
        c24748Bkn.A05 = interfaceC1518978u;
        c24748Bkn.A07 = c146356sR;
        c24748Bkn.A04 = eb0;
        c24748Bkn.A02 = brq;
        c24748Bkn.A03 = c27186CqH;
        c24748Bkn.A01 = note;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c24748Bkn);
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
