package p000X;

import android.content.Context;
import com.facebook.games.nativetos.GamingLoginNativeToSFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes6.dex */
public final class DIY implements E77 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ GamingLoginNativeToSFragment A01;

    public DIY(Context context, GamingLoginNativeToSFragment gamingLoginNativeToSFragment) {
        this.A01 = gamingLoginNativeToSFragment;
        this.A00 = context;
    }

    @Override // p000X.E77
    public void CPd(boolean z, String str) {
        String str2;
        E78 e78;
        GamingLoginNativeToSFragment gamingLoginNativeToSFragment = this.A01;
        GamingLoginNativeToSFragment.A04(gamingLoginNativeToSFragment);
        if (z) {
            E9G e9g = gamingLoginNativeToSFragment.A09;
            if (e9g != null) {
                e9g.CKG();
            }
            GamingLoginNativeToSFragment.A03(gamingLoginNativeToSFragment);
            C48215Mw4 c48215Mw4 = gamingLoginNativeToSFragment.A0E;
            if (c48215Mw4 == null) {
                return;
            }
            if (gamingLoginNativeToSFragment.A07 != null) {
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (c48215Mw4.A09 == EnumC25981CMb.LANDSCAPE) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    if ((mobileConfigUnsafeContext.Ac4(36311964217512093L) || mobileConfigUnsafeContext.Ac4(36311964217643167L)) && (e78 = gamingLoginNativeToSFragment.A0B) != null) {
                        e78.DIb(c48215Mw4.A05);
                        return;
                    }
                    return;
                }
                return;
            }
            str2 = "fbUserSession";
        } else {
            C133746Pz c133746Pz = gamingLoginNativeToSFragment.A0G;
            if (c133746Pz != null) {
                AbstractC165617oR.A1T(c133746Pz, 2132023194);
                return;
            }
            str2 = "toaster";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
