package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8qk */
/* loaded from: classes5.dex */
public final class C186868qk implements InterfaceC21880Abz {
    public final ImmutableList A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final ImmutableList A03;
    public final ImmutableMap A04;
    public final ImmutableSet A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;

    public C186868qk(C208259uf c208259uf) {
        this.A08 = c208259uf.A08;
        this.A09 = c208259uf.A09;
        this.A00 = c208259uf.A00;
        this.A0A = c208259uf.A0A;
        this.A0B = c208259uf.A0B;
        this.A0C = c208259uf.A0C;
        this.A0D = c208259uf.A0D;
        this.A0E = c208259uf.A0E;
        this.A0F = c208259uf.A0F;
        this.A0G = c208259uf.A0G;
        this.A06 = c208259uf.A06;
        this.A07 = c208259uf.A07;
        ImmutableMap immutableMap = c208259uf.A04;
        C2N6.A07(immutableMap, "participantRingCountdownCounters");
        this.A04 = immutableMap;
        ImmutableList immutableList = c208259uf.A01;
        C2N6.A07(immutableList, "participants");
        this.A01 = immutableList;
        this.A02 = c208259uf.A02;
        ImmutableList immutableList2 = c208259uf.A03;
        C2N6.A07(immutableList2, "raisedHandQueue");
        this.A03 = immutableList2;
        this.A0H = c208259uf.A0H;
        this.A0I = c208259uf.A0I;
        this.A0J = c208259uf.A0J;
        this.A0K = c208259uf.A0K;
        this.A0L = c208259uf.A0L;
        ImmutableSet immutableSet = c208259uf.A05;
        C2N6.A07(immutableSet, "threadAdminIds");
        this.A05 = immutableSet;
    }

    @NeverInline
    public static void A00(C208259uf c208259uf, C8r3 c8r3) {
        c8r3.A0a(new C186868qk(c208259uf));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C186868qk) {
                C186868qk c186868qk = (C186868qk) obj;
                if (this.A08 != c186868qk.A08 || this.A09 != c186868qk.A09 || !C24750yX.areEqual(this.A00, c186868qk.A00) || this.A0A != c186868qk.A0A || this.A0B != c186868qk.A0B || this.A0C != c186868qk.A0C || this.A0D != c186868qk.A0D || this.A0E != c186868qk.A0E || this.A0F != c186868qk.A0F || this.A0G != c186868qk.A0G || !C24750yX.areEqual(this.A06, c186868qk.A06) || !C24750yX.areEqual(this.A07, c186868qk.A07) || !C24750yX.areEqual(this.A04, c186868qk.A04) || !C24750yX.areEqual(this.A01, c186868qk.A01) || !C24750yX.areEqual(this.A02, c186868qk.A02) || !C24750yX.areEqual(this.A03, c186868qk.A03) || this.A0H != c186868qk.A0H || this.A0I != c186868qk.A0I || this.A0J != c186868qk.A0J || this.A0K != c186868qk.A0K || this.A0L != c186868qk.A0L || !C24750yX.areEqual(this.A05, c186868qk.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A00, C2N6.A02(C2N6.A05(this.A08), this.A09)), this.A0A), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G))))))), this.A0H), this.A0I), this.A0J), this.A0K), this.A0L));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RosterSheetViewState{canApproveUsers=");
        sbA0k.append(this.A08);
        sbA0k.append(", canRemoveUsers=");
        sbA0k.append(this.A09);
        sbA0k.append(", invitedUsers=");
        sbA0k.append(this.A00);
        sbA0k.append(", isE2ee=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isFadingEdgeEnabled=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isInCallInviteFriendsEnabled=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isMeetup=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isRoomHostNotPresentShown=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isScrollingEnabled=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isSelfMuteAccessoryEnabled=");
        sbA0k.append(this.A0G);
        sbA0k.append(", meetupOwner=");
        sbA0k.append(this.A06);
        sbA0k.append(", meetupOwnerId=");
        sbA0k.append(this.A07);
        sbA0k.append(", participantRingCountdownCounters=");
        sbA0k.append(this.A04);
        sbA0k.append(", participants=");
        sbA0k.append(this.A01);
        sbA0k.append(", pendingRingUsers=");
        sbA0k.append(this.A02);
        sbA0k.append(", raisedHandQueue=");
        sbA0k.append(this.A03);
        sbA0k.append(", shouldShowFeedbackAndReport=");
        sbA0k.append(this.A0H);
        sbA0k.append(AbstractC36434HSp.A00(167));
        sbA0k.append(this.A0I);
        sbA0k.append(", shouldShowReportingSubpage=");
        sbA0k.append(this.A0J);
        sbA0k.append(", shouldShowReportingToAdmin=");
        sbA0k.append(this.A0K);
        sbA0k.append(", shouldShowReportingToFB=");
        sbA0k.append(this.A0L);
        sbA0k.append(", threadAdminIds=");
        return AbstractC165637oT.A0v(this.A05, sbA0k);
    }
}
