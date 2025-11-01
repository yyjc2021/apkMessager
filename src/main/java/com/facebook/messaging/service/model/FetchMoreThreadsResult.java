package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import p000X.C18N;
import p000X.C18O;
import p000X.EnumC28011By;
import p000X.GUZ;

/* loaded from: classes4.dex */
public final class FetchMoreThreadsResult implements Parcelable {
    public static final FetchMoreThreadsResult A07 = new FetchMoreThreadsResult(DataFetchDisposition.A0I, EnumC28011By.A0M, ThreadsCollection.A03, null, null, null, -1);
    public static final Parcelable.Creator CREATOR = new GUZ(1);
    public final long A00;
    public final DataFetchDisposition A01;
    public final EnumC28011By A02;
    public final ThreadsCollection A03;
    public final ImmutableList A04;
    public final ImmutableList A05;
    public final ImmutableList A06;

    public FetchMoreThreadsResult(Parcel parcel) {
        Parcelable parcelableA07 = C18O.A07(parcel, DataFetchDisposition.class);
        Preconditions.checkNotNull(parcelableA07);
        this.A01 = (DataFetchDisposition) parcelableA07;
        String string = parcel.readString();
        Preconditions.checkNotNull(string);
        this.A02 = EnumC28011By.A00(string);
        Parcelable parcelableA072 = C18O.A07(parcel, ThreadsCollection.class);
        Preconditions.checkNotNull(parcelableA072);
        this.A03 = (ThreadsCollection) parcelableA072;
        ArrayList arrayListA0p = C18O.A0p(parcel, ThreadMetadata.class);
        Preconditions.checkNotNull(arrayListA0p);
        this.A05 = ImmutableList.copyOf((Collection) arrayListA0p);
        ArrayList arrayListA0p2 = C18O.A0p(parcel, User.class);
        Preconditions.checkNotNull(arrayListA0p2);
        this.A06 = ImmutableList.copyOf((Collection) arrayListA0p2);
        this.A00 = parcel.readLong();
        ArrayList arrayListA0p3 = C18O.A0p(parcel, MessagesCollection.class);
        Preconditions.checkNotNull(arrayListA0p3);
        this.A04 = ImmutableList.copyOf((Collection) arrayListA0p3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FetchMoreThreadsResult) {
                FetchMoreThreadsResult fetchMoreThreadsResult = (FetchMoreThreadsResult) obj;
                if (!Objects.equal(Long.valueOf(this.A00), Long.valueOf(fetchMoreThreadsResult.A00)) || !Objects.equal(this.A02, fetchMoreThreadsResult.A02) || !Objects.equal(this.A01, fetchMoreThreadsResult.A01) || !Objects.equal(this.A04, fetchMoreThreadsResult.A04) || !Objects.equal(this.A03, fetchMoreThreadsResult.A03) || !Objects.equal(this.A05, fetchMoreThreadsResult.A05) || !Objects.equal(this.A06, fetchMoreThreadsResult.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A00), this.A02, this.A01, this.A04, this.A03, this.A05, this.A06});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A02.dbName);
        parcel.writeParcelable(this.A03, i);
        parcel.writeList(this.A05);
        parcel.writeList(this.A06);
        parcel.writeLong(this.A00);
        parcel.writeList(this.A04);
    }

    public FetchMoreThreadsResult(DataFetchDisposition dataFetchDisposition, EnumC28011By enumC28011By, ThreadsCollection threadsCollection, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, long j) {
        this.A01 = dataFetchDisposition;
        this.A02 = enumC28011By;
        this.A03 = threadsCollection;
        this.A05 = immutableList == null ? C18N.A0c() : immutableList;
        this.A06 = immutableList2 == null ? C18N.A0c() : immutableList2;
        this.A00 = j;
        this.A04 = immutableList3 == null ? C18N.A0c() : immutableList3;
    }
}
