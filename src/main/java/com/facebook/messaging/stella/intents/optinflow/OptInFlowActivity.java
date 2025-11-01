package com.facebook.messaging.stella.intents.optinflow;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC10190Oq;
import p000X.AbstractC22361AkM;
import p000X.AbstractC52687Prf;
import p000X.AbstractC55342df;
import p000X.AbstractC76803hP;
import p000X.C061604x;
import p000X.C061704y;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.FQH;
import p000X.GG1;
import p000X.Qlu;

/* loaded from: classes7.dex */
public final class OptInFlowActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final C273418w A01;
    public final C061704y A02;

    public OptInFlowActivity() {
        C061604x c061604x = new C061604x();
        c061604x.A05("com.facebook.orca.fbpermission.MANAGE_CONTACTS");
        c061604x.A04("MANAGE_CONTACTS");
        this.A02 = c061604x.A00();
        this.A01 = C273318u.A00(100747);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        AbstractC10190Oq.A00(this, "com.facebook.messaging.stella.intents.optinflow.OptInFlowActivity");
        AbstractC55342df.A00(this, 1);
        try {
            C273418w.A0G(this.A01);
            C061704y c061704y = this.A02;
            C24750yX.A0B(c061704y);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            GG1.A00(this, getIntent(), fbUserSession, c061704y);
            setContentView(C01932._name_removed__res_0x7f1e0048);
            Fragment fragmentA0X = BH4().A0X(R.id._name_removed__res_0x7f0b0f4a);
            C24750yX.A0K(fragmentA0X, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
            AbstractC52687Prf abstractC52687Prf = (AbstractC52687Prf) ((NavHostFragment) fragmentA0X).A03.getValue();
            abstractC52687Prf.A04.A0D(null, ((Qlu) abstractC52687Prf.A05.getValue()).A04(R.navigation.nav_graph));
        } catch (FQH e) {
            setResult(e.errorResult.code, AbstractC76803hP.A03());
            finish();
        }
    }
}
