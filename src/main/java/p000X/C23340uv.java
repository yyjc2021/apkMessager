package p000X;

import android.net.Uri;
import com.facebook.acra.util.HttpConnectionProvider;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* renamed from: X.0uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23340uv {
    public static int A05;
    public long A00 = 0;
    public Map A01;
    public final Uri A02;
    public final HttpConnectionProvider A03;
    public final boolean A04;

    public static void A00(OutputStream outputStream, String str, String str2, String str3) throws IOException {
        outputStream.write(String.format("--%s\r\nContent-Disposition: %s\"%s\"\r\nContent-Type: application/binary\r\nContent-Transfer-Encoding: binary\r\n\r\n", str3, "form-data; name=", str).getBytes());
        outputStream.write(str2.getBytes("UTF-8"));
        outputStream.write("\r\n".getBytes());
    }

    public C23340uv(Uri uri, HttpConnectionProvider httpConnectionProvider, boolean z) {
        this.A02 = uri;
        this.A03 = httpConnectionProvider;
        this.A04 = z;
    }
}
