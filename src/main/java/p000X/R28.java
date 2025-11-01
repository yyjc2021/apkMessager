package p000X;

/* loaded from: classes10.dex */
public final class R28 implements InterfaceC55790Rpg {
    public final /* synthetic */ P2V A00;

    public R28(P2V p2v) {
        this.A00 = p2v;
    }

    @Override // p000X.InterfaceC55790Rpg
    public /* bridge */ /* synthetic */ void A7D(InterfaceC55622Rlk interfaceC55622Rlk, Object obj) {
        P2V p2v;
        InterfaceC56149Rwo interfaceC56149Rwo;
        InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) obj;
        if (interfaceC22252AiY == null || (interfaceC56149Rwo = (p2v = this.A00).A04) == null) {
            return;
        }
        R6G r6g = new R6G(interfaceC22252AiY, ((C51665OxI) interfaceC56149Rwo).A03);
        r6g.A00 = -p2v.A00;
        p2v.A04.AyT().A65(r6g, 0);
    }

    @Override // p000X.InterfaceC55790Rpg
    public /* bridge */ /* synthetic */ void CpL(Object obj) {
        InterfaceC56149Rwo interfaceC56149Rwo = this.A00.A04;
        if (interfaceC56149Rwo != null) {
            interfaceC56149Rwo.AyT().Com(0, obj);
        }
    }
}
