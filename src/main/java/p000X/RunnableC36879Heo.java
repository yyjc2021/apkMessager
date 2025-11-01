package p000X;

import com.instagram.common.bloks.componentquery.cache.DiskCacheMetadata;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* renamed from: X.Heo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36879Heo implements Runnable {
    public static final String __redex_internal_original_name = "BloksComponentQueryStore$fetch$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ LEF A01;
    public final /* synthetic */ C36738HcQ A02;
    public final /* synthetic */ InterfaceC44482KxO A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;
    public final /* synthetic */ Set A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public RunnableC36879Heo(LEF lef, C36738HcQ c36738HcQ, InterfaceC44482KxO interfaceC44482KxO, String str, Map map, Set set, long j, boolean z, boolean z2) {
        this.A06 = set;
        this.A05 = map;
        this.A04 = str;
        this.A00 = j;
        this.A02 = c36738HcQ;
        this.A01 = lef;
        this.A07 = z;
        this.A08 = z2;
        this.A03 = interfaceC44482KxO;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        Set setKeySet = this.A06;
        if (setKeySet == null) {
            setKeySet = this.A05.keySet();
        }
        String str = this.A04;
        Map map = this.A05;
        long j = this.A00;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            if (setKeySet.contains(entry.getKey())) {
                linkedHashMapA10.put(entry.getKey(), entry.getValue());
            }
        }
        C36738HcQ c36738HcQ = this.A02;
        C24750yX.A0G(str, 1);
        C36880Hep c36880Hep = new C36880Hep(this.A01, new C36878Hen(j), str, map, setKeySet);
        C36734HcM c36734HcM = c36738HcQ.A05;
        boolean z = this.A07;
        Executor executor = c36738HcQ.A0D;
        C36887Hew c36887Hew = new C36887Hew(c36738HcQ, map, this.A03, c36880Hep, str, 1, this.A08);
        C36872Heh c36872Heh = new C36872Heh(c36738HcQ, 26);
        C24750yX.A0G(executor, 2);
        String str2 = ((AbstractC36875Hek) c36880Hep).A02;
        String str3 = c36880Hep.A02;
        Map map2 = c36880Hep.A03;
        C36876Hel c36876Hel = new C36876Hel(c36880Hep.A00, c36880Hep.A01, str3, map2);
        Map map3 = c36876Hel.A00;
        C36724HcC c36724HcC = c36734HcM.A00;
        LEE lee = new LEE(c36724HcC, str2, map3);
        String strA00 = AbstractC36877Hem.A00(c36724HcC, c36876Hel);
        StringBuilder sbA0n = AnonymousClass001.A0n(strA00);
        sbA0n.append(':');
        C36878Hen c36878Hen = ((AbstractC36875Hek) c36880Hep).A01;
        sbA0n.append(c36878Hen.A00);
        String string = sbA0n.toString();
        Set set = c36734HcM.A04;
        if (set.contains(string)) {
            return;
        }
        set.add(string);
        C36729HcH c36729HcHA00 = c36734HcM.A02.A00(c36880Hep);
        LEF lef = ((AbstractC36875Hek) c36880Hep).A00;
        C36881Heq c36881Heq = new C36881Heq(c36734HcM, c36880Hep, string, str2, strA00, executor, c36872Heh, c36887Hew, z);
        long jNow = c36729HcHA00.A02.now();
        C39357Ine c39357Ine = new C39357Ine("write_through_cache");
        c39357Ine.A03("query_src", "cache");
        String strA01 = lee.A01();
        AbstractC36927Hfd abstractC36927HfdDEX = c36729HcHA00.A01.DEX(lee);
        if (abstractC36927HfdDEX != null && (abstractC36927HfdDEX instanceof C36925Hfb)) {
            if (c36878Hen.A01(abstractC36927HfdDEX.A01, abstractC36927HfdDEX.A00, jNow)) {
                c36881Heq.invoke(new C36966HgG(AbstractC36874Hej.A00(c39357Ine, abstractC36927HfdDEX)));
                return;
            }
        } else if (z) {
            C36722HcA c36722HcA = c36729HcHA00.A00;
            C24750yX.A0G(strA01, 0);
            DiskCacheMetadata diskCacheMetadata = (DiskCacheMetadata) ((Map) c36722HcA.A05.get()).get(strA01);
            if (diskCacheMetadata != null && c36878Hen.A00(diskCacheMetadata.responseCreatedTimestampMs, jNow)) {
                c36881Heq.invoke(new C36966HgG(AbstractC36874Hej.A00(c39357Ine, new C39369Inq(lef, diskCacheMetadata.resources, diskCacheMetadata.responseCreatedTimestampMs))));
                C43790KlC c43790KlC = new C43790KlC(lee, lef, c39357Ine, c36729HcHA00, c36878Hen, c36881Heq, jNow, c36729HcHA00.A03.currentMonotonicTimestamp());
                c36722HcA.A04.execute(new FutureTask(new CallableC43219Kb1(c36722HcA, lee, new C39358Inf("disk_cache"), executor, c43790KlC, lee.A01(), 0)));
                return;
            }
        }
        c36881Heq.invoke(null);
    }
}
