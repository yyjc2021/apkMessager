package com.facebook.messaging.communitymessaging.invitelink.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import p000X.AbstractC165647oU;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2MT;
import p000X.C2N6;
import p000X.EBG;
import p000X.EnumC182918jA;
import p000X.FLX;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CommunityMessagingInviteLinkData implements Parcelable, EBG {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(27);
    public int A00;
    public Uri A01;
    public Uri A02;
    public FLX A03;
    public EnumC182918jA A04;
    public CommunityMessagingFbGroupType A05;
    public C2MT A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public Long A0A;
    public Long A0B;
    public Long A0C;
    public Long A0D;
    public Long A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public CommunityMessagingInviteLinkData(Uri uri, Uri uri2, FLX flx, EnumC182918jA enumC182918jA, CommunityMessagingFbGroupType communityMessagingFbGroupType, C2MT c2mt, Integer num, Integer num2, Integer num3, Long l, Long l2, Long l3, Long l4, Long l5, String str, String str2, String str3, String str4, String str5, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A0K = z;
        this.A0L = z2;
        this.A0A = l;
        this.A01 = uri;
        this.A0B = l2;
        this.A0C = l3;
        this.A02 = uri2;
        C2N6.A07(num, "communityJoinRequestStatus");
        this.A07 = num;
        C2N6.A07(num2, "communityParticipationControlRequestStatus");
        this.A08 = num2;
        this.A09 = num3;
        this.A0D = l4;
        this.A0F = str;
        this.A0G = str2;
        C2N6.A07(communityMessagingFbGroupType, "fbGroupVisibility");
        this.A05 = communityMessagingFbGroupType;
        this.A0E = l5;
        this.A04 = enumC182918jA;
        this.A0M = z3;
        this.A0N = z4;
        this.A0H = str3;
        C2N6.A07(str4, "linkHash");
        this.A0I = str4;
        C2N6.A07(flx, "linkJoinType");
        this.A03 = flx;
        this.A0O = z5;
        this.A00 = i;
        this.A06 = c2mt;
        C2N6.A07(str5, "title");
        this.A0J = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityMessagingInviteLinkData) {
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) obj;
                if (this.A0K != communityMessagingInviteLinkData.A0K || this.A0L != communityMessagingInviteLinkData.A0L || !C24750yX.areEqual(this.A0A, communityMessagingInviteLinkData.A0A) || !C24750yX.areEqual(this.A01, communityMessagingInviteLinkData.A01) || !C24750yX.areEqual(this.A0B, communityMessagingInviteLinkData.A0B) || !C24750yX.areEqual(this.A0C, communityMessagingInviteLinkData.A0C) || !C24750yX.areEqual(this.A02, communityMessagingInviteLinkData.A02) || this.A07 != communityMessagingInviteLinkData.A07 || this.A08 != communityMessagingInviteLinkData.A08 || this.A09 != communityMessagingInviteLinkData.A09 || !C24750yX.areEqual(this.A0D, communityMessagingInviteLinkData.A0D) || !C24750yX.areEqual(this.A0F, communityMessagingInviteLinkData.A0F) || !C24750yX.areEqual(this.A0G, communityMessagingInviteLinkData.A0G) || this.A05 != communityMessagingInviteLinkData.A05 || !C24750yX.areEqual(this.A0E, communityMessagingInviteLinkData.A0E) || this.A04 != communityMessagingInviteLinkData.A04 || this.A0M != communityMessagingInviteLinkData.A0M || this.A0N != communityMessagingInviteLinkData.A0N || !C24750yX.areEqual(this.A0H, communityMessagingInviteLinkData.A0H) || !C24750yX.areEqual(this.A0I, communityMessagingInviteLinkData.A0I) || this.A03 != communityMessagingInviteLinkData.A03 || this.A0O != communityMessagingInviteLinkData.A0O || this.A00 != communityMessagingInviteLinkData.A00 || this.A06 != communityMessagingInviteLinkData.A06 || !C24750yX.areEqual(this.A0J, communityMessagingInviteLinkData.A0J)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = (C2N6.A02((C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A02(C2N6.A02((C2N6.A04(this.A0E, (C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A0D, (((((C2N6.A04(this.A02, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A01, C2N6.A04(this.A0A, C2N6.A02(C2N6.A05(this.A0K), this.A0L)))))) * 31) + AbstractC165647oU.A09(this.A07)) * 31) + AbstractC165647oU.A09(this.A08)) * 31) + AbstractC165647oU.A09(this.A09)))) * 31) + AbstractC165647oU.A08(this.A05)) * 31) + AbstractC165647oU.A08(this.A04), this.A0M), this.A0N))) * 31) + AbstractC165647oU.A08(this.A03), this.A0O) * 31) + this.A00;
        C2MT c2mt = this.A06;
        return C2N6.A04(this.A0J, (iA02 * 31) + (c2mt != null ? c2mt.ordinal() : -1));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        C18P.A0z(parcel, this.A0A);
        Uri uri = this.A01;
        if (uri == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(uri, i);
        }
        C18P.A0z(parcel, this.A0B);
        C18P.A0z(parcel, this.A0C);
        Uri uri2 = this.A02;
        if (uri2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(uri2, i);
        }
        parcel.writeInt(this.A07.intValue());
        parcel.writeInt(this.A08.intValue());
        C18P.A0y(parcel, this.A09);
        C18P.A0z(parcel, this.A0D);
        C18P.A10(parcel, this.A0F);
        C18P.A10(parcel, this.A0G);
        parcel.writeInt(this.A05.ordinal());
        C18P.A0z(parcel, this.A0E);
        C18P.A0x(parcel, this.A04);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        C18P.A10(parcel, this.A0H);
        parcel.writeString(this.A0I);
        parcel.writeInt(this.A03.ordinal());
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A00);
        C18P.A0x(parcel, this.A06);
        parcel.writeString(this.A0J);
    }
}
