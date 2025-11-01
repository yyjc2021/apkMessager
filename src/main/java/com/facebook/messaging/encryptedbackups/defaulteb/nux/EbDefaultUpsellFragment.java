package com.facebook.messaging.encryptedbackups.defaulteb.nux;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC93734aB;
import p000X.Aws;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C24199Bbw;
import p000X.C24750yX;
import p000X.C26829CkE;
import p000X.C29677DwW;
import p000X.C29687Dwg;
import p000X.CIp;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbDefaultUpsellFragment extends BaseFragment {
    public C26829CkE A00;
    public Aws A01;

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        C29687Dwg c29687DwgA01 = C29687Dwg.A01(this, 19);
        C0K4 c0k4A00 = C29687Dwg.A00(C0RG.A0C, C29687Dwg.A01(this, 16), 17);
        Aws aws = (Aws) AbstractC22358AkJ.A0w(C29687Dwg.A01(c0k4A00, 18), c29687DwgA01, C29677DwW.A00(c0k4A00, null, 18), AbstractC93734aB.A1G(Aws.class));
        this.A01 = aws;
        this.A00 = new C26829CkE(this);
        if (aws == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        aws.A00(bundle, CIp.A02);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoViewA1c = A1c();
        FbUserSession fbUserSessionA1b = A1b();
        MigColorScheme migColorSchemeA1f = A1f();
        C26829CkE c26829CkE = this.A00;
        if (c26829CkE == null) {
            C24750yX.A0O("componentListener");
            throw C0RU.createAndThrow();
        }
        C24199Bbw c24199Bbw = new C24199Bbw();
        c24199Bbw.A00 = fbUserSessionA1b;
        c24199Bbw.A02 = migColorSchemeA1f;
        c24199Bbw.A01 = c26829CkE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA1c.A11(c24199Bbw);
    }
}
