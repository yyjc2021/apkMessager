package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36437HSs;
import p000X.AbstractC37481ja;
import p000X.AbstractC44811L6q;
import p000X.AbstractC46505MBw;
import p000X.AbstractC47600Ml4;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C1ZW;
import p000X.C46683MLn;
import p000X.C48761NRv;
import p000X.PMQ;
import p000X.RKU;

/* loaded from: classes9.dex */
public final class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {
    public static final AbstractC46505MBw A03 = AbstractC46505MBw.A03(new Object[]{AbstractC47600Ml4.A00, AbstractC47600Ml4.A01}, 2);
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(89);
    public final PublicKeyCredentialType A00;
    public final RKU A01;
    public final List A02;

    public PublicKeyCredentialDescriptor(byte[] bArr, String str, List list) {
        PMQ pmqA01 = RKU.A01(bArr, bArr.length);
        C1ZW.A02(str);
        try {
            this.A00 = PublicKeyCredentialType.A00(str);
            C1ZW.A02(pmqA01);
            this.A01 = pmqA01;
            this.A02 = list;
        } catch (C46683MLn e) {
            throw new IllegalArgumentException(e);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof PublicKeyCredentialDescriptor) {
            PublicKeyCredentialDescriptor publicKeyCredentialDescriptor = (PublicKeyCredentialDescriptor) obj;
            if (this.A00.equals(publicKeyCredentialDescriptor.A00) && AbstractC94814cG.A01(this.A01, publicKeyCredentialDescriptor.A01)) {
                List list = this.A02;
                List list2 = publicKeyCredentialDescriptor.A02;
                if (list != null ? !(list2 == null || !list.containsAll(list2) || !list2.containsAll(list)) : list2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A00, this.A01, this.A02);
    }

    public final String toString() {
        return AbstractC10760Rg.A15("PublicKeyCredentialDescriptor{\n type=", String.valueOf(this.A00), ", \n id=", AbstractC37481ja.A00(this.A01.A05()), ", \n transports=", String.valueOf(this.A02), "}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A00.toString(), 2);
        AbstractC48712Cu.A0D(parcel, this.A01.A05(), 3);
        AbstractC48712Cu.A0C(parcel, this.A02, 4);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
