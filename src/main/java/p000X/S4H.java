package p000X;

/* loaded from: classes11.dex */
public final class S4H extends AbstractC58658TaV {
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof S4H) {
                AbstractC58658TaV abstractC58658TaV = (AbstractC58658TaV) obj;
                if (!C24750yX.areEqual(this.A03, abstractC58658TaV.A03) || !C24750yX.areEqual(this.A02, abstractC58658TaV.A02) || !C24750yX.areEqual(this.A00, abstractC58658TaV.A00) || !C24750yX.areEqual(this.A01, abstractC58658TaV.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A02, C18N.A06(this.A03))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RoundedCornerShape(topStart = ");
        sbA0k.append(this.A03);
        sbA0k.append(", topEnd = ");
        sbA0k.append(this.A02);
        sbA0k.append(", bottomEnd = ");
        sbA0k.append(this.A00);
        sbA0k.append(", bottomStart = ");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
