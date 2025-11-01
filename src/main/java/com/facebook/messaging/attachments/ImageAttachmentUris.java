package com.facebook.messaging.attachments;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.C0RU;
import p000X.C131126Ev;
import p000X.C186178pZ;

/* loaded from: classes4.dex */
public final class ImageAttachmentUris implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(12);
    public final Uri A00;
    public final Uri A01;
    public final Uri A02;
    public final Uri A03;
    public final Uri A04;
    public final Uri A05;

    @NeverInline
    public ImageAttachmentUris(C131126Ev c131126Ev) {
        Uri uri = c131126Ev.A02;
        if (uri == null) {
            Preconditions.checkNotNull(uri);
            throw C0RU.createAndThrow();
        }
        this.A02 = uri;
        this.A04 = c131126Ev.A04;
        this.A03 = c131126Ev.A03;
        this.A01 = c131126Ev.A01;
        this.A00 = c131126Ev.A00;
        this.A05 = c131126Ev.A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ImageAttachmentUris)) {
            return false;
        }
        ImageAttachmentUris imageAttachmentUris = (ImageAttachmentUris) obj;
        return Objects.equal(this.A02, imageAttachmentUris.A02) && Objects.equal(this.A04, imageAttachmentUris.A04) && Objects.equal(this.A03, imageAttachmentUris.A03) && Objects.equal(this.A01, imageAttachmentUris.A01) && Objects.equal(this.A00, imageAttachmentUris.A00) && Objects.equal(this.A05, imageAttachmentUris.A05);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A04, this.A03, this.A01, this.A05});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A05, i);
    }

    public ImageAttachmentUris(Parcel parcel) {
        Parcelable parcelable = parcel.readParcelable(null);
        Preconditions.checkNotNull(parcelable);
        this.A02 = (Uri) parcelable;
        this.A04 = (Uri) parcel.readParcelable(null);
        this.A03 = (Uri) parcel.readParcelable(null);
        this.A01 = (Uri) parcel.readParcelable(null);
        this.A00 = (Uri) parcel.readParcelable(null);
        this.A05 = (Uri) parcel.readParcelable(null);
    }

    public ImageAttachmentUris(Uri uri) {
        Preconditions.checkNotNull(uri);
        this.A02 = uri;
        this.A04 = null;
        this.A03 = null;
        this.A01 = null;
        this.A00 = null;
        this.A05 = null;
    }
}
