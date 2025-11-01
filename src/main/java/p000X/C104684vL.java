package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4vL */
/* loaded from: classes4.dex */
public final class C104684vL extends AbstractC22714AqG {
    public final C104524v2 A00;

    public C104684vL(C104524v2 c104524v2, C104634vF c104634vF) {
        super(c104634vF);
        this.A00 = c104524v2;
    }

    public final void A06(C27469Cvd c27469Cvd, List list, List list2, Map map) {
        LinkedHashMap linkedHashMap;
        BTM btm;
        N3m lxM;
        if (list.isEmpty()) {
            this.A00.A0R(MI9.A05, null, null);
            return;
        }
        if (A03() == null) {
            if (c27469Cvd != null) {
                c27469Cvd.A00.A06(MI9.A04, null);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.A00.A0R(MI9.A02, ((C7TU) it.next()).A06(), null);
            }
            return;
        }
        if (list2 != null) {
            linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(list2));
            for (Object obj : list2) {
                linkedHashMap.put(((BTM) obj).A03, obj);
            }
        } else {
            linkedHashMap = null;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C7TU c7tu = (C7TU) it2.next();
            Map mapA12 = map != null ? C18N.A12(c7tu.A08(), map) : null;
            C104524v2 c104524v2 = this.A00;
            String strA06 = c7tu.A06();
            Map mapA0E = mapA12;
            if (mapA12 == null) {
                mapA0E = C05A.A0E();
            }
            LinkedHashMap linkedHashMapA04 = C05A.A04(mapA0E);
            if (strA06 != null) {
                linkedHashMapA04.put(MJX.A0A.value, strA06);
            }
            String strA0Y = AbstractC93764aE.A0Y(MJX.A09, linkedHashMapA04);
            EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMapA04), strA0Y);
            C152967Dh c152967DhA0B = c104524v2.A0B(Boolean.valueOf(C18O.A1W(linkedHashMapA04.remove(MJX.A0L.value), "true")), strA06, strA0Y, AbstractC93764aE.A0Y(MJX.A05, linkedHashMapA04), AbstractC93764aE.A0Y(MJX.A0N, linkedHashMapA04), AbstractC93764aE.A0Y(MJX.A0R, linkedHashMapA04), AbstractC93764aE.A0Y(MJX.A0W, linkedHashMapA04));
            C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, "client_notify_dcpexternalconfirm_init");
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
                C104524v2.A06(enumC56835SXyA01, c152967DhA0B, c62112rgA0A, c104524v2, linkedHashMapA04);
            }
            if (linkedHashMap == null || (btm = (BTM) linkedHashMap.get(strA06)) == null) {
                c104524v2.A0N(null, null, strA06, mapA12);
                if (c27469Cvd != null) {
                    c27469Cvd.A00.A06(MI9.A04, null);
                }
            } else {
                C22419AlJ c22419AlJ = new C22419AlJ(35, this, btm, c27469Cvd, mapA12, c7tu);
                if (!C24750yX.areEqual(btm.A02, "AUTO_RENEW_SUBSCRIPTION")) {
                    NGU nguA03 = A03();
                    if (nguA03 != null) {
                        String strA08 = c7tu.A08();
                        C47800MoT c47800MoT = new C47800MoT(c22419AlJ);
                        C24750yX.A0G(strA08, 0);
                        C48933Ndd c48933Ndd = new C48933Ndd();
                        c48933Ndd.A00 = c47800MoT;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lxM = new LxO(c48933Ndd, NGU.A00(false), nguA03, strA08);
                        lxM.A02();
                    }
                } else if (c7tu.A0C()) {
                    c104524v2.A0R(MI9.A05, strA06, mapA12);
                    if (c27469Cvd != null) {
                        c27469Cvd.A00(btm);
                    }
                } else {
                    NGU nguA032 = A03();
                    if (nguA032 != null) {
                        String strA082 = c7tu.A08();
                        C47799MoS c47799MoS = new C47799MoS(c22419AlJ);
                        C24750yX.A0G(strA082, 0);
                        C48930NdZ c48930NdZ = new C48930NdZ();
                        c48930NdZ.A00 = c47799MoS;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lxM = new LxM(c48930NdZ, NGU.A00(false), nguA032, strA082);
                        lxM.A02();
                    }
                }
            }
        }
    }
}
