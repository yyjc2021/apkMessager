package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class FCW extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(99046);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        int i;
        C24750yX.A0G(contextualFilter, 1);
        Map<String, String> map = contextualFilter.extraData;
        String str = map.get("timeframe");
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long j = Long.parseLong(str);
        String str2 = map.get("min_refreshes");
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i2 = Integer.parseInt(str2);
        C34059G2k c34059G2k = (C34059G2k) C273418w.A0D(this.A00);
        c34059G2k.A00.A01();
        long j2 = j * 1000;
        long jNow = c34059G2k.A01.now();
        List list = c34059G2k.A02;
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i = 0;
                break;
            }
            if (jNow - ECI.A08(list, i3) <= j2) {
                i = size - i3;
                break;
            }
            i3++;
        }
        return i >= i2;
    }
}
