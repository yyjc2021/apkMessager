package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.CuW */
/* loaded from: classes6.dex */
public final class C27409CuW {
    @NeverInline
    public final void A00(View view, FbUserSession fbUserSession, C113365Tm c113365Tm) {
        AbstractC93764aE.A13(view, c113365Tm, fbUserSession);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        if (interfaceC875145mA00.Baj() && c113365Tm.A00(fbUserSession)) {
            interfaceC875145mA00.DA6(new B49(), C0RG.A0u, "disappearing_message_nux_fragment");
        }
    }
}
