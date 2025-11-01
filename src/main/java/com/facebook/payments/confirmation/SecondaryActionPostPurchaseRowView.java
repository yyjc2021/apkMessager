package com.facebook.payments.confirmation;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC93764aE;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18N;
import p000X.C47959MrA;
import p000X.L6L;
import p000X.M2J;

/* loaded from: classes8.dex */
public class SecondaryActionPostPurchaseRowView extends M2J implements View.OnClickListener {
    public GlyphView A00;
    public GlyphView A01;
    public L6L A02;
    public BetterTextView A03;

    public SecondaryActionPostPurchaseRowView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() throws Resources.NotFoundException {
        A0E(C01932._name_removed__res_0x7f1e06fb);
        setOrientation(0);
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
        setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        this.A00 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a00);
        this.A03 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0075);
        this.A01 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0448);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1323312982);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("extra_user_action", this.A02.Afs());
        ((M2J) this).A00.A05(new C47959MrA(bundleA0G, C0RG.A0j));
        C0DX.A0B(968447588, iA05);
    }

    public SecondaryActionPostPurchaseRowView(Context context) throws Resources.NotFoundException {
        super(context);
        A00();
    }

    public SecondaryActionPostPurchaseRowView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        A00();
    }
}
