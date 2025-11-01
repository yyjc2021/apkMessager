package com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.io.Serializable;
import p000X.AbstractC22357AkI;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C18N;
import p000X.C24750yX;
import p000X.ECF;
import p000X.EVd;

/* loaded from: classes7.dex */
public final class BlockPeopleActivityV2 extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C0A7 c0a7A0F;
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e00a5);
        Serializable serializableExtra = getIntent().getSerializableExtra("block_people_type");
        C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.messaging.wellbeing.selfremediation.globalblock.commons.BlockPeopleType");
        C0X0 c0x0BH4 = BH4();
        if (bundle == null) {
            c0a7A0F = ECF.A0F(c0x0BH4);
            EVd eVd = new EVd();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("block_people_type", serializableExtra);
            eVd.setArguments(bundleA0G);
            c0a7A0F.A0S(eVd, "BLOCK_PEOPLE_FRAGMENT", R.id._name_removed__res_0x7f0b0581);
        } else {
            Fragment fragmentA0a = c0x0BH4.A0a("BLOCK_PEOPLE_FRAGMENT");
            c0a7A0F = AbstractC22357AkI.A0F(this);
            if (fragmentA0a == null) {
                fragmentA0a = new EVd();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putSerializable("block_people_type", serializableExtra);
                fragmentA0a.setArguments(bundleA0G2);
            }
            c0a7A0F.A0P(fragmentA0a, R.id._name_removed__res_0x7f0b0581);
        }
        c0a7A0F.A07();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }
}
