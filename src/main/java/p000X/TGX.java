package p000X;

import android.os.Bundle;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public final class TGX {
    public final Set A01 = AnonymousClass001.A0x();
    public final Set A00 = AnonymousClass001.A0x();

    public void A00(Bundle bundle) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            TS3 ts3A00 = ((C58809Td2) it.next()).A00.A00("ccu_setting_failed_event");
            if (TS3.A02(ts3A00)) {
                TS3.A01(bundle, ts3A00, "client_ccu_enabled");
                TS3.A01(bundle, ts3A00, Property.SYMBOL_Z_ORDER_SOURCE);
                TS3.A00(bundle, ts3A00, "failure_message");
            }
        }
    }

    public void A01(Bundle bundle) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            TS3 ts3A00 = ((C58809Td2) it.next()).A00.A00("ccu_setting_enable_disable_event");
            if (TS3.A02(ts3A00)) {
                TS3.A01(bundle, ts3A00, "client_ccu_enabled");
                TS3.A01(bundle, ts3A00, "server_ccu_enabled");
                TS3.A00(bundle, ts3A00, Property.SYMBOL_Z_ORDER_SOURCE);
            }
        }
    }

    public void A02(Bundle bundle) {
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((UB2) it.next()).CcW(bundle);
        }
    }
}
