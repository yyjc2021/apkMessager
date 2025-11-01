package p000X;

import com.facebook.messenger.app.update.InAppUpdater;

/* loaded from: classes9.dex */
public final class O3S implements OVT {
    public final /* synthetic */ InAppUpdater A00;

    public O3S(InAppUpdater inAppUpdater) {
        this.A00 = inAppUpdater;
    }

    @Override // p000X.OVT
    public final void BwU(AnonymousClass416 anonymousClass416) {
        C24750yX.A0G(anonymousClass416, 0);
        if (!anonymousClass416.A0F()) {
            C18960nH.A0F("InAppUpdate", "AppUpdateInfo Listener Failed");
            return;
        }
        C06F c06fAQD = C95794e9.A00().AQD();
        c06fAQD.A09(AbstractC93724aA.A00(963), C273418w.A00(InAppUpdater.A02));
        c06fAQD.A0C(ECE.A00(215), false);
        c06fAQD.A05();
        this.A00.A00 = ((MVU) anonymousClass416.A05()).A00 == 2;
    }
}
