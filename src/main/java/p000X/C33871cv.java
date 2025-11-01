package p000X;

import android.content.Context;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33871cv {
    public final ArrayList A00 = new ArrayList();

    public void A00(Context context) {
        if (context != null) {
            ArrayList arrayList = this.A00;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC90544Kl interfaceC90544Kl = (InterfaceC90544Kl) ((Reference) it.next()).get();
                if (interfaceC90544Kl != null) {
                    interfaceC90544Kl.Cxp(context);
                }
            }
            arrayList.clear();
        }
    }
}
