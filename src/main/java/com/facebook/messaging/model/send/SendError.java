package com.facebook.messaging.model.send;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import p000X.C186178pZ;
import p000X.C51T;
import p000X.C5QL;
import p000X.GB0;

/* loaded from: classes4.dex */
public final class SendError implements Parcelable {
    public static final SendError A08 = new SendError(C5QL.NONE);
    public static final Parcelable.Creator CREATOR = new C186178pZ(33);
    public final int A00;
    public final long A01;
    public final C5QL A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public SendError(C5QL c5ql, String str, String str2, String str3, String str4, int i, long j) {
        this.A02 = c5ql;
        this.A06 = str3;
        this.A03 = str;
        this.A07 = str4;
        this.A01 = j;
        this.A04 = null;
        this.A00 = i;
        this.A05 = str2;
    }

    @NeverInline
    public SendError(GB0 gb0) {
        this.A02 = gb0.A02;
        this.A06 = gb0.A04;
        this.A03 = gb0.A03;
        this.A07 = gb0.A05;
        this.A01 = gb0.A01;
        this.A04 = null;
        this.A00 = gb0.A00;
        this.A05 = null;
    }

    public SendError(String str, int i, String str2, String str3, String str4, long j, C5QL c5ql) {
        this.A02 = c5ql;
        this.A06 = str3;
        this.A03 = str;
        this.A07 = str4;
        this.A01 = j;
        this.A04 = str2;
        this.A00 = i;
        this.A05 = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("timeStamp", this.A01);
        stringHelper.add("type", this.A02.serializedString);
        stringHelper.add("errorMessage", this.A06);
        stringHelper.add("errorNumber", this.A00);
        stringHelper.add("errorUrl", this.A04);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.A02);
        parcel.writeString(this.A06);
        parcel.writeString(this.A03);
        parcel.writeString(this.A07);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A05);
    }

    public SendError(Parcel parcel) {
        Enum enumA06 = C51T.A06(parcel, C5QL.class);
        Preconditions.checkNotNull(enumA06);
        this.A02 = (C5QL) enumA06;
        this.A06 = parcel.readString();
        this.A03 = parcel.readString();
        this.A07 = parcel.readString();
        this.A01 = parcel.readLong();
        this.A04 = parcel.readString();
        this.A00 = parcel.readInt();
        this.A05 = parcel.readString();
    }

    public SendError(C5QL c5ql) {
        this.A02 = c5ql;
        this.A06 = null;
        this.A03 = null;
        this.A07 = null;
        this.A01 = -1L;
        this.A04 = null;
        this.A00 = -1;
        this.A05 = null;
    }
}
