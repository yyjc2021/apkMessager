package p000X;

import android.os.Bundle;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Fpr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33452Fpr {
    public static final void A00(HOD hod, ReachabilitySetting reachabilitySetting, String str, String str2, String str3, Function2 function2) {
        F4F f4f = new F4F();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("reachability_setting_key", reachabilitySetting);
        bundleA0G.putString("ig_name_key", str);
        bundleA0G.putString("obid_key", str2);
        bundleA0G.putString("current_delivery_option_key", str3);
        bundleA0G.putBoolean("use_contentviewmanager_key", false);
        bundleA0G.putString("original_reachability_setting_option_key", reachabilitySetting.A02.A00);
        f4f.setArguments(bundleA0G);
        f4f.A03 = hod;
        function2.invoke(f4f, true);
    }
}
