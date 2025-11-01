package com.facebook.messaging.integrity.supportinbox.p051ui.detail;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.integrity.supportinbox.p051ui.MessengerSupportInboxBaseActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22361AkM;
import p000X.C18N;
import p000X.C1C7;
import p000X.C272118f;
import p000X.C36453HTn;
import p000X.ECE;
import p000X.F4D;
import p000X.GE3;

/* loaded from: classes6.dex */
public final class MessengerSupportInboxItemDetailActivity extends MessengerSupportInboxBaseActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        ((C36453HTn) C1C7.A04(AbstractC22361AkM.A0B(this), 115244)).A01(this);
        String stringExtra = getIntent().getStringExtra("item_id");
        Intent intent = getIntent();
        String strA00 = ECE.A00(83);
        String stringExtra2 = intent.getStringExtra(strA00);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("item_id", stringExtra);
        bundleA0G.putString(strA00, stringExtra2);
        F4D f4d = new F4D();
        f4d.setArguments(bundleA0G);
        A3F(f4d);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        ((GE3) C272118f.A01(99686)).A03("report_detail_closed");
        super.onBackPressed();
    }
}
