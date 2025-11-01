package com.facebook.payments.p093ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterButton;

/* loaded from: classes9.dex */
public class HubFormButtonView extends ConstraintLayout {
    public BetterButton A00;

    public HubFormButtonView(Context context) {
        super(context);
        A00(context);
    }

    private void A00(Context context) {
        View.inflate(context, C01932._name_removed__res_0x7f1e028d, this);
        this.A00 = (BetterButton) findViewById(R.id._name_removed__res_0x7f0b177d);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.A00.setOnClickListener(onClickListener);
    }

    public HubFormButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    public HubFormButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
