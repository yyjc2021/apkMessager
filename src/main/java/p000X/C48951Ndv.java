package p000X;

import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.Ndv */
/* loaded from: classes9.dex */
public final class C48951Ndv implements OZN {
    public static final NEE A0B = new NEE();
    public final int A00;
    public final SparseArray A01;
    public final InterfaceC50500OVr A02;
    public final HYD A03;
    public final Boolean A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final Map A09;
    public final Map A0A;

    public C48951Ndv(InterfaceC50500OVr interfaceC50500OVr, HYD hyd, Boolean bool, String str, List list, Map map, Map map2, boolean z, boolean z2) {
        LinkedHashMap linkedHashMap;
        this.A03 = hyd;
        this.A0A = map2;
        this.A04 = bool;
        this.A02 = interfaceC50500OVr;
        this.A08 = list;
        map.get("__infra__app_id");
        if (!z || z2) {
            linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(C18M.A00(896), String.valueOf(new SecureRandom().nextInt()));
            linkedHashMap.put(C18M.A00(897), Long.valueOf(AwakeTimeSinceBootClock.INSTANCE.now()));
        } else {
            linkedHashMap = new LinkedHashMap(map);
        }
        this.A09 = linkedHashMap;
        Object obj = linkedHashMap.get("__infra__app_id");
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj;
        this.A06 = str2;
        this.A05 = str == null ? str2 : str;
        Object obj2 = linkedHashMap.get("__infra__screen_id");
        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
        this.A07 = (String) obj2;
        Object obj3 = linkedHashMap.get("__infra__ttrc_marker_id");
        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Int");
        this.A00 = AnonymousClass001.A01(obj3);
        C24750yX.A0K(linkedHashMap.get("__infra__cache_ttl"), "null cannot be cast to non-null type kotlin.Long");
        this.A01 = (SparseArray) linkedHashMap.get("__key_additional_object_set");
    }

    public static final Bundle A00(C48951Ndv c48951Ndv, boolean z) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("key_from_config_change", z);
        bundleA0G.putString("key_app_id", c48951Ndv.A06);
        bundleA0G.putInt("key_content_parse_result", AbstractC42008Jth.A00(c48951Ndv.A03));
        bundleA0G.putInt("key_tree_params", AbstractC42008Jth.A00(c48951Ndv.A09));
        bundleA0G.putInt("key_analytics_extras", AbstractC42008Jth.A00(c48951Ndv.A0A));
        bundleA0G.putString("key_analytics_module", c48951Ndv.A05);
        Boolean bool = c48951Ndv.A04;
        bundleA0G.putBoolean("key_animate_on_navigation", bool != null ? bool.booleanValue() : true);
        bundleA0G.putInt("key_container_config", AbstractC42008Jth.A00(c48951Ndv.A02));
        return bundleA0G;
    }

    public final void A01(Bundle bundle, boolean z) {
        bundle.putString("__nav_data_type", "screen_query");
        bundle.putBundle("key_screen_container_props_bundle", A00(this, z));
    }

    @Override // p000X.OZN
    public String B1b() {
        return "screen_query";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C48951Ndv(InterfaceC50500OVr interfaceC50500OVr, HYD hyd, Boolean bool, String str, Map map, Map map2) {
        this(interfaceC50500OVr, hyd, bool, str, C17700kr.A00, map, map2, false, false);
        C18P.A1I(hyd, map);
    }
}
