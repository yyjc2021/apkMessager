package p000X;

import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.messaging.business.inboxads.postclick.fragment.InboxAdsPostClickFragment;

/* loaded from: classes8.dex */
public final class KBC implements InterfaceC163627kl {
    public final /* synthetic */ JLT A00;
    public final /* synthetic */ C40720JPn A01;

    public KBC(JLT jlt, C40720JPn c40720JPn) {
        this.A01 = c40720JPn;
        this.A00 = jlt;
    }

    @Override // p000X.InterfaceC163627kl
    public void BoA() {
        InboxAdsPostClickFragment inboxAdsPostClickFragment = this.A00.A00.A00;
        C120365lq c120365lq = inboxAdsPostClickFragment.A04;
        if (c120365lq != null) {
            InboxAdsItem inboxAdsItem = inboxAdsPostClickFragment.A03;
            C24750yX.A0G(inboxAdsItem, 0);
            C120355lp c120355lp = c120365lq.A00;
            c120355lp.A01(c120355lp.A03, inboxAdsItem);
        }
        if (inboxAdsPostClickFragment.A03 != null) {
            AbstractC36438HSt.A0k(inboxAdsPostClickFragment).A00("postclick_user_action_hider", inboxAdsPostClickFragment.A03.A00.A0F);
        }
        ((JUN) inboxAdsPostClickFragment.A09.get()).A04 = C0RG.A0C;
        inboxAdsPostClickFragment.A10();
    }

    @Override // p000X.InterfaceC163627kl
    public void C0Z() {
        JRX jrx = (JRX) this.A00.A00.A00.A0A.get();
        if (!jrx.A01 || jrx.A00 == null) {
            return;
        }
        ((K4T) jrx.A02.get()).A01(EnumC105054wK.A09);
    }
}
