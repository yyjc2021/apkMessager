package p000X;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tso, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class RunnableC59581Tso implements Runnable {
    public static final String __redex_internal_original_name = "zzms";
    public /* synthetic */ long A00;
    public /* synthetic */ SYW A01;
    public /* synthetic */ TSo A02;
    public /* synthetic */ C57113Seg A03;
    public /* synthetic */ Object A04;

    @Override // java.lang.Runnable
    public final void run() {
        TSo tSo = this.A02;
        SYW syw = this.A01;
        Object obj = this.A04;
        long j = this.A00;
        C57113Seg c57113Seg = this.A03;
        Map map = tSo.A09;
        if (!map.containsKey(syw)) {
            map.put(syw, new PMT());
        }
        InterfaceC55566RkZ interfaceC55566RkZ = (InterfaceC56186Rxk) map.get(syw);
        Long lValueOf = Long.valueOf(j);
        AbstractC51893PMa abstractC51893PMa = (AbstractC51893PMa) interfaceC55566RkZ;
        Map map2 = abstractC51893PMa.A01;
        Collection collection = (Collection) map2.get(obj);
        if (collection == null) {
            ArrayList arrayListA0u = AnonymousClass001.A0u(3);
            if (!arrayListA0u.add(lValueOf)) {
                throw new AssertionError(AbstractC76793hO.A00(322));
            }
            abstractC51893PMa.A00++;
            map2.put(obj, arrayListA0u);
        } else if (collection.add(lValueOf)) {
            abstractC51893PMa.A00++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map map3 = tSo.A08;
        if (map3.get(syw) == null || jElapsedRealtime - AbstractC56225RyY.A0T(syw, map3) > TimeUnit.SECONDS.toMillis(30L)) {
            AnonymousClass001.A1B(syw, jElapsedRealtime, tSo.A08);
            AbstractC54599RDg abstractC54599RDg = (AbstractC54599RDg) interfaceC55566RkZ;
            Set c51897PMe = abstractC54599RDg.A01;
            if (c51897PMe == null) {
                AbstractC51893PMa abstractC51893PMa2 = (AbstractC51893PMa) abstractC54599RDg;
                c51897PMe = new C51897PMe(abstractC51893PMa2, abstractC51893PMa2.A01);
                abstractC54599RDg.A01 = c51897PMe;
            }
            for (Object obj2 : c51897PMe) {
                Collection collectionA0u = (Collection) abstractC51893PMa.A01.get(obj2);
                if (collectionA0u == null) {
                    collectionA0u = AnonymousClass001.A0u(3);
                }
                ArrayList arrayListA0v = AnonymousClass001.A0v(abstractC51893PMa.A00(obj2, collectionA0u));
                Collections.sort(arrayListA0v);
                Iterator it = arrayListA0v.iterator();
                long jA07 = 0;
                while (it.hasNext()) {
                    jA07 += AnonymousClass001.A07(it.next());
                }
                Long lValueOf2 = Long.valueOf((jA07 / arrayListA0v.size()) & Long.MAX_VALUE);
                Long lValueOf3 = Long.valueOf(TSo.A00(arrayListA0v, 100.0d) & Long.MAX_VALUE);
                Long lValueOf4 = Long.valueOf(TSo.A00(arrayListA0v, 75.0d) & Long.MAX_VALUE);
                Long lValueOf5 = Long.valueOf(TSo.A00(arrayListA0v, 50.0d) & Long.MAX_VALUE);
                Long lValueOf6 = Long.valueOf(TSo.A00(arrayListA0v, 25.0d) & Long.MAX_VALUE);
                Long lValueOf7 = Long.valueOf(TSo.A00(arrayListA0v, 0.0d) & Long.MAX_VALUE);
                C57181SiB c57181SiB = new C57181SiB();
                c57181SiB.A00 = lValueOf3;
                c57181SiB.A01 = lValueOf7;
                c57181SiB.A02 = lValueOf2;
                c57181SiB.A03 = lValueOf6;
                c57181SiB.A04 = lValueOf5;
                c57181SiB.A05 = lValueOf4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int size = arrayListA0v.size();
                SST sst = c57113Seg.A00;
                C57289SkT c57289SkT = (C57289SkT) obj2;
                TF7 tf7 = new TF7();
                tf7.A01 = sst.A03.A01() ? SYU.TYPE_THICK : SYU.TYPE_THIN;
                Integer numValueOf = Integer.valueOf(size & Integer.MAX_VALUE);
                C57153Sh6 c57153Sh6 = new C57153Sh6();
                c57153Sh6.A00 = c57289SkT;
                c57153Sh6.A02 = numValueOf;
                c57153Sh6.A01 = c57181SiB;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tf7.A00 = c57153Sh6;
                TSo.A02(syw, tSo, new C58387TCn(tf7, 0), TSo.A01(tSo));
            }
            map.remove(syw);
        }
    }
}
