package p000X;

/* renamed from: X.8DX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DX {
    public final C8DN A00;
    public final C8DN A02;
    public final Object A01 = new Object();
    public volatile boolean A03 = false;

    public C8DX(C8DN c8dn, int i) {
        this.A00 = c8dn;
        this.A02 = C8DM.A01(i);
    }

    public void A00() {
        Object obj = this.A01;
        synchronized (obj) {
            this.A03 = false;
            obj.notifyAll();
        }
        this.A00.A0A();
        this.A02.A0A();
    }
}
