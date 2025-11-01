package p000X;

/* renamed from: X.9TU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9TU extends AbstractC52316PkX {
    public String mErrorSeverity;

    public C9TU(Throwable th) {
        super(th.getMessage() != null ? th.getMessage() : "", th, th instanceof AbstractC52316PkX ? ((AbstractC52316PkX) th).mErrorCode : 20000);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C9TU(String str, Throwable th) {
        int i;
        if (th instanceof AbstractC52316PkX) {
            i = ((AbstractC52316PkX) th).mErrorCode;
        } else {
            i = 20000;
        }
        super(str, th, i);
    }
}
