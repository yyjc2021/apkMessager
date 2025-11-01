package p000X;

import android.os.Bundle;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NEE {
    public static final C48951Ndv A00(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("key_screen_container_props_bundle");
        if (bundle2 == null) {
            return null;
        }
        boolean z = bundle2.getBoolean("key_from_config_change");
        Integer numA0h = AbstractC22356AkH.A0h(bundle2, "key_content_parse_result");
        HYD hyd = (HYD) AbstractC42008Jth.A02(HYD.class, numA0h);
        if (hyd == null) {
            throw AnonymousClass001.A0P("Must have a non-null content ParseResult");
        }
        Integer numA0h2 = AbstractC22356AkH.A0h(bundle2, "key_tree_params");
        Map map = (Map) AbstractC42008Jth.A02(Map.class, numA0h2);
        if (map == null) {
            throw AnonymousClass001.A0P("Must have non-null tree params");
        }
        String string = bundle2.getString("key_analytics_module");
        Integer numA0h3 = AbstractC22356AkH.A0h(bundle2, "key_analytics_extras");
        Map map2 = (Map) AbstractC42008Jth.A02(Map.class, numA0h3);
        boolean z2 = bundle2.getBoolean("key_animate_on_navigation");
        Integer numA0h4 = AbstractC22356AkH.A0h(bundle2, "key_container_config");
        return new C48951Ndv((InterfaceC50500OVr) AbstractC42008Jth.A02(InterfaceC50500OVr.class, numA0h4), hyd, Boolean.valueOf(z2), string, AbstractC16250gj.A1H(numA0h, numA0h2, numA0h3, numA0h4), map, map2, true, z);
    }

    public final C48951Ndv A01(Bundle bundle) {
        try {
            C48951Ndv c48951NdvA00 = A00(bundle);
            if (c48951NdvA00 != null) {
                return c48951NdvA00;
            }
            throw AnonymousClass001.A0P("args Bundle must contain ScreenContainerProps");
        } catch (RuntimeException e) {
            throw new MLO(e);
        }
    }
}
