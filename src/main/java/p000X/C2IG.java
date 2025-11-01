package p000X;

/* renamed from: X.2IG */
/* loaded from: classes2.dex */
public final class C2IG {
    public final C1GF A00;
    public final AbstractC64162vT A01;

    public C2IG(C1GF c1gf, AbstractC64162vT abstractC64162vT) {
        this.A01 = abstractC64162vT;
        this.A00 = c1gf;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2IG) {
                C2IG c2ig = (C2IG) obj;
                if (!C24750yX.areEqual(this.A01, c2ig.A01) || !C24750yX.areEqual(this.A00, c2ig.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComponentState(value=");
        sbA0k.append(this.A01);
        sbA0k.append(", eventDispatchInfo=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
