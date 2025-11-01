package com.facebook.account.recovery.common.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.C48760NRu;
import p000X.NHP;

/* loaded from: classes9.dex */
public final class OpenIDConnectAccountRecoveryMethodParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(76);
    public Integer A00;
    public String A01;
    public List A02;
    public List A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeStringList(this.A02);
        parcel.writeStringList(this.A03);
        parcel.writeString(NHP.A02(this.A00));
        parcel.writeString("GOOGLE");
        parcel.writeInt(this.A04 ? 1 : 0);
    }
}
