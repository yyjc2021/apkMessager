package p000X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.D0t */
/* loaded from: classes6.dex */
public final class C27708D0t {
    public static final MsgrQuicksnapAudienceList A00(C23715BIy c23715BIy) {
        C24750yX.A0G(c23715BIy, 0);
        String strA0m = c23715BIy.A0m();
        String strA0l = c23715BIy.A0l();
        String strA0t = c23715BIy.A0t(749514962);
        ImmutableList immutableListA0c = c23715BIy.A0c(948881689, C23714BIx.class, 470272416);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0m2 = ht4A0V.A0m();
            if (strA0m2 != null) {
                String strA0l2 = ht4A0V.A0l();
                String strA0p = AbstractC22361AkM.A0p(ht4A0V, C23713BIw.class, -1299637283);
                HT4 ht4 = (HT4) ht4A0V.A0N(C23712BIv.class, 1046478485);
                arrayListA0y.add(new MsgrQuicksnapAudience(strA0m2, strA0l2, strA0p, ht4 != null ? ht4.A0t(1565793390) : null, false));
            }
        }
        if (strA0m == null || strA0l == null || strA0t == null) {
            return null;
        }
        C47R[] c47rArr = MsgrQuicksnapAudienceList.A06;
        return new MsgrQuicksnapAudienceList(strA0m, strA0t, strA0l, AbstractC22361AkM.A0r(c23715BIy, C23711BIu.class, -1443107619, -1879104729), arrayListA0y, c23715BIy.getBooleanValue(-2016929500));
    }
}
