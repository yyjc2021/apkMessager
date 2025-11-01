package p000X;

/* renamed from: X.Mzt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48355Mzt {
    public final int A00;
    public final OL4 A01;
    public final Object A02 = AnonymousClass001.A0S();

    public C48355Mzt(int i) {
        this.A00 = i;
        this.A01 = new OL4(this, i);
    }

    public final Object A00(Object obj) {
        V v;
        synchronized (this.A02) {
            v = this.A01.get(obj);
        }
        return v;
    }
}
