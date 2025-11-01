package p000X;

import com.facebook.messaging.chatheads.status.crashreporting.ChatHeadAppDeathListener$Companion$ChatHeadProxyObject;

/* loaded from: classes8.dex */
public final class KBO implements InterfaceC164207ll {
    public final Object A00 = new ChatHeadAppDeathListener$Companion$ChatHeadProxyObject();

    @Override // p000X.InterfaceC164207ll
    public void BwC() {
        C19510oB.A06(AbstractC19630oQ.A5L, "COLLAPSED");
        AbstractC12450a4.A01(this.A00);
    }

    @Override // p000X.InterfaceC164207ll
    public void C0m() {
        C19510oB.A06(AbstractC19630oQ.A5L, "DISAPPEARED");
        AbstractC12450a4.A01(this.A00);
    }

    @Override // p000X.InterfaceC164207ll
    public void C46() {
        C19510oB.A06(AbstractC19630oQ.A5L, "EXPANDED");
    }
}
