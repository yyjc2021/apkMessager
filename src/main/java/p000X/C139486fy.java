package p000X;

import android.net.Uri;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.video.heroplayer.ipc.PrefetchTaskDataFetchCompletedEvent;
import com.facebook.video.heroplayer.ipc.PrefetchTaskDataFetchIssuedEvent;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.EOFException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.6fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139486fy extends C51122OkS {
    public long A00;
    public InterfaceC56114RwE A01;
    public VpsEventCallback A02;
    public InterfaceC165187nV A03;
    public C116265dO A04;
    public HeroPlayerSetting A05;
    public InterfaceC165427nw A06;
    public C6NL A07;
    public AbstractC54000QlN A08;
    public AtomicReference A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    private final P5S A00(String str) {
        AbstractC54000QlN abstractC54000QlN = this.A08;
        if (abstractC54000QlN == null) {
            C139376fn c139376fn = super.A03;
            if (c139376fn != null) {
                return new P5S(c139376fn, str, "", "", "", -1.0f, -1, -1, -1, -1);
            }
            return null;
        }
        C132756Mc c132756Mc = abstractC54000QlN.A03;
        C139376fn c139376fn2 = super.A03;
        if (c139376fn2 == null) {
            return null;
        }
        String str2 = c132756Mc.A0W;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = c132756Mc.A0X;
        if (str3 == null) {
            str3 = "";
        }
        int i = c132756Mc.A0D;
        int i2 = c132756Mc.A0Q;
        float f = c132756Mc.A01;
        int i3 = c132756Mc.A04;
        int i4 = c132756Mc.A0I;
        String str4 = C6PB.A00(c132756Mc).A02;
        if (str4 == null) {
            str4 = "";
        }
        return new P5S(c139376fn2, str, str2, str3, str4, f, i, i2, i3, i4);
    }

    private final void A01(String str) {
        VpsEventCallback vpsEventCallback;
        C139376fn c139376fn;
        C131986Jb c131986Jb;
        String str2;
        if (!this.A0E || (vpsEventCallback = this.A02) == null || (c139376fn = super.A03) == null || (c131986Jb = c139376fn.A0D) == null || (str2 = c131986Jb.A0K) == null) {
            return;
        }
        vpsEventCallback.ADL(new P5Q(str2, String.valueOf(c139376fn.A0K), str, true));
    }

    @Override // p000X.C51122OkS, p000X.InterfaceC55991Rts
    public void AC9() {
        C116265dO c116265dO;
        int i;
        String str;
        Uri uri;
        InterfaceC56106Rw6 interfaceC56106Rw6;
        C139376fn c139376fn = super.A03;
        if (c139376fn == null || (c116265dO = this.A04) == null) {
            return;
        }
        C02M.A05("CacheManager.boostOngoingPrefetchPriority", -809217825);
        try {
            C131986Jb c131986Jb = c139376fn.A0D;
            if (c131986Jb == null || (str = c131986Jb.A0K) == null || (uri = c131986Jb.A06) == null) {
                i = 103685738;
            } else {
                String str2 = c139376fn.A0F;
                HeroPlayerSetting heroPlayerSetting = c116265dO.A0H;
                boolean z = heroPlayerSetting.abrSetting.hashUrlForUnique;
                boolean z2 = c139376fn.A0V;
                boolean z3 = heroPlayerSetting.splitLastSegmentCachekey;
                boolean z4 = heroPlayerSetting.skipThumbnailCacheKey;
                boolean z5 = heroPlayerSetting.hashCacheKey;
                C115445br c115445br = heroPlayerSetting.gen;
                String strA00 = AbstractC103564sq.A00(uri, str2, str, z, z2, z3, z4, z5, c115445br.enable_shortern_uri_cache_key, c115445br.enable_short_cache_key, c115445br.always_consider_exokey_in_cache_key);
                Map map = c116265dO.A09;
                if (map != null) {
                    synchronized (map) {
                        InterfaceC56106Rw6 interfaceC56106Rw62 = (InterfaceC56106Rw6) map.get(strA00);
                        interfaceC56106Rw6 = interfaceC56106Rw62 instanceof InterfaceC165167nT ? interfaceC56106Rw62 : null;
                    }
                    if (interfaceC56106Rw6 != null) {
                        C24750yX.A0C(EnumC139616gB.A04.mHttpPriority);
                        ((InterfaceC165167nT) interfaceC56106Rw6).D69();
                    }
                }
                i = -1657659590;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1676613240);
            throw th;
        }
    }

    @Override // p000X.C51122OkS, p000X.InterfaceC55991Rts
    public void ADu(String str) {
        C116265dO c116265dO = this.A04;
        if (c116265dO != null) {
            C139376fn c139376fn = super.A03;
            if (c139376fn == null) {
                throw AnonymousClass001.A0O();
            }
            C02M.A05("CacheManager.cancelOngoingPrefetch", 878258650);
            try {
                String str2 = c139376fn.A0F;
                C131986Jb c131986Jb = c139376fn.A0D;
                String str3 = c131986Jb.A0K;
                Uri uri = c131986Jb.A06;
                HeroPlayerSetting heroPlayerSetting = c116265dO.A0H;
                boolean z = heroPlayerSetting.abrSetting.hashUrlForUnique;
                boolean z2 = c139376fn.A0V;
                boolean z3 = heroPlayerSetting.splitLastSegmentCachekey;
                boolean z4 = heroPlayerSetting.skipThumbnailCacheKey;
                boolean z5 = heroPlayerSetting.hashCacheKey;
                C115445br c115445br = heroPlayerSetting.gen;
                String strA00 = AbstractC103564sq.A00(uri, str2, str3, z, z2, z3, z4, z5, c115445br.enable_shortern_uri_cache_key, c115445br.enable_short_cache_key, c115445br.always_consider_exokey_in_cache_key);
                Map map = c116265dO.A09;
                if (map != null) {
                    synchronized (map) {
                        InterfaceC55595RlI interfaceC55595RlI = (InterfaceC56106Rw6) map.get(strA00);
                        interfaceC55595RlI = interfaceC55595RlI instanceof InterfaceC165167nT ? interfaceC55595RlI : null;
                    }
                }
                InterfaceC165167nT interfaceC165167nT = (InterfaceC165167nT) interfaceC55595RlI;
                if (interfaceC165167nT != null) {
                    interfaceC165167nT.cancel();
                }
                C02M.A00(140195972);
            } catch (Throwable th) {
                C02M.A00(-2093051152);
                throw th;
            }
        }
        A01(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02d8 A[Catch: all -> 0x0813, TryCatch #13 {all -> 0x0813, blocks: (B:39:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e6, B:48:0x00ea, B:49:0x0100, B:51:0x0142, B:60:0x016d, B:62:0x0187, B:66:0x0190, B:68:0x0194, B:71:0x019a, B:72:0x01a4, B:74:0x01a8, B:75:0x01b9, B:80:0x01d2, B:82:0x0203, B:78:0x01be, B:83:0x021e, B:85:0x0225, B:87:0x022b, B:88:0x0239, B:90:0x028c, B:91:0x028e, B:96:0x02bb, B:98:0x02c4, B:99:0x02d0, B:101:0x02d8, B:102:0x02de, B:217:0x0538, B:219:0x053f, B:221:0x0545, B:223:0x054b, B:224:0x0550, B:227:0x055a, B:229:0x055e, B:251:0x05a7, B:252:0x05a8, B:291:0x0721, B:293:0x0747, B:295:0x074b, B:296:0x077b, B:298:0x0781, B:304:0x0792, B:306:0x07a8, B:307:0x07be, B:320:0x07d7, B:343:0x0812, B:235:0x057b, B:237:0x0582, B:239:0x0588, B:241:0x058e, B:242:0x0593, B:245:0x059d, B:247:0x05a1, B:249:0x05a5, B:209:0x0522, B:212:0x052d, B:214:0x0531, B:312:0x07cd, B:318:0x07d5, B:325:0x07e3, B:327:0x07ea, B:329:0x07f0, B:331:0x07f6, B:332:0x07fb, B:335:0x0805, B:337:0x0809, B:342:0x0811, B:340:0x080f, B:64:0x018c, B:53:0x0146, B:55:0x014a, B:57:0x014f, B:59:0x0152, B:317:0x07d4, B:215:0x0532, B:338:0x080a, B:230:0x055f, B:248:0x05a2, B:56:0x014b, B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b, B:197:0x050b, B:202:0x0514, B:203:0x051a), top: B:388:0x00cf, outer: #17, inners: #4, #5, #12, #15, #18, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0331 A[Catch: IOException -> 0x0563, all -> 0x07cf, 5zI -> 0x07de, TryCatch #18 {5zI -> 0x07de, IOException -> 0x0563, all -> 0x07cf, blocks: (B:105:0x0329, B:109:0x0331, B:111:0x0335, B:113:0x0339, B:125:0x0354, B:126:0x0356, B:128:0x035a, B:129:0x035d, B:131:0x0367, B:134:0x036d, B:137:0x0377, B:140:0x037d, B:143:0x03d6, B:155:0x0442, B:158:0x0451, B:159:0x045d, B:162:0x0473, B:170:0x048a, B:177:0x04a5, B:189:0x04dc, B:133:0x036b, B:122:0x034b, B:123:0x034e, B:124:0x0351), top: B:397:0x0329 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0335 A[Catch: IOException -> 0x0563, all -> 0x07cf, 5zI -> 0x07de, TryCatch #18 {5zI -> 0x07de, IOException -> 0x0563, all -> 0x07cf, blocks: (B:105:0x0329, B:109:0x0331, B:111:0x0335, B:113:0x0339, B:125:0x0354, B:126:0x0356, B:128:0x035a, B:129:0x035d, B:131:0x0367, B:134:0x036d, B:137:0x0377, B:140:0x037d, B:143:0x03d6, B:155:0x0442, B:158:0x0451, B:159:0x045d, B:162:0x0473, B:170:0x048a, B:177:0x04a5, B:189:0x04dc, B:133:0x036b, B:122:0x034b, B:123:0x034e, B:124:0x0351), top: B:397:0x0329 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0351 A[Catch: IOException -> 0x0563, all -> 0x07cf, 5zI -> 0x07de, TryCatch #18 {5zI -> 0x07de, IOException -> 0x0563, all -> 0x07cf, blocks: (B:105:0x0329, B:109:0x0331, B:111:0x0335, B:113:0x0339, B:125:0x0354, B:126:0x0356, B:128:0x035a, B:129:0x035d, B:131:0x0367, B:134:0x036d, B:137:0x0377, B:140:0x037d, B:143:0x03d6, B:155:0x0442, B:158:0x0451, B:159:0x045d, B:162:0x0473, B:170:0x048a, B:177:0x04a5, B:189:0x04dc, B:133:0x036b, B:122:0x034b, B:123:0x034e, B:124:0x0351), top: B:397:0x0329 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x035a A[Catch: IOException -> 0x0563, all -> 0x07cf, 5zI -> 0x07de, TryCatch #18 {5zI -> 0x07de, IOException -> 0x0563, all -> 0x07cf, blocks: (B:105:0x0329, B:109:0x0331, B:111:0x0335, B:113:0x0339, B:125:0x0354, B:126:0x0356, B:128:0x035a, B:129:0x035d, B:131:0x0367, B:134:0x036d, B:137:0x0377, B:140:0x037d, B:143:0x03d6, B:155:0x0442, B:158:0x0451, B:159:0x045d, B:162:0x0473, B:170:0x048a, B:177:0x04a5, B:189:0x04dc, B:133:0x036b, B:122:0x034b, B:123:0x034e, B:124:0x0351), top: B:397:0x0329 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x036b A[Catch: IOException -> 0x0563, all -> 0x07cf, 5zI -> 0x07de, TryCatch #18 {5zI -> 0x07de, IOException -> 0x0563, all -> 0x07cf, blocks: (B:105:0x0329, B:109:0x0331, B:111:0x0335, B:113:0x0339, B:125:0x0354, B:126:0x0356, B:128:0x035a, B:129:0x035d, B:131:0x0367, B:134:0x036d, B:137:0x0377, B:140:0x037d, B:143:0x03d6, B:155:0x0442, B:158:0x0451, B:159:0x045d, B:162:0x0473, B:170:0x048a, B:177:0x04a5, B:189:0x04dc, B:133:0x036b, B:122:0x034b, B:123:0x034e, B:124:0x0351), top: B:397:0x0329 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0434 A[Catch: IOException -> 0x04d7, 5zI -> 0x07ca, all -> 0x07e2, TRY_LEAVE, TryCatch #0 {, blocks: (B:145:0x03f6, B:147:0x03fc, B:148:0x0402, B:150:0x040c, B:151:0x0412, B:154:0x0434, B:157:0x044c, B:161:0x0463, B:165:0x047f, B:167:0x0483, B:169:0x0489, B:184:0x04d5, B:185:0x04d6, B:172:0x0494, B:174:0x0498, B:175:0x04a0, B:176:0x04a3, B:179:0x04ac, B:181:0x04b4, B:182:0x04b8, B:197:0x050b, B:233:0x0566, B:323:0x07e1, B:202:0x0514, B:203:0x051a), top: B:373:0x02de }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x044c A[Catch: IOException -> 0x04d7, 5zI -> 0x07ca, all -> 0x07e2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:145:0x03f6, B:147:0x03fc, B:148:0x0402, B:150:0x040c, B:151:0x0412, B:154:0x0434, B:157:0x044c, B:161:0x0463, B:165:0x047f, B:167:0x0483, B:169:0x0489, B:184:0x04d5, B:185:0x04d6, B:172:0x0494, B:174:0x0498, B:175:0x04a0, B:176:0x04a3, B:179:0x04ac, B:181:0x04b4, B:182:0x04b8, B:197:0x050b, B:233:0x0566, B:323:0x07e1, B:202:0x0514, B:203:0x051a), top: B:373:0x02de }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0463 A[Catch: IOException -> 0x04d7, 5zI -> 0x07ca, all -> 0x07e2, LOOP:0: B:159:0x045d->B:161:0x0463, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:145:0x03f6, B:147:0x03fc, B:148:0x0402, B:150:0x040c, B:151:0x0412, B:154:0x0434, B:157:0x044c, B:161:0x0463, B:165:0x047f, B:167:0x0483, B:169:0x0489, B:184:0x04d5, B:185:0x04d6, B:172:0x0494, B:174:0x0498, B:175:0x04a0, B:176:0x04a3, B:179:0x04ac, B:181:0x04b4, B:182:0x04b8, B:197:0x050b, B:233:0x0566, B:323:0x07e1, B:202:0x0514, B:203:0x051a), top: B:373:0x02de }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0494 A[Catch: IOException -> 0x04d7, 5zI -> 0x07ca, all -> 0x07e2, TRY_ENTER, TryCatch #0 {, blocks: (B:145:0x03f6, B:147:0x03fc, B:148:0x0402, B:150:0x040c, B:151:0x0412, B:154:0x0434, B:157:0x044c, B:161:0x0463, B:165:0x047f, B:167:0x0483, B:169:0x0489, B:184:0x04d5, B:185:0x04d6, B:172:0x0494, B:174:0x0498, B:175:0x04a0, B:176:0x04a3, B:179:0x04ac, B:181:0x04b4, B:182:0x04b8, B:197:0x050b, B:233:0x0566, B:323:0x07e1, B:202:0x0514, B:203:0x051a), top: B:373:0x02de }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04ac A[Catch: IOException -> 0x04d7, 5zI -> 0x07ca, all -> 0x07e2, TRY_ENTER, TryCatch #0 {, blocks: (B:145:0x03f6, B:147:0x03fc, B:148:0x0402, B:150:0x040c, B:151:0x0412, B:154:0x0434, B:157:0x044c, B:161:0x0463, B:165:0x047f, B:167:0x0483, B:169:0x0489, B:184:0x04d5, B:185:0x04d6, B:172:0x0494, B:174:0x0498, B:175:0x04a0, B:176:0x04a3, B:179:0x04ac, B:181:0x04b4, B:182:0x04b8, B:197:0x050b, B:233:0x0566, B:323:0x07e1, B:202:0x0514, B:203:0x051a), top: B:373:0x02de }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x057b A[Catch: all -> 0x0813, TRY_ENTER, TryCatch #13 {all -> 0x0813, blocks: (B:39:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e6, B:48:0x00ea, B:49:0x0100, B:51:0x0142, B:60:0x016d, B:62:0x0187, B:66:0x0190, B:68:0x0194, B:71:0x019a, B:72:0x01a4, B:74:0x01a8, B:75:0x01b9, B:80:0x01d2, B:82:0x0203, B:78:0x01be, B:83:0x021e, B:85:0x0225, B:87:0x022b, B:88:0x0239, B:90:0x028c, B:91:0x028e, B:96:0x02bb, B:98:0x02c4, B:99:0x02d0, B:101:0x02d8, B:102:0x02de, B:217:0x0538, B:219:0x053f, B:221:0x0545, B:223:0x054b, B:224:0x0550, B:227:0x055a, B:229:0x055e, B:251:0x05a7, B:252:0x05a8, B:291:0x0721, B:293:0x0747, B:295:0x074b, B:296:0x077b, B:298:0x0781, B:304:0x0792, B:306:0x07a8, B:307:0x07be, B:320:0x07d7, B:343:0x0812, B:235:0x057b, B:237:0x0582, B:239:0x0588, B:241:0x058e, B:242:0x0593, B:245:0x059d, B:247:0x05a1, B:249:0x05a5, B:209:0x0522, B:212:0x052d, B:214:0x0531, B:312:0x07cd, B:318:0x07d5, B:325:0x07e3, B:327:0x07ea, B:329:0x07f0, B:331:0x07f6, B:332:0x07fb, B:335:0x0805, B:337:0x0809, B:342:0x0811, B:340:0x080f, B:64:0x018c, B:53:0x0146, B:55:0x014a, B:57:0x014f, B:59:0x0152, B:317:0x07d4, B:215:0x0532, B:338:0x080a, B:230:0x055f, B:248:0x05a2, B:56:0x014b, B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b, B:197:0x050b, B:202:0x0514, B:203:0x051a), top: B:388:0x00cf, outer: #17, inners: #4, #5, #12, #15, #18, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0634 A[Catch: all -> 0x07d6, TryCatch #15 {all -> 0x07d6, blocks: (B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b), top: B:391:0x05b0, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0747 A[Catch: all -> 0x0813, TryCatch #13 {all -> 0x0813, blocks: (B:39:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e6, B:48:0x00ea, B:49:0x0100, B:51:0x0142, B:60:0x016d, B:62:0x0187, B:66:0x0190, B:68:0x0194, B:71:0x019a, B:72:0x01a4, B:74:0x01a8, B:75:0x01b9, B:80:0x01d2, B:82:0x0203, B:78:0x01be, B:83:0x021e, B:85:0x0225, B:87:0x022b, B:88:0x0239, B:90:0x028c, B:91:0x028e, B:96:0x02bb, B:98:0x02c4, B:99:0x02d0, B:101:0x02d8, B:102:0x02de, B:217:0x0538, B:219:0x053f, B:221:0x0545, B:223:0x054b, B:224:0x0550, B:227:0x055a, B:229:0x055e, B:251:0x05a7, B:252:0x05a8, B:291:0x0721, B:293:0x0747, B:295:0x074b, B:296:0x077b, B:298:0x0781, B:304:0x0792, B:306:0x07a8, B:307:0x07be, B:320:0x07d7, B:343:0x0812, B:235:0x057b, B:237:0x0582, B:239:0x0588, B:241:0x058e, B:242:0x0593, B:245:0x059d, B:247:0x05a1, B:249:0x05a5, B:209:0x0522, B:212:0x052d, B:214:0x0531, B:312:0x07cd, B:318:0x07d5, B:325:0x07e3, B:327:0x07ea, B:329:0x07f0, B:331:0x07f6, B:332:0x07fb, B:335:0x0805, B:337:0x0809, B:342:0x0811, B:340:0x080f, B:64:0x018c, B:53:0x0146, B:55:0x014a, B:57:0x014f, B:59:0x0152, B:317:0x07d4, B:215:0x0532, B:338:0x080a, B:230:0x055f, B:248:0x05a2, B:56:0x014b, B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b, B:197:0x050b, B:202:0x0514, B:203:0x051a), top: B:388:0x00cf, outer: #17, inners: #4, #5, #12, #15, #18, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0781 A[Catch: all -> 0x0813, TryCatch #13 {all -> 0x0813, blocks: (B:39:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e6, B:48:0x00ea, B:49:0x0100, B:51:0x0142, B:60:0x016d, B:62:0x0187, B:66:0x0190, B:68:0x0194, B:71:0x019a, B:72:0x01a4, B:74:0x01a8, B:75:0x01b9, B:80:0x01d2, B:82:0x0203, B:78:0x01be, B:83:0x021e, B:85:0x0225, B:87:0x022b, B:88:0x0239, B:90:0x028c, B:91:0x028e, B:96:0x02bb, B:98:0x02c4, B:99:0x02d0, B:101:0x02d8, B:102:0x02de, B:217:0x0538, B:219:0x053f, B:221:0x0545, B:223:0x054b, B:224:0x0550, B:227:0x055a, B:229:0x055e, B:251:0x05a7, B:252:0x05a8, B:291:0x0721, B:293:0x0747, B:295:0x074b, B:296:0x077b, B:298:0x0781, B:304:0x0792, B:306:0x07a8, B:307:0x07be, B:320:0x07d7, B:343:0x0812, B:235:0x057b, B:237:0x0582, B:239:0x0588, B:241:0x058e, B:242:0x0593, B:245:0x059d, B:247:0x05a1, B:249:0x05a5, B:209:0x0522, B:212:0x052d, B:214:0x0531, B:312:0x07cd, B:318:0x07d5, B:325:0x07e3, B:327:0x07ea, B:329:0x07f0, B:331:0x07f6, B:332:0x07fb, B:335:0x0805, B:337:0x0809, B:342:0x0811, B:340:0x080f, B:64:0x018c, B:53:0x0146, B:55:0x014a, B:57:0x014f, B:59:0x0152, B:317:0x07d4, B:215:0x0532, B:338:0x080a, B:230:0x055f, B:248:0x05a2, B:56:0x014b, B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b, B:197:0x050b, B:202:0x0514, B:203:0x051a), top: B:388:0x00cf, outer: #17, inners: #4, #5, #12, #15, #18, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x07a8 A[Catch: all -> 0x0813, TryCatch #13 {all -> 0x0813, blocks: (B:39:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e6, B:48:0x00ea, B:49:0x0100, B:51:0x0142, B:60:0x016d, B:62:0x0187, B:66:0x0190, B:68:0x0194, B:71:0x019a, B:72:0x01a4, B:74:0x01a8, B:75:0x01b9, B:80:0x01d2, B:82:0x0203, B:78:0x01be, B:83:0x021e, B:85:0x0225, B:87:0x022b, B:88:0x0239, B:90:0x028c, B:91:0x028e, B:96:0x02bb, B:98:0x02c4, B:99:0x02d0, B:101:0x02d8, B:102:0x02de, B:217:0x0538, B:219:0x053f, B:221:0x0545, B:223:0x054b, B:224:0x0550, B:227:0x055a, B:229:0x055e, B:251:0x05a7, B:252:0x05a8, B:291:0x0721, B:293:0x0747, B:295:0x074b, B:296:0x077b, B:298:0x0781, B:304:0x0792, B:306:0x07a8, B:307:0x07be, B:320:0x07d7, B:343:0x0812, B:235:0x057b, B:237:0x0582, B:239:0x0588, B:241:0x058e, B:242:0x0593, B:245:0x059d, B:247:0x05a1, B:249:0x05a5, B:209:0x0522, B:212:0x052d, B:214:0x0531, B:312:0x07cd, B:318:0x07d5, B:325:0x07e3, B:327:0x07ea, B:329:0x07f0, B:331:0x07f6, B:332:0x07fb, B:335:0x0805, B:337:0x0809, B:342:0x0811, B:340:0x080f, B:64:0x018c, B:53:0x0146, B:55:0x014a, B:57:0x014f, B:59:0x0152, B:317:0x07d4, B:215:0x0532, B:338:0x080a, B:230:0x055f, B:248:0x05a2, B:56:0x014b, B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b, B:197:0x050b, B:202:0x0514, B:203:0x051a), top: B:388:0x00cf, outer: #17, inners: #4, #5, #12, #15, #18, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8 A[Catch: all -> 0x081b, TryCatch #17 {all -> 0x081b, blocks: (B:7:0x003e, B:9:0x0044, B:11:0x004a, B:13:0x0052, B:15:0x0058, B:16:0x005f, B:20:0x006f, B:22:0x0079, B:23:0x007d, B:33:0x00b2, B:35:0x00b8, B:37:0x00be, B:24:0x0093, B:26:0x0097, B:28:0x009b, B:30:0x00a8, B:32:0x00ac, B:38:0x00c7, B:308:0x07c5, B:345:0x0814, B:346:0x081a, B:39:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e6, B:48:0x00ea, B:49:0x0100, B:51:0x0142, B:60:0x016d, B:62:0x0187, B:66:0x0190, B:68:0x0194, B:71:0x019a, B:72:0x01a4, B:74:0x01a8, B:75:0x01b9, B:80:0x01d2, B:82:0x0203, B:78:0x01be, B:83:0x021e, B:85:0x0225, B:87:0x022b, B:88:0x0239, B:90:0x028c, B:91:0x028e, B:96:0x02bb, B:98:0x02c4, B:99:0x02d0, B:101:0x02d8, B:102:0x02de, B:217:0x0538, B:219:0x053f, B:221:0x0545, B:223:0x054b, B:224:0x0550, B:227:0x055a, B:229:0x055e, B:251:0x05a7, B:252:0x05a8, B:291:0x0721, B:293:0x0747, B:295:0x074b, B:296:0x077b, B:298:0x0781, B:304:0x0792, B:306:0x07a8, B:307:0x07be, B:320:0x07d7, B:343:0x0812, B:235:0x057b, B:237:0x0582, B:239:0x0588, B:241:0x058e, B:242:0x0593, B:245:0x059d, B:247:0x05a1, B:249:0x05a5, B:209:0x0522, B:212:0x052d, B:214:0x0531, B:312:0x07cd, B:318:0x07d5, B:325:0x07e3, B:327:0x07ea, B:329:0x07f0, B:331:0x07f6, B:332:0x07fb, B:335:0x0805, B:337:0x0809, B:342:0x0811, B:340:0x080f, B:64:0x018c, B:53:0x0146, B:55:0x014a, B:57:0x014f, B:59:0x0152, B:317:0x07d4, B:215:0x0532, B:338:0x080a, B:230:0x055f, B:248:0x05a2, B:56:0x014b, B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b, B:197:0x050b, B:202:0x0514, B:203:0x051a), top: B:393:0x003e, outer: #3, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0863 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0484 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x03f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:405:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016d A[Catch: all -> 0x0813, TryCatch #13 {all -> 0x0813, blocks: (B:39:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e6, B:48:0x00ea, B:49:0x0100, B:51:0x0142, B:60:0x016d, B:62:0x0187, B:66:0x0190, B:68:0x0194, B:71:0x019a, B:72:0x01a4, B:74:0x01a8, B:75:0x01b9, B:80:0x01d2, B:82:0x0203, B:78:0x01be, B:83:0x021e, B:85:0x0225, B:87:0x022b, B:88:0x0239, B:90:0x028c, B:91:0x028e, B:96:0x02bb, B:98:0x02c4, B:99:0x02d0, B:101:0x02d8, B:102:0x02de, B:217:0x0538, B:219:0x053f, B:221:0x0545, B:223:0x054b, B:224:0x0550, B:227:0x055a, B:229:0x055e, B:251:0x05a7, B:252:0x05a8, B:291:0x0721, B:293:0x0747, B:295:0x074b, B:296:0x077b, B:298:0x0781, B:304:0x0792, B:306:0x07a8, B:307:0x07be, B:320:0x07d7, B:343:0x0812, B:235:0x057b, B:237:0x0582, B:239:0x0588, B:241:0x058e, B:242:0x0593, B:245:0x059d, B:247:0x05a1, B:249:0x05a5, B:209:0x0522, B:212:0x052d, B:214:0x0531, B:312:0x07cd, B:318:0x07d5, B:325:0x07e3, B:327:0x07ea, B:329:0x07f0, B:331:0x07f6, B:332:0x07fb, B:335:0x0805, B:337:0x0809, B:342:0x0811, B:340:0x080f, B:64:0x018c, B:53:0x0146, B:55:0x014a, B:57:0x014f, B:59:0x0152, B:317:0x07d4, B:215:0x0532, B:338:0x080a, B:230:0x055f, B:248:0x05a2, B:56:0x014b, B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b, B:197:0x050b, B:202:0x0514, B:203:0x051a), top: B:388:0x00cf, outer: #17, inners: #4, #5, #12, #15, #18, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028c A[Catch: all -> 0x0813, TryCatch #13 {all -> 0x0813, blocks: (B:39:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e6, B:48:0x00ea, B:49:0x0100, B:51:0x0142, B:60:0x016d, B:62:0x0187, B:66:0x0190, B:68:0x0194, B:71:0x019a, B:72:0x01a4, B:74:0x01a8, B:75:0x01b9, B:80:0x01d2, B:82:0x0203, B:78:0x01be, B:83:0x021e, B:85:0x0225, B:87:0x022b, B:88:0x0239, B:90:0x028c, B:91:0x028e, B:96:0x02bb, B:98:0x02c4, B:99:0x02d0, B:101:0x02d8, B:102:0x02de, B:217:0x0538, B:219:0x053f, B:221:0x0545, B:223:0x054b, B:224:0x0550, B:227:0x055a, B:229:0x055e, B:251:0x05a7, B:252:0x05a8, B:291:0x0721, B:293:0x0747, B:295:0x074b, B:296:0x077b, B:298:0x0781, B:304:0x0792, B:306:0x07a8, B:307:0x07be, B:320:0x07d7, B:343:0x0812, B:235:0x057b, B:237:0x0582, B:239:0x0588, B:241:0x058e, B:242:0x0593, B:245:0x059d, B:247:0x05a1, B:249:0x05a5, B:209:0x0522, B:212:0x052d, B:214:0x0531, B:312:0x07cd, B:318:0x07d5, B:325:0x07e3, B:327:0x07ea, B:329:0x07f0, B:331:0x07f6, B:332:0x07fb, B:335:0x0805, B:337:0x0809, B:342:0x0811, B:340:0x080f, B:64:0x018c, B:53:0x0146, B:55:0x014a, B:57:0x014f, B:59:0x0152, B:317:0x07d4, B:215:0x0532, B:338:0x080a, B:230:0x055f, B:248:0x05a2, B:56:0x014b, B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b, B:197:0x050b, B:202:0x0514, B:203:0x051a), top: B:388:0x00cf, outer: #17, inners: #4, #5, #12, #15, #18, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02c4 A[Catch: all -> 0x0813, TryCatch #13 {all -> 0x0813, blocks: (B:39:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e6, B:48:0x00ea, B:49:0x0100, B:51:0x0142, B:60:0x016d, B:62:0x0187, B:66:0x0190, B:68:0x0194, B:71:0x019a, B:72:0x01a4, B:74:0x01a8, B:75:0x01b9, B:80:0x01d2, B:82:0x0203, B:78:0x01be, B:83:0x021e, B:85:0x0225, B:87:0x022b, B:88:0x0239, B:90:0x028c, B:91:0x028e, B:96:0x02bb, B:98:0x02c4, B:99:0x02d0, B:101:0x02d8, B:102:0x02de, B:217:0x0538, B:219:0x053f, B:221:0x0545, B:223:0x054b, B:224:0x0550, B:227:0x055a, B:229:0x055e, B:251:0x05a7, B:252:0x05a8, B:291:0x0721, B:293:0x0747, B:295:0x074b, B:296:0x077b, B:298:0x0781, B:304:0x0792, B:306:0x07a8, B:307:0x07be, B:320:0x07d7, B:343:0x0812, B:235:0x057b, B:237:0x0582, B:239:0x0588, B:241:0x058e, B:242:0x0593, B:245:0x059d, B:247:0x05a1, B:249:0x05a5, B:209:0x0522, B:212:0x052d, B:214:0x0531, B:312:0x07cd, B:318:0x07d5, B:325:0x07e3, B:327:0x07ea, B:329:0x07f0, B:331:0x07f6, B:332:0x07fb, B:335:0x0805, B:337:0x0809, B:342:0x0811, B:340:0x080f, B:64:0x018c, B:53:0x0146, B:55:0x014a, B:57:0x014f, B:59:0x0152, B:317:0x07d4, B:215:0x0532, B:338:0x080a, B:230:0x055f, B:248:0x05a2, B:56:0x014b, B:253:0x05b0, B:258:0x0605, B:260:0x060b, B:267:0x0634, B:269:0x063b, B:272:0x0663, B:274:0x066b, B:277:0x0675, B:280:0x0681, B:283:0x06ce, B:284:0x0700, B:285:0x0703, B:289:0x070c, B:276:0x0673, B:262:0x060f, B:264:0x0621, B:266:0x062b, B:197:0x050b, B:202:0x0514, B:203:0x051a), top: B:388:0x00cf, outer: #17, inners: #4, #5, #12, #15, #18, #19 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.5dO] */
    /* JADX WARN: Type inference failed for: r32v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r32v3, types: [X.Rw6] */
    /* JADX WARN: Type inference failed for: r32v4, types: [X.7nT, X.RlI, X.Rw6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r4v9, types: [long] */
    @Override // p000X.C51122OkS, p000X.InterfaceC55991Rts
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void APC() throws Exception {
        VpsEventCallback vpsEventCallback;
        P5S p5sA00;
        long jA00;
        Map map;
        boolean zContainsKey;
        int i;
        ?? A04;
        C115755cT c115755cT;
        int iA01;
        int iA012;
        Map map2;
        C116325dU c116325dUA03;
        C6OE c6oe;
        long j;
        Map map3;
        C116325dU c116325dUA032;
        int i2;
        C53607QRo c53607QRoA04;
        C53607QRo c53607QRoA01;
        Uri uriA07;
        long j2;
        int i3;
        EnumC139616gB enumC139616gB;
        C6OF c6of;
        C131986Jb c131986Jb;
        long j3;
        String str;
        Iterator it;
        Map map4;
        long jCf9;
        int i4;
        Map map5;
        Map map6;
        C116325dU c116325dUA033;
        String str2;
        String str3;
        Uri uri;
        ?? r1 = this.A04;
        C139376fn c139376fn = super.A03;
        if (c139376fn == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC56114RwE interfaceC56114RwE = this.A01;
        InterfaceC165187nV interfaceC165187nV = this.A03;
        VpsEventCallback vpsEventCallback2 = this.A02;
        InterfaceC165427nw interfaceC165427nw = this.A06;
        boolean z = this.A0C;
        boolean z2 = this.A0A;
        boolean z3 = this.A0B;
        long j4 = this.A00;
        AtomicReference atomicReference = this.A09;
        AbstractC54000QlN abstractC54000QlN = this.A08;
        C6NL c6nl = this.A07;
        if (r1 != 0) {
            try {
                C02M.A05("CacheManager.prefetchSync", -1429706638);
                try {
                    C131986Jb c131986Jb2 = c139376fn.A0D;
                    if (c131986Jb2 != null) {
                        String str4 = c131986Jb2.A0K;
                        String str5 = str4;
                        if (str4 == null) {
                            str5 = "";
                        }
                        HeroPlayerSetting heroPlayerSetting = r1.A0H;
                        if (heroPlayerSetting.gen.enable_warmup_time_tracker && str5.length() != 0) {
                            AbstractC139466fw.A00(EnumC139456fv.A04, str5);
                        }
                        long j5 = c139376fn.A02;
                        long j6 = r1.A00;
                        if (j5 >= j6) {
                            String str6 = C116265dO.A0N;
                            Uri uri2 = c139376fn.A0D.A06;
                            AbstractC93734aB.A1Y("Attempting to prefetch more bytes than the prefetch size %s %d %d", str6, new Object[]{uri2 != null ? uri2.toString() : null, Integer.valueOf(c139376fn.A02), Long.valueOf(j6)});
                            jA00 = 0;
                        } else {
                            C131986Jb c131986Jb3 = c139376fn.A0D;
                            if (c131986Jb3 == null || (uri = c131986Jb3.A06) == null || !DGWRegionHintManager.SERVICE_KEY_MSYS.equals(uri.getScheme()) || c139376fn.A0O == null) {
                                C02M.A05("CacheManager.prefetchToCache", 1480255522);
                                try {
                                    jA00 = 0;
                                    if (c139376fn.A02 == 0) {
                                        i = -1469133241;
                                    } else {
                                        C116225dK c116225dK = r1.A07;
                                        if (c116225dK != null && (str3 = c139376fn.A0D.A0K) != null && heroPlayerSetting.isVideoPrefetchQplPipelineEnabled) {
                                            c116225dK.A00(new PrefetchTaskDataFetchIssuedEvent(str3, String.valueOf(c139376fn.A0K), String.valueOf(c139376fn.A04)));
                                        }
                                        String str7 = c139376fn.A0F;
                                        C131986Jb c131986Jb4 = c139376fn.A0D;
                                        String str8 = c131986Jb4.A0K;
                                        Uri uri3 = c131986Jb4.A06;
                                        boolean z4 = heroPlayerSetting.abrSetting.hashUrlForUnique;
                                        boolean z5 = c139376fn.A0V;
                                        boolean z6 = heroPlayerSetting.splitLastSegmentCachekey;
                                        boolean z7 = heroPlayerSetting.skipThumbnailCacheKey;
                                        boolean z8 = heroPlayerSetting.hashCacheKey;
                                        C115445br c115445br = heroPlayerSetting.gen;
                                        String strA00 = AbstractC103564sq.A00(uri3, str7, str8, z4, z5, z6, z7, z8, c115445br.enable_shortern_uri_cache_key, c115445br.enable_short_cache_key, c115445br.always_consider_exokey_in_cache_key);
                                        if ((heroPlayerSetting.skipPrefetchInCacheManager || heroPlayerSetting.skipOngoingPrefetchInCacheManager) && (map = r1.A09) != null) {
                                            synchronized (map) {
                                                try {
                                                    zContainsKey = map.containsKey(strA00);
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                            if (zContainsKey) {
                                                AbstractC103564sq.A02(C116265dO.A0N, "prefetch request for Vid:%s with length:%d is skipped because a prefetch request with the same vid is already in progress", c139376fn.A0D.A0K, Integer.valueOf(c139376fn.A02));
                                                i = -2121567650;
                                            } else {
                                                C139496fz c139496fz = new C139496fz(r1, c139376fn.A02);
                                                C116325dU c116325dUA034 = r1.A03();
                                                EnumC132956Mw enumC132956Mw = EnumC132956Mw.PROGRESSIVE;
                                                int i5 = c139376fn.A04;
                                                if (i5 == 1) {
                                                    enumC132956Mw = EnumC132956Mw.DASH_AUDIO;
                                                } else if (i5 == 2) {
                                                    enumC132956Mw = EnumC132956Mw.DASH_VIDEO;
                                                }
                                                if (c116325dUA034 == null) {
                                                    if (c116225dK != null && (str2 = c139376fn.A0D.A0K) != null) {
                                                        c116225dK.A00(new C139506g0(str2, enumC132956Mw.toString()));
                                                    }
                                                    String str9 = C116265dO.A0N;
                                                    C131986Jb c131986Jb5 = c139376fn.A0D;
                                                    AbstractC103564sq.A02(str9, "Prefetch Vid:%s from %s, Format:%s, PrefetchLength:%d, RequestKey:%s, AugmentedKey: %s", c131986Jb5.A0K, c131986Jb5.A0C, c131986Jb5.A08.name(), Integer.valueOf(c139376fn.A02), str7, strA00);
                                                    int i6 = !c139376fn.A0L ? 1 : 0;
                                                    ?? atomicBoolean = new AtomicBoolean(false);
                                                    C131986Jb c131986Jb6 = c139376fn.A0D;
                                                    String str10 = c131986Jb6.A0K;
                                                    String str11 = c131986Jb6.A0C;
                                                    A04 = c131986Jb6.A0D;
                                                    C139526g2 c139526g2 = new C139526g2(c139376fn.A0A, c131986Jb6.A07, str10, str11, A04, c139376fn.A0S, c139376fn.A0R, c6nl == null ? c6nl.A0I : null, atomicBoolean, c131986Jb6.A0R, z5, c139376fn.A0K);
                                                    String str12 = c139376fn.A0G;
                                                    boolean z9 = enumC132956Mw == enumC132956Mw;
                                                    HashMap map7 = new HashMap();
                                                    c115755cT = r1.A0F;
                                                    if (c115755cT == null) {
                                                        iA01 = C115755cT.A01(c115755cT, 8);
                                                        iA012 = C115755cT.A01(c115755cT, 0);
                                                    } else {
                                                        iA01 = -1;
                                                        iA012 = -1;
                                                    }
                                                    C131986Jb c131986Jb7 = c139376fn.A0D;
                                                    A04 = r1.A04(interfaceC56114RwE, vpsEventCallback2, interfaceC165187nV, enumC132956Mw, c139526g2, interfaceC165427nw, null, str12, abstractC54000QlN == null ? abstractC54000QlN.A03.A0W : null, null, map7, atomicBoolean, new AtomicBoolean(false), -1, i6, iA01, iA012, 0L, true, z9, c131986Jb7.A0T, c131986Jb7.A0U, z, z2, z3, false);
                                                    c6oe = new C6OE(c139376fn.A0D.A0K);
                                                    try {
                                                        i3 = c139376fn.A02;
                                                    } catch (C127345zI e) {
                                                        throw e;
                                                    } catch (IOException e2) {
                                                        e = e2;
                                                        j = 0;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        atomicBoolean = 0;
                                                        A04.close();
                                                        if (atomicBoolean == 0 && r1.A03() != null && (c116325dUA03 = r1.A03()) != null) {
                                                            c116325dUA03.Cp0(c139496fz, strA00);
                                                        }
                                                        if (AbstractC115965cq.A01(r1.A0I) && strA00 != null && (map2 = r1.A09) != null) {
                                                            synchronized (map2) {
                                                                try {
                                                                    map2.remove(strA00);
                                                                } finally {
                                                                }
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    if (i3 <= 0 || i3 == -1) {
                                                        if (heroPlayerSetting.enableHttpPriorityForPrefetch) {
                                                            enumC139616gB = EnumC139616gB.A00;
                                                        } else {
                                                            EnumC139366fm enumC139366fm = c139376fn.A0C;
                                                            if (enumC139366fm != null) {
                                                                int iOrdinal = enumC139366fm.ordinal();
                                                                enumC139616gB = (iOrdinal == 6 || iOrdinal == 7) ? EnumC139616gB.A01 : (iOrdinal == 9 || iOrdinal == 8) ? EnumC139616gB.A03 : EnumC139616gB.A02;
                                                            }
                                                        }
                                                        c6of = enumC139616gB.mHttpPriority;
                                                        if (c6of == null) {
                                                            C24750yX.A0F(c6of);
                                                        }
                                                        Map mapEmptyMap = Collections.emptyMap();
                                                        c131986Jb = c139376fn.A0D;
                                                        if (c131986Jb != null || (uri = c131986Jb.A06) == null) {
                                                            Uri uri4 = Uri.EMPTY;
                                                        }
                                                        j = 0;
                                                        j3 = c139376fn.A07;
                                                        if (j3 <= 0) {
                                                            j3 = 0;
                                                        }
                                                        int i7 = c139376fn.A02;
                                                        long j7 = i7 > 0 ? i7 : -1;
                                                        String str13 = c139376fn.A0H;
                                                        int i8 = c139376fn.A01;
                                                        C6OD c6od = new C6OD(c6of, c6oe, str13, null, null, null, "", "", null, null, 0, 0, 0, enumC132956Mw.value, 1, -1, -1, -1, -1, i8, -1L, -1L, -1L, -1L, -1L, -1L, false, false, false, false, false, false);
                                                        String str14 = str7 != null ? str7 : null;
                                                        AbstractC116205dI.A04(uri4, "The uri must be set.");
                                                        C6OB c6ob = new C6OB(uri4, c6od, str14, mapEmptyMap, null, 1, 0, 0L, j3, j7);
                                                        if (heroPlayerSetting.enableCDNDebugHeaders) {
                                                            try {
                                                                String str15 = c139376fn.A0D.A0K;
                                                                if (str15 != null) {
                                                                    AbstractC139646gE.A01(c6ob, "x-fb-abr-video-id", str15);
                                                                }
                                                                AbstractC139646gE.A01(c6ob, "x-fb-abr-is-prefetch", ConstantsKt.CAMERA_ID_BACK);
                                                                if (str13 != null) {
                                                                    AbstractC139646gE.A01(c6ob, "x-fb-abr-quality-label", str13);
                                                                }
                                                                AbstractC139646gE.A01(c6ob, AbstractC50862Ofx.A00(306), String.valueOf(i8));
                                                                AbstractC139646gE.A01(c6ob, AbstractC50862Ofx.A00(307), String.valueOf(enumC132956Mw.value));
                                                            } catch (C127345zI e3) {
                                                                throw e3;
                                                            } catch (IOException e4) {
                                                                e = e4;
                                                                AbstractC93734aB.A1X("IO Exception prefetching CacheKey:%s, Read:%d", str9, e, new Object[]{str7, Long.valueOf(j)});
                                                                if (!heroPlayerSetting.rethrowExceptionPrefetchToCache) {
                                                                    throw e;
                                                                }
                                                                A04.close();
                                                                if (j == 0 && r1.A03() != null && (c116325dUA032 = r1.A03()) != null) {
                                                                    c116325dUA032.Cp0(c139496fz, strA00);
                                                                }
                                                                if (AbstractC115965cq.A01(r1.A0I) && strA00 != null && (map3 = r1.A09) != null) {
                                                                    synchronized (map3) {
                                                                        map3.remove(strA00);
                                                                    }
                                                                }
                                                                C02M.A05("CacheManager.maybeCaptureInitializationChunk", 287869896);
                                                                try {
                                                                    InterfaceC165167nT interfaceC165167nTA04 = r1.A04(null, null, null, EnumC132956Mw.DASH_VIDEO, c139526g2, null, null, "initSeg", null, null, new HashMap(), new AtomicBoolean(false), new AtomicBoolean(false), -1, 0, 0, 0, 0L, false, false, false, false, false, false, false, true);
                                                                    if (abstractC54000QlN != null) {
                                                                    }
                                                                    C02M.A00(i2);
                                                                    AbstractC103564sq.A02(str9, "Prefetched VideoId %s, PrefetchLength %d, total read %d, fetched length from network %d, CacheKey %s", c139376fn.A0D.A0K, Integer.valueOf(c139376fn.A02), Long.valueOf(j), Long.valueOf(c139496fz.A00), strA00);
                                                                    if (c116225dK != null) {
                                                                    }
                                                                    if (A04 instanceof C139606gA) {
                                                                    }
                                                                    if (j > 0) {
                                                                    }
                                                                    if (c116225dK != null) {
                                                                    }
                                                                    jA00 = c139496fz.A00;
                                                                    i = 1661755009;
                                                                    C02M.A00(i);
                                                                    if (heroPlayerSetting.gen.enable_warmup_time_tracker) {
                                                                    }
                                                                    C02M.A00(-360891217);
                                                                    C139726gN c139726gN = C139726gN.A01;
                                                                    C131986Jb c131986Jb8 = c139376fn.A0D;
                                                                    C24750yX.A0B(c131986Jb8);
                                                                    c139726gN.A01(c131986Jb8, jA00);
                                                                    if (this.A0E) {
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    C02M.A00(21349542);
                                                                    throw th3;
                                                                }
                                                            }
                                                        }
                                                        if (j4 > 0) {
                                                            AbstractC139646gE.A01(c6ob, "x-fb-socket-option", AbstractC10760Rg.A0W("QUIC_MAX_PACING_RATE=", j4));
                                                        }
                                                        str = heroPlayerSetting.bandwidthEstimationSetting.tasosBweReqHeadersToSend;
                                                        if (str.length() > 0) {
                                                            AbstractC139646gE.A01(c6ob, str, ConstantsKt.CAMERA_ID_BACK);
                                                        }
                                                        it = heroPlayerSetting.bandwidthEstimationSetting.tasosMiscHeadersMap.entrySet().iterator();
                                                        while (it.hasNext()) {
                                                            Map.Entry entryA13 = AnonymousClass001.A13(it);
                                                            AbstractC139646gE.A01(c6ob, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                                                        }
                                                        map4 = r1.A0I;
                                                        if (AbstractC115965cq.A01(map4) && strA00 != null && (map5 = r1.A09) != null) {
                                                            synchronized (map5) {
                                                                try {
                                                                    map5.put(strA00, A04);
                                                                } catch (Throwable th4) {
                                                                    throw th4;
                                                                }
                                                            }
                                                        }
                                                        jCf9 = A04.Cf9(c6ob);
                                                        if (jCf9 > 0) {
                                                            int i9 = c139376fn.A02;
                                                            c139376fn.A02 = i9 > 0 ? (int) Math.min(i9, (int) jCf9) : (int) jCf9;
                                                        }
                                                        i4 = c139376fn.A02;
                                                        if (i4 < j6) {
                                                            Uri uri5 = c139376fn.A0D.A06;
                                                            AbstractC93734aB.A1Y("Attempting to completed unbounded prefetch with more bytes than the prefetch size %s %d %d", str9, new Object[]{uri5 != null ? uri5.toString() : null, Integer.valueOf(c139376fn.A02), Long.valueOf(j6)});
                                                            throw AnonymousClass001.A0H("Attempting to cache amount greater than CacheSize");
                                                        }
                                                        if (i4 > 0) {
                                                            try {
                                                                C0T6.A01("CacheManager.readPrefetchBytes", 1654670331);
                                                                try {
                                                                    int i10 = r1.A01;
                                                                    byte[] bArr = new byte[i10];
                                                                    while (true) {
                                                                        try {
                                                                            if (j == c139376fn.A02) {
                                                                                break;
                                                                            }
                                                                            long j8 = A04.read(bArr, 0, (int) Math.min(i10, r9 - ((int) j)));
                                                                            if (j8 == -1) {
                                                                                break;
                                                                            } else {
                                                                                j += j8;
                                                                            }
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            C0T6.A00(-1947067260);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    C0T6.A00(-1516375703);
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                }
                                                            } catch (C127345zI e5) {
                                                                if (0 == 0) {
                                                                    throw e5;
                                                                }
                                                                A04.close();
                                                                if (AbstractC115965cq.A01(map4) && strA00 != null && (map3 = r1.A09) != null) {
                                                                    synchronized (map3) {
                                                                        try {
                                                                            map3.remove(strA00);
                                                                        } finally {
                                                                        }
                                                                    }
                                                                }
                                                            } catch (IOException e6) {
                                                                e = e6;
                                                                AbstractC93734aB.A1X("IO Exception prefetching CacheKey:%s, Read:%d", str9, e, new Object[]{str7, Long.valueOf(j)});
                                                                if (!heroPlayerSetting.rethrowExceptionPrefetchToCache) {
                                                                }
                                                            }
                                                        } else {
                                                            j = 0;
                                                        }
                                                        A04.close();
                                                        if (j == 0 && r1.A03() != null && (c116325dUA033 = r1.A03()) != null) {
                                                            c116325dUA033.Cp0(c139496fz, strA00);
                                                        }
                                                        if (AbstractC115965cq.A01(r1.A0I) && strA00 != null && (map6 = r1.A09) != null) {
                                                            synchronized (map6) {
                                                                map6.remove(strA00);
                                                            }
                                                        }
                                                        C02M.A05("CacheManager.maybeCaptureInitializationChunk", 287869896);
                                                        InterfaceC165167nT interfaceC165167nTA042 = r1.A04(null, null, null, EnumC132956Mw.DASH_VIDEO, c139526g2, null, null, "initSeg", null, null, new HashMap(), new AtomicBoolean(false), new AtomicBoolean(false), -1, 0, 0, 0, 0L, false, false, false, false, false, false, false, true);
                                                        if (abstractC54000QlN != null) {
                                                            i2 = -542016893;
                                                        } else if (atomicReference == null) {
                                                            i2 = 1940870479;
                                                        } else if (c139376fn.A08 > -1 || heroPlayerSetting.enableSecondPhasePrefetchWebm) {
                                                            String strA08 = abstractC54000QlN.A08();
                                                            C24750yX.A0C(strA08);
                                                            if (AbstractC18130li.A0V(strA08, "webm", false)) {
                                                                C53607QRo c53607QRo = abstractC54000QlN.A04;
                                                                c53607QRoA04 = abstractC54000QlN.A04();
                                                                if (c53607QRo != null) {
                                                                    c53607QRoA01 = c53607QRo.A01(c53607QRoA04, abstractC54000QlN.A08());
                                                                }
                                                                i2 = 1940870479;
                                                            } else {
                                                                c53607QRoA01 = abstractC54000QlN.A04();
                                                                c53607QRoA04 = c53607QRoA01;
                                                            }
                                                            if (c53607QRoA01 != null) {
                                                                C152197Ab c152197Ab = r1.A0G;
                                                                abstractC54000QlN.A05.get(0);
                                                                C132756Mc c132756Mc = abstractC54000QlN.A03;
                                                                InterfaceC55607RlU interfaceC55607RlUALU = c152197Ab.ALU(c132756Mc, C6M5.A03, null, C17700kr.A00, -1, false);
                                                                if (interfaceC55607RlUALU == null) {
                                                                    i2 = -546131736;
                                                                } else {
                                                                    Map mapEmptyMap2 = Collections.emptyMap();
                                                                    if (c53607QRoA04 == null || (uriA07 = AbstractC93744aC.A07(c53607QRoA04, abstractC54000QlN)) == null) {
                                                                        uriA07 = Uri.EMPTY;
                                                                    }
                                                                    long j9 = c53607QRoA01.A02;
                                                                    long j10 = c53607QRoA01.A01;
                                                                    if (j10 <= 0) {
                                                                        j10 = -1;
                                                                    }
                                                                    C6OD c6od2 = new C6OD(C6OF.A02, c6oe, c139376fn.A0H, null, null, null, "", "", null, null, 0, 0, 0, enumC132956Mw.value, 1, -1, -1, -1, -1, c139376fn.A01, -1L, -1L, -1L, -1L, -1L, -1L, false, false, false, false, false, false);
                                                                    String str16 = str7 != null ? str7 : null;
                                                                    AbstractC116205dI.A04(uriA07, "The uri must be set.");
                                                                    C51460Oth c51460Oth = new C51460Oth(c132756Mc, new C133116Nm(interfaceC165167nTA042, false), new C6OB(uriA07, c6od2, str16, mapEmptyMap2, null, 1, 0, 0L, j9, j10), interfaceC55607RlUALU, null, 0);
                                                                    try {
                                                                        try {
                                                                            c51460Oth.Bds();
                                                                            try {
                                                                                atomicReference.set(c51460Oth);
                                                                            } catch (IOException e7) {
                                                                                e = e7;
                                                                                AbstractC93734aB.A1X("Failed to load initialization chunk", str9, e, new Object[0]);
                                                                                atomicReference.set(null);
                                                                                i2 = 1940870479;
                                                                                C02M.A00(i2);
                                                                                AbstractC103564sq.A02(str9, "Prefetched VideoId %s, PrefetchLength %d, total read %d, fetched length from network %d, CacheKey %s", c139376fn.A0D.A0K, Integer.valueOf(c139376fn.A02), Long.valueOf(j), Long.valueOf(c139496fz.A00), strA00);
                                                                                if (c116225dK != null) {
                                                                                    String str17 = c139376fn.A0D.A0K;
                                                                                    boolean z10 = c139376fn.A0K;
                                                                                    c116225dK.A00(new PrefetchTaskDataFetchCompletedEvent(str17, String.valueOf(z10), String.valueOf(i5), C7VA.A00(c139376fn.A0E), j, c139496fz.A00, C116275dP.A00(abstractC54000QlN, j, z10)));
                                                                                }
                                                                                if (A04 instanceof C139606gA) {
                                                                                }
                                                                                if (j > 0) {
                                                                                    AbstractC103564sq.A02(str9, "resourceLength of videoId %s is %d", c139376fn.A0D.A0K, Long.valueOf(j2));
                                                                                }
                                                                                if (c116225dK != null) {
                                                                                }
                                                                                jA00 = c139496fz.A00;
                                                                                i = 1661755009;
                                                                                C02M.A00(i);
                                                                                if (heroPlayerSetting.gen.enable_warmup_time_tracker) {
                                                                                    AbstractC139466fw.A00(EnumC139456fv.A02, str5);
                                                                                }
                                                                                C02M.A00(-360891217);
                                                                                C139726gN c139726gN2 = C139726gN.A01;
                                                                                C131986Jb c131986Jb82 = c139376fn.A0D;
                                                                                C24750yX.A0B(c131986Jb82);
                                                                                c139726gN2.A01(c131986Jb82, jA00);
                                                                                if (this.A0E) {
                                                                                }
                                                                            }
                                                                        } catch (IOException e8) {
                                                                            e = e8;
                                                                        }
                                                                    } catch (EOFException unused) {
                                                                    }
                                                                    i2 = 1940870479;
                                                                }
                                                            }
                                                        }
                                                        C02M.A00(i2);
                                                        AbstractC103564sq.A02(str9, "Prefetched VideoId %s, PrefetchLength %d, total read %d, fetched length from network %d, CacheKey %s", c139376fn.A0D.A0K, Integer.valueOf(c139376fn.A02), Long.valueOf(j), Long.valueOf(c139496fz.A00), strA00);
                                                        if (c116225dK != null && heroPlayerSetting.isVideoPrefetchQplPipelineEnabled) {
                                                            String str172 = c139376fn.A0D.A0K;
                                                            boolean z102 = c139376fn.A0K;
                                                            c116225dK.A00(new PrefetchTaskDataFetchCompletedEvent(str172, String.valueOf(z102), String.valueOf(i5), C7VA.A00(c139376fn.A0E), j, c139496fz.A00, C116275dP.A00(abstractC54000QlN, j, z102)));
                                                        }
                                                        j2 = A04 instanceof C139606gA ? ((C139606gA) A04).A02 : 0L;
                                                        if (j > 0 && j2 > 0) {
                                                            AbstractC103564sq.A02(str9, "resourceLength of videoId %s is %d", c139376fn.A0D.A0K, Long.valueOf(j2));
                                                        }
                                                        if (c116225dK != null) {
                                                            C131986Jb c131986Jb9 = c139376fn.A0D;
                                                            c116225dK.A00(new C139706gK(c131986Jb9.A0K, enumC132956Mw.toString(), c131986Jb9.A0G, true));
                                                        }
                                                        jA00 = c139496fz.A00;
                                                        i = 1661755009;
                                                    }
                                                } else {
                                                    if (heroPlayerSetting.skipPrefetchInCacheManager) {
                                                        if (heroPlayerSetting.isVideoPrefetchQplPipelineEnabled && c116225dK != null) {
                                                            c116225dK.A00(new P5O(c139376fn));
                                                        }
                                                        boolean zBVm = heroPlayerSetting.useIsCachedSkipInit ? c116325dUA034.BVm(strA00, c139376fn.A07, c139376fn.A02) : c116325dUA034.BVk(strA00, c139376fn.A07, c139376fn.A02);
                                                        if (heroPlayerSetting.isVideoPrefetchQplPipelineEnabled && c116225dK != null) {
                                                            String str18 = c139376fn.A0D.A0K;
                                                            boolean z11 = c139376fn.A0K;
                                                            String strValueOf = String.valueOf(z11);
                                                            String strValueOf2 = String.valueOf(i5);
                                                            long j11 = c139376fn.A02;
                                                            c116225dK.A00(new PrefetchTaskDataFetchCompletedEvent(str18, strValueOf, strValueOf2, C7VA.A00(c139376fn.A0E), j11, 0L, C116275dP.A00(abstractC54000QlN, j11, z11)));
                                                        }
                                                        if (zBVm) {
                                                            AbstractC103564sq.A02(C116265dO.A0N, "prefetch request for Vid:%s with length:%d is skipped because it is already in cache %s", c139376fn.A0D.A0K, Integer.valueOf(c139376fn.A02), strA00);
                                                            i = -77616876;
                                                        }
                                                    }
                                                    c116325dUA034.A6T(c139496fz, strA00);
                                                    if (c116225dK != null) {
                                                        c116225dK.A00(new C139506g0(str2, enumC132956Mw.toString()));
                                                    }
                                                    String str92 = C116265dO.A0N;
                                                    C131986Jb c131986Jb52 = c139376fn.A0D;
                                                    AbstractC103564sq.A02(str92, "Prefetch Vid:%s from %s, Format:%s, PrefetchLength:%d, RequestKey:%s, AugmentedKey: %s", c131986Jb52.A0K, c131986Jb52.A0C, c131986Jb52.A08.name(), Integer.valueOf(c139376fn.A02), str7, strA00);
                                                    int i62 = !c139376fn.A0L ? 1 : 0;
                                                    ?? atomicBoolean2 = new AtomicBoolean(false);
                                                    C131986Jb c131986Jb62 = c139376fn.A0D;
                                                    String str102 = c131986Jb62.A0K;
                                                    String str112 = c131986Jb62.A0C;
                                                    A04 = c131986Jb62.A0D;
                                                    C139526g2 c139526g22 = new C139526g2(c139376fn.A0A, c131986Jb62.A07, str102, str112, A04, c139376fn.A0S, c139376fn.A0R, c6nl == null ? c6nl.A0I : null, atomicBoolean2, c131986Jb62.A0R, z5, c139376fn.A0K);
                                                    String str122 = c139376fn.A0G;
                                                    if (enumC132956Mw == enumC132956Mw) {
                                                    }
                                                    HashMap map72 = new HashMap();
                                                    c115755cT = r1.A0F;
                                                    if (c115755cT == null) {
                                                    }
                                                    C131986Jb c131986Jb72 = c139376fn.A0D;
                                                    A04 = r1.A04(interfaceC56114RwE, vpsEventCallback2, interfaceC165187nV, enumC132956Mw, c139526g22, interfaceC165427nw, null, str122, abstractC54000QlN == null ? abstractC54000QlN.A03.A0W : null, null, map72, atomicBoolean2, new AtomicBoolean(false), -1, i62, iA01, iA012, 0L, true, z9, c131986Jb72.A0T, c131986Jb72.A0U, z, z2, z3, false);
                                                    c6oe = new C6OE(c139376fn.A0D.A0K);
                                                    i3 = c139376fn.A02;
                                                    if (i3 <= 0) {
                                                        if (heroPlayerSetting.enableHttpPriorityForPrefetch) {
                                                        }
                                                        c6of = enumC139616gB.mHttpPriority;
                                                        if (c6of == null) {
                                                        }
                                                        Map mapEmptyMap3 = Collections.emptyMap();
                                                        c131986Jb = c139376fn.A0D;
                                                        if (c131986Jb != null) {
                                                            Uri uri42 = Uri.EMPTY;
                                                            j = 0;
                                                            j3 = c139376fn.A07;
                                                            if (j3 <= 0) {
                                                            }
                                                            int i72 = c139376fn.A02;
                                                            long j72 = i72 > 0 ? i72 : -1;
                                                            String str132 = c139376fn.A0H;
                                                            int i82 = c139376fn.A01;
                                                            C6OD c6od3 = new C6OD(c6of, c6oe, str132, null, null, null, "", "", null, null, 0, 0, 0, enumC132956Mw.value, 1, -1, -1, -1, -1, i82, -1L, -1L, -1L, -1L, -1L, -1L, false, false, false, false, false, false);
                                                            if (str7 != null) {
                                                            }
                                                            AbstractC116205dI.A04(uri42, "The uri must be set.");
                                                            C6OB c6ob2 = new C6OB(uri42, c6od3, str14, mapEmptyMap3, null, 1, 0, 0L, j3, j72);
                                                            if (heroPlayerSetting.enableCDNDebugHeaders) {
                                                            }
                                                            if (j4 > 0) {
                                                            }
                                                            str = heroPlayerSetting.bandwidthEstimationSetting.tasosBweReqHeadersToSend;
                                                            if (str.length() > 0) {
                                                            }
                                                            it = heroPlayerSetting.bandwidthEstimationSetting.tasosMiscHeadersMap.entrySet().iterator();
                                                            while (it.hasNext()) {
                                                            }
                                                            map4 = r1.A0I;
                                                            if (AbstractC115965cq.A01(map4)) {
                                                                synchronized (map5) {
                                                                }
                                                            }
                                                            jCf9 = A04.Cf9(c6ob2);
                                                            if (jCf9 > 0) {
                                                            }
                                                            i4 = c139376fn.A02;
                                                            if (i4 < j6) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    C02M.A00(i);
                                } catch (Throwable th7) {
                                    C02M.A00(286894321);
                                    throw th7;
                                }
                            } else {
                                jA00 = C116265dO.A00(r1, c139376fn, abstractC54000QlN);
                            }
                        }
                        if (heroPlayerSetting.gen.enable_warmup_time_tracker && str5.length() != 0) {
                            AbstractC139466fw.A00(EnumC139456fv.A02, str5);
                        }
                        C02M.A00(-360891217);
                    }
                } catch (Throwable th8) {
                    C02M.A00(-1085762300);
                    throw th8;
                }
            } catch (Exception e9) {
                AbstractC93734aB.A1X("prefetch sync failed with exception", "VodUriPrefetchTask", e9, C18N.A1Z());
                if (this.A0E && (vpsEventCallback = this.A02) != null && (p5sA00 = A00("FAIL")) != null) {
                    vpsEventCallback.ADL(p5sA00);
                }
                if (super.A00 || this.A0D) {
                    throw e9;
                }
            }
            if (this.A0E || vpsEventCallback2 == null) {
            }
            vpsEventCallback2.ADL(new P5P(c139376fn));
            return;
        }
        jA00 = 0;
        C139726gN c139726gN22 = C139726gN.A01;
        C131986Jb c131986Jb822 = c139376fn.A0D;
        C24750yX.A0B(c131986Jb822);
        c139726gN22.A01(c131986Jb822, jA00);
        if (this.A0E) {
        }
    }

    @Override // p000X.C51122OkS, p000X.InterfaceC55991Rts
    public void BwM() {
        VpsEventCallback vpsEventCallback;
        P5S p5sA00;
        super.BwM();
        if (!this.A0E || (vpsEventCallback = this.A02) == null || super.A03 == null || (p5sA00 = A00("SUCCESS")) == null) {
            return;
        }
        vpsEventCallback.ADL(p5sA00);
    }

    @Override // p000X.C51122OkS, p000X.InterfaceC55991Rts
    public void C4G() {
        VpsEventCallback vpsEventCallback;
        P5S p5sA00;
        if (!this.A0E || (vpsEventCallback = this.A02) == null || super.A03 == null || (p5sA00 = A00("FAIL")) == null) {
            return;
        }
        vpsEventCallback.ADL(p5sA00);
    }

    @Override // p000X.C51122OkS, p000X.InterfaceC55991Rts
    public void CPB(String str) {
        A01(str);
    }
}
