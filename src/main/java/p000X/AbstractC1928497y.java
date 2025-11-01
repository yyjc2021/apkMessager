package p000X;

import android.view.View;
import android.widget.FrameLayout;

/* renamed from: X.97y */
/* loaded from: classes5.dex */
public abstract class AbstractC1928497y extends C44C {
    public Integer A00;
    public C51286OpT A01;
    public final View A02;
    public final C51286OpT[] A03;

    public AbstractC1928497y(View view, boolean z) {
        View view2;
        C24750yX.A0G(view, 1);
        if (z) {
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            view2 = frameLayout;
        } else {
            view2 = view;
        }
        super(view2);
        this.A02 = view;
        this.A03 = new C51286OpT[C0RG.A00(3).length];
        this.A00 = C0RG.A0C;
    }

    private final void A00() {
        C51286OpT c51286OpT;
        int i;
        Integer num;
        int i2;
        C02M.A05("GridItemViewHolder.updateRoundedCorner", 725901927);
        try {
            C51286OpT[] c51286OpTArr = this.A03;
            int length = c51286OpTArr.length - 1;
            int i3 = length;
            if (length >= 0) {
                while (true) {
                    int i4 = length - 1;
                    c51286OpT = c51286OpTArr[length];
                    if (c51286OpT == null) {
                        if (i4 < 0) {
                            break;
                        } else {
                            length = i4;
                        }
                    } else {
                        i = c51286OpT.A00;
                        break;
                    }
                }
                c51286OpT = null;
                i = -1;
            } else {
                c51286OpT = null;
                i = -1;
            }
            int i5 = 0;
            if (c51286OpT != null) {
                num = (Integer) c51286OpT.A02;
                if (i3 >= 0) {
                    while (true) {
                        int i6 = i3 - 1;
                        C51286OpT c51286OpT2 = c51286OpTArr[i3];
                        if (c51286OpT2 != null && (i2 = c51286OpT2.A01) != -1) {
                            i5 = i2;
                            break;
                        } else if (i6 < 0) {
                            break;
                        } else {
                            i3 = i6;
                        }
                    }
                }
            } else {
                num = C0RG.A0C;
            }
            C51286OpT c51286OpT3 = new C51286OpT(num, i5, i, 5);
            if (!c51286OpT3.equals(this.A01)) {
                this.A01 = c51286OpT3;
            }
            C02M.A00(-583837356);
        } catch (Throwable th) {
            C02M.A00(-259116533);
            throw th;
        }
    }

    public final void A0A(Integer num) {
        C24750yX.A0G(num, 0);
        if (this.A00 != num) {
            this.A00 = num;
            InterfaceC21973AdW interfaceC21973AdW = ((C98B) this).A01;
            int i = num.intValue() != 1 ? 1 : 2;
            C176128Kb c176128Kb = (C176128Kb) ((C190448xy) interfaceC21973AdW).A0P.getValue();
            C98E c98e = c176128Kb.A0f;
            if (c98e.A04 != i) {
                c98e.A04 = i;
                C98D c98dA03 = C176128Kb.A03(c176128Kb);
                c98dA03.A03 = i;
                C186858qj.A00(c98dA03, c176128Kb);
                C176128Kb.A09(c176128Kb);
                C176128Kb.A0B(c176128Kb);
                c176128Kb.A0e();
                C176128Kb.A07(c176128Kb);
                C176128Kb.A0D(c176128Kb);
                C176128Kb.A0E(c176128Kb);
                C176128Kb.A0G(c176128Kb);
            }
        }
    }

    public final void A0B(Integer num) {
        char c;
        C24750yX.A0G(num, 0);
        C02M.A05("GridItemViewHolder.unApplyRoundedCorner", -2080576701);
        try {
            C51286OpT[] c51286OpTArr = this.A03;
            switch (num.intValue()) {
                case 0:
                    c = 0;
                    break;
                case 1:
                    c = 1;
                    break;
                default:
                    c = 2;
                    break;
            }
            if (c51286OpTArr[c] != null) {
                c51286OpTArr[c] = null;
                A00();
            }
            C02M.A00(-1264568696);
        } catch (Throwable th) {
            C02M.A00(1925666905);
            throw th;
        }
    }

    public final void A0C(Integer num, Integer num2, int i, int i2) {
        char c;
        C24750yX.A0I(num, num2);
        C02M.A05("GridItemViewHolder.applyRoundedCorner", -759206031);
        try {
            C51286OpT[] c51286OpTArr = this.A03;
            switch (num2.intValue()) {
                case 0:
                    c = 0;
                    break;
                case 1:
                    c = 1;
                    break;
                default:
                    c = 2;
                    break;
            }
            C51286OpT c51286OpT = c51286OpTArr[c];
            if (c51286OpT == null || ((Integer) c51286OpT.A02) != num || c51286OpT.A01 != i || c51286OpT.A00 != i2) {
                c51286OpTArr[c] = new C51286OpT(num, i, i2, 5);
                A00();
            }
            C02M.A00(1878834303);
        } catch (Throwable th) {
            C02M.A00(625592737);
            throw th;
        }
    }
}
