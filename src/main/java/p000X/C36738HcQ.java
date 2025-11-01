package p000X;

import android.os.Handler;
import com.instagram.common.bloks.componentquery.cache.DiskCacheMetadata;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HcQ */
/* loaded from: classes8.dex */
public final class C36738HcQ {
    public static final Handler A0E = AnonymousClass001.A09();
    public HYT A00;
    public final Handler A01;
    public final C36724HcC A02;
    public final ComponentCallbacks2C36728HcG A03;
    public final C36736HcO A04;
    public final C36734HcM A05;
    public final C36731HcJ A06;
    public final C36606HaH A07;
    public final C36616HaR A08;
    public final Object A09;
    public final Object A0A;
    public final Runnable A0B;
    public final List A0C;
    public final Executor A0D;

    public C36738HcQ(C36724HcC c36724HcC, ComponentCallbacks2C36728HcG componentCallbacks2C36728HcG, L00 l00, InterfaceC44376Kve interfaceC44376Kve, InterfaceC44376Kve interfaceC44376Kve2, C36731HcJ c36731HcJ, C36616HaR c36616HaR) {
        HYT hyt;
        RunnableC36737HcP runnableC36737HcP;
        C24750yX.A0G(l00, 3);
        Handler handlerA0W = AbstractC36437HSs.A0W(AbstractC36739HcR.A00);
        C36734HcM c36734HcM = new C36734HcM(c36724HcC, l00, interfaceC44376Kve, interfaceC44376Kve2, c36731HcJ);
        ExecutorC36732HcK executorC36732HcK = new ExecutorC36732HcK(handlerA0W);
        this.A03 = componentCallbacks2C36728HcG;
        this.A01 = handlerA0W;
        this.A05 = c36734HcM;
        this.A06 = c36731HcJ;
        this.A02 = c36724HcC;
        this.A08 = c36616HaR;
        this.A0D = executorC36732HcK;
        Object objA0S = AnonymousClass001.A0S();
        this.A0A = objA0S;
        this.A07 = new C36606HaH();
        synchronized (objA0S) {
            C36733HcL c36733HcL = new C36733HcL(this, 0);
            synchronized (c36731HcJ.A04) {
                C36735HcN c36735HcNA01 = c36731HcJ.A02.A01(new HXR(c36731HcJ, c36733HcL, 0));
                C36735HcN c36735HcNA012 = c36731HcJ.A03.A01(new HXR(c36731HcJ, c36733HcL, 1));
                hyt = new HYT((HYS) c36735HcNA01.A00, (HYS) c36735HcNA012.A00);
                c36731HcJ.A00 = hyt;
                runnableC36737HcP = new RunnableC36737HcP(c36735HcNA01, c36735HcNA012);
            }
            this.A00 = hyt;
            this.A0B = runnableC36737HcP;
        }
        this.A09 = AnonymousClass001.A0S();
        this.A0C = AnonymousClass001.A0t();
        C36736HcO c36736HcO = new C36736HcO(this);
        this.A04 = c36736HcO;
        componentCallbacks2C36728HcG.A00.add(c36736HcO);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x008d A[Catch: all -> 0x00ea, TryCatch #1 {all -> 0x00ea, blocks: (B:106:0x001b, B:110:0x0026, B:112:0x002c, B:114:0x0030, B:117:0x003a, B:119:0x005e, B:120:0x0065, B:122:0x006b, B:124:0x006f, B:126:0x0081, B:127:0x0085, B:129:0x008d, B:131:0x00a2, B:133:0x00b7, B:135:0x00bf, B:142:0x00e3, B:138:0x00da, B:116:0x0038), top: B:152:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C39366Inn A00(C36738HcQ c36738HcQ, C36876Hel c36876Hel, HYT hyt, boolean z) {
        HYS hys;
        C03R c03rA00;
        AbstractC36927Hfd abstractC36927Hfd;
        C36724HcC c36724HcC;
        try {
            String str = ((AbstractC36875Hek) c36876Hel).A02;
            Map map = c36876Hel.A00;
            C36724HcC c36724HcC2 = c36738HcQ.A02;
            LEE lee = new LEE(c36724HcC2, str, map);
            String strA01 = lee.A01();
            try {
                AbstractC36436HSr.A1W("BloksComponentQueryStore", "getCachedComponentsOrSubscribeToQuery:syncFetchResponseForKey");
                if (hyt != null) {
                    C36731HcJ c36731HcJ = c36738HcQ.A06;
                    hys = hyt.A01;
                    if (hys == null || (c36724HcC = c36731HcJ.A01) == null || c36724HcC.A00.A01(str) == null) {
                        hys = hyt.A00;
                    }
                } else {
                    hys = null;
                }
                C36729HcH c36729HcHA00 = c36738HcQ.A06.A00(c36876Hel);
                C36878Hen c36878Hen = ((AbstractC36875Hek) c36876Hel).A01;
                LEF lef = LEF.A02;
                long jNow = c36729HcHA00.A02.now();
                C39357Ine c39357Ine = new C39357Ine("write_through_cache");
                c39357Ine.A03("query_src", "cache");
                String strA012 = lee.A01();
                AbstractC36927Hfd abstractC36927HfdDEX = (hys != null ? new HYR(hys.A00) : c36729HcHA00.A01).DEX(lee);
                if (abstractC36927HfdDEX == null || !(abstractC36927HfdDEX instanceof C36925Hfb)) {
                    if (z) {
                        C36722HcA c36722HcA = c36729HcHA00.A00;
                        C24750yX.A0G(strA012, 0);
                        DiskCacheMetadata diskCacheMetadata = (DiskCacheMetadata) ((Map) c36722HcA.A05.get()).get(strA012);
                        if (diskCacheMetadata != null && c36878Hen.A00(diskCacheMetadata.responseCreatedTimestampMs, jNow)) {
                            c03rA00 = C36729HcH.A00(lee, lef, c39357Ine, c36729HcHA00, c36878Hen, c36722HcA.A02(lee), jNow, c36729HcHA00.A03.currentMonotonicTimestamp());
                            if (c03rA00 == null) {
                            }
                            abstractC36927Hfd = (AbstractC36927Hfd) c03rA00.first;
                            if (abstractC36927Hfd instanceof C36925Hfb) {
                                return new C39366Inn(new C36890Hez(((C36925Hfb) abstractC36927Hfd).A00, (C36884Het) c03rA00.second, strA01, true));
                            }
                        }
                    }
                    if (c36724HcC2 != null) {
                        C24750yX.A0G(str, 1);
                    }
                } else {
                    if (c36878Hen.A01(abstractC36927HfdDEX.A01, abstractC36927HfdDEX.A00, jNow)) {
                        c03rA00 = AbstractC36874Hej.A00(c39357Ine, abstractC36927HfdDEX);
                    }
                    abstractC36927Hfd = (AbstractC36927Hfd) c03rA00.first;
                    if (abstractC36927Hfd instanceof C36925Hfb) {
                    }
                }
                return null;
            } finally {
                AbstractC40851qU.A00();
            }
        } catch (Exception e) {
            AbstractC36971HgL.A02("BloksComponentQueryStore", AbstractC93744aC.A0v("Exception encountered when trying to perform syncFetchResponseForKey inside BloksComponentQueryWriteThroughCache: %s", Arrays.copyOf(new Object[]{e.getMessage()}, 1)));
            return null;
        }
    }

    public static final void A01(C36738HcQ c36738HcQ, AbstractC36886Hev abstractC36886Hev) {
        boolean z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (c36738HcQ.A09) {
            Iterator it = c36738HcQ.A0C.iterator();
            while (it.hasNext()) {
                C37004Hgt c37004Hgt = (C37004Hgt) it.next();
                Function1 function1 = c37004Hgt.A01;
                boolean z2 = abstractC36886Hev instanceof AbstractC36891Hf0;
                if (C24750yX.areEqual(c37004Hgt.A00, z2 ? ((AbstractC36891Hf0) abstractC36886Hev).A01 : abstractC36886Hev.A01)) {
                    arrayListA0t.add(function1);
                    if (z2) {
                        AbstractC36891Hf0 abstractC36891Hf0 = (AbstractC36891Hf0) abstractC36886Hev;
                        z = abstractC36891Hf0 instanceof C36890Hez ? ((C36890Hez) abstractC36891Hf0).A02 : abstractC36891Hf0 instanceof C36965HgF ? ((C36965HgF) abstractC36891Hf0).A01 : abstractC36891Hf0.A02;
                    } else {
                        z = abstractC36886Hev.A02;
                    }
                    if (z) {
                        it.remove();
                    }
                }
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(abstractC36886Hev);
        }
    }

    public final AbstractC40088J0c A02(C36876Hel c36876Hel, Function1 function1, boolean z) {
        AbstractC40088J0c abstractC40088J0cA00;
        String strA00 = AbstractC36877Hem.A00(this.A02, c36876Hel);
        synchronized (this.A09) {
            abstractC40088J0cA00 = A00(this, c36876Hel, null, z);
            if (abstractC40088J0cA00 == null) {
                C37004Hgt c37004Hgt = new C37004Hgt(strA00, function1, new C36872Heh(this, 27));
                this.A0C.add(c37004Hgt);
                abstractC40088J0cA00 = new C37002Hgr(new RunnableC37003Hgs(c37004Hgt));
            }
        }
        return abstractC40088J0cA00;
    }

    @NeverInline
    public final void A03(LEF lef, InterfaceC44482KxO interfaceC44482KxO, String str, Map map, Set set, long j, boolean z, boolean z2) {
        C24750yX.A0I(str, map);
        C24750yX.A0G(lef, 5);
        this.A0D.execute(new RunnableC36879Heo(lef, this, interfaceC44482KxO, str, map, set, j, z, z2));
    }

    @NeverInline
    public final void A04(Integer num, String str, Map map) {
        AbstractC93764aE.A13(str, map, num);
        C36876Hel c36876Hel = new C36876Hel(LEF.A02, C36878Hen.A01, str, map);
        this.A06.A00(c36876Hel).A03(new LEE(this.A02, ((AbstractC36875Hek) c36876Hel).A02, c36876Hel.A00), num);
    }
}
