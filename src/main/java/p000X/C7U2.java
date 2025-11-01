package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;

/* renamed from: X.7U2, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7U2 {
    public static final void A00(String str, String str2, Map map) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messengerinboxfolderaction");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", "tap");
            c62112rgA0A.A7f("event", str2);
            c62112rgA0A.A6Z("extra", map);
            c62112rgA0A.A0J("business_account_user");
            c62112rgA0A.A0J("multiple_account_user");
            c62112rgA0A.A0J("marketplace_user");
            c62112rgA0A.A0J("badge_count");
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str);
            c62112rgA0A.A7f("surface", "messenger");
            c62112rgA0A.A7f("folder", "inbox_ia_screen");
            c62112rgA0A.Beo();
        }
    }
}
