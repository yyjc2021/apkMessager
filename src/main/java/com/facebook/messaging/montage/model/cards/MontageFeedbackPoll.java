package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;
import p000X.ECK;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class MontageFeedbackPoll implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(0);
    public final int A00;
    public final LoggingData A01;
    public final MontageStickerOverlayBounds A02;
    public final ImmutableList A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;

    public final class LoggingData implements Parcelable {
        public static final Parcelable.Creator CREATOR = EIV.A00(1);
        public float A00;
        public String A01;
        public boolean A02;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeInt(this.A02 ? 1 : 0);
            parcel.writeString(this.A01);
            parcel.writeFloat(this.A00);
        }
    }

    public MontageFeedbackPoll(LoggingData loggingData, MontageStickerOverlayBounds montageStickerOverlayBounds, ImmutableList immutableList, String str, String str2, String str3, String str4, int i, boolean z, boolean z2) {
        C24750yX.A0G(immutableList, 8);
        this.A04 = str;
        this.A06 = str2;
        this.A05 = str3;
        this.A07 = str4;
        this.A08 = z;
        this.A00 = i;
        this.A02 = montageStickerOverlayBounds;
        this.A03 = immutableList;
        this.A01 = loggingData;
        this.A09 = z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A00);
        ECK.A1M(parcel, this.A02, i);
        parcel.writeSerializable(this.A03);
        LoggingData loggingData = this.A01;
        if (loggingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            loggingData.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A09 ? 1 : 0);
    }
}
