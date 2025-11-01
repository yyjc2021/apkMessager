package com.facebook.messaging.model.platformmetadata.types.marketplace;

import android.os.Parcel;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import p000X.AbstractC38141kx;
import p000X.C187718sP;
import p000X.C24750yX;
import p000X.C77863jZ;
import p000X.EnumC113895Vy;
import p000X.InterfaceC165127nN;

/* loaded from: classes4.dex */
public final class MarketplaceTabPlatformMetadata extends PlatformMetadata {
    public static final InterfaceC165127nN CREATOR = new C187718sP(2);
    public boolean A00;

    @Override // com.facebook.messaging.model.platformmetadata.common.PlatformMetadata
    public EnumC113895Vy A00() {
        return EnumC113895Vy.A07;
    }

    @Override // com.facebook.messaging.model.platformmetadata.common.PlatformMetadata
    public AbstractC38141kx A01() {
        C77863jZ c77863jZA00 = C77863jZ.A00(this.A00);
        C24750yX.A0C(c77863jZA00);
        return c77863jZA00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeByte(this.A00 ? (byte) 1 : (byte) 0);
    }
}
