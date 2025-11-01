package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Hdj */
/* loaded from: classes8.dex */
public final class C36815Hdj extends AbstractC40087J0b {
    public final Object A00;
    public final String A01;

    @NeverInline
    public C36815Hdj(String str, Object obj) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36815Hdj) {
                C36815Hdj c36815Hdj = (C36815Hdj) obj;
                if (!C24750yX.areEqual(this.A01, c36815Hdj.A01) || !C24750yX.areEqual(this.A00, c36815Hdj.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VariableUpdate(variableIdentifier=");
        sbA0k.append(this.A01);
        sbA0k.append(", value=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
