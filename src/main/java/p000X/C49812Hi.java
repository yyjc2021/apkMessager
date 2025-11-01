package p000X;

/* renamed from: X.2Hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49812Hi {
    public final C2Hc A00;
    public final AbstractC89014Dc A01;
    public final boolean A02;
    public final boolean A03;

    public C49812Hi(C2Hc c2Hc, AbstractC89014Dc abstractC89014Dc, boolean z, boolean z2) {
        C24750yX.A0G(abstractC89014Dc, 1);
        this.A01 = abstractC89014Dc;
        this.A00 = c2Hc;
        this.A03 = z;
        this.A02 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C49812Hi) {
                C49812Hi c49812Hi = (C49812Hi) obj;
                if (!C24750yX.areEqual(this.A01, c49812Hi.A01) || !C24750yX.areEqual(this.A00, c49812Hi.A00) || this.A03 != c49812Hi.A03 || this.A02 != c49812Hi.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, C18N.A06(this.A01)), this.A03) + AbstractC56782gY.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Model(renderUnit=");
        sbA0k.append(this.A01);
        sbA0k.append(", viewAttributes=");
        sbA0k.append(this.A00);
        sbA0k.append(", isRootHost=");
        sbA0k.append(this.A03);
        sbA0k.append(", cloneStateListAnimators=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
