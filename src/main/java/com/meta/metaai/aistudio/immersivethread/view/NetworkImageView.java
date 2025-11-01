package com.meta.metaai.aistudio.immersivethread.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0DX;
import p000X.C1075053c;
import p000X.C1075753k;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C37947I1r;
import p000X.C40871JVx;
import p000X.C5LL;
import p000X.C5M1;
import p000X.C5M2;
import p000X.C7n7;
import p000X.ECK;
import p000X.InterfaceC162197iL;
import p000X.InterfaceC164557mN;

/* loaded from: classes8.dex */
public final class NetworkImageView extends AppCompatImageView {
    public CallerContext A00;
    public C03R A01;
    public Function1 A02;
    public Function3 A03;
    public boolean A04;
    public final C40871JVx A05;
    public final C37947I1r A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A00(InterfaceC162197iL interfaceC162197iL) {
        setVisibility(0);
        Drawable drawableAK9 = C1075053c.A01().AK9(null);
        C1075753k c1075753kA03 = C1075053c.A03().A03(AbstractC165607oQ.A08(this), null, null, null, AbstractC22352AkD.A0G(AbstractC165607oQ.A0E()), interfaceC162197iL, this.A00, false);
        InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
        C24750yX.A0K(drawableAK9, AbstractC22351AkC.A00(4));
        interfaceC164557mNA01.ATM(null, null, null, (C7n7) drawableAK9, c1075753kA03, null, this.A06, this.A00);
        super.setImageDrawable(drawableAK9);
    }

    public static final void A01(NetworkImageView networkImageView, int i, int i2) {
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        float fMax = (float) Math.max(r5 / r6, networkImageView.getMeasuredHeight() / i2);
        matrixA0T.postScale(fMax, fMax, 0.5f, 0.5f);
        matrixA0T.postTranslate(AbstractC36436HSr.A00(networkImageView.getMeasuredWidth(), i * fMax), 0.0f);
        networkImageView.setImageMatrix(matrixA0T);
    }

    public final void A02(String str) {
        C40871JVx c40871JVx = this.A05;
        if (c40871JVx.A00(str)) {
            Function1 function1 = this.A02;
            if (function1 != null) {
                function1.invoke(str);
                return;
            }
            return;
        }
        c40871JVx.A00 = C18N.A17(Long.valueOf(AnonymousClass001.A06()), str);
        if (str != null) {
            A00(C5LL.A02(str, null));
        } else {
            super.setImageBitmap(null);
            setVisibility(8);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-395912470);
        super.onSizeChanged(i, i2, i3, i4);
        if (this.A04) {
            A01(this, AbstractC22357AkI.A04(this.A01), AbstractC22356AkH.A04(this.A01));
        }
        C0DX.A0C(1787718906, iA06);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            A00(new C5M1(bitmap));
        } else {
            super.setImageBitmap(null);
            setVisibility(8);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable != null) {
            A00(new C5M2(drawable));
        } else {
            super.setImageBitmap(null);
            setVisibility(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkImageView(Context context) {
        this(context, null, 0, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkImageView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = callerContext;
        this.A01 = new C03R(0, 0);
        this.A05 = new C40871JVx();
        this.A06 = new C37947I1r(this, 7);
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        CallerContext callerContextA0B = this.A00;
        int[] iArr = AbstractC43441vY.A1n;
        C24750yX.A0D(iArr);
        if (callerContextA0B == null) {
            callerContextA0B = CallerContext.A0B("NetworkImageView");
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                String string = typedArrayObtainStyledAttributes.getString(0);
                callerContextA0B = string != null ? CallerContext.A0B(string) : callerContextA0B;
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.A00 = callerContextA0B;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ NetworkImageView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, ECK.A01(i2, i), (i2 & 8) != 0 ? null : callerContext);
    }
}
