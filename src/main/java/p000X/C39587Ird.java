package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Ird, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39587Ird extends J19 {
    public final EnumC40032Iyw A00;
    public final EnumC40033Iyx A01;
    public final Integer A02;
    public final String A03;
    public final String A04;

    public C39587Ird(EnumC40032Iyw enumC40032Iyw, EnumC40033Iyx enumC40033Iyx, Integer num, String str, String str2) {
        AbstractC22363AkO.A1U(str, str2, num, enumC40032Iyw);
        this.A03 = str;
        this.A04 = str2;
        this.A02 = num;
        this.A00 = enumC40032Iyw;
        this.A01 = enumC40033Iyx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39587Ird) {
                C39587Ird c39587Ird = (C39587Ird) obj;
                if (!C24750yX.areEqual(this.A03, c39587Ird.A03) || !C24750yX.areEqual(this.A04, c39587Ird.A04) || this.A02 != c39587Ird.A02 || this.A00 != c39587Ird.A00 || this.A01 != c39587Ird.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A03));
        Integer num = this.A02;
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A00, AbstractC36440HSv.A0A(num, AbstractC57729Su7.A00(num), iA04)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Prompt(label=");
        AbstractC36440HSv.A1I(sbA0k, this.A03);
        sbA0k.append(this.A04);
        sbA0k.append(", action=");
        Integer num = this.A02;
        sbA0k.append(num != null ? AbstractC57729Su7.A00(num) : StrictModeDI.empty);
        sbA0k.append(AbstractC165597oP.A00(114));
        sbA0k.append(this.A00);
        sbA0k.append(", iconColor=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
