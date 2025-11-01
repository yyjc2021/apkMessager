package p000X;

/* renamed from: X.KPd */
/* loaded from: classes8.dex */
public final class C42881KPd implements InterfaceC44198Ksg {
    public final String A00;
    public final String A01;
    public final String A02;

    public C42881KPd(String str, String str2, String str3) {
        this.A00 = str;
        this.A02 = str2;
        this.A01 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42881KPd) {
                C42881KPd c42881KPd = (C42881KPd) obj;
                if (!C24750yX.areEqual(this.A00, c42881KPd.A00) || !C24750yX.areEqual(this.A02, c42881KPd.A02) || !C24750yX.areEqual(this.A01, c42881KPd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A00)) + C18P.A05(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A14("FBCaptionsCreationInput(composerType=", this.A00, ", mediaUrl=", this.A02, ", everstoreId=", this.A01, ')');
    }
}
