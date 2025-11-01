package com.facebook.messaging.contactacquisition;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.growth.model.Contactpoint;
import com.google.common.base.Preconditions;
import p000X.C22441Alg;
import p000X.NHP;

/* loaded from: classes7.dex */
public final class GmailConfirmationMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C22441Alg(72);
    public Contactpoint A00;
    public Integer A01;
    public Integer A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A03);
        Integer num = this.A01;
        Preconditions.checkNotNull(num);
        parcel.writeString(NHP.A02(num));
        Preconditions.checkNotNull(this.A02);
        parcel.writeString("GOOGLE");
    }
}
