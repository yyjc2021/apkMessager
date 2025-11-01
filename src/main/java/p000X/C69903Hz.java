package p000X;

/* renamed from: X.3Hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C69903Hz {
    public final C60962pa A00;
    public final Exception A01;
    public final boolean A02;

    public C69903Hz(C60962pa c60962pa, Exception exc, boolean z) {
        this.A02 = z;
        this.A00 = c60962pa;
        this.A01 = exc;
        if (!z && c60962pa == null) {
            throw AnonymousClass001.A0P("Must provide a query result if action failed");
        }
    }
}
