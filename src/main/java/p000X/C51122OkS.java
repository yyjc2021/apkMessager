package p000X;

import android.net.Uri;
import android.util.ArrayMap;
import android.util.Log;
import androidx.media3.common.util.Util;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.OkS */
/* loaded from: classes10.dex */
public class C51122OkS implements InterfaceC55991Rts {
    public boolean A00;
    public EnumC139476fx A01;
    public boolean A02 = true;
    public final C139376fn A03;
    public final C9HY A04;
    public final String A05;
    public final QL1 A06;
    public final String A07;
    public final boolean A08;

    public C51122OkS(EnumC139476fx enumC139476fx, C139376fn c139376fn, QL1 ql1, C9HY c9hy, String str, String str2, boolean z) {
        this.A03 = c139376fn;
        this.A07 = str;
        this.A05 = str2;
        this.A08 = z;
        this.A01 = enumC139476fx;
        this.A06 = ql1;
        this.A04 = c9hy;
    }

    @Override // p000X.InterfaceC55991Rts
    public void AC9() {
    }

    @Override // p000X.InterfaceC55991Rts
    public void ADu(String str) {
    }

    @Override // p000X.InterfaceC55991Rts
    public void APC() {
        throw AnonymousClass001.A0q("VodPrefetchTask is a base class. Please use more specific prefetch task");
    }

    @Override // p000X.InterfaceC55991Rts
    public EnumC139476fx B7Y() {
        return this.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0097 A[Catch: all -> 0x031e, TRY_ENTER, TryCatch #0 {all -> 0x031e, blocks: (B:200:0x0010, B:202:0x0018, B:204:0x001c, B:206:0x0024, B:208:0x002e, B:222:0x0055, B:224:0x0059, B:226:0x0061, B:228:0x006b, B:229:0x006d, B:231:0x0071, B:233:0x0079, B:235:0x0083, B:245:0x0097, B:247:0x00a2, B:248:0x00ab, B:250:0x00b2, B:252:0x00ba, B:254:0x00be, B:256:0x00ca, B:258:0x00d2, B:272:0x0111, B:274:0x0119, B:276:0x011f, B:277:0x0121, B:278:0x0127, B:280:0x012b, B:282:0x0133, B:313:0x0198, B:315:0x019f, B:320:0x01b2, B:322:0x01c7, B:323:0x01cf, B:339:0x0206, B:341:0x021a, B:343:0x0239, B:346:0x023f, B:348:0x0247, B:349:0x0249, B:351:0x024d, B:354:0x0258, B:355:0x0271, B:358:0x0279, B:360:0x027f, B:365:0x028d, B:367:0x0299, B:369:0x02bf, B:371:0x02e8, B:372:0x02f8, B:352:0x0253, B:345:0x023d, B:375:0x0319, B:376:0x031d, B:324:0x01d4, B:319:0x01aa, B:325:0x01dc, B:327:0x01e5, B:329:0x01ea, B:331:0x01ee, B:333:0x01f2, B:336:0x01fa, B:337:0x0202, B:285:0x0138, B:287:0x014a, B:289:0x014e, B:291:0x0154, B:293:0x015c, B:299:0x016d, B:294:0x015f, B:296:0x0165, B:298:0x016b, B:300:0x016f, B:302:0x0173, B:304:0x0177, B:306:0x017f, B:308:0x0183, B:311:0x018a, B:271:0x010b, B:264:0x00e9, B:265:0x00f2, B:267:0x00f6, B:269:0x0103, B:270:0x0106, B:262:0x00d9, B:209:0x0031, B:211:0x0035, B:213:0x003d, B:215:0x0047), top: B:380:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x012b A[Catch: all -> 0x031e, TryCatch #0 {all -> 0x031e, blocks: (B:200:0x0010, B:202:0x0018, B:204:0x001c, B:206:0x0024, B:208:0x002e, B:222:0x0055, B:224:0x0059, B:226:0x0061, B:228:0x006b, B:229:0x006d, B:231:0x0071, B:233:0x0079, B:235:0x0083, B:245:0x0097, B:247:0x00a2, B:248:0x00ab, B:250:0x00b2, B:252:0x00ba, B:254:0x00be, B:256:0x00ca, B:258:0x00d2, B:272:0x0111, B:274:0x0119, B:276:0x011f, B:277:0x0121, B:278:0x0127, B:280:0x012b, B:282:0x0133, B:313:0x0198, B:315:0x019f, B:320:0x01b2, B:322:0x01c7, B:323:0x01cf, B:339:0x0206, B:341:0x021a, B:343:0x0239, B:346:0x023f, B:348:0x0247, B:349:0x0249, B:351:0x024d, B:354:0x0258, B:355:0x0271, B:358:0x0279, B:360:0x027f, B:365:0x028d, B:367:0x0299, B:369:0x02bf, B:371:0x02e8, B:372:0x02f8, B:352:0x0253, B:345:0x023d, B:375:0x0319, B:376:0x031d, B:324:0x01d4, B:319:0x01aa, B:325:0x01dc, B:327:0x01e5, B:329:0x01ea, B:331:0x01ee, B:333:0x01f2, B:336:0x01fa, B:337:0x0202, B:285:0x0138, B:287:0x014a, B:289:0x014e, B:291:0x0154, B:293:0x015c, B:299:0x016d, B:294:0x015f, B:296:0x0165, B:298:0x016b, B:300:0x016f, B:302:0x0173, B:304:0x0177, B:306:0x017f, B:308:0x0183, B:311:0x018a, B:271:0x010b, B:264:0x00e9, B:265:0x00f2, B:267:0x00f6, B:269:0x0103, B:270:0x0106, B:262:0x00d9, B:209:0x0031, B:211:0x0035, B:213:0x003d, B:215:0x0047), top: B:380:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0138 A[Catch: all -> 0x031e, TryCatch #0 {all -> 0x031e, blocks: (B:200:0x0010, B:202:0x0018, B:204:0x001c, B:206:0x0024, B:208:0x002e, B:222:0x0055, B:224:0x0059, B:226:0x0061, B:228:0x006b, B:229:0x006d, B:231:0x0071, B:233:0x0079, B:235:0x0083, B:245:0x0097, B:247:0x00a2, B:248:0x00ab, B:250:0x00b2, B:252:0x00ba, B:254:0x00be, B:256:0x00ca, B:258:0x00d2, B:272:0x0111, B:274:0x0119, B:276:0x011f, B:277:0x0121, B:278:0x0127, B:280:0x012b, B:282:0x0133, B:313:0x0198, B:315:0x019f, B:320:0x01b2, B:322:0x01c7, B:323:0x01cf, B:339:0x0206, B:341:0x021a, B:343:0x0239, B:346:0x023f, B:348:0x0247, B:349:0x0249, B:351:0x024d, B:354:0x0258, B:355:0x0271, B:358:0x0279, B:360:0x027f, B:365:0x028d, B:367:0x0299, B:369:0x02bf, B:371:0x02e8, B:372:0x02f8, B:352:0x0253, B:345:0x023d, B:375:0x0319, B:376:0x031d, B:324:0x01d4, B:319:0x01aa, B:325:0x01dc, B:327:0x01e5, B:329:0x01ea, B:331:0x01ee, B:333:0x01f2, B:336:0x01fa, B:337:0x0202, B:285:0x0138, B:287:0x014a, B:289:0x014e, B:291:0x0154, B:293:0x015c, B:299:0x016d, B:294:0x015f, B:296:0x0165, B:298:0x016b, B:300:0x016f, B:302:0x0173, B:304:0x0177, B:306:0x017f, B:308:0x0183, B:311:0x018a, B:271:0x010b, B:264:0x00e9, B:265:0x00f2, B:267:0x00f6, B:269:0x0103, B:270:0x0106, B:262:0x00d9, B:209:0x0031, B:211:0x0035, B:213:0x003d, B:215:0x0047), top: B:380:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x015f A[Catch: all -> 0x031e, TryCatch #0 {all -> 0x031e, blocks: (B:200:0x0010, B:202:0x0018, B:204:0x001c, B:206:0x0024, B:208:0x002e, B:222:0x0055, B:224:0x0059, B:226:0x0061, B:228:0x006b, B:229:0x006d, B:231:0x0071, B:233:0x0079, B:235:0x0083, B:245:0x0097, B:247:0x00a2, B:248:0x00ab, B:250:0x00b2, B:252:0x00ba, B:254:0x00be, B:256:0x00ca, B:258:0x00d2, B:272:0x0111, B:274:0x0119, B:276:0x011f, B:277:0x0121, B:278:0x0127, B:280:0x012b, B:282:0x0133, B:313:0x0198, B:315:0x019f, B:320:0x01b2, B:322:0x01c7, B:323:0x01cf, B:339:0x0206, B:341:0x021a, B:343:0x0239, B:346:0x023f, B:348:0x0247, B:349:0x0249, B:351:0x024d, B:354:0x0258, B:355:0x0271, B:358:0x0279, B:360:0x027f, B:365:0x028d, B:367:0x0299, B:369:0x02bf, B:371:0x02e8, B:372:0x02f8, B:352:0x0253, B:345:0x023d, B:375:0x0319, B:376:0x031d, B:324:0x01d4, B:319:0x01aa, B:325:0x01dc, B:327:0x01e5, B:329:0x01ea, B:331:0x01ee, B:333:0x01f2, B:336:0x01fa, B:337:0x0202, B:285:0x0138, B:287:0x014a, B:289:0x014e, B:291:0x0154, B:293:0x015c, B:299:0x016d, B:294:0x015f, B:296:0x0165, B:298:0x016b, B:300:0x016f, B:302:0x0173, B:304:0x0177, B:306:0x017f, B:308:0x0183, B:311:0x018a, B:271:0x010b, B:264:0x00e9, B:265:0x00f2, B:267:0x00f6, B:269:0x0103, B:270:0x0106, B:262:0x00d9, B:209:0x0031, B:211:0x0035, B:213:0x003d, B:215:0x0047), top: B:380:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x01aa A[Catch: all -> 0x031e, TryCatch #0 {all -> 0x031e, blocks: (B:200:0x0010, B:202:0x0018, B:204:0x001c, B:206:0x0024, B:208:0x002e, B:222:0x0055, B:224:0x0059, B:226:0x0061, B:228:0x006b, B:229:0x006d, B:231:0x0071, B:233:0x0079, B:235:0x0083, B:245:0x0097, B:247:0x00a2, B:248:0x00ab, B:250:0x00b2, B:252:0x00ba, B:254:0x00be, B:256:0x00ca, B:258:0x00d2, B:272:0x0111, B:274:0x0119, B:276:0x011f, B:277:0x0121, B:278:0x0127, B:280:0x012b, B:282:0x0133, B:313:0x0198, B:315:0x019f, B:320:0x01b2, B:322:0x01c7, B:323:0x01cf, B:339:0x0206, B:341:0x021a, B:343:0x0239, B:346:0x023f, B:348:0x0247, B:349:0x0249, B:351:0x024d, B:354:0x0258, B:355:0x0271, B:358:0x0279, B:360:0x027f, B:365:0x028d, B:367:0x0299, B:369:0x02bf, B:371:0x02e8, B:372:0x02f8, B:352:0x0253, B:345:0x023d, B:375:0x0319, B:376:0x031d, B:324:0x01d4, B:319:0x01aa, B:325:0x01dc, B:327:0x01e5, B:329:0x01ea, B:331:0x01ee, B:333:0x01f2, B:336:0x01fa, B:337:0x0202, B:285:0x0138, B:287:0x014a, B:289:0x014e, B:291:0x0154, B:293:0x015c, B:299:0x016d, B:294:0x015f, B:296:0x0165, B:298:0x016b, B:300:0x016f, B:302:0x0173, B:304:0x0177, B:306:0x017f, B:308:0x0183, B:311:0x018a, B:271:0x010b, B:264:0x00e9, B:265:0x00f2, B:267:0x00f6, B:269:0x0103, B:270:0x0106, B:262:0x00d9, B:209:0x0031, B:211:0x0035, B:213:0x003d, B:215:0x0047), top: B:380:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x01dc A[Catch: all -> 0x031e, TryCatch #0 {all -> 0x031e, blocks: (B:200:0x0010, B:202:0x0018, B:204:0x001c, B:206:0x0024, B:208:0x002e, B:222:0x0055, B:224:0x0059, B:226:0x0061, B:228:0x006b, B:229:0x006d, B:231:0x0071, B:233:0x0079, B:235:0x0083, B:245:0x0097, B:247:0x00a2, B:248:0x00ab, B:250:0x00b2, B:252:0x00ba, B:254:0x00be, B:256:0x00ca, B:258:0x00d2, B:272:0x0111, B:274:0x0119, B:276:0x011f, B:277:0x0121, B:278:0x0127, B:280:0x012b, B:282:0x0133, B:313:0x0198, B:315:0x019f, B:320:0x01b2, B:322:0x01c7, B:323:0x01cf, B:339:0x0206, B:341:0x021a, B:343:0x0239, B:346:0x023f, B:348:0x0247, B:349:0x0249, B:351:0x024d, B:354:0x0258, B:355:0x0271, B:358:0x0279, B:360:0x027f, B:365:0x028d, B:367:0x0299, B:369:0x02bf, B:371:0x02e8, B:372:0x02f8, B:352:0x0253, B:345:0x023d, B:375:0x0319, B:376:0x031d, B:324:0x01d4, B:319:0x01aa, B:325:0x01dc, B:327:0x01e5, B:329:0x01ea, B:331:0x01ee, B:333:0x01f2, B:336:0x01fa, B:337:0x0202, B:285:0x0138, B:287:0x014a, B:289:0x014e, B:291:0x0154, B:293:0x015c, B:299:0x016d, B:294:0x015f, B:296:0x0165, B:298:0x016b, B:300:0x016f, B:302:0x0173, B:304:0x0177, B:306:0x017f, B:308:0x0183, B:311:0x018a, B:271:0x010b, B:264:0x00e9, B:265:0x00f2, B:267:0x00f6, B:269:0x0103, B:270:0x0106, B:262:0x00d9, B:209:0x0031, B:211:0x0035, B:213:0x003d, B:215:0x0047), top: B:380:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0206 A[Catch: all -> 0x031e, TryCatch #0 {all -> 0x031e, blocks: (B:200:0x0010, B:202:0x0018, B:204:0x001c, B:206:0x0024, B:208:0x002e, B:222:0x0055, B:224:0x0059, B:226:0x0061, B:228:0x006b, B:229:0x006d, B:231:0x0071, B:233:0x0079, B:235:0x0083, B:245:0x0097, B:247:0x00a2, B:248:0x00ab, B:250:0x00b2, B:252:0x00ba, B:254:0x00be, B:256:0x00ca, B:258:0x00d2, B:272:0x0111, B:274:0x0119, B:276:0x011f, B:277:0x0121, B:278:0x0127, B:280:0x012b, B:282:0x0133, B:313:0x0198, B:315:0x019f, B:320:0x01b2, B:322:0x01c7, B:323:0x01cf, B:339:0x0206, B:341:0x021a, B:343:0x0239, B:346:0x023f, B:348:0x0247, B:349:0x0249, B:351:0x024d, B:354:0x0258, B:355:0x0271, B:358:0x0279, B:360:0x027f, B:365:0x028d, B:367:0x0299, B:369:0x02bf, B:371:0x02e8, B:372:0x02f8, B:352:0x0253, B:345:0x023d, B:375:0x0319, B:376:0x031d, B:324:0x01d4, B:319:0x01aa, B:325:0x01dc, B:327:0x01e5, B:329:0x01ea, B:331:0x01ee, B:333:0x01f2, B:336:0x01fa, B:337:0x0202, B:285:0x0138, B:287:0x014a, B:289:0x014e, B:291:0x0154, B:293:0x015c, B:299:0x016d, B:294:0x015f, B:296:0x0165, B:298:0x016b, B:300:0x016f, B:302:0x0173, B:304:0x0177, B:306:0x017f, B:308:0x0183, B:311:0x018a, B:271:0x010b, B:264:0x00e9, B:265:0x00f2, B:267:0x00f6, B:269:0x0103, B:270:0x0106, B:262:0x00d9, B:209:0x0031, B:211:0x0035, B:213:0x003d, B:215:0x0047), top: B:380:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x02f8 A[Catch: all -> 0x031e, TryCatch #0 {all -> 0x031e, blocks: (B:200:0x0010, B:202:0x0018, B:204:0x001c, B:206:0x0024, B:208:0x002e, B:222:0x0055, B:224:0x0059, B:226:0x0061, B:228:0x006b, B:229:0x006d, B:231:0x0071, B:233:0x0079, B:235:0x0083, B:245:0x0097, B:247:0x00a2, B:248:0x00ab, B:250:0x00b2, B:252:0x00ba, B:254:0x00be, B:256:0x00ca, B:258:0x00d2, B:272:0x0111, B:274:0x0119, B:276:0x011f, B:277:0x0121, B:278:0x0127, B:280:0x012b, B:282:0x0133, B:313:0x0198, B:315:0x019f, B:320:0x01b2, B:322:0x01c7, B:323:0x01cf, B:339:0x0206, B:341:0x021a, B:343:0x0239, B:346:0x023f, B:348:0x0247, B:349:0x0249, B:351:0x024d, B:354:0x0258, B:355:0x0271, B:358:0x0279, B:360:0x027f, B:365:0x028d, B:367:0x0299, B:369:0x02bf, B:371:0x02e8, B:372:0x02f8, B:352:0x0253, B:345:0x023d, B:375:0x0319, B:376:0x031d, B:324:0x01d4, B:319:0x01aa, B:325:0x01dc, B:327:0x01e5, B:329:0x01ea, B:331:0x01ee, B:333:0x01f2, B:336:0x01fa, B:337:0x0202, B:285:0x0138, B:287:0x014a, B:289:0x014e, B:291:0x0154, B:293:0x015c, B:299:0x016d, B:294:0x015f, B:296:0x0165, B:298:0x016b, B:300:0x016f, B:302:0x0173, B:304:0x0177, B:306:0x017f, B:308:0x0183, B:311:0x018a, B:271:0x010b, B:264:0x00e9, B:265:0x00f2, B:267:0x00f6, B:269:0x0103, B:270:0x0106, B:262:0x00d9, B:209:0x0031, B:211:0x0035, B:213:0x003d, B:215:0x0047), top: B:380:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0314  */
    @Override // p000X.InterfaceC55991Rts
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BwM() {
        C51460Oth c51460Oth;
        C54307R0b c54307R0b;
        boolean z;
        int i;
        C54307R0b c54307R0b2;
        AtomicReference atomicReference;
        C54307R0b c54307R0b3;
        int iA07;
        long[] jArr;
        long j;
        int i2;
        IFJ ifj;
        C115755cT c115755cT;
        C115825ca c115825ca;
        long j2;
        int i3;
        C115825ca c115825ca2;
        int i4;
        Integer num;
        EnumC139366fm enumC139366fm;
        String str;
        C7YP c7yp;
        int[] iArr;
        int i5;
        C51460Oth c51460Oth2;
        C51460Oth c51460Oth3;
        C51460Oth c51460Oth4;
        QL1 ql1 = this.A06;
        if (ql1 != null) {
            boolean z2 = this.A02;
            C0T6.A01("UnifiedPrefetchManager.prefetchCallback", -1003110354);
            try {
                int i6 = ql1.A01;
                if (i6 == 2) {
                    AtomicReference atomicReference2 = ql1.A0B;
                    if (atomicReference2 != null && (c51460Oth4 = (C51460Oth) atomicReference2.get()) != null) {
                        InterfaceC164077lX interfaceC164077lX = ((R0T) c51460Oth4.A02).A04;
                        if (interfaceC164077lX instanceof C54307R0b) {
                            c54307R0b = (C54307R0b) interfaceC164077lX;
                            z = c54307R0b == null;
                        }
                    }
                } else {
                    AtomicReference atomicReference3 = ql1.A0A;
                    if (atomicReference3 != null && (c51460Oth = (C51460Oth) atomicReference3.get()) != null) {
                        InterfaceC164077lX interfaceC164077lX2 = ((R0T) c51460Oth.A02).A04;
                        if (interfaceC164077lX2 instanceof C54307R0b) {
                            c54307R0b = (C54307R0b) interfaceC164077lX2;
                            if (c54307R0b == null) {
                            }
                        }
                    }
                }
                if (z2 && z) {
                    AtomicReference atomicReference4 = ql1.A0A;
                    if (atomicReference4 == null || (c51460Oth3 = (C51460Oth) atomicReference4.get()) == null) {
                        c54307R0b2 = null;
                        atomicReference = ql1.A0B;
                        if (atomicReference != null || (c51460Oth2 = (C51460Oth) atomicReference.get()) == null) {
                            c54307R0b3 = null;
                            if (i6 == 2) {
                                c54307R0b2 = c54307R0b3;
                            }
                            if (c54307R0b2 == null) {
                                i = -732094312;
                            } else {
                                C139376fn c139376fn = ql1.A06;
                                long j3 = c139376fn.A08;
                                if (j3 == -1) {
                                    jArr = c54307R0b2.A03;
                                    j = ql1.A00;
                                    iA07 = Util.A07(jArr, j, true);
                                } else {
                                    iA07 = Util.A07(c54307R0b2.A04, j3 * 1000, true);
                                    jArr = c54307R0b2.A03;
                                    j = jArr[iA07];
                                }
                                long j4 = c139376fn.A06;
                                if (j4 != -1) {
                                    long j5 = j4 * 1000;
                                    long[] jArr2 = c54307R0b2.A04;
                                    long j6 = jArr2[iA07];
                                    int i7 = iA07;
                                    while (i7 < c54307R0b2.A00 && (jArr2[i7] + c54307R0b2.A02[i7]) - j6 < j5) {
                                        i7++;
                                    }
                                    i2 = (i7 + 1) - iA07;
                                } else if (c139376fn.A04 == EnumC132956Mw.DASH_AUDIO.value) {
                                    AbstractC54000QlN abstractC54000QlN = ql1.A09;
                                    boolean z3 = abstractC54000QlN != null && "mp4a.40.42".equals(abstractC54000QlN.A03.A0W);
                                    HeroPlayerSetting heroPlayerSetting = ql1.A07.A0C;
                                    i2 = heroPlayerSetting.numSegmentsToSecondPhasePrefetchAudio;
                                    if (z3 && (i5 = heroPlayerSetting.numSegmentsToSecondPhasePrefetchXHEAACAudio) > 0) {
                                        i2 = i5;
                                    }
                                } else {
                                    i2 = ql1.A07.A0C.numSegmentsToSecondPhasePrefetch;
                                }
                                C116475dj c116475dj = ql1.A07;
                                C9HY c9hy = ql1.A08;
                                boolean z4 = false;
                                if (c9hy != null) {
                                    IFJ ifj2 = c9hy.A02;
                                    if (ifj2.A01) {
                                        i3 = ifj2.A00;
                                    } else {
                                        long jA01 = C115075bE.A04.A00().A01();
                                        HeroPlayerSetting heroPlayerSetting2 = c116475dj.A0C;
                                        if (!heroPlayerSetting2.gen.f381xfb630d67 || ((c115825ca2 = c116475dj.A07) != null && c115825ca2.A02())) {
                                            C115445br c115445br = heroPlayerSetting2.gen;
                                            if (!c115445br.f382xde54337d || jA01 < c115445br.partial_prefetch_bandwith_threshold_followup_prefetch) {
                                                if (c115445br.enable_partial_segment_prefetch_for_followup_prefetch || ((c115755cT = c116475dj.A0B) != null && C115755cT.A01(c115755cT, 18) == 1 && ((c115825ca = c116475dj.A07) == null || !c115825ca.A02()))) {
                                                    z4 = true;
                                                }
                                                ifj = new IFJ((int) heroPlayerSetting2.gen.partial_segment_prefetch_duration_for_followup_prefetch_ms, z4, 3);
                                                if (ifj.A01) {
                                                    int i8 = ql1.A00;
                                                    long j7 = i8;
                                                    long j8 = jArr[iA07];
                                                    i4 = j7 > j8 ? 0 - ((int) (j7 - j8)) : 0;
                                                    for (int i9 = iA07; i9 < c54307R0b2.A00 && i9 - iA07 < i2 && (!c116475dj.A0C.enforceSizeLimitOnSecondPhasePrefetch || i4 < i8); i9++) {
                                                        i4 += c54307R0b2.A01[i9];
                                                    }
                                                    num = C0RG.A04;
                                                } else {
                                                    int i10 = ql1.A00;
                                                    AbstractC54000QlN abstractC54000QlN2 = ql1.A09;
                                                    int i11 = ifj.A00;
                                                    if (abstractC54000QlN2 == null || (iArr = c54307R0b2.A01) == null || jArr == null) {
                                                        c7yp = new C7YP(C0RG.A00, 0);
                                                        i4 = c7yp.A00;
                                                        num = c7yp.A01;
                                                    } else {
                                                        int i12 = (int) jArr[0];
                                                        for (int i13 : iArr) {
                                                            i12 += i13;
                                                        }
                                                        if (i12 != 0 && i10 < i12) {
                                                            int i14 = (int) (((abstractC54000QlN2.A03.A05 / 8.0d) * i11) / 1000.0d);
                                                            c7yp = i10 + i14 > i12 ? new C7YP(C0RG.A0C, i12 - i10) : new C7YP(C0RG.A0C, i14);
                                                        }
                                                        i4 = c7yp.A00;
                                                        num = c7yp.A01;
                                                    }
                                                }
                                                if (i4 <= 0) {
                                                    InterfaceC56114RwE interfaceC56114RwE = ql1.A03;
                                                    InterfaceC165187nV interfaceC165187nV = ql1.A05;
                                                    VpsEventCallback vpsEventCallback = ql1.A04;
                                                    String str2 = c139376fn.A0D.A0K;
                                                    int i15 = c139376fn.A04;
                                                    AbstractC54000QlN abstractC54000QlN3 = ql1.A09;
                                                    if (abstractC54000QlN3 == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    boolean z5 = ql1.A0E;
                                                    boolean z6 = ql1.A0C;
                                                    boolean z7 = ql1.A0D;
                                                    long j9 = ql1.A02;
                                                    C139376fn c139376fn2 = new C139376fn(c139376fn);
                                                    c139376fn2.A0K = true;
                                                    c139376fn2.A07 = j;
                                                    c139376fn2.A02 = i4;
                                                    c139376fn2.A0E = num;
                                                    if (c9hy == null || (enumC139366fm = c9hy.A03) == null) {
                                                        enumC139366fm = EnumC139366fm.Back;
                                                    }
                                                    c139376fn2.A0C = enumC139366fm;
                                                    HeroPlayerSetting heroPlayerSetting3 = c116475dj.A0C;
                                                    EnumC139476fx enumC139476fx = heroPlayerSetting3.useLowPriorityForSecondPhasePrefetch ? EnumC139476fx.LOW : EnumC139476fx.HIGH;
                                                    if (heroPlayerSetting3.isVideoPrefetchQplPipelineEnabled) {
                                                        C7AZ c7az = c116475dj.A0A;
                                                        c7az.DBg(c139376fn2, heroPlayerSetting3);
                                                        if (c9hy != null) {
                                                            ArrayMap arrayMap = new ArrayMap();
                                                            arrayMap.put("PRODUCT_KEY", c9hy.A07);
                                                            c7az.A8Y(arrayMap, c139376fn2.A0D.A0K, String.valueOf(c139376fn2.A0K));
                                                        }
                                                    }
                                                    if (heroPlayerSetting3.gen.enable_warmup_time_tracker) {
                                                        if (str2 != null) {
                                                            if (str2.length() != 0) {
                                                                AbstractC139466fw.A00(EnumC139456fv.A03, str2);
                                                            }
                                                            str = str2;
                                                        }
                                                        str = "";
                                                    } else {
                                                        if (str2 == null) {
                                                            str = "";
                                                        }
                                                        str = str2;
                                                    }
                                                    C139486fy c139486fyA04 = C116475dj.A04(interfaceC56114RwE, enumC139476fx, vpsEventCallback, interfaceC165187nV, c139376fn2, null, c116475dj, c9hy, C116475dj.A05(vpsEventCallback, c139376fn, c116475dj), abstractC54000QlN3, str, abstractC54000QlN3.A03.A0Y, null, j9, AnonymousClass001.A1P(i15, 2), z5, z6, z7, false);
                                                    if (heroPlayerSetting3.gen.skip_followup_prefetch_if_already_cached) {
                                                        if (c116475dj.A06.A09(c139376fn2.A0D.A06, abstractC54000QlN3.A05(), str2, j, i4, heroPlayerSetting3.abrSetting.hashUrlForUnique, c139376fn2.A0V, heroPlayerSetting3.useIsCachedSkipInit, false)) {
                                                            AbstractC103564sq.A02(AbstractC93724aA.A00(279), "Follow up prefetch already cached for video: %s", str2);
                                                        } else {
                                                            AbstractC103564sq.A02(AbstractC93724aA.A00(279), "Follow up prefetch for video: %s", str2);
                                                            EnumC139366fm enumC139366fm2 = c139376fn2.A0C;
                                                            C24750yX.A0B(enumC139366fm2);
                                                            C116475dj.A0A(enumC139366fm2, c116475dj, c139486fyA04);
                                                        }
                                                        i = 260316521;
                                                    }
                                                }
                                            } else {
                                                j2 = c115445br.partial_segment_prefetch_duration_for_followup_prefetch_ms;
                                                i3 = (int) j2;
                                            }
                                        } else {
                                            C115445br c115445br2 = heroPlayerSetting2.gen;
                                            if (jA01 >= c115445br2.partial_prefetch_bandwith_threshold_followup_prefetch) {
                                                j2 = c115445br2.partial_segment_prefetch_duration_for_followup_prefetch_ms;
                                            }
                                            i3 = (int) j2;
                                        }
                                    }
                                    ifj = new IFJ(i3, true, 3);
                                    if (ifj.A01) {
                                    }
                                    if (i4 <= 0) {
                                    }
                                }
                            }
                        } else {
                            InterfaceC164077lX interfaceC164077lX3 = ((R0T) c51460Oth2.A02).A04;
                            if (interfaceC164077lX3 instanceof C54307R0b) {
                                c54307R0b3 = (C54307R0b) interfaceC164077lX3;
                            }
                            if (i6 == 2) {
                            }
                            if (c54307R0b2 == null) {
                            }
                        }
                    } else {
                        InterfaceC164077lX interfaceC164077lX4 = ((R0T) c51460Oth3.A02).A04;
                        if (interfaceC164077lX4 instanceof C54307R0b) {
                            c54307R0b2 = (C54307R0b) interfaceC164077lX4;
                        }
                        atomicReference = ql1.A0B;
                        if (atomicReference != null) {
                            c54307R0b3 = null;
                            if (i6 == 2) {
                            }
                            if (c54307R0b2 == null) {
                            }
                        }
                    }
                } else {
                    i = -2071585363;
                }
                C0T6.A00(i);
            } catch (Throwable th) {
                C0T6.A00(914360978);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC55991Rts
    public void C4G() {
    }

    @Override // p000X.InterfaceC55991Rts
    public void CPB(String str) {
    }

    @Override // p000X.InterfaceC55991Rts
    public void Cyh() {
        this.A02 = false;
    }

    @Override // p000X.InterfaceC55991Rts
    public boolean equals(Object obj) {
        return (obj instanceof C51122OkS) && C24750yX.areEqual(toString(), obj.toString());
    }

    public int hashCode() {
        return toString().hashCode();
    }

    @Override // p000X.InterfaceC55991Rts
    public String toString() {
        StringBuilder sbA0n;
        Uri uri;
        long j;
        String strA0Z = this.A07;
        C139376fn c139376fn = this.A03;
        if (c139376fn != null && c139376fn.A0V) {
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, "_t");
        }
        if (this.A08) {
            if (c139376fn != null) {
                j = c139376fn.A07;
                if (j != 0) {
                    sbA0n = AnonymousClass001.A0n(strA0Z);
                    sbA0n.append('_');
                }
            }
            return strA0Z;
        }
        if (c139376fn == null) {
            Log.w("VodPrefetchTask", "Trying to lookup prefetch task with insufficient information");
            sbA0n = AnonymousClass001.A0n(strA0Z);
            sbA0n.append("_track_-1");
        } else {
            C131986Jb c131986Jb = c139376fn.A0D;
            if (c131986Jb == null || (uri = c131986Jb.A06) == null) {
                sbA0n = AnonymousClass001.A0n(strA0Z);
                sbA0n.append("_track_");
                sbA0n.append(c139376fn.A04);
            } else {
                if (c139376fn.A07 == 0) {
                    return String.valueOf(uri);
                }
                sbA0n = AbstractC44811L6q.A0o(uri);
                sbA0n.append('_');
                j = c139376fn.A07;
            }
        }
        return sbA0n.toString();
        sbA0n.append(j);
        return sbA0n.toString();
    }
}
