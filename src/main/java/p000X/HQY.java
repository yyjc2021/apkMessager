package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public interface HQY {
    ListenableFuture ATs(FbUserSession fbUserSession, C34337GIt c34337GIt, UserKey userKey);

    ListenableFuture ATt(FbUserSession fbUserSession, ThreadSummary threadSummary, ImmutableList immutableList);

    ListenableFuture ATu(FbUserSession fbUserSession, C34337GIt c34337GIt, ImmutableList immutableList);

    LiveData AU9(FbUserSession fbUserSession, UserKey userKey);
}
