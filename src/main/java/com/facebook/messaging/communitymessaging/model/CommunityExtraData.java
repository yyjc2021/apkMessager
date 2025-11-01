package com.facebook.messaging.communitymessaging.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.EnumC182918jA;

/* loaded from: classes6.dex */
public final class CommunityExtraData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(34);
    public final long A00;
    public final EnumC182918jA A01;
    public final CommunityMessagingCommunityType A02;
    public final Boolean A03;
    public final Integer A04;
    public final Long A05;
    public final String A06;
    public final String A07;
    public final Boolean A08;

    public CommunityExtraData(EnumC182918jA enumC182918jA, CommunityMessagingCommunityType communityMessagingCommunityType, Boolean bool, Boolean bool2, Integer num, Long l, String str, String str2, long j) {
        C24750yX.A0G(str, 1);
        this.A07 = str;
        this.A00 = j;
        this.A05 = l;
        this.A03 = bool;
        this.A06 = str2;
        this.A04 = num;
        this.A01 = enumC182918jA;
        this.A08 = bool2;
        this.A02 = communityMessagingCommunityType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityExtraData) {
                CommunityExtraData communityExtraData = (CommunityExtraData) obj;
                if (!C24750yX.areEqual(this.A07, communityExtraData.A07) || this.A00 != communityExtraData.A00 || !C24750yX.areEqual(this.A05, communityExtraData.A05) || !C24750yX.areEqual(this.A03, communityExtraData.A03) || !C24750yX.areEqual(this.A06, communityExtraData.A06) || !C24750yX.areEqual(this.A04, communityExtraData.A04) || this.A01 != communityExtraData.A01 || !C24750yX.areEqual(this.A08, communityExtraData.A08) || this.A02 != communityExtraData.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A07)) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A07);
        parcel.writeLong(this.A00);
        C18P.A0z(parcel, this.A05);
        AbstractC93764aE.A0o(parcel, this.A03);
        parcel.writeString(this.A06);
        C18P.A0y(parcel, this.A04);
        EnumC182918jA enumC182918jA = this.A01;
        if (enumC182918jA == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC182918jA);
        }
        AbstractC93764aE.A0o(parcel, this.A08);
        CommunityMessagingCommunityType communityMessagingCommunityType = this.A02;
        if (communityMessagingCommunityType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            communityMessagingCommunityType.writeToParcel(parcel, i);
        }
    }
}
