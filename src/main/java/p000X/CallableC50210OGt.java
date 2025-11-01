package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.concurrent.Callable;

/* renamed from: X.OGt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class CallableC50210OGt implements Callable {
    public O63 A00;

    @Override // java.util.concurrent.Callable
    public final Object call() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        O63 o63 = this.A00;
        URL url = o63.A01;
        String.valueOf(String.valueOf(url));
        try {
            C0FV c0fvA00 = C0F9.A00(url.openConnection(), -1639484572);
            try {
                MEp mEp = new MEp(c0fvA00);
                try {
                    o63.A02 = c0fvA00;
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(mEp);
                    if (bitmapDecodeStream != null) {
                        C18P.A1L("FirebaseMessaging", url);
                        mEp.close();
                        c0fvA00.close();
                        return bitmapDecodeStream;
                    }
                    String strValueOf = String.valueOf(url);
                    String strA0n = C18P.A0n("Failed to decode image: ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 24));
                    Log.w("FirebaseMessaging", strA0n);
                    throw AnonymousClass001.A0H(strA0n);
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            String strValueOf2 = String.valueOf(url);
            Log.w("FirebaseMessaging", C18P.A0n("Failed to download image: ", strValueOf2, AnonymousClass001.A0l(C18O.A04(strValueOf2) + 26)));
            throw e;
        }
    }
}
