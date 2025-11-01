package p000X;

import java.util.Set;

/* loaded from: classes5.dex */
public final class ABK implements InterfaceC22099Afh {
    public final /* synthetic */ C178118Zb A00;

    public ABK(C178118Zb c178118Zb) {
        this.A00 = c178118Zb;
    }

    @Override // p000X.InterfaceC22099Afh
    public void Bpt(InterfaceC22234AiC interfaceC22234AiC, Integer num) {
        String str = interfaceC22234AiC.Az3().A1f;
        if (str == null || num == null) {
            return;
        }
        String strA00 = AbstractC202209iZ.A00(num);
        C178118Zb c178118Zb = this.A00;
        Set set = C178118Zb.A0A;
        c178118Zb.A06.A02(interfaceC22234AiC.getIdentifier(), str, strA00);
    }

    @Override // p000X.InterfaceC22099Afh
    public void Bpu(InterfaceC22234AiC interfaceC22234AiC, Integer num) {
        String str = interfaceC22234AiC.Az3().A1f;
        if (str == null || num == null) {
            return;
        }
        String strA00 = AbstractC202209iZ.A00(num);
        C178118Zb c178118Zb = this.A00;
        Set set = C178118Zb.A0A;
        c178118Zb.A06.A02(interfaceC22234AiC.getIdentifier(), str, strA00);
    }
}
