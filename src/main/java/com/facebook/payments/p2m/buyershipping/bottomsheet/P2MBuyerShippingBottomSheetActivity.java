package com.facebook.payments.p2m.buyershipping.bottomsheet;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.nux.P2mBottomSheetFragment;
import p000X.AbstractC22361AkM;
import p000X.AbstractC55342df;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24296BdV;
import p000X.C24750yX;
import p000X.K07;
import p000X.KF1;
import p000X.ViewOnClickListenerC42238Jzv;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class P2MBuyerShippingBottomSheetActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        AbstractC55342df.A00(this, 1);
        String stringExtra = getIntent().getStringExtra("entrypoint_param_key");
        String stringExtra2 = getIntent().getStringExtra("invoice_id_param_key");
        if (stringExtra2 == null || stringExtra2.length() == 0 || !"attach_receipt_success".equals(stringExtra)) {
            finish();
            return;
        }
        P2mBottomSheetFragment p2mBottomSheetFragment = new P2mBottomSheetFragment();
        MigColorScheme migColorSchemeA0Y = this.A01;
        if (migColorSchemeA0Y == null) {
            migColorSchemeA0Y = AbstractC93754aD.A0Y(this);
            this.A01 = migColorSchemeA0Y;
        }
        C24750yX.A0F(migColorSchemeA0Y);
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ViewOnClickListenerC42238Jzv viewOnClickListenerC42238Jzv = new ViewOnClickListenerC42238Jzv(p2mBottomSheetFragment, this, stringExtra2, 2);
        K07 k07 = new K07(p2mBottomSheetFragment, 28);
        C24750yX.A0G(migColorSchemeA0Y, 1);
        C24296BdV c24296BdV = new C24296BdV();
        c24296BdV.A02 = migColorSchemeA0Y;
        c24296BdV.A00 = viewOnClickListenerC42238Jzv;
        c24296BdV.A01 = k07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        p2mBottomSheetFragment.A00 = c24296BdV;
        p2mBottomSheetFragment.A01 = new KF1(this);
        p2mBottomSheetFragment.A02 = false;
        p2mBottomSheetFragment.A0x(BH4(), "P2mBottomSheetFragment");
    }
}
