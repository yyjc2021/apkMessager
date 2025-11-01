package p000X;

/* renamed from: X.5QC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5QC {
    public static int A00 = 257;
    public static final C5QD A01 = new C5QD();

    public static final synchronized int A00() {
        int i;
        synchronized (A01) {
            i = A00;
        }
        return i;
    }
}
