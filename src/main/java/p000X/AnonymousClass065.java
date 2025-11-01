package p000X;

/* renamed from: X.065, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass065 extends C0KE {
    public final Object A00;

    @Override // p000X.C0KE, p000X.InterfaceC09790Ms
    public boolean Cmm(Object obj) {
        boolean zCmm;
        C24750yX.A0G(obj, 0);
        synchronized (this.A00) {
            zCmm = super.Cmm(obj);
        }
        return zCmm;
    }

    @Override // p000X.C0KE, p000X.InterfaceC09790Ms
    public Object A3k() {
        Object objA3k;
        synchronized (this.A00) {
            objA3k = super.A3k();
        }
        return objA3k;
    }

    public AnonymousClass065(int i) {
        super(i);
        this.A00 = new Object();
    }
}
