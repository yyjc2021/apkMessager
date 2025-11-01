package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.K3z, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42346K3z implements OXZ {
    public final C273418w A00 = C273518x.A00(49713);

    @Override // p000X.OXZ
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) {
        C24750yX.A0I(file, fbUserSession);
        HashMap mapA0w = AnonymousClass001.A0w();
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        c0m4.get();
        return mapA0w;
    }

    @Override // p000X.OXZ
    public String getName() {
        return "FileLogs";
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        return true;
    }
}
