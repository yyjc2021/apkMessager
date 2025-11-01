package p000X;

import android.util.Log;

/* renamed from: X.2D0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2D0 {
    public final InterfaceC90704Lc A00;

    public C2D0(final C48622Ce c48622Ce) {
        this.A00 = new InterfaceC90704Lc() { // from class: X.2D1
            @Override // p000X.InterfaceC90704Lc
            public void Cqq(C54202bK c54202bK, Throwable th) {
                Object objA00 = c54202bK.A00();
                AbstractC17300kB.A0B("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(c54202bK)), objA00 != null ? objA00.getClass().getName() : "<value is null>", th == null ? "" : Log.getStackTraceString(th));
            }
        };
    }
}
