package p000X;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;

/* renamed from: X.2Tb */
/* loaded from: classes2.dex */
public final class C52222Tb extends AbstractC89334Eq {
    public C45251ym A00;
    public int A01;
    public View A02;
    public AbstractC882949k A03;
    public final C4IK A04;

    public C52222Tb(C4IK c4ik) {
        C24750yX.A0G(c4ik, 1);
        this.A04 = c4ik;
        this.A01 = -1;
    }

    private final void A00() {
        View view;
        BaseMountingView baseMountingView;
        C45251ym c45251ym = this.A00;
        View view2 = c45251ym != null ? c45251ym.A00 : null;
        if ((view2 instanceof LithoView) && (baseMountingView = (BaseMountingView) view2) != null) {
            baseMountingView.A0m();
        }
        C45251ym c45251ym2 = this.A00;
        if (c45251ym2 == null || (view = c45251ym2.A00) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        AbstractC90304Jh abstractC90304Jh;
        View view;
        C24750yX.A0G(recyclerView, 0);
        C45251ym c45251ym = this.A00;
        if (c45251ym == null) {
            throw AnonymousClass001.A0P("SectionsRecyclerView has not been set yet.");
        }
        View view2 = c45251ym.A00;
        if (view2 == null) {
            throw AnonymousClass001.A0P("Sticky header view has not been set yet.");
        }
        LithoView lithoView = (LithoView) view2;
        AbstractC882949k abstractC882949k = this.A03;
        if (abstractC882949k == null) {
            throw AnonymousClass001.A0P("LayoutManager of RecyclerView is not initialized yet.");
        }
        C4IK c4ik = this.A04;
        int iAUL = c4ik.AUL();
        if (iAUL != -1) {
            int i3 = iAUL;
            while (true) {
                if (-1 >= i3) {
                    i3 = -1;
                    break;
                } else if (c4ik.BbV(i3)) {
                    break;
                } else {
                    i3--;
                }
            }
            ComponentTree componentTreeAfO = c4ik.AfO(iAUL);
            View view3 = this.A02;
            if (view3 != null && componentTreeAfO != null && view3 != componentTreeAfO.A07) {
                view3.setTranslationY(0.0f);
                this.A02 = null;
            }
            if (i3 == -1 || componentTreeAfO == null) {
                A00();
                i3 = this.A01;
            } else {
                if (iAUL != i3) {
                    View view4 = c45251ym.A00;
                    if ((view4 != null && view4.getVisibility() == 8) || i3 != this.A01 || (AnonymousClass050.initStickyHeaderInLayoutWhenComponentTreeIsNull && lithoView.A00 == null && i == 0 && i2 == 0 && c45251ym.A04.A0g() == 0)) {
                        ComponentTree componentTreeAfO2 = c4ik.AfO(i3);
                        if (componentTreeAfO2 != null && !componentTreeAfO2.BaW()) {
                            C24750yX.A0G(lithoView, 1);
                            LithoView lithoView2 = componentTreeAfO2.A07;
                            lithoView.A13(componentTreeAfO2);
                            if (lithoView2 != null && lithoView != lithoView2) {
                                lithoView2.A01 = componentTreeAfO2;
                            }
                            c45251ym.A0B(c45251ym.getWidth());
                        }
                        C45251ym c45251ym2 = this.A00;
                        if (c45251ym2 != null && (view = c45251ym2.A00) != null) {
                            view.setVisibility(0);
                        }
                        C45251ym c45251ym3 = this.A00;
                        if (c45251ym3 != null) {
                            c45251ym3.A0A();
                        }
                    }
                    int iAUP = c4ik.AUP();
                    int iMin = 0;
                    if (iAUL <= iAUP) {
                        while (true) {
                            if (!c4ik.BbV(iAUL)) {
                                if (iAUL == iAUP) {
                                    break;
                                } else {
                                    iAUL++;
                                }
                            } else {
                                View viewA17 = abstractC882949k.A17(iAUL);
                                if (viewA17 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                iMin = Math.min((viewA17.getTop() - lithoView.getBottom()) + c45251ym.getPaddingTop(), 0);
                            }
                        }
                    }
                    C24750yX.A0G(lithoView, 0);
                    lithoView.setTranslationY(iMin);
                    this.A01 = i3;
                    return;
                }
                LithoView lithoView3 = componentTreeAfO.A07;
                if (lithoView3 == null) {
                    Integer num = C0RG.A01;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("First visible sticky header item is null,\n            |RV.hasPendingAdapterUpdates: ");
                    sbA0k.append(c45251ym.A04.A1P());
                    sbA0k.append(",\n            |first visible component: ");
                    sbA0k.append(componentTreeAfO.A0G());
                    sbA0k.append(",\n            |hasMounted: ");
                    C20H c20hBLf = componentTreeAfO.BLf();
                    sbA0k.append(c20hBLf == null ? false : c20hBLf.A05.A00);
                    sbA0k.append(",\n            |isReleased: ");
                    sbA0k.append(componentTreeAfO.BaW());
                    C2Nt.A01(num, "StickyHeaderControllerImpl:FirstVisibleStickyHeaderNull", AbstractC18280lx.A0n(AnonymousClass001.A0e("\n            |", sbA0k)));
                } else {
                    int i4 = i3 + 1;
                    if (!c4ik.BcU(i4) || !c4ik.BbV(i4)) {
                        lithoView3.setTranslationY(-lithoView3.getTop());
                    }
                }
                this.A02 = lithoView3;
                A00();
            }
            C24750yX.A0G(lithoView, 1);
            if (i3 > -1 && AnonymousClass050.initStickyHeaderInLayoutWhenComponentTreeIsNull && lithoView.A00 != null) {
                C44C c44cA0l = recyclerView.A0l(i3);
                if ((c44cA0l instanceof AbstractC90304Jh) && (abstractC90304Jh = (AbstractC90304Jh) c44cA0l) != null) {
                    C51852Rm c51852Rm = (C51852Rm) abstractC90304Jh;
                    if (c51852Rm.A01) {
                        View view5 = c51852Rm.A0I;
                        if (view5 == null) {
                            C24750yX.A0K(view5, "null cannot be cast to non-null type com.facebook.litho.LithoView");
                            throw C0RU.createAndThrow();
                        }
                        LithoView lithoView4 = (LithoView) view5;
                        if (lithoView4 != null && lithoView4.A00 == null && lithoView4.A01 != null) {
                            lithoView4.requestLayout();
                        }
                    }
                }
            }
            this.A01 = -1;
        }
    }

    public void A08() {
        C45251ym c45251ym = this.A00;
        if (c45251ym == null) {
            throw AnonymousClass001.A0P("SectionsRecyclerView has not been set yet.");
        }
        c45251ym.A04.A1K(this);
        View view = c45251ym.A00;
        if (view != null) {
            c45251ym.removeView(view);
        }
        c45251ym.A00 = null;
        this.A03 = null;
        this.A00 = null;
    }

    public void A09(C45251ym c45251ym) {
        if (this.A00 != null) {
            throw AnonymousClass001.A0T("SectionsRecyclerView has already been initialized but never reset.");
        }
        this.A00 = c45251ym;
        if (c45251ym.A00 == null) {
            LithoView lithoView = new LithoView(new C41681s6(c45251ym.getContext()), (AttributeSet) null);
            lithoView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            if (c45251ym.A00 != null) {
                throw new IllegalStateException("The sticky header view is already initialized.");
            }
            c45251ym.addView(lithoView);
            c45251ym.A00 = lithoView;
        }
        A00();
        RecyclerView recyclerView = c45251ym.A04;
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        this.A03 = abstractC882949k;
        if (abstractC882949k == null) {
            throw AnonymousClass001.A0T("LayoutManager of RecyclerView is not initialized yet.");
        }
        recyclerView.A1J(this);
    }
}
