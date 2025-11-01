package com.facebook.wearable.mediastream.layouts;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC43441vY;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC52479Po3;
import p000X.AbstractC93744aC;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C36896Hf6;
import p000X.C52799PtZ;
import p000X.ECI;
import p000X.P7I;
import p000X.P7J;
import p000X.P7K;
import p000X.P7L;
import p000X.P7M;
import p000X.P7N;
import p000X.P7Q;
import p000X.P7R;
import p000X.P7S;
import p000X.P7T;
import p000X.P7U;
import p000X.P7V;
import p000X.P7Y;
import p000X.Qp7;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class StatusIndicator extends RelativeLayout {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Drawable A04;
    public Drawable A05;
    public Drawable A06;
    public GradientDrawable A07;
    public View A08;
    public ImageView A09;
    public ImageView A0A;
    public ImageView A0B;
    public LinearLayout A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final View A0J;
    public final ImageView A0K;
    public final ImageView A0L;
    public final ImageView A0M;
    public final ImageView A0N;
    public final TextView A0O;
    public final TextView A0P;
    public final TextView A0Q;
    public final C52799PtZ A0R;
    public final String A0S;
    public final float A0T;
    public final ImageView A0U;
    public final ImageView A0V;
    public final ImageView A0W;
    public final ImageView A0X;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatusIndicator(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(TextView textView, StatusIndicator statusIndicator, Integer num, boolean z, boolean z2) {
        int i;
        if (num != null) {
            textView.setText(num.intValue());
        } else {
            textView.setText("");
        }
        textView.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        ImageView imageView = statusIndicator.A0X;
        if (z2) {
            i = z ? 0 : 8;
        }
        imageView.setVisibility(i);
    }

    public static final void A01(StatusIndicator statusIndicator) {
        statusIndicator.A0W.setVisibility(8);
        statusIndicator.A0V.setVisibility(8);
        statusIndicator.A0K.setVisibility(8);
        statusIndicator.A0R.A09.setVisibility(8);
        statusIndicator.A0N.setVisibility(8);
        statusIndicator.A0L.setVisibility(8);
        statusIndicator.A0U.setVisibility(8);
        statusIndicator.A0M.setVisibility(8);
        statusIndicator.A0O.setVisibility(8);
        statusIndicator.A0Q.setVisibility(8);
        TextView textView = statusIndicator.A0P;
        if (!C24750yX.areEqual(textView.getText(), statusIndicator.A0S)) {
            textView.setVisibility(8);
        } else if (statusIndicator.A0D) {
            return;
        }
        statusIndicator.A0X.setVisibility(8);
    }

    public static final void A02(StatusIndicator statusIndicator) {
        LinearLayout linearLayout = statusIndicator.A0C;
        linearLayout.measure(0, 0);
        ViewGroup.LayoutParams layoutParams = statusIndicator.getLayoutParams();
        layoutParams.height = linearLayout.getMeasuredHeight();
        layoutParams.width = linearLayout.getMeasuredWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v17, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    public final void A03(AbstractC52479Po3 abstractC52479Po3, boolean z) {
        KeyEvent.Callback callback;
        TextView textView;
        Resources resources;
        int i;
        Object[] objArr;
        TextView textView2;
        int i2;
        TextView textView3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        A01(this);
        if (!(abstractC52479Po3 instanceof P7T)) {
            if (!(abstractC52479Po3 instanceof P7Y)) {
                if (abstractC52479Po3 instanceof P7V) {
                    this.A0U.setVisibility(0);
                    textView3 = this.A0Q;
                    i3 = R.string._name_removed__res_0x7f1401bb;
                } else {
                    if (abstractC52479Po3 instanceof P7I) {
                        this.A0L.setVisibility(0);
                        A00(this.A0Q, this, Integer.valueOf(R.string._name_removed__res_0x7f1401ae), true, false);
                        callback = this.A0O;
                    } else if (abstractC52479Po3 instanceof P7M) {
                        this.A0V.setVisibility(0);
                        textView3 = this.A0Q;
                        i3 = R.string._name_removed__res_0x7f1401a7;
                    } else if (abstractC52479Po3 instanceof P7N) {
                        this.A0W.setVisibility(0);
                        textView3 = this.A0Q;
                        i3 = R.string._name_removed__res_0x7f1401a9;
                    } else if (abstractC52479Po3 instanceof P7L) {
                        AbstractC50866Og1.A1H(this);
                        textView3 = this.A0Q;
                        i3 = R.string._name_removed__res_0x7f1401a5;
                    } else if (abstractC52479Po3 instanceof P7U) {
                        ImageView imageView3 = this.A0M;
                        imageView3.setColorFilter(this.A01, PorterDuff.Mode.SRC_IN);
                        A00(this.A0Q, this, Integer.valueOf(R.string._name_removed__res_0x7f1401b9), true, false);
                        imageView = imageView3;
                    } else if (abstractC52479Po3 instanceof P7K) {
                        AbstractC50866Og1.A1H(this);
                        textView3 = this.A0Q;
                        i3 = R.string._name_removed__res_0x7f1401a4;
                    } else if (abstractC52479Po3 instanceof P7J) {
                        ImageView imageView4 = this.A0M;
                        imageView4.setColorFilter(this.A0G, PorterDuff.Mode.SRC_IN);
                        A00(this.A0Q, this, Integer.valueOf(R.string._name_removed__res_0x7f1401a2), true, false);
                        A00(this.A0P, this, Integer.valueOf(R.string._name_removed__res_0x7f1401ac), true, true);
                        imageView = imageView4;
                    } else {
                        if (abstractC52479Po3 instanceof P7S) {
                            AbstractC50866Og1.A1H(this);
                            textView = this.A0Q;
                            resources = this.A0J.getResources();
                            i = R.string._name_removed__res_0x7f1401b0;
                            objArr = new Object[]{"Meta AI"};
                        } else if (abstractC52479Po3 instanceof P7Q) {
                            AbstractC50866Og1.A1H(this);
                            Context context = getContext();
                            String string = context.getApplicationContext().getString(((PackageItemInfo) context.getApplicationContext().getApplicationInfo()).labelRes);
                            C24750yX.A0C(string);
                            textView = this.A0Q;
                            resources = this.A0J.getResources();
                            i = R.string._name_removed__res_0x7f140195;
                            objArr = new Object[]{string};
                        } else {
                            if (!(abstractC52479Po3 instanceof P7R)) {
                                if (z) {
                                    this.A0R.A00();
                                } else {
                                    this.A0K.setColorFilter(this.A0I, PorterDuff.Mode.SRC_IN);
                                }
                                if (!C24750yX.areEqual(this.A0P.getText(), this.A0S) || this.A0D) {
                                    this.A0L.setVisibility(0);
                                    imageView = z ? this.A0R.A09 : this.A0K;
                                }
                                A02(this);
                            }
                            AbstractC50866Og1.A1H(this);
                            A00(this.A0Q, this, Integer.valueOf(R.string._name_removed__res_0x7f1401a8), true, false);
                            TextView textView4 = this.A0P;
                            textView4.setText(this.A0J.getResources().getString(R.string._name_removed__res_0x7f1401af, "Meta AI"));
                            textView4.setVisibility(0);
                            callback = this.A0X;
                        }
                        textView.setText(resources.getString(i, objArr));
                        textView.setVisibility(0);
                        textView2 = this.A0P;
                        i2 = R.string._name_removed__res_0x7f140194;
                    }
                    imageView = (View) callback;
                }
                A00(textView3, this, Integer.valueOf(i3), true, false);
                A02(this);
            }
            if (z) {
                this.A0R.A00();
            }
            imageView.setVisibility(0);
            A02(this);
        }
        if (z) {
            C52799PtZ c52799PtZ = this.A0R;
            c52799PtZ.A0C.clearColorFilter();
            c52799PtZ.A0B.clearColorFilter();
            c52799PtZ.A0A.setColorFilter(c52799PtZ.A00);
            imageView2 = c52799PtZ.A09;
        } else {
            ImageView imageView5 = this.A0K;
            imageView5.setColorFilter(this.A0G, PorterDuff.Mode.SRC_IN);
            imageView2 = imageView5;
        }
        imageView2.setVisibility(0);
        A00(this.A0Q, this, Integer.valueOf(R.string._name_removed__res_0x7f1401b8), true, false);
        textView2 = this.A0P;
        i2 = R.string._name_removed__res_0x7f1401ac;
        A00(textView2, this, Integer.valueOf(i2), true, true);
        A02(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(AbstractC52479Po3 abstractC52479Po3, boolean z, boolean z2, boolean z3) {
        String str;
        ImageView imageView;
        ImageView imageView2 = this.A09;
        if (imageView2 == null) {
            str = "statusIndicatorCollapsedOutline";
        } else {
            imageView2.setVisibility(8);
            setTranslationY(z ? this.A0T : 0.0f);
            if (abstractC52479Po3 != null) {
                A03(abstractC52479Po3, z3);
            }
            A02(this);
            if (!this.A0E) {
                return;
            }
            if (z2) {
                ImageView imageView3 = this.A0B;
                str = "statusIndicatorRightArrow";
                if (imageView3 != null) {
                    imageView3.setTranslationY(z ? this.A0T : 0.0f);
                    imageView = this.A0B;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        return;
                    }
                }
            } else {
                ImageView imageView4 = this.A0A;
                str = "statusIndicatorLeftArrow";
                if (imageView4 != null) {
                    imageView4.setTranslationY(z ? this.A0T : 0.0f);
                    imageView = this.A0A;
                    if (imageView != null) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0753, this);
        C24750yX.A0C(viewInflate);
        this.A0J = viewInflate;
        this.A0C = (LinearLayout) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b15eb);
        this.A0E = true;
        this.A0Q = ECI.A0C(this, R.id._name_removed__res_0x7f0b154d);
        this.A0X = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b1544);
        this.A0P = ECI.A0C(this, R.id._name_removed__res_0x7f0b153e);
        Resources resources = getResources();
        this.A0S = AbstractC93744aC.A0k(resources, R.string._name_removed__res_0x7f1401a6);
        this.A0D = true;
        this.A03 = resources.getDimensionPixelSize(2132344911);
        this.A02 = context.getColor(C01872._name_removed__res_0x7f1803b0);
        this.A0T = viewInflate.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190169);
        this.A0H = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
        this.A0G = context.getColor(C01872._name_removed__res_0x7f1803af);
        this.A01 = context.getColor(C01872._name_removed__res_0x7f1803ad);
        this.A00 = context.getColor(C01872._name_removed__res_0x7f1802f5);
        this.A0I = context.getColor(C01872._name_removed__res_0x7f180003);
        this.A0M = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b07d1);
        this.A0W = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b16c6);
        this.A0V = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b16c5);
        this.A0K = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b0275);
        View viewRequireViewById = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b18a1);
        C24750yX.A0C(viewRequireViewById);
        C52799PtZ c52799PtZ = new C52799PtZ();
        c52799PtZ.A09 = viewRequireViewById;
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(viewRequireViewById, R.id._name_removed__res_0x7f0b189f);
        c52799PtZ.A0A = imageView;
        ImageView imageView2 = (ImageView) AbstractC165617oR.A0B(viewRequireViewById, R.id._name_removed__res_0x7f0b18a2);
        c52799PtZ.A0B = imageView2;
        ImageView imageView3 = (ImageView) AbstractC165617oR.A0B(viewRequireViewById, R.id._name_removed__res_0x7f0b18a3);
        c52799PtZ.A0C = imageView3;
        Context context2 = viewRequireViewById.getContext();
        C24750yX.A0C(context2);
        c52799PtZ.A08 = context2;
        int color = context2.getColor(C01872._name_removed__res_0x7f1803ab);
        int color2 = context2.getColor(C01872._name_removed__res_0x7f180003);
        c52799PtZ.A00 = color2;
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        Integer numValueOf = Integer.valueOf(color);
        Integer numValueOf2 = Integer.valueOf(color2);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(argbEvaluator, numValueOf, numValueOf2);
        valueAnimatorOfObject.addUpdateListener(new Qp7(c52799PtZ, 0));
        c52799PtZ.A02 = valueAnimatorOfObject;
        ValueAnimator valueAnimatorA0L = AbstractC50865Og0.A0L(numValueOf2, numValueOf);
        valueAnimatorA0L.addUpdateListener(new Qp7(c52799PtZ, 1));
        c52799PtZ.A03 = valueAnimatorA0L;
        ValueAnimator valueAnimatorA0L2 = AbstractC50865Og0.A0L(numValueOf, numValueOf2);
        valueAnimatorA0L2.addUpdateListener(new Qp7(c52799PtZ, 2));
        c52799PtZ.A04 = valueAnimatorA0L2;
        ValueAnimator valueAnimatorA0L3 = AbstractC50865Og0.A0L(numValueOf2, numValueOf);
        valueAnimatorA0L3.addUpdateListener(new Qp7(c52799PtZ, 3));
        c52799PtZ.A05 = valueAnimatorA0L3;
        ValueAnimator valueAnimatorA0L4 = AbstractC50865Og0.A0L(numValueOf, numValueOf2);
        valueAnimatorA0L4.addUpdateListener(new Qp7(c52799PtZ, 4));
        c52799PtZ.A06 = valueAnimatorA0L4;
        ValueAnimator valueAnimatorA0L5 = AbstractC50865Og0.A0L(numValueOf2, numValueOf);
        valueAnimatorA0L5.addUpdateListener(new Qp7(c52799PtZ, 5));
        c52799PtZ.A07 = valueAnimatorA0L5;
        AnimatorSet animatorSet = new AnimatorSet();
        c52799PtZ.A01 = animatorSet;
        animatorSet.addListener(new C36896Hf6(c52799PtZ, 30));
        valueAnimatorA0L.setStartDelay(470L);
        valueAnimatorA0L3.setStartDelay(470L);
        valueAnimatorA0L5.setStartDelay(470L);
        imageView.setColorFilter(color);
        imageView2.setColorFilter(color);
        imageView3.setColorFilter(color);
        animatorSet.playSequentially(valueAnimatorA0L, valueAnimatorA0L2, valueAnimatorA0L3, valueAnimatorA0L4, valueAnimatorA0L5, valueAnimatorOfObject);
        animatorSet.setDuration(0L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0R = c52799PtZ;
        this.A0N = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b18a0);
        this.A0L = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b0216);
        this.A04 = context.getDrawable(C01892.battery_full_icon);
        this.A06 = context.getDrawable(C01892.battery_mid_icon);
        this.A05 = context.getDrawable(C01892.battery_low_icon);
        this.A0U = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b0218);
        this.A0O = ECI.A0C(this, R.id._name_removed__res_0x7f0b0217);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2H);
        try {
            this.A0E = typedArrayObtainStyledAttributes.getBoolean(1, true);
            this.A0D = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.A00 = typedArrayObtainStyledAttributes.getColor(8, this.A00);
            this.A01 = typedArrayObtainStyledAttributes.getColor(9, this.A01);
            this.A04 = typedArrayObtainStyledAttributes.getDrawable(5);
            this.A06 = typedArrayObtainStyledAttributes.getDrawable(7);
            this.A05 = typedArrayObtainStyledAttributes.getDrawable(6);
            this.A0F = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.A03 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, this.A03);
            this.A02 = typedArrayObtainStyledAttributes.getColor(3, this.A02);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatusIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ StatusIndicator(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
