package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import p000X.AbstractC165647oU;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class AuthenticationExtensions extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(5);
    public FidoAppIdExtension A00;
    public GoogleThirdPartyPaymentExtension A01;
    public UserVerificationMethodExtension A02;
    public zzab A03;
    public zzad A04;
    public zzag A05;
    public zzai A06;
    public zzak A07;
    public zzaw A08;
    public zzs A09;
    public zzu A0A;
    public zzz A0B;

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return AbstractC94814cG.A01(this.A00, authenticationExtensions.A00) && AbstractC94814cG.A01(this.A09, authenticationExtensions.A09) && AbstractC94814cG.A01(this.A02, authenticationExtensions.A02) && AbstractC94814cG.A01(this.A0B, authenticationExtensions.A0B) && AbstractC94814cG.A01(this.A03, authenticationExtensions.A03) && AbstractC94814cG.A01(this.A04, authenticationExtensions.A04) && AbstractC94814cG.A01(this.A0A, authenticationExtensions.A0A) && AbstractC94814cG.A01(this.A05, authenticationExtensions.A05) && AbstractC94814cG.A01(this.A01, authenticationExtensions.A01) && AbstractC94814cG.A01(this.A07, authenticationExtensions.A07) && AbstractC94814cG.A01(this.A08, authenticationExtensions.A08) && AbstractC94814cG.A01(this.A06, authenticationExtensions.A06);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A09, this.A02, this.A0B, this.A03, this.A04, this.A0A, this.A05, this.A01, this.A07, this.A08, this.A06});
    }

    public final String toString() {
        zzaw zzawVar = this.A08;
        zzak zzakVar = this.A07;
        GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = this.A01;
        zzag zzagVar = this.A05;
        zzu zzuVar = this.A0A;
        zzad zzadVar = this.A04;
        zzab zzabVar = this.A03;
        zzz zzzVar = this.A0B;
        UserVerificationMethodExtension userVerificationMethodExtension = this.A02;
        zzs zzsVar = this.A09;
        String strValueOf = String.valueOf(this.A00);
        String strValueOf2 = String.valueOf(zzsVar);
        String strValueOf3 = String.valueOf(userVerificationMethodExtension);
        String strValueOf4 = String.valueOf(zzzVar);
        String strValueOf5 = String.valueOf(zzabVar);
        String strValueOf6 = String.valueOf(zzadVar);
        String strValueOf7 = String.valueOf(zzuVar);
        String strValueOf8 = String.valueOf(zzagVar);
        String strValueOf9 = String.valueOf(googleThirdPartyPaymentExtension);
        String strValueOf10 = String.valueOf(zzakVar);
        String strValueOf11 = String.valueOf(zzawVar);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AuthenticationExtensions{\n fidoAppIdExtension=");
        sbA0k.append(strValueOf);
        sbA0k.append(", \n cableAuthenticationExtension=");
        sbA0k.append(strValueOf2);
        sbA0k.append(", \n userVerificationMethodExtension=");
        sbA0k.append(strValueOf3);
        sbA0k.append(", \n googleMultiAssertionExtension=");
        sbA0k.append(strValueOf4);
        sbA0k.append(", \n googleSessionIdExtension=");
        sbA0k.append(strValueOf5);
        sbA0k.append(", \n googleSilentVerificationExtension=");
        sbA0k.append(strValueOf6);
        sbA0k.append(", \n devicePublicKeyExtension=");
        sbA0k.append(strValueOf7);
        sbA0k.append(", \n googleTunnelServerIdExtension=");
        sbA0k.append(strValueOf8);
        sbA0k.append(", \n googleThirdPartyPaymentExtension=");
        sbA0k.append(strValueOf9);
        sbA0k.append(", \n prfExtension=");
        sbA0k.append(strValueOf10);
        sbA0k.append(", \n simpleTransactionAuthorizationExtension=");
        return AbstractC165647oU.A0b(strValueOf11, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A00, 2, i);
        AbstractC48712Cu.A09(parcel, this.A09, 3, i);
        AbstractC48712Cu.A09(parcel, this.A02, 4, i);
        AbstractC48712Cu.A09(parcel, this.A0B, 5, i);
        AbstractC48712Cu.A09(parcel, this.A03, 6, i);
        AbstractC48712Cu.A09(parcel, this.A04, 7, i);
        AbstractC48712Cu.A09(parcel, this.A0A, 8, i);
        AbstractC48712Cu.A09(parcel, this.A05, 9, i);
        AbstractC48712Cu.A09(parcel, this.A01, 10, i);
        AbstractC48712Cu.A09(parcel, this.A07, 11, i);
        AbstractC48712Cu.A09(parcel, this.A08, 12, i);
        AbstractC48712Cu.A09(parcel, this.A06, 13, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
