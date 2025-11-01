package p000X;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.1Ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC27591Ad {
    public static void A00(Closeable closeable, boolean z) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                if (!z) {
                    throw e;
                }
                AbstractC19000nL.A04("Closeables", "Failed to close Closeable", e);
            }
        }
    }

    public static void A01(InputStream inputStream) {
        try {
            A00(inputStream, true);
        } catch (IOException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
