package p000X;

import java.util.Map;

/* renamed from: X.3K6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3K6 {
    public static final QIX A00(InterfaceC83863v3 interfaceC83863v3) {
        String strA0c;
        Map mapAYu;
        C24750yX.A0G(interfaceC83863v3, 0);
        String strAYw = interfaceC83863v3.AYw();
        if (strAYw == null) {
            strAYw = "";
        }
        String strA00 = C03T.A00(interfaceC83863v3.getClass());
        C24750yX.A0C(strA00);
        if (!(interfaceC83863v3 instanceof InterfaceC83873v4) || (mapAYu = ((InterfaceC83873v4) interfaceC83863v3).AYu()) == null) {
            strA0c = null;
        } else {
            try {
                strA0c = AnonymousClass001.A0c("dest_module_uri", mapAYu);
            } catch (ClassCastException e) {
                C18960nH.A05(C3K6.class, "fail to parse uri", e);
            }
        }
        C24750yX.A0F(strAYw);
        C24750yX.A0G(strAYw, 0);
        return new QIX(strAYw, strA00, strA0c);
    }
}
