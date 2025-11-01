package p000X;

/* renamed from: X.2QM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2QM {
    public Object A00;
    public final Object A01;

    public C2QM(Object obj, Object obj2) {
        this.A01 = obj;
        this.A00 = obj2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Diff{previous=");
        sbA0k.append(this.A01);
        sbA0k.append(", next=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }
}
