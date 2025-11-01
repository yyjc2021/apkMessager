package com.facebook.messaging.avatar.avatardetail.activity;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.B51;
import p000X.C0A7;
import p000X.C0RU;
import p000X.C0XM;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C4AH;
import p000X.C5TS;

/* loaded from: classes6.dex */
public final class AvatarDetailActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final C273418w A01 = C273318u.A00(82836);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        C273418w.A0G(this.A01);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (!C5TS.A00(fbUserSession)) {
            finish();
            return;
        }
        Parcelable parcelableExtra = getIntent().getParcelableExtra("avatar_detail_thread_key");
        Parcelable parcelable = parcelableExtra instanceof ThreadKey ? parcelableExtra : null;
        Parcelable parcelableExtra2 = getIntent().getParcelableExtra("avatar_detail_user_key");
        C24750yX.A0K(parcelableExtra2, "null cannot be cast to non-null type com.facebook.user.model.UserKey");
        setContentView(C01932._name_removed__res_0x7f1e0097);
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        C24750yX.A0G(parcelableExtra2, 1);
        B51 b51 = new B51();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("avatar_detail_thread_key", parcelable);
        bundleA0G.putParcelable("avatar_detail_user_key", parcelableExtra2);
        b51.setArguments(bundleA0G);
        c0a7A0F.A0O(b51, R.id._name_removed__res_0x7f0b08f7);
        c0a7A0F.A08();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        List listA11 = AbstractC22353AkE.A11(BH4());
        C24750yX.A0C(listA11);
        Iterator it = C0XM.A0C(C4AH.class, listA11).iterator();
        while (it.hasNext()) {
            if (((C4AH) it.next()).Bqr()) {
                return;
            }
        }
        super.onBackPressed();
    }
}
