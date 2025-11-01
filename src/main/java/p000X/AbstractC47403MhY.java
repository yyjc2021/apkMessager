package p000X;

import android.content.Context;
import com.facebook.fbpay.modularatmanager.BlueModularAuthTicketManagerProvider;
import java.security.KeyStoreException;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.MhY */
/* loaded from: classes9.dex */
public abstract class AbstractC47403MhY {
    public static final void A00(C46983MZd c46983MZd) {
        Set setKeySet;
        HashMap mapA0w = AnonymousClass001.A0w();
        String str = c46983MZd.A07;
        mapA0w.put("flow_name", str);
        mapA0w.put("session_id", c46983MZd.A08);
        mapA0w.put("ptt_operation", c46983MZd.A06);
        mapA0w.put("ptt_generation_type", "modular");
        boolean z = c46983MZd.A0D;
        mapA0w.put("is_trusted_device_signal_enabled", String.valueOf(z));
        List list = c46983MZd.A09;
        if (list != null) {
            mapA0w.put("ptt_capabilities", list);
        }
        Context context = c46983MZd.A00;
        C48655NEu c48655NEuA00 = BlueModularAuthTicketManagerProvider.A00(context);
        String str2 = c46983MZd.A03;
        C48643NDz c48643NDzA02 = str2 != null ? c48655NEuA00.A02(C0RG.A00, str2, "PIN", C17700kr.A00, true) : null;
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        if (c48643NDzA02 != null) {
            linkedHashSetA1B.add(c48643NDzA02);
            linkedHashSetA1B.add(c48643NDzA02);
        }
        C03G c03gA0x = AbstractC22352AkD.A0x();
        if (z) {
            try {
                C48643NDz c48643NDzA022 = c48655NEuA00.A02(C0RG.A0C, "W3C_PAYMENT_DEVICE_KEYautofill_key", "MFT_TRUSTED_DEVICE", C17700kr.A00, false);
                c03gA0x.element = c48643NDzA022;
                linkedHashSetA1B.add(c48643NDzA022);
            } catch (KeyStoreException unused) {
            }
        }
        C47993Mrj c47993MrjA00 = NHT.A00(new C49865O1r(c48655NEuA00), linkedHashSetA1B);
        String strA0i = C18P.A0i();
        Set setA0w = AbstractC12100Xa.A0w(NHT.A01(linkedHashSetA1B));
        N3G n3g = new N3G();
        n3g.A04 = null;
        n3g.A01 = null;
        n3g.A02 = null;
        n3g.A03 = str;
        n3g.A00 = strA0i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map map = c46983MZd.A0C;
        List listA0m = (map == null || (setKeySet = map.keySet()) == null) ? C17700kr.A00 : AbstractC12100Xa.A0m(setKeySet);
        List list2 = c46983MZd.A0A;
        if (list2 != null && !list2.isEmpty() && !listA0m.isEmpty()) {
            c46983MZd.A02.A02.A03.put(n3g, new C49860O1m(c46983MZd));
        }
        NLX nlxA01 = c46983MZd.A02.A01(C49864O1q.A00, new NGW(null, null, null, c46983MZd.A07, strA0i, mapA0w, AbstractC22357AkI.A1a(c47993MrjA00)), c47993MrjA00);
        Executor mainExecutor = context.getMainExecutor();
        C24750yX.A0C(mainExecutor);
        mainExecutor.execute(new OG2(c46983MZd, c48643NDzA02, n3g, nlxA01, listA0m, setA0w, mainExecutor, c03gA0x));
    }
}
