package com.facebook.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.systrace.Systrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p000X.AbstractC10760Rg;
import p000X.AbstractC34521e6;
import p000X.AbstractC43441vY;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C74553bN;
import p000X.InterfaceC75993eK;

/* loaded from: classes2.dex */
public class CustomFrameLayout extends FbFrameLayout {
    public CopyOnWriteArrayList A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public CustomFrameLayout(Context context) {
        super(context);
        this.A04 = null;
        this.A03 = null;
        this.A02 = null;
        this.A05 = true;
    }

    private final void A00(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0Q, i, i);
            this.A04 = typedArrayObtainStyledAttributes.getString(0);
            typedArrayObtainStyledAttributes.recycle();
            String str = this.A04;
            if (str != null) {
                this.A03 = AbstractC10760Rg.A0Z(str, ".onMeasure");
                this.A02 = AbstractC10760Rg.A0Z(str, ".onLayout");
            }
        }
    }

    public void A0T(int i) {
        this.A01 = i;
        Systrace.A0F(32L);
        String strA00 = this.A04;
        if (strA00 == null) {
            strA00 = AbstractC34521e6.A00(getClass());
        }
        C02M.A07("%s.setContentView", strA00, 281185178);
        try {
            try {
                LayoutInflater.from(getContext()).inflate(i, this);
                C02M.A00(379809121);
            } catch (RuntimeException e) {
                C74553bN.A01(this, e, this.A01);
                throw C0RU.createAndThrow();
            } catch (StackOverflowError e2) {
                C74553bN.A01(this, e2, this.A01);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            C02M.A00(1128137987);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
            CopyOnWriteArrayList copyOnWriteArrayList = this.A00;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
                return;
            }
            Iterator it = this.A00.iterator();
            while (it.hasNext()) {
                InterfaceC75993eK interfaceC75993eK = (InterfaceC75993eK) it.next();
                interfaceC75993eK.C1I();
                this.A00.remove(interfaceC75993eK);
            }
        } catch (RuntimeException | StackOverflowError e) {
            C74553bN.A01(this, e, this.A01);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        if (this.A05) {
            super.dispatchRestoreInstanceState(sparseArray);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        if (this.A05) {
            super.dispatchSaveInstanceState(sparseArray);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1337125802);
        super.onAttachedToWindow();
        C0DX.A0C(-1525131183, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1646192049);
        super.onDetachedFromWindow();
        C0DX.A0C(1938844599, iA06);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        String str = this.A02;
        boolean z2 = false;
        if (str != null) {
            z2 = true;
            C02M.A05(str, 237563777);
        }
        try {
            try {
                super.onLayout(z, i, i2, i3, i4);
                if (z2) {
                    C02M.A00(-1760800179);
                }
            } catch (RuntimeException e) {
                C74553bN.A01(this, e, this.A01);
                throw C0RU.createAndThrow();
            } catch (StackOverflowError e2) {
                C74553bN.A01(this, e2, this.A01);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            if (z2) {
                C02M.A00(1425475279);
            }
            throw th;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        String str = this.A03;
        boolean z = false;
        if (str != null) {
            z = true;
            C02M.A05(str, -848304154);
        }
        try {
            try {
                super.onMeasure(i, i2);
                if (z) {
                    C02M.A00(1675391452);
                }
            } catch (RuntimeException e) {
                C74553bN.A01(this, e, this.A01);
                throw C0RU.createAndThrow();
            } catch (StackOverflowError e2) {
                C74553bN.A01(this, e2, this.A01);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            if (z) {
                C02M.A00(-1941686848);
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

    public CustomFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A04 = null;
        this.A03 = null;
        this.A02 = null;
        this.A05 = true;
        A00(context, attributeSet, 0);
    }

    public CustomFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A04 = null;
        this.A03 = null;
        this.A02 = null;
        this.A05 = true;
        A00(context, attributeSet, i);
    }
}
