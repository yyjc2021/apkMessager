package p000X;

/* renamed from: X.2Id */
/* loaded from: classes2.dex */
public final class C49992Id implements AnonymousClass488 {
    @Override // p000X.AnonymousClass488
    public float AVu(C2I1 c2i1) {
        C24750yX.A0G(c2i1, 0);
        C42051so c42051so = c2i1.A03;
        if (c42051so == null || (c42051so.A0H & 2097152) == 0) {
            return 0.0f;
        }
        return c42051so.A01;
    }

    @Override // p000X.AnonymousClass488
    public float AVv(Object obj) {
        return C18P.A0I(this, obj).getRotation();
    }

    @Override // p000X.AnonymousClass488
    public void Crq(Object obj) {
        C18P.A0I(this, obj).setRotation(0.0f);
    }

    @Override // p000X.AnonymousClass488
    public void Cvl(Object obj, float f) {
        C18P.A0I(this, obj).setRotation(f);
    }

    @Override // p000X.AnonymousClass488
    public String getName() {
        return "rotation";
    }
}
