package p000X;

import com.facebook.xapp.messaging.reactions.model.Reaction;

/* loaded from: classes5.dex */
public final class ALG implements InterfaceC22056Aes {
    public final /* synthetic */ C169697wO A00;
    public final /* synthetic */ String A01;

    public ALG(C169697wO c169697wO, String str) {
        this.A00 = c169697wO;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC22056Aes
    public void CNu(Reaction reaction) {
        C24750yX.A0G(reaction, 0);
        C169697wO c169697wO = this.A00;
        InterfaceC22130AgG interfaceC22130AgG = c169697wO.A01;
        if (interfaceC22130AgG != null) {
            interfaceC22130AgG.A7R(null, reaction, null, null, this.A01);
        }
        c169697wO.A02.A02(null, "quick_reaction_pill", null, null);
    }
}
