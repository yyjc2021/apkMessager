package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.OvA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51544OvA extends AbstractC89334Eq {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public LinearLayoutManager A04;
    public RecyclerView A05;
    public QIU A06;
    public AbstractC52837PuG A07;
    public ViewPager2 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public static void A00(C51544OvA c51544OvA) {
        c51544OvA.A00 = 0;
        c51544OvA.A02 = 0;
        QIU qiu = c51544OvA.A06;
        qiu.A02 = -1;
        qiu.A00 = 0.0f;
        qiu.A01 = 0;
        c51544OvA.A01 = -1;
        c51544OvA.A03 = -1;
        c51544OvA.A0A = false;
        c51544OvA.A0B = false;
        c51544OvA.A09 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C51544OvA c51544OvA) {
        View viewA17;
        int top;
        int iA0V;
        int i;
        int top2;
        int i2;
        int bottom;
        int i3;
        QIU qiu = c51544OvA.A06;
        LinearLayoutManager linearLayoutManager = c51544OvA.A04;
        int iA1r = linearLayoutManager.A1r();
        qiu.A02 = iA1r;
        if (iA1r == -1 || (viewA17 = linearLayoutManager.A17(iA1r)) == null) {
            qiu.A02 = -1;
            qiu.A00 = 0.0f;
            qiu.A01 = 0;
            return;
        }
        int i4 = ((C46R) viewA17.getLayoutParams()).A03.left;
        int i5 = ((C46R) viewA17.getLayoutParams()).A03.right;
        int i6 = ((C46R) viewA17.getLayoutParams()).A03.top;
        int i7 = ((C46R) viewA17.getLayoutParams()).A03.bottom;
        ViewGroup.LayoutParams layoutParams = viewA17.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i4 += marginLayoutParams.leftMargin;
            i5 += marginLayoutParams.rightMargin;
            i6 += marginLayoutParams.topMargin;
            i7 += marginLayoutParams.bottomMargin;
        }
        int height = viewA17.getHeight() + i6 + i7;
        int width = viewA17.getWidth() + i4 + i5;
        if (linearLayoutManager.A01 == 0) {
            top = (viewA17.getLeft() - i4) - c51544OvA.A05.getPaddingLeft();
            if (((AbstractC882949k) c51544OvA.A08.A02).A07.getLayoutDirection() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewA17.getTop() - i6) - c51544OvA.A05.getPaddingTop();
        }
        int i8 = -top;
        qiu.A01 = i8;
        if (i8 >= 0) {
            qiu.A00 = height == 0 ? 0.0f : i8 / height;
            return;
        }
        QWA qwa = new QWA();
        qwa.A00 = linearLayoutManager;
        int iA0V2 = linearLayoutManager.A0V();
        if (iA0V2 != 0) {
            boolean zA1O = AnonymousClass001.A1O(linearLayoutManager.A01);
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iA0V2, 2);
            for (int i9 = 0; i9 < iA0V2; i9++) {
                View viewA0g = linearLayoutManager.A0g(i9);
                if (viewA0g == null) {
                    throw AnonymousClass001.A0P("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewA0g.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : QWA.A01;
                int[] iArr2 = iArr[i9];
                if (zA1O) {
                    top2 = viewA0g.getLeft();
                    i2 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewA0g.getTop();
                    i2 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i2;
                int[] iArr3 = iArr[i9];
                if (zA1O) {
                    bottom = viewA0g.getRight();
                    i3 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewA0g.getBottom();
                    i3 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i3;
            }
            Arrays.sort(iArr, new RX9(qwa, 0));
            int i10 = 1;
            while (true) {
                if (i10 >= iA0V2) {
                    int[] iArr4 = iArr[0];
                    int i11 = iArr4[1];
                    int i12 = iArr4[0];
                    int i13 = i11 - i12;
                    if (i12 > 0 || iArr[iA0V2 - 1][1] < i13) {
                        break;
                    }
                } else if (iArr[i10 - 1][1] != iArr[i10][0]) {
                    break;
                } else {
                    i10++;
                }
            }
            LinearLayoutManager linearLayoutManager2 = qwa.A00;
            iA0V = linearLayoutManager2.A0V();
            for (i = 0; i < iA0V; i++) {
                if (QWA.A00(linearLayoutManager2.A0g(i))) {
                    throw AnonymousClass001.A0P("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        } else if (qwa.A00.A0V() <= 1) {
            LinearLayoutManager linearLayoutManager22 = qwa.A00;
            iA0V = linearLayoutManager22.A0V();
            while (i < iA0V) {
            }
        }
        throw AnonymousClass001.A0P(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", AnonymousClass001.A1Z(qiu.A01)));
    }

    public static void A02(C51544OvA c51544OvA, int i) {
        if ((c51544OvA.A00 == 3 && c51544OvA.A02 == 0) || c51544OvA.A02 == i) {
            return;
        }
        c51544OvA.A02 = i;
        AbstractC52837PuG abstractC52837PuG = c51544OvA.A07;
        if (abstractC52837PuG != null) {
            abstractC52837PuG.A00(i);
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        AbstractC52837PuG abstractC52837PuG;
        AbstractC52837PuG abstractC52837PuG2;
        int i2 = this.A00;
        if (!(i2 == 1 && this.A02 == 1) && i == 1) {
            this.A00 = 1;
            int i3 = this.A03;
            if (i3 != -1) {
                this.A01 = i3;
                this.A03 = -1;
            } else if (this.A01 == -1) {
                this.A01 = this.A04.A1r();
            }
            A02(this, 1);
            return;
        }
        boolean z = i2 == 1;
        if (z && i == 2) {
            if (this.A0B) {
                A02(this, 2);
                this.A0A = true;
                return;
            }
            return;
        }
        if (z && i == 0) {
            A01(this);
            boolean z2 = this.A0B;
            QIU qiu = this.A06;
            if (!z2) {
                int i4 = qiu.A02;
                if (i4 != -1 && (abstractC52837PuG2 = this.A07) != null) {
                    abstractC52837PuG2.A02(i4, 0.0f, 0);
                }
            } else if (qiu.A01 == 0) {
                int i5 = this.A01;
                int i6 = qiu.A02;
                if (i5 != i6 && (abstractC52837PuG = this.A07) != null) {
                    abstractC52837PuG.A01(i6);
                }
            }
            A02(this, 0);
            A00(this);
        }
        if (this.A00 == 2 && i == 0 && this.A09) {
            A01(this);
            QIU qiu2 = this.A06;
            if (qiu2.A01 == 0) {
                int i7 = this.A03;
                int i8 = qiu2.A02;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    AbstractC52837PuG abstractC52837PuG3 = this.A07;
                    if (abstractC52837PuG3 != null) {
                        abstractC52837PuG3.A01(i8);
                    }
                }
                A02(this, 0);
                A00(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    @Override // p000X.AbstractC89334Eq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(RecyclerView recyclerView, int i, int i2) {
        int i3;
        AbstractC52837PuG abstractC52837PuG;
        this.A0B = true;
        A01(this);
        if (this.A0A) {
            this.A0A = false;
            if (i2 > 0 || (i2 == 0 && AbstractC93754aD.A1S(i) == AbstractC93754aD.A1T(((AbstractC882949k) this.A08.A02).A07.getLayoutDirection(), 1))) {
                QIU qiu = this.A06;
                i3 = qiu.A01 != 0 ? qiu.A02 + 1 : this.A06.A02;
                this.A03 = i3;
                if (this.A01 != i3) {
                    abstractC52837PuG = this.A07;
                    if (abstractC52837PuG != null) {
                        abstractC52837PuG.A01(i3);
                    }
                }
            }
        } else if (this.A00 == 0) {
            i3 = this.A06.A02;
            if (i3 == -1) {
                i3 = 0;
            }
            abstractC52837PuG = this.A07;
            if (abstractC52837PuG != null) {
            }
        }
        QIU qiu2 = this.A06;
        int i4 = qiu2.A02;
        if (i4 == -1) {
            i4 = 0;
        }
        float f = qiu2.A00;
        int i5 = qiu2.A01;
        AbstractC52837PuG abstractC52837PuG2 = this.A07;
        if (abstractC52837PuG2 != null) {
            abstractC52837PuG2.A02(i4, f, i5);
        }
        int i6 = qiu2.A02;
        int i7 = this.A03;
        if ((i6 == i7 || i7 == -1) && qiu2.A01 == 0 && this.A02 != 1) {
            A02(this, 0);
            A00(this);
        }
    }
}
