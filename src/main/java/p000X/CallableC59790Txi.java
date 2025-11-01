package p000X;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.Callable;

/* renamed from: X.Txi */
/* loaded from: classes11.dex */
public final class CallableC59790Txi implements Callable {
    public final /* synthetic */ C56679SRi A00;

    public CallableC59790Txi(C56679SRi c56679SRi) {
        this.A00 = c56679SRi;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0073 -> B:131:0x009b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x0075 -> B:131:0x009b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x007a -> B:131:0x009b). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object call() throws Throwable {
        FileInputStream fileInputStreamOpenFileInput;
        C56679SRi c56679SRi = this.A00;
        Context context = TVA.A0A(c56679SRi).A00;
        C1ZW.A05("ClientId should be loaded from worker thread");
        FileInputStream fileInputStream = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        try {
            try {
                fileInputStreamOpenFileInput = context.openFileInput("gaClientId");
            } catch (FileNotFoundException unused) {
                fileInputStreamOpenFileInput = null;
                if (fileInputStreamOpenFileInput != null) {
                }
                if (str == null) {
                }
            } catch (IOException e) {
                e = e;
                fileInputStreamOpenFileInput = null;
                c56679SRi.A0K("Error reading client id file, deleting it", e);
                context.deleteFile("gaClientId");
                if (fileInputStreamOpenFileInput != null) {
                }
                if (str == null) {
                }
            } catch (Throwable th) {
                th = th;
                if (fileInputStream != null) {
                }
                throw th;
            }
            try {
                byte[] bArr = new byte[36];
                int i = fileInputStreamOpenFileInput.read(bArr, 0, 36);
                if (fileInputStreamOpenFileInput.available() > 0) {
                    TVA.A0F(c56679SRi, "clientId file seems corrupted, deleting it.", 5);
                    fileInputStreamOpenFileInput.close();
                    context.deleteFile("gaClientId");
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException e2) {
                        c56679SRi.A0K("Failed to close client id reading stream", e2);
                    }
                } else if (i < 14) {
                    TVA.A0F(c56679SRi, "clientId file is empty, deleting it.", 5);
                    fileInputStreamOpenFileInput.close();
                    context.deleteFile("gaClientId");
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException e3) {
                        c56679SRi.A0K("Failed to close client id reading stream", e3);
                    }
                } else {
                    fileInputStreamOpenFileInput.close();
                    String str2 = new String(bArr, 0, i);
                    c56679SRi.A0H("Read client id from disk", str2);
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException e4) {
                        c56679SRi.A0K("Failed to close client id reading stream", e4);
                    }
                    str = str2;
                }
            } catch (FileNotFoundException unused2) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException e5) {
                        c56679SRi.A0K("Failed to close client id reading stream", e5);
                    }
                }
                if (str == null) {
                }
            } catch (IOException e6) {
                e = e6;
                c56679SRi.A0K("Error reading client id file, deleting it", e);
                context.deleteFile("gaClientId");
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException e7) {
                        c56679SRi.A0K("Failed to close client id reading stream", e7);
                    }
                }
                if (str == null) {
                }
            }
            return str == null ? C56679SRi.A00(c56679SRi) : str;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = fileInputStreamOpenFileInput;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (IOException e8) {
                    c56679SRi.A0K("Failed to close client id reading stream", e8);
                    throw th;
                }
            }
            throw th;
        }
    }
}
