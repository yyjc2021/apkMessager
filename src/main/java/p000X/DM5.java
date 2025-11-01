package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.adminactions.blockmemberoptions.BlockMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import com.facebook.messaging.communitymessaging.adminactions.removememberoptions.RemoveMemberOptionsBottomSheetFragment;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DM5 implements InterfaceC75793dd {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C03G A03;

    public DM5(C03G c03g, int i, long j, long j2) {
        this.A00 = i;
        this.A03 = c03g;
        this.A01 = j;
        this.A02 = j2;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        int i;
        C0X0 c0x0;
        C09Z removeMemberOptionsBottomSheetFragment;
        String str;
        if (user != null) {
            int i2 = this.A00;
            C03G c03g = this.A03;
            long j = this.A01;
            long j2 = this.A02;
            for (Integer num : AbstractC22354AkF.A1b()) {
                switch (num.intValue()) {
                    case 1:
                        i = 1;
                        break;
                    case 2:
                        i = 2;
                        break;
                    default:
                        i = 0;
                        break;
                }
                if (i == i2) {
                    int iIntValue = num.intValue();
                    if (iIntValue == 0) {
                        C26300Cb9 c26300Cb9 = BlockMemberOptionsBottomSheetFragment.A07;
                        C0X0 c0x02 = (C0X0) c03g.element;
                        Bundle bundleA0C = AbstractC22356AkH.A0C(c0x02, 0);
                        bundleA0C.putParcelable("user", user);
                        bundleA0C.putLong("communityId", 0L);
                        bundleA0C.putLong("groupId", j);
                        bundleA0C.putLong("threadId", j2);
                        bundleA0C.putParcelable("extraData", null);
                        BlockMemberOptionsBottomSheetFragment blockMemberOptionsBottomSheetFragment = new BlockMemberOptionsBottomSheetFragment();
                        blockMemberOptionsBottomSheetFragment.setArguments(bundleA0C);
                        blockMemberOptionsBottomSheetFragment.A0x(c0x02, "BlockMemberOptionsFragment");
                        return;
                    }
                    if (iIntValue == 1) {
                        C26303CbC c26303CbC = RemoveMemberOptionsBottomSheetFragment.A07;
                        c0x0 = (C0X0) c03g.element;
                        Bundle bundleA0C2 = AbstractC22356AkH.A0C(c0x0, 0);
                        bundleA0C2.putParcelable("arg_user", user);
                        bundleA0C2.putLong("arg_community_id", 0L);
                        bundleA0C2.putLong("arg_group_id", j);
                        bundleA0C2.putLong("arg_thread_id", j2);
                        bundleA0C2.putParcelable("arg_extra_data", null);
                        removeMemberOptionsBottomSheetFragment = new RemoveMemberOptionsBottomSheetFragment();
                        removeMemberOptionsBottomSheetFragment.setArguments(bundleA0C2);
                        str = "RemoveMemberOptionsFragment";
                    } else {
                        if (iIntValue != 2) {
                            throw C18N.A16();
                        }
                        c0x0 = (C0X0) c03g.element;
                        Long lValueOf = Long.valueOf(j2);
                        Bundle bundleA0C3 = AbstractC22356AkH.A0C(c0x0, 0);
                        bundleA0C3.putParcelable("user", user);
                        bundleA0C3.putLong("community_id", 0L);
                        bundleA0C3.putLong("group_id", j);
                        bundleA0C3.putSerializable("thread_id", lValueOf);
                        bundleA0C3.putParcelable("extra_data", null);
                        removeMemberOptionsBottomSheetFragment = new MuteMemberOptionsFragment();
                        removeMemberOptionsBottomSheetFragment.setArguments(bundleA0C3);
                        str = "MuteMemberOptionsFragment";
                    }
                    removeMemberOptionsBottomSheetFragment.A0t(c0x0, str);
                    return;
                }
            }
            throw AbstractC10760Rg.A03(AbstractC165597oP.A00(131), i2);
        }
    }
}
