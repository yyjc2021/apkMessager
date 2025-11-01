package com.meta.metaai.aistudio.immersivethread.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC16250gj;
import p000X.AbstractC36441HSw;
import p000X.AbstractC43441vY;
import p000X.C0RG;
import p000X.C23053Aw8;
import p000X.C24750yX;
import p000X.C37301Hmq;
import p000X.C40871JVx;
import p000X.C54129Qps;
import p000X.ECK;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class StackedMediaView extends FrameLayout {
    public CallerContext A00;
    public final C23053Aw8 A01;
    public final NetworkImageView A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedMediaView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null);
        C24750yX.A0G(context, 1);
    }

    public final void A00() {
        for (C37301Hmq c37301Hmq : this.A01.A03) {
            c37301Hmq.A05.A04 = true;
            ImmersiveVideoPlayerView immersiveVideoPlayerView = c37301Hmq.A00;
            if (immersiveVideoPlayerView != null) {
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 0);
                ((C54129Qps) immersiveVideoPlayerView.A0I.getValue()).A05 = num;
            }
            ImmersiveVideoPlayerView immersiveVideoPlayerView2 = c37301Hmq.A00;
            if (immersiveVideoPlayerView2 != null) {
                Integer num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                immersiveVideoPlayerView2.A08 = num2;
                ((C54129Qps) immersiveVideoPlayerView2.A0I.getValue()).A06 = num2;
            }
        }
        this.A02.A04 = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedMediaView(Context context) {
        this(context, null, 0, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedMediaView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = callerContext;
        int[] iArr = AbstractC43441vY.A2G;
        C24750yX.A0D(iArr);
        if (callerContext == null) {
            callerContext = CallerContext.A0B("StackedMediaView");
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                String string = typedArrayObtainStyledAttributes.getString(0);
                callerContext = string != null ? CallerContext.A0B(string) : callerContext;
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.A00 = callerContext;
        C23053Aw8 c23053Aw8 = new C23053Aw8(context, null, 0);
        c23053Aw8.A01 = callerContext;
        c23053Aw8.A02 = new C40871JVx();
        C24750yX.A0D(AbstractC43441vY.A0e);
        callerContext = callerContext == null ? CallerContext.A0B("EmbodimentFadeMediaView") : callerContext;
        c23053Aw8.A01 = callerContext;
        C37301Hmq c37301Hmq = new C37301Hmq(context, callerContext);
        C37301Hmq c37301Hmq2 = new C37301Hmq(context, c23053Aw8.A01);
        c37301Hmq.setAlpha(0.0f);
        c37301Hmq2.setAlpha(0.0f);
        AbstractC36441HSw.A0Q(c37301Hmq, c37301Hmq2, c23053Aw8);
        c23053Aw8.A03 = AbstractC16250gj.A1H(c37301Hmq, c37301Hmq2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c23053Aw8;
        NetworkImageView networkImageView = new NetworkImageView(context, null, 0, this.A00);
        networkImageView.setVisibility(8);
        this.A02 = networkImageView;
        AbstractC36441HSw.A0Q(c23053Aw8, networkImageView, this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedMediaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ StackedMediaView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, ECK.A01(i2, i), (i2 & 8) != 0 ? null : callerContext);
    }
}
