package com.facebook.widget.titlebar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.orca.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C24750yX;
import p000X.InterfaceC50571OZg;

/* loaded from: classes8.dex */
public final class TitleBarViewStub extends View {
    public WeakReference A00;
    public final int A01;
    public final int A02;
    public final C02P A03;
    public final Boolean A04;
    public final Boolean A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleBarViewStub(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A03 = (C02P) AbstractC93734aB.A11();
        this.A02 = AnonymousClass001.A01(AbstractC272018e.A05(100720));
        this.A01 = AnonymousClass001.A01(AbstractC272018e.A05(115385));
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A2W, i, 0);
        this.A06 = AbstractC79683n4.A01(context, typedArrayA0I, 3);
        this.A04 = typedArrayA0I.hasValue(1) ? Boolean.valueOf(typedArrayA0I.getBoolean(1, false)) : null;
        this.A05 = typedArrayA0I.hasValue(2) ? Boolean.valueOf(typedArrayA0I.getBoolean(2, false)) : null;
        typedArrayA0I.recycle();
        setWillNotDraw(true);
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
        KeyEvent.Callback callbackRequireViewById;
        WeakReference weakReference = this.A00;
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
            Context context = getContext();
            AbstractC165637oT.A12(context);
            ViewParent parent = getParent();
            if (!(parent instanceof ViewGroup)) {
                throw AnonymousClass001.A0P("ViewStub must have a non-null ViewGroup viewParent");
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            View viewInflate = LayoutInflater.from(context).inflate((this.A03 == C02P.A0D && AnonymousClass001.A0K().equals(this.A05)) ? this.A01 : this.A02, viewGroup, false);
            if (viewInflate instanceof InterfaceC50571OZg) {
                callbackRequireViewById = viewInflate;
            } else {
                callbackRequireViewById = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b171c);
                C24750yX.A0K(callbackRequireViewById, "null cannot be cast to non-null type com.facebook.widget.titlebar.FbTitleBar");
            }
            InterfaceC50571OZg interfaceC50571OZg = (InterfaceC50571OZg) callbackRequireViewById;
            String str = this.A06;
            if (str != null) {
                interfaceC50571OZg.D5Z(str);
            }
            Boolean bool = this.A04;
            if (bool != null) {
                interfaceC50571OZg.Czd(bool.booleanValue());
            }
            int iIndexOfChild = viewGroup.indexOfChild(this);
            viewGroup.removeViewInLayout(this);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
            } else {
                viewGroup.addView(viewInflate, iIndexOfChild);
            }
            this.A00 = AbstractC93734aB.A1C(viewInflate);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TitleBarViewStub(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ TitleBarViewStub(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TitleBarViewStub(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
