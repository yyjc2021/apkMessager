package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* loaded from: classes7.dex */
public interface HQM {
    void ANX(FbUserSession fbUserSession, List list);

    ListenableFuture BLz(FbUserSession fbUserSession, ThreadKey threadKey);

    void BiH(FbUserSession fbUserSession, ThreadKey threadKey);
}
