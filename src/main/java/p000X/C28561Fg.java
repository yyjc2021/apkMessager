package p000X;

/* renamed from: X.1Fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28561Fg {
    public static final C28561Fg A02;
    public static final C28561Fg A03;
    public final Throwable A00;
    public final boolean A01;

    static {
        if (AbstractC62992t9.GENERATE_CANCELLATION_CAUSES) {
            return;
        }
        A02 = new C28561Fg(false, null);
        A03 = new C28561Fg(true, null);
    }

    public C28561Fg(boolean wasInterrupted, Throwable cause) {
        this.A01 = wasInterrupted;
        this.A00 = cause;
    }
}
