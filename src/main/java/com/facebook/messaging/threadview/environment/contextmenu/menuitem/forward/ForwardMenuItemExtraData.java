package com.facebook.messaging.threadview.environment.contextmenu.menuitem.forward;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.attachments.ImageAttachmentData;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class ForwardMenuItemExtraData implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(77);
    public ImageAttachmentData A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
