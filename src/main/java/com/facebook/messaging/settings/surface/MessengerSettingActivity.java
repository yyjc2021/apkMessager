package com.facebook.messaging.settings.surface;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C18O;
import p000X.C18P;
import p000X.C36453HTn;
import p000X.C62082rd;
import p000X.ECF;

/* loaded from: classes7.dex */
public abstract class MessengerSettingActivity extends FbFragmentActivity {
    public C0M4 A00;
    public C0M4 A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = AbstractC93734aB.A0L(C18O.A0C().A03(this), 115244);
        this.A00 = AbstractC22352AkD.A0J(this, 66203);
        setContentView(C01932._name_removed__res_0x7f1e0731);
        C18P.A11(A2e(R.id._name_removed__res_0x7f0b0d6a), ECF.A0v(this.A00));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    public void A3F() {
        ((C36453HTn) this.A01.get()).A01(this);
    }

    public void A3G(C62082rd c62082rd) {
        A3H(c62082rd, false);
    }

    public void A3H(C62082rd c62082rd, boolean z) {
        Preconditions.checkNotNull(c62082rd);
        String strA0Y = AnonymousClass001.A0Y(c62082rd);
        if (BH4().A0a(strA0Y) == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0T(c62082rd, strA0Y, R.id._name_removed__res_0x7f0b08f6);
            if (z) {
                c0a7A0F.A0X(strA0Y);
            }
            c0a7A0F.A06();
        }
    }
}
