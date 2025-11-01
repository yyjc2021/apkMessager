package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(0);
    public int A00;
    public MediaDescriptionCompat A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("MediaItem{");
        sbA0o.append("mFlags=");
        sbA0o.append(this.A00);
        sbA0o.append(", mDescription=");
        sbA0o.append(this.A01);
        return AnonymousClass001.A0f(sbA0o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        this.A01.writeToParcel(parcel, i);
    }
}
