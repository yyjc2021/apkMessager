package p000X;

import com.facebook.rtc.views.omnigrid.OmniGridLayoutManager;

/* renamed from: X.8H9 */
/* loaded from: classes5.dex */
public final class C8H9 {
    public final /* synthetic */ C189628wW A00;

    public C8H9(C189628wW c189628wW) {
        this.A00 = c189628wW;
    }

    public void A00(int i) {
        int i2;
        AbstractC1928497y abstractC1928497y;
        C189628wW c189628wW = this.A00;
        C189628wW.A05(c189628wW, i);
        C02M.A05("OmniGridView.updateTransparencyForLayoutPosition", 1296748016);
        try {
            C44C c44cA0m = c189628wW.A0F.A0m(i, false);
            if (!(c44cA0m instanceof AbstractC1928497y) || (abstractC1928497y = (AbstractC1928497y) c44cA0m) == null) {
                i2 = 629145732;
            } else {
                if (!abstractC1928497y.equals(c189628wW.A04)) {
                    OmniGridLayoutManager omniGridLayoutManager = c189628wW.A0H;
                    C8H8 c8h8 = omniGridLayoutManager.A07;
                    float f = 1.0f;
                    if (c8h8.A04 != 0) {
                        float fA00 = ((C189998xD) c8h8.A09.get(i)).A02.A00(omniGridLayoutManager.A1q());
                        if (fA00 < 0.5f) {
                            float f2 = (fA00 * 1.4f) + 0.3f;
                            if (f2 < 0.3f) {
                                f = 0.3f;
                            } else if (f2 <= 1.0f) {
                                f = f2;
                            }
                        }
                    }
                    C02M.A05("GridItemViewHolder.setTransparency", -1866985560);
                    try {
                        abstractC1928497y.A02.setAlpha(f);
                        C02M.A00(990969580);
                    } catch (Throwable th) {
                        C02M.A00(1973634028);
                        throw th;
                    }
                }
                i2 = -521769283;
            }
            C02M.A00(i2);
        } catch (Throwable th2) {
            C02M.A00(848211781);
            throw th2;
        }
    }

    public C8H9() {
    }
}
