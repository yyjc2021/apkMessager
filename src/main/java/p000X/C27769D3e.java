package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenResetBackupFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreOptionsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGDriveRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtcFirstGreetingFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadNoBackupsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadResetBackupUsingPinFragment;
import java.util.List;
import java.util.Set;

/* renamed from: X.D3e */
/* loaded from: classes6.dex */
public final class C27769D3e {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public List A0C;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C46093Lq2 A00(Bundle bundle, C27769D3e c27769D3e, Set set, boolean z) {
        Class cls;
        if (C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(c27769D3e.A03), 36315726626695303L)) {
            C273418w.A0G(((DAP) C273418w.A0D(c27769D3e.A06)).A03);
            if (!set.contains(CLS.A08)) {
                C26854Cke c26854Cke = (C26854Cke) C273418w.A0D(((DAP) C273418w.A0D(c27769D3e.A06)).A03);
                if (!set.contains(CLS.A06) || AbstractC22357AkI.A0V(c26854Cke.A00).A0D()) {
                    C273418w.A0G(((DAP) C273418w.A0D(c27769D3e.A06)).A03);
                    if (!set.contains(CLS.A08)) {
                        C273418w.A0D(c27769D3e.A06);
                        boolean zContains = set.contains(CLS.A0E);
                        C273418w c273418w = c27769D3e.A06;
                        if (zContains) {
                            C273418w.A0D(c273418w);
                            cls = EbRestoreRecoveryCodeFragment.class;
                        } else {
                            boolean zA05 = ((DAP) C273418w.A0D(c273418w)).A05(set);
                            DMR dmrA0T = AbstractC22356AkH.A0T(c27769D3e.A07);
                            if (zA05) {
                                dmrA0T.A07(C0RG.A0u);
                                C273418w.A0D(c27769D3e.A06);
                                cls = EncryptedBackupsOtcFirstGreetingFragment.class;
                            } else {
                                dmrA0T.A07(C0RG.A0j);
                                C273418w.A0D(c27769D3e.A06);
                                cls = EndOfTheRoadNoBackupsFragment.class;
                            }
                        }
                    }
                } else {
                    C273418w.A0D(c27769D3e.A06);
                    cls = EncryptedBackupsGDriveRestoreFragment.class;
                }
                return DAP.A02(cls, z);
            }
        }
        C273418w.A0D(c27769D3e.A06);
        return DAP.A01(bundle, EncryptedBackupsHsmPinCodeRestoreFragment.class, z);
    }

    public static final Class A01(C27769D3e c27769D3e, Class cls, String str) {
        Class cls2 = null;
        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0o, str)) {
            cls2 = AbstractC22357AkI.A0V(c27769D3e.A03).A0H() ? EbOneTimeCodeWaitFragment.class : EbOneTimeCodeRestoreFragment.class;
        } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0v, str)) {
            cls2 = EbRestoreRecoveryCodeFragment.class;
        } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0r, str)) {
            cls2 = EncryptedBackupsHsmPinCodeRestoreFragment.class;
        } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0l, str)) {
            cls2 = EbRestoreOptionsFragment.class;
        } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0q, str)) {
            cls2 = EndOfTheRoadResetBackupUsingPinFragment.class;
        } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0w, str)) {
            cls2 = EbEvergreenResetBackupFragment.class;
        }
        if (C24750yX.areEqual(cls2, cls)) {
            C273418w.A0G(c27769D3e.A09);
        }
        return cls2;
    }
}
