package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.xapp.messaging.threadview.renderer.components.layoutmanager.ThreadMessageListLayoutManager;

/* renamed from: X.6Yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135906Yv {
    public C03R A00;
    public int A01;
    public boolean A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final LinearLayoutManager A06;
    public final boolean A07;

    public C135906Yv(Context context, LinearLayoutManager linearLayoutManager, int i, boolean z) {
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        int iA04 = AbstractC81593qX.A04(resources, i);
        Resources resources2 = context.getResources();
        C24750yX.A0C(resources2);
        int iA042 = AbstractC81593qX.A04(resources2, 12.0f);
        this.A06 = linearLayoutManager;
        this.A04 = iA04;
        this.A05 = iA042;
        this.A07 = z;
        Resources resources3 = context.getResources();
        C24750yX.A0C(resources3);
        this.A03 = AbstractC81593qX.A04(resources3, 60.0f);
    }

    public static Object A00(View view) {
        C186278pj c186278pj;
        Object tag = view.getTag();
        if (!C186278pj.A00(7, tag) || (c186278pj = (C186278pj) tag) == null) {
            return null;
        }
        return c186278pj.A00;
    }

    public static final C03R A01(C135906Yv c135906Yv) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C186278pj c186278pj;
        if (c135906Yv.A04 != 0) {
            LinearLayoutManager linearLayoutManager = c135906Yv.A06;
            int iA1t = linearLayoutManager.A1t();
            int iA1r = linearLayoutManager.A1r();
            C09710Mg c09710Mg = c135906Yv.A07 ? new C09710Mg(iA1t, iA1r, -1) : new C066307b(iA1r, iA1t);
            int i = c09710Mg.A00;
            int i2 = c09710Mg.A01;
            int i3 = c09710Mg.A02;
            if (i3 <= 0 ? !(i3 >= 0 || i2 > i) : i <= i2) {
                while (true) {
                    View viewA17 = linearLayoutManager.A17(i);
                    if (viewA17 != null) {
                        Object tag = viewA17.getTag();
                        Object obj = null;
                        if (C186278pj.A00(7, tag) && (c186278pj = (C186278pj) tag) != null) {
                            obj = c186278pj.A00;
                        }
                        if (obj == C0RG.A01) {
                            int top = viewA17.getTop();
                            ViewGroup.LayoutParams layoutParams = viewA17.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                            int i4 = 0;
                            Integer numValueOf = Integer.valueOf(top - (marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0));
                            int bottom = viewA17.getBottom();
                            ViewGroup.LayoutParams layoutParams2 = viewA17.getLayoutParams();
                            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                i4 = marginLayoutParams.bottomMargin;
                            }
                            return C18O.A0y(numValueOf, bottom - i4);
                        }
                    }
                    if (i == i2) {
                        break;
                    }
                    i += i3;
                }
            }
        }
        return null;
    }

    public final void A02(C43591vq c43591vq, C43651vw c43651vw) {
        int i;
        C03R c03r = this.A00;
        if (c03r != null) {
            int iA01 = AnonymousClass001.A01(c03r.first);
            int iA012 = AnonymousClass001.A01(c03r.second);
            C03R c03rA01 = A01(this);
            if (c03rA01 != null) {
                int iA013 = AnonymousClass001.A01(c03rA01.first);
                int iA014 = AnonymousClass001.A01(c03rA01.second);
                int i2 = this.A05;
                LinearLayoutManager linearLayoutManager = this.A06;
                int i3 = ((AbstractC882949k) linearLayoutManager).A00;
                int iMax = Math.max(i2, i3 - this.A04);
                if (iA014 != iA012 || iA013 >= iA01) {
                    return;
                }
                if (iA014 > i3) {
                    i = iA01 - iA013;
                } else if (iA013 < iMax) {
                    iA01 = Math.min(iA01, iMax);
                    i = iA01 - iA013;
                } else {
                    i = 0;
                }
                linearLayoutManager.A1D(c43591vq, c43651vw, -i);
            }
        }
    }

    public final void A03(C43591vq c43591vq, C43651vw c43651vw) {
        View viewA17;
        Integer num;
        int top;
        int iMin;
        int i;
        Object objA00;
        LinearLayoutManager linearLayoutManager = this.A06;
        int iA1t = linearLayoutManager.A1t();
        int iA1r = linearLayoutManager.A1r();
        C09710Mg c09710Mg = this.A07 ? new C09710Mg(iA1t, iA1r, -1) : new C066307b(iA1r, iA1t);
        if (iA1r == 0 || iA1t == 0) {
            int i2 = c09710Mg.A00;
            int i3 = c09710Mg.A01;
            int i4 = c09710Mg.A02;
            if (i4 > 0) {
                if (i2 > i3) {
                    return;
                }
            } else if (i4 >= 0 || i3 > i2) {
                return;
            }
            while (true) {
                viewA17 = linearLayoutManager.A17(i2);
                if (viewA17 != null) {
                    Object objA002 = A00(viewA17);
                    num = C0RG.A0C;
                    if (objA002 == num || (objA00 = A00(viewA17)) == C0RG.A0N || objA00 == C0RG.A0Y) {
                        break;
                    }
                }
                if (i2 == i3) {
                    return;
                } else {
                    i2 += i4;
                }
            }
            if (A00(viewA17) == num) {
                int i5 = ((AbstractC882949k) linearLayoutManager).A00;
                if (i5 < viewA17.getHeight()) {
                    this.A01 = i5;
                    top = viewA17.getBottom();
                    i = ((AbstractC882949k) linearLayoutManager).A00;
                    iMin = top - i;
                } else {
                    this.A01 = viewA17.getHeight();
                    iMin = viewA17.getTop();
                }
            } else {
                Object objA003 = A00(viewA17);
                if (objA003 != C0RG.A0N && objA003 != C0RG.A0Y) {
                    return;
                }
                int i6 = ((AbstractC882949k) linearLayoutManager).A00 - this.A01;
                int height = viewA17.getHeight();
                top = viewA17.getTop();
                if (i6 >= height) {
                    i = this.A01;
                    iMin = top - i;
                } else {
                    int i7 = this.A01;
                    iMin = (top - i7) + Math.min(Math.max(i7 - this.A03, 0), viewA17.getHeight() - i6);
                }
            }
            if (iMin == 0 || !(linearLayoutManager instanceof ThreadMessageListLayoutManager)) {
                return;
            }
            if (A00(viewA17) == num) {
                ((ThreadMessageListLayoutManager) linearLayoutManager).A05 = false;
            }
            ThreadMessageListLayoutManager threadMessageListLayoutManager = (ThreadMessageListLayoutManager) linearLayoutManager;
            if (threadMessageListLayoutManager.A05) {
                return;
            }
            if (this.A02 || A00(viewA17) != C0RG.A0Y) {
                threadMessageListLayoutManager.A01 = threadMessageListLayoutManager.A00 + iMin;
                threadMessageListLayoutManager.A06 = true;
                threadMessageListLayoutManager.A1D(c43591vq, c43651vw, iMin);
                threadMessageListLayoutManager.A06 = false;
                this.A02 = !(A00(viewA17) == C0RG.A0Y);
            }
        }
    }
}
