package p000X;

import android.os.StrictMode;
import java.util.UUID;

/* renamed from: X.2do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC55432do {
    public static final UUID A00() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            UUID uuidRandomUUID = UUID.randomUUID();
            if (uuidRandomUUID != null) {
                return uuidRandomUUID;
            }
            C24750yX.A08();
            throw C0RU.createAndThrow();
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }
}
