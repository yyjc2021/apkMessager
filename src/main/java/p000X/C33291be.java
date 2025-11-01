package p000X;

/* renamed from: X.1be */
/* loaded from: classes2.dex */
public final class C33291be {
    public Object A00;
    public Object A01;

    public final C33331bj A00() {
        Object obj = this.A01;
        if (obj == null) {
            throw AnonymousClass001.A0P("Light theme mapping cannot be null.");
        }
        Object obj2 = this.A00;
        if (obj2 != null) {
            return new C33331bj(obj, obj2);
        }
        throw AnonymousClass001.A0P("Dark theme mapping cannot be null.");
    }
}
