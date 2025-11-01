package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.Set;

/* renamed from: X.ADk */
/* loaded from: classes5.dex */
public final class C21229ADk implements InterfaceC21880Abz {
    public static volatile Point A0N;
    public static volatile Rect A0O;
    public int A00;
    public int A01;
    public Point A02;
    public Rect A03;
    public Rect A04;
    public String A05;
    public String A06;
    public Set A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    private Point A00() {
        if (this.A07.contains("mediaGridSize")) {
            return this.A02;
        }
        if (A0N == null) {
            synchronized (this) {
                if (A0N == null) {
                    A0N = new Point();
                }
            }
        }
        return A0N;
    }

    public Rect A01() {
        if (this.A07.contains("windowInsetsPadding")) {
            return this.A04;
        }
        if (A0O == null) {
            synchronized (this) {
                if (A0O == null) {
                    A0O = new Rect();
                }
            }
        }
        return A0O;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21229ADk) {
                C21229ADk c21229ADk = (C21229ADk) obj;
                if (!C24750yX.areEqual(this.A05, c21229ADk.A05) || !C24750yX.areEqual(this.A06, c21229ADk.A06) || this.A00 != c21229ADk.A00 || !C24750yX.areEqual(this.A03, c21229ADk.A03) || this.A08 != c21229ADk.A08 || this.A09 != c21229ADk.A09 || this.A0A != c21229ADk.A0A || this.A0B != c21229ADk.A0B || this.A0C != c21229ADk.A0C || this.A0D != c21229ADk.A0D || this.A0E != c21229ADk.A0E || this.A0F != c21229ADk.A0F || this.A0G != c21229ADk.A0G || this.A0H != c21229ADk.A0H || this.A0I != c21229ADk.A0I || this.A0J != c21229ADk.A0J || !C24750yX.areEqual(A00(), c21229ADk.A00()) || this.A01 != c21229ADk.A01 || this.A0K != c21229ADk.A0K || this.A0L != c21229ADk.A0L || this.A0M != c21229ADk.A0M || !C24750yX.areEqual(A01(), c21229ADk.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(A00(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A03, (C2N6.A04(this.A06, C2N6.A03(this.A05)) * 31) + this.A00), this.A08), this.A09), this.A0A), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G), this.A0H), this.A0I), this.A0J)) * 31) + this.A01, this.A0K), this.A0L), this.A0M));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RtcMediaGridViewState{backgroundImageUrl=");
        sbA0k.append(this.A05);
        sbA0k.append(", coWatchBlurredImageUri=");
        sbA0k.append(this.A06);
        sbA0k.append(", drawerHeight=");
        sbA0k.append(this.A00);
        sbA0k.append(", foldingFeatureBounds=");
        sbA0k.append(this.A03);
        sbA0k.append(", isBackgroundBlack=");
        sbA0k.append(this.A08);
        sbA0k.append(", isCoplayPlayerVisible=");
        sbA0k.append(this.A09);
        sbA0k.append(", isCowatchPlayerVisible=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isEffectListTabsVisible=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isEffectsTrayOpen=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isLocalMediaShareMirrorVisible=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isMediaSyncPlaybackVisible=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isOldCallControlsVisible=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isPipMode=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isPortrait=");
        sbA0k.append(this.A0H);
        sbA0k.append(", isReelsPlayerVisibile=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isVideoCall=");
        sbA0k.append(this.A0J);
        sbA0k.append(", mediaGridSize=");
        sbA0k.append(A00());
        sbA0k.append(", numShownParticipants=");
        sbA0k.append(this.A01);
        sbA0k.append(", showCoplayE2EEMessage=");
        sbA0k.append(this.A0K);
        sbA0k.append(", showMediaSyncE2EEMessage=");
        sbA0k.append(this.A0L);
        sbA0k.append(", useFullscreenParticipants=");
        sbA0k.append(this.A0M);
        sbA0k.append(", windowInsetsPadding=");
        return AbstractC165637oT.A0v(A01(), sbA0k);
    }
}
