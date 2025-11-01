package p000X;

/* renamed from: X.IpH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39453IpH extends JSK {
    public String A00;
    public String A01;
    public InterfaceC60216UDy A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39453IpH) {
                C39453IpH c39453IpH = (C39453IpH) obj;
                if (!C24750yX.areEqual(this.A00, c39453IpH.A00) || !C24750yX.areEqual(this.A01, c39453IpH.A01) || !C24750yX.areEqual(this.A02, c39453IpH.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiHomeSectionHScrollItem(listId=");
        sbA0k.append(this.A00);
        sbA0k.append(", sectionId=");
        sbA0k.append(this.A01);
        sbA0k.append(", personas=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
