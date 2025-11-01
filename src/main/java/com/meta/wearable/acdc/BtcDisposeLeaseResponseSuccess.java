package com.meta.wearable.acdc;

import android.os.Parcelable;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.LB8;

/* loaded from: classes8.dex */
public class BtcDisposeLeaseResponseSuccess extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(BtcDisposeLeaseResponseSuccess.class);

    @SafeParcelable.Field(1)
    public String leaseId;

    public BtcDisposeLeaseResponseSuccess(String str) {
        this.leaseId = str;
    }

    public BtcDisposeLeaseResponseSuccess() {
    }
}
