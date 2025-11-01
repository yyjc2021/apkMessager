package com.facebook.xapp.messaging.aibot.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class PhotoPromptMetadata extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(30);
    public final Photo A00;

    public PhotoPromptMetadata(Photo photo) {
        C24750yX.A0G(photo, 1);
        this.A00 = photo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof PhotoPromptMetadata) && C24750yX.areEqual(this.A00, ((PhotoPromptMetadata) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
