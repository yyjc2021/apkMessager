package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class Gg6 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "GetBlockedPeopleServiceHandler";
    public C34917GhW A00;
    public InterfaceC12750aj A01;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        C0OO.A02("GetBlockedPeople".equals(str), AbstractC10760Rg.A0Z("Unknown type ", str));
        return OperationResult.A07((ArrayList) ((C1UK) this.A01.get()).A06(CallerContext.A06(Gg6.class), this.A00, null));
    }
}
