package com.facebook.messaging.communitymessaging.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EnumC22730Aqb;
import p000X.EnumC50832Ma;
import p000X.EnumC50842Md;

/* loaded from: classes6.dex */
public final class Community implements Parcelable {
    public static volatile EnumC22730Aqb A0j;
    public static volatile CommunityNewBadgeStatus A0k;
    public static volatile MemberRequestApprovalSetting A0l;
    public static volatile Integer A0m;
    public static volatile Integer A0n;
    public static volatile Integer A0o;
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(32);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final long A0D;
    public final long A0E;
    public final long A0F;
    public final long A0G;
    public final long A0H;
    public final long A0I;
    public final CommunityMessagingCommunityType A0J;
    public final EnumC50832Ma A0K;
    public final CommunityMessagingFbGroupType A0L;
    public final EnumC50842Md A0M;
    public final Boolean A0N;
    public final Boolean A0O;
    public final Long A0P;
    public final Long A0Q;
    public final String A0R;
    public final String A0S;
    public final String A0T;
    public final String A0U;
    public final String A0V;
    public final String A0W;
    public final String A0X;
    public final String A0Y;
    public final String A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final EnumC22730Aqb A0c;
    public final CommunityNewBadgeStatus A0d;
    public final MemberRequestApprovalSetting A0e;
    public final Integer A0f;
    public final Integer A0g;
    public final Integer A0h;
    public final Set A0i;

    public Community(EnumC22730Aqb enumC22730Aqb, CommunityMessagingCommunityType communityMessagingCommunityType, EnumC50832Ma enumC50832Ma, CommunityMessagingFbGroupType communityMessagingFbGroupType, EnumC50842Md enumC50842Md, CommunityNewBadgeStatus communityNewBadgeStatus, MemberRequestApprovalSetting memberRequestApprovalSetting, Boolean bool, Boolean bool2, Integer num, Integer num2, Integer num3, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Set set, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2) {
        this.A00 = i;
        this.A01 = i2;
        this.A0f = num;
        this.A02 = i3;
        this.A0c = enumC22730Aqb;
        this.A0d = communityNewBadgeStatus;
        this.A0J = communityMessagingCommunityType;
        String str9 = "description";
        String str10 = str;
        if (str != null) {
            this.A0R = str10;
            this.A03 = i4;
            this.A0S = str2;
            this.A0P = l;
            this.A0K = enumC50832Ma;
            this.A0L = communityMessagingFbGroupType;
            this.A0T = str3;
            this.A0g = num2;
            this.A0N = bool;
            this.A0O = bool2;
            this.A0U = str4;
            this.A04 = i5;
            this.A0V = str5;
            this.A05 = i6;
            this.A0D = j;
            this.A0a = z;
            this.A0b = z2;
            this.A0E = 0L;
            this.A06 = i7;
            this.A07 = i8;
            this.A0e = memberRequestApprovalSetting;
            this.A0W = str6;
            this.A0F = j2;
            this.A08 = i9;
            this.A0h = num3;
            this.A09 = i10;
            this.A0A = i11;
            this.A0B = i12;
            str9 = "profilePicUrl";
            str10 = str7;
            if (str7 != null) {
                this.A0X = str10;
                this.A0G = j3;
                this.A0Q = l2;
                this.A0Y = "";
                this.A0Z = str8;
                this.A0M = enumC50842Md;
                this.A0H = j4;
                this.A0I = j5;
                this.A0C = i13;
                this.A0i = Collections.unmodifiableSet(set);
                return;
            }
        }
        C2N6.A07(str10, str9);
        throw C0RU.createAndThrow();
    }

    public Community(Parcel parcel) {
        AbstractC22353AkE.A1T(this);
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0f = null;
        } else {
            this.A0f = AbstractC22359AkK.A0u(parcel, 2);
        }
        this.A02 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0c = null;
        } else {
            this.A0c = EnumC22730Aqb.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0d = null;
        } else {
            this.A0d = CommunityNewBadgeStatus.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0J = null;
        } else {
            this.A0J = CommunityMessagingCommunityType.values()[parcel.readInt()];
        }
        this.A0R = parcel.readString();
        this.A03 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0S = null;
        } else {
            this.A0S = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0P = null;
        } else {
            this.A0P = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0K = null;
        } else {
            this.A0K = EnumC50832Ma.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0L = null;
        } else {
            this.A0L = CommunityMessagingFbGroupType.values()[parcel.readInt()];
        }
        this.A0T = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A0g = null;
        } else {
            this.A0g = AbstractC22359AkK.A0u(parcel, 3);
        }
        int iA02 = 0;
        if (parcel.readInt() == 0) {
            this.A0N = null;
        } else {
            this.A0N = Boolean.valueOf(C18P.A1T(parcel));
        }
        if (parcel.readInt() == 0) {
            this.A0O = null;
        } else {
            this.A0O = Boolean.valueOf(C18P.A1T(parcel));
        }
        this.A0U = parcel.readString();
        this.A04 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0V = null;
        } else {
            this.A0V = parcel.readString();
        }
        this.A05 = parcel.readInt();
        this.A0D = parcel.readLong();
        this.A0a = C18P.A1T(parcel);
        this.A0b = parcel.readInt() == 1;
        this.A0E = parcel.readLong();
        this.A06 = parcel.readInt();
        this.A07 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0e = null;
        } else {
            this.A0e = MemberRequestApprovalSetting.values()[parcel.readInt()];
        }
        this.A0W = parcel.readString();
        this.A0F = parcel.readLong();
        this.A08 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0h = null;
        } else {
            this.A0h = AbstractC22359AkK.A0u(parcel, 2);
        }
        this.A09 = parcel.readInt();
        this.A0A = parcel.readInt();
        this.A0B = parcel.readInt();
        this.A0X = parcel.readString();
        this.A0G = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0Q = null;
        } else {
            this.A0Q = C18O.A0a(parcel);
        }
        this.A0Y = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A0Z = null;
        } else {
            this.A0Z = parcel.readString();
        }
        this.A0M = parcel.readInt() != 0 ? EnumC50842Md.values()[parcel.readInt()] : null;
        this.A0H = parcel.readLong();
        this.A0I = parcel.readLong();
        this.A0C = parcel.readInt();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        while (iA02 < i) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A0i = Collections.unmodifiableSet(hashSetA0x);
    }

    private Integer A00() {
        if (this.A0i.contains("attachEventToChatPermission")) {
            return this.A0f;
        }
        if (A0m == null) {
            synchronized (this) {
                if (A0m == null) {
                    A0m = C0RG.A00;
                }
            }
        }
        return A0m;
    }

    public EnumC22730Aqb A01() {
        if (this.A0i.contains("communityChatsAdminAssistRegistrationStatus")) {
            return this.A0c;
        }
        if (A0j == null) {
            synchronized (this) {
                if (A0j == null) {
                    A0j = EnumC22730Aqb.A03;
                }
            }
        }
        return A0j;
    }

    public CommunityNewBadgeStatus A02() {
        if (this.A0i.contains("communityNewBadgeStatus")) {
            return this.A0d;
        }
        if (A0k == null) {
            synchronized (this) {
                if (A0k == null) {
                    A0k = CommunityNewBadgeStatus.A03;
                }
            }
        }
        return A0k;
    }

    public MemberRequestApprovalSetting A03() {
        if (this.A0i.contains("memberRequestApprovalSetting")) {
            return this.A0e;
        }
        if (A0l == null) {
            synchronized (this) {
                if (A0l == null) {
                    A0l = MemberRequestApprovalSetting.A03;
                }
            }
        }
        return A0l;
    }

    @NeverInline
    public Integer A04() {
        if (this.A0i.contains("groupParticipationApprovalStatus")) {
            return this.A0g;
        }
        if (A0n == null) {
            synchronized (this) {
                if (A0n == null) {
                    A0n = C0RG.A00;
                }
            }
        }
        return A0n;
    }

    public Integer A05() {
        if (this.A0i.contains("pauseStatus")) {
            return this.A0h;
        }
        if (A0o == null) {
            synchronized (this) {
                if (A0o == null) {
                    A0o = C0RG.A00;
                }
            }
        }
        return A0o;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Community) {
                Community community = (Community) obj;
                if (this.A00 != community.A00 || this.A01 != community.A01 || A00() != community.A00() || this.A02 != community.A02 || A01() != community.A01() || A02() != community.A02() || this.A0J != community.A0J || !C24750yX.areEqual(this.A0R, community.A0R) || this.A03 != community.A03 || !C24750yX.areEqual(this.A0S, community.A0S) || !C24750yX.areEqual(this.A0P, community.A0P) || this.A0K != community.A0K || this.A0L != community.A0L || !C24750yX.areEqual(this.A0T, community.A0T) || A04() != community.A04() || !C24750yX.areEqual(this.A0N, community.A0N) || !C24750yX.areEqual(this.A0O, community.A0O) || !C24750yX.areEqual(this.A0U, community.A0U) || this.A04 != community.A04 || !C24750yX.areEqual(this.A0V, community.A0V) || this.A05 != community.A05 || this.A0D != community.A0D || this.A0a != community.A0a || this.A0b != community.A0b || this.A0E != community.A0E || this.A06 != community.A06 || this.A07 != community.A07 || A03() != community.A03() || !C24750yX.areEqual(this.A0W, community.A0W) || this.A0F != community.A0F || this.A08 != community.A08 || A05() != community.A05() || this.A09 != community.A09 || this.A0A != community.A0A || this.A0B != community.A0B || !C24750yX.areEqual(this.A0X, community.A0X) || this.A0G != community.A0G || !C24750yX.areEqual(this.A0Q, community.A0Q) || !C24750yX.areEqual(this.A0Y, community.A0Y) || !C24750yX.areEqual(this.A0Z, community.A0Z) || this.A0M != community.A0M || this.A0H != community.A0H || this.A0I != community.A0I || this.A0C != community.A0C) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0Z, C2N6.A04(this.A0Y, C2N6.A04(this.A0Q, C2N6.A01(C2N6.A04(this.A0X, (((((((((C2N6.A01(C2N6.A04(this.A0W, (((((C2N6.A01(C2N6.A02(C2N6.A02(C2N6.A01((C2N6.A04(this.A0V, (C2N6.A04(this.A0U, C2N6.A04(this.A0O, C2N6.A04(this.A0N, (C2N6.A04(this.A0T, (((C2N6.A04(this.A0P, C2N6.A04(this.A0S, (C2N6.A04(this.A0R, ((((((((((((this.A00 + 31) * 31) + this.A01) * 31) + AbstractC165647oU.A09(A00())) * 31) + this.A02) * 31) + AbstractC165647oU.A08(A01())) * 31) + AbstractC165647oU.A08(A02())) * 31) + AbstractC165647oU.A08(this.A0J)) * 31) + this.A03)) * 31) + AbstractC165647oU.A08(this.A0K)) * 31) + AbstractC165647oU.A08(this.A0L)) * 31) + AbstractC165647oU.A09(A04())))) * 31) + this.A04) * 31) + this.A05, this.A0D), this.A0a), this.A0b), this.A0E) * 31) + this.A06) * 31) + this.A07) * 31) + AbstractC165647oU.A08(A03())), this.A0F) * 31) + this.A08) * 31) + AbstractC165647oU.A09(A05())) * 31) + this.A09) * 31) + this.A0A) * 31) + this.A0B), this.A0G))));
        EnumC50842Md enumC50842Md = this.A0M;
        return (C2N6.A01(C2N6.A01((iA04 * 31) + (enumC50842Md != null ? enumC50842Md.ordinal() : -1), this.A0H), this.A0I) * 31) + this.A0C;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Community{adminCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", allChatsCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", attachEventToChatPermission=");
        Integer numA00 = A00();
        sbA0k.append(numA00 != null ? 1 - numA00.intValue() != 0 ? "ALL_MEMBERS" : "ADMINS_ONLY" : StrictModeDI.empty);
        sbA0k.append(", blockedFromCommunityMemberCount=");
        sbA0k.append(this.A02);
        sbA0k.append(", communityChatsAdminAssistRegistrationStatus=");
        sbA0k.append(A01());
        sbA0k.append(", communityNewBadgeStatus=");
        sbA0k.append(A02());
        sbA0k.append(", communityType=");
        sbA0k.append(this.A0J);
        sbA0k.append(AbstractC36434HSp.A00(27));
        sbA0k.append(this.A0R);
        sbA0k.append(", directInviteCount=");
        sbA0k.append(this.A03);
        sbA0k.append(", directInviteLink=");
        sbA0k.append(this.A0S);
        sbA0k.append(", disableTimestamp=");
        sbA0k.append(this.A0P);
        sbA0k.append(", enableState=");
        sbA0k.append(this.A0K);
        sbA0k.append(", fbGroupType=");
        sbA0k.append(this.A0L);
        sbA0k.append(", groupId=");
        sbA0k.append(this.A0T);
        sbA0k.append(", groupParticipationApprovalStatus=");
        Integer numA04 = A04();
        if (numA04 != null) {
            switch (numA04.intValue()) {
                case 1:
                    str = "PARTICIPATION_REQUEST_REQUIRED";
                    break;
                case 2:
                    str = "PARTICIPATION_REQUEST_PENDING";
                    break;
                default:
                    str = "CAN_PARTICIPATE";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", hasPendingAdminInvite=");
        sbA0k.append(this.A0N);
        sbA0k.append(", hasPendingModeratorInvite=");
        sbA0k.append(this.A0O);
        sbA0k.append(", id=");
        sbA0k.append(this.A0U);
        sbA0k.append(", initialThreadCount=");
        sbA0k.append(this.A04);
        sbA0k.append(", inviteLink=");
        sbA0k.append(this.A0V);
        sbA0k.append(", inviteStatus=");
        sbA0k.append(this.A05);
        sbA0k.append(", invitedThreadId=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isHidden=");
        sbA0k.append(this.A0a);
        sbA0k.append(", isMember=");
        sbA0k.append(this.A0b);
        sbA0k.append(", lastActivityTimestamp=");
        sbA0k.append(this.A0E);
        sbA0k.append(", maxAudioChannelActiveParticipantCount=");
        sbA0k.append(this.A06);
        sbA0k.append(", memberCount=");
        sbA0k.append(this.A07);
        sbA0k.append(", memberRequestApprovalSetting=");
        sbA0k.append(A03());
        sbA0k.append(", name=");
        sbA0k.append(this.A0W);
        sbA0k.append(", notificationMutedUntil=");
        sbA0k.append(this.A0F);
        sbA0k.append(", numActiveMembers=");
        sbA0k.append(this.A08);
        sbA0k.append(", pauseStatus=");
        Integer numA05 = A05();
        sbA0k.append(numA05 != null ? 1 - numA05.intValue() != 0 ? "ACTIVE" : "PAUSED_BY_SOFT_ACTION" : StrictModeDI.empty);
        sbA0k.append(", pendingAdmodReviewCount=");
        sbA0k.append(this.A09);
        sbA0k.append(", pendingMemberChatSuggestionCount=");
        sbA0k.append(this.A0A);
        sbA0k.append(", pendingMemberRequestsCount=");
        sbA0k.append(this.A0B);
        sbA0k.append(", profilePicUrl=");
        sbA0k.append(this.A0X);
        sbA0k.append(", readTimestampMs=");
        sbA0k.append(this.A0G);
        sbA0k.append(", sendsBlockedUntil=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", snippet=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", snippetText=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", takeDownState=");
        sbA0k.append(this.A0M);
        sbA0k.append(", totalChatRequestsCount=");
        sbA0k.append(this.A0H);
        sbA0k.append(", totalChatRequestsCountForMembers=");
        sbA0k.append(this.A0I);
        sbA0k.append(", unreadCount=");
        sbA0k.append(this.A0C);
        return AnonymousClass001.A0e("}", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        C18P.A0y(parcel, this.A0f);
        parcel.writeInt(this.A02);
        C18P.A0x(parcel, this.A0c);
        C18P.A0x(parcel, this.A0d);
        C18P.A0x(parcel, this.A0J);
        parcel.writeString(this.A0R);
        parcel.writeInt(this.A03);
        C18P.A10(parcel, this.A0S);
        C18P.A0z(parcel, this.A0P);
        C18P.A0x(parcel, this.A0K);
        C18P.A0x(parcel, this.A0L);
        parcel.writeString(this.A0T);
        C18P.A0y(parcel, this.A0g);
        AbstractC93764aE.A0o(parcel, this.A0N);
        AbstractC93764aE.A0o(parcel, this.A0O);
        parcel.writeString(this.A0U);
        parcel.writeInt(this.A04);
        C18P.A10(parcel, this.A0V);
        parcel.writeInt(this.A05);
        parcel.writeLong(this.A0D);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeLong(this.A0E);
        parcel.writeInt(this.A06);
        parcel.writeInt(this.A07);
        C18P.A0x(parcel, this.A0e);
        parcel.writeString(this.A0W);
        parcel.writeLong(this.A0F);
        parcel.writeInt(this.A08);
        C18P.A0y(parcel, this.A0h);
        parcel.writeInt(this.A09);
        parcel.writeInt(this.A0A);
        parcel.writeInt(this.A0B);
        parcel.writeString(this.A0X);
        parcel.writeLong(this.A0G);
        C18P.A0z(parcel, this.A0Q);
        parcel.writeString(this.A0Y);
        C18P.A10(parcel, this.A0Z);
        C18P.A0x(parcel, this.A0M);
        parcel.writeLong(this.A0H);
        parcel.writeLong(this.A0I);
        parcel.writeInt(this.A0C);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0i);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
