package p000X;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract /* synthetic */ class TSU {
    public static int A00(InterfaceC60176UCg interfaceC60176UCg, InterfaceC60140UAg interfaceC60140UAg, List list, int i) {
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC60139UAf interfaceC60139UAfA0Z = AbstractC56225RyY.A0Z(list, i2);
            Integer num = C0RG.A01;
            arrayListA0r.add(new C58690Tb2(interfaceC60139UAfA0Z, num, num));
        }
        return interfaceC60140UAg.Bjs(InterfaceC60176UCg.A00(interfaceC60176UCg), arrayListA0r, TVn.A04(i)).getHeight();
    }

    public static int A01(InterfaceC60176UCg interfaceC60176UCg, InterfaceC60140UAg interfaceC60140UAg, List list, int i) {
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayListA0r.add(new C58690Tb2(AbstractC56225RyY.A0Z(list, i2), C0RG.A01, C0RG.A00));
        }
        return interfaceC60140UAg.Bjs(InterfaceC60176UCg.A00(interfaceC60176UCg), arrayListA0r, TVn.A03(i)).getWidth();
    }

    public static int A02(InterfaceC60176UCg interfaceC60176UCg, InterfaceC60140UAg interfaceC60140UAg, List list, int i) {
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayListA0r.add(new C58690Tb2(AbstractC56225RyY.A0Z(list, i2), C0RG.A00, C0RG.A01));
        }
        return interfaceC60140UAg.Bjs(InterfaceC60176UCg.A00(interfaceC60176UCg), arrayListA0r, TVn.A04(i)).getHeight();
    }

    public static int A03(InterfaceC60176UCg interfaceC60176UCg, InterfaceC60140UAg interfaceC60140UAg, List list, int i) {
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC60139UAf interfaceC60139UAfA0Z = AbstractC56225RyY.A0Z(list, i2);
            Integer num = C0RG.A00;
            arrayListA0r.add(new C58690Tb2(interfaceC60139UAfA0Z, num, num));
        }
        return interfaceC60140UAg.Bjs(InterfaceC60176UCg.A00(interfaceC60176UCg), arrayListA0r, TVn.A03(i)).getWidth();
    }
}
