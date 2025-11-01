package p000X;

import com.facebook.errorreporting.field.ReportFieldBase;

/* renamed from: X.0ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21630ry {
    public void A00(ReportFieldBase reportFieldBase) {
        synchronized (C20100pG.class) {
        }
        C20100pG.A00().A02(reportFieldBase.name);
    }

    public void A01(ReportFieldBase reportFieldBase, String str) {
        synchronized (C20100pG.class) {
        }
        C20100pG.A00().A03(reportFieldBase.name, str);
    }

    public void A02(ReportFieldBase reportFieldBase, final InterfaceC12750aj interfaceC12750aj) {
        synchronized (C20100pG.class) {
        }
        final C20100pG c20100pGA00 = C20100pG.A00();
        String str = reportFieldBase.name;
        InterfaceC14010cr interfaceC14010cr = new InterfaceC14010cr() { // from class: X.0pF
            @Override // p000X.InterfaceC14010cr
            public String AiE() {
                return InterfaceC12750aj.A00(interfaceC12750aj);
            }
        };
        if (!C20100pG.A05.containsKey(str) || str.equals("mobileconfig_canary")) {
            return;
        }
        synchronized (c20100pGA00.A01) {
            c20100pGA00.A02.put(str, interfaceC14010cr);
            C22540tY c22540tY = c20100pGA00.A00;
            if (c22540tY != null) {
                c22540tY.A00();
            }
        }
    }
}
