package p000X;

/* loaded from: classes7.dex */
public final class GCM {
    public final EnumC34141dR A00;
    public final EnumC45781zm A01;

    public GCM(EnumC34141dR enumC34141dR, EnumC45781zm enumC45781zm) {
        this.A01 = enumC45781zm;
        C2N6.A07(enumC34141dR, "migButtonIconName");
        this.A00 = enumC34141dR;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GCM) {
                GCM gcm = (GCM) obj;
                if (this.A01 != gcm.A01 || this.A00 != gcm.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08 = AbstractC165647oU.A08(this.A01) + 31;
        return (iA08 * 31) + ECJ.A01(this.A00);
    }
}
