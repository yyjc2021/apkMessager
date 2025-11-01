package p000X;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.NfR */
/* loaded from: classes9.dex */
public final class C49035NfR implements InterfaceC50507OVy {
    public final /* synthetic */ Mt3 A00;

    public C49035NfR(Mt3 mt3) {
        this.A00 = mt3;
    }

    @Override // p000X.InterfaceC50507OVy
    public void CY7(JT1 jt1) {
        Mt3 mt3 = this.A00;
        HashMap map = new HashMap(C05A.A0E());
        C46941MXf c46941MXf = mt3.A01;
        Map map2 = c46941MXf.A02;
        if (map2 != null) {
            map.putAll(map2);
        }
        Context context = mt3.A00;
        InterfaceC44480KxM interfaceC44480KxM = mt3.A02;
        if (jt1.A02 != null) {
            AbstractC36766Hcw.A02(context, jt1, interfaceC44480KxM, C44871L9k.A01, map);
        }
        OXG oxg = c46941MXf.A00;
        if (oxg != null) {
            oxg.onSuccess();
        }
    }

    @Override // p000X.InterfaceC50507OVy
    public void onFailure(Throwable th) {
        C46941MXf c46941MXf = this.A00.A01;
        AbstractC36971HgL.A00(null, "BKAsyncActionInvoker", AbstractC10760Rg.A0Z("Bloks Async Action Request Failed - ", c46941MXf.A01), th);
        OXG oxg = c46941MXf.A00;
        if (oxg != null) {
            oxg.onFailure(th);
        }
    }
}
