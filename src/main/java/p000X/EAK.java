package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes6.dex */
public interface EAK {
    C2AH Ajp(FbUserSession fbUserSession, ThreadKey threadKey, String str);

    Integer AsB();

    ListenableFuture B0c(FbUserSession fbUserSession, String str, boolean z);
}
