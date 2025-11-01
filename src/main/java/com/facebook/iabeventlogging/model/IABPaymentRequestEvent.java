package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import java.util.List;
import p000X.AbstractC50866Og1;
import p000X.AbstractC50867Og2;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class IABPaymentRequestEvent extends IABEvent {
    public long A00;
    public long A01;
    public Double A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public List A09;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABPaymentRequestEvent {");
        char cA01 = AbstractC50867Og2.A01(this, sbA0o);
        sbA0o.append(this.A01);
        sbA0o.append(cA01);
        sbA0o.append(", createdAtTs=");
        sbA0o.append(this.A00);
        sbA0o.append(cA01);
        sbA0o.append(", checkoutId=");
        AbstractC50866Og1.A1P(this.A03, sbA0o, cA01);
        sbA0o.append(this.A05);
        sbA0o.append(cA01);
        sbA0o.append(", paymentRequestStatus=");
        sbA0o.append(this.A06);
        sbA0o.append(cA01);
        sbA0o.append(", selectedApm=");
        sbA0o.append(this.A07);
        sbA0o.append(cA01);
        sbA0o.append(", methodNames=");
        sbA0o.append(this.A09);
        sbA0o.append(cA01);
        sbA0o.append(", currencyValue=");
        sbA0o.append(this.A02);
        sbA0o.append(cA01);
        sbA0o.append(", currency=");
        sbA0o.append(this.A04);
        sbA0o.append(cA01);
        String strA0f = AnonymousClass001.A0f(sbA0o);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A03);
        parcel.writeString(this.A08);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeStringArray(C18N.A1b(this.A09, 0));
        parcel.writeString(AbstractC93754aD.A0s(this.A02));
        parcel.writeString(this.A04);
        parcel.writeLong(this.A01);
    }
}
