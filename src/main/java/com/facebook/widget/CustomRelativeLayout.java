package com.facebook.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.systrace.Systrace;
import com.google.common.base.Throwables;
import java.util.LinkedList;
import p000X.AbstractC10760Rg;
import p000X.AbstractC34521e6;
import p000X.AbstractC43441vY;
import p000X.AbstractC69053Ed;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C74443bA;
import p000X.C74553bN;

/* loaded from: classes2.dex */
public class CustomRelativeLayout extends FbRelativeLayout {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public CustomRelativeLayout(Context context) {
        super(context);
        this.A03 = null;
        this.A02 = null;
        this.A01 = null;
        this.A04 = true;
    }

    private final void A00(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0T, i, i);
            this.A03 = typedArrayObtainStyledAttributes.getString(0);
            typedArrayObtainStyledAttributes.recycle();
            String str = this.A03;
            if (str != null) {
                this.A02 = AbstractC10760Rg.A0Z(str, ".onMeasure");
                this.A01 = AbstractC10760Rg.A0Z(str, ".onLayout");
            }
        }
    }

    public void A0D(int i) {
        this.A00 = i;
        Systrace.A0F(32L);
        String strA00 = this.A03;
        if (strA00 == null) {
            strA00 = AbstractC34521e6.A00(getClass());
        }
        Context context = getContext();
        if (context == null || context.getResources() == null) {
            C02M.A07("%s.setContentView", strA00, -836442554);
        } else {
            C02M.A04(strA00, context.getResources().getResourceName(i), "%s.setContentView(%s)", 1635835333);
        }
        try {
            try {
                LayoutInflater.from(context).inflate(i, this);
                C02M.A00(-793650861);
            } catch (RuntimeException e) {
                C74553bN.A01(this, e, this.A00);
                throw C0RU.createAndThrow();
            } catch (StackOverflowError e2) {
                C74553bN.A01(this, e2, this.A00);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            C02M.A00(571194144);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (RuntimeException | StackOverflowError e) {
            C74553bN.A01(this, e, this.A00);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        if (this.A04) {
            try {
                super.dispatchRestoreInstanceState(sparseArray);
            } catch (IllegalArgumentException e) {
                int i = this.A00;
                Throwables.throwIfInstanceOf(e, C74443bA.class);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                Resources resources = getResources();
                sbA0k.append("\nView Hierarchy:");
                LinkedList linkedListA11 = C18N.A11();
                linkedListA11.add(this);
                while (!linkedListA11.isEmpty()) {
                    int size = linkedListA11.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        View view = (View) linkedListA11.poll();
                        if (view != null) {
                            if (view instanceof ViewGroup) {
                                ViewGroup viewGroup = (ViewGroup) view;
                                int childCount = viewGroup.getChildCount();
                                for (int i3 = 0; i3 < childCount; i3++) {
                                    linkedListA11.add(viewGroup.getChildAt(i3));
                                }
                            }
                            AbstractC69053Ed.A00(resources, view, sbA0k, i);
                        }
                    }
                }
                if (Log.getStackTraceString(e).contains("Failed to resolve attribute at index")) {
                    sbA0k.append("\n  TESTING NOTE:  If you receive this error in a test, you might not have a theme set on the activity.  This can be set in the testing manifest or by adding a call to setTheme(R.style.your_theme) when creating the activity");
                }
                C74443bA c74443bA = new C74443bA(C18P.A0n("\n  Original Throwable: ", Log.getStackTraceString(e), sbA0k));
                c74443bA.initCause(e);
                throw c74443bA;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        if (this.A04) {
            super.dispatchSaveInstanceState(sparseArray);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-622227747);
        super.onAttachedToWindow();
        C0DX.A0C(1807901340, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1549641150);
        super.onDetachedFromWindow();
        C0DX.A0C(-2144173716, iA06);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        String str = this.A01;
        if (str != null) {
            C02M.A05(str, -1195986438);
        }
        try {
            try {
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    if (str != null) {
                        C02M.A00(1262114901);
                    }
                } catch (StackOverflowError e) {
                    C74553bN.A01(this, e, this.A00);
                    throw C0RU.createAndThrow();
                }
            } catch (RuntimeException e2) {
                C74553bN.A01(this, e2, this.A00);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            if (str != null) {
                C02M.A00(-660026058);
            }
            throw th;
        }
    }

    @Override // com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        String str = this.A02;
        if (str != null) {
            C02M.A05(str, 1104401477);
        }
        try {
            try {
                super.onMeasure(i, i2);
                if (str != null) {
                    C02M.A00(-1469771637);
                }
            } catch (RuntimeException e) {
                C74553bN.A01(this, e, this.A00);
                throw C0RU.createAndThrow();
            } catch (StackOverflowError e2) {
                C74553bN.A01(this, e2, this.A00);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            if (str != null) {
                C02M.A00(1192892084);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public void restoreHierarchyState(SparseArray sparseArray) {
        super.dispatchRestoreInstanceState(sparseArray);
    }

    @Override // android.view.View
    public void saveHierarchyState(SparseArray sparseArray) {
        super.dispatchSaveInstanceState(sparseArray);
    }

    public CustomRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = null;
        this.A02 = null;
        this.A01 = null;
        this.A04 = true;
        A00(context, attributeSet, 0);
    }

    public CustomRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A03 = null;
        this.A02 = null;
        this.A01 = null;
        this.A04 = true;
        A00(context, attributeSet, i);
    }
}
