package p000X;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbInvalidPinResetInterstitialFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;

/* loaded from: classes6.dex */
public final class DMX implements E9P {
    public final /* synthetic */ EbInvalidPinResetInterstitialFragment A00;

    public DMX(EbInvalidPinResetInterstitialFragment ebInvalidPinResetInterstitialFragment) {
        this.A00 = ebInvalidPinResetInterstitialFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    @Override // p000X.E9P
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CPx() {
        String str;
        Integer num;
        int iIntValue;
        EbInvalidPinResetInterstitialFragment ebInvalidPinResetInterstitialFragment = this.A00;
        C27634Cz1 c27634Cz1 = ebInvalidPinResetInterstitialFragment.A00;
        if (c27634Cz1 == null) {
            str = "settingPinSetupFlowLogger";
        } else {
            c27634Cz1.A01("PIN_CREATION_ERROR_SCREEN_RESET_PIN_CLICK");
            C26200CYh c26200CYh = ebInvalidPinResetInterstitialFragment.A01;
            str = "viewData";
            if (c26200CYh != null) {
                C21n c21n = (C21n) AbstractC22358AkJ.A0x(AbstractC22361AkM.A0v(c26200CYh.A03));
                if (c21n == null) {
                    num = C0RG.A0C;
                    iIntValue = num.intValue();
                    if (iIntValue != 0) {
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putBoolean("reset_pin", true);
                        bundleA0G.putBoolean("from_setting", false);
                        ebInvalidPinResetInterstitialFragment.A1t(bundleA0G, EnumC26000CMu.A0x);
                        return;
                    }
                    if (iIntValue == 1) {
                        C26200CYh c26200CYh2 = ebInvalidPinResetInterstitialFragment.A01;
                        if (c26200CYh2 != null) {
                            c26200CYh2.A00();
                            return;
                        }
                    } else {
                        if (((EncryptedBackupsBaseFragment) ebInvalidPinResetInterstitialFragment).A04 != null) {
                            AbstractC22352AkD.A1M(EnumC26000CMu.A0X, ebInvalidPinResetInterstitialFragment);
                            return;
                        }
                        str = "squeak";
                    }
                } else {
                    int iOrdinal = c21n.ordinal();
                    if (iOrdinal == 1 || iOrdinal == 0) {
                        num = C0RG.A00;
                    } else if (iOrdinal == 2) {
                        num = C0RG.A01;
                    }
                    iIntValue = num.intValue();
                    if (iIntValue != 0) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.E9P
    public void CcD() {
        EbInvalidPinResetInterstitialFragment ebInvalidPinResetInterstitialFragment = this.A00;
        C27634Cz1 c27634Cz1 = ebInvalidPinResetInterstitialFragment.A00;
        if (c27634Cz1 == null) {
            C24750yX.A0O("settingPinSetupFlowLogger");
            throw C0RU.createAndThrow();
        }
        c27634Cz1.A01("PIN_CREATION_ERROR_SCREEN_CANCEL_CLICK");
        AbstractC22353AkE.A1A(ebInvalidPinResetInterstitialFragment);
    }
}
