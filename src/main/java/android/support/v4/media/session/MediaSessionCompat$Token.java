package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(6);
    public Object A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaSessionCompat$Token) {
                Object obj2 = this.A00;
                Object obj3 = ((MediaSessionCompat$Token) obj).A00;
                if (obj2 == null) {
                    if (obj3 == null) {
                    }
                } else if (obj3 != null) {
                    return obj2.equals(obj3);
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((Parcelable) this.A00, i);
    }
}
