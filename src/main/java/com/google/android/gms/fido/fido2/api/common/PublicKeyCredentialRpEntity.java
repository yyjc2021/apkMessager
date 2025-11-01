package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C1ZW;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class PublicKeyCredentialRpEntity extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(92);
    public final String A00;
    public final String A01;
    public final String A02;

    public PublicKeyCredentialRpEntity(String str, String str2, String str3) {
        C1ZW.A02(str);
        this.A00 = str;
        C1ZW.A02(str2);
        this.A01 = str2;
        this.A02 = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialRpEntity)) {
            return false;
        }
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) obj;
        return AbstractC94814cG.A01(this.A00, publicKeyCredentialRpEntity.A00) && AbstractC94814cG.A01(this.A01, publicKeyCredentialRpEntity.A01) && AbstractC94814cG.A01(this.A02, publicKeyCredentialRpEntity.A02);
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A00, this.A01, this.A02);
    }

    public final String toString() {
        return AbstractC10760Rg.A15("PublicKeyCredentialRpEntity{\n id='", this.A00, "', \n name='", this.A01, "', \n icon='", this.A02, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A00, 2);
        AbstractC48712Cu.A0A(parcel, this.A01, 3);
        AbstractC48712Cu.A0A(parcel, this.A02, 4);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
