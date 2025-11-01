package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(1);
    public Bitmap A00;
    public MediaDescription A01;
    public Uri A02;
    public Uri A03;
    public Bundle A04;
    public CharSequence A05;
    public CharSequence A06;
    public CharSequence A07;
    public String A08;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((Object) this.A07);
        sbA0k.append(", ");
        sbA0k.append((Object) this.A06);
        sbA0k.append(", ");
        return AnonymousClass001.A0b(this.A05, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescriptionBuild = this.A01;
        if (mediaDescriptionBuild == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.A08);
            builder.setTitle(this.A07);
            builder.setSubtitle(this.A06);
            builder.setDescription(this.A05);
            builder.setIconBitmap(this.A00);
            builder.setIconUri(this.A02);
            builder.setExtras(this.A04);
            builder.setMediaUri(this.A03);
            mediaDescriptionBuild = builder.build();
            this.A01 = mediaDescriptionBuild;
        }
        mediaDescriptionBuild.writeToParcel(parcel, i);
    }
}
