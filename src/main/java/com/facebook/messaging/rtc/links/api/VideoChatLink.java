package com.facebook.messaging.rtc.links.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C31275Ejv;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECK;
import p000X.EGL;
import p000X.EnumC32488FMg;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class VideoChatLink implements Parcelable {
    public static volatile Integer A0j;
    public static final Parcelable.Creator CREATOR = EGL.A00(59);
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public EnumC32488FMg A04;
    public C31275Ejv A05;
    public User A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public Integer A0B;
    public Long A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public Set A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;

    public VideoChatLink(EnumC32488FMg enumC32488FMg, C31275Ejv c31275Ejv, User user, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, Integer num, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Set set, int i, int i2, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.A02 = j;
        C2N6.A07(immutableList, "activeCallParticipants");
        this.A07 = immutableList;
        this.A0C = l;
        this.A0R = z;
        this.A0D = str;
        C2N6.A07(user, "creator");
        this.A06 = user;
        this.A0E = str2;
        this.A0F = str3;
        this.A0B = num;
        this.A0G = str4;
        this.A0H = str5;
        this.A0S = z2;
        this.A0T = z3;
        this.A0U = z4;
        this.A0V = z5;
        this.A0W = z6;
        this.A0X = z7;
        this.A0Y = z8;
        this.A0Z = z9;
        this.A0a = z10;
        this.A0b = z11;
        this.A0c = z12;
        this.A0d = z13;
        this.A0e = z14;
        this.A0f = z15;
        this.A0g = z16;
        this.A03 = j2;
        C2N6.A07(str6, AbstractC93724aA.A00(388));
        this.A0I = str6;
        this.A0J = str7;
        this.A05 = c31275Ejv;
        this.A04 = enumC32488FMg;
        this.A0K = str8;
        this.A0L = str9;
        this.A0M = str10;
        this.A0N = str11;
        this.A08 = immutableList2;
        C2N6.A07(immutableList3, "ringableUsersOnJoin");
        this.A09 = immutableList3;
        this.A0h = z17;
        this.A0i = z18;
        C2N6.A07(immutableList4, "supportedAppsJoinStrategy");
        this.A0A = immutableList4;
        this.A0O = str12;
        C2N6.A07(str13, "url");
        this.A0P = str13;
        this.A00 = i;
        this.A01 = i2;
        this.A0Q = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private Integer A00() {
        if (this.A0Q.contains("groupRoomType")) {
            return this.A0B;
        }
        if (A0j == null) {
            synchronized (this) {
                if (A0j == null) {
                    A0j = C0RG.A00;
                }
            }
        }
        return A0j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoChatLink) {
                VideoChatLink videoChatLink = (VideoChatLink) obj;
                if (this.A02 != videoChatLink.A02 || !C24750yX.areEqual(this.A07, videoChatLink.A07) || !C24750yX.areEqual(this.A0C, videoChatLink.A0C) || this.A0R != videoChatLink.A0R || !C24750yX.areEqual(this.A0D, videoChatLink.A0D) || !C24750yX.areEqual(this.A06, videoChatLink.A06) || !C24750yX.areEqual(this.A0E, videoChatLink.A0E) || !C24750yX.areEqual(this.A0F, videoChatLink.A0F) || A00() != videoChatLink.A00() || !C24750yX.areEqual(this.A0G, videoChatLink.A0G) || !C24750yX.areEqual(this.A0H, videoChatLink.A0H) || this.A0S != videoChatLink.A0S || this.A0T != videoChatLink.A0T || this.A0U != videoChatLink.A0U || this.A0V != videoChatLink.A0V || this.A0W != videoChatLink.A0W || this.A0X != videoChatLink.A0X || this.A0Y != videoChatLink.A0Y || this.A0Z != videoChatLink.A0Z || this.A0a != videoChatLink.A0a || this.A0b != videoChatLink.A0b || this.A0c != videoChatLink.A0c || this.A0d != videoChatLink.A0d || this.A0e != videoChatLink.A0e || this.A0f != videoChatLink.A0f || this.A0g != videoChatLink.A0g || this.A03 != videoChatLink.A03 || !C24750yX.areEqual(this.A0I, videoChatLink.A0I) || !C24750yX.areEqual(this.A0J, videoChatLink.A0J) || !C24750yX.areEqual(this.A05, videoChatLink.A05) || this.A04 != videoChatLink.A04 || !C24750yX.areEqual(this.A0K, videoChatLink.A0K) || !C24750yX.areEqual(this.A0L, videoChatLink.A0L) || !C24750yX.areEqual(this.A0M, videoChatLink.A0M) || !C24750yX.areEqual(this.A0N, videoChatLink.A0N) || !C24750yX.areEqual(this.A08, videoChatLink.A08) || !C24750yX.areEqual(this.A09, videoChatLink.A09) || this.A0h != videoChatLink.A0h || this.A0i != videoChatLink.A0i || !C24750yX.areEqual(this.A0A, videoChatLink.A0A) || !C24750yX.areEqual(this.A0O, videoChatLink.A0O) || !C24750yX.areEqual(this.A0P, videoChatLink.A0P) || this.A00 != videoChatLink.A00 || this.A01 != videoChatLink.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A05, C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A01(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0H, C2N6.A04(this.A0G, (C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A06, C2N6.A04(this.A0D, C2N6.A02(C2N6.A04(this.A0C, C2N6.A04(this.A07, C18O.A00(this.A02) + 31)), this.A0R))))) * 31) + AbstractC165647oU.A09(A00()))), this.A0S), this.A0T), this.A0U), this.A0V), this.A0W), this.A0X), this.A0Y), this.A0Z), this.A0a), this.A0b), this.A0c), this.A0d), this.A0e), this.A0f), this.A0g), this.A03) * 31)));
        return ((((C2N6.A04(this.A0P, C2N6.A04(this.A0O, C2N6.A04(this.A0A, C2N6.A02(C2N6.A02(C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, ((iA04 * 31) + ECJ.A01(this.A04)) * 31)))))) * 31, this.A0h), this.A0i)))) * 31) + this.A00) * 31) + this.A01) * 31;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoChatLink{activeCallParticipantCount=");
        sbA0k.append(this.A02);
        sbA0k.append(", activeCallParticipants=");
        sbA0k.append(this.A07);
        sbA0k.append(", callCreatedTime=");
        sbA0k.append(this.A0C);
        sbA0k.append(", canDisplayActiveParticipants=");
        sbA0k.append(this.A0R);
        sbA0k.append(", conferenceName=");
        sbA0k.append(this.A0D);
        sbA0k.append(", creator=");
        sbA0k.append(this.A06);
        sbA0k.append(", emoji=");
        sbA0k.append(this.A0E);
        sbA0k.append(", groupReportableId=");
        sbA0k.append(this.A0F);
        sbA0k.append(", groupRoomType=");
        Integer numA00 = A00();
        if (numA00 != null) {
            switch (numA00.intValue()) {
                case 1:
                    str = "AUDIO_CHANNEL_FOR_CM_CHAT";
                    break;
                case 2:
                    str = "CM_AUDIO_CHANNEL";
                    break;
                case 3:
                    str = "CM_THREAD_AUDIO";
                    break;
                case 4:
                    str = "GAMING_AUDIO";
                    break;
                case 5:
                    str = "GROUP_OWNED";
                    break;
                case 6:
                    str = "LIVE";
                    break;
                case 7:
                    str = "LIVE_AUDIO";
                    break;
                case 8:
                    str = "OPEN";
                    break;
                case 9:
                    str = "PRIVATE";
                    break;
                case 10:
                    str = "SPEAKER_ONLY_AUDIO";
                    break;
                default:
                    str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", groupThreadId=");
        sbA0k.append(this.A0G);
        sbA0k.append(", id=");
        sbA0k.append(this.A0H);
        sbA0k.append(", isAnonymousAllowed=");
        sbA0k.append(this.A0S);
        sbA0k.append(", isAudioRoom=");
        sbA0k.append(this.A0T);
        sbA0k.append(", isBreakoutRoom=");
        sbA0k.append(this.A0U);
        sbA0k.append(", isCreatorIncallInviteFriendsEnabled=");
        sbA0k.append(this.A0V);
        sbA0k.append(", isEndToEndEncrypted=");
        sbA0k.append(this.A0W);
        sbA0k.append(", isHostPresent=");
        sbA0k.append(this.A0X);
        sbA0k.append(", isJoinable=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", isJoinerIncallInviteFriendsEnabled=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", isLiveProducerForRoomEnabled=");
        sbA0k.append(this.A0a);
        sbA0k.append(", isRemoteLearningClass=");
        sbA0k.append(this.A0b);
        sbA0k.append(", isReportToFBEnabled=");
        sbA0k.append(this.A0c);
        sbA0k.append(", isReportToGroupAdminsEnabled=");
        sbA0k.append(this.A0d);
        sbA0k.append(", isRevoked=");
        sbA0k.append(this.A0e);
        sbA0k.append(", isVideoAllowed=");
        sbA0k.append(this.A0f);
        sbA0k.append(", isViewerRoomAdmin=");
        sbA0k.append(this.A0g);
        sbA0k.append(", lastAccessTime=");
        sbA0k.append(this.A03);
        sbA0k.append(", linkContainer=");
        sbA0k.append((Object) null);
        sbA0k.append(", linkHash=");
        sbA0k.append(this.A0I);
        sbA0k.append(", linkSurface=");
        sbA0k.append(this.A0J);
        sbA0k.append(", liveVideoRoomLobby=");
        sbA0k.append(this.A05);
        sbA0k.append(", lockStatus=");
        sbA0k.append(this.A04);
        sbA0k.append(", meeting=");
        sbA0k.append((Object) null);
        sbA0k.append(", meetingId=");
        sbA0k.append(this.A0K);
        sbA0k.append(", memberPin=");
        sbA0k.append(this.A0L);
        sbA0k.append(", name=");
        sbA0k.append(this.A0M);
        sbA0k.append(", phoneNumber=");
        sbA0k.append(this.A0N);
        sbA0k.append(", ringableParticipants=");
        sbA0k.append(this.A08);
        sbA0k.append(", ringableUsersOnJoin=");
        sbA0k.append(this.A09);
        sbA0k.append(", selfWorkCommunity=");
        sbA0k.append((Object) null);
        sbA0k.append(", shouldCallerJoinWithMicrophoneMuted=");
        sbA0k.append(this.A0h);
        sbA0k.append(", shouldDisplayBloksLobby=");
        sbA0k.append(this.A0i);
        sbA0k.append(", supportedAppsJoinStrategy=");
        sbA0k.append(this.A0A);
        sbA0k.append(", unsupportedVersionUrl=");
        sbA0k.append(this.A0O);
        sbA0k.append(", url=");
        sbA0k.append(this.A0P);
        sbA0k.append(", version=");
        sbA0k.append(this.A00);
        sbA0k.append(", visibilityMode=");
        sbA0k.append(this.A01);
        sbA0k.append(", workCommunity=");
        return AbstractC165637oT.A0v(null, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A07);
        while (c4ggA0a.hasNext()) {
            ECK.A1O(parcel, c4ggA0a, i);
        }
        C18P.A0z(parcel, this.A0C);
        parcel.writeInt(this.A0R ? 1 : 0);
        C18P.A10(parcel, this.A0D);
        parcel.writeParcelable(this.A06, i);
        C18P.A10(parcel, this.A0E);
        C18P.A10(parcel, this.A0F);
        C18P.A0y(parcel, this.A0B);
        C18P.A10(parcel, this.A0G);
        C18P.A10(parcel, this.A0H);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeInt(this.A0c ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0f ? 1 : 0);
        parcel.writeInt(this.A0g ? 1 : 0);
        parcel.writeLong(this.A03);
        parcel.writeInt(0);
        parcel.writeString(this.A0I);
        C18P.A10(parcel, this.A0J);
        C31275Ejv c31275Ejv = this.A05;
        if (c31275Ejv == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, c31275Ejv);
        }
        C18P.A0x(parcel, this.A04);
        parcel.writeInt(0);
        C18P.A10(parcel, this.A0K);
        C18P.A10(parcel, this.A0L);
        C18P.A10(parcel, this.A0M);
        C18P.A10(parcel, this.A0N);
        ImmutableList immutableList = this.A08;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((VideoChatLinkRingableParticipant) c4ggA16.next(), i);
            }
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A09);
        while (c4ggA0a2.hasNext()) {
            ECK.A1O(parcel, c4ggA0a2, i);
        }
        parcel.writeInt(0);
        parcel.writeInt(this.A0h ? 1 : 0);
        parcel.writeInt(this.A0i ? 1 : 0);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0A);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
        C18P.A10(parcel, this.A0O);
        parcel.writeString(this.A0P);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0Q);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
