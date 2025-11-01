package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0Gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08680Gl {
    public final String A00;
    public final Map A01;

    public final void A00(InterfaceC16420iF interfaceC16420iF) {
        C24750yX.A0G(interfaceC16420iF, 0);
        interfaceC16420iF.Bia("startReason", this.A00);
        Iterator it = this.A01.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            if (value instanceof Long) {
                interfaceC16420iF.Bie(strA0j, AnonymousClass001.A07(value));
            } else if (value instanceof Boolean) {
                interfaceC16420iF.Big(strA0j, AnonymousClass001.A1U(value));
            } else if (value instanceof String) {
                interfaceC16420iF.Bif(strA0j, (String) value);
            } else {
                C18960nH.A0E("StartReason", AbstractC10760Rg.A0Z("Unsupported type for extra annotation: ", strA0j));
            }
        }
    }

    public C08680Gl(String str, Map map) {
        this.A00 = str;
        this.A01 = map;
    }
}
