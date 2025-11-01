package com.facebook.nativetemplates.p080fb.shell.messenger;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.io.UnsupportedEncodingException;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44809L6o;
import p000X.C0A7;
import p000X.C24750yX;
import p000X.C37779HxK;
import p000X.C42033JuD;
import p000X.K07;

/* loaded from: classes8.dex */
public final class NativeTemplatesMessengerActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.A30(intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws UnsupportedEncodingException {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0525);
        View viewA2e = A2e(R.id._name_removed__res_0x7f0b1731);
        C24750yX.A0K(viewA2e, AbstractC44809L6o.A00(61));
        Toolbar toolbar = (Toolbar) viewA2e;
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        C24750yX.A0F(bundleA0B);
        String strA01 = C42033JuD.A01(bundleA0B.getString("title"));
        C24750yX.A0C(strA01);
        Bundle bundleA0B2 = AbstractC22356AkH.A0B(this);
        C24750yX.A0F(bundleA0B2);
        if (bundleA0B2.getBoolean(AbstractC22351AkC.A00(62))) {
            toolbar.setVisibility(8);
        } else {
            toolbar.A0S(strA01);
            K07.A02(toolbar, this, 9);
        }
        C37779HxK c37779HxK = new C37779HxK();
        c37779HxK.setArguments(AbstractC22356AkH.A0B(this));
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0P(c37779HxK, R.id._name_removed__res_0x7f0b0fa2);
        c0a7A0F.A06();
    }
}
