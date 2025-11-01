package p000X;

/* renamed from: X.HfF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36905HfF {
    public final C36815Hdj A00;
    public final C36916HfQ A01;

    public C36905HfF(C36815Hdj c36815Hdj, C36916HfQ c36916HfQ) {
        this.A01 = c36916HfQ;
        this.A00 = c36815Hdj;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36905HfF) {
                C36905HfF c36905HfF = (C36905HfF) obj;
                if (!C24750yX.areEqual(this.A01, c36905HfF.A01) || !C24750yX.areEqual(this.A00, c36905HfF.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A00(this.A01) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksTreeUpdateOperation(treeModification=");
        sbA0k.append(this.A01);
        sbA0k.append(", variableUpdate=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
