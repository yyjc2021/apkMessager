package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* renamed from: X.5qL */
/* loaded from: classes4.dex */
public final class C122825qL {
    public C273418w A00;

    public List A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C122835qM c122835qM = (C122835qM) C273418w.A0D(this.A00);
        C122915qV c122915qV = (C122915qV) C273418w.A0D(c122835qM.A02);
        C122915qV.A01(c122915qV).markerStart(628361321, 699);
        C122915qV.A01(c122915qV).markerAnnotate(628361321, 699, "cache_operation", "read");
        C122915qV.A01(c122915qV).markerAnnotate(628361321, 699, "logger_version", 0);
        C122915qV.A00(c122915qV).now();
        C122855qP c122855qP = (C122855qP) C273418w.A0D(c122835qM.A01);
        C122915qV c122915qV2 = (C122915qV) C273418w.A0D(c122855qP.A03);
        C122915qV.A01(c122915qV2).markerPoint(628361321, 699, "search_contacts_start");
        C122915qV.A00(c122915qV2).now();
        if (!c122855qP.A04.A00()) {
            c122855qP.A06 = C0RG.A0C;
            C122875qR c122875qR = c122855qP.A04;
            c122875qR.A04 = 0L;
            c122875qR.A05 = false;
            c122855qP.A05.clear();
        }
        InterfaceC164237lo interfaceC164237lo = c122855qP.A05;
        Locale locale = Locale.ROOT;
        List<C123255rC> listCuH = interfaceC164237lo.CuH(AbstractC93734aB.A1B(locale, str));
        C122915qV c122915qV3 = (C122915qV) C273418w.A0D(c122855qP.A03);
        int size = listCuH.size();
        C122915qV.A01(c122915qV3).markerPoint(628361321, 699, "search_contacts_end");
        C122915qV.A01(c122915qV3).markerAnnotate(628361321, 699, AbstractC22351AkC.A00(56), size);
        C122915qV.A00(c122915qV3).now();
        C122925qY c122925qY = (C122925qY) C273418w.A0D(c122835qM.A06);
        C122915qV c122915qV4 = (C122915qV) C273418w.A0D(c122925qY.A01);
        C122915qV.A01(c122915qV4).markerPoint(628361321, 699, "search_threads_start");
        C122915qV.A00(c122915qV4).now();
        if (!c122925qY.A04.A00()) {
            c122925qY.A06 = C0RG.A0C;
            C122875qR c122875qR2 = c122925qY.A04;
            c122875qR2.A04 = 0L;
            c122875qR2.A05 = false;
            c122925qY.A05.clear();
        }
        List<C123125qv> listCuH2 = c122925qY.A05.CuH(AbstractC93734aB.A1B(locale, str));
        C122915qV c122915qV5 = (C122915qV) C273418w.A0D(c122925qY.A01);
        int size2 = listCuH2.size();
        C122915qV.A01(c122915qV5).markerPoint(628361321, 699, "search_threads_end");
        C122915qV.A01(c122915qV5).markerAnnotate(628361321, 699, AnonymousClass000.A00(32), size2);
        C122915qV.A00(c122915qV5).now();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        for (C123125qv c123125qv : listCuH2) {
            linkedHashMapA10.put(c123125qv.A02.A0i.toString(), c123125qv);
        }
        for (C123255rC c123255rC : listCuH) {
            linkedHashMapA10.put(c123255rC.A02.A17, c123255rC);
        }
        Collection collectionValues = linkedHashMapA10.values();
        C273418w.A0G(c122835qM.A03);
        List listA00 = TI8.A00(collectionValues);
        C273418w.A0G(c122835qM.A04);
        List listA0p = AbstractC12100Xa.A0p(listA00, C18N.A08(C1CO.A03(), 72622919109444807L));
        G6v g6v = (G6v) C273418w.A0D(c122835qM.A05);
        C273418w.A0D(c122835qM.A04);
        List listA002 = g6v.A00(C18N.A1X(C1CO.A05(c122835qM.A00), 72343054744430033L) ? ClientDataSourceIdentifier.A0h : ClientDataSourceIdentifier.A0K, null, listA0p);
        C122915qV c122915qV6 = (C122915qV) C273418w.A0D(c122835qM.A02);
        C122915qV.A01(c122915qV6).markerAnnotate(628361321, 699, "total_result_count", listA002.size());
        C122915qV.A01(c122915qV6).markerEnd(628361321, 699, (short) 2);
        C122915qV.A00(c122915qV6).now();
        listA002.size();
        return listA002;
    }
}
