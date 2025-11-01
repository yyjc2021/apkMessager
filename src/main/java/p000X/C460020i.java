package p000X;

import android.graphics.Rect;
import android.view.View;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.20i */
/* loaded from: classes2.dex */
public final class C460020i extends C4BG implements C49F {
    public static final C460020i A00 = new C460020i();

    public static AbstractC65272xU A00(C459220a c459220a) {
        AbstractC65272xU abstractC65272xU = ((C460120j) c459220a.A02).A01;
        return abstractC65272xU == null ? c459220a.A00.A05.A06 : abstractC65272xU;
    }

    @NeverInline
    public static HashMap A01(C2KD c2kd) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("renderUnitId", Long.valueOf(c2kd.A05));
        mapA0w.put("name", c2kd.A08);
        mapA0w.put("bounds", c2kd.A06);
        mapA0w.put("key", c2kd.A09);
        return mapA0w;
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x00e1 A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x01b5 A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0208 A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x021a A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0220 A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0244 A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0250 A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x025c A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0268 A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0276 A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x029c A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0301 A[Catch: all -> 0x033c, TryCatch #0 {all -> 0x033c, blocks: (B:187:0x000e, B:190:0x0017, B:192:0x001d, B:195:0x0025, B:197:0x0035, B:200:0x0045, B:202:0x0053, B:203:0x005c, B:205:0x0064, B:208:0x006c, B:210:0x007e, B:215:0x008a, B:217:0x008f, B:333:0x0304, B:218:0x0093, B:220:0x00a7, B:233:0x00e1, B:235:0x00e9, B:237:0x00f1, B:238:0x00f3, B:241:0x00fb, B:242:0x0114, B:244:0x011a, B:246:0x0122, B:247:0x012d, B:332:0x0301, B:248:0x0136, B:298:0x0232, B:300:0x023a, B:302:0x0244, B:303:0x024a, B:305:0x0250, B:306:0x0256, B:308:0x025c, B:309:0x0262, B:311:0x0268, B:312:0x026e, B:314:0x0276, B:316:0x027a, B:317:0x0284, B:320:0x029c, B:322:0x02b1, B:324:0x02b9, B:325:0x02bd, B:327:0x02ca, B:329:0x02d2, B:330:0x02d6, B:270:0x01b5, B:272:0x01c1, B:274:0x01c9, B:278:0x01e5, B:288:0x0202, B:290:0x0208, B:292:0x020e, B:286:0x01fc, B:281:0x01ec, B:277:0x01dc, B:293:0x021a, B:295:0x0220, B:297:0x0226, B:250:0x013b, B:252:0x0159, B:254:0x015d, B:255:0x0165, B:257:0x016d, B:259:0x0179, B:260:0x017b, B:261:0x0186, B:265:0x01ab, B:223:0x00b2, B:225:0x00c5, B:334:0x0308, B:335:0x0310, B:337:0x0316, B:339:0x032a, B:340:0x0330, B:342:0x0338), top: B:352:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0304 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(Rect rect, C459220a c459220a, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        AbstractC65272xU abstractC65272xUA00;
        int i;
        View view;
        int i2;
        View view2;
        View view3;
        C460120j c460120j = (C460120j) c459220a.A02;
        boolean zBc3 = AbstractC40851qU.A01.Bc3();
        if (zBc3) {
            try {
                AbstractC40851qU.A01("VisibilityExtension.processVisibilityOutputs");
            } finally {
                if (zBc3) {
                    AbstractC40851qU.A00();
                }
            }
        }
        if (rect != null) {
            Rect rect2 = c460120j.A05;
            if (z || !rect2.equals(rect)) {
                int size = c460120j.A03.size();
                if (!c460120j.A03.isEmpty()) {
                    boolean zBc32 = AbstractC40851qU.A01.Bc3();
                    Rect rect3 = new Rect();
                    for (int i3 = 0; i3 < size; i3++) {
                        C2I5 c2i5 = (C2I5) c460120j.A03.get(i3);
                        String str = c2i5.A0B;
                        if (zBc32) {
                            AbstractC40851qU.A01(AbstractC10760Rg.A0Z("visibilityHandlers:", str));
                        }
                        Rect rect4 = c2i5.A03;
                        boolean intersect = rect3.setIntersect(rect4, rect);
                        if (intersect) {
                            z2 = rect3.equals(rect4);
                        }
                        String str2 = c2i5.A0A;
                        Map map = c460120j.A07;
                        C2KD c2kd = (C2KD) map.get(str2);
                        if (c2kd != null) {
                            z3 = c2kd.A04;
                            c2kd.A04 = z2;
                        } else {
                            z3 = false;
                        }
                        if (z2 && z3) {
                            if (zBc32) {
                                AbstractC40851qU.A00();
                            }
                            if (c2kd != null) {
                                c2kd.A03 = z;
                            }
                        } else {
                            C2I3 c2i3 = c2i5.A09;
                            C2I3 c2i32 = c2i5.A04;
                            C2I3 c2i33 = c2i5.A07;
                            C2I3 c2i34 = c2i5.A05;
                            C2I3 c2i35 = c2i5.A06;
                            C2I3 c2i36 = c2i5.A08;
                            if (intersect) {
                                float f = c2i5.A00;
                                float f2 = c2i5.A01;
                                if (f != 0.0f || f2 != 0.0f) {
                                    if (rect3.height() >= f * rect4.height()) {
                                        if (rect3.width() >= f2 * rect4.width()) {
                                        }
                                    }
                                    z4 = false;
                                    if (c2kd != null) {
                                        c2kd.A02 = c2i33;
                                        c2kd.A01 = c2i35;
                                        if (z4) {
                                            c2kd.A03 = z;
                                            if (c2i32 == null || c2i33 != null) {
                                                abstractC65272xUA00 = A00(c459220a);
                                                if ((abstractC65272xUA00.getParent() instanceof View) || (view = (View) abstractC65272xUA00.getParent()) == null) {
                                                    i = c2kd.A00;
                                                    if ((i & 32) != 0) {
                                                        c2kd.A00 = i & (-33);
                                                        if (c2i33 != null) {
                                                            c2i33.A00.ADH(C2KE.A03);
                                                        }
                                                    }
                                                } else {
                                                    int width = (view.getWidth() * view.getHeight()) / 2;
                                                    int iHeight = rect4.isEmpty() ? 0 : rect4.height() * rect4.width();
                                                    int iHeight2 = rect3.isEmpty() ? 0 : rect3.height() * rect3.width();
                                                    if (iHeight >= width) {
                                                        if (iHeight2 >= width) {
                                                            i2 = c2kd.A00;
                                                            if ((i2 & 32) == 0) {
                                                                c2kd.A00 = i2 | 32;
                                                                if (c2i32 != null) {
                                                                    c2i32.A00.ADH(C2KE.A00);
                                                                }
                                                            }
                                                        }
                                                        i = c2kd.A00;
                                                        if ((i & 32) != 0) {
                                                        }
                                                    } else if (rect4.equals(rect3)) {
                                                        i2 = c2kd.A00;
                                                        if ((i2 & 32) == 0) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (c2i34 != null && (c2kd.A00 & 30) != 30) {
                                                C24750yX.A0G(rect4, 0);
                                                if (rect4.top == rect3.top) {
                                                    c2kd.A00 |= 4;
                                                }
                                                if (rect4.bottom == rect3.bottom) {
                                                    c2kd.A00 |= 16;
                                                }
                                                if (rect4.left == rect3.left) {
                                                    c2kd.A00 |= 2;
                                                }
                                                if (rect4.right == rect3.right) {
                                                    c2kd.A00 |= 8;
                                                }
                                                if ((c2kd.A00 & 30) == 30) {
                                                    Object objA0D = c2i5.A0C ? c459220a.A00.A05.A0D(c2i5.A02) : null;
                                                    C4BK c4bk = c2i34.A00;
                                                    C2KI c2ki = C2KE.A01;
                                                    c2ki.A00 = objA0D;
                                                    c4bk.ADH(c2ki);
                                                    c2ki.A00 = null;
                                                }
                                            }
                                            if (c2i36 != null) {
                                                int iWidth = rect3.width();
                                                int iHeight3 = rect3.height();
                                                AbstractC65272xU abstractC65272xUA002 = A00(c459220a);
                                                int width2 = 0;
                                                if ((abstractC65272xUA002.getParent() instanceof View) && (view3 = (View) abstractC65272xUA002.getParent()) != null) {
                                                    width2 = view3.getWidth();
                                                }
                                                AbstractC65272xU abstractC65272xUA003 = A00(c459220a);
                                                int height = 0;
                                                if ((abstractC65272xUA003.getParent() instanceof View) && (view2 = (View) abstractC65272xUA003.getParent()) != null) {
                                                    height = view2.getHeight();
                                                }
                                                C4BK c4bk2 = c2i36.A00;
                                                C2KK c2kk = C2KE.A04;
                                                c2kk.A04 = iHeight3;
                                                c2kk.A05 = iWidth;
                                                c2kk.A02 = height;
                                                c2kk.A03 = width2;
                                                c2kk.A00 = (iHeight3 * 100.0f) / rect4.height();
                                                c2kk.A01 = (iWidth * 100.0f) / rect4.width();
                                                c4bk2.ADH(c2kk);
                                            }
                                            if (zBc32) {
                                            }
                                        } else {
                                            C2IB c2ib = c459220a.A00.A05.A02;
                                            A04(c2kd, c2ib != null ? c2ib.A00 : -1);
                                            if (c2i36 != null) {
                                                C4BK c4bk3 = c2i36.A00;
                                                C2KK c2kk2 = C2KE.A04;
                                                c2kk2.A04 = 0;
                                                c2kk2.A05 = 0;
                                                c2kk2.A02 = 0;
                                                c2kk2.A03 = 0;
                                                c2kk2.A00 = 0.0f;
                                                c2kk2.A01 = 0.0f;
                                                c4bk3.ADH(c2kk2);
                                            }
                                            int i4 = c2kd.A00;
                                            if ((i4 & 32) != 0) {
                                                c2kd.A00 = i4 & (-33);
                                                C2I3 c2i37 = c2kd.A02;
                                                if (c2i37 != null) {
                                                    c2i37.A00.ADH(C2KE.A03);
                                                }
                                            }
                                            map.remove(str2);
                                            if (zBc32) {
                                                AbstractC40851qU.A00();
                                            }
                                        }
                                    } else {
                                        if (z4) {
                                            long j = c2i5.A02;
                                            c2kd = new C2KD(rect4, c2i35, c2i33, c2i36, str2, str, j);
                                            c2kd.A03 = z;
                                            c2kd.A04 = z2;
                                            map.put(str2, c2kd);
                                            if (c2i3 != null) {
                                                Object objA0D2 = c2i5.A0C ? c459220a.A00.A05.A0D(j) : null;
                                                Integer numA01 = C1H9.A01("RenderCore.RenderUnit.OnVisible");
                                                if (numA01 != null) {
                                                    int iIntValue = numA01.intValue();
                                                    C2IB c2ib2 = c459220a.A00.A05.A02;
                                                    C1H9.A04("RenderCore.RenderUnit.OnVisible", String.valueOf(c2ib2 != null ? c2ib2.A00 : -1), A01(c2kd), iIntValue);
                                                }
                                                C4BK c4bk4 = c2i3.A00;
                                                AbstractC40851qU.A01("VisibilityUtils.dispatchOnVisible");
                                                C2KF c2kf = C2KE.A05;
                                                c2kf.A00 = objA0D2;
                                                c4bk4.ADH(c2kf);
                                                c2kf.A00 = null;
                                                AbstractC40851qU.A00();
                                                if (numA01 != null) {
                                                    C18N.A1J(numA01);
                                                }
                                            }
                                            if (c2i32 == null) {
                                                abstractC65272xUA00 = A00(c459220a);
                                                if (abstractC65272xUA00.getParent() instanceof View) {
                                                    i = c2kd.A00;
                                                    if ((i & 32) != 0) {
                                                    }
                                                    if (c2i34 != null) {
                                                        C24750yX.A0G(rect4, 0);
                                                        if (rect4.top == rect3.top) {
                                                        }
                                                        if (rect4.bottom == rect3.bottom) {
                                                        }
                                                        if (rect4.left == rect3.left) {
                                                        }
                                                        if (rect4.right == rect3.right) {
                                                        }
                                                        if ((c2kd.A00 & 30) == 30) {
                                                        }
                                                    }
                                                    if (c2i36 != null) {
                                                    }
                                                }
                                            }
                                        }
                                        if (zBc32) {
                                        }
                                    }
                                }
                                z4 = true;
                                if (c2kd != null) {
                                }
                            } else {
                                z4 = false;
                                if (c2kd != null) {
                                }
                            }
                        }
                    }
                }
                C20Z c20z = c459220a.A00;
                Iterator it = c460120j.A04.iterator();
                while (it.hasNext()) {
                    Object objA0D3 = c20z.A05.A0D(((Long) it.next()).longValue());
                    if (c20z.A01) {
                        c20z.A08.add(objA0D3);
                    } else {
                        C2Tf.A00(c20z.A06, objA0D3);
                    }
                }
                if (z) {
                    A03(c459220a);
                }
            }
        }
        if (rect != null) {
            c460120j.A05.set(rect);
        }
    }

    public static void A03(C459220a c459220a) {
        C460120j c460120j = (C460120j) c459220a.A02;
        C2IB c2ib = c459220a.A00.A05.A02;
        int i = c2ib != null ? c2ib.A00 : -1;
        boolean zBc3 = AbstractC40851qU.A01.Bc3();
        if (zBc3) {
            AbstractC40851qU.A01("VisibilityExtension.clearIncrementalItems");
        }
        ArrayList arrayList = new ArrayList();
        Map map = c460120j.A07;
        for (Map.Entry entry : map.entrySet()) {
            C2KD c2kd = (C2KD) entry.getValue();
            if (c2kd.A03) {
                c2kd.A03 = false;
            } else {
                arrayList.add(entry.getKey());
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            C2KD c2kd2 = (C2KD) map.get(obj);
            if (c2kd2 != null) {
                C2I3 c2i3 = c2kd2.A02;
                C2I3 c2i32 = c2kd2.A07;
                A04(c2kd2, i);
                if ((c2kd2.A00 & 32) != 0) {
                    c2kd2.A00 &= -33;
                    if (c2i3 != null) {
                        c2i3.A00.ADH(C2KE.A03);
                    }
                }
                if (c2i32 != null) {
                    C4BK c4bk = c2i32.A00;
                    C2KK c2kk = C2KE.A04;
                    c2kk.A04 = 0;
                    c2kk.A05 = 0;
                    c2kk.A02 = 0;
                    c2kk.A03 = 0;
                    c2kk.A00 = 0.0f;
                    c2kk.A01 = 0.0f;
                    c4bk.ADH(c2kk);
                }
                c2kd2.A04 = false;
            }
            map.remove(obj);
        }
        if (zBc3) {
            AbstractC40851qU.A00();
        }
        c460120j.A05.setEmpty();
        c460120j.A06.setEmpty();
    }

    public static void A04(C2KD c2kd, int i) {
        if (c2kd.A01 != null) {
            Integer numA01 = C1H9.A01("RenderCore.RenderUnit.OnInvisible");
            if (numA01 != null) {
                C1H9.A04("RenderCore.RenderUnit.OnInvisible", String.valueOf(i), A01(c2kd), numA01.intValue());
            }
            c2kd.A01.A00.ADH(C2KE.A02);
            if (numA01 != null) {
                C18N.A1J(numA01);
            }
        }
    }

    public static boolean A05(C459220a c459220a) {
        C4KX c4kx = ((C460120j) c459220a.A02).A02;
        return (c4kx == null || c4kx.BaI()) && !A00(c459220a).hasTransientState();
    }

    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ Object A0A() {
        return new C460120j();
    }

    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ void A0B(Rect rect, C459220a c459220a, Object obj) {
        C4KX c4kx = (C4KX) obj;
        Preconditions.checkNotNull(c4kx);
        boolean zBc3 = AbstractC40851qU.A01.Bc3();
        if (zBc3) {
            AbstractC40851qU.A01("VisibilityExtension.beforeMount");
        }
        C460120j c460120j = (C460120j) c459220a.A02;
        c460120j.A03 = c4kx.BOG();
        c460120j.A04 = c4kx.B9g();
        c460120j.A05.setEmpty();
        c460120j.A06.setEmpty();
        c460120j.A00 = rect;
        c460120j.A02 = c4kx;
        if (zBc3) {
            AbstractC40851qU.A00();
        }
    }

    @Override // p000X.C4BG
    public void A0C(C459220a c459220a) {
        boolean zBc3 = AbstractC40851qU.A01.Bc3();
        if (zBc3) {
            AbstractC40851qU.A01("VisibilityExtension.afterMount");
        }
        if (A05(c459220a)) {
            A02(((C460120j) c459220a.A02).A00, c459220a, true);
        }
        if (zBc3) {
            AbstractC40851qU.A00();
        }
    }

    @Override // p000X.C4BG
    public void A0D(C459220a c459220a) {
        A03(c459220a);
    }

    @Override // p000X.C4BG
    public void A0E(C459220a c459220a) {
        C460120j c460120j = (C460120j) c459220a.A02;
        c460120j.A05.setEmpty();
        c460120j.A06.setEmpty();
        c460120j.A02 = null;
    }

    @Override // p000X.C49F
    public void CeV(Rect rect, C459220a c459220a) {
        boolean zA05 = A05(c459220a);
        boolean zBc3 = AbstractC40851qU.A01.Bc3();
        if (zBc3) {
            AbstractC40851qU.A01("VisibilityExtension.onVisibleBoundsChanged");
        }
        if (zA05) {
            A02(rect, c459220a, false);
        }
        if (zBc3) {
            AbstractC40851qU.A00();
        }
    }
}
