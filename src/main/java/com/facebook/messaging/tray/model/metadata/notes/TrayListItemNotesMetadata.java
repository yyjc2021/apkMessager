package com.facebook.messaging.tray.model.metadata.notes;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.presence.api.model.Note;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class TrayListItemNotesMetadata extends C0JW implements Parcelable {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C61592qo(64);
    public final Note A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(TrayListItemNotesMetadata.class, null);
    }

    public TrayListItemNotesMetadata(Note note) {
        C24750yX.A0G(note, 1);
        this.A00 = note;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof TrayListItemNotesMetadata) && C24750yX.areEqual(this.A00, ((TrayListItemNotesMetadata) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TrayListItemNotesMetadata(note=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
