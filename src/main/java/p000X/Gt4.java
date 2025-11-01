package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gt4 implements InterfaceC36320HNv {
    public InterfaceC36404HRe A00;
    public HQG A01;
    public InterfaceC36383HQi A02;
    public C33936FyQ A03;
    public HM9 A04;

    @Override // p000X.InterfaceC36320HNv
    public void DIY(FKH fkh, String str) {
        C24750yX.A0G(fkh, 1);
        InterfaceC36404HRe interfaceC36404HRe = this.A00;
        G6B g6bB0n = interfaceC36404HRe.B0n();
        ImmutableMap immutableMap = interfaceC36404HRe.B0k().A0F.A00;
        ImmutableMap.Builder builderA15 = ECF.A15();
        if (immutableMap.containsKey(str)) {
            C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
            while (c4ggA0S.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
                if (!AnonymousClass001.A0j(entryA13).equals(str)) {
                    builderA15.put(entryA13.getKey(), entryA13.getValue());
                }
            }
        } else {
            builderA15.putAll(immutableMap);
        }
        ImmutableMap immutableMapA16 = ECF.A16(builderA15, str, fkh);
        C33932FyL c33932FyL = new C33932FyL();
        c33932FyL.A00 = immutableMapA16;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        g6bB0n.A0F = c33932FyL;
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
        if (interfaceC36404HRe.B0k().A0G.A0E) {
            return;
        }
        this.A02.DHv(C18O.A1W(FKH.COMPLETE, fkh));
    }
}
