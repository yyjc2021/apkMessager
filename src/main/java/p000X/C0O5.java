package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.0O5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0O5 implements InterfaceC09600Lq {
    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        return AnonymousClass001.A0v(Collections.singletonList(new IntentFilter("android.intent.action.BATTERY_CHANGED")));
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        InterfaceC21340rU interfaceC21340rU;
        C19740oc c19740oc = C0O4.A01;
        EnumC22360tE enumC22360tE = EnumC22360tE.A0P;
        synchronized (c19740oc.A03) {
            Iterator it = c19740oc.A07.iterator();
            while (true) {
                if (!it.hasNext()) {
                    interfaceC21340rU = null;
                    break;
                }
                interfaceC21340rU = (InterfaceC21340rU) it.next();
                if (C04I.class.isInstance(interfaceC21340rU) && interfaceC21340rU.getName() == enumC22360tE) {
                    break;
                }
            }
        }
        C04I c04i = (C04I) interfaceC21340rU;
        if (c04i != null) {
            c04i.A00();
        }
    }
}
