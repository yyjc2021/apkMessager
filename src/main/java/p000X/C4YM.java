package p000X;

/* renamed from: X.4YM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4YM extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public C4YM(AbstractC89014Dc abstractC89014Dc, String str, Throwable th) {
        C24750yX.A0G(str, 2);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('[');
        sbA0k.append(abstractC89014Dc.A09());
        super(C18P.A0n("] ", str, sbA0k));
        initCause(th);
        setStackTrace(new StackTraceElement[0]);
    }
}
