package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QYN {
    public static final QYN A01 = new QYN();
    public final Map A00 = AnonymousClass001.A0w();

    public synchronized void A00(Map values) {
        Iterator itA12 = AnonymousClass001.A12(values);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            AbstractC52736PsU abstractC52736PsU = (AbstractC52736PsU) entryA13.getValue();
            Map map = this.A00;
            if (!map.containsKey(strA0j)) {
                map.put(strA0j, abstractC52736PsU);
            } else if (!((AbstractC52736PsU) map.get(strA0j)).equals(abstractC52736PsU)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Parameters object with name ");
                sbA0k.append(strA0j);
                sbA0k.append(" already exists (");
                sbA0k.append(map.get(strA0j));
                throw AbstractC50865Og0.A14(abstractC52736PsU, "), cannot insert ", sbA0k);
            }
        }
    }
}
