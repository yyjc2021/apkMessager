package p000X;

/* loaded from: classes10.dex */
public abstract class QCV {
    public static final boolean A00;

    static {
        boolean z;
        try {
            Class.forName("java.lang.ClassValue");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        A00 = z;
    }
}
