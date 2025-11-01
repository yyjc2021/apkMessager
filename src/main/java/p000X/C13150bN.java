package p000X;

/* renamed from: X.0bN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13150bN {
    public static final C13150bN A03 = new C13150bN();
    public Class A00;
    public Class A01;
    public Class A02;

    public Class[] A00() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3 = this.A01;
        if (cls3 == null) {
            try {
                cls3 = Class.forName("android.view.View$PerformClick");
            } catch (Throwable unused) {
                cls3 = null;
            }
            this.A01 = cls3;
        }
        Class<?> cls4 = this.A02;
        if (cls4 == null) {
            try {
                cls4 = Class.forName("android.view.View$PerformLongClick");
            } catch (Throwable unused2) {
                cls4 = null;
            }
            this.A02 = cls4;
        }
        try {
            cls = Class.forName("android.view.View$CheckForLongPress");
        } catch (Throwable unused3) {
            cls = null;
        }
        try {
            cls2 = Class.forName("android.view.View$CheckForTap");
        } catch (Throwable unused4) {
            cls2 = null;
        }
        return new Class[]{cls3, cls4, cls, cls2};
    }
}
