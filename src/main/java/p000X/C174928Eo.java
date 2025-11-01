package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.hybridlogsink.HybridLogSink;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.8Eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174928Eo implements InterfaceC876346d {
    public HybridLogSink A00;

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        file.getCanonicalPath();
        HybridLogSink hybridLogSink = this.A00;
        if (hybridLogSink == null) {
            hybridLogSink = new HybridLogSink();
            this.A00 = hybridLogSink;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        file.getCanonicalPath();
        try {
            hybridLogSink.getLogMessages();
            for (String str : hybridLogSink.getLogMessages()) {
                C24750yX.A0F(str);
                byte[] bytes = str.getBytes(AnonymousClass062.A05);
                C24750yX.A0C(bytes);
                fileOutputStream.write(bytes);
            }
            fileOutputStream.close();
            file.getCanonicalPath();
            file.getCanonicalPath();
            return LVP.A00;
        } catch (Throwable th) {
            fileOutputStream.close();
            file.getCanonicalPath();
            throw th;
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "ar_effect_script_log.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "AREngineDebugLogging";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
