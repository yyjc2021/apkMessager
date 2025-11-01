package p000X;

/* renamed from: X.7f6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C160207f6 extends RuntimeException {
    public final CK1 callbackName;
    public final Throwable cause;

    public C160207f6(CK1 ck1, Throwable th) {
        super(th);
        this.callbackName = ck1;
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
