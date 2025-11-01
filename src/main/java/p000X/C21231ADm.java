package p000X;

import android.graphics.Rect;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: X.ADm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21231ADm implements InterfaceC21880Abz {
    public static volatile Rect A0I;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Rect A03;
    public final BOE A04;
    public final C194739Gn A05;
    public final Integer A06;
    public final List A07;
    public final Set A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    public C21231ADm(C208229ub c208229ub) {
        this.A06 = c208229ub.A06;
        this.A04 = c208229ub.A04;
        this.A09 = c208229ub.A09;
        this.A0A = c208229ub.A0A;
        this.A0B = c208229ub.A0B;
        this.A0C = c208229ub.A0C;
        this.A0D = c208229ub.A0D;
        this.A0E = c208229ub.A0E;
        this.A0F = c208229ub.A0F;
        this.A0G = c208229ub.A0G;
        this.A05 = c208229ub.A05;
        this.A07 = c208229ub.A07;
        this.A00 = c208229ub.A00;
        this.A01 = c208229ub.A01;
        this.A02 = c208229ub.A02;
        this.A0H = c208229ub.A0H;
        this.A03 = c208229ub.A03;
        this.A08 = Collections.unmodifiableSet(c208229ub.A08);
    }

    public Rect A00() {
        if (this.A08.contains("windowInsetsPadding")) {
            return this.A03;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    A0I = new Rect();
                }
            }
        }
        return A0I;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21231ADm) {
                C21231ADm c21231ADm = (C21231ADm) obj;
                if (this.A06 != c21231ADm.A06 || !C24750yX.areEqual(this.A04, c21231ADm.A04) || this.A09 != c21231ADm.A09 || this.A0A != c21231ADm.A0A || this.A0B != c21231ADm.A0B || this.A0C != c21231ADm.A0C || this.A0D != c21231ADm.A0D || this.A0E != c21231ADm.A0E || this.A0F != c21231ADm.A0F || this.A0G != c21231ADm.A0G || !C24750yX.areEqual(this.A05, c21231ADm.A05) || !C24750yX.areEqual(this.A07, c21231ADm.A07) || this.A00 != c21231ADm.A00 || this.A01 != c21231ADm.A01 || this.A02 != c21231ADm.A02 || this.A0H != c21231ADm.A0H || !C24750yX.areEqual(A00(), c21231ADm.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A02((((((C2N6.A04(this.A07, C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A04, AbstractC165647oU.A09(this.A06) + 31), this.A09), this.A0A), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G))) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02, this.A0H));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoplayContainerViewState{ctaButtonState=");
        sbA0k.append(AbstractC202459iz.A00(this.A06));
        sbA0k.append(", gameInfo=");
        sbA0k.append(this.A04);
        sbA0k.append(", hasWebViewCrashed=");
        sbA0k.append(this.A09);
        sbA0k.append(", isCloseButtonVisible=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isDmaGamingConsentUndecided=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isDmaGamingNotConsented=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isE2eeDisclaimerLabelVisible=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isErrorState=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isNonJoinerState=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isProgressViewVisible=");
        sbA0k.append(this.A0G);
        sbA0k.append(", matchInfo=");
        sbA0k.append(this.A05);
        sbA0k.append(", matchParticipants=");
        sbA0k.append(this.A07);
        sbA0k.append(", numPlayers=");
        sbA0k.append(this.A00);
        sbA0k.append(", orientation=");
        sbA0k.append(this.A01);
        sbA0k.append(AnonymousClass000.A00(87));
        sbA0k.append(this.A02);
        sbA0k.append(", wasProgressViewTapped=");
        sbA0k.append(this.A0H);
        sbA0k.append(", windowInsetsPadding=");
        return AbstractC165637oT.A0v(A00(), sbA0k);
    }
}
