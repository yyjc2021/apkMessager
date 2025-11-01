package p000X;

import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.logging.P2pPaymentsLoggingExtraData;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class N2Z {
    public final CurrencyAmount A00;
    public final MLA A01;
    public final P2pPaymentsLoggingExtraData A02;
    public final ImmutableList A03;
    public final Long A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;

    @Deprecated
    public final String A0A;
    public final String A0B;
    public final String A0C;

    public N2Z(CurrencyAmount currencyAmount, MLA mla, P2pPaymentsLoggingExtraData p2pPaymentsLoggingExtraData, ImmutableList immutableList, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.A00 = currencyAmount;
        this.A02 = p2pPaymentsLoggingExtraData;
        this.A01 = mla;
        this.A05 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A03 = immutableList;
        this.A08 = str4;
        this.A09 = str5;
        this.A0A = str6;
        this.A0B = str7;
        this.A0C = str8;
        this.A04 = l;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2Z) {
                N2Z n2z = (N2Z) obj;
                if (!C24750yX.areEqual(this.A00, n2z.A00) || !C24750yX.areEqual(this.A02, n2z.A02) || this.A01 != n2z.A01 || !C24750yX.areEqual(this.A05, n2z.A05) || !C24750yX.areEqual(this.A06, n2z.A06) || !C24750yX.areEqual(this.A07, n2z.A07) || !C24750yX.areEqual(this.A03, n2z.A03) || !C24750yX.areEqual(this.A08, n2z.A08) || !C24750yX.areEqual(this.A09, n2z.A09) || !C24750yX.areEqual(this.A0A, n2z.A0A) || !C24750yX.areEqual(this.A0B, n2z.A0B) || !C24750yX.areEqual(this.A0C, n2z.A0C) || !C24750yX.areEqual(this.A04, n2z.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A03, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, (C2N6.A04(this.A02, C2N6.A03(this.A00)) * 31) + AbstractC165647oU.A08(this.A01)))))))))));
    }
}
