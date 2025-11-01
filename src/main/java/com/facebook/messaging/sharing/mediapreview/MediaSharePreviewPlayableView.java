package com.facebook.messaging.sharing.mediapreview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.video.player.FbVideoView;
import com.facebook.widget.CustomFrameLayout;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC165607oQ;
import p000X.AbstractC43441vY;
import p000X.C0M4;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C475727j;
import p000X.C5VO;
import p000X.ECF;
import p000X.ECI;

/* loaded from: classes7.dex */
public final class MediaSharePreviewPlayableView extends CustomFrameLayout implements CallerContextable {
    public ImageView A00;
    public TextView A01;
    public C475727j A02;
    public FbDraweeView A03;
    public C0M4 A04;
    public C5VO A05;
    public FbVideoView A06;
    public ExecutorService A07;
    public boolean A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSharePreviewPlayableView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        this.A09 = AbstractC165607oQ.A0O();
        this.A0A = C273518x.A00(49287);
        this.A0B = C273518x.A00(101334);
        A00(attributeSet);
    }

    private final void A00(AttributeSet attributeSet) {
        this.A04 = ECF.A0X();
        this.A07 = ECI.A19();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC43441vY.A1j);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSharePreviewPlayableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        this.A09 = AbstractC165607oQ.A0O();
        this.A0A = C273518x.A00(49287);
        this.A0B = C273518x.A00(101334);
        A00(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSharePreviewPlayableView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A09 = AbstractC165607oQ.A0O();
        this.A0A = C273518x.A00(49287);
        this.A0B = C273518x.A00(101334);
        A00(null);
    }
}
