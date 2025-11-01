package p000X;

/* renamed from: X.SYp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56850SYp extends Exception {
    public final SUR exceptionType;
    public final Throwable failureReason;
    public final SUi vestaServiceErrorCode;

    public C56850SYp(SUi sUi, SUR sur, Throwable th) {
        this.exceptionType = sur;
        this.failureReason = th;
        this.vestaServiceErrorCode = sUi;
    }
}
