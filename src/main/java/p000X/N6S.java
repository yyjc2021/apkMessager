package p000X;

import android.content.Context;
import android.os.Build;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N6S {
    public static final String A00(Context context) {
        C24750yX.A0G(context, 0);
        if (C24750yX.areEqual(AbstractC36437HSs.A15(), Thread.currentThread())) {
            throw AnonymousClass001.A0P("This method invokes IO and should not be called on the UI thread.");
        }
        O0I o0i = new O0I();
        o0i.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HashMap mapCjV = o0i.CjV();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(C03S.A00(mapCjV.size()));
        Iterator itA10 = AnonymousClass001.A10(mapCjV);
        while (itA10.hasNext()) {
            Map.Entry entryA0z = AbstractC44810L6p.A0z(itA10);
            AbstractC93734aB.A1S(((InterfaceC50483OUu) entryA0z.getValue()).DF8(), entryA0z.getKey(), linkedHashMapA0s);
        }
        return linkedHashMapA0s.toString();
    }

    public static final String A01(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (AbstractC08530Ft.A00(context, AbstractC93724aA.A00(5)) == 0 || AbstractC08530Ft.A00(context, AbstractC93724aA.A00(1)) == 0) {
                return "Full access on Android 13 (API level 33) or higher";
            }
            if (i >= 34 && AbstractC08530Ft.A00(context, AbstractC22351AkC.A00(0)) == 0) {
                return "Partial access on Android 14 (API level 34) or higher";
            }
        }
        return AbstractC08530Ft.A00(context, "android.permission.READ_EXTERNAL_STORAGE") == 0 ? "Full access up to Android 12 (API level 32)" : "Access denied";
    }
}
