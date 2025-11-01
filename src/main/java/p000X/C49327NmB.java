package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import redex.C$StoreFenceHelper;

/* renamed from: X.NmB */
/* loaded from: classes9.dex */
public final class C49327NmB implements C4G0, CallerContextable {
    public static final CallerContext A03 = CallerContext.A06(C49327NmB.class);
    public static final String __redex_internal_original_name = "MessagingInvitesServiceHandler";
    public Context A00;
    public C1UK A01;
    public NpU A02;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        if (!c1nl.A06.equals("messenger_invites")) {
            return OperationResult.A02(EnumC37701k2.ORCA_SERVICE_UNKNOWN_OPERATION);
        }
        Bundle bundle = c1nl.A00;
        String string = bundle.getString("invite_token");
        boolean z = bundle.getBoolean("is_new_install");
        C46798MQl c46798MQl = new C46798MQl();
        c46798MQl.A00 = string;
        c46798MQl.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1UK c1uk = this.A01;
        return OperationResult.A05(AbstractC44810L6p.A0c(A03, this.A02, c1uk, c46798MQl));
    }
}
