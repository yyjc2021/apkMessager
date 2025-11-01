package p000X;

import android.app.Dialog;
import android.os.Bundle;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment;

/* renamed from: X.Ctz */
/* loaded from: classes6.dex */
public final class C27383Ctz {
    public final void A00(C0X0 c0x0, long j, long j2) {
        C09Z aiSingleSubscriptionBottomSheetDialogFragment = (C09Z) c0x0.A0a("AiSingleSubscriptionBottomSheetDialogFragment");
        if (aiSingleSubscriptionBottomSheetDialogFragment == null) {
            aiSingleSubscriptionBottomSheetDialogFragment = new AiSingleSubscriptionBottomSheetDialogFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putLong("subscription_id", j2);
            bundleA0G.putLong("thread_key_id", j);
            aiSingleSubscriptionBottomSheetDialogFragment.setArguments(bundleA0G);
        }
        Dialog dialog = aiSingleSubscriptionBottomSheetDialogFragment.mDialog;
        if (dialog == null || !dialog.isShowing()) {
            aiSingleSubscriptionBottomSheetDialogFragment.A0x(c0x0, "AiSingleSubscriptionBottomSheetDialogFragment");
        }
    }
}
