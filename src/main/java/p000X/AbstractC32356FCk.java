package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: X.FCk */
/* loaded from: classes7.dex */
public abstract class AbstractC32356FCk extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(65752);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        C24750yX.A0G(contextualFilter, 1);
        C273418w.A0G(this.A00);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.set(1970, 0, 1, 0, 0, 0);
        long j = jCurrentTimeMillis;
        while (j > 2147483647L) {
            calendar.add(14, Integer.MAX_VALUE);
            j -= 2147483647L;
        }
        calendar.add(14, (int) j);
        long offset = jCurrentTimeMillis + r17.getOffset(calendar.get(0), calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(7), calendar.get(14) + (calendar.get(13) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + (calendar.get(12) * 60 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + (calendar.get(11) * 60 * 60 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        long j2 = Long.parseLong(contextualFilter._value);
        return this instanceof FDC ? ECH.A1Z((offset > j2 ? 1 : (offset == j2 ? 0 : -1))) : C18O.A1T((offset > j2 ? 1 : (offset == j2 ? 0 : -1)));
    }
}
