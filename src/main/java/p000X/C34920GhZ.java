package p000X;

import com.facebook.messaging.service.model.AddMembersParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhZ */
/* loaded from: classes7.dex */
public final class C34920GhZ implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AddMembersMethod";
    public final GFn A00 = (GFn) C272118f.A01(99905);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AddMembersParams addMembersParams = (AddMembersParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C77173i9 c77173i9A00 = GFn.A00(addMembersParams.A01);
        arrayListA0t.add(new BasicNameValuePair("id", AbstractC10760Rg.A0W("t_", addMembersParams.A00.A0w())));
        arrayListA0t.add(new BasicNameValuePair("to", c77173i9A00.toString()));
        if (addMembersParams.A02) {
            arrayListA0t.add(new BasicNameValuePair("support_partial_success", ConstantsKt.CAMERA_ID_BACK));
        }
        return new C864740u(C0RG.A01, "addMembers", "POST", "/participants", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        if (((AddMembersParams) obj).A02) {
            return C0FA.A0E(c867842a.A01(), "added_participants");
        }
        return null;
    }
}
