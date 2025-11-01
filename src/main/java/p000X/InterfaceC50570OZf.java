package p000X;

import com.facebook.payments.shipping.model.ShippingCommonParams;
import java.util.Map;

/* renamed from: X.OZf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC50570OZf {
    static void A00(LTG ltg, String str) {
        C95914eP.A07().A00().Beu(str, AbstractC104534v3.A04(AbstractC47315Mg3.A00(((ShippingCommonParams) ltg.A0D).paymentsLoggingSessionData)));
    }

    static void A01(Object obj, Map map) {
        map.put("target_name", obj);
        C95914eP.A07().A00().Beu("user_click_auth_atomic", map);
    }

    void Beu(String str, Map map);
}
