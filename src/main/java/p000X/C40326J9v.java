package p000X;

import java.util.List;

/* renamed from: X.J9v */
/* loaded from: classes8.dex */
public final class C40326J9v {
    public String A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40326J9v) {
                C40326J9v c40326J9v = (C40326J9v) obj;
                if (!C24750yX.areEqual(this.A00, c40326J9v.A00) || !C24750yX.areEqual(this.A01, c40326J9v.A01) || !C24750yX.areEqual(this.A02, c40326J9v.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, ((C18P.A05(this.A00) * 31) + AbstractC93734aB.A04(this.A01)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiConversationStarter(category=");
        sbA0k.append(this.A00);
        sbA0k.append(", categoryTitle=");
        sbA0k.append(this.A01);
        sbA0k.append(", suggestions=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
