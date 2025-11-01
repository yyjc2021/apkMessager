package com.facebook.payments.transactionhub.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes8.dex */
public class HubBrandingPromiseInfoSectionView extends ConstraintLayout {
    public HubBrandingPromiseInfoSectionRowView A00;
    public HubBrandingPromiseInfoSectionRowView A01;
    public HubBrandingPromiseInfoSectionRowView A02;

    public HubBrandingPromiseInfoSectionView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) throws Resources.NotFoundException {
        View.inflate(context, C01932._name_removed__res_0x7f1e028a, this);
        this.A00 = (HubBrandingPromiseInfoSectionRowView) requireViewById(R.id._name_removed__res_0x7f0b1357);
        this.A01 = (HubBrandingPromiseInfoSectionRowView) requireViewById(R.id._name_removed__res_0x7f0b1358);
        this.A02 = (HubBrandingPromiseInfoSectionRowView) requireViewById(R.id._name_removed__res_0x7f0b1359);
        HubBrandingPromiseInfoSectionRowView hubBrandingPromiseInfoSectionRowView = this.A00;
        Context context2 = getContext();
        hubBrandingPromiseInfoSectionRowView.A00.setText(context2.getResources().getString(2132019392));
        HubBrandingPromiseInfoSectionRowView hubBrandingPromiseInfoSectionRowView2 = this.A01;
        hubBrandingPromiseInfoSectionRowView2.A00.setText(context2.getResources().getString(2132019393));
        HubBrandingPromiseInfoSectionRowView hubBrandingPromiseInfoSectionRowView3 = this.A02;
        hubBrandingPromiseInfoSectionRowView3.A00.setText(context2.getResources().getString(2132019394));
    }

    public HubBrandingPromiseInfoSectionView(Context context) throws Resources.NotFoundException {
        super(context);
        A00(context);
    }

    public HubBrandingPromiseInfoSectionView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        A00(context);
    }
}
