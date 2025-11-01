package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.iface.TigonErrorCode;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.facebook.zero.protocol.params.FetchZeroTokenRequestParams;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* renamed from: X.1sH */
/* loaded from: classes2.dex */
public final class C41791sH {
    public final C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03 = new C271818c(16860);
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final Map A07;
    public final Set A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final Set A0D;

    public C41791sH() {
        this.A0C = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 16826);
        this.A01 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 49262);
        this.A0B = new C271818c(16702);
        this.A06 = new C271918d(65997);
        this.A05 = new C271818c(32770);
        Set setA02 = C272118f.A02(102);
        this.A0D = setA02;
        this.A00 = new C271818c(16414);
        this.A04 = new C271818c(98606);
        this.A0A = new C271918d(49261);
        this.A02 = new C271818c(16494);
        this.A09 = new C271818c(131160);
        this.A07 = new HashMap();
        HashSet hashSet = new HashSet();
        this.A08 = hashSet;
        hashSet.addAll(setA02);
    }

    public FetchZeroTokenRequestParams A00(C1O2 c1o2, String str) {
        C0M4 c0m4 = this.A0C;
        CarrierAndSimMccMnc carrierAndSimMccMncA00 = ((C57422hk) c0m4.get()).A00();
        String strA02 = ((C57422hk) c0m4.get()).A02();
        boolean z = c1o2 == C1O2.DIALTONE;
        C0M4 c0m42 = this.A06;
        boolean z2 = !((C36881iW) c0m42.get()).A0M(c1o2);
        String strA0F = ((C36881iW) c0m42.get()).A0F(c1o2);
        String strA0C = ((C36881iW) c0m42.get()).A0C(c1o2);
        FetchZeroTokenRequestParams fetchZeroTokenRequestParams = new FetchZeroTokenRequestParams(carrierAndSimMccMncA00, strA02);
        fetchZeroTokenRequestParams.A04 = z;
        fetchZeroTokenRequestParams.A03 = z2;
        fetchZeroTokenRequestParams.A01 = strA0F;
        fetchZeroTokenRequestParams.A02 = str;
        fetchZeroTokenRequestParams.A00 = strA0C;
        return fetchZeroTokenRequestParams;
    }

    public void A01() {
        Map map = this.A07;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            Future future = (Future) itA0u.next();
            if (future != null) {
                future.cancel(true);
            }
        }
        map.clear();
    }

    public void A02(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, C5H6 c5h6, String str, String str2, boolean z) {
        HashSet hashSet;
        this.A07.remove(c1o2);
        synchronized (this) {
            hashSet = new HashSet(this.A08);
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC879347t interfaceC879347t = (InterfaceC879347t) it.next();
            if (interfaceC879347t instanceof C41771sF) {
                interfaceC879347t.C5Y(fbUserSession, zeroToken, c1o2, str, str2);
                it.remove();
                break;
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            ((InterfaceC879347t) it2.next()).C5Y(fbUserSession, zeroToken, c1o2, str, str2);
        }
        A06(c1o2, "fetch_success", str);
        String str3 = zeroToken.A0L;
        int iIntValue = -1;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323461840982238L)) {
            C36891iX c36891iX = ((C36881iW) this.A06.get()).A02;
            synchronized (c36891iX) {
                LinkedList linkedList = (LinkedList) c36891iX.A00.get(c1o2);
                if (linkedList != null) {
                    ListIterator listIterator = linkedList.listIterator(linkedList.size());
                    int i = 0;
                    while (listIterator.hasPrevious()) {
                        i++;
                        String str4 = (String) listIterator.previous();
                        if (str4 != null && str4.equals(str3)) {
                            Integer numValueOf = Integer.valueOf(i);
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            }
                        }
                    }
                }
            }
        }
        if (c5h6 != null) {
            String strA03 = AbstractC41861sQ.A03(zeroToken.A0E);
            boolean zEquals = zeroToken.equals(ZeroToken.A0N);
            String str5 = zeroToken.A0A;
            String str6 = c1o2 == C1O2.DIALTONE ? strA03 : "";
            String str7 = c1o2 == C1O2.NORMAL ? strA03 : "";
            Boolean bool = (Boolean) AbstractC272018e.A05(114732);
            String str8 = zeroToken.A0M;
            String str9 = zeroToken.A0K;
            String str10 = zeroToken.A0I;
            if (c5h6.A02.A00(32)) {
                c5h6.A01.withMarker(238960560, c5h6.A00).pointEditor("fetch_token_success").addPointData("keep_using_cached_token", zEquals).addPointData("unregistered_reason", str8).addPointData("status", str9).addPointData("token_already_received_index", iIntValue).markerEditingCompleted();
                C5H6.A00(c5h6, bool, str5, str6, str7, str10, (short) 2);
            }
        }
        C85613ym c85613ym = ((C59282m8) this.A03.get()).A0B;
        if (c85613ym != null) {
            c85613ym.A02.withMarker(238949517, c85613ym.A00).pointEditor("zero_token_received").addPointData("reason", str).addPointData("fromUnknownState", z).pointEditingCompleted().markerEditingCompleted();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f0, code lost:
    
        if (r0 == false) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(FbUserSession fbUserSession, C1O2 c1o2, C5H6 c5h6, String str, String str2, Throwable th, boolean z) {
        String str3;
        HashSet hashSetA0y;
        A06(c1o2, "fetch_failure", str);
        String strA02 = ((C57422hk) this.A0C.get()).A02();
        boolean z2 = true;
        if (th instanceof CancellationException) {
            str3 = "cancelled";
        } else {
            if (th instanceof TigonErrorException) {
                TigonErrorCode tigonErrorCode = ((TigonErrorException) th).tigonError.category;
                if (tigonErrorCode == TigonErrorCode.TRANSIENT_ERROR || tigonErrorCode == TigonErrorCode.FATAL_ERROR) {
                    str3 = "flaky_connectivity";
                }
                z2 = false;
            } else {
                boolean zEquals = strA02.equals("none");
                str3 = "no_connectivity";
            }
            str3 = null;
            z2 = false;
        }
        if (c5h6 != null) {
            String message = th.getMessage();
            String strA0A = C18N.A0b(this.A06).A0A(C36881iW.A02());
            Boolean bool = (Boolean) AbstractC272018e.A05(114732);
            if (c5h6.A02.A00(32)) {
                c5h6.A01.withMarker(238960560, c5h6.A00).pointEditor("fetch_token_failure").addPointData("message", message).addPointData("fail_reason", str3).markerEditingCompleted();
                C5H6.A00(c5h6, bool, strA0A, "", "", str2, (short) 3);
            }
        }
        C85613ym c85613ym = ((C59282m8) this.A03.get()).A0B;
        if (c85613ym != null) {
            c85613ym.A02.withMarker(238949517, c85613ym.A00).pointEditor("fetch_token_failure").addPointData("message", th.getMessage()).addPointData("reason", str).addPointData("failReason", str3).addPointData("fromUnknownState", z).markerEditingCompleted();
            if (str3 != null && (str3.equals("flaky_connectivity") || str3.equals("no_connectivity"))) {
                c85613ym.A01();
            }
        }
        if (z2) {
            return;
        }
        this.A07.remove(c1o2);
        synchronized (this) {
            hashSetA0y = C18N.A0y(this.A08);
        }
        Iterator it = hashSetA0y.iterator();
        while (it.hasNext()) {
            ((InterfaceC879347t) it.next()).C5X(fbUserSession, c1o2, str, th);
        }
    }

    public final void A04(final FbUserSession fbUserSession, final C1O2 c1o2, final String str, final String str2, final boolean z) {
        C85613ym c85613ym;
        C0M4 c0m4 = this.A06;
        String strA03 = AbstractC41861sQ.A03(((C36881iW) c0m4.get()).A0C(c1o2));
        final C5H6 c5h6 = new C5H6((QuickPerformanceLogger) this.A02.get(), (Boolean) AbstractC272018e.A05(114732), str, ((C36881iW) c0m4.get()).A0A(C36881iW.A02()), c1o2 == C1O2.DIALTONE ? strA03 : "", c1o2 == C1O2.NORMAL ? strA03 : "", c1o2.toString(), ((C36881iW) c0m4.get()).A0D(c1o2), str2, false, z);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342168734501722858L, false)) {
            c5h6.A02();
            if (!z || (c85613ym = ((C59282m8) this.A03.get()).A0B) == null) {
                return;
            }
            c85613ym.A00();
            return;
        }
        Map map = this.A07;
        if (map.containsKey(c1o2)) {
            c5h6.A01();
            return;
        }
        this.A0A.get();
        boolean zBooleanValue = C5H7.A00(str).booleanValue();
        long jA05 = ((C36881iW) c0m4.get()).A05(c1o2);
        c5h6.A03(zBooleanValue, jA05 != 0 ? ((InterfaceC17960lN) this.A09.get()).now() - jA05 : 0L);
        C85613ym c85613ym2 = ((C59282m8) this.A03.get()).A0B;
        if (c85613ym2 != null) {
            c85613ym2.A02(z, str);
        }
        A06(c1o2, "fetch_attempt", str);
        ((C36881iW) c0m4.get()).A0K(c1o2);
        final String strA0H = ((C41771sF) this.A0B.get()).A0H();
        map.put(c1o2, ((C5H9) this.A01.get()).A03(fbUserSession, A00(c1o2, str), new C4LW() { // from class: X.5H8
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                this.A03(fbUserSession, c1o2, c5h6, str, strA0H, th, z);
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                this.A02(fbUserSession, (ZeroToken) obj, c1o2, c5h6, str, str2, z);
            }
        }));
    }

    public synchronized void A05(InterfaceC879347t interfaceC879347t) {
        this.A08.add(interfaceC879347t);
    }

    public void A06(C1O2 c1o2, String str, String str2) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "iorg_campaign_api_fetch");
        if (c62112rgA00.isSampled()) {
            this.A0A.get();
            Boolean boolA00 = C5H7.A00(str2);
            C0M4 c0m4 = this.A06;
            c62112rgA00.A7f("carrier_id", ((C36881iW) c0m4.get()).A0A(c1o2));
            c62112rgA00.A7f("reason", str2);
            c62112rgA00.A7f("event", str);
            c62112rgA00.A7f("fast_hash", ((C36881iW) c0m4.get()).A0E(c1o2));
            c62112rgA00.A7f("token_hash", ((C36881iW) c0m4.get()).A0F(c1o2));
            c62112rgA00.A5N("is_graphql", boolA00);
            c62112rgA00.A5N("is_dialtone", Boolean.valueOf(c1o2 == C1O2.DIALTONE));
            c62112rgA00.A5N("is_dual_token", false);
            c62112rgA00.A7f("eligibility_hash", ((C36881iW) c0m4.get()).A0C(c1o2));
            c62112rgA00.A5N("is_sdk", false);
            c62112rgA00.Beo();
        }
    }
}
