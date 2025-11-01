package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QRk {
    public boolean A00;
    public final HashMap A01 = AnonymousClass001.A0w();
    public final C06E A02 = new C06E(30);

    public final synchronized void A00() {
        this.A00 = false;
        this.A01.clear();
        this.A02.clear();
    }

    public final synchronized void A01(int i) {
        C06E c06e = this.A02;
        if (c06e.size() >= 30) {
            c06e.removeFirst();
        }
        AnonymousClass001.A1J(c06e, i);
    }

    public final synchronized void A02(int i) {
        this.A01.put("participantCountWhenStart", Integer.valueOf(i));
    }

    public final synchronized void A03(String str) {
        HashMap map = this.A01;
        Integer num = (Integer) map.get(str);
        AnonymousClass001.A1E(str, map, (num != null ? num.intValue() : 0) + 1);
    }

    public final synchronized void A04(Map map) {
        AbstractC93734aB.A1S(this.A02, "participantCountHistory", map);
        Iterator itA10 = AnonymousClass001.A10(this.A01);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            ECG.A1T(entryA13.getKey(), map, AbstractC50864Ofz.A0F(entryA13));
        }
    }
}
