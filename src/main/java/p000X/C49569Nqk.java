package p000X;

import com.facebook.messaging.communitymessaging.plugins.ccdeprecation.threadbanner.MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl;

/* renamed from: X.Nqk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49569Nqk implements InterfaceC22101Afj {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl A01;
    public final /* synthetic */ LC1 A02;

    public C49569Nqk(MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl, LC1 lc1, long j) {
        this.A01 = messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl;
        this.A02 = lc1;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC22101Afj
    public void CXn(C9HF c9hf) {
        MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl = this.A01;
        boolean zA00 = MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A00(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl);
        LC1 lc1 = this.A02;
        if (!zA00) {
            lc1.A00();
            return;
        }
        long j = this.A00;
        String str = null;
        C2N6.A07(lc1, "updateHandler");
        String str2 = c9hf.A06;
        String str3 = c9hf.A00;
        NrY nrY = new NrY(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl, lc1, j);
        String str4 = c9hf.A01;
        if (str4 != null && !AbstractC18130li.A0Q(str4)) {
            str = str4;
        }
        String str5 = c9hf.A03;
        C27294Cs9 c27294Cs9 = (str5 == null || AbstractC18130li.A0Q(str5)) ? null : new C27294Cs9(new ViewOnClickListenerC48804NbH(lc1, messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl, c9hf.A02, 1, j), MFO.PRIMARY, str5);
        String str6 = c9hf.A05;
        C27294Cs9 c27294Cs92 = (str6 == null || AbstractC18130li.A0Q(str6)) ? null : new C27294Cs9(new ViewOnClickListenerC48804NbH(lc1, messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl, c9hf.A04, 1, j), MFO.SECONDARY, str6);
        lc1.A01(new C6Y8(nrY, lc1, c27294Cs9 != null ? c27294Cs9 : null, c27294Cs92 != null ? c27294Cs92 : null, null, true, str3, str, str2));
    }

    @Override // p000X.InterfaceC22101Afj
    public void onError() {
        this.A02.A00();
    }
}
