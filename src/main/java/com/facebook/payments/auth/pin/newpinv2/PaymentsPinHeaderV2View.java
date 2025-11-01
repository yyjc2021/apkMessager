package com.facebook.payments.auth.pin.newpinv2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import p000X.AbstractC10760Rg;
import p000X.AbstractC33466Fq5;
import p000X.AbstractC44813L6s;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C18N;
import p000X.InterfaceC44354KvH;

/* loaded from: classes9.dex */
public class PaymentsPinHeaderV2View extends FbFrameLayout {
    public FbTextView A00;
    public TextWithEntitiesView A01;
    public final C0M4 A02;

    public PaymentsPinHeaderV2View(Context context) {
        super(context);
        this.A02 = AbstractC93744aC.A0G();
        A00(context);
    }

    private void A00(Context context) {
        View.inflate(context, C01932._name_removed__res_0x7f1e0621, this);
        this.A00 = AbstractC44813L6s.A0P(this, R.id._name_removed__res_0x7f0b1707);
        this.A01 = (TextWithEntitiesView) requireViewById(R.id._name_removed__res_0x7f0b15d0);
    }

    public void A01(InterfaceC44354KvH interfaceC44354KvH, String str, String str2, String str3) {
        try {
            this.A01.A03(AbstractC33466Fq5.A00(str, str2, str3), interfaceC44354KvH);
        } catch (Exception e) {
            C18N.A0I(this.A02).DBR("PaymentsPinHeaderV2View", AbstractC10760Rg.A1C("Unable to set pin screen subtitle: ", e));
        }
    }

    public PaymentsPinHeaderV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A02 = AbstractC93744aC.A0G();
        A00(context);
    }

    public PaymentsPinHeaderV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A02 = AbstractC93744aC.A0G();
        A00(context);
    }
}
