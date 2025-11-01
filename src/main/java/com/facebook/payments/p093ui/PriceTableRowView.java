package com.facebook.payments.p093ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C46873MTx;
import p000X.C48719NNc;
import p000X.C49846O0y;
import p000X.ECG;
import p000X.HTL;
import p000X.OU9;

/* loaded from: classes9.dex */
public class PriceTableRowView extends CustomLinearLayout {
    public ImageView A00;
    public C0M4 A01;
    public BetterTextView A02;
    public TextWithEntitiesView A03;

    public PriceTableRowView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        this.A01 = AbstractC44814L6t.A0H();
        A0E(C01932._name_removed__res_0x7f1e0672);
        this.A03 = (TextWithEntitiesView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0c45);
        this.A00 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b044c);
        this.A02 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b181a);
        TextWithEntitiesView textWithEntitiesView = this.A03;
        HTL htl = (HTL) ECG.A0t(this.A01);
        Context context = getContext();
        textWithEntitiesView.setTextColor(htl.A1C(context).A09());
        this.A02.setTextColor(AbstractC44815L6u.A0O(context, this.A01).A09());
    }

    public void A0F(OU9 ou9, C46873MTx c46873MTx) {
        String str = c46873MTx.A01;
        if (str != null) {
            this.A03.setText(str);
        } else {
            this.A03.A03(c46873MTx.A00, new C49846O0y(ou9, this, 3));
        }
        this.A02.setText(c46873MTx.A02);
        this.A00.setVisibility(8);
        if (c46873MTx.A03) {
            BetterTextView betterTextView = this.A02;
            Context context = getContext();
            betterTextView.setTextAppearance(context, C01942._name_removed__res_0x7f1f02b5);
            this.A03.setTextAppearance(context, C01942._name_removed__res_0x7f1f02b5);
            C48719NNc.A02(this.A02, AbstractC44815L6u.A0O(context, this.A01));
            C48719NNc.A02(this.A03, AbstractC44815L6u.A0O(context, this.A01));
        }
    }

    public PriceTableRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public PriceTableRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
