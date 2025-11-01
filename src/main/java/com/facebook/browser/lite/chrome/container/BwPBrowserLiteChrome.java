package com.facebook.browser.lite.chrome.container;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.browser.lite.chrome.widgets.progressbar.BondiProgressBar;
import com.facebook.fbui.widget.glyph.GlyphButton;
import p000X.C24750yX;
import p000X.InterfaceC50561OYr;

/* loaded from: classes9.dex */
public final class BwPBrowserLiteChrome extends LinearLayout {
    public ImageView A00;
    public ImageView A01;
    public TextView A02;
    public TextView A03;
    public BondiProgressBar A04;
    public InterfaceC50561OYr A05;
    public GlyphButton A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BwPBrowserLiteChrome(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    public final void setProgress(int i) {
        BondiProgressBar bondiProgressBar = this.A04;
        if (bondiProgressBar != null) {
            bondiProgressBar.A00(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BwPBrowserLiteChrome(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BwPBrowserLiteChrome(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
    }
}
