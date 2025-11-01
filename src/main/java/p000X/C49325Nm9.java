package p000X;

import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.Nm9 */
/* loaded from: classes9.dex */
public final class C49325Nm9 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "TessaServiceHandler";
    public final NpA A00 = (NpA) AbstractC272018e.A05(131966);
    public final C49475Nov A01 = (C49475Nov) AbstractC272018e.A05(131965);

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        Parcelable parcelable;
        C1UK c1ukA0W;
        InterfaceC93664a3 interfaceC93664a3;
        String str = c1nl.A06;
        if (C18M.A00(537).equals(str)) {
            parcelable = c1nl.A00.getParcelable(AbstractC36434HSp.A00(414));
            c1ukA0W = AbstractC44812L6r.A0W();
            interfaceC93664a3 = this.A00;
        } else {
            if (!C18M.A00(538).equals(str)) {
                C18960nH.A0P(AbstractC36434HSp.A00(248), "%s: Unknown Operation Type: %s", AnonymousClass001.A0X(this), str);
                return OperationResult.A02(EnumC37701k2.OTHER);
            }
            parcelable = c1nl.A00.getParcelable(AbstractC36434HSp.A00(415));
            c1ukA0W = AbstractC44812L6r.A0W();
            interfaceC93664a3 = this.A01;
        }
        c1ukA0W.A06(CallerContext.A06(C49325Nm9.class), interfaceC93664a3, parcelable);
        return OperationResult.A00;
    }
}
