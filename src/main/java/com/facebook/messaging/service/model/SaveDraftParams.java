package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class SaveDraftParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(17);
    public MessageDraft A00;
    public ThreadKey A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
    }
}
