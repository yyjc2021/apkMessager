package p000X;

import com.facebook.messaging.montage.model.MontageCard;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class G86 {
    public final C0WC A00 = AbstractC07270Ab.A00(C05A.A0E());

    public void A00(MontageCard montageCard) {
        Object value;
        LinkedHashMap linkedHashMapA04;
        C0WC c0wc = this.A00;
        do {
            value = c0wc.getValue();
            linkedHashMapA04 = C05A.A04((Map) value);
            String str = montageCard.A0K;
            if (str == null) {
                str = "";
            }
            linkedHashMapA04.put(str, montageCard);
        } while (!c0wc.AH4(value, linkedHashMapA04));
    }
}
