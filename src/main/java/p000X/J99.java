package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class J99 {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J99) {
                J99 j99 = (J99) obj;
                if (!C24750yX.areEqual(this.A00, j99.A00) || !C24750yX.areEqual(this.A01, j99.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VariableIdAndKeyPath(variableId=");
        sbA0k.append(this.A00);
        sbA0k.append(", baseKeypath=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
