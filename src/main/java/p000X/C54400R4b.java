package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.friends.methods.BlockUserMethod$Params;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;

/* renamed from: X.R4b */
/* loaded from: classes10.dex */
public final class C54400R4b implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "BlockUserMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String strValueOf;
        BlockUserMethod$Params blockUserMethod$Params = (BlockUserMethod$Params) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        if (blockUserMethod$Params.A04) {
            List list = blockUserMethod$Params.A03;
            if (list == null) {
                strValueOf = null;
            } else {
                JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArrayA12.put(it.next());
                }
                strValueOf = jSONArrayA12.toString();
            }
        } else {
            strValueOf = String.valueOf(blockUserMethod$Params.A00);
        }
        arrayListA0t.add(new BasicNameValuePair("uid", strValueOf));
        arrayListA0t.add(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, blockUserMethod$Params.A02.name()));
        return new C864740u(C0RG.A01, "blockUser", "POST", StringFormatUtil.formatStrLocaleSafe("%d/blocked", Long.valueOf(blockUserMethod$Params.A01)), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
