package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.Cd5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26414Cd5 {
    public static final void A00(C0X0 c0x0, ThreadSummary threadSummary, String str, String str2, String str3, boolean z) {
        String strA00 = GSl.A00(Pj8.A08, str);
        if (strA00 == null) {
            strA00 = str;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("INVITE_LINK", strA00);
        bundleA0G.putParcelable("THREAD_SUMMARY", threadSummary);
        bundleA0G.putString("ENTRY_POINT", str3);
        bundleA0G.putString("COMMUNITY_ID", str2);
        bundleA0G.putBoolean("IS_RESET_ENABLED", z);
        QrCodeBottomSheetFragment qrCodeBottomSheetFragment = new QrCodeBottomSheetFragment();
        qrCodeBottomSheetFragment.setArguments(bundleA0G);
        if (c0x0.A0a("QrCodeBottomSheetFragment") == null) {
            qrCodeBottomSheetFragment.A0x(c0x0, "QrCodeBottomSheetFragment");
        }
    }
}
