package com.facebook.zero.p121ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.ECF;
import p000X.HTS;
import p000X.ViewOnClickListenerC34509Gah;

/* loaded from: classes7.dex */
public class CarrierBottomBanner extends HTS {
    public Context A00;
    public final Button A01;
    public final TextView A02;
    public final TextView A03;

    public CarrierBottomBanner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = FbInjector.A00();
        setContentView(C01932._name_removed__res_0x7f1e0102);
        this.A03 = ECF.A0D(this, R.id._name_removed__res_0x7f0b040c);
        this.A02 = ECF.A0D(this, R.id._name_removed__res_0x7f0b040b);
        Button button = (Button) requireViewById(R.id._name_removed__res_0x7f0b040a);
        this.A01 = button;
        ViewOnClickListenerC34509Gah.A02(button, this, 63);
    }

    public CarrierBottomBanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CarrierBottomBanner(Context context) {
        this(context, null);
    }
}
