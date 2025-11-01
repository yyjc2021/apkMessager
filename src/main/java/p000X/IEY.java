package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class IEY extends K9D {
    public static final InterstitialTrigger A01 = new InterstitialTrigger(118, (String) null);
    public FbUserSession A00;

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "9280";
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        return EnumC1288965i.A02;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return AbstractC93734aB.A0y(A01);
    }
}
