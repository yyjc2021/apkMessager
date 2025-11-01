package com.facebook.messaging.attachments;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class OtherAttachmentData implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(44);
    public int A00;
    public MediaResource A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public OtherAttachmentData(MediaResource mediaResource, Integer num, String str, String str2, String str3, String str4, String str5) {
        Preconditions.checkNotNull(str);
        this.A02 = str;
        Preconditions.checkNotNull(str5);
        this.A06 = str5;
        this.A01 = mediaResource;
        Preconditions.checkNotNull(str4);
        this.A05 = str4;
        this.A04 = str3;
        this.A00 = num.intValue();
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A03);
    }
}
