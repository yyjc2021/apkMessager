package p000X;

import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import com.meta.common.appcontext.AppContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HcM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36734HcM {
    public final C36724HcC A00;
    public final L00 A01;
    public final C36731HcJ A02;
    public final InterfaceC44376Kve A06;
    public final InterfaceC44376Kve A07;
    public final Set A04 = AbstractC165607oQ.A1B();
    public final Map A03 = C18N.A10();
    public final ConcurrentHashMap A05 = new ConcurrentHashMap();

    public C36734HcM(C36724HcC c36724HcC, L00 l00, InterfaceC44376Kve interfaceC44376Kve, InterfaceC44376Kve interfaceC44376Kve2, C36731HcJ c36731HcJ) {
        this.A06 = interfaceC44376Kve;
        this.A01 = l00;
        this.A02 = c36731HcJ;
        this.A00 = c36724HcC;
        this.A07 = interfaceC44376Kve2;
    }

    public static final LinkedHashMap A00(Map map, Map map2) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map2);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            linkedHashMapA10.put(key, map.containsKey(value) ? map.get(value) : null);
        }
        return linkedHashMapA10;
    }

    public static final List A01(C36734HcM c36734HcM, C36884Het c36884Het, AbstractC36875Hek abstractC36875Hek, Integer num, Long l, C03R c03r, boolean z) {
        C36878Hen c36878Hen;
        LEF lef;
        C36876Hel c36876Hel;
        C36930Hfg c36930Hfg = (C36930Hfg) c03r.first;
        Object obj = c03r.second;
        if (c36930Hfg == null) {
            if (abstractC36875Hek instanceof C36880Hep) {
                C36880Hep c36880Hep = (C36880Hep) abstractC36875Hek;
                c36876Hel = new C36876Hel(c36880Hep.A00, c36880Hep.A01, c36880Hep.A02, c36880Hep.A03);
            } else {
                c36876Hel = (C36876Hel) abstractC36875Hek;
            }
            return C24750yX.A07(new C39368Inp(AbstractC36920HfU.A00(c36884Het, (C36884Het) obj), AbstractC36877Hem.A00(c36734HcM.A00, c36876Hel), AnonymousClass001.A0P("Expected a valid component query response but found empty")));
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List<JZU> list = c36930Hfg.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (JZU jzu : list) {
            C36724HcC c36724HcC = c36734HcM.A00;
            String str = jzu.A02;
            Map mapA00 = jzu.A05;
            if (mapA00 == null) {
                mapA00 = A00(abstractC36875Hek instanceof C36876Hel ? ((C36876Hel) abstractC36875Hek).A00 : ((C36880Hep) abstractC36875Hek).A03, jzu.A04);
            }
            C24750yX.A0G(str, 1);
            C24750yX.A0G(mapA00, 2);
            arrayListA1R.add(new LEE(c36724HcC, str, mapA00).A01());
        }
        for (JZU jzu2 : list) {
            Map mapA002 = jzu2.A05;
            String str2 = jzu2.A02;
            if (mapA002 != null) {
                C24750yX.A0G(str2, 1);
                c36878Hen = new C36878Hen(600L);
                lef = LEF.A03;
            } else {
                mapA002 = A00(abstractC36875Hek instanceof C36880Hep ? ((C36880Hep) abstractC36875Hek).A04 : ((C36876Hel) abstractC36875Hek).A01, jzu2.A04);
                c36878Hen = abstractC36875Hek.A01;
                lef = abstractC36875Hek.A00;
            }
            C36876Hel c36876Hel2 = new C36876Hel(lef, c36878Hen, str2, mapA002);
            String strA00 = AbstractC36877Hem.A00(c36734HcM.A00, c36876Hel2);
            C36926Hfc c36926Hfc = new C36926Hfc(jzu2.A03, C17700kr.A00);
            C36924Hfa c36924Hfa = jzu2.A00;
            BloksComponentQueryResources bloksComponentQueryResources = jzu2.A01;
            A02(c36924Hfa, c36734HcM, c36876Hel2, c36926Hfc, bloksComponentQueryResources, num, l, z);
            C36884Het c36884Het2 = (C36884Het) obj;
            arrayListA0t.add(new C36890Hez(c36924Hfa, AbstractC36920HfU.A00(c36884Het, c36884Het2), strA00, z));
            if (bloksComponentQueryResources != null) {
                arrayListA0t.add(new C36965HgF(AbstractC36920HfU.A00(c36884Het, c36884Het2), bloksComponentQueryResources, strA00, z));
            }
        }
        return arrayListA0t;
    }

    public static final void A02(C36924Hfa c36924Hfa, C36734HcM c36734HcM, C36876Hel c36876Hel, C36926Hfc c36926Hfc, BloksComponentQueryResources bloksComponentQueryResources, Integer num, Long l, boolean z) {
        try {
            c36734HcM.A02.A00(c36876Hel).A02(c36924Hfa, new LEE(c36734HcM.A00, ((AbstractC36875Hek) c36876Hel).A02, c36876Hel.A00), ((AbstractC36875Hek) c36876Hel).A00, ((AbstractC36875Hek) c36876Hel).A01, c36926Hfc, bloksComponentQueryResources, num, l, z);
        } catch (Exception e) {
            AbstractC36971HgL.A02("BloksComponentQueryFetcher", AbstractC93744aC.A0v("Component query fetcher successfully fetched from network but failed to write to cache: %s", Arrays.copyOf(new Object[]{e.getMessage()}, 1)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0042 A[PHI: r9
      0x0042: PHI (r9v3 boolean) = (r9v0 boolean), (r9v4 boolean) binds: [B:11:0x0040, B:9:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(AbstractC36875Hek abstractC36875Hek, String str, Executor executor, Function1 function1, Function1 function12, boolean z) {
        boolean z2;
        InterfaceC44376Kve interfaceC44376Kve;
        C24750yX.A0G(str, 0);
        AbstractC93764aE.A0k(1, abstractC36875Hek, executor, function1);
        String str2 = abstractC36875Hek.A02;
        Map map = this.A03;
        Set set = (Set) map.get(str);
        LEF lef = abstractC36875Hek.A00;
        if (set != null) {
            map.put(str, AbstractC061104s.A01(lef, set));
            return;
        }
        Set setSingleton = Collections.singleton(lef);
        C24750yX.A0C(setSingleton);
        map.put(str, setSingleton);
        C36724HcC c36724HcC = this.A00;
        if (c36724HcC != null) {
            z2 = true;
            if (c36724HcC.A00.A01(str2) == null) {
                z2 = false;
                if (c36724HcC != null) {
                    C24750yX.A0G(str2, 1);
                }
            }
        }
        C39360Inh c39360Inh = new C39360Inh("component_query_fetcher");
        c39360Inh.A03("query_src", "www");
        C36934Hfk c36934Hfk = new C36934Hfk(this, c39360Inh, abstractC36875Hek, str, C18N.A10(), C18N.A10(), executor, function12, function1, z);
        c39360Inh.A02("request_start", this.A01.currentMonotonicTimestamp());
        if (z2) {
            AppContext.A01();
            if (((C1E2) AbstractC272018e.A05(67710)).A02()) {
                c39360Inh.A03("query_src", "www");
                interfaceC44376Kve = this.A06;
            } else {
                c39360Inh.A03("query_src", "cdn");
                if (c36724HcC == null) {
                    return;
                } else {
                    interfaceC44376Kve = c36724HcC.A02;
                }
            }
        }
        interfaceC44376Kve.ATb(lef, c36934Hfk, str2, abstractC36875Hek instanceof C36880Hep ? ((C36880Hep) abstractC36875Hek).A04 : ((C36876Hel) abstractC36875Hek).A01, executor);
    }
}
