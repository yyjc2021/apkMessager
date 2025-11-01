package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public abstract class HXj {
    public static Object A00(InterfaceC44583Kz3 interfaceC44583Kz3) {
        Integer numCgt = interfaceC44583Kz3.Cgt();
        if (numCgt == C0RG.A0C) {
            return A01(interfaceC44583Kz3);
        }
        if (numCgt == C0RG.A00) {
            ArrayList arrayList = new ArrayList();
            while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                arrayList.add(A00(interfaceC44583Kz3));
            }
            return arrayList;
        }
        if (numCgt == C0RG.A1O) {
            return null;
        }
        if (numCgt == C0RG.A1G) {
            return Boolean.valueOf(interfaceC44583Kz3.Cgu().AC8());
        }
        if (numCgt == C0RG.A15) {
            Number numberBmv = interfaceC44583Kz3.Cgu().Bmv();
            return numberBmv instanceof Long ? Long.valueOf(numberBmv.longValue()) : Double.valueOf(numberBmv.doubleValue());
        }
        if (numCgt == C0RG.A0j) {
            return interfaceC44583Kz3.Cgu().DDh();
        }
        if (numCgt == C0RG.A0u) {
            return AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
        }
        throw C18O.A0W("unsupported token type ", AbstractC69153Eo.A00(numCgt));
    }

    public static HashMap A01(InterfaceC44583Kz3 interfaceC44583Kz3) {
        if (interfaceC44583Kz3.Cgt() != C0RG.A0C) {
            return null;
        }
        HashMap map = new HashMap();
        while (interfaceC44583Kz3.BlV() != C0RG.A0N) {
            String strCgs = interfaceC44583Kz3.Cgs();
            interfaceC44583Kz3.BlV();
            map.put(strCgs, A00(interfaceC44583Kz3));
        }
        return map;
    }

    public static HashMap A02(String str) {
        if (str == null || str.equals(StrictModeDI.empty)) {
            return null;
        }
        try {
            return A01(AbstractC36439HSu.A0g(str));
        } catch (Exception e) {
            throw C18N.A0r("Failed to parse consumed params", e);
        }
    }
}
