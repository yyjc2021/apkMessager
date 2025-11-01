package p000X;

/* renamed from: X.0jJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16900jJ extends Exception {
    public boolean mFillInStackTrace = true;

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        if (this.mFillInStackTrace) {
            super.fillInStackTrace();
        }
        return this;
    }
}
