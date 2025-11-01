package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.JAv */
/* loaded from: classes8.dex */
public final class C40352JAv {
    public long A00;
    public long A01;
    public C2OO A02;
    public EnumC40085Izz A03;
    public KPT A04;
    public EnumC39785Ius A05;
    public Integer A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40352JAv) {
                C40352JAv c40352JAv = (C40352JAv) obj;
                if (!C24750yX.areEqual(this.A07, c40352JAv.A07) || !C24750yX.areEqual(this.A0A, c40352JAv.A0A) || !C24750yX.areEqual(this.A08, c40352JAv.A08) || this.A05 != c40352JAv.A05 || this.A02 != c40352JAv.A02 || !C24750yX.areEqual(this.A04, c40352JAv.A04) || this.A03 != c40352JAv.A03 || !C24750yX.areEqual(this.A09, c40352JAv.A09) || this.A00 != c40352JAv.A00 || this.A01 != c40352JAv.A01 || this.A06 != c40352JAv.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A00, (((((((AnonymousClass002.A03(this.A05, AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A0A, AbstractC93734aB.A03(this.A07)))) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A04(this.A09)) * 31));
        int iIntValue = this.A06.intValue();
        return iA01 + AbstractC22353AkE.A04(1 != iIntValue ? "GRID" : "LIST", iIntValue);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiSuggestion(id=");
        sbA0k.append(this.A07);
        sbA0k.append(", text=");
        AbstractC36440HSv.A1H(sbA0k, this.A0A);
        sbA0k.append(this.A08);
        sbA0k.append(", promptMode=");
        sbA0k.append(this.A05);
        sbA0k.append(", promptAction=");
        sbA0k.append(this.A02);
        sbA0k.append(", promptIconUri=");
        sbA0k.append(this.A04);
        sbA0k.append(", promptIconType=");
        sbA0k.append(this.A03);
        sbA0k.append(", promptImageUri=");
        sbA0k.append(this.A09);
        sbA0k.append(", absolutePosition=");
        sbA0k.append(this.A00);
        sbA0k.append(ECE.A00(229));
        sbA0k.append(this.A01);
        sbA0k.append(", promptLayout=");
        Integer num = this.A06;
        return AbstractC22360AkL.A0t(num != null ? 1 - num.intValue() != 0 ? "GRID" : "LIST" : StrictModeDI.empty, sbA0k);
    }
}
