package p000X;

import com.fbpay.w3c.security.SecurityProviderEphemeral;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Mx2 */
/* loaded from: classes9.dex */
public final class C48237Mx2 {
    public final Object A00(Function1 function1, boolean z) {
        Object objInvoke;
        SecurityProviderEphemeral.A01 = z;
        Object objInvoke2 = SecurityProviderEphemeral.A00.invoke();
        C46768MPa c46768MPa = (C46768MPa) objInvoke2;
        try {
            synchronized (objInvoke2) {
                objInvoke = function1.invoke(c46768MPa.A00);
            }
            synchronized (objInvoke2) {
                if (!SecurityProviderEphemeral.A01) {
                    C48460N6a.A00().deleteEntry(c46768MPa.A00.A00);
                }
            }
            return objInvoke;
        } catch (Throwable th) {
            synchronized (objInvoke2) {
                if (!SecurityProviderEphemeral.A01) {
                    C48460N6a.A00().deleteEntry(c46768MPa.A00.A00);
                }
                throw th;
            }
        }
    }
}
