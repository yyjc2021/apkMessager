package com.facebook.messaging.integrity.supportinbox.p051ui.list;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.supportinbox.p051ui.MessengerSupportInboxBaseActivity;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.google.common.base.Preconditions;
import p000X.AbstractC08940Hq;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18O;
import p000X.C1C7;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27570Cxo;
import p000X.C36453HTn;
import p000X.C62112rg;
import p000X.C6C;
import p000X.GE3;

/* loaded from: classes6.dex */
public class MessengerSupportInboxListActivity extends MessengerSupportInboxBaseActivity {
    public C0M4 A00;
    public final GE3 A01 = (GE3) C272118f.A01(99686);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA03 = C18O.A0C().A03(this);
        this.A00 = C271918d.A00(82758);
        ((C36453HTn) C1C7.A04(fbUserSessionA03, 115244)).A01(this);
        if (bundle == null) {
            C0M4 c0m4 = this.A00;
            Preconditions.checkNotNull(c0m4);
            C62112rg.A0A(C273418w.A03(((C27570Cxo) c0m4.get()).A00), C18M.A00(1880));
            String stringExtra = getIntent().getStringExtra(UserFlowLoggerImpl.SOURCE_ANNOTATION);
            GE3 ge3 = this.A01;
            if (stringExtra == null) {
                stringExtra = "";
            }
            ge3.A02(948444588, stringExtra);
        }
        A3F(new C6C());
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        GE3 ge3 = this.A01;
        A2g();
        ge3.A00();
        super.onBackPressed();
    }
}
