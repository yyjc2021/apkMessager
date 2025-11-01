package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.MlJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47614MlJ {
    public static final Map A00;
    public static final Map A01;
    public static final Map A02;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A00 = mapA0w;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        A01 = mapA0w2;
        Integer numA0r = AbstractC22354AkF.A0r();
        mapA0w.put(numA0r, "Too many sessions are running for current app, existing sessions must be resolved first.");
        mapA0w.put(-2, "A requested module is not available (to this user/device, for the installed apk).");
        mapA0w.put(-3, "Request is otherwise invalid.");
        mapA0w.put(-4, "Requested session is not found.");
        mapA0w.put(-5, "Split Install API is not available.");
        mapA0w.put(-6, "Network error: unable to obtain split details.");
        mapA0w.put(-7, "Download not permitted under current device circumstances (e.g. in background).");
        mapA0w.put(-8, "Requested session contains modules from an existing active session and also new modules.");
        mapA0w.put(-9, "Service handling split install has died.");
        mapA0w.put(-10, "Install failed due to insufficient storage.");
        mapA0w.put(-11, "Signature verification error when invoking SplitCompat.");
        mapA0w.put(-12, "Error in SplitCompat emulation.");
        mapA0w.put(-13, "Error in copying files for SplitCompat.");
        mapA0w.put(-14, "The Play Store app is either not installed or not the official version.");
        mapA0w.put(-15, "The app is not owned by any user on this device. An app is \"owned\" if it has been acquired from Play.");
        mapA0w.put(-16, "The download is too large to start over the current connection.");
        mapA0w.put(-100, "Unknown error processing split install.");
        mapA0w2.put(numA0r, "ACTIVE_SESSIONS_LIMIT_EXCEEDED");
        mapA0w2.put(-2, "MODULE_UNAVAILABLE");
        mapA0w2.put(-3, "INVALID_REQUEST");
        mapA0w2.put(-4, "DOWNLOAD_NOT_FOUND");
        mapA0w2.put(-5, "API_NOT_AVAILABLE");
        mapA0w2.put(-6, "NETWORK_ERROR");
        mapA0w2.put(-7, "ACCESS_DENIED");
        mapA0w2.put(-8, "INCOMPATIBLE_WITH_EXISTING_SESSION");
        mapA0w2.put(-9, "SERVICE_DIED");
        mapA0w2.put(-10, "INSUFFICIENT_STORAGE");
        mapA0w2.put(-11, "SPLITCOMPAT_VERIFICATION_ERROR");
        mapA0w2.put(-12, "SPLITCOMPAT_EMULATION_ERROR");
        mapA0w2.put(-13, "SPLITCOMPAT_COPY_ERROR");
        mapA0w2.put(-14, "PLAY_STORE_NOT_FOUND");
        mapA0w2.put(-15, "APP_NOT_OWNED");
        mapA0w2.put(-16, "DOWNLOAD_TOO_LARGE");
        mapA0w2.put(-100, "INTERNAL_ERROR");
        A02 = AnonymousClass001.A0w();
        Iterator itA10 = AnonymousClass001.A10(mapA0w2);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            A02.put(entryA13.getValue(), entryA13.getKey());
        }
    }
}
