package com.facebook.xapp.messaging.feature.communitymessaging.threadinitparamsmetadata;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class MessengerCommunityThreadInitParamsMetadata implements Parcelable, MessengerCommunityThreadInitParamsMetadataSpec {
    public static final Parcelable.Creator CREATOR = new C36455HTq(44);
    public Long A00;

    @NeverInline
    public MessengerCommunityThreadInitParamsMetadata(Long l) {
        this.A00 = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MessengerCommunityThreadInitParamsMetadata) && C24750yX.areEqual(this.A00, ((MessengerCommunityThreadInitParamsMetadata) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Long l = this.A00;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
