package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NmE implements C4G0, CallerContextable {
    public static final CallerContext A02 = CallerContext.A06(NmE.class);
    public static final String __redex_internal_original_name = "MessagingAuthServiceHandler";
    public final C1UK A00 = AbstractC44812L6r.A0W();
    public final C49494NpN A01 = (C49494NpN) AbstractC272018e.A05(131805);

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        if (!C18M.A00(434).equals(c1nl.A06)) {
            return OperationResult.A02(EnumC37701k2.ORCA_SERVICE_UNKNOWN_OPERATION);
        }
        Bundle bundle = c1nl.A00;
        String[] stringArray = bundle.getStringArray("user_ids");
        String[] stringArray2 = bundle.getStringArray("access_tokens");
        C46794MQf c46794MQf = new C46794MQf();
        c46794MQf.A01 = stringArray;
        c46794MQf.A00 = stringArray2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1UK c1uk = this.A00;
        return OperationResult.A05(AbstractC44810L6p.A0c(A02, this.A01, c1uk, c46794MQf));
    }
}
