package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadcapabilities.graphql.cache.impl.ThreadKeyCapabilitiesGraphQLState;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nn1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49377Nn1 implements InterfaceC162207iM {
    public final /* synthetic */ C48163Mv1 A00;
    public final /* synthetic */ C4TO A01;
    public final /* synthetic */ Map A02;
    public final /* synthetic */ Set A03;

    public C49377Nn1(C48163Mv1 c48163Mv1, C4TO c4to, Map map, Set set) {
        this.A02 = map;
        this.A00 = c48163Mv1;
        this.A03 = set;
        this.A01 = c4to;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        HT4 ht4;
        Object obj;
        Map map = this.A02;
        Set setA0w = AbstractC12100Xa.A0w(map.keySet());
        if (interfaceC50532OXf != null && (ht4 = (HT4) interfaceC50532OXf.BAr()) != null) {
            C48163Mv1 c48163Mv1 = this.A00;
            HT4 ht4A0J = C18N.A0J(ht4, C45643Lhd.class, 1554591559, 996507878);
            Iterator it = (ht4A0J != null ? AbstractC165607oQ.A0x(ht4A0J, C45642Lhc.class, 1734609867, -1077743482) : C17700kr.A00).iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                String strA0t = ht4A0V.A0t(-1184643414);
                if (strA0t != null && (obj = map.get(strA0t)) != null) {
                    InterfaceC93464Zg interfaceC93464Zg = c48163Mv1.A04;
                    ImmutableList immutableListA0R = AbstractC93764aE.A0R(ht4A0V, 373828961);
                    C49615NrU c49615NrU = (C49615NrU) interfaceC93464Zg;
                    C273418w.A0G(c49615NrU.A02);
                    FbUserSession fbUserSession = c49615NrU.A00;
                    if (C2AZ.A00(fbUserSession)) {
                        Map map2 = c49615NrU.A04;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator<E> it2 = immutableListA0R.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (C4V9.A00.contains(next)) {
                                arrayListA0t.add(next);
                            }
                        }
                        Set setA0x = AbstractC12100Xa.A0x(arrayListA0t);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        AbstractC22360AkL.A1B(c49615NrU.A02, fbUserSession);
                        long jA0B = jCurrentTimeMillis + (C18N.A0B(C1CO.A03(), 72622867568723124L) * 1000);
                        ThreadKeyCapabilitiesGraphQLState threadKeyCapabilitiesGraphQLState = new ThreadKeyCapabilitiesGraphQLState();
                        threadKeyCapabilitiesGraphQLState.A01 = setA0x;
                        threadKeyCapabilitiesGraphQLState.A00 = jA0B;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map2.put(obj, threadKeyCapabilitiesGraphQLState);
                    }
                    setA0w.remove(strA0t);
                }
            }
            Iterator it3 = setA0w.iterator();
            while (it3.hasNext()) {
                Object obj2 = map.get(it3.next());
                if (obj2 != null) {
                    C49615NrU c49615NrU2 = (C49615NrU) c48163Mv1.A04;
                    C273418w.A0G(c49615NrU2.A02);
                    FbUserSession fbUserSession2 = c49615NrU2.A00;
                    if (C2AZ.A00(fbUserSession2)) {
                        Map map3 = c49615NrU2.A04;
                        C47R[] c47rArr = ThreadKeyCapabilitiesGraphQLState.A02;
                        C18170lm c18170lm = C18170lm.A00;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        AbstractC22360AkL.A1B(c49615NrU2.A02, fbUserSession2);
                        long jA0B2 = jCurrentTimeMillis2 + (C18N.A0B(C1CO.A03(), 72622867568723124L) * 1000);
                        C24750yX.A0G(c18170lm, 1);
                        ThreadKeyCapabilitiesGraphQLState threadKeyCapabilitiesGraphQLState2 = new ThreadKeyCapabilitiesGraphQLState();
                        threadKeyCapabilitiesGraphQLState2.A01 = c18170lm;
                        threadKeyCapabilitiesGraphQLState2.A00 = jA0B2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map3.put(obj2, threadKeyCapabilitiesGraphQLState2);
                    }
                }
            }
            C49615NrU c49615NrU3 = (C49615NrU) c48163Mv1.A04;
            C273418w.A0G(c49615NrU3.A02);
            if (C18N.A1X(AbstractC93734aB.A0o(c49615NrU3.A00, 0), 72341392592214912L)) {
                C5I5 c5i5 = C5I4.A03;
                Set setEntrySet = c49615NrU3.A04.entrySet();
                C273418w.A0G(c49615NrU3.A02);
                List listA0p = AbstractC12100Xa.A0p(setEntrySet, C18N.A08(C1CO.A03(), 72622867568854197L));
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(listA0p));
                Iterator it4 = listA0p.iterator();
                while (it4.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(it4);
                    String string = entryA13.getKey().toString();
                    C5I4 c5i4 = AbstractC47506MjG.A00;
                    Object value = entryA13.getValue();
                    C24750yX.A0G(value, 0);
                    C5I4 c5i42 = AbstractC47506MjG.A00;
                    C47R[] c47rArr2 = ThreadKeyCapabilitiesGraphQLState.A02;
                    linkedHashMapA0s.put(string, c5i42.A01(value, OIS.A00));
                }
                C5IV c5iv = C5IV.A01;
                String strA01 = c5i5.A01(linkedHashMapA0s, new C111075It(c5iv, c5iv));
                C48c c48cA0A = C273418w.A0A(c49615NrU3.A01);
                c48cA0A.CkF(c49615NrU3.A03, strA01);
                c48cA0A.commit();
            }
        }
        C48163Mv1.A00(this.A00, this.A03);
    }
}
