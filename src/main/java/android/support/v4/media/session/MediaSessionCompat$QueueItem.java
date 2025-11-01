package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import p000X.AnonymousClass001;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(4);
    public long A00;
    public MediaDescriptionCompat A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaSession.QueueItem {Description=");
        sbA0k.append(this.A01);
        sbA0k.append(", Id=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(" }", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        this.A01.writeToParcel(parcel, i);
        parcel.writeLong(this.A00);
    }
}
