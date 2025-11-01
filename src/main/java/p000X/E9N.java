package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Deprecated;

/* loaded from: classes6.dex */
public interface E9N {
    @Deprecated(message = "Use [ThreadSummaryRepository#findById(ThreadKey, FbUserSession)] instead")
    LiveData AU7(ThreadKey threadKey);

    LiveData AU8(FbUserSession fbUserSession, ThreadKey threadKey);
}
