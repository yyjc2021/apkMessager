package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ggg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34865Ggg implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f1834$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C34865Ggg(int i, Object obj, Object obj2, Object obj3) {
        this.f1834$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        HT4 ht4A0I;
        HT4 ht4A0J;
        Object obj;
        Object obj2;
        int intValue;
        String strA0j;
        String strA0t;
        Boolean boolA0n;
        if (this.f1834$t == 0) {
            C03G c03g = (C03G) this.A01;
            String strA0j2 = null;
            if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (ht4A0J = C18N.A0J(ht4A0I, C30772Ebj.class, -375795246, 51798527)) != null) {
                ImmutableList immutableListA0q = AbstractC22354AkF.A0q(ht4A0J, C30771Ebi.class, -982194730);
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0q);
                Iterator<E> it = immutableListA0q.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), C30770Ebh.class, 419575909);
                    arrayListA1R.add(ht4A0N != null ? ht4A0N.A0t(1824615385) : null);
                }
                List listA0i = AbstractC12100Xa.A0i(arrayListA1R);
                if (listA0i != null) {
                    strA0j2 = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, listA0i, null);
                }
            }
            c03g.element = strA0j2;
            if (strA0j2 != null && strA0j2.length() != 0) {
                InspirationSproutSurfaceDiskStorage inspirationSproutSurfaceDiskStorage = (InspirationSproutSurfaceDiskStorage) this.A02;
                inspirationSproutSurfaceDiskStorage.A02 = InspirationSproutSurfaceDiskStorage.A01(strA0j2);
                String strA03 = InspirationSproutSurfaceDiskStorage.A03(inspirationSproutSurfaceDiskStorage, "homebase_ranking_info");
                if (strA03 != null) {
                    Object obj3 = c03g.element;
                    if (!strA03.equals(obj3)) {
                        String str = (String) obj3;
                        if (str != null) {
                            inspirationSproutSurfaceDiskStorage.A07((FbUserSession) this.A00, str);
                        }
                        inspirationSproutSurfaceDiskStorage.A07((FbUserSession) this.A00, String.valueOf(C18P.A0P().now()));
                    }
                }
            }
            ((InspirationSproutSurfaceDiskStorage) this.A02).A06.set(false);
            return;
        }
        if (interfaceC50532OXf == null || (obj = (HSQ) interfaceC50532OXf.BAr()) == null || (obj2 = (HSP) ((HT4) obj).A0L(-403827596, C31695Eqw.class, 1986336564)) == null) {
            ((InterfaceC36354HPf) this.A00).C4j(ECF.A1I("Empty GraphQL results"));
            return;
        }
        HT4 ht4 = (HT4) obj2;
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4, C31694Eqv.class, -1791517806, -367184922);
        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x);
        Iterator<E> it2 = immutableListA0x.iterator();
        while (it2.hasNext()) {
            HT4 ht42 = (HT4) ((HSO) it2.next());
            arrayListA1S.add(new BTM((Object) null, ht42.A0t(1053318137), ECH.A10(null, ht42.A0h(FMH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2029982654)), ht42.A0t(-947395312), 9));
        }
        ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4, C31693Equ.class, -1308756887, -794160691);
        Map map = (Map) this.A01;
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA0x2);
        Iterator<E> it3 = immutableListA0x2.iterator();
        while (it3.hasNext()) {
            HT4 ht43 = (HT4) ((HSN) it3.next());
            Object obj4 = (HSM) ht43.A0L(204466727, C31692Eqt.class, 326197285);
            Object obj5 = obj4 != null ? (HSV) AbstractC165607oQ.A0H((HT4) obj4, C31701Er2.class, 574169626, 98773110) : null;
            int intValue2 = ht43.getIntValue(1635686852);
            String strA0t2 = ht43.A0t(-947395312);
            String strA0p = ht43.A0p();
            if (obj5 != null) {
                HT4 ht44 = (HT4) obj5;
                intValue = ht44.getIntValue(3059181);
                strA0j = ht44.A0j();
                strA0t = ht44.A0t(-1857640538);
                boolA0n = AbstractC22355AkG.A0n(ht44, -258359883);
            } else {
                intValue = 0;
                strA0j = null;
                strA0t = null;
                boolA0n = null;
            }
            String strA0t3 = AbstractC93744aC.A0t(ht43.A0t(-947395312), map);
            C31735Era c31735Era = new C31735Era();
            c31735Era.A01 = intValue2;
            c31735Era.A04 = strA0t2;
            c31735Era.A05 = strA0p;
            c31735Era.A00 = intValue;
            c31735Era.A03 = strA0j;
            c31735Era.A07 = strA0t;
            c31735Era.A02 = boolA0n;
            c31735Era.A06 = strA0t3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1S2.add(c31735Era);
        }
        ((InterfaceC36354HPf) this.A00).CYJ(arrayListA1S, arrayListA1S2);
    }
}
