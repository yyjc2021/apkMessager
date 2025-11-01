package com.facebook.messaging.users.username;

import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC26481CeG;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C25716C6n;
import p000X.C27020CnW;
import p000X.C48396N2n;

/* loaded from: classes6.dex */
public final class EditUsernameActivity extends MessengerSettingActivity {
    public C48396N2n A00;
    public C25716C6n A01;

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Integer num;
        super.A31(bundle);
        A3F();
        String stringExtra = getIntent().getStringExtra("entrypoint");
        Integer[] numArrA1b = AbstractC22354AkF.A1b();
        int length = numArrA1b.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                num = C0RG.A0C;
                break;
            }
            num = numArrA1b[i];
            if (C24750yX.areEqual(AbstractC26481CeG.A00(num), stringExtra)) {
                break;
            } else {
                i++;
            }
        }
        Bundle bundleA0C = AbstractC22356AkH.A0C(num, 0);
        bundleA0C.putString("entrypoint", AbstractC26481CeG.A00(num));
        C25716C6n c25716C6n = new C25716C6n();
        c25716C6n.setArguments(bundleA0C);
        this.A01 = c25716C6n;
        c25716C6n.A08 = new C27020CnW(this);
        A3G(c25716C6n);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A00 = (C48396N2n) AbstractC272018e.A05(163909);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C48396N2n c48396N2n = this.A00;
        if (c48396N2n != null && this.A01 != null) {
            A2g();
            C25716C6n c25716C6n = this.A01;
            if (c25716C6n == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c48396N2n.A02(c25716C6n.A00);
        }
        super.onBackPressed();
    }
}
