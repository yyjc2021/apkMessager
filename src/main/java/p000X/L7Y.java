package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class L7Y {
    public static void A00(Context context, C49946O5f c49946O5f, HTZ htz, InterfaceC50496OVj interfaceC50496OVj, Integer num, String str, String str2, List list, Map map, Map map2, Map map3, int i, int i2, boolean z) {
        LGO lgo = new LGO(null, null, null, htz, null, str, null, str2, (HashMap) map3, list, map, map2, map2, -1, i, -1L, -1L, false, false);
        AbstractC48679NHa.A00(context, str, null, map3);
        HY0.A00().A06.A00();
        NJ7.A01(context, lgo, c49946O5f, htz, interfaceC50496OVj, num, str, i2, z);
    }

    public static void A01(Context context, C49946O5f c49946O5f, HTZ htz, String str, String str2, List list, Map map, Map map2, Map map3, int i) {
        Integer num;
        Integer num2;
        LGO lgo = new LGO(null, null, null, htz, null, str, str2, null, (HashMap) map3, list, map, map2, map2, -1, i, -1L, -1L, false, false);
        AbstractC40851qU.A01("BKDataFetcher.fetch");
        AbstractC48679NHa.A00(context, str, str2, map3);
        AbstractC40851qU.A00();
        HY0.A00().A06.A00();
        C36687Hba.A03.A03(context);
        C06I c06iA0p = AbstractC44812L6r.A0p();
        Bundle bundleA0G = C18N.A0G();
        if (c49946O5f != null) {
            N4M.A01(bundleA0G, c49946O5f);
        }
        LGO.A04(bundleA0G, lgo);
        Intent intentA0E = C18N.A0E(context, MSGBloksActivity.class);
        intentA0E.putExtras(bundleA0G);
        intentA0E.putExtra("target_fragment", 0);
        AbstractC22354AkF.A10(context, intentA0E, c06iA0p);
        if (c49946O5f == null || !(context instanceof Activity) || (num = c49946O5f.A08) == null || (num2 = c49946O5f.A09) == null) {
            return;
        }
        ((Activity) context).overridePendingTransition(num.intValue(), num2.intValue());
    }

    public static void A02(Context context, C49946O5f c49946O5f, String str, List list, Map map, Map map2, Map map3) {
        A01(context, c49946O5f, null, str, null, list, map, map2, map3, 719983200);
    }

    public static void A03(Context context, C49946O5f c49946O5f, String str, List list, Map map, Map map2, Map map3) {
        A00(context, c49946O5f, null, null, null, str, null, list, map, map2, map3, 719983200, 32, false);
    }
}
