package com.facebook.browser.lite.extensions.moreinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.C24750yX;
import p000X.C41601rw;
import p000X.EnumC41571rt;

/* loaded from: classes9.dex */
public final class MoreInfoContactRow extends LinearLayout {
    public View A00;
    public GlyphButton A01;
    public FbTextView A02;
    public FbTextView A03;

    public MoreInfoContactRow(Context context) {
        this(context, null);
    }

    public static final void A00(MoreInfoContactRow moreInfoContactRow) {
        FbTextView fbTextView = moreInfoContactRow.A02;
        CharSequence text = null;
        if (fbTextView != null && fbTextView.getVisibility() == 0 && fbTextView.getText() != null) {
            text = fbTextView.getText();
        }
        String strValueOf = String.valueOf(text);
        String string = "";
        if (strValueOf == null) {
            strValueOf = "";
        }
        FbTextView fbTextView2 = moreInfoContactRow.A03;
        C24750yX.A0F(fbTextView2);
        if (fbTextView2.getVisibility() == 0 && fbTextView2.getText() != null) {
            string = fbTextView2.getText().toString();
        }
        View view = moreInfoContactRow.A00;
        C24750yX.A0F(view);
        view.setContentDescription(AbstractC10760Rg.A0k(strValueOf, ". ", string));
    }

    public final void A01(String str) {
        boolean zA09 = AbstractC29281Ij.A09(str);
        FbTextView fbTextView = this.A03;
        if (zA09) {
            C24750yX.A0F(fbTextView);
            fbTextView.setVisibility(8);
        } else {
            C24750yX.A0F(fbTextView);
            fbTextView.setVisibility(0);
            fbTextView.setText(str);
        }
        A00(this);
    }

    public MoreInfoContactRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Context context2 = getContext();
        View.inflate(context2, C01932._name_removed__res_0x7f1e0461, this);
        this.A02 = AbstractC44813L6s.A0P(this, R.id._name_removed__res_0x7f0b029e);
        this.A03 = AbstractC44813L6s.A0P(this, R.id._name_removed__res_0x7f0b029f);
        this.A00 = requireViewById(R.id._name_removed__res_0x7f0b029c);
        this.A01 = (GlyphButton) requireViewById(R.id._name_removed__res_0x7f0b029d);
        FbTextView fbTextView = this.A02;
        C24750yX.A0F(fbTextView);
        C24750yX.A0C(context2);
        fbTextView.setTextColor(new C41601rw(context2, null).A00(EnumC41571rt.A0B));
        FbTextView fbTextView2 = this.A03;
        C24750yX.A0F(fbTextView2);
        AbstractC44812L6r.A1L(fbTextView2, new C41601rw(context2, null));
        GlyphButton glyphButton = this.A01;
        C24750yX.A0F(glyphButton);
        glyphButton.A02(new C41601rw(context2, null).A00(EnumC41571rt.A1x));
    }

    public /* synthetic */ MoreInfoContactRow(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
