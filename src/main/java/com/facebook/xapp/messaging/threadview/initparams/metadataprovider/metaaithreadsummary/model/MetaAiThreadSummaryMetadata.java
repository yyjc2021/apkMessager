package com.facebook.xapp.messaging.threadview.initparams.metadataprovider.metaaithreadsummary.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C18O;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MetaAiThreadSummaryMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A02;
    public static final Parcelable.Creator CREATOR = new C186168pY(22);
    public int A00;
    public long A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(MetaAiThreadSummaryMetadata.class, null);
    }

    @NeverInline
    public MetaAiThreadSummaryMetadata(long j, int i) {
        this.A01 = j;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiThreadSummaryMetadata) {
                MetaAiThreadSummaryMetadata metaAiThreadSummaryMetadata = (MetaAiThreadSummaryMetadata) obj;
                if (this.A01 != metaAiThreadSummaryMetadata.A01 || this.A00 != metaAiThreadSummaryMetadata.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18O.A00(this.A01) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A00);
    }
}
