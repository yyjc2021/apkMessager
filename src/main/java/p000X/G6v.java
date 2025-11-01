package p000X;

import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class G6v {
    public final List A00(ClientDataSourceIdentifier clientDataSourceIdentifier, String str, List list) {
        C30246EEu c30246EEuA00;
        EL0 el0;
        C24750yX.A0G(list, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UBS ubs = (UBS) it.next();
            String strBAL = str == null ? ubs.B8T().BAL() : str;
            if (ubs instanceof C123255rC) {
                User user = ((C123255rC) ubs).A02;
                c30246EEuA00 = C30246EEu.A03(new RankingLoggingItem(ImmutableList.m410of(), strBAL, 1.0f), clientDataSourceIdentifier, ECF.A0t(user), user);
                el0 = EL0.A0L;
            } else {
                if (!(ubs instanceof C123125qv)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(AnonymousClass000.A00(55));
                    throw AnonymousClass001.A0L(AnonymousClass001.A0b(new C08O(ubs.getClass()), sbA0k));
                }
                C123125qv c123125qv = (C123125qv) ubs;
                ThreadSummary threadSummary = c123125qv.A02;
                c30246EEuA00 = C30246EEu.A00(new RankingLoggingItem(ImmutableList.m410of(), strBAL, (float) c123125qv.A03.A00), threadSummary, clientDataSourceIdentifier, C1070551c.A01(threadSummary));
                el0 = EL0.A0M;
            }
            arrayListA1R.add(EEv.A01(el0, c30246EEuA00));
        }
        return arrayListA1R;
    }
}
