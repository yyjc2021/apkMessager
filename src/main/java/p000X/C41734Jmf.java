package p000X;

import com.facebook.messaging.photos.editing.layer.Layer;
import java.util.List;

/* renamed from: X.Jmf */
/* loaded from: classes8.dex */
public final class C41734Jmf {
    public final List A00 = AnonymousClass001.A0t();

    public static void A00(Layer layer, Object obj) {
        layer.A0K.A03(obj);
    }

    public final void A01(InterfaceC44303KuO interfaceC44303KuO) {
        C24750yX.A0G(interfaceC44303KuO, 0);
        List list = this.A00;
        synchronized (list) {
            if (list.contains(interfaceC44303KuO)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Observer ");
                sbA0k.append(interfaceC44303KuO);
                throw AnonymousClass001.A0Q(" is already registered.", sbA0k);
            }
            list.add(interfaceC44303KuO);
        }
    }

    public final void A02(InterfaceC44303KuO interfaceC44303KuO) {
        C24750yX.A0G(interfaceC44303KuO, 0);
        List list = this.A00;
        synchronized (list) {
            if (list.indexOf(interfaceC44303KuO) == -1) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Observer ");
                sbA0k.append(interfaceC44303KuO);
                throw AnonymousClass001.A0Q(" was not registered.", sbA0k);
            }
            list.remove(interfaceC44303KuO);
        }
    }

    public final void A03(Object obj) {
        List list = this.A00;
        synchronized (list) {
            int iA05 = AnonymousClass001.A05(list);
            if (iA05 >= 0) {
                while (true) {
                    int i = iA05 - 1;
                    ((InterfaceC44303KuO) list.get(iA05)).CcJ(obj);
                    if (i < 0) {
                        break;
                    } else {
                        iA05 = i;
                    }
                }
            }
        }
    }
}
