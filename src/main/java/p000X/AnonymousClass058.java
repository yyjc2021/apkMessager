package p000X;

/* renamed from: X.058, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass058 {
    public final int A00;
    public static final AnonymousClass058 A02 = new AnonymousClass058(0);
    public static final AnonymousClass058 A01 = new AnonymousClass058(64);

    public AnonymousClass058(int i) {
        if (((i - 1) & i) != 0) {
            throw AbstractC10760Rg.A05("Only one flag must be set for a listener, ", " passed", i);
        }
        this.A00 = i;
    }
}
