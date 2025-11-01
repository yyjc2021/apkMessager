package com.facebook.messaging.communitymessaging.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C31739Ere;

/* loaded from: classes7.dex */
public final class ChannelMember extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C22441Alg(31);
    public Boolean A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final Member A05;
    public final C31739Ere A06;
    public final boolean A07;

    public ChannelMember(Member member, C31739Ere c31739Ere, Boolean bool, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(str, 4);
        this.A05 = member;
        this.A06 = c31739Ere;
        this.A07 = z;
        this.A01 = str;
        this.A03 = z2;
        this.A02 = z3;
        this.A04 = z4;
        this.A00 = bool;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChannelMember) {
                ChannelMember channelMember = (ChannelMember) obj;
                if (!C24750yX.areEqual(this.A05, channelMember.A05) || !C24750yX.areEqual(this.A06, channelMember.A06) || this.A07 != channelMember.A07 || !C24750yX.areEqual(this.A01, channelMember.A01) || this.A03 != channelMember.A03 || this.A02 != channelMember.A02 || this.A04 != channelMember.A04 || !C24750yX.areEqual(this.A00, channelMember.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass001.A04(this.A01, AbstractC56782gY.A01(((AnonymousClass001.A00(this.A05) * 31) + AnonymousClass001.A00(this.A06)) * 31, this.A07)), this.A03), this.A02), this.A04) + AbstractC93734aB.A02(this.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBooleanValue;
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A05, i);
        parcel.writeValue(this.A06);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        Boolean bool = this.A00;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            parcel.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        parcel.writeInt(iBooleanValue);
    }
}
