package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.bottomsheet.FriendRequestReportBlockBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.UserKey;

/* loaded from: classes6.dex */
public final class DRD implements UBW {
    public final /* synthetic */ FriendRequestReportBlockBottomSheetFragment A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public DRD(FriendRequestReportBlockBottomSheetFragment friendRequestReportBlockBottomSheetFragment, String str, String str2) {
        this.A00 = friendRequestReportBlockBottomSheetFragment;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        FriendRequestReportBlockBottomSheetFragment friendRequestReportBlockBottomSheetFragment = this.A00;
        String str = this.A02;
        String str2 = this.A01;
        CHG chg = MigBottomSheetDialogFragment.A00;
        UserKey userKeyA0a = C18N.A0a(str);
        C2BR c2br = (C2BR) AbstractC165617oR.A0l(friendRequestReportBlockBottomSheetFragment, 66826);
        FbUserSession fbUserSession = friendRequestReportBlockBottomSheetFragment.fbUserSession;
        Context contextRequireContext = friendRequestReportBlockBottomSheetFragment.requireContext();
        C24750yX.A0F(userKeyA0a);
        c2br.A00(contextRequireContext, fbUserSession, userKeyA0a).A02(new DM4(friendRequestReportBlockBottomSheetFragment, str, str2));
        friendRequestReportBlockBottomSheetFragment.A01.A01(EnumC81693qi.A0L, C18O.A0c(str));
        friendRequestReportBlockBottomSheetFragment.A0z();
    }
}
