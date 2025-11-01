package com.facebook.rtc.activities.upgradepolicy.msgr;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import java.io.Serializable;
import p000X.AbstractC27810D5l;
import p000X.C09Z;
import p000X.C0DX;
import p000X.C18N;
import p000X.C23073Awe;
import p000X.C273418w;
import p000X.C273518x;
import p000X.D8S;
import p000X.EnumC22700Aq0;
import p000X.InterfaceC30133E9t;

/* loaded from: classes6.dex */
public final class MsgrRUPBlockActivity extends FbFragmentActivity {
    public final C273418w A00 = C273518x.A00(81928);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        D8S d8s = (D8S) C273418w.A0D(this.A00);
        InterfaceC30133E9t interfaceC30133E9t = d8s.A00;
        if (interfaceC30133E9t != null) {
            interfaceC30133E9t.onDismiss();
        }
        d8s.A00 = null;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Serializable serializableExtra;
        super.A31(bundle);
        Intent intent = getIntent();
        if (Build.VERSION.SDK_INT >= 34) {
            serializableExtra = AbstractC27810D5l.A00(intent);
        } else {
            serializableExtra = intent.getSerializableExtra("BlockTypeExtraKey");
            if (!EnumC22700Aq0.class.isInstance(serializableExtra)) {
                return;
            }
        }
        if (serializableExtra != null) {
            boolean booleanExtra = getIntent().getBooleanExtra("IsMetaAiExtraKey", false);
            BH4().A1I(new C23073Awe(this, 18), false);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("IsMetaAiExtraKey", booleanExtra);
            bundleA0G.putSerializable("BlockTypeExtraKey", serializableExtra);
            C09Z msgrRUPBlockFullscreen = serializableExtra != EnumC22700Aq0.A05 ? new MsgrRUPBlockFullscreen() : new MsgrRUPBlockBottomSheet();
            msgrRUPBlockFullscreen.setArguments(bundleA0G);
            msgrRUPBlockFullscreen.A0x(BH4(), "rup_block_fragment");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(571009695);
        super.onStop();
        D8S d8s = (D8S) C273418w.A0D(this.A00);
        InterfaceC30133E9t interfaceC30133E9t = d8s.A00;
        if (interfaceC30133E9t != null) {
            interfaceC30133E9t.onDismiss();
        }
        d8s.A00 = null;
        finish();
        C0DX.A07(2083498446, iA00);
    }
}
