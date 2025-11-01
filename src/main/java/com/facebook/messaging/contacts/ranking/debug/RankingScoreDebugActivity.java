package com.facebook.messaging.contacts.ranking.debug;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.io.Serializable;
import p000X.AbstractC22357AkI;
import p000X.C0A7;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C33740Fup;
import p000X.C36453HTn;
import p000X.EVf;
import p000X.EVg;

/* loaded from: classes7.dex */
public class RankingScoreDebugActivity extends FbFragmentActivity {
    public final C33740Fup A00 = new C33740Fup(this);

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof EVg) {
            ((EVg) fragment).A05 = this.A00;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Fragment eVf;
        Bundle bundleA0G;
        super.A31(bundle);
        ((C36453HTn) C1C7.A04(C18O.A0C().A03(this), 115244)).A01(this);
        setContentView(C01932._name_removed__res_0x7f1e06ac);
        if (BH4().A0a("RANKING_SCORE_DEBUG_FRAGMENT_TAG") == null) {
            String stringExtra = getIntent().getStringExtra("extra_start_fragment");
            if (EVg.__redex_internal_original_name.equals(stringExtra)) {
                Serializable serializableExtra = getIntent().getSerializableExtra("extra_score_type");
                eVf = new EVg();
                bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("param_score_type", serializableExtra);
            } else {
                if (!EVf.__redex_internal_original_name.equals(stringExtra)) {
                    return;
                }
                Serializable serializableExtra2 = getIntent().getSerializableExtra("extra_score_type");
                String stringExtra2 = getIntent().getStringExtra("extra_fbid");
                String stringExtra3 = getIntent().getStringExtra("extra_username");
                eVf = new EVf();
                bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("param_score_type", serializableExtra2);
                bundleA0G.putString("param_fbid", stringExtra2);
                bundleA0G.putString("param_username", stringExtra3);
            }
            eVf.setArguments(bundleA0G);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0T(eVf, "RANKING_SCORE_DEBUG_FRAGMENT_TAG", R.id._name_removed__res_0x7f0b0917);
            c0a7A0F.A06();
        }
    }
}
