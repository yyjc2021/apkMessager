package p000X;

import android.app.Dialog;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.livelocation.bindings.usernotice.LocationSharingUserNoticeBottomSheetFragment;

/* renamed from: X.CdM */
/* loaded from: classes6.dex */
public abstract class AbstractC26431CdM {
    /* JADX WARN: Removed duplicated region for block: B:26:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(C0X0 c0x0) {
        boolean z;
        Dialog dialog;
        C24750yX.A0G(c0x0, 0);
        C27139CpV c27139CpV = (C27139CpV) AbstractC272018e.A05(82116);
        Fragment fragmentA0a = c0x0.A0a(AbstractC36434HSp.A00(220));
        if (fragmentA0a == null || !(fragmentA0a instanceof LocationSharingUserNoticeBottomSheetFragment) || (dialog = ((C09Z) fragmentA0a).mDialog) == null) {
            z = false;
        } else {
            z = true;
            if (!dialog.isShowing()) {
            }
        }
        return (AbstractC22355AkG.A1X(C273418w.A0B(c27139CpV.A00), (C29071Hm) AbstractC29061Hl.A06(C273418w.A05(c27139CpV.A01), 131496), "location_share_user_notice_responded") || z) ? false : true;
    }
}
