package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.D9c */
/* loaded from: classes6.dex */
public final class C27839D9c {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    public static final void A00(C58462jc c58462jc, C27839D9c c27839D9c, ImmutableList.Builder builder) throws Resources.NotFoundException {
        C28061DKg c28061DKg;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -704430508, 83945161);
        String strA0t = ht4A0J != null ? ht4A0J.A0t(-1902590954) : null;
        String strA0q = AbstractC22361AkM.A0q(c58462jc, C58462jc.class, -880131551, 465803098);
        String strA0q2 = AbstractC22361AkM.A0q(c58462jc, C58462jc.class, -1747792199, 153073846);
        C273418w.A0G(c27839D9c.A03);
        if (ht4A0J != null && ht4A0J.getBooleanValue(-109284052) && strA0t != null && strA0t.length() != 0) {
            A02(c27839D9c, builder, 2132030576);
            c28061DKg = new C28061DKg();
            c28061DKg.A00 = strA0t;
        } else if (strA0q != null && strA0q.length() != 0) {
            A02(c27839D9c, builder, 2132030576);
            c28061DKg = new C28061DKg();
            c28061DKg.A00 = strA0q;
        } else {
            if (strA0q2 == null || strA0q2.length() == 0) {
                return;
            }
            A02(c27839D9c, builder, 2132030576);
            c28061DKg = new C28061DKg();
            c28061DKg.A00 = strA0q2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c28061DKg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(C58462jc c58462jc, C181718gu c181718gu, ImmutableList.Builder builder, boolean z) {
        int i = 0;
        ImmutableList immutableListA1F = c58462jc.A1F();
        int size = immutableListA1F.size();
        for (int i2 = 0; i2 < size; i2++) {
            HT4 ht4A0G = AbstractC165607oQ.A0G(immutableListA1F, i2);
            String strA0t = ht4A0G.A0t(-303550220);
            String strA0t2 = ht4A0G.A0t(-872779225);
            if (strA0t != null && strA0t.length() != 0 && strA0t2 != null && strA0t2.length() != 0) {
                CallToAction callToActionA00 = z ? AbstractC121895oX.A00((C121885oW) c58462jc.A1G().get(i2)) : null;
                C28064DKj c28064DKj = new C28064DKj();
                c28064DKj.A03 = strA0t;
                c28064DKj.A00 = i;
                c28064DKj.A04 = strA0t2;
                c28064DKj.A02 = c181718gu;
                c28064DKj.A01 = callToActionA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) c28064DKj);
                i++;
            }
        }
    }

    public static final void A02(C27839D9c c27839D9c, ImmutableList.Builder builder, int i) throws Resources.NotFoundException {
        String strA0k = AbstractC93744aC.A0k(c27839D9c.A00.getResources(), i);
        C28062DKh c28062DKh = new C28062DKh();
        c28062DKh.A00 = strA0k;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c28062DKh);
    }

    public static final boolean A03(C58462jc c58462jc) {
        ImmutableList immutableListA1F = c58462jc.A1F();
        if (immutableListA1F.isEmpty()) {
            return false;
        }
        int size = immutableListA1F.size();
        ImmutableList immutableListA1G = c58462jc.A1G();
        if (size != immutableListA1G.size()) {
            return false;
        }
        int size2 = immutableListA1F.size();
        for (int i = 0; i < size2; i++) {
            HT4 ht4A0G = AbstractC165607oQ.A0G(immutableListA1F, i);
            HT4 ht4A0G2 = AbstractC165607oQ.A0G(immutableListA1G, i);
            if (ht4A0G.A0t(-786701938) == null || ht4A0G.A0t(-303550220) == null || !C24750yX.areEqual(ht4A0G.A0t(-303550220), ht4A0G2.A0t(1851392783))) {
                return false;
            }
        }
        return true;
    }
}
