package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.8KW */
/* loaded from: classes5.dex */
public final class C8KW implements InterfaceC21880Abz {
    public static volatile Point A0b;
    public static volatile Rect A0c;
    public static volatile AbstractC198729aC A0d;
    public static volatile Integer A0e;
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
    public final Point A0C;
    public final Rect A0D;
    public final EnumC34131dQ A0E;
    public final AbstractC198729aC A0F;
    public final C53062Yh A0G;
    public final Integer A0H;
    public final String A0I;
    public final String A0J;
    public final Set A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;

    public C8KW(C8KV c8kv) {
        this.A0L = c8kv.A0L;
        this.A0F = c8kv.A0F;
        this.A00 = c8kv.A00;
        this.A01 = c8kv.A01;
        this.A0H = c8kv.A0H;
        this.A02 = c8kv.A02;
        this.A03 = c8kv.A03;
        this.A04 = c8kv.A04;
        this.A0M = c8kv.A0M;
        this.A05 = c8kv.A05;
        this.A06 = c8kv.A06;
        this.A07 = c8kv.A07;
        this.A0E = c8kv.A0E;
        this.A0I = c8kv.A0I;
        this.A0G = c8kv.A0G;
        this.A0N = c8kv.A0N;
        this.A0O = c8kv.A0O;
        this.A0P = c8kv.A0P;
        this.A0Q = c8kv.A0Q;
        this.A0R = c8kv.A0R;
        this.A0S = c8kv.A0S;
        this.A0T = c8kv.A0T;
        this.A0U = c8kv.A0U;
        this.A0V = c8kv.A0V;
        this.A0W = c8kv.A0W;
        this.A0X = c8kv.A0X;
        this.A0Y = c8kv.A0Y;
        this.A0Z = c8kv.A0Z;
        this.A0a = c8kv.A0a;
        this.A0C = c8kv.A0C;
        this.A08 = c8kv.A08;
        this.A09 = c8kv.A09;
        this.A0J = c8kv.A0J;
        this.A0A = c8kv.A0A;
        this.A0B = c8kv.A0B;
        this.A0D = c8kv.A0D;
        this.A0K = Collections.unmodifiableSet(c8kv.A0K);
    }

    @NeverInline
    public static void A00(C8KV c8kv, C8r3 c8r3) {
        c8r3.A0a(new C8KW(c8kv));
    }

    public Point A01() {
        if (this.A0K.contains("mediaGridSize")) {
            return this.A0C;
        }
        if (A0b == null) {
            synchronized (this) {
                if (A0b == null) {
                    A0b = new Point();
                }
            }
        }
        return A0b;
    }

    public Rect A02() {
        if (this.A0K.contains("windowInsetsPadding")) {
            return this.A0D;
        }
        if (A0c == null) {
            synchronized (this) {
                if (A0c == null) {
                    A0c = new Rect();
                }
            }
        }
        return A0c;
    }

    public AbstractC198729aC A03() {
        if (this.A0K.contains("callScreenLayout")) {
            return this.A0F;
        }
        if (A0d == null) {
            synchronized (this) {
                if (A0d == null) {
                    A0d = C8G3.A00;
                }
            }
        }
        return A0d;
    }

    public Integer A04() {
        if (this.A0K.contains("controlsState")) {
            return this.A0H;
        }
        if (A0e == null) {
            synchronized (this) {
                if (A0e == null) {
                    A0e = C0RG.A00;
                }
            }
        }
        return A0e;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8KW) {
                C8KW c8kw = (C8KW) obj;
                if (this.A0L != c8kw.A0L || !C24750yX.areEqual(A03(), c8kw.A03()) || this.A00 != c8kw.A00 || this.A01 != c8kw.A01 || A04() != c8kw.A04() || this.A02 != c8kw.A02 || this.A03 != c8kw.A03 || this.A04 != c8kw.A04 || this.A0M != c8kw.A0M || this.A05 != c8kw.A05 || this.A06 != c8kw.A06 || this.A07 != c8kw.A07 || this.A0E != c8kw.A0E || !C24750yX.areEqual(this.A0I, c8kw.A0I) || !C24750yX.areEqual(this.A0G, c8kw.A0G) || this.A0N != c8kw.A0N || this.A0O != c8kw.A0O || this.A0P != c8kw.A0P || this.A0Q != c8kw.A0Q || this.A0R != c8kw.A0R || this.A0S != c8kw.A0S || this.A0T != c8kw.A0T || this.A0U != c8kw.A0U || this.A0V != c8kw.A0V || this.A0W != c8kw.A0W || this.A0X != c8kw.A0X || this.A0Y != c8kw.A0Y || this.A0Z != c8kw.A0Z || this.A0a != c8kw.A0a || !C24750yX.areEqual(A01(), c8kw.A01()) || this.A08 != c8kw.A08 || this.A09 != c8kw.A09 || !C24750yX.areEqual(this.A0J, c8kw.A0J) || this.A0A != c8kw.A0A || this.A0B != c8kw.A0B || !C24750yX.areEqual(A02(), c8kw.A02())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = (((((C2N6.A02((((((((((((C2N6.A04(A03(), C2N6.A05(this.A0L)) * 31) + this.A00) * 31) + this.A01) * 31) + AbstractC165647oU.A09(A04())) * 31) + this.A02) * 31) + this.A03) * 31) + this.A04, this.A0M) * 31) + this.A05) * 31) + this.A06) * 31) + this.A07;
        EnumC34131dQ enumC34131dQ = this.A0E;
        return C2N6.A04(A02(), (((C2N6.A04(this.A0J, (((C2N6.A04(A01(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0G, C2N6.A04(this.A0I, (iA02 * 31) + (enumC34131dQ != null ? enumC34131dQ.ordinal() : -1))), this.A0N), this.A0O), this.A0P), this.A0Q), this.A0R), this.A0S), this.A0T), this.A0U), this.A0V), this.A0W), this.A0X), this.A0Y), this.A0Z), this.A0a)) * 31) + this.A08) * 31) + this.A09) * 31) + this.A0A) * 31) + this.A0B);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ActiveCallControlsViewState{areCameraControlsShown=");
        sbA0k.append(this.A0L);
        sbA0k.append(", callScreenLayout=");
        sbA0k.append(A03());
        sbA0k.append(", coexControlsRootHeight=");
        sbA0k.append(this.A00);
        sbA0k.append(", controlsRootDefaultBottomPadding=");
        sbA0k.append(this.A01);
        sbA0k.append(", controlsState=");
        Integer numA04 = A04();
        if (numA04 != null) {
            switch (numA04.intValue()) {
                case 1:
                    str = "CONTROLS_GONE";
                    break;
                case 2:
                    str = "EMOJI_REACTION_TRAY";
                    break;
                case 3:
                    str = "EFFECTS_CONTROLS";
                    break;
                default:
                    str = "INCALL_CONTROLS";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", dominantSpeakerMarginBottomPx=");
        sbA0k.append(this.A02);
        sbA0k.append(", drawerMarginBottomPx=");
        sbA0k.append(this.A03);
        sbA0k.append(", drawerMarginRightPx=");
        sbA0k.append(this.A04);
        sbA0k.append(", effectsActivated=");
        sbA0k.append(this.A0M);
        sbA0k.append(", expressionListHeightPx=");
        sbA0k.append(this.A05);
        sbA0k.append(", expressionListMarginBottomPx=");
        sbA0k.append(this.A06);
        sbA0k.append(", headerDetailsButtonContentDescription=");
        sbA0k.append(this.A07);
        sbA0k.append(", headerStatusIcon=");
        sbA0k.append(this.A0E);
        sbA0k.append(", headerStatusLine=");
        sbA0k.append(this.A0I);
        sbA0k.append(", headerThreadViewData=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isActionBarApplicable=");
        sbA0k.append(this.A0N);
        sbA0k.append(", isActiveEffectApplied=");
        sbA0k.append(this.A0O);
        sbA0k.append(", isAudioRecodingDisabledDialogShown=");
        sbA0k.append(this.A0P);
        sbA0k.append(", isEffectHeaderVisible=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", isHaloPendingApprovalsIndicatorVisible=");
        sbA0k.append(this.A0R);
        sbA0k.append(", isInCall=");
        sbA0k.append(this.A0S);
        sbA0k.append(", isInCoexMode=");
        sbA0k.append(this.A0T);
        sbA0k.append(", isIndicatorOnRight=");
        sbA0k.append(this.A0U);
        sbA0k.append(", isLinkAdmin=");
        sbA0k.append(this.A0V);
        sbA0k.append(", isLinkLocked=");
        sbA0k.append(this.A0W);
        sbA0k.append(", isLocalVideoOn=");
        sbA0k.append(this.A0X);
        sbA0k.append(", isParticipantOverflowPillForScrollableGridVisible=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", isParticipantOverflowPillVisible=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", isPendingApprovalsIndicatorVisible=");
        sbA0k.append(this.A0a);
        sbA0k.append(", mediaGridSize=");
        sbA0k.append(A01());
        sbA0k.append(AbstractC36434HSp.A00(163));
        sbA0k.append(this.A08);
        sbA0k.append(", portraitCallControlsRootWrapperHeightPx=");
        sbA0k.append(this.A09);
        sbA0k.append(", raiseHandQueueStatusLine=");
        sbA0k.append(this.A0J);
        sbA0k.append(", rosterSheetHeightPx=");
        sbA0k.append(this.A0A);
        sbA0k.append(", sidebarLeftMargin=");
        sbA0k.append(this.A0B);
        sbA0k.append(", windowInsetsPadding=");
        return AbstractC165637oT.A0v(A02(), sbA0k);
    }
}
