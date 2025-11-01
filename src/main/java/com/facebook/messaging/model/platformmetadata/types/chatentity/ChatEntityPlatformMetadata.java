package com.facebook.messaging.model.platformmetadata.types.chatentity;

import android.os.Parcel;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import p000X.C187718sP;
import p000X.C24750yX;
import p000X.InterfaceC165127nN;

/* loaded from: classes5.dex */
public final class ChatEntityPlatformMetadata extends PlatformMetadata {
    public static final InterfaceC165127nN CREATOR = new C187718sP(1);
    public MessagePlatformChatEntity A00;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
