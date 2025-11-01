package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.Calendar;

/* renamed from: X.FCl */
/* loaded from: classes7.dex */
public abstract class AbstractC32357FCl extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(65752);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        C24750yX.A0G(contextualFilter, 1);
        long j = Long.parseLong(contextualFilter._value);
        C273418w.A0G(this.A00);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        long jA07 = AbstractC93734aB.A07(jCurrentTimeMillis - calendar.getTimeInMillis());
        return this instanceof FDE ? ECH.A1Z((jA07 > j ? 1 : (jA07 == j ? 0 : -1))) : jA07 >= j;
    }
}
