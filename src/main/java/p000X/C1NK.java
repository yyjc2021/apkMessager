package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1NK, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1NK {
    public static final ThreadLocal A00 = new ThreadLocal();

    public static C30261Mx A00(RequestPriority requestPriority, String str) {
        C30261Mx c30261Mx = (C30261Mx) A00.get();
        if (c30261Mx != null) {
            if (requestPriority != null) {
                c30261Mx.A01 = requestPriority;
            }
            return c30261Mx;
        }
        C30261Mx c30261Mx2 = new C30261Mx();
        if (str == null) {
            Preconditions.checkNotNull(str);
            throw C0RU.createAndThrow();
        }
        c30261Mx2.A01 = requestPriority;
        c30261Mx2.A00 = new AtomicReference(null);
        return c30261Mx2;
    }
}
