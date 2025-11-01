package com.facebook.picassolike;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.ECF;
import p000X.ECH;
import p000X.ECK;
import p000X.K4U;

/* loaded from: classes8.dex */
public final class PicassoLikeViewStub extends View {
    public final K4U A00;

    public PicassoLikeViewStub(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = (K4U) AbstractC272018e.A05(114832);
    }

    public final View A00() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw AnonymousClass001.A0P(AnonymousClass001.A0Z(parent, "PicassoLikeViewStub must have a non-null ViewGroup viewParent: ", AnonymousClass001.A0k()));
        }
        LayoutInflater layoutInflaterA06 = ECH.A06(this);
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        View viewA0C = ECF.A0C(layoutInflaterA06, viewGroup, C01932._name_removed__res_0x7f1e01b2);
        viewA0C.setId(getId());
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewA0C, iIndexOfChild, layoutParams);
            return viewA0C;
        }
        viewGroup.addView(viewA0C, iIndexOfChild);
        return viewA0C;
    }

    public /* synthetic */ PicassoLikeViewStub(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, ECK.A01(i2, i));
    }

    public PicassoLikeViewStub(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
