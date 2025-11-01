package p000X;

import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.3QB */
/* loaded from: classes2.dex */
public final class C3QB implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchMqttParametersMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new BasicNameValuePair("format", "JSON"));
        builder.add((Object) new BasicNameValuePair("config_sections[]", "mqtt_config"));
        C864640t c864640t = new C864640t();
        c864640t.A0D = "getMobileConfig";
        c864640t.A0E = "GET";
        c864640t.A0F = "/me/mobile_configs";
        c864640t.A06 = C0RG.A01;
        c864640t.A0J = builder.build();
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0H;
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        if (abstractC38141kxA01 == null) {
            throw new IllegalArgumentException();
        }
        String[] strArr = {"mqtt_config"};
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC38141kx abstractC38141kxA0F = abstractC38141kxA01.A0F("data");
        if (abstractC38141kxA0F == null) {
            abstractC38141kxA0F = C126875yP.A00;
        }
        String str = strArr[0];
        Iterator it = abstractC38141kxA0F.iterator();
        while (true) {
            if (!it.hasNext()) {
                abstractC38141kxA0H = C126875yP.A00;
                break;
            }
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
            if (abstractC38141kx.A0H(AbstractC22351AkC.A00(728)).A0L().equals(str)) {
                abstractC38141kxA0H = abstractC38141kx.A0H("value");
                break;
            }
        }
        if (!abstractC38141kxA0H.A0X()) {
            mapA0w.put(str, abstractC38141kxA0H);
        }
        return mapA0w;
    }
}
