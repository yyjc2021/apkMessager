package p000X;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* renamed from: X.4mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100604mv {
    public static final void A00(Closeable closeable) {
        if ((closeable instanceof OutputStream) || (closeable instanceof Writer)) {
            C18960nH.A04(C100604mv.class, "Should not swallow exceptions when writing");
        }
        try {
            AbstractC27591Ad.A00(closeable, true);
        } catch (IOException e) {
            C18960nH.A06(C100604mv.class, "IOException should not have been thrown.", e);
        }
    }
}
