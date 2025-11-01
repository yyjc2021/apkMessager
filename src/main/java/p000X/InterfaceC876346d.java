package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;

/* renamed from: X.46d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC876346d {
    MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file);

    String getFilename();

    boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED();

    String getTag();

    boolean isMemoryIntensive();

    boolean isUserIdentifiable();

    void prepareDataForWriting(FbUserSession fbUserSession);
}
