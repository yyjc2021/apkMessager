package p000X;

import android.os.DeadObjectException;
import android.os.TransactionTooLargeException;

/* renamed from: X.Mde, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47174Mde {
    public static void A00(RuntimeException runtimeException) {
        if (!(runtimeException.getCause() instanceof DeadObjectException) && !(runtimeException.getCause() instanceof TransactionTooLargeException)) {
            throw runtimeException;
        }
    }
}
