package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1w5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1w5 {
    public View A01;
    public final InterfaceC88534Aq A03;
    public int A00 = 0;
    public final C43741w6 A02 = new C43741w6();
    public final List A04 = new ArrayList();

    public C1w5(InterfaceC88534Aq interfaceC88534Aq) {
        this.A03 = interfaceC88534Aq;
    }

    public static int A00(C1w5 c1w5, int i) {
        if (i >= 0) {
            int childCount = ((C43731w4) c1w5.A03).A00.getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                C43741w6 c43741w6 = c1w5.A02;
                int iA01 = i - (i2 - c43741w6.A01(i2));
                if (iA01 == 0) {
                    while (c43741w6.A06(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += iA01;
            }
        }
        return -1;
    }

    public static void A01(View view, C1w5 c1w5) {
        c1w5.A04.add(view);
        C43731w4 c43731w4 = (C43731w4) c1w5.A03;
        C44C c44cA08 = RecyclerView.A08(view);
        if (c44cA08 != null) {
            RecyclerView recyclerView = c43731w4.A00;
            int importantForAccessibility = c44cA08.A03;
            if (importantForAccessibility == -1) {
                importantForAccessibility = c44cA08.A0I.getImportantForAccessibility();
            }
            c44cA08.A06 = importantForAccessibility;
            if (recyclerView.A04 <= 0) {
                c44cA08.A0I.setImportantForAccessibility(4);
            } else {
                c44cA08.A03 = 4;
                recyclerView.A17.add(c44cA08);
            }
        }
    }

    public static void A02(View view, C1w5 c1w5) {
        if (c1w5.A04.remove(view)) {
            c1w5.A03.CBd(view);
        }
    }

    public int A03() {
        return ((C43731w4) this.A03).A00.getChildCount() - this.A04.size();
    }

    public int A04() {
        return ((C43731w4) this.A03).A00.getChildCount();
    }

    @NeverInline
    public int A05(View view) {
        int iIndexOfChild = ((C43731w4) this.A03).A00.indexOfChild(view);
        if (iIndexOfChild == -1) {
            return -1;
        }
        C43741w6 c43741w6 = this.A02;
        if (c43741w6.A06(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - c43741w6.A01(iIndexOfChild);
    }

    public View A06(int i) {
        return ((C43731w4) this.A03).A00.getChildAt(A00(this, i));
    }

    public View A07(int i) {
        return ((C43731w4) this.A03).A00.getChildAt(i);
    }

    public void A08(int i) {
        C44C c44cA08;
        int iA00 = A00(this, i);
        this.A02.A07(iA00);
        RecyclerView recyclerView = ((C43731w4) this.A03).A00;
        View childAt = recyclerView.getChildAt(iA00);
        if (childAt != null && (c44cA08 = RecyclerView.A08(childAt)) != null) {
            int i2 = c44cA08.A00;
            if ((i2 & 256) != 0 && !c44cA08.A09()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("called detach on an already detached child ");
                sbA0k.append(c44cA08);
                throw AnonymousClass001.A0M(recyclerView.A0o(), sbA0k);
            }
            c44cA08.A00 = 256 | i2;
        }
        recyclerView.detachViewFromParent(iA00);
    }

    public void A09(View view, int i, boolean z) {
        int childCount = i < 0 ? ((C43731w4) this.A03).A00.getChildCount() : A00(this, i);
        this.A02.A05(childCount, z);
        if (z) {
            A01(view, this);
        }
        RecyclerView recyclerView = ((C43731w4) this.A03).A00;
        recyclerView.addView(view, childCount);
        C44C c44cA08 = RecyclerView.A08(view);
        C4K7 c4k7 = recyclerView.A0H;
        if (c4k7 != null && c44cA08 != null) {
            c4k7.A0E(c44cA08);
        }
        List list = recyclerView.A0R;
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((C4Z5) recyclerView.A0R.get(size)).BuK(view);
            }
        }
    }

    public void A0A(View view, ViewGroup.LayoutParams layoutParams, int i, boolean z) {
        int childCount = i < 0 ? ((C43731w4) this.A03).A00.getChildCount() : A00(this, i);
        this.A02.A05(childCount, z);
        if (z) {
            A01(view, this);
        }
        C43731w4 c43731w4 = (C43731w4) this.A03;
        C44C c44cA08 = RecyclerView.A08(view);
        if (c44cA08 != null) {
            int i2 = c44cA08.A00;
            if ((i2 & 256) == 0 && !c44cA08.A09()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Called attach on a child which is not detached: ");
                sbA0k.append(c44cA08);
                throw AnonymousClass001.A0M(c43731w4.A00.A0o(), sbA0k);
            }
            c44cA08.A00 = i2 & (-257);
        }
        c43731w4.A00.attachViewToParent(view, childCount, layoutParams);
    }

    public String toString() {
        return AbstractC10760Rg.A0h(this.A02.toString(), ", hidden list:", this.A04.size());
    }
}
