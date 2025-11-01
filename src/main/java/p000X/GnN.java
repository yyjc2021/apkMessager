package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GnN implements InterfaceC162417ih {

    /* renamed from: $t */
    public final int f1881$t;
    public final Object A00;
    public final Object A01;

    public GnN(C4H1 c4h1, ThreadKey threadKey, int i) {
        this.f1881$t = i;
        this.A00 = c4h1;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC162417ih
    public final void C5C() {
        ((C4H1) this.A00).A01((ThreadKey) this.A01, this.f1881$t != 0 ? "MsysChatThreadBubble parallel fetch composer completed" : "MsysChatThreadBubble parallel fetch title bar completed");
    }
}
