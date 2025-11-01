package p000X;

import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.7dK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159247dK implements InterfaceC162827jS {
    public L9S A00;
    public String A01;

    @Override // p000X.InterfaceC162827jS
    public /* bridge */ /* synthetic */ Object BQp(InputStream inputStream, Integer num, long j) throws IOException {
        try {
            File fileA08 = this.A00.A08(C0RG.A00, "act_temp_media", this.A01);
            if (inputStream != null && fileA08 != null) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileA08);
                    try {
                        AbstractC112445Ot.A00(inputStream, fileOutputStream);
                        fileOutputStream.close();
                        Uri uriFromFile = Uri.fromFile(fileA08);
                        C24750yX.A0C(uriFromFile);
                        inputStream.close();
                        return uriFromFile;
                    } finally {
                    }
                } catch (IOException unused) {
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            Uri uri = Uri.EMPTY;
            C24750yX.A0D(uri);
            return uri;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(inputStream, th);
                throw th2;
            }
        }
    }
}
