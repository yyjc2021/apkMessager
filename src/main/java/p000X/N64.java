package p000X;

import android.content.Context;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class N64 {
    public static final void A00(Context context, C0X0 c0x0, String str, String str2, Map map, Map map2, int i) {
        if (!str.equals(C46265LvH.A00.A00(32))) {
            C46106LqV c46106LqV = new C46106LqV(null, null, str, str2, C3K5.A01(map), map2, 719983200, false);
            C44827L7j c44827L7j = (C44827L7j) AbstractC272018e.A05(131714);
            if (Integer.valueOf(i).equals(2)) {
                c44827L7j.A0A(context, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, c46106LqV, 85, 85);
                return;
            } else {
                c44827L7j.A0B(context, c46106LqV);
                return;
            }
        }
        HXU.A00(context);
        Object obj = map.get("client_view_model");
        Object obj2 = null;
        if (obj instanceof Map) {
            obj2 = obj;
        }
        Object obj3 = map.get("trigger");
        Object obj4 = null;
        if (obj3 instanceof Map) {
            obj4 = obj3;
        }
        Map mapA10 = AbstractC165637oT.A10("trigger", obj4, C18N.A17("client_view_model", obj2), C18N.A17("serialized_state", null), C18N.A17("session_id", null));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA10) < 0) {
            throw AnonymousClass001.A0P("Missing required params");
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC48943Ndn.A00);
        }
        new C48944Ndo(true, "com.bloks.www.bloks_screen.static.screen_query.frx_group_member_picker_screen", str2, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(context, new LFO(null, null, null, null, null, false), AbstractC40364JBh.A00(context, null, true));
    }
}
