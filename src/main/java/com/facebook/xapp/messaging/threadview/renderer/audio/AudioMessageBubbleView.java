package com.facebook.xapp.messaging.threadview.renderer.audio;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import p000X.AbstractC07540Bh;
import p000X.C09670Ly;
import p000X.C0RG;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C64X;

/* loaded from: classes5.dex */
public final class AudioMessageBubbleView extends CustomLinearLayout {
    public int A00;
    public Integer A01;
    public BitmapDrawable A02;
    public final ImageView A03;
    public final TextView A04;
    public final GlyphView A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioMessageBubbleView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        A0E(C01932._name_removed__res_0x7f1e0083);
        setImportantForAccessibility(4);
        this.A01 = C0RG.A0C;
        this.A05 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b017c);
        this.A04 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0188);
        ImageView imageView = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0186);
        this.A03 = imageView;
        Drawable drawable = context.getDrawable(C01892.audio_progress_line);
        C24750yX.A0K(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        this.A02 = bitmapDrawable;
        imageView.setImageDrawable(bitmapDrawable);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
        setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        GlyphView glyphView = this.A05;
        glyphView.setImageResource(this.A01 == C0RG.A01 ? C01892.fb_ic_pause_circle_filled_16 : C01892.fb_ic_play_circle_filled_16);
        glyphView.A00(this.A00);
    }

    public final void A0F(int i) {
        this.A00 = i;
        this.A04.setBackground(new C64X(getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a), i));
        this.A05.A00(i);
        this.A02.setColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public final void A0G(long j) {
        int iA01 = C09670Ly.A01(j / 1000.0f);
        this.A04.setText(StringFormatUtil.formatStrLocaleSafe("%d:%02d", Integer.valueOf(iA01 / 60), Integer.valueOf(iA01 % 60)));
    }

    public final void A0H(Integer num) {
        this.A01 = num;
        GlyphView glyphView = this.A05;
        Integer num2 = C0RG.A01;
        int i = C01892.fb_ic_play_circle_filled_16;
        if (num == num2) {
            i = C01892.fb_ic_pause_circle_filled_16;
        }
        glyphView.setImageResource(i);
        glyphView.A00(this.A00);
        int i2 = C0RG.A0N == this.A01 ? 4 : 0;
        this.A04.setVisibility(i2);
        glyphView.setVisibility(i2);
        this.A03.setVisibility(i2);
    }
}
