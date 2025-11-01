package p000X;

/* renamed from: X.AoH */
/* loaded from: classes6.dex */
public final class C22598AoH implements InterfaceC09210Jk {

    /* renamed from: $t */
    public final int f983$t;
    public final Object A00;

    public C22598AoH(Object obj, int i) {
        this.f983$t = i;
        this.A00 = obj;
    }

    public final boolean equals(Object obj) {
        if (((obj instanceof C22598AoH) && ((C22598AoH) obj).f983$t == (this.f983$t != 0 ? 1 : 0)) && (obj instanceof InterfaceC09210Jk)) {
            return AbstractC22358AkJ.A1b(obj, getFunctionDelegate());
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return new C0L1(0, this.A00, AbstractC140106h3.class, "invalidateDrawerContents", "invalidateDrawerContents()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
