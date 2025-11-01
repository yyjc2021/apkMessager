package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "Use BugReportExtraFileProvider instead which provides better concurrency, telemetry and error handling.", replaceWith = @ReplaceWith(expression = "BugReportExtraFileProvider", imports = {}))
/* loaded from: classes9.dex */
public interface OXZ {
    Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession);

    String getName();

    boolean shouldSendAsync();
}
