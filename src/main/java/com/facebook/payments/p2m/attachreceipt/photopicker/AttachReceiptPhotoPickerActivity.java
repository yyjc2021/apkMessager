package com.facebook.payments.p2m.attachreceipt.photopicker;

import android.os.Bundle;
import android.view.View;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93754aD;
import p000X.C0A7;
import p000X.C18P;
import p000X.C36453HTn;
import p000X.C37760Hx0;
import p000X.C37772HxC;
import p000X.InterfaceC44115KrL;
import p000X.InterfaceC44116KrM;

/* loaded from: classes8.dex */
public final class AttachReceiptPhotoPickerActivity extends FbFragmentActivity implements InterfaceC44115KrL, InterfaceC44116KrM {
    public String A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e007d);
        ((C36453HTn) AbstractC29061Hl.A06(AbstractC22361AkM.A0B(this), 115244)).A01(this);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0d2a);
        if (viewFindViewById != null) {
            C18P.A11(viewFindViewById, AbstractC93754aD.A0Y(this));
        }
        C37760Hx0 c37760Hx0 = new C37760Hx0();
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0T(c37760Hx0, "photo_picker_title_fragment", R.id._name_removed__res_0x7f0b1134);
        c0a7A0F.A06();
        C37772HxC c37772HxC = new C37772HxC();
        C0A7 c0a7A0F2 = AbstractC22357AkI.A0F(this);
        c0a7A0F2.A0T(c37772HxC, "photo_picker_body_fragment", R.id._name_removed__res_0x7f0b112e);
        c0a7A0F2.A06();
    }
}
