package p000X;

import com.facebook.account.twofac.protocol.CheckApprovedMachineMethod$Result;
import com.facebook.account.twofac.protocol.CheckApprovedMachineParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NoT */
/* loaded from: classes9.dex */
public final class C49449NoT implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "CheckApprovedMachineMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        CheckApprovedMachineParams checkApprovedMachineParams = (CheckApprovedMachineParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("u", String.valueOf(checkApprovedMachineParams.A00)));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("m", checkApprovedMachineParams.A01), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, "checkApprovedMachine");
        c864640tA0M.A0F = "check_approved_machine";
        c864640tA0M.A0J = arrayListA0t;
        c864640tA0M.A02();
        c864640tA0M.A06 = C0RG.A0C;
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(CheckApprovedMachineMethod$Result.class);
    }
}
