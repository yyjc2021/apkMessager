package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.GgA */
/* loaded from: classes7.dex */
public final class C34833GgA implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "SecuredActionServiceHandler";
    public final C34916GhV A01 = (C34916GhV) AbstractC272018e.A05(101001);
    public final C49512Npl A00 = (C49512Npl) AbstractC272018e.A05(100967);

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        InterfaceC93664a3 interfaceC93664a3;
        Object objA06;
        Bundle bundle = c1nl.A00;
        String str = c1nl.A06;
        boolean zEquals = C18M.A00(2103).equals(str);
        if (zEquals) {
            interfaceC93664a3 = null;
        } else {
            Class cls = (Class) bundle.getSerializable("api_method_class");
            if (cls == null) {
                return new OperationResult(new FQM());
            }
            interfaceC93664a3 = (InterfaceC93664a3) cls.newInstance();
            if (interfaceC93664a3 == null) {
                return new OperationResult(new FQM());
            }
        }
        if (C18M.A00(2104).equals(str)) {
            objA06 = ((C1UK) ECG.A0q()).A06(CallerContext.A06(C34833GgA.class), interfaceC93664a3, bundle.getParcelable("request_params"));
        } else {
            if (!C18M.A00(2105).equals(str)) {
                if (!zEquals) {
                    throw AbstractC10760Rg.A04(AbstractC44809L6o.A00(161), str);
                }
                return OperationResult.A05(((C1UK) ECG.A0q()).A06(CallerContext.A06(C34833GgA.class), this.A00, Long.valueOf(bundle.getLong(AbstractC93724aA.A00(416)))));
            }
            objA06 = ((C1UK) ECG.A0q()).A06(CallerContext.A06(C34833GgA.class), this.A01, bundle.getParcelable("challenge_params"));
        }
        return objA06 instanceof Boolean ? OperationResult.A00 : OperationResult.A05(objA06);
    }
}
