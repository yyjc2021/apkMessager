package p000X;

import android.database.SQLException;

/* renamed from: X.4ru */
/* loaded from: classes4.dex */
public abstract class AbstractC103134ru {
    public static final void A00(InterfaceC50857OfT interfaceC50857OfT, String str) {
        C24750yX.A0G(interfaceC50857OfT, 0);
        C24750yX.A0G(str, 1);
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(str);
        try {
            interfaceC44831L7oCiQ.DD4();
            interfaceC44831L7oCiQ.close();
        } finally {
        }
    }

    public static final void A01(String str) {
        A02(str, 21);
        throw C0RU.createAndThrow();
    }

    public static final void A02(String str, int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC93764aE.A18(AbstractC44809L6o.A00(227), sbA0k, i);
        if (str != null) {
            AbstractC93764aE.A17(", message: ", str, sbA0k);
        }
        throw new SQLException(sbA0k.toString());
    }
}
