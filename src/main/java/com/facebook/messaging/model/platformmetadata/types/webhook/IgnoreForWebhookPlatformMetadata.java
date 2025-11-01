package com.facebook.messaging.model.platformmetadata.types.webhook;

import android.os.Parcel;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import dalvik.annotation.optimization.NeverInline;
import p000X.C187718sP;
import p000X.InterfaceC165127nN;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class IgnoreForWebhookPlatformMetadata extends PlatformMetadata {
    public static final InterfaceC165127nN CREATOR = new C187718sP(8);
    public boolean A00;

    @NeverInline
    public IgnoreForWebhookPlatformMetadata(boolean z) {
        this.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.A00 ? (byte) 1 : (byte) 0);
    }
}
