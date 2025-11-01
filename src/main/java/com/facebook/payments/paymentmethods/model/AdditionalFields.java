package com.facebook.payments.paymentmethods.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.google.common.collect.ImmutableMap;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C44888LAh;
import p000X.C4GG;

/* loaded from: classes9.dex */
public final class AdditionalFields implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(6);
    public ImmutableMap A00;

    public boolean A00(Country country, VerifyField verifyField) {
        ImmutableMap immutableMap = this.A00;
        return immutableMap.containsKey(country) && ((AbstractCollection) immutableMap.get(country)).contains(verifyField);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableMap immutableMap = this.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            mapA0w.put(entryA13.getKey(), AnonymousClass001.A0v((Collection) entryA13.getValue()));
        }
        parcel.writeMap(mapA0w);
    }
}
