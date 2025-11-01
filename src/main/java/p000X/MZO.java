package p000X;

import java.util.Set;

/* loaded from: classes9.dex */
public final class MZO {
    public String A00;
    public Set A01;
    public Set A02;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MZO)) {
            return false;
        }
        MZO mzo = (MZO) obj;
        if (C24750yX.areEqual(this.A00, mzo.A00) && C24750yX.areEqual(this.A01, mzo.A01)) {
            return C24750yX.areEqual(this.A02, mzo.A02);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        return AbstractC18280lx.A0n(AbstractC10760Rg.A15("\n            |FtsTableInfo {\n            |   name = '", this.A00, "',\n            |   columns = {", AbstractC47003MZz.A00(AbstractC12100Xa.A0l(this.A01)), "\n            |   options = {", AbstractC47003MZz.A00(AbstractC12100Xa.A0l(this.A02)), "\n            |}\n        "));
    }
}
