package p000X;

import android.graphics.Rect;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.8In */
/* loaded from: classes5.dex */
public final class C175828In implements InterfaceC22324Ajl {
    public static volatile Rect A0K;
    public static volatile AbstractC198729aC A0L;
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final Rect A05;
    public final InterfaceC22292AjF A06;
    public final ThreadKey A07;
    public final AbstractC198729aC A08;
    public final String A09;
    public final Set A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C175828In(C175818Im c175818Im) {
        this.A00 = c175818Im.A00;
        this.A04 = c175818Im.A04;
        this.A01 = c175818Im.A01;
        this.A08 = c175818Im.A08;
        this.A02 = c175818Im.A02;
        this.A03 = c175818Im.A03;
        this.A06 = c175818Im.A06;
        this.A0B = c175818Im.A0B;
        this.A0C = c175818Im.A0C;
        this.A0D = c175818Im.A0D;
        this.A0E = c175818Im.A0E;
        this.A0F = c175818Im.A0F;
        this.A0G = c175818Im.A0G;
        String str = c175818Im.A09;
        if (str == null) {
            C2N6.A07(str, "selfProfileURL");
            throw C0RU.createAndThrow();
        }
        this.A09 = str;
        this.A0H = c175818Im.A0H;
        this.A0I = c175818Im.A0I;
        this.A07 = c175818Im.A07;
        this.A0J = c175818Im.A0J;
        this.A05 = c175818Im.A05;
        this.A0A = Collections.unmodifiableSet(c175818Im.A0A);
    }

    public static void A00(C175818Im c175818Im, C8r3 c8r3) {
        c8r3.A0a(new C175828In(c175818Im));
    }

    @Override // p000X.InterfaceC22324Ajl
    public AbstractC198729aC AdK() {
        if (this.A0A.contains("callScreenLayout")) {
            return this.A08;
        }
        if (A0L == null) {
            synchronized (this) {
                if (A0L == null) {
                    A0L = C8G3.A00;
                }
            }
        }
        return A0L;
    }

    @Override // p000X.InterfaceC22324Ajl
    public Rect BOl() {
        if (this.A0A.contains("windowInsetsPadding")) {
            return this.A05;
        }
        if (A0K == null) {
            synchronized (this) {
                if (A0K == null) {
                    A0K = new Rect();
                }
            }
        }
        return A0K;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C175828In) {
                C175828In c175828In = (C175828In) obj;
                if (this.A00 != c175828In.A00 || this.A04 != c175828In.A04 || this.A01 != c175828In.A01 || !C24750yX.areEqual(AdK(), c175828In.AdK()) || this.A02 != c175828In.A02 || this.A03 != c175828In.A03 || !C24750yX.areEqual(this.A06, c175828In.A06) || this.A0B != c175828In.A0B || this.A0C != c175828In.A0C || this.A0D != c175828In.A0D || this.A0E != c175828In.A0E || this.A0F != c175828In.A0F || this.A0G != c175828In.A0G || !C24750yX.areEqual(this.A09, c175828In.A09) || this.A0H != c175828In.A0H || this.A0I != c175828In.A0I || !C24750yX.areEqual(this.A07, c175828In.A07) || this.A0J != c175828In.A0J || !C24750yX.areEqual(BOl(), c175828In.BOl())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(BOl(), C2N6.A02(C2N6.A04(this.A07, C2N6.A02(C2N6.A02(C2N6.A04(this.A09, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A06, (((C2N6.A04(AdK(), (C2N6.A01(Float.floatToIntBits(this.A00) + 31, this.A04) * 31) + Float.floatToIntBits(this.A01)) * 31) + this.A02) * 31) + this.A03), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G)), this.A0H), this.A0I)), this.A0J));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallViewState{additionalDrawerTopSpaceOffset=");
        sbA0k.append(this.A00);
        sbA0k.append(", callConnectedTimeStamp=");
        sbA0k.append(this.A04);
        sbA0k.append(", callContentOverlayAlpha=");
        sbA0k.append(this.A01);
        sbA0k.append(", callScreenLayout=");
        sbA0k.append(AdK());
        sbA0k.append(", callStage=");
        sbA0k.append(this.A02);
        sbA0k.append(", drawerOrientation=");
        sbA0k.append(this.A03);
        sbA0k.append(", foldingFeature=");
        sbA0k.append(this.A06);
        sbA0k.append(", isCoWatchShowing=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isCodecAvatarUsed=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isLandscape=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isMediaGridShowing=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isTabletSize=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isVideoCall=");
        sbA0k.append(this.A0G);
        sbA0k.append(", selfProfileURL=");
        sbA0k.append(this.A09);
        sbA0k.append(", shouldShowDebugIndicators=");
        sbA0k.append(this.A0H);
        sbA0k.append(", shouldUseDrawer=");
        sbA0k.append(this.A0I);
        sbA0k.append(", threadKey=");
        sbA0k.append(this.A07);
        sbA0k.append(", useHaloDrawerLandscapeFlexModeLayout=");
        sbA0k.append(this.A0J);
        sbA0k.append(", windowInsetsPadding=");
        return AbstractC165637oT.A0v(BOl(), sbA0k);
    }
}
