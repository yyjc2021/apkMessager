package com.facebook.messaging.search.singlepickerview;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SearchView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.CustomLinearLayout;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC93734aB;
import p000X.C0DE;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.ECG;
import p000X.ViewOnClickListenerC34509Gah;

/* loaded from: classes7.dex */
public final class SinglePickerSearchView extends CustomLinearLayout {
    public static final LinearLayout.LayoutParams A03 = new LinearLayout.LayoutParams(0, 0);
    public View.OnClickListener A00;
    public SearchView A01;
    public GlyphView A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePickerSearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00();
    }

    private final void A00() {
        Context contextA0B = AbstractC93734aB.A0B(this);
        LayoutInflater.from(C0DE.A06(contextA0B, R.attr._name_removed__res_0x7f04001a, C01942._name_removed__res_0x7f1f04dc)).inflate(C01932._name_removed__res_0x7f1e0734, this);
        this.A01 = (SearchView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b13e4);
        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(this, 4);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(AbstractC22354AkF.A0U(contextA0B));
        GlyphView glyphView = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b13c5);
        this.A02 = glyphView;
        if (glyphView != null) {
            glyphView.A00(migColorSchemeA0o.B2r());
            GlyphView glyphView2 = this.A02;
            if (glyphView2 != null) {
                glyphView2.setOnClickListener(viewOnClickListenerC34509GahA00);
                ECG.A08(this, R.id._name_removed__res_0x7f0b13e2).setTextSize(2, 16.0f);
                AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b13dc).setLayoutParams(A03);
                setGravity(16);
                setElevation(getResources().getDimension(2132344832));
                return;
            }
        }
        C24750yX.A0O("backButton");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        SearchView searchView = this.A01;
        if (searchView != null) {
            searchView.clearFocus();
        } else {
            C24750yX.A0O("searchView");
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePickerSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePickerSearchView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }
}
