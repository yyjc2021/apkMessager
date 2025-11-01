package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BWO extends C0JW implements InterfaceC118405he {
    public static final InterfaceC21907AcR A02 = AM8.A00;
    public EnumC25985CMf A00;
    public Boolean A01;

    public BWO() {
        EnumC25985CMf enumC25985CMf = EnumC25985CMf.NO_BRANDING;
        Boolean boolA0g = C18N.A0g();
        this.A00 = enumC25985CMf;
        this.A01 = boolA0g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWO) {
                BWO bwo = (BWO) obj;
                if (this.A00 != bwo.A00 || !C24750yX.areEqual(this.A01, bwo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
