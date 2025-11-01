package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.Surface;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import p000X.C115635cD;
import p000X.C133586Pj;

/* renamed from: X.5dw */
/* loaded from: classes4.dex */
public final class C116605dw {
    public final LruCache A01;
    public final LruCache A02;
    public final LruCache A03;
    public final C116595dv A04;
    public final HeroPlayerSetting A05;
    public final InterfaceC51028Oim A06;
    public final Handler A07 = new Handler(Looper.getMainLooper());
    public Handler A00 = null;

    public C116605dw(C116595dv c116595dv, HeroPlayerSetting heroPlayerSetting, InterfaceC51028Oim interfaceC51028Oim) {
        this.A05 = heroPlayerSetting;
        this.A04 = c116595dv;
        this.A06 = interfaceC51028Oim;
        int i = heroPlayerSetting.playerReusePoolSize;
        this.A03 = i > 0 ? new S0W(this, i, 0) : null;
        this.A01 = new S0W(this, heroPlayerSetting.playerWarmUpPoolSize, 1);
        this.A02 = new S0W(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C133586Pj A00(C116605dw c116605dw, String str) {
        C133586Pj c133586Pj;
        C115445br c115445br;
        LruCache lruCache = c116605dw.A03;
        if (lruCache == null || (c133586Pj = (C133586Pj) lruCache.remove(str)) == null) {
            c133586Pj = (C133586Pj) c116605dw.A01.remove(str);
            C133586Pj c133586Pj2 = (C133586Pj) c116605dw.A02.remove(str);
            if (c133586Pj == null && c133586Pj2 != null) {
                long j = c133586Pj2.A04;
                C115635cD c115635cD = c116605dw.A04.A00;
                if (c115635cD.A0g.A00(j) != null) {
                    c133586Pj = c133586Pj2;
                } else if (c116605dw.A05.isReleaseRedundantReservePlayer) {
                    A02(c133586Pj2, c115635cD, c116605dw);
                }
            }
            C115445br c115445br2 = c116605dw.A05.gen;
            if (c115445br2 != null && c115445br2.enable_warmup_player_verification && c133586Pj != null) {
                long j2 = c133586Pj.A04;
                C115635cD c115635cD2 = c116605dw.A04.A00;
                C118845ii c118845iiA00 = c115635cD2.A0g.A00(j2);
                if (c118845iiA00 != null) {
                    HeroPlayerSetting heroPlayerSetting = c118845iiA00.A15;
                    if (heroPlayerSetting == null || (c115445br = heroPlayerSetting.gen) == null || !c115445br.enable_error_check_for_warmed_player_verification) {
                        if (!c118845iiA00.A1V) {
                            return c133586Pj;
                        }
                    } else if (c118845iiA00.A0U.isEmpty() && !c118845iiA00.A1V) {
                        return c133586Pj;
                    }
                }
                A02(c133586Pj, c115635cD2, c116605dw);
                return null;
            }
        } else if (c116605dw.A04.A00.A0g.A00(c133586Pj.A04) == null) {
        }
        return c133586Pj;
    }

    public static String A01(C132016Je c132016Je, HeroPlayerSetting heroPlayerSetting) {
        if (heroPlayerSetting.useVideoPlayRequestAsWarmupKey) {
            return String.valueOf(c132016Je.hashCode());
        }
        boolean z = heroPlayerSetting.useVideoSourceAsWarmupKey;
        C131986Jb c131986Jb = c132016Je.A0R;
        if (!z) {
            return c131986Jb.A0K;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str = c131986Jb.A0K;
        if (str != null) {
            sbA0k.append("\n\tId: ");
            sbA0k.append(str);
        }
        Uri uri = c131986Jb.A06;
        if (uri != null) {
            sbA0k.append("\n\tUri: ");
            sbA0k.append(uri);
        }
        return sbA0k.toString();
    }

    public static void A02(final C133586Pj c133586Pj, final C115635cD c115635cD, final C116605dw c116605dw) {
        if (c115635cD.A0N(new ResultReceiver() { // from class: com.facebook.video.heroplayer.warmup.WarmupPool$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, Bundle bundle) {
                C115635cD c115635cD2 = c115635cD;
                C133586Pj c133586Pj2 = c133586Pj;
                c115635cD2.A0H(c133586Pj2.A04, false);
                c133586Pj2.A01();
            }
        }, c133586Pj.A04) || !c116605dw.A05.isReleasePlayerSurfaceOnHeroReleaseFailure) {
            return;
        }
        c133586Pj.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0146 A[Catch: all -> 0x016e, TryCatch #2 {, blocks: (B:78:0x0003, B:80:0x0011, B:82:0x0019, B:85:0x0029, B:88:0x003d, B:91:0x004d, B:93:0x005a, B:94:0x005c, B:96:0x0060, B:100:0x0070, B:125:0x00fb, B:128:0x011f, B:130:0x0146, B:131:0x0150, B:138:0x0165, B:139:0x016b, B:102:0x007a, B:103:0x007c, B:106:0x0084, B:122:0x00ec, B:124:0x00f8, B:123:0x00f2, B:135:0x015d, B:136:0x0163, B:107:0x008c, B:109:0x009d, B:111:0x00ad, B:113:0x00ba, B:115:0x00c0, B:116:0x00c5, B:118:0x00dc, B:120:0x00e4, B:132:0x0154, B:133:0x015b), top: B:147:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0150 A[Catch: all -> 0x016e, TRY_LEAVE, TryCatch #2 {, blocks: (B:78:0x0003, B:80:0x0011, B:82:0x0019, B:85:0x0029, B:88:0x003d, B:91:0x004d, B:93:0x005a, B:94:0x005c, B:96:0x0060, B:100:0x0070, B:125:0x00fb, B:128:0x011f, B:130:0x0146, B:131:0x0150, B:138:0x0165, B:139:0x016b, B:102:0x007a, B:103:0x007c, B:106:0x0084, B:122:0x00ec, B:124:0x00f8, B:123:0x00f2, B:135:0x015d, B:136:0x0163, B:107:0x008c, B:109:0x009d, B:111:0x00ad, B:113:0x00ba, B:115:0x00c0, B:116:0x00c5, B:118:0x00dc, B:120:0x00e4, B:132:0x0154, B:133:0x015b), top: B:147:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A03(C115635cD c115635cD, C141926kT c141926kT) {
        C51016Oia c51016Oia;
        R9J r9j;
        long jA0D;
        int i;
        C133586Pj c133586Pj;
        C132016Je c132016Je = c141926kT.A00;
        HeroPlayerSetting heroPlayerSetting = this.A05;
        String strA01 = A01(c132016Je, heroPlayerSetting);
        LruCache lruCache = this.A03;
        if (lruCache != null && (c133586Pj = (C133586Pj) lruCache.get(strA01)) != null) {
            if (this.A04.A00.A0g.A00(c133586Pj.A04) != null) {
            }
        }
        LruCache lruCache2 = this.A01;
        C133586Pj c133586Pj2 = (C133586Pj) lruCache2.get(strA01);
        LruCache lruCache3 = this.A02;
        C133586Pj c133586Pj3 = (C133586Pj) lruCache3.get(strA01);
        if (c133586Pj2 == null) {
            if (c133586Pj3 != null) {
                if (this.A04.A00.A0g.A00(c133586Pj3.A04) != null) {
                }
            }
            SystemClock.elapsedRealtime();
            InterfaceC51028Oim interfaceC51028Oim = this.A06;
            interfaceC51028Oim.Ceg(c132016Je);
            Surface surface = null;
            Handler handler = heroPlayerSetting.forceMainThreadHandlerForHeroSurface ? this.A07 : null;
            if (c141926kT.A04) {
                c51016Oia = new C51016Oia(handler, heroPlayerSetting.swallowSurfaceGlDetachError);
                r9j = null;
            } else {
                c51016Oia = null;
                r9j = null;
            }
            C02M.A05("WarmupPool.warmUpPlayer", -1251411304);
            if (c51016Oia != null) {
                try {
                    surface = c51016Oia.A00;
                } catch (Throwable th) {
                    C02M.A00(1404967979);
                    throw th;
                }
            }
            float f = c141926kT.A02 ? 0.001f : 0.0f;
            C0T6.A01("HeroManager.warmupPlayer", 162932383);
            try {
                String str = c132016Je.A0R.A0K;
                AbstractC116665e2.A02("warmupPlayerAndReturn, %s", str);
                if (str == null) {
                    AbstractC116205dI.A01(str);
                    throw C0RU.createAndThrow();
                }
                HeroPlayerSetting heroPlayerSetting2 = c115635cD.A0M;
                if (c115635cD.A0g.A03(str, c132016Je.A0X)) {
                    AbstractC116665e2.A02("Found a player in pool, skip warmup", new Object[0]);
                    i = -1007561215;
                } else {
                    if (heroPlayerSetting2 != null && heroPlayerSetting2.gen.enable_warmup_time_tracker) {
                        AbstractC139466fw.A00(EnumC139456fv.A07, str);
                    }
                    jA0D = c115635cD.A0D(EnumC132056Jj.WARMED, c132016Je, new C132096Jn(), 0L);
                    C118845ii c118845iiA00 = c115635cD.A0g.A00(jA0D);
                    if (c118845iiA00 != null) {
                        c118845iiA00.A0e(f);
                        c118845iiA00.A0h(c132016Je);
                        if (surface != null) {
                            c118845iiA00.A0g(surface, -1, -1);
                        }
                        C0T6.A00(-850848101);
                        SystemClock.elapsedRealtime();
                        C02M.A00(1404967979);
                        String strA012 = A01(c132016Je, heroPlayerSetting);
                        C131986Jb c131986Jb = c132016Je.A0R;
                        C133586Pj c133586Pj4 = new C133586Pj(c51016Oia, r9j, strA012, c131986Jb.A0K, c131986Jb.A0C, c131986Jb.A0D, c132016Je.A0X, c132016Je.A0a, c132016Je.A0F, jA0D, -1L, c131986Jb.A0Q, c131986Jb.A08 == EnumC131996Jc.DASH_LIVE, c132016Je.A1C);
                        if (jA0D == 0) {
                            interfaceC51028Oim.Ceh(c132016Je);
                            lruCache2.put(strA01, c133586Pj4);
                            lruCache3.evictAll();
                        } else {
                            c133586Pj4.A01();
                        }
                    } else {
                        i = 1684215365;
                    }
                }
                C0T6.A00(i);
                jA0D = 0;
                SystemClock.elapsedRealtime();
                C02M.A00(1404967979);
                String strA0122 = A01(c132016Je, heroPlayerSetting);
                C131986Jb c131986Jb2 = c132016Je.A0R;
                C133586Pj c133586Pj42 = new C133586Pj(c51016Oia, r9j, strA0122, c131986Jb2.A0K, c131986Jb2.A0C, c131986Jb2.A0D, c132016Je.A0X, c132016Je.A0a, c132016Je.A0F, jA0D, -1L, c131986Jb2.A0Q, c131986Jb2.A08 == EnumC131996Jc.DASH_LIVE, c132016Je.A1C);
                if (jA0D == 0) {
                }
            } catch (Throwable th2) {
                C0T6.A00(-1310800844);
                throw th2;
            }
        }
    }
}
