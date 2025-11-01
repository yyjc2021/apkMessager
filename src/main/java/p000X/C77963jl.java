package p000X;

/* renamed from: X.3jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77963jl implements AnonymousClass471 {
    public static C77963jl A01;
    public static C77963jl A02;
    public final C84743wo A00;

    public C77963jl(InterfaceC056402f interfaceC056402f) {
        this.A00 = new C84743wo(interfaceC056402f);
    }

    @Override // p000X.AnonymousClass471
    public void C3g() {
    }

    @Override // p000X.AnonymousClass471
    public synchronized void C3j(int i) {
        InterfaceC056402f interfaceC056402f = this.A00.A00;
        int i2 = interfaceC056402f.getInt("event_seq", 0) + i;
        C06F c06fAQD = interfaceC056402f.AQD();
        c06fAQD.A08("event_seq", i2);
        c06fAQD.A05();
    }
}
