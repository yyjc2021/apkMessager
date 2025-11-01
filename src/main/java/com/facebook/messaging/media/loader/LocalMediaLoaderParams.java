package com.facebook.messaging.media.loader;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class LocalMediaLoaderParams implements Parcelable {
    public static final LocalMediaLoaderParams A07;
    public static final MediaResourceSendSource A08;
    public static final Parcelable.Creator CREATOR;
    public int A00;
    public long A01 = -1;
    public MediaResourceSendSource A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    static {
        MediaResourceSendSource mediaResourceSendSource = MediaResourceSendSource.A03;
        A08 = mediaResourceSendSource;
        A07 = new LocalMediaLoaderParams(mediaResourceSendSource, null, Integer.MAX_VALUE, true, true, true);
        CREATOR = ELt.A00(93);
    }

    public LocalMediaLoaderParams(MediaResourceSendSource mediaResourceSendSource, String str, int i, boolean z, boolean z2, boolean z3) {
        this.A05 = z2;
        this.A04 = z;
        this.A06 = z3;
        this.A00 = i;
        this.A03 = str;
        this.A02 = mediaResourceSendSource;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A02, i);
        parcel.writeLong(this.A01);
    }
}
