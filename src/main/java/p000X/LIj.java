package p000X;

import android.preference.Preference;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes9.dex */
public final class LIj extends Preference {
    public C4EB A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public InterfaceC12750aj A03;

    public static void A00(LIj lIj) {
        lIj.setSummary(AbstractC10760Rg.A0x("ZR GK: ", ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342168734501722858L, false) ? "enabled" : "disabled", " Campaign: ", C18P.A1Y(lIj.A03) ? "enabled" : "disabled"));
    }
}
