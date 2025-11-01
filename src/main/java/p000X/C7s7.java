package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.7s7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7s7 implements InterfaceC22050Aem {
    public static final C7s7 A00 = new C7s7();

    @Override // p000X.InterfaceC22050Aem
    public int CsF(Resources resources, FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C131006Ej c131006Ej;
        HeterogeneousMap heterogeneousMap;
        C6Eh c6Eh;
        Integer num;
        C24750yX.A0G(resources, 1);
        if (interfaceC21908AcS == null || (c131006Ej = ((C131016Ek) interfaceC21908AcS).A01) == null || (heterogeneousMap = c131006Ej.A01) == null || (c6Eh = (C6Eh) heterogeneousMap.A00(C6Eh.A01)) == null || (num = c6Eh.A00) == null || num == C0RG.A0C) {
            return C27L.A00(72.0f * resources.getDisplayMetrics().density);
        }
        return 0;
    }
}
