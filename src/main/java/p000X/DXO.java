package p000X;

import com.facebook.litho.LithoView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes6.dex */
public final class DXO implements InterfaceC163917lH {
    public final /* synthetic */ DXA A00;

    public DXO(DXA dxa) {
        this.A00 = dxa;
    }

    @Override // p000X.InterfaceC163917lH
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        DXA dxa = this.A00;
        LithoView lithoView = dxa.A01;
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(dxa.A00);
        anonymousClass273A00.A0T();
        anonymousClass273A00.A0a(48.0f);
        lithoView.A10(anonymousClass273A00.A00);
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
