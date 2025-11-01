package p000X;

import android.content.Context;
import com.facebook.common.build.BuildConstants;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;

/* renamed from: X.NpT, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49500NpT implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "ClassUsageUploadMethod";
    public final C0M4 A02 = AbstractC44811L6q.A0F();
    public final C0M4 A01 = C271818c.A00(66303);
    public final Context A00 = FbInjector.A00();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MQL mql = (MQL) obj;
        Preconditions.checkNotNull(mql);
        C16510iU c16510iU = mql.A00;
        Map map = c16510iU.A00;
        Preconditions.checkNotNull(map);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A02)));
        String strA06 = ((C1MV) this.A01.get()).A06();
        if (strA06 != null) {
            arrayListA0t.add(new BasicNameValuePair("session_id", strA06));
        }
        arrayListA0t.add(new BasicNameValuePair("package_name", this.A00.getPackageName()));
        String str = mql.A01;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair(AnonymousClass000.A00(78), str));
        }
        arrayListA0t.add(new BasicNameValuePair(C18M.A00(70), String.valueOf(BuildConstants.A01())));
        if (map != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                mapA0w.put(entryA13.getKey().toString(), entryA13.getValue());
            }
            arrayListA0t.add(new BasicNameValuePair("threadmap", new JSONObject(mapA0w).toString()));
        }
        LZn lZn = new LZn(this, c16510iU.A01);
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0D = "uploadClassUsage";
        c864640tA0G.A0F = "me/mobile_class_usages";
        c864640tA0G.A0E = "POST";
        c864640tA0G.A0J = arrayListA0t;
        Integer num = C0RG.A01;
        c864640tA0G.A07 = num;
        c864640tA0G.A0I = Collections.singletonList(new C864240o(lZn, "classids"));
        c864640tA0G.A06 = num;
        return c864640tA0G.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        boolean z;
        AbstractC38141kx abstractC38141kxA0G = ECG.A0h(c867842a).A0G("success");
        if (abstractC38141kxA0G != null) {
            z = abstractC38141kxA0G.A0R();
        }
        return Boolean.valueOf(z);
    }
}
