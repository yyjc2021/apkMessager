package com.facebook.messaging.business.notificationmessages.model;

import android.os.Parcel;
import com.facebook.messaging.blocking.ManageBlockingParam;
import p000X.C24750yX;
import p000X.FiK;
import p000X.FiL;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class NotificationMessageManageParam extends ManageBlockingParam {
    public static final HVy CREATOR = new HVy(93);
    public Integer A00;
    public String A01;

    public NotificationMessageManageParam(String str, int i) {
        this.A01 = str;
        this.A00 = FiK.A00(i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeInt(FiL.A00(this.A00));
    }
}
