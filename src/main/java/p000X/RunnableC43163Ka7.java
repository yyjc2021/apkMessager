package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Arrays;

/* renamed from: X.Ka7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43163Ka7 implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$getCachedDrawable$$inlined$traceRender$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ K4Z A03;
    public final /* synthetic */ InterfaceC44424KwS A04;
    public final /* synthetic */ InterfaceC44425KwT A05;
    public final /* synthetic */ InterfaceC44426KwU A06;
    public final /* synthetic */ C41797Jnk A07;
    public final /* synthetic */ C03G A08;

    public RunnableC43163Ka7(Context context, FbUserSession fbUserSession, K4Z k4z, InterfaceC44424KwS interfaceC44424KwS, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU, C41797Jnk c41797Jnk, C03G c03g, int i) {
        this.A07 = c41797Jnk;
        this.A08 = c03g;
        this.A03 = k4z;
        this.A04 = interfaceC44424KwS;
        this.A06 = interfaceC44426KwU;
        this.A05 = interfaceC44425KwT;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawableNewDrawable;
        Drawable.ConstantState constantState;
        try {
            C41797Jnk c41797Jnk = this.A07;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "fbicon_get_cached_drawable");
            c41797Jnk.A00();
            C03G c03g = this.A08;
            K4Z k4z = this.A03;
            LruCache lruCache = k4z.A00;
            if (lruCache == null) {
                synchronized (k4z.A06) {
                    lruCache = k4z.A00;
                    if (lruCache == null) {
                        C24750yX.A0G(this.A02, 0);
                        Runtime runtime = Runtime.getRuntime();
                        long jFreeMemory = runtime.freeMemory() / 1048576;
                        long j = runtime.totalMemory() / 1048576;
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
                        float fA00 = (float) AbstractC066207a.A00(mobileConfigUnsafeContext.AkJ(73183592744484873L), 0.0d, 5.0d);
                        long jA04 = AbstractC066207a.A04(mobileConfigUnsafeContext.AxI(72620642789359659L), 0L, 500L);
                        long jA042 = AbstractC066207a.A04(mobileConfigUnsafeContext.AxI(72620642789425196L), 100L, 1000L);
                        float f = jFreeMemory / j;
                        if (f >= 0.1f) {
                            jA04 *= f < 0.2f ? 2 : 4;
                        }
                        int iA02 = AbstractC066207a.A02((int) (jA04 * fA00), 1, (int) jA042);
                        String str = f < 0.1f ? "severe" : f < 0.2f ? "moderate" : "normal";
                        AbstractC36436HSr.A1M(c41797Jnk, "coerced_cache_size", iA02);
                        c41797Jnk.A05("cache_tier", str);
                        c41797Jnk.A05("memory_pressure_ratio", String.valueOf(f));
                        lruCache = new LruCache(iA02);
                        k4z.A00 = lruCache;
                    }
                }
            }
            InterfaceC44424KwS interfaceC44424KwS = this.A04;
            InterfaceC44426KwU interfaceC44426KwU = this.A06;
            InterfaceC44425KwT interfaceC44425KwT = this.A05;
            N2E n2e = new N2E(interfaceC44424KwS, interfaceC44425KwT, interfaceC44426KwU);
            Object obj = k4z.A06;
            synchronized (obj) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) lruCache.get(n2e);
                if (constantState2 == null) {
                    c41797Jnk.A05("drawable_cache_result", "miss");
                    AbstractC36436HSr.A1M(c41797Jnk, "drawable_cache_size_used_miss", lruCache.size());
                    AbstractC36436HSr.A1M(c41797Jnk, "drawable_cache_max_size_miss", lruCache.maxSize());
                    c41797Jnk.A05("drawable_cache_utilization_percent_miss", AbstractC93744aC.A0v("%.1f", Arrays.copyOf(new Object[]{Double.valueOf((lruCache.size() * 100.0d) / lruCache.maxSize())}, 1)));
                    AbstractC36436HSr.A1L(c41797Jnk, interfaceC44424KwS, "drawable_cache_icon_name_miss");
                    AbstractC36436HSr.A1L(c41797Jnk, interfaceC44426KwU, "drawable_cache_icon_variant_miss");
                    AbstractC36436HSr.A1L(c41797Jnk, interfaceC44425KwT, "drawable_cache_icon_size_miss");
                    c41797Jnk.A05("cache_was_full", String.valueOf(lruCache.size() >= lruCache.maxSize()));
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    Drawable drawableA0K = AbstractC36436HSr.A0K(new KXO(this.A01, c41797Jnk, c03gA0x, this.A00), "fbicon_context_compat_get_drawable", c03gA0x);
                    C03G c03gA0x2 = AbstractC22352AkD.A0x();
                    drawableNewDrawable = (Drawable) AbstractC36435HSq.A1H(new KW1(drawableA0K, c41797Jnk, c03gA0x2), "fbicon_unwrap_drawable", c03gA0x2);
                    if (drawableNewDrawable != null && (constantState = drawableNewDrawable.getConstantState()) != null) {
                        synchronized (obj) {
                            lruCache.put(n2e, constantState);
                        }
                    }
                    c03g.element = drawableNewDrawable;
                    c41797Jnk.A02(i);
                }
                c41797Jnk.A05("drawable_cache_result", "hit");
                AbstractC36436HSr.A1M(c41797Jnk, "drawable_cache_size_used", lruCache.size());
                AbstractC36436HSr.A1M(c41797Jnk, "drawable_cache_max_size", lruCache.maxSize());
                c41797Jnk.A05("drawable_cache_utilization_percent", AbstractC93744aC.A0v("%.1f", Arrays.copyOf(new Object[]{Double.valueOf((lruCache.size() * 100.0d) / lruCache.maxSize())}, 1)));
                AbstractC36436HSr.A1L(c41797Jnk, interfaceC44424KwS, "drawable_cache_icon_name");
                AbstractC36436HSr.A1L(c41797Jnk, interfaceC44426KwU, "drawable_cache_icon_variant");
                AbstractC36436HSr.A1L(c41797Jnk, interfaceC44425KwT, "drawable_cache_icon_size");
                drawableNewDrawable = constantState2.newDrawable(this.A01.getResources());
            }
            c03g.element = drawableNewDrawable;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A07);
            throw th;
        }
    }
}
