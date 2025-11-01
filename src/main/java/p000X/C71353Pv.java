package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.interstitial.api.FQLFetchInterstitialsParams;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.3Pv */
/* loaded from: classes2.dex */
public final class C71353Pv implements C4G0 {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public NOi A04;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        boolean z;
        ImmutableList immutableListA0c;
        boolean z2;
        ImmutableList immutableListBLB;
        C24750yX.A0G(c1nl, 0);
        String str = c1nl.A06;
        if (!"interstitials_fetch_and_update".equals(str)) {
            throw C18O.A0W("Unknown type: ", str);
        }
        try {
            NOi nOi = this.A04;
            NOi.A03(nOi, "InterstitialServiceHandler", nOi.A00);
            FbUserSession fbUserSession = c1nl.A01;
            C24750yX.A0F(fbUserSession);
            FQLFetchInterstitialsParams fQLFetchInterstitialsParams = (FQLFetchInterstitialsParams) c1nl.A00.getParcelable("fetchAndUpdateInterstitialsParams");
            LinkedList linkedList = new LinkedList(fQLFetchInterstitialsParams != null ? fQLFetchInterstitialsParams.A00 : null);
            linkedList.remove("8148");
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) linkedList);
            String strA0i = C18P.A0i();
            N1k n1kA00 = ((C118995iy) C273418w.A0D(this.A01)).A00(fbUserSession);
            if (n1kA00 != null) {
                n1kA00.A01("FETCH_START", strA0i, C05A.A0D(C18N.A17(Property.SYMBOL_Z_ORDER_SOURCE, "interstitial_service_handler"), C18N.A17("nux_id", immutableListCopyOf.toString())), null, 0L);
            }
            MZ4 mz4 = (MZ4) C273418w.A0D(this.A03);
            C24750yX.A0F(immutableListCopyOf);
            C84793wt c84793wtA01 = mz4.A01(immutableListCopyOf, false);
            NOi nOi2 = this.A04;
            NOi.A01(nOi2, immutableListCopyOf, "InterstitialServiceHandler", nOi2.A00);
            c84793wtA01.A04 = 0L;
            c84793wtA01.A0F(false);
            GraphQLResult graphQLResult = (GraphQLResult) C1O9.A02(fbUserSession).A03(c84793wtA01).get();
            C24750yX.A0F(graphQLResult);
            boolean zA0Q = C24750yX.A0Q(0, fbUserSession, graphQLResult);
            List<InterfaceC76453fL> listA00 = AbstractC48451N5q.A00(fbUserSession, (C58462jc) ((AbstractC1519679d) graphQLResult).A03, ((AbstractC1519679d) graphQLResult).A00);
            if (listA00 == null) {
                listA00 = C17700kr.A00;
            }
            if (n1kA00 != null) {
                LinkedHashMap linkedHashMapA01 = AbstractC48451N5q.A01(listA00);
                Iterator itA0t = C18O.A0t(linkedHashMapA01);
                while (itA0t.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itA0t);
                    n1kA00.A01("FETCH_COMPLETE", strA0i, C18O.A0x(Property.SYMBOL_Z_ORDER_SOURCE, "interstitial_service_handler"), (Set) linkedHashMapA01.get(strA0h), Long.parseLong(strA0h));
                }
            }
            C58342jQ c58342jQ = (C58342jQ) C273418w.A0D(this.A02);
            C24750yX.A0H(immutableListCopyOf, zA0Q ? 1 : 0, listA00);
            C58342jQ.A0N(c58342jQ);
            try {
                C02M.A05("InterstitialManager#updateEligibleInterstitialsWithFetchResults", 1024918622);
                try {
                    Map map = ((C58422jY) C1C7.A01(null, null, fbUserSession, 131103)).A01;
                    C58342jQ.A0D(fbUserSession, c58342jQ, strA0i);
                    C48c c48cA0A = C273418w.A0A(c58342jQ.A0C);
                    HashSet hashSetA0y = C18N.A0y(immutableListCopyOf);
                    for (InterfaceC76453fL interfaceC76453fL : listA00) {
                        String strB2s = interfaceC76453fL.B2s();
                        if (strB2s != null && ((MZ8) C273418w.A0D(c58342jQ.A0A)).A00(fbUserSession, strB2s) != null) {
                            Object obj = map.get(strB2s);
                            C119105jB c119105jB = (C119105jB) obj;
                            if (c119105jB != null) {
                                synchronized (obj) {
                                    try {
                                        z = c119105jB.A01;
                                    } finally {
                                    }
                                }
                                if (z) {
                                    C58342jQ.A0N(c58342jQ);
                                    try {
                                        synchronized (obj) {
                                            InterfaceC58382jU interfaceC58382jUA00 = c119105jB.A00();
                                            if (interfaceC58382jUA00 == null || (immutableListA0c = interfaceC58382jUA00.BLB()) == null) {
                                                try {
                                                    immutableListA0c = C18N.A0c();
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        }
                                        boolean z3 = false;
                                        if (c119105jB.A01(C273418w.A06(c58342jQ.A0B), interfaceC76453fL, strA0i)) {
                                            synchronized (obj) {
                                                try {
                                                    z2 = c119105jB.A01;
                                                } finally {
                                                }
                                            }
                                            Preconditions.checkArgument(z2);
                                            ImmutableSet immutableSetA08 = ImmutableSet.A08(immutableListA0c);
                                            synchronized (obj) {
                                                try {
                                                    InterfaceC58382jU interfaceC58382jUA002 = c119105jB.A00();
                                                    immutableListBLB = interfaceC58382jUA002 == null ? null : interfaceC58382jUA002.BLB();
                                                } finally {
                                                }
                                            }
                                            ImmutableSet immutableSetA082 = ImmutableSet.A08(immutableListBLB);
                                            C27N c27nA03 = C27C.A03(immutableSetA08, immutableSetA082);
                                            Map mapA09 = C58342jQ.A09(fbUserSession);
                                            C62862su c62862su = new C62862su(c27nA03, zA0Q ? 1 : 0);
                                            while (c62862su.hasNext()) {
                                                C58432jZ c58432jZ = (C58432jZ) mapA09.get(c62862su.next());
                                                if (c58432jZ != null) {
                                                    String str2 = c119105jB.A02;
                                                    synchronized (c58432jZ) {
                                                        try {
                                                            C24750yX.A0G(str2, 0);
                                                            if (!c58432jZ.A05) {
                                                                throw AnonymousClass001.A0P("Before removing all trigger controllers must be known to be fully restored!");
                                                            }
                                                            C58432jZ.A00(c58432jZ, str2);
                                                        } finally {
                                                        }
                                                    }
                                                }
                                            }
                                            C27N c27nA032 = C27C.A03(immutableSetA082, immutableSetA08);
                                            String strB2s2 = interfaceC76453fL.B2s();
                                            if (strB2s2 == null) {
                                                strB2s2 = "[null nuxID]";
                                            }
                                            C62862su c62862su2 = new C62862su(c27nA032, zA0Q ? 1 : 0);
                                            while (c62862su2.hasNext()) {
                                                InterstitialTrigger interstitialTrigger = (InterstitialTrigger) c62862su2.next();
                                                C24750yX.A0F(interstitialTrigger);
                                                C58432jZ c58432jZA05 = C58342jQ.A05(fbUserSession, interstitialTrigger, strB2s2);
                                                c58432jZA05.A01(c119105jB, interfaceC76453fL.B8S());
                                                c58432jZA05.A05 = zA0Q;
                                            }
                                            C37W c37w = new C37W(C27C.A02(immutableSetA08, immutableSetA082), zA0Q ? 1 : 0);
                                            while (c37w.hasNext()) {
                                                InterstitialTrigger interstitialTrigger2 = (InterstitialTrigger) c37w.next();
                                                C24750yX.A0F(interstitialTrigger2);
                                                C58342jQ.A05(fbUserSession, interstitialTrigger2, strB2s2).A02(c119105jB, interfaceC76453fL.B8S());
                                            }
                                            z3 = true;
                                        }
                                        C58342jQ.A0M(c58342jQ);
                                        if (z3) {
                                            C07260Aa.A00(hashSetA0y).remove(interfaceC76453fL.B2s());
                                        }
                                    } catch (Throwable th2) {
                                        C58342jQ.A0M(c58342jQ);
                                        throw th2;
                                    }
                                }
                            }
                            C58342jQ.A0N(c58342jQ);
                            try {
                                Set setA0A = C58342jQ.A0A(fbUserSession, c58342jQ, null, C24750yX.A07(interfaceC76453fL));
                                boolean z4 = setA0A.isEmpty() ? false : true;
                                C58342jQ.A0O(c58342jQ, setA0A);
                                C58342jQ.A0M(c58342jQ);
                                if (z4) {
                                    C07260Aa.A00(hashSetA0y).remove(interfaceC76453fL.B2s());
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                    Map mapA092 = C58342jQ.A09(fbUserSession);
                    if (!hashSetA0y.isEmpty()) {
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        Iterator itA0z = C18N.A0z(hashSetA0y);
                        while (itA0z.hasNext()) {
                            String str3 = (String) C18N.A0o(itA0z);
                            C58452jb c58452jb = (C58452jb) C1C7.A01(null, null, fbUserSession, 131100);
                            C28051Cd c28051CdA01 = c58452jb.A01(str3);
                            C28051Cd c28051CdA02 = c58452jb.A02(str3);
                            c48cA0A.Co4(c28051CdA01);
                            c48cA0A.Co4(c28051CdA02);
                            C119105jB c119105jB2 = (C119105jB) map.remove(str3);
                            if (c119105jB2 != null) {
                                hashSetA0x.add(c119105jB2);
                            }
                        }
                        Iterator itA0u = C18O.A0u(mapA092);
                        while (itA0u.hasNext()) {
                            C58432jZ c58432jZ2 = (C58432jZ) itA0u.next();
                            synchronized (c58432jZ2) {
                                try {
                                    if (!c58432jZ2.A05) {
                                        throw AnonymousClass001.A0P("Before removing all trigger controllers must be known to be fully restored!");
                                    }
                                    Iterator it = hashSetA0x.iterator();
                                    while (it.hasNext()) {
                                        C58432jZ.A00(c58432jZ2, ((C119105jB) it.next()).A02);
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                    C58342jQ.A0C(fbUserSession, c58342jQ, c48cA0A, listA00, mapA092);
                    c48cA0A.commit();
                    C02M.A00(-1358712023);
                    C58342jQ.A0M(c58342jQ);
                    OperationResult operationResult = OperationResult.A00;
                    C24750yX.A0C(operationResult);
                    NOi.A04(nOi, "InterstitialServiceHandler", nOi.A00);
                    NOi.A00(nOi, nOi.A00);
                    return operationResult;
                } catch (Throwable th4) {
                    C02M.A00(-1489349746);
                    throw th4;
                }
            } finally {
                C58342jQ.A0M(c58342jQ);
            }
        } catch (Exception e) {
            NOi nOi3 = this.A04;
            NOi.A04(nOi3, "InterstitialServiceHandler", nOi3.A00);
            String message = e.getMessage();
            if (message == null) {
                message = "InterstitialServiceHandler fetch failed";
            }
            NOi.A02(nOi3, message, nOi3.A00);
            return new OperationResult(e);
        }
    }
}
