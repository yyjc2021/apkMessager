package com.facebook.messaging.communitymessaging.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CQ;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C5SY;
import p000X.ECE;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Member implements Parcelable {
    public static volatile C1CQ A0S;
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(38);
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public C5SY A05;
    public C1CQ A06;
    public Integer A07;
    public Long A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public Set A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    public Member(C5SY c5sy, C1CQ c1cq, Integer num, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Set set, int i, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.A08 = l;
        this.A09 = str;
        this.A07 = num;
        this.A0I = z;
        this.A01 = j;
        this.A02 = j2;
        this.A03 = j3;
        C2N6.A07(str2, "firstName");
        this.A0A = str2;
        this.A06 = c1cq;
        this.A0J = z2;
        this.A0K = z3;
        this.A0L = z4;
        this.A0M = z5;
        this.A0N = z6;
        this.A0O = z7;
        this.A0P = z8;
        this.A0Q = z9;
        this.A0R = z10;
        this.A04 = j4;
        C2N6.A07(str3, "name");
        this.A0B = str3;
        C2N6.A07(str4, "nickname");
        this.A0C = str4;
        C2N6.A07(str5, "profilePicUrl");
        this.A0D = str5;
        this.A0E = str6;
        this.A00 = i;
        this.A0F = str7;
        C2N6.A07(str8, "username");
        this.A0G = str8;
        this.A05 = c5sy;
        this.A0H = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public C1CQ A00() {
        if (this.A0H.contains("friendshipStatus")) {
            return this.A06;
        }
        if (A0S == null) {
            synchronized (this) {
                if (A0S == null) {
                    A0S = C1CQ.UNKNOWN;
                }
            }
        }
        return A0S;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Member) {
                Member member = (Member) obj;
                if (!C24750yX.areEqual(this.A08, member.A08) || !C24750yX.areEqual(this.A09, member.A09) || !C24750yX.areEqual(this.A07, member.A07) || this.A0I != member.A0I || this.A01 != member.A01 || this.A02 != member.A02 || this.A03 != member.A03 || !C24750yX.areEqual(this.A0A, member.A0A) || A00() != member.A00() || this.A0J != member.A0J || this.A0K != member.A0K || this.A0L != member.A0L || this.A0M != member.A0M || this.A0N != member.A0N || this.A0O != member.A0O || this.A0P != member.A0P || this.A0Q != member.A0Q || this.A0R != member.A0R || this.A04 != member.A04 || !C24750yX.areEqual(this.A0B, member.A0B) || !C24750yX.areEqual(this.A0C, member.A0C) || !C24750yX.areEqual(this.A0D, member.A0D) || !C24750yX.areEqual(this.A0E, member.A0E) || this.A00 != member.A00 || !C24750yX.areEqual(this.A0F, member.A0F) || !C24750yX.areEqual(this.A0G, member.A0G) || this.A05 != member.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0G, C2N6.A04(this.A0F, (C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A01(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A0A, C2N6.A01(C2N6.A01(C2N6.A01(C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A09, C2N6.A03(this.A08))), this.A0I), this.A01), this.A02), this.A03)) * 31) + AbstractC165647oU.A08(A00()), this.A0J), this.A0K), this.A0L), this.A0M), this.A0N), this.A0O), this.A0P), this.A0Q), this.A0R), this.A04))))) * 31) + this.A00));
        C5SY c5sy = this.A05;
        return (iA04 * 31) + (c5sy != null ? c5sy.ordinal() : -1);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Member{badgeId=");
        sbA0k.append(this.A08);
        sbA0k.append(", badgeTitle=");
        sbA0k.append(this.A09);
        sbA0k.append(", badgeType=");
        sbA0k.append(this.A07);
        sbA0k.append(", canAddDirectlyToCommunity=");
        sbA0k.append(this.A0I);
        sbA0k.append(", channelBadge=");
        sbA0k.append(this.A01);
        sbA0k.append(ECE.A00(224));
        sbA0k.append(this.A02);
        sbA0k.append(", contactId=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC165597oP.A00(59));
        sbA0k.append(this.A0A);
        sbA0k.append(", friendshipStatus=");
        sbA0k.append(A00());
        sbA0k.append(", hasPendingAdminInvite=");
        sbA0k.append(this.A0J);
        sbA0k.append(", isAdmin=");
        sbA0k.append(this.A0K);
        sbA0k.append(", isBlocked=");
        sbA0k.append(this.A0L);
        sbA0k.append(", isBlockedFromCommunity=");
        sbA0k.append(this.A0M);
        sbA0k.append(", isCommunityMember=");
        sbA0k.append(this.A0N);
        sbA0k.append(", isEligibleForCMInvite=");
        sbA0k.append(this.A0O);
        sbA0k.append(", isModerator=");
        sbA0k.append(this.A0P);
        sbA0k.append(", isMuted=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", isPage=");
        sbA0k.append(this.A0R);
        sbA0k.append(", memberActionsCapability=");
        sbA0k.append(this.A04);
        sbA0k.append(", name=");
        sbA0k.append(this.A0B);
        sbA0k.append(", nickname=");
        sbA0k.append(this.A0C);
        sbA0k.append(", profilePicUrl=");
        sbA0k.append(this.A0D);
        sbA0k.append(", serverDataSourceType=");
        sbA0k.append(this.A0E);
        sbA0k.append(", source=");
        sbA0k.append(this.A00);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A0F);
        sbA0k.append(ECE.A00(21));
        sbA0k.append(this.A0G);
        sbA0k.append(", visibleThreadRole=");
        return AbstractC165637oT.A0v(this.A05, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0z(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A0y(parcel, this.A07);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A03);
        parcel.writeString(this.A0A);
        C18P.A0x(parcel, this.A06);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeLong(this.A04);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        C18P.A10(parcel, this.A0E);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0G);
        C18P.A0x(parcel, this.A05);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0H);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
