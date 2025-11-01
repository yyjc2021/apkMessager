package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC37481ja;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C1ZW;
import p000X.C48761NRv;
import p000X.PMQ;
import p000X.RKU;

/* loaded from: classes9.dex */
public final class PublicKeyCredentialUserEntity extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(94);
    public final RKU A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public PublicKeyCredentialUserEntity(byte[] bArr, String str, String str2, String str3) {
        PMQ pmqA0f = AbstractC44814L6t.A0f(bArr);
        C1ZW.A02(pmqA0f);
        this.A00 = pmqA0f;
        C1ZW.A02(str);
        this.A01 = str;
        this.A02 = str2;
        C1ZW.A02(str3);
        this.A03 = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialUserEntity)) {
            return false;
        }
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) obj;
        return AbstractC94814cG.A01(this.A00, publicKeyCredentialUserEntity.A00) && AbstractC94814cG.A01(this.A01, publicKeyCredentialUserEntity.A01) && AbstractC94814cG.A01(this.A02, publicKeyCredentialUserEntity.A02) && AbstractC94814cG.A01(this.A03, publicKeyCredentialUserEntity.A03);
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(this.A00, this.A01, this.A02, this.A03);
    }

    public final String toString() {
        return AbstractC10760Rg.A18("PublicKeyCredentialUserEntity{\n id=", AbstractC37481ja.A00(this.A00.A05()), ", \n name='", this.A01, "', \n icon='", this.A02, "', \n displayName='", this.A03, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0D(parcel, this.A00.A05(), 2);
        AbstractC48712Cu.A0A(parcel, this.A01, 3);
        AbstractC48712Cu.A0A(parcel, this.A02, 4);
        AbstractC48712Cu.A0A(parcel, this.A03, 5);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
