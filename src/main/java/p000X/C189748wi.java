package p000X;

import android.graphics.Rect;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.8wi */
/* loaded from: classes5.dex */
public final class C189748wi implements InterfaceC21880Abz {
    public static volatile Rect A0F;
    public static volatile AbstractC198729aC A0G;
    public static volatile Integer A0H;
    public final int A00;
    public final int A01;
    public final C186348pq A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final Rect A0B;
    public final AbstractC198729aC A0C;
    public final Integer A0D;
    public final Set A0E;

    public C189748wi(Rect rect, C186348pq c186348pq, AbstractC198729aC abstractC198729aC, Integer num, Set set, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.A0C = abstractC198729aC;
        this.A00 = i;
        this.A0D = num;
        this.A03 = z;
        this.A04 = z2;
        this.A05 = z3;
        this.A06 = z4;
        this.A07 = z5;
        this.A08 = z6;
        this.A09 = z7;
        this.A02 = c186348pq;
        this.A0A = z8;
        this.A01 = i2;
        this.A0B = rect;
        this.A0E = Collections.unmodifiableSet(set);
    }

    private Rect A00() {
        if (this.A0E.contains("windowInsetsPadding")) {
            return this.A0B;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = new Rect();
                }
            }
        }
        return A0F;
    }

    private AbstractC198729aC A01() {
        if (this.A0E.contains("callScreenLayout")) {
            return this.A0C;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = C8G3.A00;
                }
            }
        }
        return A0G;
    }

    private Integer A02() {
        if (this.A0E.contains("gridSummaryRole")) {
            return this.A0D;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = C0RG.A00;
                }
            }
        }
        return A0H;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189748wi) {
                C189748wi c189748wi = (C189748wi) obj;
                if (!C24750yX.areEqual(A01(), c189748wi.A01()) || this.A00 != c189748wi.A00 || A02() != c189748wi.A02() || this.A03 != c189748wi.A03 || this.A04 != c189748wi.A04 || this.A05 != c189748wi.A05 || this.A06 != c189748wi.A06 || this.A07 != c189748wi.A07 || this.A08 != c189748wi.A08 || this.A09 != c189748wi.A09 || !C24750yX.areEqual(this.A02, c189748wi.A02) || this.A0A != c189748wi.A0A || this.A01 != c189748wi.A01 || !C24750yX.areEqual(A00(), c189748wi.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), (C2N6.A02(C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((((C2N6.A03(A01()) * 31) + this.A00) * 31 * 31) + AbstractC165647oU.A09(A02()), this.A03), this.A04), this.A05), this.A06), this.A07), this.A08), this.A09)), this.A0A) * 31) + this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MultiParticipantViewState{callScreenLayout=");
        sbA0k.append(A01());
        sbA0k.append(", dominantSpeakerModeBottomMargin=");
        sbA0k.append(this.A00);
        sbA0k.append(", gridContentDescription=");
        sbA0k.append((String) null);
        sbA0k.append(", gridSummaryRole=");
        Integer numA02 = A02();
        sbA0k.append(numA02 != null ? AbstractC41809Jo2.A02(numA02) : StrictModeDI.empty);
        sbA0k.append(", isAnimateOmniGridItemsEnabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", isCallBackgroundShown=");
        sbA0k.append(this.A04);
        sbA0k.append(", isCallControlVisible=");
        sbA0k.append(this.A05);
        sbA0k.append(", isCoplayActive=");
        sbA0k.append(this.A06);
        sbA0k.append(", isDrawerOpen=");
        sbA0k.append(this.A07);
        sbA0k.append(", isEffectOverlayViewActive=");
        sbA0k.append(this.A08);
        sbA0k.append(", isLocalMediaShareShown=");
        sbA0k.append(this.A09);
        sbA0k.append(", omniGridViewModel=");
        sbA0k.append(this.A02);
        sbA0k.append(", shouldUseGradientCallBackground=");
        sbA0k.append(this.A0A);
        sbA0k.append(", videoMode=");
        sbA0k.append(this.A01);
        sbA0k.append(", windowInsetsPadding=");
        return AbstractC165637oT.A0v(A00(), sbA0k);
    }
}
