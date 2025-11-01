package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Pu3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52824Pu3 {
    public int A00;
    public C0AF A01;
    public C51513OuY A02;
    public String A03;

    public final RKD A00(C52763Psy c52763Psy, RKD rkd, AbstractC53780Qb1 abstractC53780Qb1, boolean z) {
        RKD rkdA02;
        C24750yX.A0G(abstractC53780Qb1, 4);
        RKD rkdA04 = null;
        C51513OuY c51513OuY = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = c51513OuY.iterator();
        while (it.hasNext()) {
            AbstractC53780Qb1 abstractC53780Qb12 = (AbstractC53780Qb1) it.next();
            if (!C24750yX.areEqual(abstractC53780Qb12, abstractC53780Qb1) && (rkdA02 = abstractC53780Qb12.A02(c52763Psy)) != null) {
                arrayListA0t.add(rkdA02);
            }
        }
        Comparable comparableA0I = AbstractC12100Xa.A0I(arrayListA0t);
        C51513OuY c51513OuY2 = this.A02;
        C51513OuY c51513OuY3 = ((AbstractC53780Qb1) c51513OuY2).A00;
        if (c51513OuY3 != null && z && !c51513OuY3.equals(abstractC53780Qb1)) {
            rkdA04 = c51513OuY3.A04(c52763Psy, c51513OuY2);
        }
        return (RKD) AbstractC12100Xa.A0I(AbstractC061004r.A0C(new RKD[]{rkd, (RKD) comparableA0I, rkdA04}));
    }

    public final AbstractC53780Qb1 A01(AbstractC53780Qb1 abstractC53780Qb1, AbstractC53780Qb1 abstractC53780Qb12, int i, boolean z) {
        C0AF c0af = this.A01;
        AbstractC53780Qb1 abstractC53780Qb13 = (AbstractC53780Qb1) AbstractC07690Bw.A00(c0af, i);
        if (abstractC53780Qb12 != null) {
            if (C24750yX.areEqual(abstractC53780Qb13, abstractC53780Qb12) && C24750yX.areEqual(abstractC53780Qb13.A00, abstractC53780Qb12.A00)) {
                return abstractC53780Qb13;
            }
        } else if (abstractC53780Qb13 != null) {
            return abstractC53780Qb13;
        }
        if (z) {
            C24750yX.A0G(c0af, 0);
            Iterator it = C0K9.A0C(new C24530xz(c0af)).iterator();
            while (it.hasNext()) {
                AbstractC53780Qb1 abstractC53780Qb14 = (AbstractC53780Qb1) it.next();
                if ((abstractC53780Qb14 instanceof C51513OuY) && !C24750yX.areEqual(abstractC53780Qb14, abstractC53780Qb1)) {
                    AbstractC53780Qb1 abstractC53780Qb1A01 = ((C51513OuY) abstractC53780Qb14).A00.A01(this.A02, abstractC53780Qb12, i, true);
                    if (abstractC53780Qb1A01 != null) {
                        return abstractC53780Qb1A01;
                    }
                }
            }
        }
        C51513OuY c51513OuY = this.A02;
        C51513OuY c51513OuY2 = ((AbstractC53780Qb1) c51513OuY).A00;
        if (c51513OuY2 == null || c51513OuY2.equals(abstractC53780Qb1)) {
            return null;
        }
        C51513OuY c51513OuY3 = ((AbstractC53780Qb1) c51513OuY).A00;
        C24750yX.A0F(c51513OuY3);
        return c51513OuY3.A00.A01(c51513OuY, abstractC53780Qb12, i, z);
    }
}
