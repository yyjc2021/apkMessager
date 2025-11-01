package p000X;

/* renamed from: X.Lu4 */
/* loaded from: classes9.dex */
public final class C46219Lu4 extends L7G {
    public final C273418w A00;

    public C46219Lu4() {
        super(60500878, false);
        this.A00 = AbstractC22354AkF.A0B();
    }

    public final void A08(String str) {
        C24750yX.A0G(str, 0);
        if (AbstractC44810L6p.A1a("_end", str)) {
            A07(AbstractC93744aC.A0O(this.A00), str, null);
        } else {
            A07(AbstractC93744aC.A0O(this.A00), AbstractC10760Rg.A0Z(str, "_end"), null);
        }
    }

    public final void A09(String str) {
        C24750yX.A0G(str, 0);
        if (AbstractC44810L6p.A1a("_start", str)) {
            A07(AbstractC93744aC.A0O(this.A00), str, null);
        } else {
            A07(AbstractC93744aC.A0O(this.A00), AbstractC10760Rg.A0Z(str, "_start"), null);
        }
    }

    public final void A0A(String str, String str2) {
        C24750yX.A0I(str, str2);
        A06(AbstractC93744aC.A0O(this.A00), str, C24750yX.A04(str2));
    }
}
