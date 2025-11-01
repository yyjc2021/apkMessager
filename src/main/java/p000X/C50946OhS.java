package p000X;

/* renamed from: X.OhS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50946OhS implements InterfaceC55596RlJ {
    public int A00;
    public InterfaceC55596RlJ A02;
    public InterfaceC165007nB A03;
    public boolean A05;
    public boolean A06;
    public InterfaceC55596RlJ A01 = new C50956Ohc();
    public InterfaceC50947OhT A04 = InterfaceC50947OhT.A00;

    @Override // p000X.InterfaceC55596RlJ
    public /* bridge */ /* synthetic */ InterfaceC56106Rw6 AJw() {
        InterfaceC55596RlJ interfaceC55596RlJ = this.A02;
        InterfaceC56106Rw6 interfaceC56106Rw6AJw = interfaceC55596RlJ != null ? interfaceC55596RlJ.AJw() : null;
        int i = this.A00;
        InterfaceC165007nB interfaceC165007nB = this.A03;
        if (interfaceC165007nB == null) {
            AbstractC116205dI.A01(interfaceC165007nB);
            throw C0RU.createAndThrow();
        }
        C50955Ohb c50955Ohb = interfaceC56106Rw6AJw == null ? null : new C50955Ohb(interfaceC165007nB);
        InterfaceC56106Rw6 interfaceC56106Rw6AJw2 = this.A01.AJw();
        C24750yX.A0C(interfaceC56106Rw6AJw2);
        return new C50957Ohd(c50955Ohb, interfaceC56106Rw6AJw, interfaceC56106Rw6AJw2, interfaceC165007nB, this.A04, i, this.A06, this.A05);
    }
}
