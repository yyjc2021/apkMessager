package com.facebook.messaging.sharedalbum.notifications;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.push.constants.PushProperty;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class MessengerSharedAlbumReactionNotification extends MessengerSharedAlbumNotification {
    public static final Parcelable.Creator CREATOR = GUZ.A01(40);
    public ThreadKey A00;
    public PushProperty A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A04 ? 1 : 0);
    }
}
