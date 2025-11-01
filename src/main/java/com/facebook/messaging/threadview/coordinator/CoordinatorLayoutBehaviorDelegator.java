package com.facebook.messaging.threadview.coordinator;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C06A;
import p000X.C07260Aa;
import p000X.C152477Bg;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.EnumC65362xd;

/* loaded from: classes4.dex */
public final class CoordinatorLayoutBehaviorDelegator extends CoordinatorLayout.Behavior {
    public final List A00;
    public final Map A01;

    public CoordinatorLayoutBehaviorDelegator(Context context, AttributeSet attributeSet) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(attributeSet, 2);
        this.A00 = new ArrayList();
        this.A01 = new C06A(0);
    }

    public final void A00(CoordinatorLayout.Behavior behavior, EnumC65362xd enumC65362xd) {
        List list;
        C24750yX.A0G(behavior, 1);
        Map map = this.A01;
        if (map.containsKey(enumC65362xd) && map.containsKey(enumC65362xd)) {
            List list2 = this.A00;
            C07260Aa.A00(list2).remove(map.remove(enumC65362xd));
        }
        C152477Bg c152477Bg = new C152477Bg(behavior, enumC65362xd);
        map.put(enumC65362xd, c152477Bg);
        int i = 0;
        while (true) {
            list = this.A00;
            if (i >= list.size() || ((C152477Bg) list.get(i)).A02.priority >= enumC65362xd.priority) {
                break;
            } else {
                i++;
            }
        }
        list.add(i, c152477Bg);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        C24750yX.A0G(coordinatorLayout, 0);
        C24750yX.A0G(view, 1);
        C24750yX.A0G(view2, 2);
        boolean z = false;
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00 && c152477Bg.A01.layoutDependsOn(coordinatorLayout, view, view2)) {
                z = true;
            }
        }
        return z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        AbstractC93764aE.A13(coordinatorLayout, view, view2);
        boolean z = false;
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00 && c152477Bg.A01.onDependentViewChanged(coordinatorLayout, view, view2)) {
                z = true;
            }
        }
        return z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
        AbstractC93764aE.A13(coordinatorLayout, view, view2);
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00) {
                c152477Bg.A01.onDependentViewRemoved(coordinatorLayout, view, view2);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        C24750yX.A0G(coordinatorLayout, 0);
        C24750yX.A0G(view, 1);
        boolean z = false;
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00 && c152477Bg.A01.onLayoutChild(coordinatorLayout, view, i)) {
                z = true;
            }
        }
        return z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        C24750yX.A0G(coordinatorLayout, 0);
        C24750yX.A0G(view, 1);
        boolean z = false;
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00 && c152477Bg.A01.onMeasureChild(coordinatorLayout, view, i, i2, i3, i4)) {
                z = true;
            }
        }
        return z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        int i4 = i2;
        int i5 = i;
        C24750yX.A0G(coordinatorLayout, 0);
        C24750yX.A0H(view, 1, view2);
        C24750yX.A0G(iArr, 5);
        int i6 = 0;
        int i7 = 0;
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00) {
                c152477Bg.A01.onNestedPreScroll(coordinatorLayout, view, view2, i5, i4, iArr, i3);
                int i8 = iArr[0];
                i5 -= i8;
                int i9 = iArr[1];
                i4 -= i9;
                i6 += i8;
                i7 += i9;
            }
        }
        iArr[0] = i6;
        iArr[1] = i7;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        int i6 = i4;
        int i7 = i3;
        C24750yX.A0G(coordinatorLayout, 0);
        C24750yX.A0H(view, 1, view2);
        C24750yX.A0G(iArr, 8);
        int i8 = 0;
        int i9 = 0;
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00) {
                c152477Bg.A01.onNestedScroll(coordinatorLayout, view, view2, i, i2, i7, i6, i5, iArr);
                int i10 = iArr[0];
                i7 -= i10;
                int i11 = iArr[1];
                i6 -= i11;
                i8 += i10;
                i9 += i11;
            }
            iArr[0] = i8;
            iArr[1] = i9;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        C24750yX.A0G(coordinatorLayout, 0);
        C18Q.A0W(view, view2, view3);
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00) {
                c152477Bg.A01.onNestedScrollAccepted(coordinatorLayout, view, view2, view3, i, i2);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
        AbstractC93764aE.A13(coordinatorLayout, view, rect);
        boolean z2 = false;
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00 && c152477Bg.A01.onRequestChildRectangleOnScreen(coordinatorLayout, view, rect, z)) {
                z2 = true;
            }
        }
        return z2;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        C24750yX.A0G(coordinatorLayout, 0);
        C18Q.A0W(view, view2, view3);
        boolean z = false;
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00 && c152477Bg.A01.onStartNestedScroll(coordinatorLayout, view, view2, view3, i, i2)) {
                z = true;
            }
        }
        return z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        AbstractC93764aE.A13(coordinatorLayout, view, view2);
        for (C152477Bg c152477Bg : this.A00) {
            if (c152477Bg.A00) {
                c152477Bg.A01.onStopNestedScroll(coordinatorLayout, view, view2, i);
            }
        }
    }

    public CoordinatorLayoutBehaviorDelegator() {
        this.A00 = AnonymousClass001.A0t();
        this.A01 = new C06A(0);
    }
}
