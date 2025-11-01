package com.facebook.messaging.audio.playback.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.FbImageView;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C1289965x;
import p000X.C1290065y;
import p000X.C21060A0n;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C45761zk;
import p000X.C45801zo;
import p000X.C45811zp;
import p000X.C82S;
import p000X.C95v;
import p000X.EnumC34131dQ;
import p000X.EnumC45771zl;
import p000X.InterfaceC21945Ad4;

/* loaded from: classes5.dex */
public final class AudioPlayerWaveformBubbleView extends CustomLinearLayout {
    public InterfaceC21945Ad4 A00;
    public ThreadViewColorScheme A01;
    public Integer A02;
    public boolean A03;
    public boolean A04;
    public int A05;
    public Drawable A06;
    public Drawable A07;
    public Drawable A08;
    public final TextView A09;
    public final TextView A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final FbView A0D;
    public final FbImageView A0E;
    public final VoiceVisualizer A0F;
    public final long A0G;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioPlayerWaveformBubbleView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView) throws Resources.NotFoundException {
        boolean z;
        MigColorScheme migColorScheme;
        MigColorScheme migColorScheme2;
        Animation animationLoadAnimation;
        int i;
        Integer num = audioPlayerWaveformBubbleView.A02;
        Integer num2 = C0RG.A01;
        if (num == num2 || num == C0RG.A0C) {
            CharSequence text = audioPlayerWaveformBubbleView.A09.getText();
            C24750yX.A0C(text);
            z = text.length() > 0;
        }
        int i2 = z ? 0 : 8;
        Integer num3 = audioPlayerWaveformBubbleView.A02;
        int i3 = num3 == C0RG.A0Y ? 8 : 0;
        boolean z2 = audioPlayerWaveformBubbleView.A04 && (num3 == num2 || num3 == C0RG.A0C);
        TextView textView = audioPlayerWaveformBubbleView.A09;
        if (i2 != textView.getVisibility()) {
            textView.clearAnimation();
            TextView textView2 = audioPlayerWaveformBubbleView.A0A;
            textView2.clearAnimation();
            Context context = audioPlayerWaveformBubbleView.getContext();
            if (i2 == 8) {
                animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim._name_removed__res_0x7f010075);
                i = R.anim._name_removed__res_0x7f010095;
            } else {
                animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim._name_removed__res_0x7f010076);
                i = R.anim._name_removed__res_0x7f010096;
            }
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i);
            textView.startAnimation(animationLoadAnimation);
            textView2.startAnimation(animationLoadAnimation2);
        }
        audioPlayerWaveformBubbleView.A0E.setVisibility(i3);
        textView.setVisibility(i2);
        audioPlayerWaveformBubbleView.A0F.A06 = z2;
        int i4 = audioPlayerWaveformBubbleView.A05;
        boolean z3 = audioPlayerWaveformBubbleView.A03;
        ThreadViewColorScheme threadViewColorScheme = audioPlayerWaveformBubbleView.A01;
        if (threadViewColorScheme == null || (migColorScheme = threadViewColorScheme.A0E) == null) {
            migColorScheme = (MigColorScheme) audioPlayerWaveformBubbleView.A0C.A00.get();
        }
        if (i4 != (z3 ? migColorScheme.BOc() : migColorScheme.Abf()) || audioPlayerWaveformBubbleView.A07 == null || audioPlayerWaveformBubbleView.A06 == null) {
            boolean z4 = audioPlayerWaveformBubbleView.A03;
            ThreadViewColorScheme threadViewColorScheme2 = audioPlayerWaveformBubbleView.A01;
            if (threadViewColorScheme2 == null || (migColorScheme2 = threadViewColorScheme2.A0E) == null) {
                migColorScheme2 = (MigColorScheme) audioPlayerWaveformBubbleView.A0C.A00.get();
            }
            audioPlayerWaveformBubbleView.A05 = z4 ? migColorScheme2.BOc() : migColorScheme2.Abf();
            C45811zp c45811zp = C45801zo.A03;
            Resources resources = audioPlayerWaveformBubbleView.getResources();
            C24750yX.A0C(resources);
            C0M4 c0m4 = audioPlayerWaveformBubbleView.A0B.A00;
            C45761zk c45761zk = (C45761zk) c0m4.get();
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5m;
            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
            audioPlayerWaveformBubbleView.A07 = c45811zp.A03(resources, c45761zk.A0B(enumC34131dQ, enumC45771zl, -1), audioPlayerWaveformBubbleView.A05);
            audioPlayerWaveformBubbleView.A06 = c45811zp.A03(resources, ((C45761zk) c0m4.get()).A0B(EnumC34131dQ.A5U, enumC45771zl, -1), audioPlayerWaveformBubbleView.A05);
            audioPlayerWaveformBubbleView.A08 = audioPlayerWaveformBubbleView.getContext().getDrawable(C01903.orca_audio_loading_spinner_neue);
            audioPlayerWaveformBubbleView.A01(false);
        }
    }

    private final void A01(boolean z) {
        AnimationDrawable animationDrawable;
        if (this.A02 == C0RG.A00 && (this.A08 instanceof AnimationDrawable)) {
            FbImageView fbImageView = this.A0E;
            fbImageView.setImageDrawable(null);
            fbImageView.setBackground(this.A08);
            Drawable drawable = this.A08;
            if (!(drawable instanceof AnimationDrawable) || (animationDrawable = (AnimationDrawable) drawable) == null) {
                return;
            }
            animationDrawable.start();
            return;
        }
        Drawable drawable2 = this.A08;
        if (drawable2 instanceof AnimationDrawable) {
            AnimationDrawable animationDrawable2 = (AnimationDrawable) drawable2;
            if (animationDrawable2 != null) {
                animationDrawable2.start();
            }
            this.A0E.setBackground(null);
        }
        FbImageView fbImageView2 = this.A0E;
        Integer num = this.A02;
        Integer num2 = C0RG.A01;
        fbImageView2.setImageDrawable(num == num2 ? this.A06 : this.A07);
        AbstractC165607oQ.A1E(getContext(), fbImageView2, this.A02 == num2 ? 2132018780 : 2132018781);
        if (z && fbImageView2.isFocused()) {
            fbImageView2.sendAccessibilityEvent(8);
        }
    }

    public final void A0F(long j) {
        String strA01;
        if (j == -1) {
            strA01 = getResources().getString(2132018785);
        } else {
            if (j == -2) {
                strA01 = AbstractC10760Rg.A0M(C95v.A01(this.A0G), '+');
                this.A0A.setText(strA01);
            }
            strA01 = C95v.A01(j);
        }
        C24750yX.A0C(strA01);
        this.A0A.setText(strA01);
    }

    public final void A0G(FbUserSession fbUserSession, C1290065y c1290065y, Integer num, int i, int i2, boolean z, boolean z2) throws Resources.NotFoundException {
        MigColorScheme migColorSchemeA0o;
        MigColorScheme migColorSchemeA0o2;
        C21060A0n c21060A0n;
        C24750yX.A0G(fbUserSession, 0);
        this.A03 = z2;
        ThreadViewColorScheme threadViewColorScheme = this.A01;
        if (threadViewColorScheme == null || (migColorSchemeA0o = threadViewColorScheme.A0E) == null) {
            migColorSchemeA0o = AbstractC165627oS.A0o(this.A0C);
        }
        int iBOc = z2 ? migColorSchemeA0o.BOc() : migColorSchemeA0o.Abf();
        this.A0A.setTextColor(iBOc);
        TextView textView = this.A09;
        textView.setTextColor(iBOc);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
        C1289965x c1289965x = new C1289965x();
        c1289965x.A00(dimensionPixelSize);
        C1290065y c1290065y2 = new C1290065y(c1289965x);
        boolean z3 = this.A03;
        ThreadViewColorScheme threadViewColorScheme2 = this.A01;
        if (threadViewColorScheme2 == null || (migColorSchemeA0o2 = threadViewColorScheme2.A0E) == null) {
            migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A0C);
        }
        int iAbf = z3 ? migColorSchemeA0o2.Abf() : migColorSchemeA0o2.BOc();
        Context context = getContext();
        C82S c82s = new C82S();
        c82s.A06(c1290065y2);
        c82s.A05(iAbf, false);
        c82s.setAlpha(this.A03 ? 51 : 255);
        textView.setBackgroundDrawable(c82s);
        this.A0F.A03(iBOc);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0185);
        ViewGroup.LayoutParams layoutParams = viewA02.getLayoutParams();
        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C24750yX.A0C(context);
        marginLayoutParams.setMarginStart(C0CS.A00(context, i));
        viewA02.setLayoutParams(marginLayoutParams);
        C82S c82s2 = new C82S();
        c82s2.A06(c1290065y);
        if (num != null && c82s2.A01 != (c21060A0n = new C21060A0n(C0RG.A00, new int[]{i2, num.intValue()}))) {
            c82s2.A01 = c21060A0n;
            c82s2.invalidateSelf();
        }
        c82s2.A05(i2, z);
        c82s2.setAlpha(Color.alpha(i2));
        setBackground(c82s2);
        A00(this);
    }

    public final void A0H(FbUserSession fbUserSession, Integer num) {
        C24750yX.A0I(fbUserSession, num);
        boolean zA1X = AbstractC93744aC.A1X(this.A02, num);
        this.A02 = num;
        A01(zA1X);
        A00(this);
        setKeepScreenOn(num == C0RG.A01);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        InterfaceC21945Ad4 interfaceC21945Ad4 = this.A00;
        if (interfaceC21945Ad4 == null || !interfaceC21945Ad4.C9m(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public final void setProgress(float f) {
        VoiceVisualizer voiceVisualizer = this.A0F;
        voiceVisualizer.A00 = f;
        voiceVisualizer.postInvalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPlayerWaveformBubbleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0B = AbstractC165607oQ.A0M();
        this.A0C = C273318u.A01(context, 66203);
        this.A0G = AnonymousClass001.A07(AbstractC272018e.A07(AbstractC93734aB.A0B(this), 66568));
        this.A02 = C0RG.A0N;
        this.A05 = -1;
        A0E(C01932._name_removed__res_0x7f1e008d);
        VoiceVisualizer voiceVisualizer = (VoiceVisualizer) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0184);
        this.A0F = voiceVisualizer;
        this.A0E = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b017c);
        this.A0A = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0188);
        this.A09 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b017e);
        this.A0D = (FbView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b01bd);
        voiceVisualizer.A05 = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioPlayerWaveformBubbleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ AudioPlayerWaveformBubbleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
