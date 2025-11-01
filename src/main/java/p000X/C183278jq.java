package p000X;

/* renamed from: X.8jq */
/* loaded from: classes5.dex */
public final class C183278jq {
    public final InterfaceC17960lN A00;
    public final C183298js A01;
    public final C183288jr A02;

    public C183278jq() {
        C62Z c62z = (C62Z) C272118f.A01(66610);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C24750yX.A0G(c62z, 1);
        C24750yX.A0G(interfaceC17960lN, 2);
        this.A00 = interfaceC17960lN;
        this.A02 = new C183288jr(false, C0RG.A00);
        this.A01 = new C183298js(c62z, interfaceC17960lN);
    }

    public final synchronized C96I A00(String str) {
        C183288jr c183288jr = (C183288jr) this.A01.A01(str, this.A00.now() - 180000);
        if (c183288jr == null) {
            return null;
        }
        if (C24750yX.areEqual(this.A02, c183288jr)) {
            c183288jr = null;
        }
        return new C96I(c183288jr);
    }
}
