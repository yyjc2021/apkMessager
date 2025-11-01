package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.4FW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4FW {
    public static final Logger A00 = Logger.getLogger(C4FW.class.getName());

    public static void A00(InputStream inputStream) throws IOException {
        try {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    A00.log(Level.WARNING, C18M.A00(135), (Throwable) e);
                }
            }
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }
}
