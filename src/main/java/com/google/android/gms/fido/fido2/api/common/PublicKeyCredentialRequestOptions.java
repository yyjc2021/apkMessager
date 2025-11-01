package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC165637oT;
import p000X.AbstractC37481ja;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class PublicKeyCredentialRequestOptions extends RequestOptions {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(91);
    public ResultReceiver A00;
    public AuthenticationExtensions A01;
    public TokenBinding A02;
    public UserVerificationRequirement A03;
    public Double A04;
    public Integer A05;
    public Long A06;
    public String A07;
    public List A08;
    public byte[] A09;

    public boolean equals(Object obj) {
        if (obj instanceof PublicKeyCredentialRequestOptions) {
            PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj;
            if (Arrays.equals(this.A09, publicKeyCredentialRequestOptions.A09) && AbstractC94814cG.A01(this.A04, publicKeyCredentialRequestOptions.A04) && AbstractC94814cG.A01(this.A07, publicKeyCredentialRequestOptions.A07)) {
                List list = this.A08;
                List list2 = publicKeyCredentialRequestOptions.A08;
                if (list != null ? !(list2 == null || !list.containsAll(list2) || !list2.containsAll(list)) : list2 == null) {
                    if (AbstractC94814cG.A01(this.A05, publicKeyCredentialRequestOptions.A05) && AbstractC94814cG.A01(this.A02, publicKeyCredentialRequestOptions.A02) && AbstractC94814cG.A01(this.A03, publicKeyCredentialRequestOptions.A03) && AbstractC94814cG.A01(this.A01, publicKeyCredentialRequestOptions.A01) && AbstractC94814cG.A01(this.A06, publicKeyCredentialRequestOptions.A06)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.A09)), this.A04, this.A07, this.A08, this.A05, this.A02, this.A03, this.A01, this.A06});
    }

    public final String toString() {
        AuthenticationExtensions authenticationExtensions = this.A01;
        UserVerificationRequirement userVerificationRequirement = this.A03;
        TokenBinding tokenBinding = this.A02;
        List list = this.A08;
        String strA00 = AbstractC37481ja.A00(this.A09);
        String strValueOf = String.valueOf(list);
        String strValueOf2 = String.valueOf(tokenBinding);
        String strValueOf3 = String.valueOf(userVerificationRequirement);
        String strValueOf4 = String.valueOf(authenticationExtensions);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PublicKeyCredentialRequestOptions{\n challenge=");
        sbA0k.append(strA00);
        sbA0k.append(", \n timeoutSeconds=");
        sbA0k.append(this.A04);
        sbA0k.append(", \n rpId='");
        sbA0k.append(this.A07);
        sbA0k.append("', \n allowList=");
        sbA0k.append(strValueOf);
        sbA0k.append(", \n requestId=");
        sbA0k.append(this.A05);
        sbA0k.append(", \n tokenBinding=");
        sbA0k.append(strValueOf2);
        sbA0k.append(", \n userVerification=");
        sbA0k.append(strValueOf3);
        sbA0k.append(", \n authenticationExtensions=");
        sbA0k.append(strValueOf4);
        sbA0k.append(", \n longRequestId=");
        return AbstractC165637oT.A0v(this.A06, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0D(parcel, this.A09, 2);
        Double d = this.A04;
        if (d != null) {
            parcel.writeInt(524291);
            parcel.writeDouble(d.doubleValue());
        }
        AbstractC48712Cu.A0A(parcel, this.A07, 4);
        AbstractC48712Cu.A0C(parcel, this.A08, 5);
        Integer num = this.A05;
        if (num != null) {
            parcel.writeInt(262150);
            AbstractC44814L6t.A16(parcel, num);
        }
        AbstractC48712Cu.A09(parcel, this.A02, 7, i);
        UserVerificationRequirement userVerificationRequirement = this.A03;
        AbstractC48712Cu.A0A(parcel, userVerificationRequirement != null ? userVerificationRequirement.toString() : null, 8);
        AbstractC48712Cu.A09(parcel, this.A01, 9, i);
        Long l = this.A06;
        if (l != null) {
            parcel.writeInt(524298);
            parcel.writeLong(l.longValue());
        }
        AbstractC48712Cu.A09(parcel, this.A00, 12, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
