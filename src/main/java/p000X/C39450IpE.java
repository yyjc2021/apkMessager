package p000X;

/* renamed from: X.IpE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39450IpE extends JSK {
    public JZP A00;
    public InterfaceC60216UDy A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39450IpE) {
                C39450IpE c39450IpE = (C39450IpE) obj;
                if (!C24750yX.areEqual(this.A00, c39450IpE.A00) || !C24750yX.areEqual(this.A01, c39450IpE.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiHomeFullSectionHeroItem(sectionMetadata=");
        sbA0k.append(this.A00);
        sbA0k.append(", personas=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
