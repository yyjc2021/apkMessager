package p000X;

import android.content.Context;
import android.util.LruCache;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.5cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115905cj {
    public final Context A00;
    public final C115915ck A01;
    public final C115925cl A02;
    public final AtomicReference A03 = new AtomicReference(new LruCache(10));

    public C115905cj(Context context, C115825ca c115825ca, C115855cd c115855cd, C115315be c115315be, HeroPlayerSetting heroPlayerSetting, InterfaceC165427nw interfaceC165427nw) {
        this.A00 = context;
        C115915ck c115915ck = new C115915ck(heroPlayerSetting.numDashChunkMemoryCacheSampleStreams);
        this.A01 = c115915ck;
        this.A02 = new C115925cl(context, c115915ck, c115825ca, c115855cd, c115315be, heroPlayerSetting, interfaceC165427nw);
    }

    public void A00(HeroPlayerSetting heroPlayerSetting, Map map) throws NumberFormatException {
        int i;
        int i2;
        C115915ck c115915ck = this.A01;
        C24750yX.A0G(map, 0);
        if (map.containsKey("dash.live_max_dash_segments_per_video_buffered")) {
            String strA0c = AnonymousClass001.A0c("dash.live_max_dash_segments_per_video_buffered", map);
            C24750yX.A0F(strA0c);
            i = Integer.parseInt(strA0c);
        } else {
            i = 12;
        }
        int i3 = i * 2;
        AtomicInteger atomicInteger = c115915ck.A00;
        int i4 = atomicInteger.get();
        if (i3 > 0 && atomicInteger.compareAndSet(i4, i3)) {
            AbstractC103564sq.A02("DashChunkMemoryCache", "Max buffer size is updated: old=%d, new=%d", AnonymousClass001.A1a(Integer.valueOf(i4), i3));
        }
        AtomicReference atomicReference = c115915ck.A01;
        synchronized (atomicReference) {
            AbstractC103564sq.A04("DashChunkMemoryCache", atomicReference);
        }
        this.A02.A08 = heroPlayerSetting.userAgent;
        synchronized (this) {
            AbstractC103564sq.A04(AbstractC50862Ofx.A00(151), this.A03);
        }
        if (map.containsKey("dash.live_max_dash_segments_per_video_buffered")) {
            String strA0c2 = AnonymousClass001.A0c("dash.live_max_dash_segments_per_video_buffered", map);
            C24750yX.A0F(strA0c2);
            i2 = Integer.parseInt(strA0c2);
        } else {
            i2 = 12;
        }
        int i5 = i2 * 2;
        int i6 = i5 * 10;
        C52864Puk c52864Puk = C54243Qyv.A0B;
        AbstractC103564sq.A02("PrefetchableDataSource", "updateParam: totalSegments=%d, segmentsPerVideo=%d, ", AnonymousClass001.A1a(Integer.valueOf(i6), i5));
        C52864Puk c52864Puk2 = C54243Qyv.A0B;
        synchronized (c52864Puk2) {
            if (i6 <= 0) {
                i6 = HucClient.BODY_UPLOAD_TIMEOUT_SECONDS;
            }
            if (i5 <= 0) {
                i5 = 12;
            }
            synchronized (c52864Puk2) {
                if (i5 != c52864Puk2.A00) {
                    HashMap map2 = c52864Puk2.A03;
                    Iterator itA10 = AnonymousClass001.A10(map2);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        LruCache lruCache = (LruCache) entryA13.getValue();
                        C51370Orq c51370Orq = new C51370Orq(c52864Puk2, i5, 1);
                        Map mapSnapshot = lruCache.snapshot();
                        Iterator itA0v = C18O.A0v(mapSnapshot);
                        while (itA0v.hasNext()) {
                            C51725OzN c51725OzN = (C51725OzN) itA0v.next();
                            c51370Orq.put(c51725OzN, mapSnapshot.get(c51725OzN));
                        }
                        map2.put(strA0j, c51370Orq);
                    }
                    c52864Puk2.A00 = i5;
                }
                if (i6 != c52864Puk2.A01) {
                    C51370Orq c51370Orq2 = new C51370Orq(c52864Puk2, i6, 0);
                    Map mapSnapshot2 = c52864Puk2.A02.snapshot();
                    Iterator itA0v2 = C18O.A0v(mapSnapshot2);
                    while (itA0v2.hasNext()) {
                        C51725OzN c51725OzN2 = (C51725OzN) itA0v2.next();
                        c51370Orq2.put(c51725OzN2, mapSnapshot2.get(c51725OzN2));
                    }
                    c52864Puk2.A02 = c51370Orq2;
                    c52864Puk2.A01 = i6;
                }
            }
        }
    }
}
