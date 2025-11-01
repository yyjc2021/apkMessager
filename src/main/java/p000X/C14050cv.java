package p000X;

import java.security.SecureRandom;
import java.util.UUID;

/* renamed from: X.0cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14050cv {
    public static String A00;

    public static final synchronized String A00() {
        String string;
        string = A00;
        if (string == null) {
            SecureRandom secureRandom = new SecureRandom();
            string = new UUID(secureRandom.nextLong() ^ System.currentTimeMillis(), secureRandom.nextLong()).toString();
            A00 = string;
        }
        if (string == null) {
            C24750yX.A0O("_processUuid");
            throw C0RU.createAndThrow();
        }
        return string;
    }
}
