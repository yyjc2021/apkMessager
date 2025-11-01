package com.facebook.payments.p2m.orderstatustracker;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.stringformat.StringFormatUtil;
import p000X.AbstractC10200Or;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C122035or;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27470Cve;

/* loaded from: classes6.dex */
public final class OrderStatusTrackerActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public String A01;
    public final C273418w A02 = C273518x.A00(98402);
    public final C273418w A03 = C273318u.A00(82419);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Uri uriA0A;
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("product_id");
        String stringExtra2 = intent.getStringExtra("thread_id");
        boolean booleanExtra = intent.getBooleanExtra("is_group_thread", false);
        if (stringExtra == null || stringExtra.length() == 0 || stringExtra2 == null || stringExtra2.length() == 0) {
            return;
        }
        this.A01 = stringExtra;
        C122035or c122035or = (C122035or) C273418w.A0D(this.A02);
        if (booleanExtra) {
            uriA0A = AbstractC93734aB.A0H(StringFormatUtil.formatStrLocaleSafe(AbstractC93724aA.A00(342), Long.toString(Long.parseLong(stringExtra2))));
        } else {
            uriA0A = c122035or.A0A(stringExtra2);
        }
        C24750yX.A0F(uriA0A);
        Intent data = AnonymousClass001.A08("android.intent.action.VIEW").setData(uriA0A);
        C24750yX.A0C(data);
        AbstractC10200Or.A09(getApplicationContext(), data);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-1790401194);
        super.onStop();
        if (this.A01 != null) {
            C27470Cve c27470Cve = (C27470Cve) C273418w.A0D(this.A03);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c27470Cve.A00(getApplicationContext(), fbUserSession, this.A01);
        }
        C0DX.A07(-959181696, iA00);
    }
}
