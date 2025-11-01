package com.facebook.messaging.media.viewer.sharedalbum.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC22358AkJ;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes6.dex */
public final class SharedAlbumMediaViewerArgs extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(5);
    public long A00;
    public String A01;
    public List A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SharedAlbumMediaViewerArgs) {
                SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs = (SharedAlbumMediaViewerArgs) obj;
                if (this.A00 != sharedAlbumMediaViewerArgs.A00 || !C24750yX.areEqual(this.A01, sharedAlbumMediaViewerArgs.A01) || !C24750yX.areEqual(this.A02, sharedAlbumMediaViewerArgs.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass001.A04(this.A01, AbstractC22358AkJ.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A01);
        parcel.writeStringList(this.A02);
    }
}
