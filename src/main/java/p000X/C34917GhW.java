package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.blocking.api.BlockedPerson;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhW */
/* loaded from: classes7.dex */
public final class C34917GhW implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetBlockedPeopleMethod";
    public final C47P A00 = (C47P) C272118f.A01(98421);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("fields", StringFormatUtil.formatStrLocaleSafe("%1$s,%2$s,%3$s,%4$s,%5$s", "fbid", "name", "block_type", "block_time", "username")));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("show_block_suggestions", "true"), arrayListA0t);
        c864640tA0M.A0D = "getBlockedPeople";
        c864640tA0M.A0E = "GET";
        ECH.A1H(c864640tA0M, "me/blocked", arrayListA0t);
        c864640tA0M.A02();
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0G = ECG.A0h(c867842a).A0G("data");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (abstractC38141kxA0G == null) {
            C18960nH.A02(C34917GhW.class, "Missing data node in response");
        } else {
            if (!abstractC38141kxA0G.A0U()) {
                C18960nH.A0B(C34917GhW.class, "Unexpected type of json type: %s", abstractC38141kxA0G.A0I());
                return arrayListA0t;
            }
            Iterator it = abstractC38141kxA0G.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(this.A00.A0M((AbstractC38141kx) it.next(), BlockedPerson.class));
            }
        }
        return arrayListA0t;
    }
}
