package com.facebook.messaging.threadview.initparams.metadataprovider.rtc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class RtcMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A06;
    public static final Parcelable.Creator CREATOR = new C186178pZ(67);
    public String A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A06 = new AnonymousClass289(RtcMetadata.class, null);
    }

    @NeverInline
    public RtcMetadata(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A05 = z;
        this.A02 = z2;
        this.A04 = z3;
        this.A00 = str;
        this.A03 = z4;
        this.A01 = z5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RtcMetadata) {
                RtcMetadata rtcMetadata = (RtcMetadata) obj;
                if (this.A05 != rtcMetadata.A05 || this.A02 != rtcMetadata.A02 || this.A04 != rtcMetadata.A04 || !C24750yX.areEqual(this.A00, rtcMetadata.A00) || this.A03 != rtcMetadata.A03 || this.A01 != rtcMetadata.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = ((((AbstractC56782gY.A02(this.A05) * 31) + AbstractC56782gY.A02(this.A02)) * 31) + AbstractC56782gY.A02(this.A04)) * 31;
        String str = this.A00;
        return ((((iA02 + (str == null ? 0 : str.hashCode())) * 31) + AbstractC56782gY.A02(this.A03)) * 31) + AbstractC56782gY.A02(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
