package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48712Cu;
import p000X.AbstractC93744aC;
import p000X.C1ZW;
import p000X.C46682MLl;
import p000X.C46683MLn;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class PublicKeyCredentialParameters extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(90);
    public final COSEAlgorithmIdentifier A00;
    public final PublicKeyCredentialType A01;

    public PublicKeyCredentialParameters(String str, int i) {
        C1ZW.A02(str);
        try {
            this.A01 = PublicKeyCredentialType.A00(str);
            C1ZW.A02(Integer.valueOf(i));
            try {
                this.A00 = COSEAlgorithmIdentifier.A00(i);
            } catch (C46682MLl e) {
                throw new IllegalArgumentException(e);
            }
        } catch (C46683MLn e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialParameters)) {
            return false;
        }
        PublicKeyCredentialParameters publicKeyCredentialParameters = (PublicKeyCredentialParameters) obj;
        return this.A01.equals(publicKeyCredentialParameters.A01) && this.A00.equals(publicKeyCredentialParameters.A00);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }

    public final String toString() {
        return AbstractC10760Rg.A12("PublicKeyCredentialParameters{\n type=", String.valueOf(this.A01), ", \n algorithm=", String.valueOf(this.A00), "\n }");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A01.toString(), 2);
        Integer numValueOf = Integer.valueOf(this.A00.A00.AYW());
        if (numValueOf != null) {
            parcel.writeInt(262147);
            AbstractC44814L6t.A16(parcel, numValueOf);
        }
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
