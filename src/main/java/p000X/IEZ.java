package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class IEZ extends K9D {
    public JFW A00;
    public final C45801zo A01;
    public final C58342jQ A02;

    public IEZ() {
        JFW jfw = (JFW) AbstractC272018e.A05(148472);
        C58342jQ c58342jQ = (C58342jQ) C272118f.A01(131098);
        C45801zo c45801zo = (C45801zo) C272118f.A01(67699);
        C18Q.A0W(jfw, c58342jQ, c45801zo);
        this.A00 = jfw;
        this.A02 = c58342jQ;
        this.A01 = c45801zo;
    }

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "4757";
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        return EnumC1288965i.A02;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return AbstractC93734aB.A0y(new InterstitialTrigger(308, (String) null));
    }
}
