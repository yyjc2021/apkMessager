package p000X;

/* renamed from: X.IpF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39451IpF extends JSK {
    public JZP A00;
    public InterfaceC60216UDy A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39451IpF) {
                C39451IpF c39451IpF = (C39451IpF) obj;
                if (!C24750yX.areEqual(this.A00, c39451IpF.A00) || !C24750yX.areEqual(this.A01, c39451IpF.A01)) {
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
        sbA0k.append("AiHomeFullSectionItem(sectionMetadata=");
        sbA0k.append(this.A00);
        sbA0k.append(", personas=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
