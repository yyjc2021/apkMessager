package com.facebook.messaging.tray.model.metadata.memories;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.memories.model.MemoriesTrayPogModel;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class TrayListItemMemoriesMetadata extends C0JW implements Parcelable {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C4M6(16);
    public MemoriesTrayPogModel A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(TrayListItemMemoriesMetadata.class, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof TrayListItemMemoriesMetadata) && C24750yX.areEqual(this.A00, ((TrayListItemMemoriesMetadata) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TrayListItemMemoriesMetadata(memoriesViewModel=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
