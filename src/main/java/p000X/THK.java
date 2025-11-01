package p000X;

/* loaded from: classes11.dex */
public final class THK {
    public int A00;
    public Object A01;
    public final C58610TZj A02;

    public THK(C58610TZj c58610TZj, Object obj, int i) {
        this.A02 = c58610TZj;
        this.A00 = i;
        this.A01 = obj;
    }

    public final int A00() {
        return this.A00;
    }

    public final C58610TZj A01() {
        return this.A02;
    }

    public final Object A02() {
        return this.A01;
    }

    public final void A03(int i) {
        this.A00 = i;
    }

    public final void A04(Object obj) {
        this.A01 = obj;
    }

    public final boolean A05() {
        C42121sv c42121sv;
        C58610TZj c58610TZj = this.A02;
        Object obj = this.A01;
        if (obj == null || (c42121sv = c58610TZj.A03) == null) {
            return true;
        }
        if (obj instanceof UC0) {
            C24750yX.A0K((UC0) obj, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
            return !S5R.A01(r3).AS5(r3.Ahv().A04, c42121sv.A04(r3));
        }
        if (!(obj instanceof AbstractC56240Ryp)) {
            return true;
        }
        AbstractC56240Ryp abstractC56240Ryp = (AbstractC56240Ryp) obj;
        if (abstractC56240Ryp.A01 == 0) {
            return false;
        }
        Object[] objArr = abstractC56240Ryp.A03;
        long[] jArr = abstractC56240Ryp.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        Object objA0g = AbstractC56224RyX.A0g(objArr, i, i2);
                        if (!(objA0g instanceof UC0)) {
                            return true;
                        }
                        C24750yX.A0K((UC0) objA0g, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                        if (!S5R.A01(r11).AS5(r11.Ahv().A04, c42121sv.A04(r11))) {
                            return true;
                        }
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return false;
                }
            }
            if (i == length) {
                return false;
            }
            i++;
        }
    }
}
