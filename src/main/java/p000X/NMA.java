package p000X;

import android.text.TextUtils;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.endtoend.EndToEnd;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NMA {
    public Object A00;
    public AbstractC38141kx A01;
    public final C06A A02 = ECF.A0E(0);
    public final C47645Mlo A03;
    public final NMA A04;
    public final String A05;

    public NMA(C47645Mlo c47645Mlo, NMA nma, Object obj, String str) {
        this.A04 = nma;
        this.A05 = str;
        this.A00 = obj;
        this.A03 = c47645Mlo;
    }

    /* JADX WARN: Removed duplicated region for block: B:269:0x02bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(NMA nma, String str, String str2, String str3, String str4, String str5) {
        HandlerC55882eb handlerC55882eb;
        Runnable runnable;
        String strA0r;
        AbstractC38141kx abstractC38141kxA0E;
        C47645Mlo c47645Mlo = nma.A03;
        if (c47645Mlo == null) {
            throw AnonymousClass001.A0P("Your log context doesn't have a handler reference");
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        do {
            HashMap mapA0w2 = AnonymousClass001.A0w();
            if (nma.A04() != null) {
                C4GG it = nma.A04().iterator();
                while (it.hasNext()) {
                    AbstractC48391N2e abstractC48391N2e = (AbstractC48391N2e) it.next();
                    if (!"tracking".equals(abstractC48391N2e.A00)) {
                        if (!"type".equals(abstractC48391N2e.A00)) {
                            mapA0w2.put(abstractC48391N2e.A00, abstractC48391N2e);
                        } else if ("type".equals(abstractC48391N2e.A00)) {
                            Object objA00 = abstractC48391N2e.A00();
                            if (!(objA00 instanceof C46922MWl)) {
                                throw AnonymousClass001.A0L("For adding tracking node reference you should use the TrackingNodeHelper class");
                            }
                            ImmutableList.Builder builder = ImmutableList.builder();
                            builder.addAll(immutableListM410of);
                            immutableListM410of = ECF.A14(builder, objA00);
                        } else {
                            continue;
                        }
                    }
                }
            }
            ImmutableList.Builder builder2 = ImmutableList.builder();
            builder2.addAll(immutableListM410of2);
            immutableListM410of2 = ECF.A14(builder2, nma.A05);
            if (nma.A04 == null) {
                C77173i9 c77173i9A0W = AbstractC44810L6p.A0W(C38941mF.A00);
                Iterator<E> it2 = immutableListM410of.iterator();
                while (it2.hasNext()) {
                    C46922MWl c46922MWl = (C46922MWl) it2.next();
                    C2L6 c2l6A0v = AbstractC93734aB.A0v();
                    c2l6A0v.A0n("type", c46922MWl.A01);
                    int i = c46922MWl.A00;
                    if (i > -2) {
                        c2l6A0v.A0n("index", i);
                    }
                    c77173i9A0W.A0h(c2l6A0v);
                }
                LNA lna = new LNA("tracking_nodes");
                lna.A00 = c77173i9A0W;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mapA0w2.put("tracking_nodes", lna);
                LNC lnc = new LNC(C18M.A00(1482), immutableListM410of2.isEmpty() ? "" : (String) C18N.A0p(immutableListM410of2));
                mapA0w2.put(((AbstractC48391N2e) lnc).A00, lnc);
                AbstractC38141kx abstractC38141kxA03 = nma.A03();
                if (abstractC38141kxA03 != null) {
                    LNA lna2 = new LNA("tracking");
                    lna2.A00 = abstractC38141kxA03;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mapA0w2.put("tracking", lna2);
                }
                int iHashCode = nma.hashCode();
                LN9 ln9 = new LN9("log_context_hash");
                ln9.A00 = iHashCode;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mapA0w2.put("log_context_hash", ln9);
            }
            mapA0w.putAll(mapA0w2);
            nma = nma.A04;
        } while (nma != null);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
        if (immutableMapCopyOf.containsKey("TAP_REGISTERED_KEY") && immutableMapCopyOf.containsKey("IMPRESSION_REGISTERED_KEY")) {
            return;
        }
        Ft6 ft6 = c47645Mlo.A00;
        HashMap mapA0w3 = AnonymousClass001.A0w();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new LNC("pigeon_reserved_keyword_module", str2));
        arrayListA0t.add(new LNC("pigeon_reserved_keyword_obj_type", str4));
        if (str3 != null) {
            arrayListA0t.add(new LNC(C18M.A00(MinidumpReader.MODULE_FULL_SIZE), str3));
        }
        if (str != null) {
            arrayListA0t.add(new LNC(C18M.A00(919), str));
        }
        if (str5 != null) {
            arrayListA0t.add(new LNC("event_trace_id", str5));
        }
        arrayListA0t.add(new LNC(TraceFieldType.AdhocEventName, AbstractC93724aA.A00(168)));
        LN8 ln8 = new LN8(AbstractC76793hO.A00(3));
        ln8.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Iterator itA0x = AbstractC44810L6p.A0x(ln8, arrayListA0t);
        while (itA0x.hasNext()) {
            AbstractC48391N2e abstractC48391N2e2 = (AbstractC48391N2e) itA0x.next();
            mapA0w3.put(abstractC48391N2e2.A00, abstractC48391N2e2);
        }
        A01(immutableMapCopyOf, "tracking", mapA0w3);
        A01(immutableMapCopyOf, "tracking_nodes", mapA0w3);
        A01(immutableMapCopyOf, "is_open_application", mapA0w3);
        A01(immutableMapCopyOf, C18M.A00(1373), mapA0w3);
        A01(immutableMapCopyOf, C18M.A00(339), mapA0w3);
        A01(immutableMapCopyOf, C18M.A00(2224), mapA0w3);
        String strA00 = C18M.A00(1445);
        if (immutableMapCopyOf.containsKey(strA00)) {
            mapA0w3.put(strA00, immutableMapCopyOf.get(strA00));
            A01(immutableMapCopyOf, C18M.A00(1443), mapA0w3);
            A01(immutableMapCopyOf, "log_context_hash", mapA0w3);
            A01(immutableMapCopyOf, C18M.A00(2213), mapA0w3);
            A01(immutableMapCopyOf, C18M.A00(2229), mapA0w3);
        }
        C55872ea c55872ea = (C55872ea) ft6.A00.get();
        synchronized (c55872ea) {
            try {
                c55872ea.A03.now();
                C672332t c672332tA00 = C672332t.A00(mapA0w3);
                boolean z = c672332tA00.A0O;
                String str6 = c672332tA00.A0L;
                if (z == AnonymousClass001.A1S(str6)) {
                    try {
                        if (c55872ea.A00 != null) {
                            throw AnonymousClass001.A0P("MediaMetrics Event Is Set Previously");
                        }
                    } catch (IllegalStateException unused) {
                        C55872ea.A06(c55872ea, "mm_event_override");
                    }
                    c55872ea.A00 = c672332tA00;
                    HandlerC55882eb handlerC55882eb2 = c55872ea.A04;
                    Runnable runnable2 = c55872ea.A0C;
                    handlerC55882eb2.removeCallbacks(runnable2);
                    handlerC55882eb2.postDelayed(runnable2, 10000L);
                    HashMap mapA0w4 = AnonymousClass001.A0w();
                    Iterator itA10 = AnonymousClass001.A10(mapA0w3);
                    while (itA10.hasNext()) {
                        AbstractC93754aD.A1P(mapA0w4, AnonymousClass001.A13(itA10));
                    }
                    C672332t c672332tA002 = C672332t.A00(mapA0w4);
                    if (((C1SY) c55872ea.A0A.get()).A01) {
                        if (c55872ea.A01 != null) {
                            c55872ea.A01 = null;
                        }
                        c55872ea.A01 = c672332tA002;
                        C55872ea.A04(c55872ea);
                        handlerC55882eb = c55872ea.A05;
                        runnable = c55872ea.A0D;
                        handlerC55882eb.postDelayed(runnable, 10000L);
                    }
                } else if (z && str6 == null) {
                    AbstractC93764aE.A0i();
                    C55872ea.A07(c55872ea, "mm_event_override");
                    c55872ea.A02 = c672332tA00;
                    handlerC55882eb = c55872ea.A04;
                    runnable = c55872ea.A0E;
                    handlerC55882eb.removeCallbacks(runnable);
                    handlerC55882eb.postDelayed(runnable, 10000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C48234Mwt c48234Mwt = AbstractC47608MlD.A00;
        if (c48234Mwt.A00()) {
            AbstractC48391N2e abstractC48391N2e3 = (AbstractC48391N2e) mapA0w3.get("tracking");
            if (abstractC48391N2e3 != null) {
                Object objA002 = abstractC48391N2e3.A00();
                C24750yX.A0K(objA002, AbstractC93724aA.A00(189));
                C77173i9 c77173i9 = (C77173i9) objA002;
                if (c77173i9._children.isEmpty() || (abstractC38141kxA0E = c77173i9.A0E(0)) == null || (strA0r = abstractC38141kxA0E.A0L()) == null || !AbstractC18130li.A0V(strA0r, "adid", false)) {
                    strA0r = "";
                }
            }
            if (!c48234Mwt.A00() || strA0r.equals("")) {
                return;
            }
            JSONObject jSONObjectA18 = C18N.A18(strA0r);
            if (jSONObjectA18.has("ei")) {
                strA0r = AbstractC44810L6p.A0r("ei", jSONObjectA18);
            }
            Iterator itA0z = C18N.A0z(AbstractC47608MlD.A02);
            while (itA0z.hasNext()) {
                C24750yX.A0C(itA0z.next());
                C1BN.A0A();
                if (C18N.A1X(C1CO.A03(), 72342706852144167L) && ((NDB) NDB.A02.getValue()).A01.get(strA0r) == 0) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Clicked on an ad without an impression: ei: ");
                    sbA0k.append(strA0r);
                    String strA0Z = AnonymousClass001.A0Z(mapA0w3, ", clickData: ", sbA0k);
                    C24750yX.A0G(strA0Z, 1);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C1BN.A0A();
                    NDB ndb = AbstractC47608MlD.A01;
                    Collection collectionEntrySet = ndb.A01.entrySet();
                    C24750yX.A0C(collectionEntrySet);
                    String strA0b = AbstractC12100Xa.A0b("\n", "", "", collectionEntrySet, C75203ce.A00, -1);
                    Collection collectionEntrySet2 = ndb.A00.entrySet();
                    C24750yX.A0C(collectionEntrySet2);
                    String strA0b2 = AbstractC12100Xa.A0b("\n", "", "", collectionEntrySet2, C75193cd.A00, -1);
                    boolean zA1X = C18N.A1X(C1CO.A03(), 72342706852013093L);
                    if (!EndToEnd.isRunningEndToEndTest()) {
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A03(), 72342706852144167L)) {
                            InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("FB4A_TRACEGUARD_PROD_ERROR", 68616193);
                            interfaceC09250JqACl.A8c("error_message", strA0Z);
                            interfaceC09250JqACl.A8c("impression_cache_contents", strA0b);
                            interfaceC09250JqACl.A8c("click_cache_contents", strA0b2);
                            interfaceC09250JqACl.report();
                        }
                    }
                    if (zA1X && EndToEnd.isRunningEndToEndTest()) {
                        throw AnonymousClass001.A0T(AbstractC18280lx.A0m(AbstractC10760Rg.A15("\n              [TraceGuard] ", strA0Z, "\n\n              Impression Cache Contents:\n              ", strA0b, "\n\n              Click Cache Contents:\n              ", strA0b2, "\n            ")));
                    }
                }
            }
        }
    }

    public static void A01(ImmutableMap immutableMap, Object obj, AbstractMap abstractMap) {
        if (immutableMap.containsKey(obj)) {
            abstractMap.put(obj, immutableMap.get(obj));
        }
    }

    private ImmutableSet A04() {
        ImmutableSet immutableSetA08;
        if (this.A03 == null) {
            return RegularImmutableSet.A05;
        }
        synchronized (this) {
            C06A c06a = this.A02;
            immutableSetA08 = c06a.isEmpty() ? RegularImmutableSet.A05 : ImmutableSet.A08(c06a.values());
        }
        return immutableSetA08;
    }

    public AbstractC48391N2e A02(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this) {
            C06A c06a = this.A02;
            if (c06a.isEmpty()) {
                return null;
            }
            return (AbstractC48391N2e) c06a.get(str);
        }
    }

    public synchronized AbstractC38141kx A03() {
        AbstractC38141kx abstractC38141kxA03;
        abstractC38141kxA03 = this.A01;
        if (abstractC38141kxA03 == null) {
            NMA nma = this.A04;
            abstractC38141kxA03 = nma == null ? null : nma.A03();
        }
        return abstractC38141kxA03;
    }

    public synchronized void A05(AbstractC38141kx abstractC38141kx) {
        this.A01 = abstractC38141kx;
    }

    public void A06(String str) {
        String strA00 = C18M.A00(339);
        if (this.A03 != null) {
            synchronized (this) {
                this.A02.put(strA00, new LNC(strA00, str));
            }
        }
    }
}
