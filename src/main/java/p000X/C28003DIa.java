package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;

/* renamed from: X.DIa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28003DIa implements E77 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ CXK A01;
    public final /* synthetic */ GamingLoginNativeToSComponent A02;
    public final /* synthetic */ C27658CzT A03;
    public final /* synthetic */ C48215Mw4 A04;
    public final /* synthetic */ String A05;

    public C28003DIa(Context context, CXK cxk, GamingLoginNativeToSComponent gamingLoginNativeToSComponent, C27658CzT c27658CzT, C48215Mw4 c48215Mw4, String str) {
        this.A02 = gamingLoginNativeToSComponent;
        this.A00 = context;
        this.A04 = c48215Mw4;
        this.A03 = c27658CzT;
        this.A01 = cxk;
        this.A05 = str;
    }

    @Override // p000X.E77
    public void CPd(boolean z, String str) {
        E78 e78;
        GamingLoginNativeToSComponent gamingLoginNativeToSComponent = this.A02;
        C27483Cvs c27483Cvs = gamingLoginNativeToSComponent.A06;
        B4T.A02(c27483Cvs.A01);
        if (z) {
            c27483Cvs.A01.A1X();
            C48215Mw4 c48215Mw4 = this.A04;
            if (c48215Mw4 != null) {
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (c48215Mw4.A09 == EnumC25981CMb.LANDSCAPE) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    if ((mobileConfigUnsafeContext.Ac4(36311964217512093L) || mobileConfigUnsafeContext.Ac4(36311964217643167L)) && (e78 = gamingLoginNativeToSComponent.A07) != null) {
                        e78.DIb(c48215Mw4.A05);
                    }
                }
            }
        } else {
            GamingLoginNativeToSComponent.A0B(this.A00, null, "Fails to submit ToS mutation");
        }
        CXK cxk = this.A01;
        String str2 = this.A05;
        FbUserSession fbUserSession = gamingLoginNativeToSComponent.A04;
        String str3 = z ? "server_request_completed" : "server_exceptions";
        CNG cng = gamingLoginNativeToSComponent.A02;
        CNH cnh = gamingLoginNativeToSComponent.A03;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (!z && str != null) {
            mapA0w.put("errorMessage", str);
        }
        C27658CzT.A00(cng, cnh, fbUserSession, str2, str3, mapA0w);
        C48215Mw4 c48215Mw42 = gamingLoginNativeToSComponent.A09;
        if (c48215Mw42 == null || !c48215Mw42.A0u) {
            return;
        }
        Integer num = z ? C0RG.A0z : C0RG.A0y;
        String str4 = str2;
        if (str2 == null) {
            str4 = "";
        }
        String str5 = c48215Mw42.A0Y;
        String strValueOf = String.valueOf(c48215Mw42.A06);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        if (!z && str != null) {
            mapA0w2.put(AbstractC93724aA.A00(9), str);
        }
        AbstractC93744aC.A17(cxk.A00);
        ((C27351CtD) cxk.A01.get()).A07.get();
        System.currentTimeMillis();
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) cxk.A04.get(), C18M.A00(1126));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("app_id", C18O.A0c(str4));
            c62112rgA0A.A6X("cloud_game_id_override", str5 != null ? C18O.A0c(str5) : null);
            c62112rgA0A.A6X("binary_id", null);
            AbstractC22352AkD.A1D(c62112rgA0A, 63 - num.intValue() != 0 ? "CLIENT_ACCEPT_TOS_SUCCESS" : "CLIENT_ACCEPT_TOS_ERROR");
            AbstractC93734aB.A1L(c62112rgA0A, strValueOf);
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "FB4A");
            C0M4 c0m4 = cxk.A02;
            c0m4.get();
            c62112rgA0A.A6X("event_occur_time_ms", Long.valueOf(System.currentTimeMillis()));
            c62112rgA0A.A7f("client_app_version", ((C48140MuS) c0m4.get()).A00);
            AbstractC93734aB.A1M(c62112rgA0A, "");
            c0m4.get();
            c62112rgA0A.A6X("client_app_id", C18O.A0c("256002347743983"));
            HashMap mapA0w3 = AnonymousClass001.A0w();
            mapA0w3.putAll(((C3JU) cxk.A05.get()).A00());
            mapA0w3.putAll(mapA0w2);
            AbstractC22352AkD.A1E(c62112rgA0A, mapA0w3);
            c62112rgA0A.Beo();
        }
        if (z) {
            SUU suu = SUU.TOS_ACCEPT_CLICK;
            if (str2 == null) {
                str2 = "";
            }
            AbstractC272018e.A05(131885);
            cxk.A00(suu, str2, str5, strValueOf, System.currentTimeMillis());
        }
    }
}
