package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(3);
    public float A00;
    public int A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.A01;
    }

    public String toString() {
        int i = this.A01;
        float f = this.A00;
        return AbstractC10760Rg.A0F(i, "Rating:style=", " rating=", f < 0.0f ? "unrated" : String.valueOf(f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeFloat(this.A00);
    }
}
