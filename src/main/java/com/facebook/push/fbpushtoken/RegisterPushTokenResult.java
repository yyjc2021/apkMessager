package com.facebook.push.fbpushtoken;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbservice.results.BaseResult;
import p000X.AnonymousClass001;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class RegisterPushTokenResult extends BaseResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(21);
    public int A00;
    public boolean A01;
    public boolean A02;

    public RegisterPushTokenResult(Parcel parcel) {
        super(parcel);
        this.A02 = AnonymousClass001.A1N(parcel.readInt());
        this.A01 = parcel.readInt() != 0;
        this.A00 = parcel.readInt();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.fbservice.results.BaseResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A00);
    }
}
