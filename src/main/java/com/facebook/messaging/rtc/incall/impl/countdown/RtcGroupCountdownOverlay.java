package com.facebook.messaging.rtc.incall.impl.countdown;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.widget.ImageButton;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.widgets.gradientbackground.GradientCallBackgroundView;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.rtc.views.common.CountdownView;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC165647oU;
import p000X.C0M4;
import p000X.C1921393t;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C41681s6;

/* loaded from: classes5.dex */
public final class RtcGroupCountdownOverlay extends CustomFrameLayout {
    public CountDownTimer A00;
    public ImageButton A01;
    public C0M4 A02;
    public C0M4 A03;
    public C41681s6 A04;
    public LithoView A05;
    public C1921393t A06;
    public GradientCallBackgroundView A07;
    public FbTextView A08;
    public FbTextView A09;
    public FbTextView A0A;
    public CountdownView A0B;
    public boolean A0C;
    public boolean A0D;
    public final C273418w A0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcGroupCountdownOverlay(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0E = C273318u.A00(66848);
        AbstractC165647oU.A0q(context, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcGroupCountdownOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0E = C273318u.A00(66848);
        AbstractC165647oU.A0q(context, this);
    }
}
