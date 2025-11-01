package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.4FK */
/* loaded from: classes3.dex */
public abstract class C4FK {
    public InterfaceC93154Yb A04 = null;
    public ArrayList A05 = new ArrayList();
    public long A00 = 120;
    public long A03 = 120;
    public long A02 = 250;
    public long A01 = 250;

    public static void A04(C44C c44c) {
        int i = c44c.A00;
        int i2 = i & 14;
        if ((i & 4) == 0 && (i2 & 4) == 0) {
            c44c.A02();
        }
    }

    public long A05() {
        return this.A00;
    }

    public final void A06() {
        ArrayList arrayList = this.A05;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC161857hn) arrayList.get(i)).BpG();
        }
        arrayList.clear();
    }

    public abstract void A07();

    public abstract void A08();

    public final void A09(C44C c44c) {
        boolean z;
        InterfaceC93154Yb interfaceC93154Yb = this.A04;
        if (interfaceC93154Yb != null) {
            C43661vx c43661vx = (C43661vx) interfaceC93154Yb;
            c44c.A07(true);
            if (c44c.A0A != null && c44c.A0B == null) {
                c44c.A0A = null;
            }
            c44c.A0B = null;
            if ((c44c.A00 & 16) == 0) {
                RecyclerView recyclerView = c43661vx.A00;
                View view = c44c.A0I;
                RecyclerView.A0W(recyclerView);
                C1w5 c1w5 = recyclerView.A0E;
                int i = c1w5.A00;
                if (i != 1) {
                    if (i == 2) {
                        throw AnonymousClass001.A0P("Cannot call removeViewIfHidden within removeViewIfHidden");
                    }
                    try {
                        c1w5.A00 = 2;
                        RecyclerView recyclerView2 = ((C43731w4) c1w5.A03).A00;
                        int iIndexOfChild = recyclerView2.indexOfChild(view);
                        if (iIndexOfChild == -1) {
                            C1w5.A02(view, c1w5);
                        } else {
                            C43741w6 c43741w6 = c1w5.A02;
                            if (c43741w6.A06(iIndexOfChild)) {
                                c43741w6.A07(iIndexOfChild);
                                C1w5.A02(view, c1w5);
                                View childAt = recyclerView2.getChildAt(iIndexOfChild);
                                if (childAt != null) {
                                    recyclerView2.A18(childAt);
                                    childAt.clearAnimation();
                                }
                                recyclerView2.removeViewAt(iIndexOfChild);
                            }
                        }
                        c1w5.A00 = 0;
                        z = true;
                        C44C c44cA08 = RecyclerView.A08(view);
                        C43591vq c43591vq = recyclerView.A10;
                        c43591vq.A0C(c44cA08);
                        c43591vq.A0B(c44cA08);
                        RecyclerView.A0Z(recyclerView, !z);
                        if (!z || (c44c.A00 & 256) == 0) {
                        }
                        recyclerView.removeDetachedView(view, false);
                        return;
                    } finally {
                        c1w5.A00 = 0;
                    }
                }
                if (c1w5.A01 != view) {
                    throw AnonymousClass001.A0P("Cannot call removeViewIfHidden within removeView(At) for a different view");
                }
                z = false;
                RecyclerView.A0Z(recyclerView, !z);
                if (z) {
                }
            }
        }
    }

    public abstract void A0A(C44C c44c);

    public abstract boolean A0B();

    public boolean A0C(C110505Gb c110505Gb, C110505Gb c110505Gb2, C44C c44c) {
        int i;
        int i2;
        C4Hv c4Hv = (C4Hv) this;
        return (c110505Gb == null || ((i = c110505Gb.A01) == (i2 = c110505Gb2.A01) && c110505Gb.A02 == c110505Gb2.A02)) ? c4Hv.A0R(c44c) : c4Hv.A0T(c44c, i, c110505Gb.A02, i2, c110505Gb2.A02);
    }

    public boolean A0D(C110505Gb c110505Gb, C110505Gb c110505Gb2, C44C c44c) {
        int left;
        int top;
        C4Hv c4Hv = (C4Hv) this;
        int i = c110505Gb.A01;
        int i2 = c110505Gb.A02;
        View view = c44c.A0I;
        if (c110505Gb2 == null) {
            left = view.getLeft();
            top = view.getTop();
        } else {
            left = c110505Gb2.A01;
            top = c110505Gb2.A02;
        }
        if (c44c.A08() || (i == left && i2 == top)) {
            return c4Hv.A0S(c44c);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return c4Hv.A0T(c44c, i, i2, left, top);
    }

    public boolean A0E(C110505Gb c110505Gb, C110505Gb c110505Gb2, C44C c44c) {
        C4Hv c4Hv = (C4Hv) this;
        int i = c110505Gb.A01;
        int i2 = c110505Gb2.A01;
        if (i != i2 || c110505Gb.A02 != c110505Gb2.A02) {
            return c4Hv.A0T(c44c, i, c110505Gb.A02, i2, c110505Gb2.A02);
        }
        c4Hv.A0P(c44c);
        return false;
    }

    public boolean A0F(C110505Gb c110505Gb, C110505Gb c110505Gb2, C44C c44c, C44C c44c2) {
        int i;
        int i2;
        C4Hv c4Hv = (C4Hv) this;
        int i3 = c110505Gb.A01;
        int i4 = c110505Gb.A02;
        if (c44c2.A09()) {
            i2 = i4;
            i = i3;
        } else {
            i = c110505Gb2.A01;
            i2 = c110505Gb2.A02;
        }
        return c4Hv.A0U(c44c, c44c2, i3, i4, i, i2);
    }

    public boolean A0G(C44C c44c) {
        return (((C4Hv) this).A00 && (c44c.A00 & 4) == 0) ? false : true;
    }

    public boolean A0H(C44C c44c, List list) {
        return A0G(c44c);
    }
}
