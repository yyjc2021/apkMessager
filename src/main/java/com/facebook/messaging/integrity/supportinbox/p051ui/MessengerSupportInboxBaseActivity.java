package com.facebook.messaging.integrity.supportinbox.p051ui;

import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22357AkI;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C62082rd;

/* loaded from: classes6.dex */
public abstract class MessengerSupportInboxBaseActivity extends FbFragmentActivity {
    public void A3F(C62082rd c62082rd) {
        setContentView(C01932._name_removed__res_0x7f1e04f3);
        String strA0Y = AnonymousClass001.A0Y(c62082rd);
        if (BH4().A0a(strA0Y) == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0T(c62082rd, strA0Y, R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
        }
    }
}
