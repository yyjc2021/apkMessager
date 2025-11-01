package p000X;

import android.content.Context;
import java.util.Map;

/* renamed from: X.MXf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46941MXf {
    public OXG A00;
    public String A01;
    public Map A02;
    public Map A03;

    public final void A00(Context context, InterfaceC44480KxM interfaceC44480KxM) {
        boolean zA0V = C24750yX.A0V(context, interfaceC44480KxM);
        String str = this.A01;
        Map mapA0E = this.A03;
        Mt3 mt3 = new Mt3(context, this, interfaceC44480KxM);
        C24750yX.A0G(str, zA0V ? 1 : 0);
        if (!(interfaceC44480KxM instanceof AbstractC36523HXa)) {
            throw AnonymousClass001.A0L("Host instance must be an instance of MSGBloksHost");
        }
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        ((LEM) C272118f.A01(131715)).A02(context, AbstractC93764aE.A08(context), new C49035NfR(mt3), new LEO(str, mapA0E, zA0V));
    }
}
