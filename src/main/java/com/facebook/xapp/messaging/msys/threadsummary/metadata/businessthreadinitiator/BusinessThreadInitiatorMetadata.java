package com.facebook.xapp.messaging.msys.threadsummary.metadata.businessthreadinitiator;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.InterfaceC876546f;

/* loaded from: classes2.dex */
public final class BusinessThreadInitiatorMetadata extends C0JW implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C61592qo(84);
    public final String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(BusinessThreadInitiatorMetadata.class, null);
    }

    @NeverInline
    public BusinessThreadInitiatorMetadata(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BusinessThreadInitiatorMetadata) && C24750yX.areEqual(this.A00, ((BusinessThreadInitiatorMetadata) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
