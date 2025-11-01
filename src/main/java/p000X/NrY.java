package p000X;

import com.facebook.messaging.communitymessaging.plugins.ccdeprecation.threadbanner.MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl;

/* loaded from: classes9.dex */
public final class NrY implements E8G {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl A01;
    public final /* synthetic */ LC1 A02;

    public NrY(MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl, LC1 lc1, long j) {
        this.A01 = messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl;
        this.A00 = j;
        this.A02 = lc1;
    }

    @Override // p000X.E8G
    public void onDismiss() {
        MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl = this.A01;
        long j = this.A00;
        this.A02.A00();
        C273418w.A0G(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A03);
        C209749yV.A00(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A02, "THREAD_VIEW", j);
    }
}
