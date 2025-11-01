package p000X;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes9.dex */
public abstract class MF8 {
    public static final MF8 A00 = new ME9();
    public static final MF8 A01 = new MF8() { // from class: X.MEA
    };

    public MF8(String $enum$name, int $enum$ordinal) {
    }

    public boolean A00() {
        Boolean boolA0g;
        boolean z = this instanceof ME9;
        boolean z2 = C48596NBm.A00.get();
        if (z) {
            return !AnonymousClass001.A1N(z2 ? 1 : 0);
        }
        if (!z2) {
            return true;
        }
        try {
            boolA0g = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            C48596NBm.A01.info("Conscrypt is not available or does not support checking for FIPS build.");
            boolA0g = C18N.A0g();
        }
        return boolA0g.booleanValue();
    }
}
