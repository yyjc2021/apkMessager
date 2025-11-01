package com.facebook.xapp.messaging.threadview.model.inlineentity;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.threadview.model.inlineentity.intf.InlineEntity;
import p000X.AbstractC22360AkL;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class UndefinedEntity implements InlineEntity {
    public static final UndefinedEntity A00 = new UndefinedEntity();
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(72);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0y(parcel);
    }
}
