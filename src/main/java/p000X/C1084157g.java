package p000X;

/* renamed from: X.57g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084157g {
    public final C38981mM A00;
    public final C1084157g A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1084157g(C38981mM c38981mM, C1084157g c1084157g, Object obj, boolean z, boolean z2, boolean z3) {
        C38981mM c38981mM2;
        this.A02 = obj;
        this.A01 = c1084157g;
        if (c38981mM != null) {
            c38981mM2 = c38981mM.A02() ? null : c38981mM;
        }
        this.A00 = c38981mM2;
        if (z) {
            if (c38981mM2 == null) {
                throw AnonymousClass001.A0L("Cannot pass true for 'explName' if name is null/empty");
            }
            if (!(!c38981mM._simpleName.isEmpty())) {
                z = false;
            }
        }
        this.A04 = z;
        this.A05 = z2;
        this.A03 = z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        if (r1 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r0 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return A05(null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1084157g A00() {
        C1084157g c1084157g = this.A01;
        if (c1084157g == null) {
            return this;
        }
        C1084157g c1084157gA00 = c1084157g.A00();
        C38981mM c38981mM = this.A00;
        C38981mM c38981mM2 = c1084157gA00.A00;
        if (c38981mM == null) {
            if (c38981mM2 == null) {
                boolean z = this.A05;
                if (z != c1084157gA00.A05) {
                }
                return A05(c1084157gA00);
            }
            return c1084157gA00;
        }
    }

    public C1084157g A01() {
        C1084157g c1084157gA01;
        boolean z = this.A03;
        C1084157g c1084157g = this.A01;
        if (!z) {
            return (c1084157g == null || (c1084157gA01 = c1084157g.A01()) == c1084157g) ? this : A05(c1084157gA01);
        }
        if (c1084157g == null) {
            return null;
        }
        return c1084157g.A01();
    }

    public C1084157g A02() {
        if (this.A01 == null) {
            return this;
        }
        return new C1084157g(this.A00, null, this.A02, this.A04, this.A05, this.A03);
    }

    public C1084157g A03() {
        C1084157g c1084157g = this.A01;
        C1084157g c1084157gA03 = c1084157g == null ? null : c1084157g.A03();
        return this.A05 ? c1084157gA03 == c1084157g ? this : A05(c1084157gA03) : c1084157gA03;
    }

    public C1084157g A04(C1084157g c1084157g) {
        C1084157g c1084157g2 = this.A01;
        if (c1084157g2 != null) {
            c1084157g = c1084157g2.A04(c1084157g);
        }
        return A05(c1084157g);
    }

    public C1084157g A05(C1084157g c1084157g) {
        if (c1084157g == this.A01) {
            return this;
        }
        return new C1084157g(this.A00, c1084157g, this.A02, this.A04, this.A05, this.A03);
    }

    public String toString() {
        String str = String.format("%s[visible=%b,ignore=%b,explicitName=%b]", this.A02.toString(), Boolean.valueOf(this.A05), Boolean.valueOf(this.A03), Boolean.valueOf(this.A04));
        C1084157g c1084157g = this.A01;
        return c1084157g != null ? AbstractC10760Rg.A0k(str, ", ", c1084157g.toString()) : str;
    }
}
