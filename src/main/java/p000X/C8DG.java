package p000X;

/* renamed from: X.8DG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DG {
    public C8DK A00;
    public C8DJ A01;
    public InterfaceC22205Ahf A02;
    public boolean A03;
    public final InterfaceC22245AiP A04;
    public final C8DH A05;
    public final boolean A06;
    public final boolean A07;
    public volatile boolean A08;

    public C8DG(InterfaceC22245AiP interfaceC22245AiP) {
        C8DH c8dhApu = interfaceC22245AiP instanceof C8DH ? (C8DH) interfaceC22245AiP : interfaceC22245AiP instanceof C8DI ? ((C8DI) interfaceC22245AiP).Apu() : null;
        this.A08 = true;
        if (interfaceC22245AiP == null) {
            AnonymousClass066.A00(interfaceC22245AiP);
            throw C0RU.createAndThrow();
        }
        this.A04 = interfaceC22245AiP;
        this.A05 = c8dhApu;
        if (interfaceC22245AiP instanceof C8DJ) {
            this.A01 = (C8DJ) interfaceC22245AiP;
        }
        this.A00 = new C8DK();
        this.A06 = interfaceC22245AiP instanceof InterfaceC22338Ajz;
        this.A07 = interfaceC22245AiP instanceof C8DL;
    }

    public boolean A00() {
        return this.A08 && this.A04.isEnabled();
    }
}
