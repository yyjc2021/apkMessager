package com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EnumC182658ij;

/* loaded from: classes4.dex */
public final class CommunityRoleParticipantMetadata extends C0JW implements Parcelable {
    public final EnumC182658ij A00;
    public static final Parcelable.Creator CREATOR = new C186168pY(9);
    public static final AnonymousClass289 A01 = new AnonymousClass289(CommunityRoleParticipantMetadata.class, null);

    public CommunityRoleParticipantMetadata(EnumC182658ij enumC182658ij) {
        C24750yX.A0G(enumC182658ij, 1);
        this.A00 = enumC182658ij;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CommunityRoleParticipantMetadata) && this.A00 == ((CommunityRoleParticipantMetadata) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A00);
    }
}
