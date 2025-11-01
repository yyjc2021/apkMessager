package p000X;

import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O63 implements Closeable {
    public AnonymousClass416 A00;
    public URL A01;
    public volatile InputStream A02;

    public static O63 A00(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            URL url = new URL(str);
            O63 o63 = new O63();
            o63.A01 = url;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return o63;
        } catch (MalformedURLException unused) {
            String strValueOf = String.valueOf(str);
            Log.w("FirebaseMessaging", AbstractC44812L6r.A10(strValueOf.length(), "Not downloading image, bad URL: ", strValueOf));
            return null;
        }
    }

    public final void A01(Executor executor) {
        CallableC50210OGt callableC50210OGt = new CallableC50210OGt();
        callableC50210OGt.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1ZW.A03(executor, "Executor must not be null");
        AnonymousClass416 anonymousClass416 = new AnonymousClass416();
        executor.execute(new RunnableC50089OCb(anonymousClass416, callableC50210OGt));
        this.A00 = anonymousClass416;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.A02;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                try {
                    NB9.A00.logp(Level.WARNING, "com.google.common.io.Closeables", "close", C18M.A00(135), (Throwable) e);
                } catch (IOException e2) {
                    throw AnonymousClass001.A0J(e2);
                }
            }
        }
    }
}
