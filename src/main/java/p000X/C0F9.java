package p000X;

import com.facebook.profilo.provider.constants.ExternalProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLConnection;

/* renamed from: X.0F9, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0F9 {
    public static void A02(URLConnection uRLConnection, int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        int iA01 = externalProvider.A00().A01(6, 21, i, 0, 0L);
        try {
            uRLConnection.connect();
        } finally {
            externalProvider.A00().A01(6, 22, i, iA01, 0L);
        }
    }

    public static C0FV A00(URLConnection uRLConnection, int i) throws IOException {
        InputStream inputStream = uRLConnection.getInputStream();
        C0FV c0fv = new C0FV();
        c0fv.A01 = inputStream;
        c0fv.A00 = i;
        return c0fv;
    }

    public static C0FB A01(URLConnection uRLConnection, int i) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        C0FB c0fb = new C0FB();
        c0fb.A01 = outputStream;
        c0fb.A00 = i;
        return c0fb;
    }
}
