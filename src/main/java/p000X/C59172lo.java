package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.utils.CircularEventLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

/* renamed from: X.2lo */
/* loaded from: classes2.dex */
public final class C59172lo implements InterfaceC876346d {
    public static final Object A01 = new Object();
    public static volatile CircularEventLog A02;
    public final InterfaceC90164Io A00 = C1CO.A08();

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        CircularEventLog circularEventLog;
        String str;
        C24750yX.A0G(file, 1);
        synchronized (A01) {
            circularEventLog = A02;
        }
        if (circularEventLog == null) {
            str = "Liger event log is null";
        } else if (circularEventLog.mInitialized) {
            String[] logLines = circularEventLog.getLogLines();
            C24750yX.A0F(logLines);
            if (logLines.length == 0) {
                str = "Liger event log has no entries";
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(fileOutputStream));
                    try {
                        C09U c09u = new C09U(logLines);
                        while (c09u.hasNext()) {
                            printWriter.println((String) c09u.next());
                        }
                        printWriter.close();
                        fileOutputStream.close();
                        return LVP.A00;
                    } finally {
                    }
                } finally {
                }
            }
        } else {
            str = "Liger event log not initialized";
        }
        return new LVO(str);
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "fb_liger_reporting";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return !C18N.A1X(this.A00, 36310581233713787L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "NetworkEventLog";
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
