package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1ym */
/* loaded from: classes2.dex */
public final class C45251ym extends SwipeRefreshLayout implements InterfaceC75713dV {
    public View A00;
    public C4FK A01;
    public boolean A02;
    public final C4JF A03;
    public final RecyclerView A04;
    public final Rect A05;
    public final Map A06;

    public C45251ym(Context context, RecyclerView recyclerView) {
        super(context, null);
        this.A06 = new LinkedHashMap();
        this.A05 = new Rect();
        Function1 function1 = AnonymousClass050.defaultInstance.A0A;
        if (function1 != null) {
            function1.invoke(this);
        }
        this.A04 = recyclerView;
        C4JF c4jf = recyclerView.A0I;
        C24750yX.A0C(c4jf);
        this.A03 = c4jf;
        recyclerView.A1A(C2TY.A00);
        recyclerView.A0x(0);
        addView(recyclerView);
    }

    public final void A0A() {
        View view = this.A00;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, view.getMeasuredWidth() + paddingLeft, view.getMeasuredHeight() + paddingTop);
    }

    public final void A0B(int i) {
        View view = this.A00;
        if (view != null) {
            measureChild(view, View.MeasureSpec.makeMeasureSpec(i, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), 0);
        }
    }

    @Override // p000X.InterfaceC75713dV
    public void Bmw(List list) {
        View view = this.A00;
        if (!(view instanceof LithoView) || view == null) {
            return;
        }
        list.add(view);
        RecyclerView recyclerView = this.A04;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt instanceof LithoView) {
                list.add(childAt);
            }
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(613349657);
        super.onDetachedFromWindow();
        this.A02 = true;
        C0DX.A0C(1449575207, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1HA c1ha = C1HA.A02;
        ?? A0q = 0;
        if (c1ha.compareTo(C1H9.A00()) >= 0) {
            Set set = C1H9.A00;
            if (!set.isEmpty()) {
                for (Object obj : set) {
                    String[] strArr = ((AnonymousClass493) obj).A00;
                    if (AbstractC061004r.A0I("RenderCore.View.OnLayout:start", strArr) || AbstractC061004r.A0I("*", strArr)) {
                        A0q = C18O.A0q(A0q);
                        A0q.add(obj);
                    }
                }
                if (A0q == 0) {
                    A0q = C17700kr.A00;
                }
                if (!A0q.isEmpty()) {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    C18N.A1N("id", linkedHashMapA10, hashCode());
                    linkedHashMapA10.put("name", "SectionsRecyclerView");
                    C81993rC c81993rC = new C81993rC(c1ha, "RenderCore.View.OnLayout:start", "-1", linkedHashMapA10, jCurrentTimeMillis);
                    Iterator it = A0q.iterator();
                    while (it.hasNext()) {
                        C18O.A1J(c81993rC, it);
                    }
                }
            }
        }
        Integer numA01 = C1H9.A01("RenderCore.View.OnLayout");
        if (numA01 != null) {
            Rect rect = this.A05;
            rect.set(i, i2, i3, i4);
            Map map = this.A06;
            map.clear();
            C18N.A1N("id", map, hashCode());
            map.put("name", "SectionsRecyclerView");
            map.put("bounds", rect);
            C1H9.A04("RenderCore.View.OnLayout", "-1", map, numA01.intValue());
        }
        try {
            super.onLayout(z, i, i2, i3, i4);
            A0A();
        } finally {
            if (numA01 != null) {
                C18P.A1H(numA01);
            }
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        A0B(View.MeasureSpec.getSize(i));
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (getParent() == null || this.A0T.A02) {
            return;
        }
        getParent().requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        C24750yX.A0G(onTouchListener, 0);
        this.A04.setOnTouchListener(onTouchListener);
    }
}
