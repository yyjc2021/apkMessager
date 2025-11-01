package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.fragment.plugins.core.criticalpathcontroller.CriticalPathControllerPluginImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.performancemanager.PerformanceScrollListenerPluginImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.scrolllogger.InboxFragmentScrollingLoggerPluginImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.tailfetch.InboxTailFetchScrollListenerImplementation;
import com.facebook.systrace.Systrace;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1xn */
/* loaded from: classes2.dex */
public final class C44701xn extends AbstractC89334Eq {
    public int A00;
    public final RecyclerView A01;
    public final C4GK A02;
    public final C44731xq A03;

    public C44701xn(Context context, RecyclerView recyclerView, FbUserSession fbUserSession, C62082rd c62082rd, AbstractC90674Kz abstractC90674Kz) {
        C24750yX.A0G(abstractC90674Kz, 2);
        this.A01 = recyclerView;
        this.A03 = new C44731xq((C44711xo) C1Y5.A00("com_facebook_messaging_inbox_plugins_interfaces_fragment_scrolllistener_FragmentScrollListenerInterfaceSpec", "All", new Object[]{context, abstractC90674Kz, fbUserSession}));
        C2uF c2uF = new C2uF(this, 1);
        this.A02 = c2uF;
        c62082rd.A1T(c2uF);
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x007a A[Catch: all -> 0x02c2, TRY_LEAVE, TryCatch #0 {all -> 0x02c2, blocks: (B:199:0x0014, B:201:0x0018, B:222:0x0066, B:224:0x006e, B:219:0x005c, B:367:0x02b8, B:368:0x02bb, B:225:0x0074, B:227:0x007a, B:234:0x00a8, B:236:0x00b0, B:364:0x02ad, B:237:0x00b6, B:239:0x00ba, B:261:0x0106, B:263:0x010e, B:258:0x00fc, B:264:0x0114, B:266:0x0118, B:277:0x0165, B:279:0x016d, B:280:0x0173, B:282:0x0177, B:304:0x01c5, B:306:0x01cd, B:301:0x01bb, B:307:0x01d3, B:309:0x01d7, B:316:0x01fe, B:318:0x0206, B:319:0x020c, B:321:0x0210, B:343:0x025c, B:345:0x0264, B:340:0x0250, B:346:0x026a, B:348:0x026e, B:358:0x029b, B:360:0x02a3, B:283:0x0181, B:285:0x0189, B:295:0x01a6, B:296:0x01b3, B:286:0x018e, B:288:0x0194, B:290:0x0198, B:291:0x019d, B:298:0x01b7, B:299:0x01b9, B:240:0x00c4, B:242:0x00cc, B:252:0x00e9, B:253:0x00f4, B:243:0x00d1, B:245:0x00d7, B:247:0x00db, B:248:0x00e0, B:255:0x00f8, B:256:0x00fa, B:202:0x0022, B:204:0x002a, B:212:0x0044, B:214:0x0052, B:213:0x0050, B:205:0x002f, B:207:0x0035, B:209:0x0039, B:210:0x003e, B:216:0x0056, B:217:0x005a, B:228:0x0082, B:232:0x008c, B:233:0x009a, B:362:0x02ab, B:267:0x0120, B:271:0x012b, B:272:0x0132, B:274:0x0136, B:276:0x014a, B:310:0x01df, B:314:0x01e6, B:315:0x01f9, B:349:0x0276, B:356:0x0281, B:357:0x028e, B:322:0x021a, B:324:0x0222, B:334:0x023f, B:335:0x0248, B:325:0x0227, B:327:0x022d, B:329:0x0231, B:330:0x0236, B:337:0x024c, B:338:0x024e), top: B:374:0x0014, inners: #4, #6, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x00ba A[Catch: all -> 0x02c2, TRY_LEAVE, TryCatch #0 {all -> 0x02c2, blocks: (B:199:0x0014, B:201:0x0018, B:222:0x0066, B:224:0x006e, B:219:0x005c, B:367:0x02b8, B:368:0x02bb, B:225:0x0074, B:227:0x007a, B:234:0x00a8, B:236:0x00b0, B:364:0x02ad, B:237:0x00b6, B:239:0x00ba, B:261:0x0106, B:263:0x010e, B:258:0x00fc, B:264:0x0114, B:266:0x0118, B:277:0x0165, B:279:0x016d, B:280:0x0173, B:282:0x0177, B:304:0x01c5, B:306:0x01cd, B:301:0x01bb, B:307:0x01d3, B:309:0x01d7, B:316:0x01fe, B:318:0x0206, B:319:0x020c, B:321:0x0210, B:343:0x025c, B:345:0x0264, B:340:0x0250, B:346:0x026a, B:348:0x026e, B:358:0x029b, B:360:0x02a3, B:283:0x0181, B:285:0x0189, B:295:0x01a6, B:296:0x01b3, B:286:0x018e, B:288:0x0194, B:290:0x0198, B:291:0x019d, B:298:0x01b7, B:299:0x01b9, B:240:0x00c4, B:242:0x00cc, B:252:0x00e9, B:253:0x00f4, B:243:0x00d1, B:245:0x00d7, B:247:0x00db, B:248:0x00e0, B:255:0x00f8, B:256:0x00fa, B:202:0x0022, B:204:0x002a, B:212:0x0044, B:214:0x0052, B:213:0x0050, B:205:0x002f, B:207:0x0035, B:209:0x0039, B:210:0x003e, B:216:0x0056, B:217:0x005a, B:228:0x0082, B:232:0x008c, B:233:0x009a, B:362:0x02ab, B:267:0x0120, B:271:0x012b, B:272:0x0132, B:274:0x0136, B:276:0x014a, B:310:0x01df, B:314:0x01e6, B:315:0x01f9, B:349:0x0276, B:356:0x0281, B:357:0x028e, B:322:0x021a, B:324:0x0222, B:334:0x023f, B:335:0x0248, B:325:0x0227, B:327:0x022d, B:329:0x0231, B:330:0x0236, B:337:0x024c, B:338:0x024e), top: B:374:0x0014, inners: #4, #6, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0114 A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:199:0x0014, B:201:0x0018, B:222:0x0066, B:224:0x006e, B:219:0x005c, B:367:0x02b8, B:368:0x02bb, B:225:0x0074, B:227:0x007a, B:234:0x00a8, B:236:0x00b0, B:364:0x02ad, B:237:0x00b6, B:239:0x00ba, B:261:0x0106, B:263:0x010e, B:258:0x00fc, B:264:0x0114, B:266:0x0118, B:277:0x0165, B:279:0x016d, B:280:0x0173, B:282:0x0177, B:304:0x01c5, B:306:0x01cd, B:301:0x01bb, B:307:0x01d3, B:309:0x01d7, B:316:0x01fe, B:318:0x0206, B:319:0x020c, B:321:0x0210, B:343:0x025c, B:345:0x0264, B:340:0x0250, B:346:0x026a, B:348:0x026e, B:358:0x029b, B:360:0x02a3, B:283:0x0181, B:285:0x0189, B:295:0x01a6, B:296:0x01b3, B:286:0x018e, B:288:0x0194, B:290:0x0198, B:291:0x019d, B:298:0x01b7, B:299:0x01b9, B:240:0x00c4, B:242:0x00cc, B:252:0x00e9, B:253:0x00f4, B:243:0x00d1, B:245:0x00d7, B:247:0x00db, B:248:0x00e0, B:255:0x00f8, B:256:0x00fa, B:202:0x0022, B:204:0x002a, B:212:0x0044, B:214:0x0052, B:213:0x0050, B:205:0x002f, B:207:0x0035, B:209:0x0039, B:210:0x003e, B:216:0x0056, B:217:0x005a, B:228:0x0082, B:232:0x008c, B:233:0x009a, B:362:0x02ab, B:267:0x0120, B:271:0x012b, B:272:0x0132, B:274:0x0136, B:276:0x014a, B:310:0x01df, B:314:0x01e6, B:315:0x01f9, B:349:0x0276, B:356:0x0281, B:357:0x028e, B:322:0x021a, B:324:0x0222, B:334:0x023f, B:335:0x0248, B:325:0x0227, B:327:0x022d, B:329:0x0231, B:330:0x0236, B:337:0x024c, B:338:0x024e), top: B:374:0x0014, inners: #4, #6, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0118 A[Catch: all -> 0x02c2, TRY_LEAVE, TryCatch #0 {all -> 0x02c2, blocks: (B:199:0x0014, B:201:0x0018, B:222:0x0066, B:224:0x006e, B:219:0x005c, B:367:0x02b8, B:368:0x02bb, B:225:0x0074, B:227:0x007a, B:234:0x00a8, B:236:0x00b0, B:364:0x02ad, B:237:0x00b6, B:239:0x00ba, B:261:0x0106, B:263:0x010e, B:258:0x00fc, B:264:0x0114, B:266:0x0118, B:277:0x0165, B:279:0x016d, B:280:0x0173, B:282:0x0177, B:304:0x01c5, B:306:0x01cd, B:301:0x01bb, B:307:0x01d3, B:309:0x01d7, B:316:0x01fe, B:318:0x0206, B:319:0x020c, B:321:0x0210, B:343:0x025c, B:345:0x0264, B:340:0x0250, B:346:0x026a, B:348:0x026e, B:358:0x029b, B:360:0x02a3, B:283:0x0181, B:285:0x0189, B:295:0x01a6, B:296:0x01b3, B:286:0x018e, B:288:0x0194, B:290:0x0198, B:291:0x019d, B:298:0x01b7, B:299:0x01b9, B:240:0x00c4, B:242:0x00cc, B:252:0x00e9, B:253:0x00f4, B:243:0x00d1, B:245:0x00d7, B:247:0x00db, B:248:0x00e0, B:255:0x00f8, B:256:0x00fa, B:202:0x0022, B:204:0x002a, B:212:0x0044, B:214:0x0052, B:213:0x0050, B:205:0x002f, B:207:0x0035, B:209:0x0039, B:210:0x003e, B:216:0x0056, B:217:0x005a, B:228:0x0082, B:232:0x008c, B:233:0x009a, B:362:0x02ab, B:267:0x0120, B:271:0x012b, B:272:0x0132, B:274:0x0136, B:276:0x014a, B:310:0x01df, B:314:0x01e6, B:315:0x01f9, B:349:0x0276, B:356:0x0281, B:357:0x028e, B:322:0x021a, B:324:0x0222, B:334:0x023f, B:335:0x0248, B:325:0x0227, B:327:0x022d, B:329:0x0231, B:330:0x0236, B:337:0x024c, B:338:0x024e), top: B:374:0x0014, inners: #4, #6, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0177 A[Catch: all -> 0x02c2, TRY_LEAVE, TryCatch #0 {all -> 0x02c2, blocks: (B:199:0x0014, B:201:0x0018, B:222:0x0066, B:224:0x006e, B:219:0x005c, B:367:0x02b8, B:368:0x02bb, B:225:0x0074, B:227:0x007a, B:234:0x00a8, B:236:0x00b0, B:364:0x02ad, B:237:0x00b6, B:239:0x00ba, B:261:0x0106, B:263:0x010e, B:258:0x00fc, B:264:0x0114, B:266:0x0118, B:277:0x0165, B:279:0x016d, B:280:0x0173, B:282:0x0177, B:304:0x01c5, B:306:0x01cd, B:301:0x01bb, B:307:0x01d3, B:309:0x01d7, B:316:0x01fe, B:318:0x0206, B:319:0x020c, B:321:0x0210, B:343:0x025c, B:345:0x0264, B:340:0x0250, B:346:0x026a, B:348:0x026e, B:358:0x029b, B:360:0x02a3, B:283:0x0181, B:285:0x0189, B:295:0x01a6, B:296:0x01b3, B:286:0x018e, B:288:0x0194, B:290:0x0198, B:291:0x019d, B:298:0x01b7, B:299:0x01b9, B:240:0x00c4, B:242:0x00cc, B:252:0x00e9, B:253:0x00f4, B:243:0x00d1, B:245:0x00d7, B:247:0x00db, B:248:0x00e0, B:255:0x00f8, B:256:0x00fa, B:202:0x0022, B:204:0x002a, B:212:0x0044, B:214:0x0052, B:213:0x0050, B:205:0x002f, B:207:0x0035, B:209:0x0039, B:210:0x003e, B:216:0x0056, B:217:0x005a, B:228:0x0082, B:232:0x008c, B:233:0x009a, B:362:0x02ab, B:267:0x0120, B:271:0x012b, B:272:0x0132, B:274:0x0136, B:276:0x014a, B:310:0x01df, B:314:0x01e6, B:315:0x01f9, B:349:0x0276, B:356:0x0281, B:357:0x028e, B:322:0x021a, B:324:0x0222, B:334:0x023f, B:335:0x0248, B:325:0x0227, B:327:0x022d, B:329:0x0231, B:330:0x0236, B:337:0x024c, B:338:0x024e), top: B:374:0x0014, inners: #4, #6, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x01d3 A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:199:0x0014, B:201:0x0018, B:222:0x0066, B:224:0x006e, B:219:0x005c, B:367:0x02b8, B:368:0x02bb, B:225:0x0074, B:227:0x007a, B:234:0x00a8, B:236:0x00b0, B:364:0x02ad, B:237:0x00b6, B:239:0x00ba, B:261:0x0106, B:263:0x010e, B:258:0x00fc, B:264:0x0114, B:266:0x0118, B:277:0x0165, B:279:0x016d, B:280:0x0173, B:282:0x0177, B:304:0x01c5, B:306:0x01cd, B:301:0x01bb, B:307:0x01d3, B:309:0x01d7, B:316:0x01fe, B:318:0x0206, B:319:0x020c, B:321:0x0210, B:343:0x025c, B:345:0x0264, B:340:0x0250, B:346:0x026a, B:348:0x026e, B:358:0x029b, B:360:0x02a3, B:283:0x0181, B:285:0x0189, B:295:0x01a6, B:296:0x01b3, B:286:0x018e, B:288:0x0194, B:290:0x0198, B:291:0x019d, B:298:0x01b7, B:299:0x01b9, B:240:0x00c4, B:242:0x00cc, B:252:0x00e9, B:253:0x00f4, B:243:0x00d1, B:245:0x00d7, B:247:0x00db, B:248:0x00e0, B:255:0x00f8, B:256:0x00fa, B:202:0x0022, B:204:0x002a, B:212:0x0044, B:214:0x0052, B:213:0x0050, B:205:0x002f, B:207:0x0035, B:209:0x0039, B:210:0x003e, B:216:0x0056, B:217:0x005a, B:228:0x0082, B:232:0x008c, B:233:0x009a, B:362:0x02ab, B:267:0x0120, B:271:0x012b, B:272:0x0132, B:274:0x0136, B:276:0x014a, B:310:0x01df, B:314:0x01e6, B:315:0x01f9, B:349:0x0276, B:356:0x0281, B:357:0x028e, B:322:0x021a, B:324:0x0222, B:334:0x023f, B:335:0x0248, B:325:0x0227, B:327:0x022d, B:329:0x0231, B:330:0x0236, B:337:0x024c, B:338:0x024e), top: B:374:0x0014, inners: #4, #6, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x01d7 A[Catch: all -> 0x02c2, TRY_LEAVE, TryCatch #0 {all -> 0x02c2, blocks: (B:199:0x0014, B:201:0x0018, B:222:0x0066, B:224:0x006e, B:219:0x005c, B:367:0x02b8, B:368:0x02bb, B:225:0x0074, B:227:0x007a, B:234:0x00a8, B:236:0x00b0, B:364:0x02ad, B:237:0x00b6, B:239:0x00ba, B:261:0x0106, B:263:0x010e, B:258:0x00fc, B:264:0x0114, B:266:0x0118, B:277:0x0165, B:279:0x016d, B:280:0x0173, B:282:0x0177, B:304:0x01c5, B:306:0x01cd, B:301:0x01bb, B:307:0x01d3, B:309:0x01d7, B:316:0x01fe, B:318:0x0206, B:319:0x020c, B:321:0x0210, B:343:0x025c, B:345:0x0264, B:340:0x0250, B:346:0x026a, B:348:0x026e, B:358:0x029b, B:360:0x02a3, B:283:0x0181, B:285:0x0189, B:295:0x01a6, B:296:0x01b3, B:286:0x018e, B:288:0x0194, B:290:0x0198, B:291:0x019d, B:298:0x01b7, B:299:0x01b9, B:240:0x00c4, B:242:0x00cc, B:252:0x00e9, B:253:0x00f4, B:243:0x00d1, B:245:0x00d7, B:247:0x00db, B:248:0x00e0, B:255:0x00f8, B:256:0x00fa, B:202:0x0022, B:204:0x002a, B:212:0x0044, B:214:0x0052, B:213:0x0050, B:205:0x002f, B:207:0x0035, B:209:0x0039, B:210:0x003e, B:216:0x0056, B:217:0x005a, B:228:0x0082, B:232:0x008c, B:233:0x009a, B:362:0x02ab, B:267:0x0120, B:271:0x012b, B:272:0x0132, B:274:0x0136, B:276:0x014a, B:310:0x01df, B:314:0x01e6, B:315:0x01f9, B:349:0x0276, B:356:0x0281, B:357:0x028e, B:322:0x021a, B:324:0x0222, B:334:0x023f, B:335:0x0248, B:325:0x0227, B:327:0x022d, B:329:0x0231, B:330:0x0236, B:337:0x024c, B:338:0x024e), top: B:374:0x0014, inners: #4, #6, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0210 A[Catch: all -> 0x02c2, TRY_LEAVE, TryCatch #0 {all -> 0x02c2, blocks: (B:199:0x0014, B:201:0x0018, B:222:0x0066, B:224:0x006e, B:219:0x005c, B:367:0x02b8, B:368:0x02bb, B:225:0x0074, B:227:0x007a, B:234:0x00a8, B:236:0x00b0, B:364:0x02ad, B:237:0x00b6, B:239:0x00ba, B:261:0x0106, B:263:0x010e, B:258:0x00fc, B:264:0x0114, B:266:0x0118, B:277:0x0165, B:279:0x016d, B:280:0x0173, B:282:0x0177, B:304:0x01c5, B:306:0x01cd, B:301:0x01bb, B:307:0x01d3, B:309:0x01d7, B:316:0x01fe, B:318:0x0206, B:319:0x020c, B:321:0x0210, B:343:0x025c, B:345:0x0264, B:340:0x0250, B:346:0x026a, B:348:0x026e, B:358:0x029b, B:360:0x02a3, B:283:0x0181, B:285:0x0189, B:295:0x01a6, B:296:0x01b3, B:286:0x018e, B:288:0x0194, B:290:0x0198, B:291:0x019d, B:298:0x01b7, B:299:0x01b9, B:240:0x00c4, B:242:0x00cc, B:252:0x00e9, B:253:0x00f4, B:243:0x00d1, B:245:0x00d7, B:247:0x00db, B:248:0x00e0, B:255:0x00f8, B:256:0x00fa, B:202:0x0022, B:204:0x002a, B:212:0x0044, B:214:0x0052, B:213:0x0050, B:205:0x002f, B:207:0x0035, B:209:0x0039, B:210:0x003e, B:216:0x0056, B:217:0x005a, B:228:0x0082, B:232:0x008c, B:233:0x009a, B:362:0x02ab, B:267:0x0120, B:271:0x012b, B:272:0x0132, B:274:0x0136, B:276:0x014a, B:310:0x01df, B:314:0x01e6, B:315:0x01f9, B:349:0x0276, B:356:0x0281, B:357:0x028e, B:322:0x021a, B:324:0x0222, B:334:0x023f, B:335:0x0248, B:325:0x0227, B:327:0x022d, B:329:0x0231, B:330:0x0236, B:337:0x024c, B:338:0x024e), top: B:374:0x0014, inners: #4, #6, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x026e A[Catch: all -> 0x02c2, TRY_LEAVE, TryCatch #0 {all -> 0x02c2, blocks: (B:199:0x0014, B:201:0x0018, B:222:0x0066, B:224:0x006e, B:219:0x005c, B:367:0x02b8, B:368:0x02bb, B:225:0x0074, B:227:0x007a, B:234:0x00a8, B:236:0x00b0, B:364:0x02ad, B:237:0x00b6, B:239:0x00ba, B:261:0x0106, B:263:0x010e, B:258:0x00fc, B:264:0x0114, B:266:0x0118, B:277:0x0165, B:279:0x016d, B:280:0x0173, B:282:0x0177, B:304:0x01c5, B:306:0x01cd, B:301:0x01bb, B:307:0x01d3, B:309:0x01d7, B:316:0x01fe, B:318:0x0206, B:319:0x020c, B:321:0x0210, B:343:0x025c, B:345:0x0264, B:340:0x0250, B:346:0x026a, B:348:0x026e, B:358:0x029b, B:360:0x02a3, B:283:0x0181, B:285:0x0189, B:295:0x01a6, B:296:0x01b3, B:286:0x018e, B:288:0x0194, B:290:0x0198, B:291:0x019d, B:298:0x01b7, B:299:0x01b9, B:240:0x00c4, B:242:0x00cc, B:252:0x00e9, B:253:0x00f4, B:243:0x00d1, B:245:0x00d7, B:247:0x00db, B:248:0x00e0, B:255:0x00f8, B:256:0x00fa, B:202:0x0022, B:204:0x002a, B:212:0x0044, B:214:0x0052, B:213:0x0050, B:205:0x002f, B:207:0x0035, B:209:0x0039, B:210:0x003e, B:216:0x0056, B:217:0x005a, B:228:0x0082, B:232:0x008c, B:233:0x009a, B:362:0x02ab, B:267:0x0120, B:271:0x012b, B:272:0x0132, B:274:0x0136, B:276:0x014a, B:310:0x01df, B:314:0x01e6, B:315:0x01f9, B:349:0x0276, B:356:0x0281, B:357:0x028e, B:322:0x021a, B:324:0x0222, B:334:0x023f, B:335:0x0248, B:325:0x0227, B:327:0x022d, B:329:0x0231, B:330:0x0236, B:337:0x024c, B:338:0x024e), top: B:374:0x0014, inners: #4, #6, #7, #9, #10 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(RecyclerView recyclerView, C44701xn c44701xn, int i) {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i2;
        boolean zA00;
        Boolean bool;
        Object obj3;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        boolean zA003;
        Boolean bool3;
        Object obj5;
        boolean zA004;
        Boolean bool4;
        Object obj6;
        C44721xp c44721xp = c44701xn.A03.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c44721xp.A0B;
        c1ye.A05("messaging.inbox.fragment.scrolllistener.FragmentScrollListenerInterfaceSpec", "onScrollStateChanged");
        try {
            if (c44721xp.A04 == null) {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.inbox.fragment.core.criticalpathcontroller.CriticalPathControllerPluginImplementation");
                try {
                    try {
                        Boolean boolBZU = c44721xp.A0A.BZU("com.facebook.messaging.inbox.fragment.plugins.core.InboxFragmentCoreKillSwitch");
                        if (boolBZU != null) {
                            zA004 = boolBZU.booleanValue();
                        } else {
                            int i3 = C1Y5.A00;
                            zA004 = (AbstractC39571o0.A00 != i3 || (bool4 = AbstractC39571o0.A01) == null) ? AbstractC39571o0.A00(c1ye, atomicInteger, i3) : bool4.booleanValue();
                        }
                        if (zA004) {
                            c44721xp.A00 = new CriticalPathControllerPluginImplementation(c44721xp.A09);
                            obj6 = C1Y5.A02;
                        } else {
                            obj6 = C1Y5.A03;
                        }
                        c44721xp.A04 = obj6;
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, -1763805368);
                        }
                        obj = c44721xp.A04;
                        obj2 = C1Y5.A03;
                        try {
                            if (obj != obj2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.inbox.fragment.core.criticalpathcontroller.CriticalPathControllerPluginImplementation", "onScrollStateChanged");
                                try {
                                    CriticalPathControllerPluginImplementation criticalPathControllerPluginImplementation = c44721xp.A00;
                                    if (i == 0) {
                                        ((C29321Iv) criticalPathControllerPluginImplementation.A00.A00.get()).A05(5505081, (short) 2);
                                    } else if (i == 1) {
                                        ((C29321Iv) criticalPathControllerPluginImplementation.A00.A00.get()).A04(5505081);
                                    }
                                    long j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            if (c44721xp.A06 != null) {
                                atomicInteger.getAndIncrement();
                                c1ye.A02("messaging.inbox.fragment.core.scrolllogger.InboxFragmentScrollingLoggerPluginImplementation");
                                try {
                                    try {
                                        Boolean boolBZU2 = c44721xp.A0A.BZU("com.facebook.messaging.inbox.fragment.plugins.core.InboxFragmentCoreKillSwitch");
                                        if (boolBZU2 != null) {
                                            zA003 = boolBZU2.booleanValue();
                                        } else {
                                            int i4 = C1Y5.A00;
                                            zA003 = (AbstractC39571o0.A00 != i4 || (bool3 = AbstractC39571o0.A01) == null) ? AbstractC39571o0.A00(c1ye, atomicInteger, i4) : bool3.booleanValue();
                                        }
                                        if (zA003) {
                                            c44721xp.A02 = new InboxFragmentScrollingLoggerPluginImplementation(c44721xp.A09);
                                            obj5 = C1Y5.A02;
                                        } else {
                                            obj5 = obj2;
                                        }
                                        c44721xp.A06 = obj5;
                                        long j4 = c1ye.A00;
                                        if (Systrace.A0F(j4)) {
                                            C0CT.A00(j4, -1763805368);
                                        }
                                        if (c44721xp.A06 != obj2) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.inbox.fragment.core.scrolllogger.InboxFragmentScrollingLoggerPluginImplementation", "onScrollStateChanged");
                                            InboxFragmentScrollingLoggerPluginImplementation inboxFragmentScrollingLoggerPluginImplementation = c44721xp.A02;
                                            C24750yX.A0G(recyclerView, 0);
                                            if (i == 0) {
                                                Map map = inboxFragmentScrollingLoggerPluginImplementation.A00;
                                                if (map != null) {
                                                    Map mapA00 = InboxFragmentScrollingLoggerPluginImplementation.A00(recyclerView, inboxFragmentScrollingLoggerPluginImplementation);
                                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "thread_list_scrolling_snapshot");
                                                    if (c62112rgA0A.isSampled()) {
                                                        c62112rgA0A.A6Z("e", mapA00);
                                                        c62112rgA0A.A6Z(MDp.__redex_internal_original_name, map);
                                                        c62112rgA0A.A5g("vh", Double.valueOf(recyclerView.getHeight()));
                                                        c62112rgA0A.Beo();
                                                    }
                                                }
                                            } else if (i == 1) {
                                                inboxFragmentScrollingLoggerPluginImplementation.A00 = InboxFragmentScrollingLoggerPluginImplementation.A00(recyclerView, inboxFragmentScrollingLoggerPluginImplementation);
                                            }
                                            long j5 = c1ye.A00;
                                            if (Systrace.A0F(j5)) {
                                                C0CT.A00(j5, 820237276);
                                            }
                                        }
                                        if (c44721xp.A05 == null) {
                                            if (c44721xp.A05 != obj2) {
                                            }
                                            if (c44721xp.A07 == null) {
                                            }
                                            if (c44721xp.A07 != obj2) {
                                            }
                                            c1ye.A00();
                                            c44701xn.A00 = i;
                                            return;
                                        }
                                        atomicInteger.getAndIncrement();
                                        c1ye.A02("messaging.inbox.fragment.core.performancemanager.PerformanceScrollListenerPluginImplementation");
                                        try {
                                            try {
                                                Boolean boolBZU3 = c44721xp.A0A.BZU("com.facebook.messaging.inbox.fragment.plugins.core.InboxFragmentCoreKillSwitch");
                                                if (boolBZU3 != null) {
                                                    zA002 = boolBZU3.booleanValue();
                                                } else {
                                                    int i5 = C1Y5.A00;
                                                    zA002 = (AbstractC39571o0.A00 != i5 || (bool2 = AbstractC39571o0.A01) == null) ? AbstractC39571o0.A00(c1ye, atomicInteger, i5) : bool2.booleanValue();
                                                }
                                                if (zA002) {
                                                    c44721xp.A01 = new PerformanceScrollListenerPluginImplementation(c44721xp.A09, c44721xp.A08);
                                                    obj4 = C1Y5.A02;
                                                } else {
                                                    obj4 = obj2;
                                                }
                                                c44721xp.A05 = obj4;
                                                long j6 = c1ye.A00;
                                                if (Systrace.A0F(j6)) {
                                                    C0CT.A00(j6, -1763805368);
                                                }
                                                if (c44721xp.A05 != obj2) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.inbox.fragment.core.performancemanager.PerformanceScrollListenerPluginImplementation", "onScrollStateChanged");
                                                    PerformanceScrollListenerPluginImplementation performanceScrollListenerPluginImplementation = c44721xp.A01;
                                                    if (i == 0) {
                                                        performanceScrollListenerPluginImplementation.A00.disable();
                                                    } else if (i == 1) {
                                                        performanceScrollListenerPluginImplementation.A00.enable();
                                                        ((C35311fl) C273418w.A0D(performanceScrollListenerPluginImplementation.A01)).A01.A08();
                                                    }
                                                    long j7 = c1ye.A00;
                                                    if (Systrace.A0F(j7)) {
                                                        C0CT.A00(j7, 820237276);
                                                    }
                                                }
                                                if (c44721xp.A07 == null) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A02("messaging.inbox.fragment.core.tailfetch.InboxTailFetchScrollListenerImplementation");
                                                    try {
                                                        try {
                                                            Boolean boolBZU4 = c44721xp.A0A.BZU("com.facebook.messaging.inbox.fragment.plugins.core.InboxFragmentCoreKillSwitch");
                                                            if (boolBZU4 != null) {
                                                                zA00 = boolBZU4.booleanValue();
                                                            } else {
                                                                int i6 = C1Y5.A00;
                                                                zA00 = (AbstractC39571o0.A00 != i6 || (bool = AbstractC39571o0.A01) == null) ? AbstractC39571o0.A00(c1ye, atomicInteger, i6) : bool.booleanValue();
                                                            }
                                                            if (zA00) {
                                                                c44721xp.A03 = new InboxTailFetchScrollListenerImplementation();
                                                                obj3 = C1Y5.A02;
                                                            } else {
                                                                obj3 = obj2;
                                                            }
                                                            c44721xp.A07 = obj3;
                                                            long j8 = c1ye.A00;
                                                            if (Systrace.A0F(j8)) {
                                                                C0CT.A00(j8, -1763805368);
                                                            }
                                                        } finally {
                                                            th = th;
                                                            j = c1ye.A00;
                                                            if (!Systrace.A0F(j)) {
                                                            }
                                                            i2 = -1763805368;
                                                            C0CT.A00(j, i2);
                                                            throw th;
                                                        }
                                                    } catch (Exception e2) {
                                                        c44721xp.A07 = obj2;
                                                        throw e2;
                                                    }
                                                }
                                                if (c44721xp.A07 != obj2) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.inbox.fragment.core.tailfetch.InboxTailFetchScrollListenerImplementation", "onScrollStateChanged");
                                                    InboxTailFetchScrollListenerImplementation inboxTailFetchScrollListenerImplementation = c44721xp.A03;
                                                    if (i == 0) {
                                                        ((C1OI) inboxTailFetchScrollListenerImplementation.A00.A00.get()).A02 = false;
                                                    } else if (i == 1 || i == 2) {
                                                        ((C1OI) inboxTailFetchScrollListenerImplementation.A00.A00.get()).A02 = true;
                                                    }
                                                    long j9 = c1ye.A00;
                                                    if (Systrace.A0F(j9)) {
                                                        C0CT.A00(j9, 820237276);
                                                    }
                                                }
                                                c1ye.A00();
                                                c44701xn.A00 = i;
                                                return;
                                            } catch (Exception e3) {
                                                c44721xp.A05 = obj2;
                                                throw e3;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i2 = -1763805368;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i2 = -1763805368;
                                        C0CT.A00(j, i2);
                                        throw th;
                                    }
                                } catch (Exception e4) {
                                    c44721xp.A06 = obj2;
                                    throw e4;
                                }
                            }
                            if (c44721xp.A06 != obj2) {
                            }
                            if (c44721xp.A05 == null) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (!zA0F) {
                                throw th;
                            }
                            i2 = 820237276;
                        }
                    } catch (Exception e5) {
                        c44721xp.A04 = C1Y5.A03;
                        throw e5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i2 = -1763805368;
                    C0CT.A00(j, i2);
                    throw th;
                }
            } else {
                obj = c44721xp.A04;
                obj2 = C1Y5.A03;
                if (obj != obj2) {
                }
                if (c44721xp.A06 != null) {
                }
            }
            C0CT.A00(j, i2);
            throw th;
        } catch (Throwable th5) {
            c1ye.A00();
            throw th5;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        C24750yX.A0G(recyclerView, 0);
        A00(recyclerView, this, i);
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        C24750yX.A0G(recyclerView, 0);
        C44721xp c44721xp = this.A03.A00.A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c44721xp.A0B;
        c1ye.A05("messaging.inbox.fragment.scrolllistener.FragmentScrollListenerInterfaceSpec", "onScrolled");
        c1ye.A00();
    }
}
