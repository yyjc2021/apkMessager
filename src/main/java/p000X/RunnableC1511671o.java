package p000X;

/* renamed from: X.71o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC1511671o implements Runnable {
    public static final String __redex_internal_original_name = "TypingIndicatorUpdateRunnable";
    public final boolean A00;
    public final C877146l A01;
    public final String A02;

    public RunnableC1511671o(C877146l c877146l, String str, boolean z) {
        C24750yX.A0G(str, 2);
        this.A01 = c877146l;
        this.A02 = str;
        this.A00 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A0J(this.A02, this.A00).addResultCallback(new C64252vc(this, 5));
    }
}
