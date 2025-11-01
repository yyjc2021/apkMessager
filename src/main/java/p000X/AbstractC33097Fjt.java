package p000X;

import android.os.Bundle;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;

/* renamed from: X.Fjt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33097Fjt {
    public static final GroupInviteLinkJoinFragment A00(InterfaceC36373HPy interfaceC36373HPy, GroupInviteLinkData groupInviteLinkData, String str) {
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = new GroupInviteLinkJoinFragment();
        groupInviteLinkJoinFragment.A04 = str;
        groupInviteLinkJoinFragment.A03 = C27791Ba.A01(groupInviteLinkJoinFragment, 83093);
        groupInviteLinkJoinFragment.A01 = C273518x.A00(100340);
        groupInviteLinkJoinFragment.A00 = AbstractC22354AkF.A0I();
        groupInviteLinkJoinFragment.A02 = C273518x.A00(68129);
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("arg_group_info", groupInviteLinkData);
        groupInviteLinkJoinFragment.setArguments(bundleA07);
        ((BaseGroupInviteLinkJoinFragment) groupInviteLinkJoinFragment).A01 = interfaceC36373HPy;
        return groupInviteLinkJoinFragment;
    }
}
