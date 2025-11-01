package p000X;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GJZ {
    public static final GJZ A00 = new GJZ();

    public final void A00(Context context, String str, HashMap map) {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        C24750yX.A0G(context, 1);
        if (AbstractC31971Xk.A00(context)) {
            return;
        }
        C272118f.A01(67762);
        if (str.equals("1746996535850441")) {
            interfaceC90164IoA08 = C1CO.A08();
            j = 36321052383397057L;
        } else {
            if (!str.equals(AbstractC22351AkC.A00(221))) {
                return;
            }
            interfaceC90164IoA08 = C1CO.A08();
            j = 36321052383462594L;
        }
        if (C18N.A1X(interfaceC90164IoA08, j)) {
            C21L c21l = (C21L) C272118f.A01(65995);
            if (map == null) {
                c21l.A04(context, str);
                return;
            }
            C32650FTk c32650FTk = new C32650FTk();
            c32650FTk.A00 = map;
            c21l.A03(context, c32650FTk, str);
        }
    }
}
