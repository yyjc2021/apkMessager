package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.customthreads.name.dialog.ThreadNameSettingDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public abstract class GEi {
    public static final void A00(C0X0 c0x0, CallerContext callerContext, ThreadKey threadKey, String str) {
        ThreadNameSettingDialogFragment threadNameSettingDialogFragment = new ThreadNameSettingDialogFragment();
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putParcelable("caller_context", callerContext);
        bundleA0A.putString("current_thread_name", str);
        threadNameSettingDialogFragment.setArguments(bundleA0A);
        threadNameSettingDialogFragment.A0x(c0x0, "threadNameDialog");
    }

    public static final void A01(C0X0 c0x0, CallerContext callerContext, ThreadSummary threadSummary) {
        if (threadSummary.A2W) {
            ThreadNameSettingDialogFragment threadNameSettingDialogFragment = new ThreadNameSettingDialogFragment();
            Bundle bundleA0G = C18N.A0G();
            ECF.A1K(bundleA0G, threadSummary.A0i);
            bundleA0G.putParcelable("caller_context", callerContext);
            bundleA0G.putString("current_thread_name", threadSummary.A1s);
            threadNameSettingDialogFragment.setArguments(bundleA0G);
            threadNameSettingDialogFragment.A1H(c0x0, "threadNameDialog", true);
        }
    }
}
