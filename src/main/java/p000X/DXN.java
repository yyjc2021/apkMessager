package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes6.dex */
public final class DXN implements InterfaceC163917lH {
    public InterfaceC163917lH A00;

    @Override // p000X.InterfaceC163917lH
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        AbstractC93764aE.A13(c137236bs, interfaceC1518978u, capabilities);
        InterfaceC163917lH interfaceC163917lH = this.A00;
        if (interfaceC163917lH != null) {
            interfaceC163917lH.render(c137236bs, interfaceC1518978u, capabilities);
        }
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
