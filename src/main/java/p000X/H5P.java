package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes7.dex */
public final class H5P implements InterfaceC162827jS {
    public L9S A00;
    public String A01;

    @Override // p000X.InterfaceC162827jS
    public /* bridge */ /* synthetic */ Object BQp(InputStream inputStream, Integer num, long j) throws IOException {
        try {
            File fileA08 = this.A00.A08(C0RG.A00, "ACT_TEMP_MEDIA", this.A01);
            if (fileA08 != null) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileA08);
                    try {
                        AbstractC112445Ot.A00(inputStream, fileOutputStream);
                        fileOutputStream.close();
                        Uri uriFromFile = Uri.fromFile(fileA08);
                        C24750yX.A0C(uriFromFile);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return uriFromFile;
                    } finally {
                    }
                } catch (IOException unused) {
                    CallerContext callerContext = C34401GPp.A09;
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            Uri uri = Uri.EMPTY;
            C24750yX.A0D(uri);
            return uri;
        } finally {
        }
    }
}
