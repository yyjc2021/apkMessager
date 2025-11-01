package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.filelogging.gen.LogFile;
import com.facebook.rsys.filelogging.gen.LogFileData;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

/* loaded from: classes5.dex */
public final class A90 implements InterfaceC876346d {
    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        String str;
        C24750yX.A0I(fbUserSession, file);
        if (C18N.A1X(C1CO.A08(), 36315503265916754L)) {
            LogFile logFileAws = ((C125145uo) C272118f.A01(66729)).A00().Aws();
            if (logFileAws == null) {
                str = "No rsys log file available";
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(fileOutputStream));
                    try {
                        LogFileData logFileDataCreateFileData = logFileAws.createFileData();
                        C24750yX.A0C(logFileDataCreateFileData);
                        while (logFileDataCreateFileData.isStreamValid) {
                            printWriter.println(logFileDataCreateFileData.line);
                            logFileDataCreateFileData = logFileAws.createFileData();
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
            str = "Rsys log attachments are not enabled";
        }
        return new LVO(str);
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "rsys_1.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "RsysBugReportLogger";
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
