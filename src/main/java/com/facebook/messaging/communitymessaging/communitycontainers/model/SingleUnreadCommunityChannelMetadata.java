package com.facebook.messaging.communitymessaging.communitycontainers.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.InterfaceC876546f;

/* loaded from: classes2.dex */
public final class SingleUnreadCommunityChannelMetadata extends C0JW implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C61592qo(15);
    public final ThreadSummary A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(SingleUnreadCommunityChannelMetadata.class, "SingleUnreadCommunityChannelMetadata");
    }

    @NeverInline
    public SingleUnreadCommunityChannelMetadata(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 1);
        this.A00 = threadSummary;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof SingleUnreadCommunityChannelMetadata) && C24750yX.areEqual(this.A00, ((SingleUnreadCommunityChannelMetadata) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SingleUnreadCommunityChannelMetadata(singleUnreadCommunityChannelThreadSummary=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
