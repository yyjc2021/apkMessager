package com.facebook.payments.auth;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import p000X.AbstractC165647oU;
import p000X.AbstractC44814L6t;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AuthenticationParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(43);
    public Bundle A00;
    public Bundle A01;
    public BioPromptContent A02;
    public PaymentsLoggingSessionData A03;
    public PaymentItemType A04;
    public Boolean A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    public AuthenticationParams(Bundle bundle, Bundle bundle2, BioPromptContent bioPromptContent, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, Boolean bool, String str, String str2, boolean z, boolean z2) {
        this.A00 = bundle;
        this.A01 = bundle2;
        this.A02 = bioPromptContent;
        C2N6.A07(str, "fingerprintDialogTag");
        this.A06 = str;
        this.A08 = z;
        this.A09 = z2;
        this.A07 = str2;
        this.A04 = paymentItemType;
        this.A03 = paymentsLoggingSessionData;
        this.A05 = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AuthenticationParams) {
                AuthenticationParams authenticationParams = (AuthenticationParams) obj;
                if (!C24750yX.areEqual(this.A00, authenticationParams.A00) || !C24750yX.areEqual(this.A01, authenticationParams.A01) || !C24750yX.areEqual(this.A02, authenticationParams.A02) || !C24750yX.areEqual(this.A06, authenticationParams.A06) || this.A08 != authenticationParams.A08 || this.A09 != authenticationParams.A09 || !C24750yX.areEqual(this.A07, authenticationParams.A07) || this.A04 != authenticationParams.A04 || !C24750yX.areEqual(this.A03, authenticationParams.A03) || !C24750yX.areEqual(this.A05, authenticationParams.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A03, (C2N6.A04(this.A07, C2N6.A02(C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))), this.A08), this.A09)) * 31) + AbstractC165647oU.A08(this.A04)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = this.A00;
        if (bundle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundle.writeToParcel(parcel, i);
        }
        Bundle bundle2 = this.A01;
        if (bundle2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundle2.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A02, i);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A10(parcel, this.A07);
        C18P.A0x(parcel, this.A04);
        C18P.A0w(parcel, this.A03, i);
        Boolean bool = this.A05;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC44814L6t.A15(parcel, bool);
        }
    }
}
