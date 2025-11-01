package p000X;

import android.os.Bundle;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameLiveDialogFragment;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.FjJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33062FjJ {
    public static final SetNicknameLiveDialogFragment A00(ThreadSummary threadSummary, User user, User user2) {
        AbstractC93754aD.A1N(threadSummary, user, 1);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("thread_summary", threadSummary);
        bundleA0G.putParcelable("viewer_user", user);
        bundleA0G.putParcelable("other_user", user2);
        bundleA0G.putBoolean(AbstractC93724aA.A00(491), true);
        SetNicknameLiveDialogFragment setNicknameLiveDialogFragment = new SetNicknameLiveDialogFragment();
        setNicknameLiveDialogFragment.setArguments(bundleA0G);
        return setNicknameLiveDialogFragment;
    }
}
