package com.facebook.account.twofac.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.C48760NRu;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class CheckApprovedMachineMethod$Result implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(80);
    public List A00 = ImmutableList.m410of();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.A00);
    }
}
