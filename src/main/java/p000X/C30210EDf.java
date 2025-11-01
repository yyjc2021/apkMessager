package p000X;

import android.os.Bundle;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.contentdiscovery.bottomsheet.LifeEventsBottomSheetDialogFragment;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;

/* renamed from: X.EDf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30210EDf implements InterfaceC36406HRg {
    public final /* synthetic */ FriendsTabFragment A00;

    public C30210EDf(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    @Override // p000X.InterfaceC36406HRg
    public void CAP(ThreadKey threadKey, LifeEvent lifeEvent) {
        String str;
        FriendsTabFragment friendsTabFragment = this.A00;
        if (friendsTabFragment.getContext() != null) {
            if (friendsTabFragment.A0V != null) {
                if (!C31351Sk.A00()) {
                    ((ELN) friendsTabFragment.A0o.get()).A01(FL5.A02, C0RG.A00, lifeEvent.A0B, lifeEvent.A0F, lifeEvent.A0D, lifeEvent.A01, lifeEvent.A00);
                }
                friendsTabFragment.A0V.A04(FL5.A02, C0RG.A00, lifeEvent.A0B, lifeEvent.A0F, lifeEvent.A0D, lifeEvent.A01, lifeEvent.A00);
            }
            if (!C31351Sk.A00()) {
                ((C1289265n) C28231Dh.A01(friendsTabFragment.getContext(), 68269)).A06(threadKey, "content_discovery_life_event");
                return;
            }
            C34128G8f c34128G8f = (C34128G8f) AbstractC272018e.A09(friendsTabFragment.A0F, 99829);
            ELL ell = friendsTabFragment.A0V;
            if (ell != null) {
                synchronized (ell) {
                    str = ell.A01;
                }
            } else {
                str = null;
            }
            c34128G8f.A00(friendsTabFragment.getContext(), friendsTabFragment.A03, lifeEvent, str);
            ELL ell2 = friendsTabFragment.A0V;
            if (ell2 != null) {
                ell2.A01();
            }
        }
    }

    @Override // p000X.InterfaceC36406HRg
    public void CAX(ThreadKey threadKey, LifeEvent lifeEvent) {
        FriendsTabFragment friendsTabFragment = this.A00;
        ELL ell = friendsTabFragment.A0V;
        if (ell != null) {
            ell.A02(FL5.A02, lifeEvent.A00, lifeEvent.A01);
        }
        FL5 fl5 = FL5.A02;
        LifeEventsBottomSheetDialogFragment lifeEventsBottomSheetDialogFragment = new LifeEventsBottomSheetDialogFragment();
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putSerializable("surface", fl5);
        bundleA0A.putParcelable("life_event", lifeEvent);
        lifeEventsBottomSheetDialogFragment.setArguments(bundleA0A);
        lifeEventsBottomSheetDialogFragment.A0t(friendsTabFragment.getChildFragmentManager(), "LifeEventsBottomSheetDialogFragment");
    }

    @Override // p000X.InterfaceC36406HRg
    public void CSa() {
        FriendsTabFragment friendsTabFragment = this.A00;
        ELL ell = friendsTabFragment.A0V;
        if (ell != null && ell.A01 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(ell.A03), "content_discovery_see_all_click");
            if (c62112rgA0A.isSampled()) {
                String str = ell.A01;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC93734aB.A1L(c62112rgA0A, str);
                c62112rgA0A.A0H("entry_point");
                c62112rgA0A.Beo();
            }
        }
        if (friendsTabFragment.A04.Baj()) {
            EW2 ew2 = new EW2();
            C32789Fbq c32789Fbq = friendsTabFragment.A0U;
            if (c32789Fbq != null) {
                ew2.A02 = c32789Fbq;
            }
            friendsTabFragment.A04.DA6(ew2, C0RG.A0u, EW2.__redex_internal_original_name);
        }
    }
}
