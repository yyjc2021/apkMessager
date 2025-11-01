package p000X;

import androidx.lifecycle.LiveData;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Jbs */
/* loaded from: classes8.dex */
public abstract class AbstractC41083Jbs {
    public static final Object A00(LiveData liveData, C479229a c479229a) {
        return A01(liveData, c479229a, new C36442HSy(liveData, 8), new Object[AbstractC93744aC.A1W(liveData)]);
    }

    public static final Object A01(LiveData liveData, C479229a c479229a, Function0 function0, Object[] objArr) {
        C24750yX.A0G(liveData, 1);
        InterfaceC88454Ae interfaceC88454Ae = C20Q.A00;
        C24750yX.A0G(interfaceC88454Ae, 1);
        C45111yW c45111yW = c479229a.A06.A07;
        Object objAjN = c45111yW == null ? interfaceC88454Ae.AjN() : c45111yW.A00(interfaceC88454Ae);
        if (objAjN == null) {
            throw AnonymousClass001.A0P("There is no lifecycle owner. Make you created your LithoView with an AOSPLithoVisibilityEventsController.");
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, new C36442HSy(function0, 9));
        C2JI.A00(c479229a, new L8D(14, objAjN, liveData, c2jgA00), new Object[]{objAjN, objArr});
        return c2jgA00.A00();
    }
}
