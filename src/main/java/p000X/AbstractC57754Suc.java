package p000X;

import android.os.Looper;

/* renamed from: X.Suc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57754Suc {
    public static final long A00;

    static {
        long id;
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        A00 = id;
    }
}
