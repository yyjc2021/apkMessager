package p000X;

import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Foj */
/* loaded from: classes7.dex */
public abstract class AbstractC33390Foj {
    public static final void A00(FNi fNi, EnumC680638i enumC680638i, EnumC28011By enumC28011By, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long lA0j = AbstractC165617oR.A0j(ECF.A0m(it));
            C24750yX.A0G(enumC28011By, 2);
            C62112rg c62112rgA08 = ECJ.A08();
            if (c62112rgA08.isSampled()) {
                C2KN c2knA01 = C30440ENe.A01(enumC28011By);
                ERZ erz = new ERZ();
                AbstractC22360AkL.A14(c2knA01, erz);
                erz.A01(EnumC131656Hr.A0F, "entry_point");
                B0O b0o = new B0O();
                b0o.A01(C30440ENe.A00(enumC680638i), "type");
                C30521ERa c30521ERa = new C30521ERa();
                c30521ERa.A01(C2KS.A0S, "type");
                EU9 eu9A00 = EU9.A00(fNi, c30521ERa, b0o, c62112rgA08, lA0j);
                C62112rg.A01(erz, c30521ERa, c62112rgA08);
                c62112rgA08.A7h(eu9A00, "action_context");
                c62112rgA08.Beo();
            }
        }
    }
}
