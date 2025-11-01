package com.facebook.messaging.rtc.incall.impl.mediasync.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.RoundedCornersFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.C24750yX;
import p000X.C43961wV;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class MediaSyncPlayerView extends RoundedCornersFrameLayout implements CallerContextable {
    public static final CallerContext A05 = CallerContext.A06(MediaSyncPlayerView.class);
    public final View A00;
    public final TextView A01;
    public final TextView A02;
    public final FbDraweeView A03;
    public final C43961wV A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSyncPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Context context2 = getContext();
        LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e03e7, this);
        this.A03 = (FbDraweeView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d9a);
        this.A00 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0da0);
        this.A02 = AbstractC36435HSq.A0l(this, R.id._name_removed__res_0x7f0b0da2);
        this.A01 = AbstractC36435HSq.A0l(this, R.id._name_removed__res_0x7f0b0da1);
        this.A04 = AbstractC36439HSu.A0f(this, R.id._name_removed__res_0x7f0b182b);
        setCornerRadius(context2.getResources().getDimension(C01882._name_removed__res_0x7f19000e));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncPlayerView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MediaSyncPlayerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
