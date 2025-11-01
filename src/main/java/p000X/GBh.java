package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GBh {
    public final void A00(C0X0 c0x0, InterfaceC36429HSj interfaceC36429HSj, ThreadKey threadKey, long j) {
        C24750yX.A0G(threadKey, 0);
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putString("group_id", null);
        bundleA0A.putLong("community_id", j);
        bundleA0A.putSerializable("listener", interfaceC36429HSj);
        MuteCommunityNotificationDialogFragment muteCommunityNotificationDialogFragment = new MuteCommunityNotificationDialogFragment();
        muteCommunityNotificationDialogFragment.setArguments(bundleA0A);
        muteCommunityNotificationDialogFragment.A0x(c0x0, "MuteCommunityNotificationDialogFragment");
    }

    public final void A01(C0X0 c0x0, ThreadKey threadKey, String str, long j) {
        C24750yX.A0I(threadKey, str);
        C24750yX.A0G(c0x0, 3);
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putString("group_id", str);
        bundleA0A.putLong("community_id", j);
        bundleA0A.putSerializable("listener", null);
        MuteCommunityNotificationDialogFragment muteCommunityNotificationDialogFragment = new MuteCommunityNotificationDialogFragment();
        muteCommunityNotificationDialogFragment.setArguments(bundleA0A);
        muteCommunityNotificationDialogFragment.A0x(c0x0, "MuteCommunityNotificationDialogFragment");
    }
}
