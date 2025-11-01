package p000X;

import android.os.SystemClock;
import android.util.LruCache;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.5db */
/* loaded from: classes4.dex */
public final class C116395db {
    public int A00;
    public final C115875cf A02;
    public final C7TT A03;
    public final C53571QOn A04;
    public final HeroPlayerSetting A05;
    public final LruCache A09;
    public final AtomicLong A08 = new AtomicLong(SystemClock.elapsedRealtime());
    public final Queue A07 = new LinkedList();
    public String A01 = "";
    public final Queue A06 = new ConcurrentLinkedQueue();

    public C116395db(C115875cf c115875cf, C53571QOn c53571QOn, HeroPlayerSetting heroPlayerSetting) {
        String str;
        this.A00 = 100;
        this.A05 = heroPlayerSetting;
        this.A02 = c115875cf;
        int i = heroPlayerSetting.playerPoolSize;
        i = i <= 0 ? 4 : i;
        this.A09 = new LruCache(i);
        C115445br c115445br = heroPlayerSetting.gen;
        if (c115445br.enable_player_pooling_with_priority) {
            this.A03 = new C51826P5f(this, i);
            str = "create HeroPlayerPoolPriorityCache";
        } else {
            long j = c115445br.max_hero_service_player_reuse_pool_size;
            long j2 = c115445br.eager_recover_strategy_for_pool;
            if (j > 0) {
                this.A03 = new C51827P5g(this, this, i, (int) j2, j);
                str = "create ReuseHeroPlayerPoolLruCache";
            } else {
                this.A03 = new C116405dc(this, i, (int) j2);
                str = "create HeroPlayerPoolLruCache";
            }
        }
        if (this.A05.gen.enable_hero_pool_log) {
            A02(str, -1L);
        }
        long j3 = heroPlayerSetting.gen.hero_pool_max_number_of_logs;
        if (j3 > 0) {
            this.A00 = (int) j3;
        }
        this.A04 = c53571QOn;
    }

    public C118845ii A00(long j) {
        C118845ii c118845iiA05 = this.A03.A05(Long.valueOf(j));
        if (this.A05.gen.enable_hero_pool_log) {
            A02("get", j);
        }
        return c118845iiA05;
    }

    public void A01(long j, boolean z) {
        C0T6.A01("HeroServicePlayerPool.releasePlayer", 494578640);
        try {
            Long lValueOf = Long.valueOf(j);
            AbstractC116665e2.A02("id [%d]: Release player", lValueOf);
            if (z && j > 0 && A00(j) != null) {
                A00(j).A0i(new S10());
            }
            this.A03.A0C(lValueOf, "releasePlayer");
            if (this.A05.gen.enable_hero_pool_log) {
                A02("remove", j);
            }
            AbstractC116665e2.A02("HeroServicePlayerPool", "releasePlayer HeroServicePlayer[%d] released: %s", lValueOf, true);
            C0T6.A00(-445622378);
        } catch (Throwable th) {
            C0T6.A00(-82471652);
            throw th;
        }
    }

    public void A02(String str, long j) {
        if (this.A05.gen.enable_hero_pool_log) {
            Locale locale = Locale.US;
            C7TT c7tt = this.A03;
            String str2 = String.format(locale, ", currentSize:%d, maxSize: %d, %s: playerId %d", Integer.valueOf(c7tt.A04()), Integer.valueOf(c7tt.A03()), str, Long.valueOf(j));
            if (str2.equals(this.A01)) {
                return;
            }
            this.A01 = str2;
            String strA0Z = AbstractC10760Rg.A0Z(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", locale).format(new Date()), str2);
            AbstractC103564sq.A01(0, "HeroServicePlayerPool", strA0Z);
            Queue queue = this.A07;
            synchronized (queue) {
                queue.add(strA0Z);
                if (queue.size() > this.A00) {
                    queue.poll();
                }
            }
        }
    }

    public synchronized boolean A03(String str, String str2) {
        C0T6.A01("HeroServicePlayerPool.hasPlayerForVideoId", 760593661);
        try {
            Iterator it = this.A03.A06().values().iterator();
            while (it.hasNext()) {
                C132016Je c132016Je = ((C118845ii) it.next()).A1J;
                if (c132016Je != null && str.equals(c132016Je.A0R.A0K) && (!this.A05.allowMultiPlayerFormatWarmup || (str2 != null && str2.equals(c132016Je.A0X)))) {
                    C0T6.A00(43569883);
                    return true;
                }
            }
            C0T6.A00(107849594);
            return false;
        } catch (Throwable th) {
            C0T6.A00(1599260120);
            throw th;
        }
    }
}
