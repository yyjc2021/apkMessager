package p000X;

/* renamed from: X.4f2 */
/* loaded from: classes4.dex */
public final class C96224f2 {
    public static final C96224f2 A02 = new C96224f2(C0RG.A01, "android_device");
    public final Integer A00;
    public final String A01;

    public C96224f2(Integer num, String str) {
        C24750yX.A0G(num, 1);
        C24750yX.A0G(str, 2);
        this.A00 = num;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && obj.getClass() == getClass()) {
                C96224f2 c96224f2 = (C96224f2) obj;
                if (!C24750yX.areEqual(c96224f2.A01, this.A01) || c96224f2.A00 != this.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.A01);
        Integer num = this.A00;
        return iA03 + C18Q.A03(num, QAU.A00(num));
    }

    public C96224f2() {
        this(C0RG.A01, "android_device");
    }
}
