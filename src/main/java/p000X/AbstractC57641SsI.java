package p000X;

import android.os.Bundle;
import com.facebook.messaging.blocking.p028ui.ManageMessagesFragment;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.SsI */
/* loaded from: classes11.dex */
public abstract class AbstractC57641SsI {
    public static void A00(C0X0 c0x0, ThreadSummary threadSummary, User user) {
        ManageMessagesFragment manageMessagesFragment = new ManageMessagesFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("arg_blockee", user);
        bundleA0G.putParcelable("arg_thread_summary", threadSummary);
        bundleA0G.putInt("arg_entry_point", 9);
        bundleA0G.putBoolean("arg_is_first_load", true);
        manageMessagesFragment.setArguments(bundleA0G);
        manageMessagesFragment.A0x(c0x0, ECE.A00(176));
    }
}
