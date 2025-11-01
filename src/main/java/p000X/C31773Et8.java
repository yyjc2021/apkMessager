package p000X;

import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.Et8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31773Et8 extends C0JW implements HRK {
    public final int A00;
    public final int A01;
    public final int A02;
    public final C31275Ejv A03;
    public final UserKey A04;
    public final ImmutableList A05;
    public final ImmutableList A06;
    public final ImmutableList A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final Map A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;

    public C31773Et8(C31275Ejv c31275Ejv, UserKey userKey, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.A0H = z;
        this.A0O = z2;
        this.A0Q = z3;
        this.A0T = z4;
        this.A01 = i;
        this.A0A = str;
        this.A04 = userKey;
        this.A08 = str2;
        this.A05 = immutableList;
        this.A0G = map;
        this.A00 = i2;
        this.A09 = str3;
        this.A0C = str4;
        this.A0B = str5;
        this.A0P = z5;
        this.A02 = i3;
        this.A03 = c31275Ejv;
        this.A0R = z6;
        this.A0I = z7;
        this.A0N = z8;
        this.A0L = z9;
        this.A0M = z10;
        this.A06 = immutableList2;
        this.A07 = immutableList3;
        this.A0K = z11;
        this.A0J = z12;
        this.A0S = z13;
        this.A0F = str6;
        this.A0D = str7;
        this.A0E = str8;
    }

    @Override // p000X.HRK
    public int AXP() {
        return this.A00;
    }

    @Override // p000X.HRK
    public ImmutableList AXQ() {
        return this.A05;
    }

    @Override // p000X.HRK
    public boolean Ado() {
        return this.A0H;
    }

    @Override // p000X.HRK
    public UserKey Agz() {
        return this.A04;
    }

    @Override // p000X.HRK
    public String Ah0() {
        return this.A08;
    }

    @Override // p000X.HRK
    public String Ai7() {
        return this.A09;
    }

    @Override // p000X.HRK
    public int Aw1() {
        return this.A01;
    }

    @Override // p000X.HRK
    public ImmutableList AwE() {
        return this.A06;
    }

    @Override // p000X.HRK
    public C31275Ejv AwZ() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.HRK
    public String Awg() {
        return this.A0A;
    }

    @Override // p000X.HRK
    public String Awh() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.HRK
    public String Awi() {
        return this.A0C;
    }

    @Override // p000X.HRK
    public HS5 Aym() {
        return null;
    }

    @Override // p000X.HRK
    public Map B4c() {
        return this.A0G;
    }

    @Override // p000X.HRK
    public ImmutableList BBB() {
        return this.A07;
    }

    @Override // p000X.HRK
    public HS4 BCw() {
        return null;
    }

    @Override // p000X.HRK
    public boolean BDq() {
        return this.A0S;
    }

    @Override // p000X.HRK
    public boolean BE3() {
        return this.A0T;
    }

    @Override // p000X.HRK
    public int BO9() {
        return this.A02;
    }

    @Override // p000X.HRK
    public HS6 BOt() {
        return null;
    }

    @Override // p000X.HRK
    public boolean BVG() {
        return this.A0I;
    }

    @Override // p000X.HRK
    public boolean BVV() {
        return this.A0J;
    }

    @Override // p000X.HRK
    public boolean BVo() {
        return this.A0K;
    }

    @Override // p000X.HRK
    public boolean BW8() {
        return this.A0L;
    }

    @Override // p000X.HRK
    public boolean BW9() {
        return this.A0M;
    }

    @Override // p000X.HRK
    public boolean BWa() {
        return this.A0N;
    }

    @Override // p000X.HRK
    public boolean BYl() {
        return this.A0P;
    }

    @Override // p000X.HRK
    public boolean BbG() {
        return this.A0R;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31773Et8) {
                C31773Et8 c31773Et8 = (C31773Et8) obj;
                if (this.A0H != c31773Et8.A0H || this.A0O != c31773Et8.A0O || this.A0Q != c31773Et8.A0Q || this.A0T != c31773Et8.A0T || this.A01 != c31773Et8.A01 || !C24750yX.areEqual(this.A0A, c31773Et8.A0A) || !C24750yX.areEqual(this.A04, c31773Et8.A04) || !C24750yX.areEqual(this.A08, c31773Et8.A08) || !C24750yX.areEqual(this.A05, c31773Et8.A05) || !C24750yX.areEqual(this.A0G, c31773Et8.A0G) || this.A00 != c31773Et8.A00 || !C24750yX.areEqual(this.A09, c31773Et8.A09) || !C24750yX.areEqual(this.A0C, c31773Et8.A0C) || !C24750yX.areEqual(this.A0B, c31773Et8.A0B) || this.A0P != c31773Et8.A0P || this.A02 != c31773Et8.A02 || !C24750yX.areEqual(this.A03, c31773Et8.A03) || this.A0R != c31773Et8.A0R || this.A0I != c31773Et8.A0I || this.A0N != c31773Et8.A0N || this.A0L != c31773Et8.A0L || this.A0M != c31773Et8.A0M || !C24750yX.areEqual(this.A06, c31773Et8.A06) || !C24750yX.areEqual(this.A07, c31773Et8.A07) || this.A0K != c31773Et8.A0K || this.A0J != c31773Et8.A0J || this.A0S != c31773Et8.A0S || !C24750yX.areEqual(this.A0F, c31773Et8.A0F) || !C24750yX.areEqual(this.A0D, c31773Et8.A0D) || !C24750yX.areEqual(this.A0E, c31773Et8.A0E)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC56782gY.A01((((((((((((((((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A0H), this.A0O), this.A0Q), this.A0T) + this.A01) * 31) + C18P.A05(this.A0A)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A0G)) * 31) + this.A00) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0B)) * 31, this.A0P) + this.A02) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A0R) * 31, this.A0I), this.A0N) * 31 * 31, this.A0L), this.A0M) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A07)) * 31, this.A0K), this.A0J), this.A0S) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A0D)) * 31) + AbstractC93734aB.A04(this.A0E);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LobbySharedDataViewModelImpl(canJoin=");
        sbA0k.append(this.A0H);
        sbA0k.append(AbstractC165597oP.A00(251));
        sbA0k.append(this.A0O);
        sbA0k.append(", isMicrophoneMuted=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", shouldShowLegalDisclaimerText=");
        sbA0k.append(this.A0T);
        sbA0k.append(", legalDisclaimerText=");
        sbA0k.append(this.A01);
        sbA0k.append(", lobbyEmoji=");
        sbA0k.append(this.A0A);
        sbA0k.append(", creatorKey=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC36434HSp.A00(147));
        sbA0k.append(this.A08);
        sbA0k.append(", activeParticipants=");
        sbA0k.append(this.A05);
        sbA0k.append(", participantStates=");
        sbA0k.append(this.A0G);
        sbA0k.append(", activeParticipantCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", currentUserName=");
        sbA0k.append(this.A09);
        sbA0k.append(", lobbyTitle=");
        sbA0k.append(this.A0C);
        sbA0k.append(", lobbySubtitle=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isLive=");
        sbA0k.append(this.A0P);
        sbA0k.append(", viewerCount=");
        sbA0k.append(this.A02);
        sbA0k.append(", liveVideoLobby=");
        sbA0k.append(this.A03);
        sbA0k.append(", isShowingRingingUi=");
        sbA0k.append(this.A0R);
        sbA0k.append(", meeting=");
        sbA0k.append((Object) null);
        sbA0k.append(", isAnonymousJoinsAllowed=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isE2eeEncrypted=");
        sbA0k.append(this.A0N);
        sbA0k.append(", workCommunity=");
        sbA0k.append((Object) null);
        sbA0k.append(", selfWorkCommunity=");
        sbA0k.append((Object) null);
        sbA0k.append(", isCreatorForeignUser=");
        sbA0k.append(this.A0L);
        sbA0k.append(", isCreatorLimitedUser=");
        sbA0k.append(this.A0M);
        sbA0k.append(", linkRingableParticipants=");
        sbA0k.append(this.A06);
        sbA0k.append(", ringableUsersOnJoin=");
        sbA0k.append(this.A07);
        sbA0k.append(", isCallConnected=");
        sbA0k.append(this.A0K);
        sbA0k.append(", isAudioRoom=");
        sbA0k.append(this.A0J);
        sbA0k.append(", shouldDisplayBloksLobby=");
        sbA0k.append(this.A0S);
        sbA0k.append(", phoneNumber=");
        sbA0k.append(this.A0F);
        sbA0k.append(", meetingId=");
        sbA0k.append(this.A0D);
        sbA0k.append(", memberPin=");
        return AbstractC22360AkL.A0t(this.A0E, sbA0k);
    }

    public C31773Et8() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, C05A.A0E(), 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, false);
    }
}
