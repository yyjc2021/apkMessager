package p000X;

import java.util.Map;

/* renamed from: X.80o, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C80o implements InterfaceC22083AfQ {
    @Override // p000X.InterfaceC22083AfQ
    public String BBT() {
        return "MIN_LENGTH_CHECK";
    }

    @Override // p000X.InterfaceC22083AfQ
    public boolean D91(Map map) throws NumberFormatException {
        String strA0c = AnonymousClass001.A0c("text", map);
        String strA0c2 = AnonymousClass001.A0c("minLen", map);
        if (strA0c2 == null) {
            strA0c2 = "3";
        }
        int i = Integer.parseInt(strA0c2);
        if (strA0c == null) {
            strA0c = "";
        }
        return strA0c.length() > i;
    }
}
