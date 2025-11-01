package p000X;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;

/* renamed from: X.NMr */
/* loaded from: classes9.dex */
public abstract class AbstractC48715NMr {
    public static final MKL A00 = MKL.ANDROID;

    public static final void A00(MGn mGn, String str, Map map) {
        String strName;
        Integer numA01 = N6C.A01(mGn);
        String strA01 = numA01 != null ? AbstractC157537aC.A01(numA01) : null;
        String str2 = "";
        if (strA01 == null) {
            strA01 = "";
        }
        String strA00 = AbstractC93724aA.A00(504);
        if (mGn != null && (strName = mGn.name()) != null) {
            str2 = strName;
        }
        map.put(MJX.A07.value, AbstractC10760Rg.A12(strA01, strA00, str2, AbstractC93724aA.A00(505), str));
        map.put(MJX.A06.value, numA01 != null ? Integer.valueOf(AbstractC157537aC.A00(numA01)).toString() : null);
    }

    public static final void A01(InterfaceC50513OWf interfaceC50513OWf, Map map) {
        A00(interfaceC50513OWf.BAn(), interfaceC50513OWf.Aip(), map);
    }

    public static final void A02(Throwable th, Map map) {
        if (th != null) {
            map.put(MJX.A0X.value, th.getMessage());
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            AbstractC93734aB.A1S(stringWriter, MJX.A08.value, map);
        }
    }
}
