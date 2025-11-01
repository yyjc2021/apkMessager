package p000X;

import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.Set;

/* loaded from: classes5.dex */
public final class ALH implements InterfaceC22056Aes {
    public final /* synthetic */ C169637wI A00;
    public final /* synthetic */ InterfaceC21908AcS A01;
    public final /* synthetic */ Set A02;

    public ALH(C169637wI c169637wI, InterfaceC21908AcS interfaceC21908AcS, Set set) {
        this.A02 = set;
        this.A00 = c169637wI;
        this.A01 = interfaceC21908AcS;
    }

    @Override // p000X.InterfaceC22056Aes
    public void CNu(Reaction reaction) {
        InterfaceC164647mX interfaceC164647mX;
        C24750yX.A0G(reaction, 0);
        String str = reaction.A01;
        boolean zContains = this.A02.contains(str);
        C169637wI c169637wI = this.A00;
        C0K4 c0k4 = c169637wI.A01;
        if (zContains) {
            InterfaceC22130AgG interfaceC22130AgG = (InterfaceC22130AgG) c0k4.getValue();
            C131016Ek c131016Ek = (C131016Ek) this.A01;
            interfaceC164647mX = c131016Ek.A00;
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            interfaceC22130AgG.CpV(c131016Ek.A01.A00, Long.valueOf(abstractC187088rA.A02), abstractC187088rA.A08, str);
        } else {
            InterfaceC22130AgG interfaceC22130AgG2 = (InterfaceC22130AgG) c0k4.getValue();
            C131016Ek c131016Ek2 = (C131016Ek) this.A01;
            interfaceC164647mX = c131016Ek2.A00;
            AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
            interfaceC22130AgG2.A7R(c131016Ek2.A01.A00, reaction, null, Long.valueOf(abstractC187088rA2.A02), abstractC187088rA2.A08);
        }
        ((C169547w8) c169637wI.A00.getValue()).A02(interfaceC164647mX, "reaction_tray_overreact", null, null);
    }
}
