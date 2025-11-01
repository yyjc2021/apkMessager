package com.facebook.messaging.util.launchtimeline;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import p000X.C51T;
import p000X.FL7;
import p000X.FLE;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class LaunchTimelineHelper$ProfileParam implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(90);
    public FLE A00;
    public FL7 A01;
    public PicSquare A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public static LaunchTimelineHelper$ProfileParam A00(PicSquare picSquare, ContextualProfileLoggingData contextualProfileLoggingData, String str, String str2) {
        LaunchTimelineHelper$ProfileParam launchTimelineHelper$ProfileParam = new LaunchTimelineHelper$ProfileParam();
        launchTimelineHelper$ProfileParam.A06 = str;
        launchTimelineHelper$ProfileParam.A07 = false;
        launchTimelineHelper$ProfileParam.A01 = null;
        launchTimelineHelper$ProfileParam.A00 = null;
        launchTimelineHelper$ProfileParam.A03 = contextualProfileLoggingData.A02;
        launchTimelineHelper$ProfileParam.A04 = contextualProfileLoggingData.A03;
        launchTimelineHelper$ProfileParam.A02 = picSquare;
        launchTimelineHelper$ProfileParam.A05 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return launchTimelineHelper$ProfileParam;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A06);
        parcel.writeInt(this.A07 ? 1 : 0);
        C51T.A0F(parcel, this.A01);
        C51T.A0F(parcel, this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A05);
    }
}
