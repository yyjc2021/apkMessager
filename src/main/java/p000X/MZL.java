package p000X;

import java.util.Set;

/* loaded from: classes9.dex */
public final class MZL {
    public Object A00;
    public Set A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZL) {
                MZL mzl = (MZL) obj;
                if (!C24750yX.areEqual(this.A00, mzl.A00) || !C24750yX.areEqual(this.A01, mzl.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass001.A00(this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ValueEntry(value=");
        sbA0k.append(this.A00);
        sbA0k.append(", variableLog=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
