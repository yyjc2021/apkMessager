package p000X;

/* renamed from: X.1bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33041bD implements C4LU {
    public static final Object A02 = new Object();
    public volatile C4LU A00;
    public volatile Object A01 = A02;

    public C33041bD(C4LU c4lu) {
        this.A00 = c4lu;
    }

    @Override // p000X.C4LU
    public Object get() {
        Object obj;
        Object obj2 = this.A01;
        Object obj3 = A02;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.A01;
            if (obj == obj3) {
                obj = this.A00.get();
                this.A01 = obj;
                this.A00 = null;
            }
        }
        return obj;
    }
}
