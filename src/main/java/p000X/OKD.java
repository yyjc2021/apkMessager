package p000X;

/* loaded from: classes9.dex */
public final class OKD extends RuntimeException {
    public transient InterfaceC09530Lf A00;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.A00.toString();
    }
}
