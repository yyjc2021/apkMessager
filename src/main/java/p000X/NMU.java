package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class NMU {
    public static final void A00(C48213Mw2 c48213Mw2) {
        Iterator itA12 = AnonymousClass001.A12((Map) c48213Mw2.A0G.A00);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            entryA13.getKey();
            BTS bts = (BTS) entryA13.getValue();
            Integer num = C0RG.A0C;
            C24750yX.A0G(num, 0);
            bts.A01 = num;
        }
    }

    public static final void A01(C48213Mw2 c48213Mw2, C46100LqB c46100LqB) {
        if (c46100LqB != null) {
            BSQ bsq = c48213Mw2.A02.A03;
            if (bsq != null && NQ7.A07(NQ7.A00(null, bsq))) {
                c46100LqB.A03 = new BSQ(bsq.A00, bsq.A01, bsq.A03, bsq.A04, bsq.A02, 0);
            }
            BSQ bsq2 = c48213Mw2.A02.A02;
            if (bsq2 != null && NQ7.A07(NQ7.A00(null, bsq2))) {
                c46100LqB.A02 = new BSQ(bsq2.A00, bsq2.A01, bsq2.A03, bsq2.A04, bsq2.A02, 0);
            }
            BSQ bsq3 = c48213Mw2.A02.A01;
            if (bsq3 == null || !NQ7.A07(NQ7.A00(null, bsq3))) {
                return;
            }
            c46100LqB.A01 = new BSQ(bsq3.A00, bsq3.A01, bsq3.A03, bsq3.A04, bsq3.A02, 0);
        }
    }

    public static final void A02(C48213Mw2 c48213Mw2, ContactValuesModel contactValuesModel, EnumC99524kr enumC99524kr) {
        BTS btsA0Z;
        C46100LqB c46100LqB;
        C24750yX.A0G(c48213Mw2, 0);
        String strA0e = C18O.A0e();
        C08540Fu c08540FuA0E = C05A.A0E();
        C18O.A1P(strA0e, 1, c08540FuA0E);
        C24750yX.A0G(c08540FuA0E, 10);
        C46100LqB c46100LqB2 = new C46100LqB();
        c46100LqB2.A06 = strA0e;
        c46100LqB2.A07 = null;
        c46100LqB2.A01 = null;
        c46100LqB2.A03 = null;
        c46100LqB2.A02 = null;
        c46100LqB2.A00 = null;
        c46100LqB2.A09 = c08540FuA0E;
        c46100LqB2.A04 = null;
        c46100LqB2.A05 = null;
        c46100LqB2.A08 = c08540FuA0E;
        c46100LqB2.A0A = false;
        int iOrdinal = enumC99524kr.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C22571Anq c22571Anq = c48213Mw2.A0G;
                Map map = (Map) c22571Anq.A00;
                EnumC99524kr enumC99524kr2 = EnumC99524kr.A04;
                if (map.containsKey(enumC99524kr2)) {
                    BTS btsA0Z2 = AbstractC44812L6r.A0Z(c22571Anq, enumC99524kr2);
                    if ((btsA0Z2 != null ? btsA0Z2.A01 : null) == C0RG.A01) {
                        BTS btsA0Z3 = AbstractC44812L6r.A0Z(c22571Anq, enumC99524kr2);
                        A01(c48213Mw2, btsA0Z3 != null ? (C46100LqB) btsA0Z3.A00 : null);
                        return;
                    }
                }
            } else if (iOrdinal == 3) {
                if (contactValuesModel != null) {
                    c46100LqB2.A00 = contactValuesModel;
                }
            }
            A01(c48213Mw2, c46100LqB2);
        } else {
            C22571Anq c22571Anq2 = c48213Mw2.A0G;
            Map map2 = (Map) c22571Anq2.A00;
            EnumC99524kr enumC99524kr3 = EnumC99524kr.A04;
            if (map2.containsKey(enumC99524kr3)) {
                BTS btsA0Z4 = AbstractC44812L6r.A0Z(c22571Anq2, enumC99524kr3);
                if ((btsA0Z4 != null ? btsA0Z4.A01 : null) == C0RG.A01) {
                    if (contactValuesModel == null || (btsA0Z = AbstractC44812L6r.A0Z(c22571Anq2, enumC99524kr3)) == null || (c46100LqB = (C46100LqB) btsA0Z.A00) == null) {
                        return;
                    }
                    c46100LqB.A00 = contactValuesModel;
                    return;
                }
            }
            if (contactValuesModel != null) {
                c46100LqB2.A00 = contactValuesModel;
            }
        }
        C22571Anq c22571Anq3 = c48213Mw2.A0G;
        c22571Anq3.A00 = C05A.A0B((Map) c22571Anq3.A00, C18N.A17(enumC99524kr, new BTS(c46100LqB2, C0RG.A01)));
    }

    @NeverInline
    public static final void A03(C48213Mw2 c48213Mw2, EnumC99524kr enumC99524kr) {
        C24750yX.A0G(c48213Mw2, 0);
        BTS btsA0Z = AbstractC44812L6r.A0Z(c48213Mw2.A0G, enumC99524kr);
        if (btsA0Z != null) {
            Integer num = C0RG.A0C;
            C24750yX.A0G(num, 0);
            btsA0Z.A01 = num;
        }
    }
}
