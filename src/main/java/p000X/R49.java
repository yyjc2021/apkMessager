package p000X;

import android.net.Uri;
import android.os.Handler;
import android.util.LruCache;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R49 implements InterfaceC55991Rts {
    public int A00;
    public Handler A01;
    public InterfaceC119595kQ A02;
    public VpsEventCallback A03;
    public C115905cj A04;
    public C139376fn A05;
    public HeroPlayerSetting A06;
    public C6NL A07;
    public Map A08;
    public boolean A09;

    private final void A00(String str) {
        VpsEventCallback vpsEventCallback;
        C139376fn c139376fn;
        C131986Jb c131986Jb;
        String str2;
        if (!this.A09 || (vpsEventCallback = this.A03) == null || (c139376fn = this.A05) == null || (c131986Jb = c139376fn.A0D) == null || (str2 = c131986Jb.A0K) == null) {
            return;
        }
        vpsEventCallback.ADL(new P5Q(str2, String.valueOf(c139376fn.A0K), str, true));
    }

    @Override // p000X.InterfaceC55991Rts
    public void AC9() {
    }

    @Override // p000X.InterfaceC55991Rts
    public void ADu(String str) {
        A00(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0106 A[Catch: all -> 0x0132, TryCatch #0 {, blocks: (B:64:0x0069, B:66:0x0085, B:68:0x008b, B:70:0x0091, B:75:0x00f0, B:77:0x0106, B:79:0x0113, B:80:0x0118, B:72:0x0097, B:73:0x00a4, B:74:0x00ae, B:82:0x011e), top: B:88:0x0069, inners: #1 }] */
    @Override // p000X.InterfaceC55991Rts
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void APC() {
        VpsEventCallback vpsEventCallback;
        C139376fn c139376fn;
        if (this.A09 && (vpsEventCallback = this.A03) != null && (c139376fn = this.A05) != null) {
            P5P p5p = new P5P(EnumC132206Jy.A0Z);
            p5p.mRequest = c139376fn;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            vpsEventCallback.ADL(p5p);
        }
        C139376fn c139376fn2 = this.A05;
        if (c139376fn2 != null) {
            C115905cj c115905cj = this.A04;
            C131986Jb c131986Jb = c139376fn2.A0D;
            Uri uri = c131986Jb.A06;
            Handler handler = this.A01;
            String str = c131986Jb.A0K;
            String str2 = c131986Jb.A0C;
            String str3 = c131986Jb.A0D;
            EnumC115975cr enumC115975cr = c139376fn2.A0A;
            EnumC115985cs enumC115985cs = c131986Jb.A07;
            boolean z = c131986Jb.A0R;
            boolean z2 = c139376fn2.A0V;
            C6NL c6nl = this.A07;
            C139526g2 c139526g2 = new C139526g2(enumC115975cr, enumC115985cs, str, str2, str3, c6nl != null ? c6nl.A0I : null, z, z2);
            Map map = this.A08;
            HeroPlayerSetting heroPlayerSetting = this.A06;
            VpsEventCallback vpsEventCallback2 = this.A03;
            String str4 = c131986Jb.A0B;
            int i = this.A00;
            InterfaceC119595kQ interfaceC119595kQ = this.A02;
            synchronized (c115905cj) {
                c115905cj.A00(heroPlayerSetting, map);
                boolean z3 = heroPlayerSetting.liveUseLowPriRequests;
                AtomicReference atomicReference = c115905cj.A03;
                LruCache lruCache = (LruCache) atomicReference.get();
                Preconditions.checkNotNull(lruCache);
                String str5 = c139526g2.A08;
                AbstractC52879Puz c51832P5l = (AbstractC52879Puz) lruCache.get(str5);
                if (c51832P5l == null) {
                    try {
                        c51832P5l = new C51832P5l(c115905cj.A00, uri, handler, c115905cj.A01, interfaceC119595kQ, vpsEventCallback2, c139526g2, c115905cj.A02, heroPlayerSetting, C6N8.A02(uri, new PM5(null, heroPlayerSetting, null, true), str4), new RE5(1), "DashLivePrefetchTask", map, AbstractC36435HSq.A1K(false), AbstractC36435HSq.A1K(false), i, z3 ? 1 : 0, true, true, false);
                        ((LruCache) atomicReference.get()).put(str5, c51832P5l);
                        AbstractC103564sq.A02("DashLiveChunkSourceCache", "Start loading dash live manifest: %s", str5);
                        C24750yX.A0G(map, 0);
                        if (map.containsKey("dash.live_prefetch_max_retries")) {
                        }
                        c51832P5l.A03(true);
                    } catch (C155187Mq unused) {
                        if (vpsEventCallback2 != null) {
                            EnumEntries enumEntries = EnumC52203Pfl.A01;
                            AbstractC103564sq.A02(AbstractC93724aA.A00(843), AbstractC93724aA.A00(1601), new Object[0]);
                        }
                    }
                } else if (c51832P5l.A0M == C0RG.A00 || c51832P5l.A0M == C0RG.A01 || c51832P5l.A0M == C0RG.A0Y) {
                    AbstractC103564sq.A02("DashLiveChunkSourceCache", "Video has been prefetched or currently prefetching %s", str5);
                } else {
                    AbstractC103564sq.A02("DashLiveChunkSourceCache", "Start loading dash live manifest: %s", str5);
                    C24750yX.A0G(map, 0);
                    if (map.containsKey("dash.live_prefetch_max_retries")) {
                        String strA0c = AnonymousClass001.A0c("dash.live_prefetch_max_retries", map);
                        C24750yX.A0F(strA0c);
                        int i2 = Integer.parseInt(strA0c);
                        if (i2 > 0) {
                            c51832P5l.A0J.set(i2);
                        }
                    }
                    c51832P5l.A03(true);
                }
            }
        }
    }

    @Override // p000X.InterfaceC55991Rts
    public EnumC139476fx B7Y() {
        return EnumC139476fx.HIGH;
    }

    @Override // p000X.InterfaceC55991Rts
    public void BwM() {
        VpsEventCallback vpsEventCallback;
        C139376fn c139376fn;
        if (!this.A09 || (vpsEventCallback = this.A03) == null || (c139376fn = this.A05) == null) {
            return;
        }
        vpsEventCallback.ADL(new P5S(c139376fn, "SUCCESS", "", "", "", -1.0f, -1, -1, -1, -1));
    }

    @Override // p000X.InterfaceC55991Rts
    public void C4G() {
        VpsEventCallback vpsEventCallback;
        C139376fn c139376fn;
        if (!this.A09 || (vpsEventCallback = this.A03) == null || (c139376fn = this.A05) == null) {
            return;
        }
        vpsEventCallback.ADL(new P5S(c139376fn, "FAIL", "", "", "", -1.0f, -1, -1, -1, -1));
    }

    @Override // p000X.InterfaceC55991Rts
    public void CPB(String str) {
        A00(str);
    }

    @Override // p000X.InterfaceC55991Rts
    public void Cyh() {
    }

    @Override // p000X.InterfaceC55991Rts
    public boolean equals(Object obj) {
        return (obj instanceof R49) && C24750yX.areEqual(toString(), obj.toString());
    }

    public int hashCode() {
        return toString().hashCode();
    }

    @Override // p000X.InterfaceC55991Rts
    public String toString() {
        C131986Jb c131986Jb;
        Uri uri;
        C139376fn c139376fn = this.A05;
        return (c139376fn == null || (c131986Jb = c139376fn.A0D) == null || (uri = c131986Jb.A06) == null) ? "" : String.valueOf(uri);
    }
}
