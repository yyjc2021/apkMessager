package p000X;

import com.facebook.messaging.business.inboxads.postclick.fragment.InboxAdsPostClickFragment;

/* loaded from: classes8.dex */
public final class JVC {
    public final /* synthetic */ InboxAdsPostClickFragment A00;

    public JVC(InboxAdsPostClickFragment inboxAdsPostClickFragment) {
        this.A00 = inboxAdsPostClickFragment;
    }

    public void A00() {
        InboxAdsPostClickFragment inboxAdsPostClickFragment = this.A00;
        ((JUN) inboxAdsPostClickFragment.A09.get()).A04 = C0RG.A00;
        if (inboxAdsPostClickFragment.A03 != null) {
            AbstractC36438HSt.A0k(inboxAdsPostClickFragment).A00("postclick_user_action_ad_click", inboxAdsPostClickFragment.A03.A00.A0F);
        }
        JRX jrx = (JRX) inboxAdsPostClickFragment.A0A.get();
        EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
        if (jrx.A01) {
            ((K4T) jrx.A02.get()).A00(enumC105054wK);
        }
    }
}
