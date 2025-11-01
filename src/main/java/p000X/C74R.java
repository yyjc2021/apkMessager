package p000X;

import com.facebook.xapp.messaging.composer.sendlistener.event.SetSendListenerEvent;
import com.facebook.xapp.messaging.composer.textchangelistener.event.SetTextChangedListenerEvent;

/* renamed from: X.74R */
/* loaded from: classes4.dex */
public final class C74R implements InterfaceC30531Og {
    public final C143976o4 A00;
    public final C4H5 A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public C74R(C143976o4 c143976o4, C4H5 c4h5) {
        C24750yX.A0G(c4h5, 1);
        this.A01 = c4h5;
        this.A00 = c143976o4;
        Integer num = C0RG.A0C;
        this.A02 = AnonymousClass016.A00(num, new C186648qN(this, 22));
        this.A03 = AnonymousClass016.A00(num, new C186648qN(this, 23));
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated")) {
            throw C18P.A0c(str);
        }
        C4H5 c4h5 = this.A01;
        InterfaceC163057jp interfaceC163057jp = (InterfaceC163057jp) this.A02.getValue();
        C24750yX.A0G(interfaceC163057jp, 0);
        c4h5.ARf(new SetSendListenerEvent(interfaceC163057jp));
        C77b c77b = (C77b) this.A03.getValue();
        C24750yX.A0G(c77b, 0);
        c4h5.ARf(new SetTextChangedListenerEvent(c77b));
    }
}
