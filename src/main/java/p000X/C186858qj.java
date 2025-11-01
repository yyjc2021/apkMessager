package p000X;

import android.net.Uri;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186858qj implements InterfaceC21880Abz {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final Uri A05;
    public final C189558wN A06;
    public final UserKey A07;
    public final String A08;
    public final String A09;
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
    public final boolean A0M;

    public C186858qj(C98D c98d) {
        this.A08 = c98d.A08;
        this.A05 = c98d.A05;
        this.A00 = c98d.A00;
        this.A01 = c98d.A01;
        this.A06 = c98d.A06;
        this.A02 = c98d.A02;
        this.A0A = c98d.A0A;
        this.A0B = c98d.A0B;
        this.A0C = c98d.A0C;
        this.A0D = c98d.A0D;
        this.A0E = c98d.A0E;
        this.A0F = c98d.A0F;
        this.A0G = c98d.A0G;
        UserKey userKey = c98d.A07;
        if (userKey == null) {
            C2N6.A07(userKey, "participantKey");
            throw C0RU.createAndThrow();
        }
        this.A07 = userKey;
        this.A09 = c98d.A09;
        this.A03 = c98d.A03;
        this.A04 = c98d.A04;
        this.A0H = c98d.A0H;
        this.A0I = c98d.A0I;
        this.A0J = c98d.A0J;
        this.A0K = c98d.A0K;
        this.A0L = c98d.A0L;
        this.A0M = c98d.A0M;
    }

    @NeverInline
    public static void A00(C98D c98d, C8r3 c8r3) {
        c8r3.A0a(new C186858qj(c98d));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C186858qj) {
                C186858qj c186858qj = (C186858qj) obj;
                if (!C24750yX.areEqual(this.A08, c186858qj.A08) || !C24750yX.areEqual(this.A05, c186858qj.A05) || this.A00 != c186858qj.A00 || this.A01 != c186858qj.A01 || !C24750yX.areEqual(this.A06, c186858qj.A06) || this.A02 != c186858qj.A02 || this.A0A != c186858qj.A0A || this.A0B != c186858qj.A0B || this.A0C != c186858qj.A0C || this.A0D != c186858qj.A0D || this.A0E != c186858qj.A0E || this.A0F != c186858qj.A0F || this.A0G != c186858qj.A0G || !C24750yX.areEqual(this.A07, c186858qj.A07) || !C24750yX.areEqual(this.A09, c186858qj.A09) || this.A03 != c186858qj.A03 || this.A04 != c186858qj.A04 || this.A0H != c186858qj.A0H || this.A0I != c186858qj.A0I || this.A0J != c186858qj.A0J || this.A0K != c186858qj.A0K || this.A0L != c186858qj.A0L || this.A0M != c186858qj.A0M) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((((C2N6.A04(this.A09, C2N6.A04(this.A07, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A06, (((C2N6.A04(this.A05, C2N6.A03(this.A08)) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02, this.A0A), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G))) * 31) + this.A03) * 31) + this.A04, this.A0H), this.A0I), this.A0J), this.A0K), this.A0L), this.A0M);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParticipantViewState{accessibilityString=");
        sbA0k.append(this.A08);
        sbA0k.append(", animatedImageUri=");
        sbA0k.append(this.A05);
        sbA0k.append(", audioImportantForAccessibility=");
        sbA0k.append(this.A00);
        sbA0k.append(", buttonsPosition=");
        sbA0k.append(this.A01);
        sbA0k.append(", emojiReactionViewModel=");
        sbA0k.append(this.A06);
        sbA0k.append(", expandButtonState=");
        sbA0k.append(this.A02);
        sbA0k.append(", hasAudioStatus=");
        sbA0k.append(this.A0A);
        sbA0k.append(", hasVideo=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isAudioOn=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isForSelf=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isGradientShown=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isScreenSharing=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isTopRow=");
        sbA0k.append(this.A0G);
        sbA0k.append(", participantKey=");
        sbA0k.append(this.A07);
        sbA0k.append(", participantName=");
        sbA0k.append(this.A09);
        sbA0k.append(", renderLocation=");
        sbA0k.append(this.A03);
        sbA0k.append(", roundCornerRadius=");
        sbA0k.append(this.A04);
        sbA0k.append(", shouldRoundCorners=");
        sbA0k.append(this.A0H);
        sbA0k.append(", shouldShowStatsOverlay=");
        sbA0k.append(this.A0I);
        sbA0k.append(", shouldShowTapToHideTooltip=");
        sbA0k.append(this.A0J);
        sbA0k.append(", shouldShowUserActionsButton=");
        sbA0k.append(this.A0K);
        sbA0k.append(", showParticipantDetails=");
        sbA0k.append(this.A0L);
        sbA0k.append(", showStopButtonInSelfView=");
        return AbstractC165647oU.A0c(sbA0k, this.A0M);
    }
}
