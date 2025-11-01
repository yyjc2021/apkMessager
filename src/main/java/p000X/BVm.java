package p000X;

/* loaded from: classes6.dex */
public final class BVm extends C0JW implements InterfaceC30045E6i {
    public final Integer A00;
    public final String A01;
    public final String A02;

    public BVm(String str, Integer num, String str2) {
        this.A01 = str;
        this.A00 = num;
        this.A02 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVm) {
                BVm bVm = (BVm) obj;
                if (!C24750yX.areEqual(this.A01, bVm.A01) || !C24750yX.areEqual(this.A00, bVm.A00) || !C24750yX.areEqual(this.A02, bVm.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C18P.A05(this.A01) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A02);
    }
}
