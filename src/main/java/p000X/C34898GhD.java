package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.service.model.AddAdminsToGroupParams;
import com.facebook.messaging.service.model.AddAdminsToGroupResult;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.GhD */
/* loaded from: classes7.dex */
public final class C34898GhD implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AddAdminsToGroupMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AddAdminsToGroupParams addAdminsToGroupParams = (AddAdminsToGroupParams) obj;
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("t_%d/admins", AbstractC165617oR.A0j(addAdminsToGroupParams.A00));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = addAdminsToGroupParams.A01.iterator();
        while (it.hasNext()) {
            builder.add((Object) ((UserKey) it.next()).f3830id);
        }
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("admin_ids", builder.build().toString()), arrayListA0t);
        ECF.A1P(c864640tA0M, "addAdminsToGroup");
        return ECK.A0L(c864640tA0M, strLocaleSafe, arrayListA0t);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001a  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        boolean z;
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        if (abstractC38141kxA0h.A0d("success")) {
            AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0h.A0G("success");
            AnonymousClass066.A00(abstractC38141kxA0G);
            z = abstractC38141kxA0G.A0R();
        }
        AddAdminsToGroupResult addAdminsToGroupResult = new AddAdminsToGroupResult();
        addAdminsToGroupResult.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return addAdminsToGroupResult;
    }
}
