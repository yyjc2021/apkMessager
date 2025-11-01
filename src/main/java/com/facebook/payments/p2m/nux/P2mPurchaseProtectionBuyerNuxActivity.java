package com.facebook.payments.p2m.nux;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.payments.p2m.nux.model.P2mNuxModel;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165617oR;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C27039Cnq;
import p000X.C273418w;
import p000X.C2N6;
import p000X.DFH;
import p000X.DS3;

/* loaded from: classes6.dex */
public final class P2mPurchaseProtectionBuyerNuxActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final C27039Cnq A01 = new C27039Cnq(this);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        C273418w c273418wA0T = AbstractC22354AkF.A0T();
        String stringExtra = getIntent().getStringExtra("seller_name");
        String stringExtra2 = getIntent().getStringExtra("num_onboarded_sellers");
        if (stringExtra == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (stringExtra2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListM410of = ImmutableList.m410of();
        String string = getString(2132031231);
        C2N6.A07(string, "nuxTitle");
        String strA0s = AbstractC165617oR.A0s(this, stringExtra, stringExtra2, 2132031230);
        C2N6.A07(strA0s, "nuxSubtitle");
        String string2 = getString(2132024630);
        C2N6.A07(string2, "primaryCtaTitle");
        String string3 = getString(2132029486);
        C2N6.A07(string3, "secondaryCtaTitle");
        P2mNuxModel p2mNuxModel = new P2mNuxModel(immutableListM410of, strA0s, string, string2, string3, C01892.messaging_commerce_illustrations_messenger_shield);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("nux_data", p2mNuxModel);
        P2mNuxFragment p2mNuxFragment = new P2mNuxFragment();
        p2mNuxFragment.setArguments(bundleA0G);
        p2mNuxFragment.A02 = new DS3(c273418wA0T, this, 42);
        p2mNuxFragment.A00 = DFH.A01(this, 169);
        p2mNuxFragment.A03 = this.A01;
        p2mNuxFragment.A0x(BH4(), "P2mNuxFragment");
    }
}
