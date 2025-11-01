package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Map;

/* renamed from: X.7bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158447bs implements OXZ {
    public C7Sx A00;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0077 A[EXC_TOP_SPLITTER, PHI: r2 r7
      0x0077: PHI (r2v3 'th' java.lang.Throwable) = (r2v5 'th' java.lang.Throwable), (r2v9 'th' java.lang.Throwable) binds: [B:36:0x0075, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r7v1 java.io.FileOutputStream) = (r7v2 java.io.FileOutputStream), (r7v4 java.io.FileOutputStream) binds: [B:36:0x0075, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // p000X.OXZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) throws Throwable {
        PrintWriter printWriter;
        FileOutputStream fileOutputStream;
        Throwable th;
        String str;
        Uri uriFromFile;
        C24750yX.A0G(file, 0);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        C7Sx c7Sx = this.A00;
        FileOutputStream fileOutputStream2 = null;
        try {
            str = c7Sx.A01;
            File fileA0F = AnonymousClass001.A0F(file, str);
            uriFromFile = Uri.fromFile(fileA0F);
            fileOutputStream = new FileOutputStream(fileA0F);
            try {
                printWriter = new PrintWriter(new OutputStreamWriter(fileOutputStream));
            } catch (IOException e) {
                e = e;
                printWriter = null;
            } catch (Throwable th2) {
                th = th2;
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (IOException e2) {
                    C18960nH.A0N("FileAttachmentEntry", "Exception closing stream %s", c7Sx.A01, e2);
                    throw th;
                }
            }
        } catch (IOException e3) {
            e = e3;
            printWriter = null;
        }
        try {
            String str2 = c7Sx.A00;
            if (str2 != null && str2.length() != 0) {
                printWriter.print(str2);
            }
            printWriter.close();
            try {
                fileOutputStream.close();
            } catch (IOException e4) {
                C18960nH.A0N("FileAttachmentEntry", "Exception closing stream %s", str, e4);
            }
            if (uriFromFile != null) {
                builderA0O.put(c7Sx.A01, uriFromFile.toString());
            }
            return builderA0O.build();
        } catch (IOException e5) {
            e = e5;
            fileOutputStream2 = fileOutputStream;
            try {
                C18960nH.A0N("FileAttachmentEntry", "Exception saving trace %s", c7Sx.A01, e);
                throw e;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = fileOutputStream2;
                if (printWriter != null) {
                    printWriter.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            printWriter.close();
            if (fileOutputStream != null) {
            }
            throw th;
        }
    }

    @Override // p000X.OXZ
    public String getName() {
        return this.A00.A01;
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        return false;
    }
}
