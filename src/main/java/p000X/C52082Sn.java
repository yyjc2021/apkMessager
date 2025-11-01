package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.2Sn */
/* loaded from: classes2.dex */
public class C52082Sn extends C873844v {
    public C44481xR A03;
    public int A02 = Integer.MIN_VALUE;
    public int A00 = 0;
    public int A01 = 0;

    public static int A00(C52082Sn c52082Sn, int i, boolean z) {
        int iA04;
        RecyclerView recyclerViewA02;
        int i2 = c52082Sn.A02;
        if (i2 == -1) {
            iA04 = c52082Sn.A00;
        } else {
            if (i2 != 1) {
                if ((i2 == Integer.MAX_VALUE || 2147483646 == i2) && (recyclerViewA02 = c52082Sn.A02()) != null) {
                    View viewA0j = recyclerViewA02.A0j(recyclerViewA02.getWidth() / 2, recyclerViewA02.getHeight() / 2);
                    if (viewA0j != null) {
                        iA04 = RecyclerView.A04(viewA0j);
                    }
                }
                return i;
            }
            iA04 = c52082Sn.A01;
        }
        int i3 = iA04 - 1;
        if (z) {
            i3 = iA04 + 1;
        }
        return Math.max(0, i3);
    }

    public static void A01(C52082Sn c52082Sn, int i, int i2, boolean z) {
        AbstractC882949k abstractC882949k;
        RecyclerView recyclerViewA02 = c52082Sn.A02();
        if (recyclerViewA02 == null || (abstractC882949k = recyclerViewA02.A0K) == null || recyclerViewA02.A0c) {
            return;
        }
        if (!z) {
            if (c52082Sn.A02 == -1) {
                c52082Sn.A04(i2, 0);
                return;
            } else {
                c52082Sn.A05(i, false);
                return;
            }
        }
        int i3 = c52082Sn.A02;
        if (i3 == Integer.MIN_VALUE) {
            c52082Sn.A05(i, true);
            return;
        }
        C4O8 c4o8A00 = AbstractC51972Sa.A00(recyclerViewA02.getContext(), i3 != -1 ? i3 != 1 ? (i3 == Integer.MAX_VALUE || 2147483646 == i3) ? C0RG.A0Y : C0RG.A00 : C0RG.A0N : C0RG.A0C, 0);
        ((C4O7) c4o8A00).A00 = i2;
        abstractC882949k.A11(c4o8A00);
    }

    public void A06(AnonymousClass476 anonymousClass476) {
        int iAUJ = anonymousClass476.AUJ();
        if (iAUJ != -1) {
            this.A00 = iAUJ;
        }
        int iAUO = anonymousClass476.AUO();
        if (iAUO != -1) {
            this.A01 = iAUO;
        }
        anonymousClass476.getItemCount();
    }

    public void A07(boolean z) {
        C45251ym c45251ym;
        if (this.A03 != null) {
            if (z && (c45251ym = super.A01) != null && !c45251ym.A0E) {
                AbstractC42311tU.A00();
                c45251ym.A08(true);
            }
            this.A03.A0M();
        }
    }
}
