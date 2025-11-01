package com.facebook.rtc.activities;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C37893Hzj;
import p000X.C41804Jnv;
import p000X.DialogInterfaceOnClickListenerC48749NQv;
import p000X.DialogInterfaceOnDismissListenerC48751NQx;

/* loaded from: classes9.dex */
public final class HeadlessDialogActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.A30(intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Intent intent = getIntent();
        if (AnonymousClass001.A1W("com.facebook.rtc.activities.intent.action.ACTION_DIALOG", intent)) {
            C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(this);
            String stringExtra = intent.getStringExtra("TITLE");
            if (stringExtra == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c37893HzjA0T.A0B(stringExtra);
            String stringExtra2 = intent.getStringExtra("MESSAGE");
            if (stringExtra2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c37893HzjA0T.A0A(stringExtra2);
            c37893HzjA0T.A08(DialogInterfaceOnClickListenerC48749NQv.A01(this, 67), getString(2132021612));
            ((C41804Jnv) c37893HzjA0T).A01.A06 = new DialogInterfaceOnDismissListenerC48751NQx(this, 3);
            AbstractC44810L6p.A1E(c37893HzjA0T);
        }
    }
}
