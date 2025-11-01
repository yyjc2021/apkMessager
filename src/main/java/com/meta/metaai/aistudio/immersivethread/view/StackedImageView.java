package com.meta.metaai.aistudio.immersivethread.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC16250gj;
import p000X.AbstractC36441HSw;
import p000X.AbstractC43441vY;
import p000X.C24750yX;
import p000X.C37299Hml;
import p000X.C40871JVx;
import p000X.ECK;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class StackedImageView extends FrameLayout {
    public CallerContext A00;
    public final C37299Hml A01;
    public final NetworkImageView A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedImageView(Context context) {
        this(context, null, 0, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedImageView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = callerContext;
        int[] iArr = AbstractC43441vY.A2F;
        C24750yX.A0D(iArr);
        if (callerContext == null) {
            callerContext = CallerContext.A0B("StackedImageView");
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                String string = typedArrayObtainStyledAttributes.getString(0);
                callerContext = string != null ? CallerContext.A0B(string) : callerContext;
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.A00 = callerContext;
        C37299Hml c37299Hml = new C37299Hml(context, null, 0);
        c37299Hml.A00 = callerContext;
        c37299Hml.A01 = new C40871JVx();
        NetworkImageView networkImageView = new NetworkImageView(context, null, 0, callerContext);
        NetworkImageView networkImageView2 = new NetworkImageView(context, null, 0, c37299Hml.A00);
        networkImageView.setAlpha(0.0f);
        networkImageView2.setAlpha(0.0f);
        AbstractC36441HSw.A0Q(networkImageView, networkImageView2, c37299Hml);
        c37299Hml.A02 = AbstractC16250gj.A1H(networkImageView, networkImageView2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c37299Hml;
        NetworkImageView networkImageView3 = new NetworkImageView(context, null, 0, this.A00);
        networkImageView3.setVisibility(8);
        this.A02 = networkImageView3;
        AbstractC36441HSw.A0Q(c37299Hml, networkImageView3, this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ StackedImageView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, ECK.A01(i2, i), (i2 & 8) != 0 ? null : callerContext);
    }
}
