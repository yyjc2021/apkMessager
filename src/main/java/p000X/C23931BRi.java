package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.BRi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23931BRi extends C0JW {

    /* renamed from: $t */
    public final int f1064$t = 1;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public C23931BRi(EnumC34131dQ enumC34131dQ, String str, String str2, String str3, Function0 function0, int i) {
        C24750yX.A0G(str, 1);
        AbstractC22363AkO.A0u(3, str2, enumC34131dQ, str3, function0);
        this.A04 = str;
        this.A00 = i;
        this.A05 = str2;
        this.A01 = enumC34131dQ;
        this.A03 = str3;
        this.A02 = function0;
    }

    public boolean equals(Object obj) {
        if (this.f1064$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C23931BRi)) {
                return false;
            }
            C23931BRi c23931BRi = (C23931BRi) obj;
            return c23931BRi.f1064$t == 1 && C24750yX.areEqual(this.A04, c23931BRi.A04) && this.A00 == c23931BRi.A00 && C24750yX.areEqual(this.A05, c23931BRi.A05) && this.A01 == c23931BRi.A01 && C24750yX.areEqual(this.A03, c23931BRi.A03) && C24750yX.areEqual(this.A02, c23931BRi.A02);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23931BRi)) {
            return false;
        }
        C23931BRi c23931BRi2 = (C23931BRi) obj;
        return c23931BRi2.f1064$t == 0 && C24750yX.areEqual(this.A03, c23931BRi2.A03) && C24750yX.areEqual(this.A05, c23931BRi2.A05) && C24750yX.areEqual(this.A04, c23931BRi2.A04) && this.A01 == c23931BRi2.A01 && C24750yX.areEqual(this.A02, c23931BRi2.A02) && this.A00 == c23931BRi2.A00;
    }

    public int hashCode() {
        int iA03;
        int iHashCode;
        if (this.f1064$t != 0) {
            iA03 = AnonymousClass001.A04(this.A03, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A05, (AbstractC93734aB.A03(this.A04) + this.A00) * 31)));
            iHashCode = this.A02.hashCode();
        } else {
            iA03 = AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, (AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A03)) + C18P.A05(this.A04)) * 31));
            iHashCode = this.A00;
        }
        return iA03 + iHashCode;
    }

    public C23931BRi(EnumC25917CJp enumC25917CJp, String str, String str2, String str3, InterfaceC60216UDy interfaceC60216UDy, int i) {
        C18P.A1I(str, str2);
        C24750yX.A0G(interfaceC60216UDy, 5);
        this.A03 = str;
        this.A05 = str2;
        this.A04 = str3;
        this.A01 = enumC25917CJp;
        this.A02 = interfaceC60216UDy;
        this.A00 = i;
    }
}
