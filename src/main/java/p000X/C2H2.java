package p000X;

import android.graphics.Rect;
import java.util.List;

/* renamed from: X.2H2 */
/* loaded from: classes2.dex */
public final class C2H2 {
    public int A00;
    public int A01;
    public long A02;
    public AbstractC56240Ryp A03;
    public InterfaceC44806L6l A04;
    public AbstractC63602uL A06;
    public AbstractC63602uL A07;
    public AbstractC63602uL A08;
    public AbstractC63602uL A09;
    public AbstractC63602uL A0A;
    public InterfaceC44614KzY A0B;
    public Object A0C;
    public List A0D;
    public boolean A0E;
    public boolean A0F;
    public final float A0J;
    public final float A0K;
    public final Rect A0L;
    public final C49R A0M;
    public boolean A0G = false;
    public boolean A0I = false;
    public boolean A0H = false;
    public C2H3 A05 = null;

    public C2H2(Rect rect, AbstractC56240Ryp abstractC56240Ryp, InterfaceC44806L6l interfaceC44806L6l, AbstractC63602uL abstractC63602uL, AbstractC63602uL abstractC63602uL2, AbstractC63602uL abstractC63602uL3, AbstractC63602uL abstractC63602uL4, AbstractC63602uL abstractC63602uL5, InterfaceC44614KzY interfaceC44614KzY, C49R c49r, Object obj, List list, float f, float f2, int i, int i2, long j, boolean z, boolean z2) {
        this.A0M = c49r;
        this.A0K = f;
        this.A0J = f2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A0F = z;
        this.A0C = obj;
        this.A0E = z2;
        this.A08 = abstractC63602uL;
        this.A0A = abstractC63602uL2;
        this.A06 = abstractC63602uL3;
        this.A09 = abstractC63602uL4;
        this.A07 = abstractC63602uL5;
        this.A04 = interfaceC44806L6l;
        this.A0B = interfaceC44614KzY;
        this.A0L = rect;
        this.A03 = abstractC56240Ryp;
        this.A0D = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2H2) {
                C2H2 c2h2 = (C2H2) obj;
                if (!C24750yX.areEqual(this.A0M, c2h2.A0M) || Float.compare(this.A0K, c2h2.A0K) != 0 || Float.compare(this.A0J, c2h2.A0J) != 0 || this.A01 != c2h2.A01 || this.A00 != c2h2.A00 || this.A02 != c2h2.A02 || this.A0F != c2h2.A0F || this.A0G != c2h2.A0G || !C24750yX.areEqual(this.A0C, c2h2.A0C) || this.A0I != c2h2.A0I || this.A0E != c2h2.A0E || this.A0H != c2h2.A0H || !C24750yX.areEqual(this.A08, c2h2.A08) || !C24750yX.areEqual(this.A0A, c2h2.A0A) || !C24750yX.areEqual(this.A06, c2h2.A06) || !C24750yX.areEqual(this.A09, c2h2.A09) || !C24750yX.areEqual(this.A07, c2h2.A07) || !C24750yX.areEqual(this.A04, c2h2.A04) || !C24750yX.areEqual(this.A0B, c2h2.A0B) || !C24750yX.areEqual(this.A05, c2h2.A05) || !C24750yX.areEqual(this.A0L, c2h2.A0L) || !C24750yX.areEqual(this.A03, c2h2.A03) || !C24750yX.areEqual(this.A0D, c2h2.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A0L, (((((((((((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A01(this.A02, (((C18N.A01(C18N.A01(C18N.A06(this.A0M), this.A0K), this.A0J) + this.A01) * 31) + this.A00) * 31), this.A0F), this.A0G) + AnonymousClass001.A00(this.A0C)) * 31, this.A0I), this.A0E), this.A0H) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31;
        List list = this.A0D;
        return iA03 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("YogaLayoutOutput(yogaNode=");
        sbA0k.append(this.A0M);
        sbA0k.append(", widthFromStyle=");
        sbA0k.append(this.A0K);
        sbA0k.append(", heightFromStyle=");
        sbA0k.append(this.A0J);
        sbA0k.append(", _widthSpec=");
        sbA0k.append(this.A01);
        sbA0k.append(", _heightSpec=");
        sbA0k.append(this.A00);
        sbA0k.append(", _lastMeasuredSize=");
        sbA0k.append(this.A02);
        sbA0k.append(", _isCachedLayout=");
        sbA0k.append(this.A0F);
        sbA0k.append(", _isDiffedLayout=");
        sbA0k.append(this.A0G);
        sbA0k.append(", _layoutData=");
        sbA0k.append(this.A0C);
        sbA0k.append(", _wasMeasured=");
        sbA0k.append(this.A0I);
        sbA0k.append(", _cachedMeasuresValid=");
        sbA0k.append(this.A0E);
        sbA0k.append(", _measureHadExceptions=");
        sbA0k.append(this.A0H);
        sbA0k.append(", _contentRenderUnit=");
        sbA0k.append(this.A08);
        sbA0k.append(", _hostRenderUnit=");
        sbA0k.append(this.A0A);
        sbA0k.append(", _backgroundRenderUnit=");
        sbA0k.append(this.A06);
        sbA0k.append(", _foregroundRenderUnit=");
        sbA0k.append(this.A09);
        sbA0k.append(", _borderRenderUnit=");
        sbA0k.append(this.A07);
        sbA0k.append(", _diffNode=");
        sbA0k.append(this.A04);
        sbA0k.append(", _delegate=");
        sbA0k.append(this.A0B);
        sbA0k.append(", _actualDeferredNodeResult=");
        sbA0k.append(this.A05);
        sbA0k.append(", _adjustedBounds=");
        sbA0k.append(this.A0L);
        sbA0k.append(", _stateReads=");
        sbA0k.append(this.A03);
        sbA0k.append(", _effects=");
        return AnonymousClass001.A0a(this.A0D, sbA0k);
    }
}
