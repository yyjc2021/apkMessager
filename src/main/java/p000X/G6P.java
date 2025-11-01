package p000X;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class G6P {
    public final Bundle A00() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("app_id", "com.bloks.www.fxim.native.launcher.async");
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w.A0r("opt_in_flow_type", "22");
        c2l6A0w.A0r("requested_screen_component_type", "2");
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w2.A0i(c2l6A0w, "server_params");
        bundleA0G.putSerializable("params", ECI.A15("params", c2l6A0w2.toString()));
        return bundleA0G;
    }
}
