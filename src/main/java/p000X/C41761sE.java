package p000X;

/* renamed from: X.1sE */
/* loaded from: classes2.dex */
public final class C41761sE {
    public final C20G A00;
    public final AnonymousClass050 A01;
    public final boolean A02;

    public C41761sE(C20G c20g, AnonymousClass050 anonymousClass050, boolean z) {
        C24750yX.A0G(anonymousClass050, 1);
        this.A01 = anonymousClass050;
        this.A02 = z;
        this.A00 = c20g;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41761sE) {
                C41761sE c41761sE = (C41761sE) obj;
                if (!C24750yX.areEqual(this.A01, c41761sE.A01) || this.A02 != c41761sE.A02 || !C24750yX.areEqual(this.A00, c41761sE.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(C18N.A06(this.A01), this.A02) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LithoConfiguration(componentsConfig=");
        sbA0k.append(this.A01);
        sbA0k.append(", areTransitionsEnabled=");
        sbA0k.append(this.A02);
        sbA0k.append(", renderUnitIdGenerator=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
