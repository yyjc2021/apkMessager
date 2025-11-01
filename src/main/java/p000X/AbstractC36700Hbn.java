package p000X;

/* renamed from: X.Hbn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36700Hbn {
    public static C40748JQs A00(C36529HXg c36529HXg, InterfaceC44583Kz3 interfaceC44583Kz3, String str) {
        C36529HXg c36529HXg2 = new C36529HXg(c36529HXg);
        C40748JQs c40748JQs = new C40748JQs();
        if (interfaceC44583Kz3.Cgt() != C0RG.A0C) {
            interfaceC44583Kz3.DB9();
            c40748JQs = null;
        } else {
            while (interfaceC44583Kz3.BlV() != C0RG.A0N) {
                String strCgs = interfaceC44583Kz3.Cgs();
                boolean z = AbstractC36527HXe.A00(strCgs) >= 32;
                interfaceC44583Kz3.BlV();
                if (!z) {
                    if ("id".equals(strCgs)) {
                        c40748JQs.A01 = interfaceC44583Kz3.Cgu().BZc() ? null : interfaceC44583Kz3.Cgu().DDh();
                    } else if ("payload".equals(strCgs)) {
                        c40748JQs.A00 = AbstractC36528HXf.A00(c36529HXg2, interfaceC44583Kz3);
                    }
                }
                interfaceC44583Kz3.DB9();
            }
        }
        if (str != null) {
            AbstractC11850Vz.A06(c36529HXg2.A03, new String[]{str, c40748JQs.A01});
        }
        return c40748JQs;
    }
}
