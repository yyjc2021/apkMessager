package p000X;

import android.graphics.Rect;

/* renamed from: X.8wd */
/* loaded from: classes5.dex */
public final class C189698wd extends C0JW implements InterfaceC21880Abz {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final Rect A04;
    public final InterfaceC22286Aj6 A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C189698wd(Rect rect, InterfaceC22286Aj6 interfaceC22286Aj6, float f, float f2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        C24750yX.A0G(rect, 5);
        this.A03 = i;
        this.A02 = i2;
        this.A0A = z;
        this.A05 = interfaceC22286Aj6;
        this.A04 = rect;
        this.A08 = z2;
        this.A07 = z3;
        this.A00 = f;
        this.A09 = z4;
        this.A01 = f2;
        this.A0C = z5;
        this.A06 = z6;
        this.A0E = z7;
        this.A0F = z8;
        this.A0D = z9;
        this.A0B = z10;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189698wd) {
                C189698wd c189698wd = (C189698wd) obj;
                if (this.A03 != c189698wd.A03 || this.A02 != c189698wd.A02 || this.A0A != c189698wd.A0A || !C24750yX.areEqual(this.A05, c189698wd.A05) || !C24750yX.areEqual(this.A04, c189698wd.A04) || this.A08 != c189698wd.A08 || this.A07 != c189698wd.A07 || Float.compare(this.A00, c189698wd.A00) != 0 || this.A09 != c189698wd.A09 || Float.compare(this.A01, c189698wd.A01) != 0 || this.A0C != c189698wd.A0C || this.A06 != c189698wd.A06 || this.A0E != c189698wd.A0E || this.A0F != c189698wd.A0F || this.A0D != c189698wd.A0D || this.A0B != c189698wd.A0B) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A01(AbstractC56782gY.A01(C18N.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, (AbstractC56782gY.A01(((this.A03 * 31) + this.A02) * 31, this.A0A) + AnonymousClass001.A00(this.A05)) * 31), this.A08), this.A07), this.A00), this.A09), this.A01), this.A0C), this.A06), this.A0E), this.A0F), this.A0D), this.A0B);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ActiveDrawerContainerViewState(visibilityState=");
        sbA0k.append(this.A03);
        sbA0k.append(", requestedDrawerState=");
        sbA0k.append(this.A02);
        sbA0k.append(", isSecondRowShownInCollapsedDrawer=");
        sbA0k.append(this.A0A);
        sbA0k.append(", requestedPlugin=");
        sbA0k.append(this.A05);
        sbA0k.append(", windowInsets=");
        sbA0k.append(this.A04);
        sbA0k.append(", isParticipantOverflowPillVisible=");
        sbA0k.append(this.A08);
        sbA0k.append(", isParticipantOverflowPillForScrollableGridVisible=");
        sbA0k.append(this.A07);
        sbA0k.append(", participantOverflowPillAlpha=");
        sbA0k.append(this.A00);
        sbA0k.append(", isPendingApprovalsIndicatorVisible=");
        sbA0k.append(this.A09);
        sbA0k.append(", pendingApprovalsIndicatorAlpha=");
        sbA0k.append(this.A01);
        sbA0k.append(", isTabletSize=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isE2eeDisclaimerShown=");
        sbA0k.append(this.A06);
        sbA0k.append(", shouldPullUpHaloDrawerSheet=");
        sbA0k.append(this.A0E);
        sbA0k.append(", wasStartedWithVideo=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isVideoCall=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isSpeakerPhone=");
        sbA0k.append(this.A0B);
        return C18P.A0o(sbA0k);
    }

    public C189698wd() {
        this(new Rect(), null, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false, false, false, false, false);
    }
}
