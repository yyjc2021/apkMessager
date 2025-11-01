package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC36436HSr;
import p000X.C06A;
import p000X.C48760NRu;
import p000X.ECF;

/* loaded from: classes9.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final C06A A01;
    public static final Parcelable.Creator CREATOR;
    public Bundle A00;

    static {
        C06A c06aA0E = ECF.A0E(0);
        A01 = c06aA0E;
        Integer numA0m = AbstractC36436HSr.A0m();
        c06aA0E.put("android.media.metadata.TITLE", numA0m);
        c06aA0E.put("android.media.metadata.ARTIST", numA0m);
        c06aA0E.put("android.media.metadata.DURATION", 0);
        c06aA0E.put("android.media.metadata.ALBUM", numA0m);
        c06aA0E.put("android.media.metadata.AUTHOR", numA0m);
        c06aA0E.put("android.media.metadata.WRITER", numA0m);
        c06aA0E.put("android.media.metadata.COMPOSER", numA0m);
        c06aA0E.put("android.media.metadata.COMPILATION", numA0m);
        c06aA0E.put("android.media.metadata.DATE", numA0m);
        c06aA0E.put("android.media.metadata.YEAR", 0);
        c06aA0E.put("android.media.metadata.GENRE", numA0m);
        c06aA0E.put("android.media.metadata.TRACK_NUMBER", 0);
        c06aA0E.put("android.media.metadata.NUM_TRACKS", 0);
        c06aA0E.put("android.media.metadata.DISC_NUMBER", 0);
        c06aA0E.put("android.media.metadata.ALBUM_ARTIST", numA0m);
        Integer numA0s = AbstractC22354AkF.A0s();
        c06aA0E.put("android.media.metadata.ART", numA0s);
        c06aA0E.put("android.media.metadata.ART_URI", numA0m);
        c06aA0E.put("android.media.metadata.ALBUM_ART", numA0s);
        c06aA0E.put("android.media.metadata.ALBUM_ART_URI", numA0m);
        Integer numA11 = AbstractC165607oQ.A11();
        c06aA0E.put("android.media.metadata.USER_RATING", numA11);
        c06aA0E.put("android.media.metadata.RATING", numA11);
        c06aA0E.put("android.media.metadata.DISPLAY_TITLE", numA0m);
        c06aA0E.put("android.media.metadata.DISPLAY_SUBTITLE", numA0m);
        c06aA0E.put("android.media.metadata.DISPLAY_DESCRIPTION", numA0m);
        c06aA0E.put("android.media.metadata.DISPLAY_ICON", numA0s);
        c06aA0E.put("android.media.metadata.DISPLAY_ICON_URI", numA0m);
        c06aA0E.put("android.media.metadata.MEDIA_ID", numA0m);
        c06aA0E.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c06aA0E.put("android.media.metadata.MEDIA_URI", numA0m);
        c06aA0E.put("android.media.metadata.ADVERTISEMENT", 0);
        c06aA0E.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = C48760NRu.A00(2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.A00);
    }
}
