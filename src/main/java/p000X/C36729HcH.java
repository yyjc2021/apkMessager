package p000X;

import android.util.JsonReader;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.instagram.common.bloks.componentquery.cache.ComponentQueryDiskCacheRecord;
import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.FutureTask;
import redex.C$StoreFenceHelper;

/* renamed from: X.HcH */
/* loaded from: classes8.dex */
public final class C36729HcH {
    public final C36722HcA A00;
    public final C36730HcI A01;
    public final C0Js A02;
    public final L00 A03;

    public C36729HcH(C36722HcA c36722HcA, C36730HcI c36730HcI, L00 l00) {
        C24750yX.A0G(l00, 3);
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        this.A01 = c36730HcI;
        this.A00 = c36722HcA;
        this.A03 = l00;
        this.A02 = realtimeSinceBootClock;
    }

    public static final C03R A00(LEE lee, LEF lef, C39357Ine c39357Ine, C36729HcH c36729HcH, C36878Hen c36878Hen, J97 j97, long j, long j2) {
        C03R c03rA17;
        L00 l00 = c36729HcH.A03;
        long jCurrentMonotonicTimestamp = l00.currentMonotonicTimestamp();
        ComponentQueryDiskCacheRecord componentQueryDiskCacheRecord = j97.A01;
        if (componentQueryDiskCacheRecord == null || !c36878Hen.A01(lef, componentQueryDiskCacheRecord.responseTimestampMs, j)) {
            return null;
        }
        String str = componentQueryDiskCacheRecord.data.initialResponse;
        C17700kr c17700kr = C17700kr.A00;
        try {
            AbstractC36436HSr.A1W("ComponentQueryParser", "parseWithExternalVariableEntries");
            if (str == null || str.length() == 0) {
                AbstractC36971HgL.A02("Expected a valid component query response but found empty", "ComponentQueryParser");
                c03rA17 = C18N.A17(null, new C39365Inm());
            } else {
                long jCurrentMonotonicTimestamp2 = l00.currentMonotonicTimestamp();
                try {
                    JsonReader jsonReader = new JsonReader(new StringReader(str));
                    try {
                        C36524HXb c36524HXb = new C36524HXb(jsonReader);
                        c36524HXb.BlV();
                        C36935Hfl c36935HflA00 = AbstractC36936Hfm.A00(c36524HXb);
                        if (c36935HflA00.A00 == null) {
                            AbstractC36971HgL.A02("Expected a valid set of components but found none", "ComponentQueryParser");
                            c03rA17 = C18N.A17(null, new C39365Inm());
                            jsonReader.close();
                        } else {
                            long jCurrentMonotonicTimestamp3 = l00.currentMonotonicTimestamp();
                            C36924Hfa c36924HfaA00 = AbstractC36937Hfn.A00(c36935HflA00, c17700kr);
                            long jCurrentMonotonicTimestamp4 = l00.currentMonotonicTimestamp();
                            C39359Ing c39359Ing = new C39359Ing("component_query_parser");
                            c39359Ing.A02("parse_start", jCurrentMonotonicTimestamp2);
                            c39359Ing.A02("json_parse_start", jCurrentMonotonicTimestamp2);
                            c39359Ing.A02("json_parse_end", jCurrentMonotonicTimestamp3);
                            c03rA17 = AbstractC36874Hej.A01(c39359Ing, c36924HfaA00, jCurrentMonotonicTimestamp4);
                            jsonReader.close();
                        }
                    } finally {
                    }
                } catch (Exception e) {
                    AbstractC36971HgL.A03("ComponentQueryParser", e);
                    c03rA17 = C18N.A17(null, new C39365Inm());
                }
            }
            AbstractC40851qU.A00();
            List list = componentQueryDiskCacheRecord.data.extensions;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C03R c03rA172 = C18N.A17(strA0h, C41609JkP.A00(strA0h));
                C24750yX.A0G(c17700kr, 3);
                C40313J9i c40313J9i = new C40313J9i();
                c40313J9i.A00 = null;
                c40313J9i.A02 = c03rA172;
                c40313J9i.A01 = c17700kr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1R.add(c40313J9i);
            }
            C36924Hfa c36924Hfa = (C36924Hfa) c03rA17.first;
            Object obj = c03rA17.second;
            if (c36924Hfa == null) {
                return null;
            }
            c36729HcH.A01.A00(c36924Hfa, lee, lef, c36878Hen, componentQueryDiskCacheRecord.resources, componentQueryDiskCacheRecord.responseTimestampMs, true);
            C36925Hfb c36925Hfb = new C36925Hfb(c36924Hfa, lef, componentQueryDiskCacheRecord.resources, null, arrayListA1R, componentQueryDiskCacheRecord.responseTimestampMs, true);
            c39357Ine.A03("cache_src", "disk");
            c39357Ine.A02("read_start", j2);
            c39357Ine.A02("read_end", jCurrentMonotonicTimestamp);
            return C18N.A17(c36925Hfb, AbstractC36920HfU.A00(j97.A00, (C36884Het) obj, new C39361Ini(C05A.A0A(c39357Ine.A02), C05A.A0A(c39357Ine.A01))));
        } catch (Throwable th) {
            AbstractC40851qU.A00();
            throw th;
        }
    }

    public C36735HcN A01(InterfaceC44378Kvg interfaceC44378Kvg) {
        C36735HcN c36735HcN;
        C36730HcI c36730HcI = this.A01;
        C36733HcL c36733HcL = new C36733HcL(interfaceC44378Kvg, 1);
        try {
            AbstractC36436HSr.A1W("BloksComponentQueryLRUMemoryCache", "getSnapshotAndSubscribe");
            synchronized (c36730HcI.A04) {
                c36735HcN = new C36735HcN(c36730HcI.A03.A00(c36733HcL), new HYR(c36730HcI.A00));
            }
            AbstractC40851qU.A00();
            return new C36735HcN(c36735HcN.A01, new HYS(((HYR) c36735HcN.A00).A00));
        } catch (Throwable th) {
            AbstractC40851qU.A00();
            throw th;
        }
    }

    public final void A02(C36924Hfa c36924Hfa, LEE lee, LEF lef, C36878Hen c36878Hen, C36926Hfc c36926Hfc, BloksComponentQueryResources bloksComponentQueryResources, Integer num, Long l, boolean z) {
        C24750yX.A0G(num, 3);
        long jLongValue = l != null ? l.longValue() : this.A02.now();
        if (AbstractC36918HfS.A01(num) && c36924Hfa != null) {
            this.A01.A00(c36924Hfa, lee, lef, c36878Hen, bloksComponentQueryResources, jLongValue, z);
        }
        if (AbstractC36918HfS.A00(num)) {
            C36722HcA c36722HcA = this.A00;
            c36722HcA.A04.execute(new FutureTask(new CallableC36922HfW(c36722HcA, lee, c36926Hfc, bloksComponentQueryResources, lee.A01(), jLongValue)));
        }
    }

    public final void A03(LEE lee, Integer num) {
        C24750yX.A0I(lee, num);
        if (AbstractC36918HfS.A01(num)) {
            this.A01.A01(lee);
        }
        if (AbstractC36918HfS.A00(num)) {
            C36722HcA c36722HcA = this.A00;
            c36722HcA.A04.execute(new FutureTask(new CallableC43214Kaw(c36722HcA, lee, lee.A01(), 0)));
        }
    }

    public final void A04(Integer num) {
        C24750yX.A0G(num, 0);
        if (AbstractC36918HfS.A01(num)) {
            C36730HcI c36730HcI = this.A01;
            try {
                AbstractC36436HSr.A1W("BloksComponentQueryLRUMemoryCache", "clear");
                synchronized (c36730HcI.A04) {
                    C17340kF c17340kF = c36730HcI.A02;
                    C17340kF.A00(c17340kF, -1);
                    LinkedHashMap linkedHashMapA06 = c17340kF.A06();
                    c36730HcI.A00 = linkedHashMapA06;
                    c36730HcI.A03.A01(new HYR(linkedHashMapA06));
                }
            } finally {
                AbstractC40851qU.A00();
            }
        }
        if (AbstractC36918HfS.A00(num)) {
            C36722HcA c36722HcA = this.A00;
            c36722HcA.A04.execute(new FutureTask(new CallableC36721Hc9(c36722HcA, 1)));
        }
    }
}
