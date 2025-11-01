package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.carriersignal.CarrierSignalPingURL;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ParseException;
import org.apache.http.util.EntityUtils;
import redex.C$StoreFenceHelper;

/* renamed from: X.55a */
/* loaded from: classes4.dex */
public final class C1079655a {
    public InterfaceC17960lN A00;
    public ExecutorService A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final OX7 A0A;
    public final HashMap A0B;
    public final HashMap A0C;
    public final C0M4 A0D;

    public C1079655a() {
        this.A02 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131505);
        this.A05 = new C271818c(16702);
        this.A04 = new C271818c(65663);
        this.A07 = new C271818c(132696);
        this.A0D = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 16826);
        this.A03 = new C271818c(65727);
        this.A08 = new C271818c(16676);
        this.A0C = new HashMap();
        this.A0B = new HashMap();
        this.A06 = new C271818c(16518);
        this.A09 = new C271918d(65997);
        this.A0A = new OX7() { // from class: X.55b
            @Override // p000X.OX7
            public void C4t() {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00.A06), "fb4a_carrier_signal_v2_run");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("state", AbstractC156467Vg.A00(C0RG.A00).toLowerCase());
                    c62112rgA0A.Beo();
                }
            }

            @Override // p000X.OX7
            public void CY4(C45853LlI c45853LlI) {
                HT4 ht4A0J;
                C1BN.A0B();
                if (c45853LlI == null) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00.A06), "fb4a_carrier_signal_v2_run");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("state", AbstractC156467Vg.A00(C0RG.A01).toLowerCase(Locale.US));
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
                C1079655a c1079655a = this.A00;
                if (c45853LlI.A0O(C45852LlH.class, 1426042692) != null && (ht4A0J = C18N.A0J((HT4) c45853LlI.A0O(C45852LlH.class, 1426042692), C45851LlG.class, -1384270571, -912773242)) != null) {
                    C24750yX.A0C(ht4A0J.A0c(660173473, C45850LlF.class, 893373100));
                    ImmutableList immutableListA0c = ht4A0J.A0c(660173473, C45850LlF.class, 893373100);
                    C24750yX.A0C(immutableListA0c);
                    C0NH c0nhA0I = C18N.A0I(c1079655a.A03);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator<E> it = immutableListA0c.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        if (ht4A0V.A0t(106079) == null || ht4A0V.A0o() == null) {
                            c0nhA0I.DBI("CarrierSignalUtils", "carrier-signal-got-null-values-in-config");
                        } else {
                            String strA0t = ht4A0V.A0t(106079);
                            String strA0o = ht4A0V.A0o();
                            long intValue = ht4A0V.getIntValue(-546109589);
                            CarrierSignalPingURL carrierSignalPingURL = new CarrierSignalPingURL();
                            carrierSignalPingURL.url = strA0o;
                            carrierSignalPingURL.key = strA0t;
                            carrierSignalPingURL.cooldown = Long.valueOf(intValue);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(carrierSignalPingURL);
                        }
                    }
                    try {
                        String strA0T = C37991kY.A00().A0T(arrayListA0t);
                        if (strA0T != null) {
                            C48c c48cA0V = C18P.A0V(c1079655a.A04);
                            c48cA0V.CkF(C18N.A0T(C18O.A0N().A08), strA0T);
                            c48cA0V.commit();
                        }
                    } catch (AbstractC79203mA e) {
                        C18960nH.A0H("CarrierSignalUtils", "Failed to serialize carrier signal config", e);
                    }
                }
                if (((InterfaceC76493fQ) c1079655a.A08.get()).D7d()) {
                    c1079655a.A03(C0RG.A0N);
                }
            }
        };
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        this.A01 = executorService;
        this.A00 = interfaceC17960lN;
    }

    public static String A00(HttpResponse httpResponse) throws ParseException, IOException {
        String string = null;
        if (httpResponse == null) {
            return null;
        }
        try {
            HttpEntity entity = httpResponse.getEntity();
            C06D.A02(entity);
            string = EntityUtils.toString(entity);
            return string;
        } catch (IOException unused) {
            return string;
        }
    }

    public void A01(CarrierSignalPingURL carrierSignalPingURL, String str, int i, boolean z, boolean z2) throws NumberFormatException {
        long j;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A06), C18M.A00(413));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5N("is_success", Boolean.valueOf(z));
            c62112rgA0A.A7f("key", carrierSignalPingURL.key);
            c62112rgA0A.A7f("url", carrierSignalPingURL.url);
            try {
                j = Long.parseLong(C36881iW.A04(this.A09));
            } catch (NumberFormatException unused) {
                j = 0;
            }
            c62112rgA0A.A6X("carrier_id", Long.valueOf(j));
            c62112rgA0A.A7f("error", str);
            c62112rgA0A.A6X("http_response_code", C18N.A0l(i));
            c62112rgA0A.A5N("was_state_changed", Boolean.valueOf(z2));
            c62112rgA0A.Beo();
        }
    }

    public void A02(C48636NDo c48636NDo, Integer num) {
        long j;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A06), "fb4a_carrier_signal_v2_run");
        if (c62112rgA0A.isSampled()) {
            synchronized (c48636NDo) {
                c62112rgA0A.A6X("count_all", Long.valueOf(c48636NDo.A04));
                c62112rgA0A.A6X("count_error", Long.valueOf(c48636NDo.A00));
                c62112rgA0A.A6X("count_success", Long.valueOf(c48636NDo.A02));
                c62112rgA0A.A5N("was_state_changed", Boolean.valueOf(c48636NDo.A03));
                c62112rgA0A.A6X("count_on_cooldown", Long.valueOf(c48636NDo.A01));
                try {
                    j = Long.parseLong(C36881iW.A04(this.A09));
                } catch (NumberFormatException unused) {
                    j = 0;
                }
                c62112rgA0A.A6X("carrier_id", Long.valueOf(j));
                c62112rgA0A.A7f("state", AbstractC156467Vg.A00(num).toLowerCase());
                c62112rgA0A.Beo();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x014f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x012f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A03(Integer num) {
        List<CarrierSignalPingURL> listA0t;
        String strBGI;
        Map mapA0w;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC93744aC.A0b(65552));
        if (!((C57422hk) this.A0D.get()).A02().equals("wifi") || ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36325703813192424L, true)) {
            C0M4 c0m4 = this.A04;
            String strBGI2 = C18N.A0Q(c0m4).BGI(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A08), null);
            if (strBGI2 != null) {
                HashMap map = this.A0C;
                if (map.isEmpty() && (strBGI = C18N.A0Q(c0m4).BGI(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A07), null)) != null) {
                    try {
                        mapA0w = (Map) C37991kY.A00().A0N(new AbstractC64452vz<Map<String, Long>>() { // from class: X.7ML
                        }, strBGI);
                    } catch (IOException e) {
                        C18960nH.A0H("CarrierSignalUtils", "Error deserializing carrier ping status map", e);
                        mapA0w = AnonymousClass001.A0w();
                    }
                    map.putAll(mapA0w);
                }
                try {
                    listA0t = (List) C37991kY.A00().A0N(new AbstractC64452vz<List<CarrierSignalPingURL>>() { // from class: X.7MK
                    }, strBGI2);
                } catch (IOException e2) {
                    C18960nH.A0H("CarrierSignalUtils", "Error deserializing carrier signal config", e2);
                    listA0t = AnonymousClass001.A0t();
                }
                C06D.A02(listA0t);
                C48636NDo c48636NDo = new C48636NDo(fbUserSessionA08, this, listA0t.size());
                for (CarrierSignalPingURL carrierSignalPingURL : listA0t) {
                    FbUserSession fbUserSessionA0L = AbstractC93754aD.A0L();
                    if (C0RG.A0C != num) {
                        Boolean bool = (Boolean) this.A0B.get(carrierSignalPingURL.key);
                        if (bool == null || !bool.booleanValue()) {
                            Long l = (Long) map.get(carrierSignalPingURL.key);
                            if (l != null) {
                                if (this.A00.now() - l.longValue() < carrierSignalPingURL.cooldown.longValue() * 1000) {
                                }
                            }
                            if (carrierSignalPingURL.url != null) {
                            }
                        }
                        A01(carrierSignalPingURL, "on_cooldown", 0, false, false);
                        synchronized (c48636NDo) {
                            try {
                                c48636NDo.A01++;
                                C48636NDo.A00(c48636NDo);
                            } finally {
                            }
                        }
                    } else if (carrierSignalPingURL.url != null) {
                        C18N.A0I(this.A03).DBI(AbstractC44809L6o.A00(212), "carrier-signal-null-url");
                        synchronized (c48636NDo) {
                            try {
                                c48636NDo.A00++;
                                C48636NDo.A00(c48636NDo);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        this.A0B.put(carrierSignalPingURL.key, AnonymousClass001.A0K());
                        AbstractC93734aB.A1T(carrierSignalPingURL.key, map, this.A00.now());
                        C57412hj c57412hj = (C57412hj) this.A07.get();
                        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(c57412hj.A01)).submit(new OH4(c57412hj, carrierSignalPingURL.url));
                        C24750yX.A0C(listenableFutureSubmit);
                        C1E6.A0E(new C49926O4l(fbUserSessionA0L, carrierSignalPingURL, c48636NDo, this), listenableFutureSubmit, this.A01);
                    }
                }
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                try {
                    String strA0T = C37991kY.A00().A0T(map);
                    if (strA0T != null) {
                        C48c c48cA0V = C18P.A0V(c0m4);
                        c48cA0V.CkF(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A07), strA0T);
                        c48cA0V.commit();
                    }
                } catch (AbstractC79203mA e3) {
                    C18960nH.A0H("CarrierSignalUtils", "Failed to serialize ping status map", e3);
                }
            }
        } else {
            A02(new C48636NDo(fbUserSessionA08, this, 0), C0RG.A0Y);
        }
    }
}
