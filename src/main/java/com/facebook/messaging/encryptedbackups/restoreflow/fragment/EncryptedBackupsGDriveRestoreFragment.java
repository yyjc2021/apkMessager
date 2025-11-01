package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.C0RU;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C93784aG;
import p000X.DDF;
import p000X.DMR;
import p000X.EnumC25941CKn;
import p000X.InterfaceC50462OTv;
import p000X.NL1;

/* loaded from: classes6.dex */
public final class EncryptedBackupsGDriveRestoreFragment extends GDriveSetupRestoreFragment implements InterfaceC50462OTv {
    public C93784aG A00;
    public MigColorScheme A01;
    public NL1 A02;
    public final C273418w A03 = AbstractC22354AkF.A0E();

    public static final void A02(EncryptedBackupsGDriveRestoreFragment encryptedBackupsGDriveRestoreFragment, String str) {
        Bundle bundle;
        Intent intentA01;
        Bundle bundle2;
        boolean zA1j = encryptedBackupsGDriveRestoreFragment.A1j();
        NL1 nl1 = encryptedBackupsGDriveRestoreFragment.A02;
        if (!zA1j) {
            if (nl1 != null) {
                Bundle bundle3 = encryptedBackupsGDriveRestoreFragment.mArguments;
                if (bundle3 == null || (bundle = bundle3.getBundle("com.facebook.fragment.BUNDLE_EXTRAS")) == null) {
                    bundle = Bundle.EMPTY;
                    C24750yX.A0D(bundle);
                }
                intentA01 = NL1.A01(str, bundle);
                encryptedBackupsGDriveRestoreFragment.A1Y(intentA01);
                return;
            }
            C24750yX.A0O("intentBuilder");
            throw C0RU.createAndThrow();
        }
        if (nl1 != null) {
            FbUserSession fbUserSessionA1a = encryptedBackupsGDriveRestoreFragment.A1a();
            Bundle bundle4 = encryptedBackupsGDriveRestoreFragment.mArguments;
            if (bundle4 == null || (bundle2 = bundle4.getBundle("com.facebook.fragment.BUNDLE_EXTRAS")) == null) {
                bundle2 = Bundle.EMPTY;
                C24750yX.A0D(bundle2);
            }
            intentA01 = NL1.A00(bundle2, fbUserSessionA1a, encryptedBackupsGDriveRestoreFragment, str);
            if (intentA01 == null) {
                return;
            }
            encryptedBackupsGDriveRestoreFragment.A1Y(intentA01);
            return;
        }
        C24750yX.A0O("intentBuilder");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A02 = AbstractC22359AkK.A0b();
        this.A00 = AbstractC22358AkJ.A0l();
        this.A01 = AbstractC22361AkM.A0V(this);
        Bundle bundle2 = this.mArguments;
        String str = EnumC25941CKn.A02.value;
        if (bundle2 == null) {
            AbstractC22362AkN.A19(this, "flow_type", str);
        } else {
            bundle2.putString("flow_type", str);
        }
    }

    @Override // com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment
    public void A1e() {
        if (AbstractC22357AkI.A0V(this.A03).A0B()) {
            A1g();
        } else {
            super.A1e();
        }
    }

    @Override // com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment
    public void A1h(String str) {
        C24750yX.A0G(str, 0);
        if (AbstractC22357AkI.A0V(this.A03).A0B()) {
            A1g();
        } else {
            super.A1h(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x003f  */
    @Override // p000X.InterfaceC50462OTv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        String str;
        DMR dmr = this.A0A;
        if (dmr != null) {
            A1a();
            dmr.A08("RESTORE_WITH_GDRIVE_BACK_BUTTON_TAP");
            if (this.mFragmentManager.A0T() > 0 || !A1j()) {
                return false;
            }
            DMR dmr2 = this.A0A;
            if (dmr2 != null) {
                A1a();
                dmr2.A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
                if (this.A00 == null) {
                    str = "dialogBuilder";
                } else {
                    Context contextRequireContext = requireContext();
                    MigColorScheme migColorScheme = this.A01;
                    if (migColorScheme != null) {
                        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                        c23061AwO.A0M(2132031743);
                        c23061AwO.A05(2132031741);
                        DDF.A04(c23061AwO, this, 85, 2132022134);
                        DDF.A03(c23061AwO, this, 86, 2132031742);
                        c23061AwO.A03();
                        return true;
                    }
                    str = "colorScheme";
                }
            } else {
                str = "restoreFlowLogger";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
