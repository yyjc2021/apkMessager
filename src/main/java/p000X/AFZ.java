package p000X;

/* loaded from: classes5.dex */
public final class AFZ implements InterfaceC22013AeB {

    /* renamed from: $t */
    public final int f801$t;
    public final Object A00;
    public final Object A01;

    public AFZ(InterfaceC22086AfT interfaceC22086AfT, Throwable th, int i) {
        this.f801$t = i;
        this.A00 = interfaceC22086AfT;
        this.A01 = th;
    }

    @Override // p000X.InterfaceC22013AeB
    public final void C61() {
        ((InterfaceC22086AfT) this.A00).onError((Throwable) this.A01);
    }
}
