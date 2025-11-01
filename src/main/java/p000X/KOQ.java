package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KOQ implements InterfaceC44187KsV {
    public String A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KOQ) {
                KOQ koq = (KOQ) obj;
                if (!C24750yX.areEqual(this.A00, koq.A00) || !C24750yX.areEqual(this.A01, koq.A01) || !C24750yX.areEqual(this.A02, koq.A02)) {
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
        sbA0k.append("CodeWidgetParams(codeContent=");
        sbA0k.append(this.A00);
        sbA0k.append(", language=");
        sbA0k.append(this.A01);
        sbA0k.append(", snippets=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
