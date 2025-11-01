package p000X;

import android.text.TextUtils;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.3LI */
/* loaded from: classes2.dex */
public final class C3LI {
    public final C0M4 A01 = C271818c.A00(16518);
    public final C0M4 A00 = C271818c.A00(114698);

    public static void A00(C3LI c3li, String str, Map map) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c3li.A01.get()), C1OD.A04, "messenger_fb4a_reg_experiment");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("name", str);
            String str2 = C30851Pw.A00((C30851Pw) c3li.A00.get()).A01;
            String upperCase = null;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    upperCase = C0DI.A00(str2).toUpperCase(Locale.US);
                } catch (RuntimeException unused) {
                }
            }
            c62112rgA00.A7f("hash_device_id", upperCase);
            c62112rgA00.A6Z("extra_client_info", map);
            c62112rgA00.Beo();
        }
    }

    @NeverInline
    public void A01(Integer num) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, C3DX.A00(num).toLowerCase(Locale.US));
        A00(this, "create_account_clicked", mapA0w);
    }
}
