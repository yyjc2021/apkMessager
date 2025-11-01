package com.facebook.ipc.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import java.util.Arrays;
import java.util.Locale;
import p000X.AbstractC44811L6q;
import p000X.AbstractC50866Og1;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C54143QqF;
import p000X.QlH;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class MediaItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(85);
    public MediaData A00;

    public MediaItem(MediaData mediaData) {
        C24750yX.A0G(mediaData, 1);
        this.A00 = mediaData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final MediaItem A00(String str) {
        MediaData mediaData = this.A00;
        C24750yX.A0G(mediaData, 0);
        QlH qlH = new QlH(mediaData);
        qlH.A0S = "CAMERA";
        qlH.A0L = "CAPTURED";
        qlH.A0K = str;
        return AbstractC50866Og1.A0S(qlH);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MediaItem) && C24750yX.areEqual(((MediaItem) obj).A00.f3526id, this.A00.f3526id);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00.A05()});
    }

    public String toString() {
        return C18N.A0x(Locale.US, "MediaItem(%s)", AbstractC44811L6q.A1a(this.A00.toString(), 1));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
