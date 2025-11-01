package com.facebook.messaging.tray.model.metadata.ranklogging;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class TrayListItemRankLoggingMetadata extends C0JW implements Parcelable {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C4M6(17);
    public final RankingLoggingItem A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(TrayListItemRankLoggingMetadata.class, null);
    }

    @NeverInline
    public TrayListItemRankLoggingMetadata(RankingLoggingItem rankingLoggingItem) {
        C24750yX.A0G(rankingLoggingItem, 1);
        this.A00 = rankingLoggingItem;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof TrayListItemRankLoggingMetadata) && C24750yX.areEqual(this.A00, ((TrayListItemRankLoggingMetadata) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TrayListItemRankLoggingMetadata(rankLoggingItem=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
