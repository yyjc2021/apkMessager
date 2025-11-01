package com.facebook.messaging.inbox.units;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class InboxLoggingExtra implements Parcelable {
    public static final C4M6 CREATOR = new C4M6(9);
    public final RankingLoggingItem A00;
    public final UnifiedPresenceViewLoggerItem A01;

    public InboxLoggingExtra(Parcel parcel) {
        this.A01 = (UnifiedPresenceViewLoggerItem) C18O.A07(parcel, UnifiedPresenceViewLoggerItem.class);
        this.A00 = (RankingLoggingItem) C18O.A07(parcel, RankingLoggingItem.class);
    }

    public InboxLoggingExtra(RankingLoggingItem rankingLoggingItem, UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem) {
        this.A01 = unifiedPresenceViewLoggerItem;
        this.A00 = rankingLoggingItem;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
    }
}
