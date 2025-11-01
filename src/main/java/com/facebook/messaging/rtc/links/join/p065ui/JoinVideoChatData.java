package com.facebook.messaging.rtc.links.join.p065ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.rtc.interfaces.LinkLogMetadata;
import com.facebook.rtc.interfaces.RtcCallVideoOptions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class JoinVideoChatData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(61);
    public LinkLogMetadata A00;
    public RtcCallVideoOptions A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public Integer A04;
    public Integer A05;
    public Long A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JoinVideoChatData) {
                JoinVideoChatData joinVideoChatData = (JoinVideoChatData) obj;
                if (!C24750yX.areEqual(this.A08, joinVideoChatData.A08) || !C24750yX.areEqual(this.A09, joinVideoChatData.A09) || !C24750yX.areEqual(this.A05, joinVideoChatData.A05) || this.A0A != joinVideoChatData.A0A || this.A0D != joinVideoChatData.A0D || !C24750yX.areEqual(this.A01, joinVideoChatData.A01) || this.A0B != joinVideoChatData.A0B || this.A0C != joinVideoChatData.A0C || !C24750yX.areEqual(this.A02, joinVideoChatData.A02) || !C24750yX.areEqual(this.A04, joinVideoChatData.A04) || !C24750yX.areEqual(this.A00, joinVideoChatData.A00) || !C24750yX.areEqual(this.A03, joinVideoChatData.A03) || !C24750yX.areEqual(this.A06, joinVideoChatData.A06) || !C24750yX.areEqual(this.A07, joinVideoChatData.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01(((((C18P.A05(this.A08) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A05)) * 31, this.A0A), this.A0D)), this.A0B), this.A0C) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AbstractC93734aB.A04(this.A07);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        C18P.A0y(parcel, this.A05);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeSerializable(this.A02);
        C18P.A0y(parcel, this.A04);
        parcel.writeParcelable(this.A00, i);
        parcel.writeSerializable(this.A03);
        C18P.A0z(parcel, this.A06);
        parcel.writeString(this.A07);
    }
}
