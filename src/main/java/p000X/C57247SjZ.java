package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.SjZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57247SjZ {
    public Map A00;
    public Map A01;

    public void A00(C56479S9r c56479S9r, int i) {
        C18N.A1N(c56479S9r, this.A01, i);
        Map map = this.A00;
        if (map.containsKey(c56479S9r)) {
            Iterator it = ((List) map.get(c56479S9r)).iterator();
            while (it.hasNext()) {
                ((InterfaceC60211UDq) it.next()).D64(i);
            }
        }
    }
}
