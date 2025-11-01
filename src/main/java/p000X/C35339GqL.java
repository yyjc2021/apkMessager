package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GqL */
/* loaded from: classes7.dex */
public final class C35339GqL implements HNY {
    public boolean A00;
    public final C273418w A01 = AbstractC165607oQ.A0N();

    @Override // p000X.HNY
    public synchronized ImmutableList Bkr(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        if (this.A00) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                EEv eEv = (EEv) c4ggA0e.next();
                InterfaceC36423HSd interfaceC36423HSd = eEv.A00;
                if (EG7.A00(interfaceC36423HSd).ordinal() != 7) {
                    arrayListA0t3.add(eEv);
                } else if (interfaceC36423HSd == EL0.A0M || (interfaceC36423HSd == EL0.A0P && ((C51b) eEv.A03(EEv.A07)) == C51b.A0F)) {
                    arrayListA0t.add(eEv);
                } else {
                    arrayListA0t2.add(eEv);
                }
            }
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            if (!arrayListA0t.isEmpty()) {
                EL0 el0 = EL0.A0M;
                String string = AbstractC93744aC.A06(this.A01).getString(2132032671);
                AbstractC93754aD.A1J(string);
                G3Q g3q = new G3Q();
                g3q.A03 = string;
                g3q.A02 = null;
                g3q.A00 = null;
                g3q.A01 = C0RG.A1G;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t4.add(new EEv(el0, null, g3q, null, null));
                arrayListA0t4.addAll(arrayListA0t);
            }
            if (!arrayListA0t2.isEmpty()) {
                EL0 el02 = EL0.A0J;
                String string2 = AbstractC93744aC.A06(this.A01).getString(2132033728);
                AbstractC93754aD.A1J(string2);
                G3Q g3q2 = new G3Q();
                g3q2.A03 = string2;
                g3q2.A02 = null;
                g3q2.A00 = null;
                g3q2.A01 = C0RG.A1G;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t4.add(new EEv(el02, null, g3q2, null, null));
                arrayListA0t4.addAll(arrayListA0t2);
            }
            arrayListA0t4.addAll(arrayListA0t3);
            immutableList = C18N.A0d(arrayListA0t4);
        }
        return immutableList;
    }
}
