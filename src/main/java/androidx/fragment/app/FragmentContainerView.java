package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0A1;
import p000X.C0A7;
import p000X.C0AH;
import p000X.C0WE;
import p000X.C0X0;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {
    public boolean A00;
    public View.OnApplyWindowInsetsListener A01;
    public final List A02;
    public final List A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, C0X0 c0x0) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        C24750yX.A0J(attributeSet, c0x0);
        this.A02 = AnonymousClass001.A0t();
        this.A03 = AnonymousClass001.A0t();
        this.A00 = true;
        String classAttribute = attributeSet.getClassAttribute();
        int[] iArr = C0WE.A01;
        C24750yX.A0D(iArr);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        Fragment fragmentA0X = c0x0.A0X(id);
        if (classAttribute != null && fragmentA0X == null) {
            if (id == -1) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? AbstractC10760Rg.A0Z(" with tag ", string) : ""));
            }
            Fragment fragmentA02 = c0x0.A0c().A02(context.getClassLoader(), classAttribute);
            C24750yX.A0C(fragmentA02);
            fragmentA02.mFragmentId = id;
            fragmentA02.mContainerId = id;
            fragmentA02.mTag = string;
            fragmentA02.mFragmentManager = c0x0;
            fragmentA02.mHost = c0x0.A05;
            fragmentA02.onInflate(context, attributeSet, (Bundle) null);
            C0A7 c0a7 = new C0A7(c0x0);
            c0a7.A0G = true;
            c0a7.A0H(this, fragmentA02, string);
            c0a7.A09();
        }
        c0x0.A1G(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        C24750yX.A0G(view, 0);
        if (C0X0.A04(view) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Views added to a FragmentContainerView must be associated with a Fragment. View ");
        sbA0k.append(view);
        throw AnonymousClass001.A0Q(" is not associated with a Fragment.", sbA0k);
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        C0A1 c0a1A05;
        C24750yX.A0G(windowInsets, 0);
        C0A1 c0a1 = new C0A1(windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.A01;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            C24750yX.A0C(windowInsetsOnApplyWindowInsets);
            c0a1A05 = new C0A1(windowInsetsOnApplyWindowInsets);
        } else {
            c0a1A05 = C0AH.A05(this, c0a1);
        }
        if (!c0a1A05.A00.A0A()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                C0AH.A04(getChildAt(i), c0a1A05);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A00) {
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        C24750yX.A0G(view, 0);
        this.A03.remove(view);
        if (this.A02.remove(view)) {
            this.A00 = true;
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        C24750yX.A0G(windowInsets, 0);
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        C24750yX.A0G(view, 0);
        A00(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        C24750yX.A0G(view, 0);
        A00(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        C24750yX.A0G(view, 0);
        if (view.getParent() == this) {
            this.A03.add(view);
        }
        super.startViewTransition(view);
    }

    private final void A00(View view) {
        if (this.A03.contains(view)) {
            this.A02.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            C24750yX.A0C(childAt);
            A00(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            C24750yX.A0C(childAt);
            A00(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw AnonymousClass001.A0q("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean zA0U = C24750yX.A0U(canvas, view);
        if (this.A00) {
            List list = this.A02;
            if (!list.isEmpty() && list.contains(view)) {
                return zA0U;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                C24750yX.A0C(childAt);
                A00(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        View childAt = getChildAt(i);
        C24750yX.A0C(childAt);
        A00(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.A01 = onApplyWindowInsetsListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A02 = AnonymousClass001.A0t();
        this.A03 = AnonymousClass001.A0t();
        this.A00 = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, int i) {
        String str;
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = AnonymousClass001.A0t();
        this.A03 = AnonymousClass001.A0t();
        this.A00 = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            int[] iArr = C0WE.A01;
            C24750yX.A0D(iArr);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute != null && !isInEditMode()) {
                throw AnonymousClass001.A0q(AbstractC10760Rg.A0y("FragmentContainerView must be within a FragmentActivity to use ", str, "=\"", classAttribute, '\"'));
            }
        }
    }

    public /* synthetic */ FragmentContainerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
