package com.facebook.messaging.model.platformmetadata.types.quickreply;

import android.os.Parcel;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import p000X.C187718sP;
import p000X.InterfaceC165127nN;

/* loaded from: classes5.dex */
public final class QuickReplyAdTypePlatformMetadata extends PlatformMetadata {
    public static final InterfaceC165127nN CREATOR = new C187718sP(6);
    public final String A00;

    public QuickReplyAdTypePlatformMetadata(Parcel parcel) {
        this.A00 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }

    public QuickReplyAdTypePlatformMetadata(String str) {
        this.A00 = str;
    }
}
