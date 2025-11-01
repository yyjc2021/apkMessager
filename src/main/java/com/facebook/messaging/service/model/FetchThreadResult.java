package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C51T;
import p000X.C5Sb;

/* loaded from: classes4.dex */
public final class FetchThreadResult implements Parcelable {
    public static final FetchThreadResult A0C = new FetchThreadResult(DataFetchDisposition.A0I, null, null, null, C5Sb.UNSPECIFIED, ImmutableList.m410of(), null, null, null, -1, false, false);
    public static final Parcelable.Creator CREATOR = new C186178pZ(62);
    public Map A00;
    public final long A01;
    public final DataFetchDisposition A02;
    public final MessagesCollection A03;
    public final ThreadMetadata A04;
    public final ThreadSummary A05;
    public final C5Sb A06;
    public final ImmutableList A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;

    public FetchThreadResult(Parcel parcel) {
        String string = parcel.readString();
        this.A06 = string == null ? C5Sb.UNSPECIFIED : C5Sb.valueOf(string);
        DataFetchDisposition dataFetchDisposition = (DataFetchDisposition) C18O.A07(parcel, DataFetchDisposition.class);
        this.A02 = dataFetchDisposition == null ? DataFetchDisposition.A0I : dataFetchDisposition;
        this.A05 = (ThreadSummary) C18O.A07(parcel, ThreadSummary.class);
        this.A04 = (ThreadMetadata) C18O.A07(parcel, ThreadMetadata.class);
        this.A03 = (MessagesCollection) C18O.A07(parcel, MessagesCollection.class);
        HashMap mapA0w = AnonymousClass001.A0w();
        parcel.readMap(mapA0w, Map.class.getClassLoader());
        this.A00 = ImmutableMap.copyOf((Map) mapA0w);
        this.A07 = AbstractC93764aE.A0S(C18O.A0p(parcel, User.class));
        this.A01 = parcel.readLong();
        this.A0B = C51T.A0L(parcel);
        this.A09 = parcel.readString();
        this.A08 = parcel.readString();
        this.A0A = C51T.A0L(parcel);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(FetchThreadParams fetchThreadParams, FetchThreadResult fetchThreadResult) {
        ThreadSummary threadSummary;
        boolean z;
        Preconditions.checkNotNull(fetchThreadParams);
        if (fetchThreadResult == null || (threadSummary = fetchThreadResult.A05) == null) {
            return fetchThreadParams.A00;
        }
        boolean z2 = threadSummary.A2O;
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0q(threadKey) || ThreadKey.A0m(threadKey)) {
            z = true;
        } else {
            boolean zA0o = ThreadKey.A0o(threadKey);
            z = false;
            if (zA0o) {
            }
        }
        return fetchThreadParams.A00 && !z2 && z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A06.toString());
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeMap(this.A00);
        parcel.writeList(this.A07);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A0A ? 1 : 0);
    }

    public FetchThreadResult(DataFetchDisposition dataFetchDisposition, MessagesCollection messagesCollection, ThreadMetadata threadMetadata, ThreadSummary threadSummary, C5Sb c5Sb, ImmutableList immutableList, String str, String str2, Map map, long j, boolean z, boolean z2) {
        this.A06 = c5Sb;
        if (dataFetchDisposition != null) {
            this.A02 = dataFetchDisposition;
            this.A05 = threadSummary;
            this.A04 = threadMetadata;
            this.A03 = messagesCollection;
            this.A07 = immutableList;
            this.A00 = map;
            this.A01 = j;
            this.A0B = z;
            this.A0A = z2;
            this.A09 = str;
            this.A08 = str2;
            return;
        }
        Preconditions.checkNotNull(dataFetchDisposition);
        throw C0RU.createAndThrow();
    }
}
