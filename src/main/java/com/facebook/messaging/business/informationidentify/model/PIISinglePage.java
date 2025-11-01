package com.facebook.messaging.business.informationidentify.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PIISinglePage implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(87);
    public ImmutableList A00;
    public String A01;

    public PIISinglePage(ImmutableList immutableList, String str) {
        String str2;
        if (str == null) {
            str2 = "piIScreenTitle";
        } else {
            this.A01 = str;
            if (immutableList != null) {
                this.A00 = immutableList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return;
            }
            str2 = "piIQuestions";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeList(this.A00);
    }
}
