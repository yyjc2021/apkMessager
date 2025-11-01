package p000X;

/* renamed from: X.18c */
/* loaded from: classes2.dex */
public final class C271818c implements InterfaceC76683fm {
    public final int A00;
    public volatile Object A01;

    public C271818c(int i) {
        this.A00 = i;
    }

    public static C271818c A00(int i) {
        return new C271818c(i);
    }

    @Override // p000X.InterfaceC76683fm
    public boolean BaP() {
        return true;
    }

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public Object get() {
        if (this.A01 == null) {
            synchronized (this) {
                if (this.A01 == null) {
                    this.A01 = C272118f.A01(this.A00);
                }
            }
        }
        return this.A01;
    }

    @Override // p000X.InterfaceC76683fm
    public boolean isInitialized() {
        return this.A01 != null;
    }
}
