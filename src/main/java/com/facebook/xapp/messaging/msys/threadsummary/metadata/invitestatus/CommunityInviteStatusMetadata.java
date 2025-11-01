package com.facebook.xapp.messaging.msys.threadsummary.metadata.invitestatus;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.InterfaceC876546f;

/* loaded from: classes2.dex */
public final class CommunityInviteStatusMetadata extends C0JW implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A02;
    public static final Parcelable.Creator CREATOR = new C61592qo(86);
    public final int A00;
    public final Long A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(CommunityInviteStatusMetadata.class, null);
    }

    public CommunityInviteStatusMetadata(Long l, int i) {
        this.A00 = i;
        this.A01 = l;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityInviteStatusMetadata) {
                CommunityInviteStatusMetadata communityInviteStatusMetadata = (CommunityInviteStatusMetadata) obj;
                if (this.A00 != communityInviteStatusMetadata.A00 || !C24750yX.areEqual(this.A01, communityInviteStatusMetadata.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00 * 31;
        Long l = this.A01;
        return i + (l == null ? 0 : l.hashCode());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
