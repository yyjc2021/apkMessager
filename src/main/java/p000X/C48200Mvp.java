package p000X;

import com.facebook.common.locale.Country;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;

/* renamed from: X.Mvp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48200Mvp {
    public final int A00;
    public final int A01;
    public final Country A02;
    public final FbPaymentCardType A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final boolean A0B;

    public C48200Mvp(Country country, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, boolean z) {
        this.A08 = str5;
        this.A03 = AbstractC29281Ij.A0A(str5) ? null : NMg.A02(str5);
        if (AbstractC29281Ij.A0A(str7)) {
            this.A00 = i;
        } else {
            String[] strArrSplit = str7.split("/");
            this.A00 = AbstractC93734aB.A01(0, strArrSplit);
            i2 = AbstractC93734aB.A01(1, strArrSplit);
        }
        this.A01 = i2;
        this.A0A = str8;
        this.A07 = str4;
        this.A06 = str3;
        this.A04 = str;
        this.A05 = str2;
        this.A02 = country;
        this.A09 = str6;
        this.A0B = z;
    }
}
