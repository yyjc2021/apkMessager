package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import java.security.SecureRandom;

/* renamed from: X.0jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17160jp {
    public static final int A00() {
        return new SecureRandom().nextInt(Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) + 1;
    }
}
