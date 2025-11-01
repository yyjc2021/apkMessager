package p000X;

import android.graphics.Rect;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8wj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189758wj extends C0JW {
    public final int A00;
    public final int A01;
    public final Rect A02;
    public final Rect A03;
    public final C186388pu A04;
    public final C9HU A05;
    public final AbstractC189798wn A06;
    public final AbstractC189798wn A07;
    public final List A08;
    public final Map A09;
    public final Map A0A;
    public final Function0 A0B;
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

    public C189758wj(Rect rect, Rect rect2, C186388pu c186388pu, C9HU c9hu, AbstractC189798wn abstractC189798wn, AbstractC189798wn abstractC189798wn2, List list, Map map, Map map2, Function0 function0, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        C24750yX.A0G(rect, 8);
        C24750yX.A0G(rect2, 9);
        C24750yX.A0G(function0, 10);
        this.A08 = list;
        this.A09 = map;
        this.A04 = c186388pu;
        this.A0A = map2;
        this.A00 = i;
        this.A01 = i2;
        this.A0G = z;
        this.A02 = rect;
        this.A03 = rect2;
        this.A0B = function0;
        this.A06 = abstractC189798wn;
        this.A07 = abstractC189798wn2;
        this.A0J = z2;
        this.A0E = z3;
        this.A0H = z4;
        this.A0F = z5;
        this.A05 = c9hu;
        this.A0L = z6;
        this.A0C = true;
        this.A0K = z7;
        this.A0D = z8;
        this.A0I = z9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189758wj) {
                C189758wj c189758wj = (C189758wj) obj;
                if (!C24750yX.areEqual(this.A08, c189758wj.A08) || !C24750yX.areEqual(this.A09, c189758wj.A09) || !C24750yX.areEqual(this.A04, c189758wj.A04) || !C24750yX.areEqual(this.A0A, c189758wj.A0A) || this.A00 != c189758wj.A00 || this.A01 != c189758wj.A01 || this.A0G != c189758wj.A0G || !C24750yX.areEqual(this.A02, c189758wj.A02) || !C24750yX.areEqual(this.A03, c189758wj.A03) || !C24750yX.areEqual(this.A0B, c189758wj.A0B) || !C24750yX.areEqual(this.A06, c189758wj.A06) || !C24750yX.areEqual(this.A07, c189758wj.A07) || this.A0J != c189758wj.A0J || this.A0E != c189758wj.A0E || this.A0H != c189758wj.A0H || this.A0F != c189758wj.A0F || !C24750yX.areEqual(this.A05, c189758wj.A05) || this.A0L != c189758wj.A0L || this.A0C != c189758wj.A0C || this.A0K != c189758wj.A0K || this.A0D != c189758wj.A0D || this.A0I != c189758wj.A0I) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A0B, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AbstractC56782gY.A01((((AnonymousClass002.A03(this.A0A, (AnonymousClass002.A03(this.A09, C18N.A06(this.A08)) + AnonymousClass001.A00(this.A04)) * 31) + this.A00) * 31) + this.A01) * 31, this.A0G)))) * 31)), this.A0J), this.A0E), this.A0H), this.A0F) + AbstractC93734aB.A02(this.A05)) * 31, this.A0L), this.A0C), this.A0K), this.A0D), this.A0I);
    }
}
