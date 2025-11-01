package p000X;

/* renamed from: X.0RU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0RU extends RuntimeException {
    public C0RU() {
        super("Redex: Unreachable code. This should never get triggered.");
    }

    public static C0RU createAndThrow() {
        throw new C0RU();
    }
}
