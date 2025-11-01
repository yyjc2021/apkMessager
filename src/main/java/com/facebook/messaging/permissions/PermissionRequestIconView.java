package com.facebook.messaging.permissions;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class PermissionRequestIconView extends CustomFrameLayout {
    public GlyphView A00;
    public BetterTextView A01;
    public BetterTextView A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionRequestIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(context, attributeSet);
    }

    private final void A00(Context context, AttributeSet attributeSet) {
        GlyphView glyphView;
        BetterTextView betterTextView;
        A0T(C01932._name_removed__res_0x7f1e0631);
        this.A00 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1109);
        this.A02 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b110b);
        BetterTextView betterTextViewA0P = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1107);
        this.A01 = betterTextViewA0P;
        if (betterTextViewA0P == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC36435HSq.A1S(betterTextViewA0P);
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A1t);
        A0U(typedArrayA0H.getResourceId(0, -1));
        String strA01 = AbstractC79683n4.A01(AbstractC93734aB.A0B(this), typedArrayA0H, 2);
        if (strA01 == null) {
            strA01 = "";
        }
        BetterTextView betterTextView2 = this.A02;
        if (betterTextView2 != null) {
            betterTextView2.setText(strA01);
        }
        int color = typedArrayA0H.getColor(3, Integer.MIN_VALUE);
        if (color != Integer.MIN_VALUE && (betterTextView = this.A02) != null) {
            betterTextView.setTextColor(color);
        }
        int color2 = typedArrayA0H.getColor(1, Integer.MIN_VALUE);
        if (color2 != Integer.MIN_VALUE && (glyphView = this.A00) != null) {
            glyphView.A00(color2);
        }
        typedArrayA0H.recycle();
    }

    public final void A0U(int i) {
        int i2;
        GlyphView glyphView = this.A00;
        if (i != -1) {
            if (glyphView != null) {
                glyphView.setImageDrawable(getResources().getDrawable(i));
            }
            glyphView = this.A00;
            if (glyphView == null) {
                return;
            } else {
                i2 = 0;
            }
        } else if (glyphView == null) {
            return;
        } else {
            i2 = 8;
        }
        glyphView.setVisibility(i2);
    }

    public final void setTextColor(int i) {
        BetterTextView betterTextView = this.A02;
        if (betterTextView != null) {
            betterTextView.setTextColor(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionRequestIconView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionRequestIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00(context, attributeSet);
    }
}
