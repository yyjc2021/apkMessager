package com.facebook.payments.p2p.form;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.NQ3;

/* loaded from: classes9.dex */
public final class PaymentSectionsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(36);
    public ImmutableList A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof PaymentSectionsParams) && C24750yX.areEqual(this.A00, ((PaymentSectionsParams) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        NQ3.A0A(parcel, this.A00);
    }
}
