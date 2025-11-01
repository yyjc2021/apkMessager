package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C18N;
import p000X.C18O;
import p000X.C61592qo;
import p000X.EnumC28011By;
import p000X.EnumC28201Db;
import p000X.EnumC28211Dd;
import p000X.EnumC57382hd;

/* loaded from: classes2.dex */
public final class FetchMoreThreadsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(55);
    public final int A00;
    public final int A01;
    public final long A02;
    public final EnumC28211Dd A03;
    public final EnumC28011By A04;
    public final EnumC28201Db A05;
    public final ThreadKey A06;
    public final EnumC57382hd A07;
    public final String A08;
    public final long A09;

    public FetchMoreThreadsParams(Parcel parcel) {
        this.A04 = EnumC28011By.A00(parcel.readString());
        this.A05 = EnumC28201Db.valueOf(parcel.readString());
        this.A02 = parcel.readLong();
        this.A06 = (ThreadKey) C18O.A07(parcel, ThreadKey.class);
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A09 = parcel.readLong();
        this.A07 = EnumC57382hd.valueOf(parcel.readString());
        this.A03 = EnumC28211Dd.valueOf(parcel.readString());
        this.A08 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04.dbName);
        C18N.A1D(parcel, this.A05);
        parcel.writeLong(this.A02);
        parcel.writeParcelable(this.A06, i);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeLong(this.A09);
        C18N.A1D(parcel, this.A07);
        parcel.writeString(this.A03.toString());
        parcel.writeString(this.A08);
    }

    public FetchMoreThreadsParams(EnumC28211Dd enumC28211Dd, EnumC28011By enumC28011By, EnumC28201Db enumC28201Db, ThreadKey threadKey, EnumC57382hd enumC57382hd, int i, int i2, long j, long j2) {
        this.A04 = enumC28011By;
        this.A05 = enumC28201Db;
        this.A02 = j;
        this.A06 = threadKey;
        this.A00 = i;
        this.A01 = i2;
        this.A09 = j2;
        this.A07 = enumC57382hd;
        this.A03 = enumC28211Dd;
        this.A08 = null;
    }
}
