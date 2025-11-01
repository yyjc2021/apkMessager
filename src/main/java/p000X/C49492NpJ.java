package p000X;

import com.facebook.auth.protocol.MsgrDeviceSharingFilterResult;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.NpJ */
/* loaded from: classes9.dex */
public final class C49492NpJ implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "MsgrDeviceSharingFilterMethod";
    public final C0M4 A01 = AbstractC44811L6q.A0F();
    public final C0M4 A00 = C271818c.A00(65570);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C46825MRp c46825MRp = (C46825MRp) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("user_id", c46825MRp.A02));
        arrayListA0t.add(new BasicNameValuePair("universe_name", c46825MRp.A01));
        arrayListA0t.add(new BasicNameValuePair("param_name", c46825MRp.A00));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A01)));
        String strA04 = ((C30841Pv) this.A00.get()).A04(C1QL.A2Z);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        AbstractC44810L6p.A1F(c864640tA0G, "msgr_device_sharing_filter");
        ECH.A1H(c864640tA0G, "msgr_device_sharing_filter", arrayListA0t);
        return c864640tA0G.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0013  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        boolean z;
        AbstractC38141kx abstractC38141kxA0G = ECG.A0h(c867842a).A0G("is_passed");
        if (abstractC38141kxA0G != null) {
            z = abstractC38141kxA0G.A0R();
        }
        MsgrDeviceSharingFilterResult msgrDeviceSharingFilterResult = new MsgrDeviceSharingFilterResult();
        msgrDeviceSharingFilterResult.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return msgrDeviceSharingFilterResult;
    }
}
