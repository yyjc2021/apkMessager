package com.facebook.xapp.messaging.threadview.renderer.audio.waveforms;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC93764aE;
import p000X.C0BV;
import p000X.C0RG;
import p000X.C137926d9;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C45761zk;
import p000X.C8tG;
import p000X.C8tJ;
import p000X.EnumC34131dQ;
import p000X.EnumC44601xd;
import p000X.EnumC45771zl;

/* loaded from: classes5.dex */
public final class AudioMessageWaveformsBubbleView extends CustomLinearLayout {
    public int A00;
    public View.OnClickListener A01;
    public View.OnClickListener A02;
    public MigColorScheme A03;
    public FbView A04;
    public C137926d9 A05;
    public C8tJ A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final float A0B;
    public final TextView A0C;
    public final TextView A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final FbLinearLayout A0G;
    public final FbLinearLayout A0H;
    public final VoiceVisualizer A0I;
    public final GlyphView A0J;
    public final FbLinearLayout A0K;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioMessageWaveformsBubbleView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public static final void A00(AudioMessageWaveformsBubbleView audioMessageWaveformsBubbleView) throws Resources.NotFoundException {
        Integer num;
        C273418w c273418w = audioMessageWaveformsBubbleView.A0E;
        C273418w.A0G(c273418w);
        if (C18N.A1X(C1CO.A03(), 72343488536389611L)) {
            MigColorScheme migColorScheme = audioMessageWaveformsBubbleView.A03;
            if (migColorScheme != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(migColorScheme.CsG(audioMessageWaveformsBubbleView.A08 ? EnumC44601xd.A0B : audioMessageWaveformsBubbleView.A01() ? EnumC44601xd.A06 : EnumC44601xd.A0A));
                audioMessageWaveformsBubbleView.A0G.setBackgroundDrawable(gradientDrawable);
            }
            FbLinearLayout fbLinearLayout = audioMessageWaveformsBubbleView.A0G;
            ViewGroup.LayoutParams layoutParams = fbLinearLayout.getLayoutParams();
            Resources resources = audioMessageWaveformsBubbleView.getResources();
            layoutParams.width = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
            layoutParams.height = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
            fbLinearLayout.setLayoutParams(layoutParams);
            int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
            fbLinearLayout.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190037);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
            int dimensionPixelSize5 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190037);
            GlyphView glyphView = audioMessageWaveformsBubbleView.A0J;
            Integer num2 = audioMessageWaveformsBubbleView.A07;
            Integer num3 = C0RG.A01;
            if (num2 == num3) {
                dimensionPixelSize3 = dimensionPixelSize5;
            }
            if (num2 == num3) {
                dimensionPixelSize4 = dimensionPixelSize5;
            }
            glyphView.setPadding(dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize4, dimensionPixelSize2);
        }
        int i = audioMessageWaveformsBubbleView.A01() ? -1 : audioMessageWaveformsBubbleView.A00;
        C273418w.A0G(c273418w);
        if (C18N.A1X(C1CO.A03(), 72343488536389611L)) {
            C45761zk c45761zkA0D = AbstractC165617oR.A0D(audioMessageWaveformsBubbleView.A0F);
            Integer num4 = audioMessageWaveformsBubbleView.A07;
            num = C0RG.A01;
            audioMessageWaveformsBubbleView.A0J.setImageDrawable(c45761zkA0D.A0B(num4 == num ? EnumC34131dQ.A5U : EnumC34131dQ.A5m, EnumC45771zl.SIZE_16, i));
        } else {
            GlyphView glyphView2 = audioMessageWaveformsBubbleView.A0J;
            Integer num5 = audioMessageWaveformsBubbleView.A07;
            num = C0RG.A01;
            int i2 = C01892.fb_ic_play_filled_16;
            if (num5 == num) {
                i2 = C01892.fb_ic_pause_filled_16;
            }
            glyphView2.setImageResource(i2);
            glyphView2.A00(i);
        }
        audioMessageWaveformsBubbleView.A0G.setContentDescription(audioMessageWaveformsBubbleView.getResources().getString(audioMessageWaveformsBubbleView.A07 == num ? 2132018780 : 2132018781));
    }

    private final boolean A01() {
        if (this.A08 || this.A0A || this.A07 == C0RG.A01) {
            return false;
        }
        C273418w c273418w = this.A0E;
        C273418w.A0G(c273418w);
        if (!C18N.A1X(C1CO.A03(), 72343488536324074L)) {
            return false;
        }
        C273418w.A0G(c273418w);
        return C18N.A1X(C1CO.A03(), 72343488536389611L);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C8tJ c8tJ = this.A06;
        if (c8tJ == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent == null || motionEvent.getAction() != 2) {
            return false;
        }
        C8tG c8tG = c8tJ.A00;
        C28051Cd c28051Cd = C8tG.A0X;
        return c8tG.A0C.A01(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        this.A09 = C0BV.A01(i);
    }

    public final void setProgress(float f) {
        VoiceVisualizer voiceVisualizer = this.A0I;
        voiceVisualizer.A00 = f;
        voiceVisualizer.postInvalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioMessageWaveformsBubbleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0B = 1.0f;
        this.A0E = C273518x.A00(68502);
        this.A0F = AbstractC165607oQ.A0M();
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C273418w.A0G(this.A0E);
        A0E(C18N.A1X(C1CO.A05(fbUserSessionA08), 72343488536455148L) ? C01932._name_removed__res_0x7f1e0087 : C01932._name_removed__res_0x7f1e0086);
        this.A07 = C0RG.A0N;
        this.A0K = (FbLinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0179);
        VoiceVisualizer voiceVisualizer = (VoiceVisualizer) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0184);
        this.A0I = voiceVisualizer;
        voiceVisualizer.setContentDescription(getResources().getString(2132018804));
        this.A0J = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b017c);
        this.A0G = (FbLinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b017d);
        this.A0D = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0188);
        this.A0C = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b017e);
        this.A0H = (FbLinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b017f);
        this.A04 = (FbView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b01bd);
        voiceVisualizer.A05 = true;
        this.A0I.A04(VoiceVisualizer.A0J, this.A0B);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioMessageWaveformsBubbleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ AudioMessageWaveformsBubbleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
