package com.facebook.messaging.media.viewer.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C194979Hm;
import p000X.C24750yX;
import p000X.EDQ;
import p000X.IFJ;

/* loaded from: classes8.dex */
public final class MediaPagerAdapter$MediaSaveState implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(3);
    public IFJ A00;
    public C194979Hm A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        int i3;
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        IFJ ifj = this.A00;
        if (ifj != null) {
            i2 = !ifj.A01 ? 0 : 1;
        }
        parcel.writeInt(i2);
        parcel.writeInt(ifj != null ? ifj.A00 : 0);
        C194979Hm c194979Hm = this.A01;
        if (c194979Hm != null) {
            i3 = !c194979Hm.A00 ? 0 : 1;
        }
        parcel.writeInt(i3);
        parcel.writeInt((c194979Hm == null || !c194979Hm.A01) ? 0 : 1);
    }
}
