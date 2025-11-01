package com.facebook.payments.p2p.paypal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class PaypalFundingOptionData implements Parcelable {
    public static volatile CurrencyAmount A05;
    public static volatile CurrencyAmount A06;
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(59);
    public CurrencyAmount A00;
    public CurrencyAmount A01;
    public String A02;
    public String A03;
    public Set A04;

    private CurrencyAmount A00() {
        if (this.A04.contains("totalAmount")) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = new CurrencyAmount("USD", BigDecimal.ZERO);
                }
            }
        }
        return A06;
    }

    public CurrencyAmount A01() {
        if (this.A04.contains("feeAmount")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = new CurrencyAmount("USD", BigDecimal.ZERO);
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaypalFundingOptionData) {
                PaypalFundingOptionData paypalFundingOptionData = (PaypalFundingOptionData) obj;
                if (!C24750yX.areEqual(A01(), paypalFundingOptionData.A01()) || !C24750yX.areEqual(this.A02, paypalFundingOptionData.A02) || !C24750yX.areEqual(this.A03, paypalFundingOptionData.A03) || !C24750yX.areEqual(A00(), paypalFundingOptionData.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(A01()))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        C18P.A0w(parcel, this.A01, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
