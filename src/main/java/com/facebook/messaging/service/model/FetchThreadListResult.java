package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1OK;
import p000X.C61592qo;
import p000X.EnumC28011By;

/* loaded from: classes2.dex */
public final class FetchThreadListResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(57);
    public final long A00;
    public final long A01;
    public final DataFetchDisposition A02;
    public final FolderCounts A03;
    public final EnumC28011By A04;
    public final ThreadKey A05;
    public final NotificationSetting A06;
    public final ThreadsCollection A07;
    public final ImmutableList A08;
    public final ImmutableList A09;
    public final ImmutableList A0A;
    public final ImmutableMap A0B;
    public final ImmutableSet A0C;

    public FetchThreadListResult(Parcel parcel) {
        Parcelable parcelableA07 = C18O.A07(parcel, DataFetchDisposition.class);
        Preconditions.checkNotNull(parcelableA07);
        this.A02 = (DataFetchDisposition) parcelableA07;
        String string = parcel.readString();
        this.A04 = string == null ? null : EnumC28011By.A00(string);
        this.A05 = ThreadKey.A0Q(parcel.readString(), true);
        Parcelable parcelableA072 = C18O.A07(parcel, ThreadsCollection.class);
        Preconditions.checkNotNull(parcelableA072);
        this.A07 = (ThreadsCollection) parcelableA072;
        ArrayList arrayListA0p = C18O.A0p(parcel, ThreadMetadata.class);
        Preconditions.checkNotNull(arrayListA0p);
        this.A09 = ImmutableList.copyOf((Collection) arrayListA0p);
        ArrayList arrayListA0p2 = C18O.A0p(parcel, User.class);
        Preconditions.checkNotNull(arrayListA0p2);
        this.A0A = ImmutableList.copyOf((Collection) arrayListA0p2);
        ArrayList arrayListA0p3 = C18O.A0p(parcel, MessagesCollection.class);
        Preconditions.checkNotNull(arrayListA0p3);
        this.A08 = ImmutableList.copyOf((Collection) arrayListA0p3);
        Parcelable parcelableA073 = C18O.A07(parcel, FolderCounts.class);
        Preconditions.checkNotNull(parcelableA073);
        this.A03 = (FolderCounts) parcelableA073;
        this.A06 = (NotificationSetting) C18O.A07(parcel, NotificationSetting.class);
        this.A01 = parcel.readLong();
        this.A00 = parcel.readLong();
        ArrayList arrayListA0p4 = C18O.A0p(parcel, ThreadKey.class);
        this.A0C = arrayListA0p4 != null ? ImmutableSet.A08(arrayListA0p4) : null;
        HashMap mapA0w = AnonymousClass001.A0w();
        parcel.readMap(mapA0w, ThreadKey.class.getClassLoader());
        this.A0B = ImmutableMap.copyOf((Map) mapA0w);
    }

    public FetchThreadListResult(DataFetchDisposition dataFetchDisposition, FolderCounts folderCounts, EnumC28011By enumC28011By, ThreadKey threadKey, NotificationSetting notificationSetting, ThreadsCollection threadsCollection, ImmutableList immutableList, ImmutableList immutableList2, ImmutableMap immutableMap, List list, long j, long j2) {
        this.A02 = dataFetchDisposition;
        this.A04 = enumC28011By;
        this.A05 = threadKey;
        if (enumC28011By == null && threadKey == null) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        this.A07 = threadsCollection;
        this.A09 = ImmutableList.copyOf((Collection) immutableList2);
        this.A0A = ImmutableList.copyOf((Collection) list);
        this.A08 = immutableList;
        this.A03 = folderCounts;
        this.A06 = notificationSetting;
        this.A01 = j2;
        this.A00 = j;
        this.A0C = null;
        this.A0B = immutableMap;
    }

    @NeverInline
    public static FetchThreadListResult A00(EnumC28011By enumC28011By) {
        C1OK c1ok = new C1OK();
        c1ok.A02 = DataFetchDisposition.A0I;
        c1ok.A04 = enumC28011By;
        c1ok.A05 = null;
        c1ok.A00 = -1L;
        return new FetchThreadListResult(c1ok);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FetchThreadListResult) {
                FetchThreadListResult fetchThreadListResult = (FetchThreadListResult) obj;
                if (!Objects.equal(Long.valueOf(this.A00), Long.valueOf(fetchThreadListResult.A00)) || !Objects.equal(this.A02, fetchThreadListResult.A02) || !Objects.equal(this.A04, fetchThreadListResult.A04) || !Objects.equal(this.A05, fetchThreadListResult.A05) || !Objects.equal(this.A03, fetchThreadListResult.A03) || !Objects.equal(this.A06, fetchThreadListResult.A06) || !Objects.equal(this.A08, fetchThreadListResult.A08) || !Objects.equal(Long.valueOf(this.A01), Long.valueOf(fetchThreadListResult.A01)) || !Objects.equal(this.A07, fetchThreadListResult.A07) || !Objects.equal(this.A09, fetchThreadListResult.A09) || !Objects.equal(this.A0A, fetchThreadListResult.A0A) || !Objects.equal(this.A0C, fetchThreadListResult.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A00), this.A02, this.A04, this.A05, this.A03, this.A06, this.A08, Long.valueOf(this.A01), this.A07, this.A09, this.A0A, this.A0C});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A02, i);
        EnumC28011By enumC28011By = this.A04;
        parcel.writeString(enumC28011By == null ? null : enumC28011By.dbName);
        ThreadKey threadKey = this.A05;
        parcel.writeString(threadKey == null ? null : threadKey.A0z());
        parcel.writeParcelable(this.A07, i);
        parcel.writeList(this.A09);
        parcel.writeList(this.A0A);
        parcel.writeList(this.A08);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A06, i);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        ImmutableSet immutableSet = this.A0C;
        parcel.writeList(immutableSet != null ? immutableSet.asList() : null);
        parcel.writeMap(this.A0B);
    }

    public FetchThreadListResult(C1OK c1ok) {
        DataFetchDisposition dataFetchDisposition = c1ok.A02;
        if (dataFetchDisposition != null) {
            this.A02 = dataFetchDisposition;
            EnumC28011By enumC28011By = c1ok.A04;
            this.A04 = enumC28011By;
            ThreadKey threadKey = c1ok.A05;
            this.A05 = threadKey;
            if (enumC28011By == null && threadKey == null) {
                Preconditions.checkArgument(false);
            } else {
                this.A07 = c1ok.A07;
                this.A09 = ImmutableList.copyOf((Collection) c1ok.A09);
                this.A0A = ImmutableList.copyOf((Collection) c1ok.A0C);
                this.A08 = c1ok.A08;
                this.A03 = c1ok.A03;
                this.A06 = c1ok.A06;
                this.A01 = c1ok.A01;
                this.A00 = c1ok.A00;
                this.A0C = c1ok.A0B;
                this.A0B = c1ok.A0A;
                return;
            }
        } else {
            Preconditions.checkNotNull(dataFetchDisposition);
        }
        throw C0RU.createAndThrow();
    }
}
