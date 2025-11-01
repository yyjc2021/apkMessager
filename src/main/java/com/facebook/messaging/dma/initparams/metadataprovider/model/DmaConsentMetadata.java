package com.facebook.messaging.dma.initparams.metadataprovider.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class DmaConsentMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A04;
    public static final Parcelable.Creator CREATOR = new C186178pZ(23);
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A04 = new AnonymousClass289(DmaConsentMetadata.class, null);
    }

    public DmaConsentMetadata(boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = z;
        this.A00 = z2;
        this.A02 = z3;
        this.A03 = z4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DmaConsentMetadata) {
                DmaConsentMetadata dmaConsentMetadata = (DmaConsentMetadata) obj;
                if (this.A01 != dmaConsentMetadata.A01 || this.A00 != dmaConsentMetadata.A00 || this.A02 != dmaConsentMetadata.A02 || this.A03 != dmaConsentMetadata.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((AbstractC56782gY.A02(this.A01) * 31) + AbstractC56782gY.A02(this.A00)) * 31) + AbstractC56782gY.A02(this.A02)) * 31) + AbstractC56782gY.A02(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
