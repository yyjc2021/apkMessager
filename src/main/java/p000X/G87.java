package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class G87 {
    public final C273418w A00 = C273518x.A00(81945);

    public void A00(String str) {
        Object value;
        LinkedHashMap linkedHashMapA04;
        C24750yX.A0G(str, 0);
        C0WC c0wc = ((G86) C273418w.A0D(this.A00)).A00;
        do {
            value = c0wc.getValue();
            linkedHashMapA04 = C05A.A04((Map) value);
            linkedHashMapA04.remove(str);
        } while (!c0wc.AH4(value, linkedHashMapA04));
    }
}
