package p000X;

import android.net.NetworkInfo;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.messaging.business.inboxads.common.InboxAdsVideo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.base.Preconditions;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.LinkedHashSet;

/* loaded from: classes8.dex */
public final class K4T implements CallerContextable {
    public static final String __redex_internal_original_name = "InboxAdsPostClickVideoGrootPlaybackController";
    public FbUserSession A02;
    public InboxAdsVideo A03;
    public PlayerOrigin A04;
    public C6IC A05;
    public AnonymousClass899 A06;
    public int A01 = 0;
    public double A00 = 0.0d;
    public final C0M4 A07 = C271918d.A00(98690);
    public final LinkedHashSet A08 = AbstractC165607oQ.A1B();
    public final JS8 A09 = new JS8();

    public synchronized void A00(EnumC105054wK enumC105054wK) {
        C6IC c6ic = this.A05;
        if (c6ic != null && this.A06 != null && this.A04 != null && this.A03 != null) {
            if (this.A00 < 50.0d) {
                C39134Ih6.A00(EnumC39801Iv8.A03, c6ic);
            }
            Preconditions.checkNotNull(this.A03);
            Preconditions.checkNotNull(this.A06);
            Preconditions.checkNotNull(this.A04);
            if (this.A06.A0B(this.A04, this.A03.A0B)) {
                if (enumC105054wK == EnumC105054wK.A2g) {
                    C39134Ih6.A00(EnumC39801Iv8.A03, this.A05);
                }
                Preconditions.checkNotNull(this.A05);
                AbstractC36448HTg.A02(enumC105054wK, this.A05);
                Preconditions.checkNotNull(this.A03);
                Preconditions.checkNotNull(this.A06);
                Preconditions.checkNotNull(this.A04);
                this.A01 = this.A06.A02(this.A04, this.A03.A0B);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x00ef A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0196 A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x01ce A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0213 A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x02d1 A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x02e2 A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0319 A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x033d A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0378 A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x037e A[Catch: all -> 0x042c, TryCatch #7 {, blocks: (B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:439:0x0032, outer: #0, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x03d4 A[Catch: all -> 0x0430, TRY_LEAVE, TryCatch #0 {, blocks: (B:227:0x0002, B:229:0x0006, B:231:0x000a, B:233:0x000e, B:235:0x0012, B:237:0x0028, B:239:0x002c, B:419:0x03ad, B:421:0x03d4, B:426:0x042d, B:240:0x0032, B:242:0x004c, B:243:0x0055, B:244:0x0065, B:248:0x006d, B:249:0x006e, B:251:0x00b6, B:253:0x00bd, B:255:0x00d4, B:258:0x00e9, B:261:0x00f4, B:270:0x0117, B:283:0x0161, B:284:0x0166, B:286:0x0171, B:288:0x0175, B:290:0x017c, B:291:0x0181, B:276:0x011f, B:295:0x0196, B:297:0x01aa, B:299:0x01be, B:315:0x0213, B:302:0x01ce, B:304:0x01d6, B:306:0x01dc, B:308:0x01e8, B:311:0x0203, B:313:0x0207, B:316:0x021a, B:310:0x0201, B:309:0x01f1, B:293:0x018f, B:424:0x042b, B:260:0x00ef, B:278:0x0133, B:280:0x0156, B:321:0x0224, B:323:0x022e, B:325:0x0236, B:329:0x0241, B:332:0x024e, B:334:0x0254, B:342:0x0271, B:343:0x0276, B:345:0x0286, B:359:0x02c4, B:365:0x02cd, B:367:0x02d1, B:369:0x02d7, B:371:0x02e2, B:374:0x02f5, B:418:0x03a8, B:375:0x02f8, B:377:0x0319, B:379:0x0325, B:382:0x032f, B:384:0x0337, B:389:0x034c, B:392:0x0354, B:394:0x035a, B:395:0x035d, B:397:0x0363, B:399:0x036f, B:400:0x0372, B:401:0x0378, B:403:0x037e, B:385:0x033d, B:364:0x02ca), top: B:432:0x0002, inners: #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A01(EnumC105054wK enumC105054wK) {
        AnonymousClass899 anonymousClass899;
        NetworkInfo networkInfoA01;
        boolean z;
        boolean z2;
        String str;
        String str2;
        boolean zIsEmpty;
        String str3;
        boolean z3;
        EnumC57652i8 enumC57652i8A06;
        NetworkInfo networkInfo;
        if (this.A05 != null && (anonymousClass899 = this.A06) != null && this.A04 != null && this.A03 != null) {
            Preconditions.checkNotNull(anonymousClass899);
            Preconditions.checkNotNull(this.A04);
            if (!this.A06.A0B(this.A04, this.A03.A0B) && this.A02 != null) {
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                FbUserSession fbUserSession = this.A02;
                Preconditions.checkNotNull(this.A03);
                LinkedHashSet linkedHashSet = this.A08;
                linkedHashSet.clear();
                C0M4 c0m4 = this.A07;
                if (AbstractC879047q.A00(((C40808JTj) c0m4.get()).A00)) {
                    linkedHashSet.add(AbstractC44809L6o.A00(297));
                }
                C40808JTj c40808JTj = (C40808JTj) c0m4.get();
                InboxAdsVideo inboxAdsVideo = this.A03;
                C0M4 c0m42 = c40808JTj.A01;
                JL0 jl0 = (JL0) c0m42.get();
                synchronized (jl0) {
                    try {
                        if (!jl0.A00) {
                            jl0.A00 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c0m42.get();
                EnumC57652i8 enumC57652i8 = EnumC57652i8.A05;
                boolean zA07 = ((C51072OjZ) c40808JTj.A04.get()).A07(inboxAdsVideo.A0B);
                c0m42.get();
                double dAkJ = ((MobileConfigUnsafeContext) AbstractC93734aB.A0o(fbUserSession, 0)).AkJ(73184228384309368L);
                C36481HUy c36481HUy = (C36481HUy) c40808JTj.A05.get();
                HVR hvrA00 = c36481HUy.A00();
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (hvrA00 == HVR.A03) {
                    linkedHashSet.add("user_setting_off");
                }
                if (!zA07) {
                    C1BN.A09();
                    if (!((C79Y) C273418w.A0D(c36481HUy.A0I)).A08(C18M.A00(51))) {
                        if (C18P.A1P(C18N.A1X(C1CO.A08(), 36310632784856055L) ? 114732 : 114733)) {
                            linkedHashSet.add("zerorating_enabled");
                        }
                        synchronized (c36481HUy) {
                            try {
                                HVR hvr = c36481HUy.A04;
                                C24750yX.A0F(hvr);
                                if (hvr != HVR.A05) {
                                    z3 = false;
                                } else {
                                    if (((DeviceConditionHelper) C273418w.A0D(c36481HUy.A0A)).A02(false)) {
                                        if (c36481HUy.A05.A0Q()) {
                                        }
                                    }
                                    z3 = true;
                                }
                            } finally {
                            }
                        }
                        if (z3) {
                            linkedHashSet.add("user_network_metered");
                        }
                        if (!C18N.A1X(interfaceC90164IoA08, 36310546873713079L) && (networkInfo = c36481HUy.A02) != null && networkInfo.isRoaming()) {
                            linkedHashSet.add("roaming");
                        }
                        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                        NetworkInfo networkInfo2 = c36481HUy.A02;
                        if (networkInfo2 == null || !networkInfo2.isConnected()) {
                            AbstractC165617oR.A19(c36481HUy.A06, fbUserSessionA06, 0);
                            if (!C18N.A1X(C1CO.A08(), 36311624949894651L)) {
                                AbstractC165617oR.A19(c36481HUy.A06, fbUserSessionA06, 0);
                                if (C18N.A1X(C1CO.A03(), 72339803454114760L)) {
                                    C0M4 c0m43 = c36481HUy.A0C.A00;
                                    if (((FbDataConnectionManager) c0m43.get()).A03() < 0.0d) {
                                        C115585c8 c115585c8 = c36481HUy.A0J;
                                        String strA05 = c115585c8.A05();
                                        if (strA05 == null || strA05.length() == 0 || ((FbDataConnectionManager) C273418w.A0D(c36481HUy.A0C)).A0F) {
                                            enumC57652i8A06 = ((FbDataConnectionManager) C273418w.A0D(c36481HUy.A0C)).A06();
                                            C24750yX.A0F(enumC57652i8A06);
                                        } else {
                                            try {
                                                enumC57652i8A06 = EnumC57652i8.valueOf(c115585c8.A05());
                                            } catch (Exception unused) {
                                                enumC57652i8A06 = EnumC57652i8.A03;
                                            }
                                        }
                                        if (enumC57652i8A06 == EnumC57652i8.A07) {
                                            if (!((C115115bI) C273418w.A0D(c36481HUy.A0H)).A04) {
                                            }
                                        } else if (enumC57652i8A06.compareTo(enumC57652i8) < 0) {
                                            linkedHashSet.add("network_connectivity_low");
                                        }
                                    } else if (((FbDataConnectionManager) c0m43.get()).A03() > dAkJ) {
                                        linkedHashSet.add("network_connectivity_low");
                                    }
                                }
                            }
                        }
                    }
                }
                C115585c8 c115585c82 = c36481HUy.A0J;
                int iA01 = c115585c82.A01();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                int iAxI = (int) mobileConfigUnsafeContext.AxI(36592021850751289L);
                int iAxI2 = (int) mobileConfigUnsafeContext.AxI(36592021850816826L);
                int i = -1;
                if (iAxI > 0 && AbstractC116675e3.A0I.get() >= 3) {
                    i = iAxI;
                }
                if (iAxI2 > 0) {
                    Object obj = AbstractC116675e3.A0M.get();
                    EnumC116685e4 enumC116685e4 = EnumC116685e4.RED;
                    if ((obj == enumC116685e4 || AbstractC116675e3.A0L.get() == enumC116685e4 || AbstractC116675e3.A0J.get() == enumC116685e4) && i < iAxI2) {
                        i = iAxI2;
                    }
                }
                C0M4 c0m44 = c36481HUy.A07.A00;
                C99234kL c99234kL = (C99234kL) c0m44.get();
                if (i < iA01) {
                    i = iA01;
                }
                if (c99234kL.A04(i)) {
                    Integer numA02 = ((C99234kL) c0m44.get()).A02();
                    C24750yX.A0C(numA02);
                    int iIntValue = numA02.intValue();
                    if (iIntValue != 4 && iIntValue != 3 && iIntValue != 5 && iIntValue != 6) {
                        linkedHashSet.add("low_battery_level");
                    }
                }
                C41621Jkb c41621Jkb = (C41621Jkb) C273418w.A0D(c36481HUy.A0D);
                FbUserSession fbUserSessionA03 = C1BN.A03();
                if (c41621Jkb.A01) {
                    C41621Jkb.A00(c41621Jkb);
                } else {
                    synchronized (c41621Jkb) {
                        try {
                            if (!c41621Jkb.A02) {
                                C41621Jkb.A00(c41621Jkb);
                                try {
                                    AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(c41621Jkb.A03)), new C42664KGi(c41621Jkb, fbUserSessionA03, 4), "android.os.action.POWER_SAVE_MODE_CHANGED").Cm1();
                                } catch (SecurityException e) {
                                    C18960nH.A0H("VideoAutoPlayPowerSettings", "SecurityException thrown when registering Broadcast Receiver.", e);
                                    c41621Jkb.A01 = true;
                                    c41621Jkb.A02 = true;
                                    if (c41621Jkb.A00) {
                                        linkedHashSet.add("power_saving_enabled");
                                        if (c115585c82.A0M()) {
                                        }
                                    }
                                    linkedHashSet.isEmpty();
                                    C40808JTj c40808JTj2 = (C40808JTj) c0m4.get();
                                    InboxAdsVideo inboxAdsVideo2 = this.A03;
                                    C0M4 c0m45 = c40808JTj2.A03;
                                    networkInfoA01 = ((DeviceConditionHelper) c0m45.get()).A01();
                                    z = inboxAdsVideo2.A0D;
                                    z2 = inboxAdsVideo2.A0E;
                                    str = inboxAdsVideo2.A08;
                                    str2 = inboxAdsVideo2.A09;
                                    if (z2) {
                                        if (z) {
                                        }
                                        if (networkInfoA01 != null) {
                                            linkedHashSet.add(str);
                                        }
                                        if (TextUtils.isEmpty(str2)) {
                                            if (!TextUtils.isEmpty(str)) {
                                            }
                                            linkedHashSet.add("server_blocked");
                                            zIsEmpty = linkedHashSet.isEmpty();
                                            C40808JTj c40808JTj3 = (C40808JTj) c0m4.get();
                                            JS8 js8 = this.A09;
                                            String strA04 = C24750yX.A04(String.valueOf(((C36481HUy) c40808JTj3.A05.get()).A00()));
                                            js8.A02.addAll(linkedHashSetA1B);
                                            js8.A00 = strA04;
                                            js8.A01 = false;
                                            if (zIsEmpty) {
                                            }
                                        }
                                    }
                                } catch (UndeclaredThrowableException e2) {
                                    C18960nH.A0H("VideoAutoPlayPowerSettings", "UndeclaredThrowableException thrown when registering Broadcast Receiver.", e2);
                                    c41621Jkb.A01 = true;
                                    c41621Jkb.A02 = true;
                                    if (c41621Jkb.A00) {
                                    }
                                    linkedHashSet.isEmpty();
                                    C40808JTj c40808JTj22 = (C40808JTj) c0m4.get();
                                    InboxAdsVideo inboxAdsVideo22 = this.A03;
                                    C0M4 c0m452 = c40808JTj22.A03;
                                    networkInfoA01 = ((DeviceConditionHelper) c0m452.get()).A01();
                                    z = inboxAdsVideo22.A0D;
                                    z2 = inboxAdsVideo22.A0E;
                                    str = inboxAdsVideo22.A08;
                                    str2 = inboxAdsVideo22.A09;
                                    if (z2) {
                                    }
                                } catch (Exception e3) {
                                    C18960nH.A0H("VideoAutoPlayPowerSettings", "Generic Exception handler invoked when registering Broadcast Receiver.", e3);
                                    c41621Jkb.A01 = true;
                                    c41621Jkb.A02 = true;
                                    if (c41621Jkb.A00) {
                                    }
                                    linkedHashSet.isEmpty();
                                    C40808JTj c40808JTj222 = (C40808JTj) c0m4.get();
                                    InboxAdsVideo inboxAdsVideo222 = this.A03;
                                    C0M4 c0m4522 = c40808JTj222.A03;
                                    networkInfoA01 = ((DeviceConditionHelper) c0m4522.get()).A01();
                                    z = inboxAdsVideo222.A0D;
                                    z2 = inboxAdsVideo222.A0E;
                                    str = inboxAdsVideo222.A08;
                                    str2 = inboxAdsVideo222.A09;
                                    if (z2) {
                                    }
                                }
                                c41621Jkb.A02 = true;
                            }
                        } finally {
                        }
                    }
                }
                if (c41621Jkb.A00 && !c115585c82.A0L()) {
                    linkedHashSet.add("power_saving_enabled");
                    if (c115585c82.A0M()) {
                        int iA012 = (int) (((C99234kL) c0m44.get()).A01() * 100.0f);
                        if (iA012 <= 5) {
                            str3 = "low_battery_level_5";
                        } else if (iA012 <= 10 || iA012 <= 15) {
                            linkedHashSet.add("low_battery_level_15");
                        } else {
                            str3 = iA012 <= 20 ? "low_battery_level_20" : iA012 <= 50 ? "low_battery_level_50" : iA012 <= 80 ? "low_battery_level_80" : "low_battery_level_80_plus";
                        }
                        linkedHashSet.add(str3);
                    }
                }
                linkedHashSet.isEmpty();
                C40808JTj c40808JTj2222 = (C40808JTj) c0m4.get();
                InboxAdsVideo inboxAdsVideo2222 = this.A03;
                C0M4 c0m45222 = c40808JTj2222.A03;
                networkInfoA01 = ((DeviceConditionHelper) c0m45222.get()).A01();
                z = inboxAdsVideo2222.A0D;
                z2 = inboxAdsVideo2222.A0E;
                str = inboxAdsVideo2222.A08;
                str2 = inboxAdsVideo2222.A09;
                if (z2 || !((DeviceConditionHelper) c0m45222.get()).A02(false)) {
                    if (z) {
                        if (z2 && "mobile_data_consumption_limit".equals(str)) {
                            c40808JTj2222.A02.get();
                        }
                    } else if (!((DeviceConditionHelper) c0m45222.get()).A02(false)) {
                    }
                    if (networkInfoA01 != null && networkInfoA01.getType() == 0 && !z && !TextUtils.isEmpty(str)) {
                        linkedHashSet.add(str);
                    }
                    if (TextUtils.isEmpty(str2) && ((DeviceConditionHelper) c0m45222.get()).A02(false)) {
                        linkedHashSet.add(str2);
                    } else if (!TextUtils.isEmpty(str)) {
                        linkedHashSet.add(str);
                    }
                    linkedHashSet.add("server_blocked");
                }
                zIsEmpty = linkedHashSet.isEmpty();
                C40808JTj c40808JTj32 = (C40808JTj) c0m4.get();
                JS8 js82 = this.A09;
                String strA042 = C24750yX.A04(String.valueOf(((C36481HUy) c40808JTj32.A05.get()).A00()));
                js82.A02.addAll(linkedHashSetA1B);
                js82.A00 = strA042;
                js82.A01 = false;
                if (zIsEmpty) {
                    int i2 = this.A01;
                    Preconditions.checkNotNull(this.A05);
                    this.A05.A0A(new C6JV(enumC105054wK, i2));
                    Preconditions.checkNotNull(this.A03);
                    Preconditions.checkNotNull(this.A06);
                    Preconditions.checkNotNull(this.A04);
                    boolean zA0A = this.A06.A0A(this.A04, this.A03.A0B);
                    Preconditions.checkNotNull(this.A05);
                    this.A05.A0A(new C6IT(enumC105054wK, zA0A));
                    Preconditions.checkNotNull(this.A05);
                    this.A05.A0A(new C6JU(enumC105054wK, -1));
                    C39134Ih6.A00(EnumC39801Iv8.A05, this.A05);
                }
            }
        }
    }
}
