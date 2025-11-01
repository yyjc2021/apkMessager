package p000X;

/* renamed from: X.Rc5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55185Rc5 extends RuntimeException {
    public C55185Rc5() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final Pd6 A00() {
        return new Pd6(getMessage());
    }
}
