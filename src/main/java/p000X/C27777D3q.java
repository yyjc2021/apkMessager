package p000X;

import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.publicchats.broadcastchats.join.DiscoverablePublicBroadcastChatJoinNuxFragment;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.D3q */
/* loaded from: classes6.dex */
public final class C27777D3q {
    public static final void A00(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 1);
        DiscoverablePublicBroadcastChatJoinNuxFragment discoverablePublicBroadcastChatJoinNuxFragment = new DiscoverablePublicBroadcastChatJoinNuxFragment();
        C271918d c271918dA00 = C271918d.A00(67451);
        if (c0x0.A1S()) {
            return;
        }
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(((C205889ph) c271918dA00.get()).A00);
        C28051Cd c28051Cd = C1DM.A1E;
        if (fbSharedPreferencesA0B.Ac7(c28051Cd, true)) {
            ((C179708cY) C273418w.A0D(discoverablePublicBroadcastChatJoinNuxFragment.A01)).A0B(AbstractC93724aA.A00(1596));
            C0M4 c0m4 = ((C205889ph) c271918dA00.get()).A00.A00;
            C18P.A14(c0m4, c28051Cd, false);
            C18N.A1I(C18P.A0U(c0m4), C1DM.A1I, false);
            discoverablePublicBroadcastChatJoinNuxFragment.A0x(c0x0, "DISCOVERABLE_PUBLIC_BROADCAST_CHAT_JOIN_NUX_FRAGMENT");
        }
    }

    public final void A01(C0X0 c0x0, GroupInviteLinkData groupInviteLinkData) {
        if (groupInviteLinkData.A0L || groupInviteLinkData.A04 != FLX.A05) {
            return;
        }
        A00(c0x0);
    }
}
