package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C77473il;
import p000X.DMU;
import p000X.EnumC25941CKn;
import p000X.EnumC26000CMu;
import p000X.InterfaceC50462OTv;
import p000X.NL1;

/* loaded from: classes6.dex */
public class EncryptedBackupsGDriveSetupFragment extends GDriveSetupRestoreFragment implements InterfaceC50462OTv {
    public DMU A00;
    public NL1 A01;

    public static final void A02(EncryptedBackupsGDriveSetupFragment encryptedBackupsGDriveSetupFragment) {
        int iA0T = encryptedBackupsGDriveSetupFragment.mFragmentManager.A0T();
        String str = "setupFlowLogger";
        DMU dmu = encryptedBackupsGDriveSetupFragment.A00;
        if (iA0T > 0) {
            if (dmu != null) {
                dmu.A09("SETUP_WITH_GDRIVE_BACK_BUTTON_TAP");
                encryptedBackupsGDriveSetupFragment.mFragmentManager.A0v();
                return;
            }
        } else if (dmu != null) {
            dmu.A07("SETUP_WITH_GDRIVE_BACK_BUTTON_TAP");
            String str2 = EnumC26000CMu.A0X.key;
            if (encryptedBackupsGDriveSetupFragment.A01 != null) {
                Intent intentA00 = NL1.A00(Bundle.EMPTY, encryptedBackupsGDriveSetupFragment.A1a(), encryptedBackupsGDriveSetupFragment, str2);
                if (intentA00 != null) {
                    encryptedBackupsGDriveSetupFragment.A1Y(intentA00);
                    return;
                }
                return;
            }
            str = "intentBuilder";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = (DMU) C272118f.A01(82187);
        this.A01 = AbstractC22359AkK.A0b();
        Bundle bundle2 = this.mArguments;
        String str = EnumC25941CKn.A03.value;
        if (bundle2 == null) {
            AbstractC22362AkN.A19(this, "flow_type", str);
        } else {
            bundle2.putString("flow_type", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0043  */
    @Override // p000X.InterfaceC50462OTv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        String str;
        C77473il c77473il;
        if (this instanceof GDriveHardNuxSetupFragment) {
            GDriveHardNuxSetupFragment gDriveHardNuxSetupFragment = (GDriveHardNuxSetupFragment) this;
            DMU dmu = gDriveHardNuxSetupFragment.A00;
            str = "userFlowLogger";
            if (dmu != null) {
                dmu.A09("SETUP_WITH_GDRIVE_BACK_BUTTON_TAP");
                DMU dmu2 = gDriveHardNuxSetupFragment.A00;
                if (dmu2 != null) {
                    dmu2.A03();
                    c77473il = gDriveHardNuxSetupFragment.A02;
                    if (c77473il == null) {
                        c77473il.A00();
                        return false;
                    }
                    str = "coolDownFlagHelper";
                }
            }
        } else {
            if (!(this instanceof EbGDriveLeakageHardNuxSetupFragment)) {
                A02(this);
                return true;
            }
            EbGDriveLeakageHardNuxSetupFragment ebGDriveLeakageHardNuxSetupFragment = (EbGDriveLeakageHardNuxSetupFragment) this;
            DMU dmu3 = ebGDriveLeakageHardNuxSetupFragment.A00;
            str = "userFlowLogger";
            if (dmu3 != null) {
                dmu3.A09("LEAKAGE_GDRIVE_NUX_BACK_BUTTON_TAP");
                DMU dmu4 = ebGDriveLeakageHardNuxSetupFragment.A00;
                if (dmu4 != null) {
                    dmu4.A03();
                    c77473il = ebGDriveLeakageHardNuxSetupFragment.A02;
                    if (c77473il == null) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
