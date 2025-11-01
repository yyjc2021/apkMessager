package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C22F;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27546Cx8;
import p000X.C27548CxF;
import p000X.C77473il;
import p000X.DMU;

/* loaded from: classes6.dex */
public final class EbGDriveLeakageHardNuxSetupFragment extends EncryptedBackupsGDriveSetupFragment {
    public DMU A00;
    public C22F A01;
    public C77473il A02;
    public C27546Cx8 A03;
    public C27548CxF A04;

    @Override // com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment, p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        super.A1L(bundle);
        C27548CxF c27548CxF = this.A04;
        if (c27548CxF == null) {
            C24750yX.A0O("leakageHardNuxViewData");
            throw C0RU.createAndThrow();
        }
        c27548CxF.A00();
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsGDriveSetupFragment, com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = (DMU) C272118f.A01(82187);
        this.A01 = (C22F) AbstractC272018e.A05(67914);
        this.A03 = (C27546Cx8) C272118f.A01(82227);
        this.A02 = AbstractC22358AkJ.A0d();
        AbstractC272018e.A05(82370);
        this.A04 = new C27548CxF(A1a(), requireContext());
        DMU dmu = this.A00;
        String str = "userFlowLogger";
        if (dmu != null) {
            FbUserSession fbUserSessionA1a = A1a();
            C22F c22f = this.A01;
            if (c22f == null) {
                str = "nuxFlagManager";
            } else {
                Integer numValueOf = Integer.valueOf(c22f.A08());
                C27546Cx8 c27546Cx8 = this.A03;
                if (c27546Cx8 == null) {
                    str = "touchPointProvider";
                } else {
                    dmu.A04(fbUserSessionA1a, c27546Cx8.A00(A1a()), numValueOf);
                    DMU dmu2 = this.A00;
                    if (dmu2 != null) {
                        dmu2.A0A("EbGDriveLeakageHardNuxSetupFragment");
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-111394666);
        C77473il c77473il = this.A02;
        if (c77473il == null) {
            C24750yX.A0O("coolDownFlagHelper");
            throw C0RU.createAndThrow();
        }
        c77473il.A00();
        super.onDestroy();
        C0DX.A08(858052551, iA02);
    }
}
