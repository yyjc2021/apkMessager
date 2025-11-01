package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189768wk implements InterfaceC21880Abz {
    public final int A00;
    public final int A01;
    public final long A02;
    public final Drawable A03;
    public final ThreadKey A04;
    public final C53062Yh A05;
    public final InterfaceC78183kB A06;
    public final CharSequence A07;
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

    public C189768wk(C208249ue c208249ue) {
        this.A02 = c208249ue.A02;
        this.A0A = c208249ue.A0A;
        this.A0B = c208249ue.A0B;
        this.A0C = c208249ue.A0C;
        this.A0D = c208249ue.A0D;
        this.A00 = c208249ue.A00;
        this.A0E = c208249ue.A0E;
        this.A0F = c208249ue.A0F;
        this.A0G = c208249ue.A0G;
        this.A0H = c208249ue.A0H;
        this.A0I = c208249ue.A0I;
        this.A08 = c208249ue.A08;
        this.A01 = c208249ue.A01;
        this.A09 = c208249ue.A09;
        this.A04 = c208249ue.A04;
        this.A07 = c208249ue.A07;
        this.A05 = c208249ue.A05;
        this.A06 = c208249ue.A06;
        this.A0J = c208249ue.A0J;
        this.A03 = c208249ue.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189768wk) {
                C189768wk c189768wk = (C189768wk) obj;
                if (this.A02 != c189768wk.A02 || this.A0A != c189768wk.A0A || this.A0B != c189768wk.A0B || this.A0C != c189768wk.A0C || this.A0D != c189768wk.A0D || this.A00 != c189768wk.A00 || this.A0E != c189768wk.A0E || this.A0F != c189768wk.A0F || this.A0G != c189768wk.A0G || this.A0H != c189768wk.A0H || this.A0I != c189768wk.A0I || !C24750yX.areEqual(this.A08, c189768wk.A08) || this.A01 != c189768wk.A01 || !C24750yX.areEqual(this.A09, c189768wk.A09) || !C24750yX.areEqual(this.A04, c189768wk.A04) || !C24750yX.areEqual(this.A07, c189768wk.A07) || !C24750yX.areEqual(this.A05, c189768wk.A05) || !C24750yX.areEqual(this.A06, c189768wk.A06) || this.A0J != c189768wk.A0J || !C24750yX.areEqual(this.A03, c189768wk.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A07, C2N6.A04(this.A04, C2N6.A04(this.A09, (C2N6.A04(this.A08, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C18O.A00(this.A02) + 31, this.A0A), this.A0B), this.A0C), this.A0D) * 31) + this.A00, this.A0E), this.A0F), this.A0G), this.A0H), this.A0I)) * 31) + this.A01))))), this.A0J));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallStatusViewState{callStartTimestamp=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC22351AkC.A00(33));
        sbA0k.append(this.A0A);
        sbA0k.append(", isInLandscapeFlexMode=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isLocalVideoOn=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isPictureInPictureMode=");
        sbA0k.append(this.A0D);
        sbA0k.append(", orientation=");
        sbA0k.append(this.A00);
        sbA0k.append(", shouldAnimateStatusText=");
        sbA0k.append(this.A0E);
        sbA0k.append(", showCallTimer=");
        sbA0k.append(this.A0F);
        sbA0k.append(", showCameraToggle=");
        sbA0k.append(this.A0G);
        sbA0k.append(", showVideoRequestedIcon=");
        sbA0k.append(this.A0H);
        sbA0k.append(", showZeroRatingIncomingNotice=");
        sbA0k.append(this.A0I);
        sbA0k.append(", statusFirstLineText=");
        sbA0k.append(this.A08);
        sbA0k.append(", statusFirstLineTextIconRes=");
        sbA0k.append(this.A01);
        sbA0k.append(", statusSecondLineText=");
        sbA0k.append(this.A09);
        sbA0k.append(", threadKey=");
        sbA0k.append(this.A04);
        sbA0k.append(", threadName=");
        sbA0k.append((Object) this.A07);
        sbA0k.append(", threadNameData=");
        sbA0k.append(this.A05);
        sbA0k.append(", threadTileViewData=");
        sbA0k.append(this.A06);
        sbA0k.append(", useHaloLayout=");
        sbA0k.append(this.A0J);
        sbA0k.append(", videoRequestedIcon=");
        return AbstractC165637oT.A0v(this.A03, sbA0k);
    }
}
