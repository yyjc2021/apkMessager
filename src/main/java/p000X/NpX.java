package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collections;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NpX implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "NativeCodeUsageUploadMethod";
    public final C0M4 A03 = AbstractC44811L6q.A0F();
    public final C0M4 A02 = C271818c.A00(65725);
    public final C0M4 A01 = C271818c.A00(66303);
    public final Context A00 = FbInjector.A00();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MQL mql = (MQL) obj;
        Preconditions.checkArgument(AnonymousClass001.A1S(mql));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A03)));
        arrayListA0t.add(new BasicNameValuePair("session_id", ((C1MV) this.A01.get()).A06()));
        arrayListA0t.add(new BasicNameValuePair("app_uptime", Long.toString(AbstractC93734aB.A07(((C1GO) this.A02.get()).A09()))));
        arrayListA0t.add(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, "IRPGO_FUNCTION_COVERAGE"));
        arrayListA0t.add(new BasicNameValuePair("app", this.A00.getPackageName()));
        String str = mql.A01;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair(AnonymousClass000.A00(78), str));
        }
        C864240o c864240o = new C864240o(new LZo(this, mql.A00.A01), "functionids");
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0D = "uploadClassUsage";
        c864640tA0G.A0F = "native_code_usage_data";
        c864640tA0G.A0E = "POST";
        c864640tA0G.A0J = arrayListA0t;
        Integer num = C0RG.A01;
        c864640tA0G.A07 = num;
        c864640tA0G.A0I = Collections.singletonList(c864240o);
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
