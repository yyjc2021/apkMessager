package com.facebook.messaging.communitymessaging.selectivesync.threadlist.eventhandler;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.EnumC28201Db;

/* loaded from: classes2.dex */
public final class SelectiveSyncThreadListHandler$SavedSyncStateData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(19);
    public final long A00;
    public final Map A01;

    public SelectiveSyncThreadListHandler$SavedSyncStateData(Map map, long j) {
        this.A00 = j;
        this.A01 = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SavedSyncStateData(stateSaveTimeMs: ");
        sbA0k.append(this.A00);
        sbA0k.append(", stateMap=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        Map map = this.A01;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            C18N.A1D(parcel, (EnumC28201Db) entry.getKey());
            parcel.writeLong(AnonymousClass001.A07(entry.getValue()));
        }
    }
}
