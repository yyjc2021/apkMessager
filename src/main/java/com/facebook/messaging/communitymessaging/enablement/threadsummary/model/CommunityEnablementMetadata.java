package com.facebook.messaging.communitymessaging.enablement.threadsummary.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.EnumC50832Ma;
import p000X.InterfaceC876546f;

/* loaded from: classes2.dex */
public final class CommunityEnablementMetadata extends C0JW implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A03;
    public static final Parcelable.Creator CREATOR = new C61592qo(17);
    public final boolean A00;
    public final boolean A01;
    public final EnumC50832Ma A02;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(CommunityEnablementMetadata.class, null);
    }

    public CommunityEnablementMetadata(EnumC50832Ma enumC50832Ma, boolean z) {
        C24750yX.A0G(enumC50832Ma, 1);
        this.A02 = enumC50832Ma;
        this.A00 = z;
        this.A01 = enumC50832Ma == EnumC50832Ma.A03;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityEnablementMetadata) {
                CommunityEnablementMetadata communityEnablementMetadata = (CommunityEnablementMetadata) obj;
                if (this.A02 != communityEnablementMetadata.A02 || this.A00 != communityEnablementMetadata.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A02.hashCode() * 31) + AbstractC56782gY.A02(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A02);
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
