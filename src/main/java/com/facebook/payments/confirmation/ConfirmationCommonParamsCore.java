package com.facebook.payments.confirmation;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECJ;
import p000X.EnumC46578MGf;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class ConfirmationCommonParamsCore implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(88);
    public int A00;
    public EnumC46578MGf A01;
    public ConfirmationViewParams A02;
    public SubscriptionConfirmationViewParam A03;
    public PaymentsDecoratorParams A04;
    public PaymentsLoggingSessionData A05;
    public PaymentItemType A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ConfirmationCommonParamsCore) {
                ConfirmationCommonParamsCore confirmationCommonParamsCore = (ConfirmationCommonParamsCore) obj;
                if (this.A01 != confirmationCommonParamsCore.A01 || !C24750yX.areEqual(this.A02, confirmationCommonParamsCore.A02) || this.A06 != confirmationCommonParamsCore.A06 || !C24750yX.areEqual(this.A07, confirmationCommonParamsCore.A07) || !C24750yX.areEqual(this.A08, confirmationCommonParamsCore.A08) || !C24750yX.areEqual(this.A04, confirmationCommonParamsCore.A04) || !C24750yX.areEqual(this.A05, confirmationCommonParamsCore.A05) || this.A0A != confirmationCommonParamsCore.A0A || !C24750yX.areEqual(this.A03, confirmationCommonParamsCore.A03) || this.A00 != confirmationCommonParamsCore.A00 || !C24750yX.areEqual(this.A09, confirmationCommonParamsCore.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, (C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A08, C2N6.A04(this.A07, (C2N6.A04(this.A02, AbstractC165647oU.A08(this.A01) + 31) * 31) + ECJ.A01(this.A06))))), this.A0A)) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93734aB.A1J(parcel, this.A01);
        C18P.A0w(parcel, this.A02, i);
        AbstractC93734aB.A1J(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        parcel.writeParcelable(this.A04, i);
        C18P.A0w(parcel, this.A05, i);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A0w(parcel, this.A03, i);
        parcel.writeInt(this.A00);
        String str = this.A09;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
