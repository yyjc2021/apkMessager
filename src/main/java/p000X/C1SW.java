package p000X;

/* renamed from: X.1SW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1SW {
    public long A00 = System.currentTimeMillis();
    public Object A01;

    public C1SW(Object obj) {
        this.A01 = obj;
    }

    public Object A00() {
        if (System.currentTimeMillis() - this.A00 < 10000) {
            return this.A01;
        }
        return null;
    }
}
