package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Az1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23209Az1 extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f1050$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C23209Az1(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1050$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = obj4;
        this.A00 = obj3;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        AbstractC882949k abstractC882949k;
        switch (this.f1050$t) {
            case 0:
                C24750yX.A0G(recyclerView, 0);
                if (i == 0) {
                    ((C1075453g) this.A02).A01(false);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(recyclerView, 0);
                Bs8 bs8 = (Bs8) this.A03;
                bs8.A03.A06(recyclerView, i);
                if (i == 0) {
                    RecyclerView recyclerViewA00 = ((C120855mo) this.A00).A00();
                    if (recyclerViewA00 != null && (abstractC882949k = recyclerViewA00.A0K) != null) {
                        Bs8.A06(abstractC882949k, (C2JG) this.A02, (int[]) this.A01);
                        break;
                    }
                } else if (i == 1) {
                    bs8.A07.ARf(C7VI.A00(COO.A03, RegularImmutableMap.A03));
                    break;
                }
                break;
            default:
                C24750yX.A0G(recyclerView, 0);
                if (AbstractC165627oS.A1Y((C2JG) this.A01)) {
                    AbstractC882949k abstractC882949k2 = recyclerView.A0K;
                    C24750yX.A0K(abstractC882949k2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int iA1r = ((LinearLayoutManager) abstractC882949k2).A1r();
                    IO5 io5 = (IO5) this.A03;
                    JSK jsk = (JSK) AbstractC12100Xa.A0a(io5.A0D, iA1r);
                    View childAt = recyclerView.getChildAt(0);
                    InterfaceC60216UDy interfaceC60216UDy = io5.A0E;
                    Iterator<E> it = interfaceC60216UDy.iterator();
                    int i2 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (!C24750yX.areEqual(((C39458IpM) it.next()).A03, jsk != null ? jsk.A01 : null)) {
                                i2++;
                            } else if (i2 > -1 && !AbstractC165627oS.A1Y((C2JG) this.A02)) {
                                ((C2JG) this.A00).A05(new C22397Akx(i2, 28));
                                Object objA0a = AbstractC12100Xa.A0a(interfaceC60216UDy, i2);
                                if (objA0a != null) {
                                    io5.A0C.invoke(Integer.valueOf(i2), objA0a);
                                }
                            }
                        }
                    }
                    if (i == 0) {
                        ((C2JG) this.A02).A05(E3G.A00);
                    }
                    io5.A0B.invoke(Integer.valueOf(iA1r), Integer.valueOf(childAt != null ? childAt.getTop() : 0));
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        int iA04;
        if (this.f1050$t == 0) {
            C24750yX.A0G(recyclerView, 0);
            if (AbstractC22360AkL.A1X((C1075453g) this.A02)) {
                return;
            }
            C1075453g c1075453g = (C1075453g) this.A01;
            C27144Cpb c27144Cpb = (C27144Cpb) AbstractC22352AkD.A0m(c1075453g);
            if (c27144Cpb != null) {
                int i3 = c27144Cpb.A00;
                AbstractC882949k abstractC882949k = recyclerView.A0K;
                if (abstractC882949k != null) {
                    int width = recyclerView.getWidth() / 2;
                    int iA0V = abstractC882949k.A0V();
                    int i4 = Integer.MAX_VALUE;
                    View view = null;
                    for (int i5 = 0; i5 < iA0V; i5++) {
                        View viewA0g = abstractC882949k.A0g(i5);
                        if (viewA0g == null) {
                            throw AnonymousClass001.A0O();
                        }
                        int iAbs = Math.abs((viewA0g.getLeft() + (viewA0g.getWidth() / 2)) - width);
                        if (iAbs < i4) {
                            view = viewA0g;
                            i4 = iAbs;
                        }
                    }
                    if (view == null || (iA04 = AbstractC882949k.A04(view)) == -1 || iA04 == i3) {
                        return;
                    }
                    C2JG c2jg = (C2JG) this.A00;
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 2);
                    C27144Cpb c27144Cpb2 = new C27144Cpb();
                    c27144Cpb2.A00 = iA04;
                    c27144Cpb2.A01 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2jg.A03(c27144Cpb2);
                    c1075453g.A01(c27144Cpb2);
                }
            }
        }
    }
}
