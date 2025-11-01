package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import p000X.AbstractC1072351x;
import p000X.AbstractC36435HSq;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.ECF;
import p000X.ECH;

/* loaded from: classes8.dex */
public final class ViewStubCompat extends View {
    public LayoutInflater A00;
    public int A01;
    public int A02;
    public WeakReference A03;

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A02 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1072351x.A0R, i, 0);
        this.A01 = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        this.A02 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(0, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    public View A00() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw AnonymousClass001.A0P("ViewStub must have a non-null ViewGroup viewParent");
        }
        int i = this.A02;
        if (i == 0) {
            throw AnonymousClass001.A0L("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterA06 = this.A00;
        if (layoutInflaterA06 == null) {
            layoutInflaterA06 = ECH.A06(this);
        }
        View viewA0C = ECF.A0C(layoutInflaterA06, viewGroup, i);
        int i2 = this.A01;
        if (i2 != -1) {
            viewA0C.setId(i2);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewA0C, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewA0C, iIndexOfChild);
        }
        this.A03 = AbstractC93734aB.A1C(viewA0C);
        return viewA0C;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference weakReference = this.A03;
        if (weakReference != null) {
            View viewA0h = AbstractC36435HSq.A0h(weakReference);
            if (viewA0h == null) {
                throw AnonymousClass001.A0P("setVisibility called on un-referenced view");
            }
            viewA0h.setVisibility(i);
            return;
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            A00();
        }
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
