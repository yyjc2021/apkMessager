package com.facebook.messaging.montage.logging.storyevent;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EDQ;
import p000X.EnumC143056mU;

/* loaded from: classes7.dex */
public final class MessengerStoryViewerLoggerData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(78);
    public final long A00;
    public final EnumC143056mU A01;
    public final Long A02;
    public final Long A03;
    public final Long A04;
    public final boolean A05;

    @NeverInline
    public MessengerStoryViewerLoggerData(EnumC143056mU enumC143056mU, Long l, Long l2, Long l3, long j, boolean z) {
        C24750yX.A0G(enumC143056mU, 2);
        this.A00 = j;
        this.A01 = enumC143056mU;
        this.A04 = l;
        this.A02 = l2;
        this.A03 = l3;
        this.A05 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        C18N.A1D(parcel, this.A01);
        C18P.A0z(parcel, this.A04);
        C18P.A0z(parcel, this.A02);
        C18P.A0z(parcel, this.A03);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
