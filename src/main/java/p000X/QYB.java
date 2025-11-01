package p000X;

import android.content.Context;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class QYB {
    public static final QYB A00 = new QYB();

    public final C52886Pv8 A00(Context context, QWL qwl, InterfaceC55936Rsn interfaceC55936Rsn) {
        Object[] objArrCopyOf = {new R7J(2)};
        if (interfaceC55936Rsn != null) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, 2);
            objArrCopyOf[1] = interfaceC55936Rsn;
        }
        return C53699QXz.A00.A00(AbstractC22353AkE.A08(context), qwl, (InterfaceC55936Rsn[]) Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }
}
