package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.Nm4 */
/* loaded from: classes9.dex */
public final class C49322Nm4 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "ZeroGraphRequestHandler";
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        if (str.equals(C18M.A00(447))) {
            String str2 = (String) ((C1UK) this.A05.get()).A05(CallerContext.A06(C49322Nm4.class), AbstractC44810L6p.A0F(this.A04), new C863740i(), null);
            if (str2 != null) {
                return new OperationResult(str2, null);
            }
        } else {
            C09E c09eA01 = C09D.A01(__redex_internal_original_name, AbstractC10760Rg.A0Z("invalid type: ", str));
            c09eA01.A00 = 1;
            C18N.A0I(this.A03).DBH(new C09D(c09eA01));
        }
        return OperationResult.A02(EnumC37701k2.API_ERROR);
    }
}
