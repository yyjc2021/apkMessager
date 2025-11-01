package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockfacebooknative.BlockUserOnFacebookNativeRowImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockmessagesandcalls.BlockMessagesAndCallsRowImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockpage.BlockPageOnMessengerRowImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.learnmore.LearnMoreRowImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GTD {
    public Context A00;
    public EnumC32520FNw A01;
    public FbUserSession A02;
    public C4EB A03;
    public C49Y A04;
    public C476427v A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C273418w A0L;
    public BlockUserFragment A0M;
    public BlockUserPersistingState A0N;
    public C34212GCs A0O;
    public MigColorScheme A0P;
    public C0K4 A0Q;

    public static final ThreadKey A00(GTD gtd) {
        BlockUserPersistingState blockUserPersistingState = gtd.A0N;
        if (blockUserPersistingState == null) {
            C24750yX.A0O("state");
            throw C0RU.createAndThrow();
        }
        ThreadSummary threadSummary = blockUserPersistingState.A01;
        if (threadSummary != null) {
            return threadSummary.A0i;
        }
        return null;
    }

    public static final C31762EsC A01(GTD gtd, boolean z) {
        BlockUserPersistingState blockUserPersistingState = gtd.A0N;
        String str = "state";
        if (blockUserPersistingState != null) {
            String str2 = blockUserPersistingState.A04.f3830id;
            C24750yX.A0C(str2);
            ThreadKey threadKeyA00 = A00(gtd);
            BlockUserPersistingState blockUserPersistingState2 = gtd.A0N;
            if (blockUserPersistingState2 != null) {
                FNA fnaA00 = blockUserPersistingState2.A00();
                C24750yX.A0C(fnaA00);
                BlockUserPersistingState blockUserPersistingState3 = gtd.A0N;
                if (blockUserPersistingState3 != null) {
                    EnumC32502FMu enumC32502FMuA01 = blockUserPersistingState3.A01();
                    String str3 = blockUserPersistingState3.A06;
                    EnumC32520FNw enumC32520FNw = gtd.A01;
                    if (enumC32520FNw != null) {
                        return new C31762EsC(enumC32520FNw, threadKeyA00, fnaA00, enumC32502FMuA01, A05(gtd), str2, str3, C18O.A0e(), z);
                    }
                    str = "sourceType";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static BlockUserFragment A02(GTD gtd) {
        return (BlockUserFragment) Optional.fromNullable(gtd.A0M).get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x027f A[Catch: all -> 0x0aeb, TRY_LEAVE, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0424 A[Catch: all -> 0x0aeb, TRY_LEAVE, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x044e A[PHI: r9
      0x044e: PHI (r9v8 boolean) = (r9v7 boolean), (r9v10 boolean) binds: [B:198:0x0446, B:200:0x044c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0520 A[Catch: all -> 0x0aeb, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0526 A[Catch: all -> 0x0aeb, TRY_LEAVE, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05d3 A[Catch: Exception -> 0x0aa7, all -> 0x0aa9, TryCatch #10 {Exception -> 0x0aa7, blocks: (B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588), top: B:510:0x052e, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05e4 A[Catch: Exception -> 0x0aa7, all -> 0x0aa9, TryCatch #10 {Exception -> 0x0aa7, blocks: (B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588), top: B:510:0x052e, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0606 A[Catch: all -> 0x0aeb, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x060c A[Catch: all -> 0x0aeb, TRY_LEAVE, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x064b A[PHI: r24
      0x064b: PHI (r24v6 boolean) = (r24v3 boolean), (r24v7 boolean) binds: [B:302:0x0648, B:298:0x063e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x07c4 A[PHI: r29
      0x07c4: PHI (r29v3 boolean) = (r29v1 boolean), (r29v4 boolean) binds: [B:351:0x07c2, B:349:0x07be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x07e3 A[Catch: all -> 0x0aeb, TRY_LEAVE, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x08ae A[Catch: all -> 0x0aeb, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x08b4 A[Catch: all -> 0x0aeb, TRY_LEAVE, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x091d A[Catch: Exception -> 0x0abf, all -> 0x0ac1, TryCatch #8 {Exception -> 0x0abf, blocks: (B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937), top: B:506:0x08bc, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0937 A[Catch: Exception -> 0x0abf, all -> 0x0ac1, TryCatch #8 {Exception -> 0x0abf, blocks: (B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937), top: B:506:0x08bc, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x096e A[Catch: all -> 0x0aeb, TRY_LEAVE, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x09a9 A[Catch: all -> 0x0aeb, LOOP:1: B:428:0x099f->B:430:0x09a9, LOOP_END, TRY_LEAVE, TryCatch #5 {all -> 0x0aeb, blocks: (B:62:0x013e, B:64:0x014c, B:111:0x0276, B:462:0x0a9a, B:495:0x0adf, B:496:0x0ae5, B:112:0x0279, B:114:0x027f, B:193:0x041b, B:490:0x0ace, B:194:0x041e, B:196:0x0424, B:248:0x051d, B:493:0x0ad7, B:249:0x0520, B:251:0x0526, B:289:0x0603, B:472:0x0aaa, B:290:0x0606, B:292:0x060c, B:356:0x07da, B:357:0x07dd, B:359:0x07e3, B:394:0x08ab, B:478:0x0ab6, B:395:0x08ae, B:397:0x08b4, B:422:0x0965, B:484:0x0ac2, B:423:0x0968, B:425:0x096e, B:427:0x099c, B:428:0x099f, B:430:0x09a9, B:398:0x08bc, B:400:0x08e7, B:402:0x08ef, B:405:0x08f5, B:413:0x0911, B:415:0x091d, B:417:0x0949, B:421:0x0955, B:416:0x0937, B:482:0x0ac0, B:197:0x042c, B:199:0x0448, B:202:0x044f, B:204:0x045b, B:207:0x0461, B:218:0x048a, B:219:0x0491, B:221:0x049c, B:223:0x04a2, B:226:0x04aa, B:231:0x04be, B:232:0x04c5, B:247:0x050f, B:230:0x04b6, B:236:0x04d8, B:237:0x04df, B:239:0x04f7, B:235:0x04d0, B:213:0x0475, B:217:0x0485, B:466:0x0aa4, B:252:0x052e, B:254:0x054e, B:256:0x0554, B:258:0x055c, B:261:0x0562, B:274:0x0593, B:277:0x05a7, B:279:0x05d3, B:281:0x05db, B:282:0x05df, B:284:0x05e9, B:288:0x05f1, B:283:0x05e4, B:265:0x0572, B:276:0x059b, B:271:0x0588, B:470:0x0aa8, B:115:0x0287, B:117:0x0298, B:119:0x02a8, B:122:0x02ae, B:138:0x02eb, B:139:0x02f2, B:141:0x0303, B:143:0x030b, B:147:0x0312, B:149:0x0316, B:150:0x032c, B:151:0x0330, B:182:0x03f4, B:184:0x03f8, B:192:0x040b, B:185:0x03fd, B:152:0x0336, B:154:0x0346, B:155:0x0352, B:156:0x036d, B:158:0x0373, B:160:0x037b, B:164:0x0382, B:166:0x0386, B:180:0x03ef, B:167:0x0392, B:168:0x039a, B:170:0x039e, B:171:0x03b0, B:173:0x03b8, B:178:0x03c4, B:179:0x03e2, B:128:0x02c5, B:129:0x02cd, B:131:0x02d3, B:133:0x02db, B:137:0x02e6, B:488:0x0acc, B:293:0x0614, B:295:0x0628, B:297:0x0630, B:306:0x0650, B:308:0x065e, B:311:0x0666, B:318:0x0685, B:323:0x06bc, B:339:0x076a, B:340:0x0771, B:355:0x07ca, B:328:0x06d8, B:330:0x06fd, B:333:0x0716, B:334:0x0720, B:344:0x07b0, B:338:0x075a, B:342:0x077b, B:343:0x078e, B:320:0x0697, B:322:0x06b8, B:321:0x06a6, B:301:0x0644, B:426:0x0976, B:360:0x07eb, B:362:0x0818, B:364:0x081e, B:367:0x082d, B:376:0x0851, B:378:0x085d, B:384:0x0889, B:393:0x089d, B:382:0x0877, B:383:0x0881, B:381:0x086c, B:476:0x0ab4, B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad, B:460:0x0a98), top: B:513:0x013e, inners: #0, #1, #3, #7, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:434:0x09cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01de A[Catch: Exception -> 0x0a97, all -> 0x0a99, TryCatch #4 {Exception -> 0x0a97, blocks: (B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad), top: B:511:0x0154, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x024b A[Catch: Exception -> 0x0a97, all -> 0x0a99, TryCatch #4 {Exception -> 0x0a97, blocks: (B:65:0x0154, B:67:0x0176, B:69:0x0182, B:72:0x018a, B:78:0x019e, B:84:0x01c9, B:95:0x021c, B:96:0x0245, B:98:0x024b, B:100:0x0252, B:110:0x0266, B:103:0x0257, B:87:0x01de, B:89:0x01e2, B:90:0x01e9, B:91:0x01ed, B:93:0x01f1, B:94:0x0205, B:83:0x01ba, B:79:0x01a3, B:82:0x01ad), top: B:511:0x0154, outer: #11 }] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.G4F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.G4F] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C34212GCs A03(GTD gtd, User user, ImmutableMap immutableMap) throws Resources.NotFoundException {
        String strA0l;
        ?? g4f;
        Iterator it;
        ImmutableList immutableListBuild;
        C5DG c5dgA00;
        AnonymousClass576 anonymousClass576A02;
        long j;
        boolean z;
        int i;
        C31762EsC c31762EsC;
        int i2;
        String strA0k;
        int i3;
        CharSequence[] charSequenceArr;
        int i4;
        int i5;
        Object[] objArr;
        String strA1E;
        int i6;
        String strA1E2;
        CharSequence[] charSequenceArr2;
        CharSequence charSequenceA0k;
        String strA1E3;
        int i7;
        Object[] objArr2;
        boolean z2;
        int i8;
        int i9;
        String string;
        CharSequence[] charSequenceArr3;
        C31762EsC c31762EsC2;
        boolean zA0F;
        String strA0k2;
        boolean z3;
        int i10;
        Object[] objArr3;
        CharSequence charSequenceA00;
        int i11;
        Object[] objArr4;
        String strA0k3;
        CharSequence string2;
        boolean z4;
        Enum r3;
        String strA0k4;
        CharSequence[] charSequenceArr4;
        String strA1E4;
        String strA1E5;
        int i12;
        CharSequence[] charSequenceArr5;
        CharSequence string3;
        boolean z5;
        boolean z6;
        ImmutableMap immutableMap2;
        Map mapA10;
        ImmutableMap immutableMapCopyOf = immutableMap;
        if (immutableMap == null) {
            C34212GCs c34212GCs = gtd.A0O;
            if (c34212GCs != null) {
                immutableMap2 = c34212GCs.A02;
                if (immutableMap2 != null && user != null) {
                    mapA10 = C18N.A10();
                    Iterator itA15 = ECH.A15(immutableMap2);
                    while (itA15.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                        if ((user.A02() == (AnonymousClass001.A01(entryA13.getKey()) == 0 ? C2MA.BLOCKED_ON_MESSENGER : C2MA.FULLY_BLOCKED)) != ((C31762EsC) entryA13.getValue()).A08) {
                            mapA10.put(entryA13.getKey(), entryA13.getValue());
                        }
                    }
                }
                immutableMapCopyOf = ImmutableMap.copyOf(mapA10);
                C24750yX.A0C(immutableMapCopyOf);
                gtd.A0D(immutableMap2, immutableMapCopyOf, 0);
                gtd.A0D(immutableMap2, immutableMapCopyOf, 1);
            } else {
                immutableMap2 = null;
            }
            mapA10 = AbstractC34294GGw.A00;
            immutableMapCopyOf = ImmutableMap.copyOf(mapA10);
            C24750yX.A0C(immutableMapCopyOf);
            gtd.A0D(immutableMap2, immutableMapCopyOf, 0);
            gtd.A0D(immutableMap2, immutableMapCopyOf, 1);
        }
        boolean zA0K = C273418w.A0K(gtd.A0C);
        C32968FgF c32968FgF = null;
        Resources resourcesA06 = AbstractC93744aC.A06(gtd.A0F);
        if (!zA0K) {
            BlockUserPersistingState blockUserPersistingState = gtd.A0N;
            if (blockUserPersistingState != null) {
                strA0l = AbstractC93744aC.A0l(resourcesA06, blockUserPersistingState.A06, 2132026188);
            }
            C24750yX.A0O("state");
            throw C0RU.createAndThrow();
        }
        strA0l = resourcesA06.getString(2132034317);
        C24750yX.A0C(strA0l);
        BlockUserPersistingState blockUserPersistingState2 = gtd.A0N;
        if (blockUserPersistingState2 != null) {
            if (blockUserPersistingState2.A0A) {
                FNA fnaA00 = blockUserPersistingState2.A00();
                C24750yX.A0C(fnaA00);
                if (fnaA00 == FNA.A0c || fnaA00 == FNA.A02 || fnaA00 == FNA.A0C || fnaA00 == FNA.A0Z) {
                    z6 = true;
                    c32968FgF = new C32968FgF();
                    c32968FgF.A01 = z6;
                    c32968FgF.A00 = strA0l;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    z6 = false;
                    if (fnaA00 == FNA.A09) {
                    }
                    c32968FgF = new C32968FgF();
                    c32968FgF.A01 = z6;
                    c32968FgF.A00 = strA0l;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            C34212GCs c34212GCs2 = gtd.A0O;
            if (c34212GCs2 != null) {
                G4F g4f2 = new G4F();
                g4f.A01 = c34212GCs2.A01;
                g4f.A00 = c34212GCs2.A00;
                g4f.A02 = c34212GCs2.A02;
                g4f.A04 = c34212GCs2.A04;
                g4f.A03 = c34212GCs2.A03;
                g4f = g4f2;
            } else {
                g4f = new G4F();
            }
            g4f.A03 = strA0l;
            g4f.A00 = c32968FgF;
            if (user == null) {
                immutableListBuild = C18N.A0c();
            } else {
                BlockUserPersistingState blockUserPersistingState3 = gtd.A0N;
                if (blockUserPersistingState3 != null) {
                    FNA fnaA002 = blockUserPersistingState3.A00();
                    C24750yX.A0C(fnaA002);
                    if (A0E(gtd)) {
                        Context context = gtd.A00;
                        if (context == null) {
                            throw AnonymousClass001.A0O();
                        }
                        FbUserSession fbUserSession = gtd.A02;
                        Object objA0D = C273418w.A0D(gtd.A0F);
                        BlockUserPersistingState blockUserPersistingState4 = gtd.A0N;
                        if (blockUserPersistingState4 != null) {
                            C33691Ftt c33691Ftt = (C33691Ftt) C1Y5.A00("com_facebook_messaging_wellbeing_selfremediation_block_plugins_interfaces_blockrow_BlockRowInterfaceSpec", "BlockView", new Object[]{fbUserSession, context, objA0D, user, blockUserPersistingState4.A01, fnaA002, immutableMapCopyOf});
                            C34150G9l c34150G9l = new C34150G9l(gtd, user);
                            GT1 gt1 = c33691Ftt.A00;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = gt1.A06;
                            c1ye.A05("messaging.wellbeing.selfremediation.block.blockrow.BlockRowInterfaceSpec", "getRowData");
                            try {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(GT1.A00(gt1));
                                if (GT1.A05(gt1)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockuser.BlockUserOnMessengerRowImplementation", "getRowData");
                                    try {
                                        try {
                                            Resources resources = gt1.A02;
                                            User user2 = gt1.A0B;
                                            FNA fna = gt1.A07;
                                            ImmutableMap immutableMap3 = gt1.A0C;
                                            C24750yX.A0G(resources, 0);
                                            AbstractC93764aE.A0j(1, user2, fna, immutableMap3);
                                            AbstractC272018e.A05(147494);
                                            C2MA c2maA02 = user2.A02();
                                            boolean z7 = false;
                                            boolean zA1W = C18O.A1W(c2maA02, C2MA.NOT_BLOCKED);
                                            C31762EsC c31762EsC3 = (C31762EsC) immutableMap3.get(0);
                                            if (c31762EsC3 != null) {
                                                boolean z8 = c31762EsC3.A08 == zA1W;
                                                ViewOnClickListenerC34480GaA viewOnClickListenerC34480GaA = new ViewOnClickListenerC34480GaA(6, c34150G9l, zA1W);
                                                if (zA1W) {
                                                    if (z8) {
                                                        i12 = 2132019272;
                                                        strA1E5 = resources.getString(i12);
                                                        C24750yX.A0F(strA1E5);
                                                        ECF.A1Y(strA1E5);
                                                        String strA03 = user2.A0a.A03();
                                                        C24750yX.A0C(strA03);
                                                        C24750yX.A0F(c2maA02);
                                                        if (zA1W) {
                                                            if (fna == FNA.A0C) {
                                                                string3 = resources.getString(2132019300);
                                                            } else if (c2maA02 == C2MA.FULLY_BLOCKED) {
                                                                string3 = resources.getString(2132019304, strA03, ECG.A0x(resources), ECG.A0w(resources));
                                                            } else {
                                                                charSequenceArr5 = new CharSequence[]{ECF.A1E(resources, new Object[]{strA03}, 2132034805), AbstractC93744aC.A0k(resources, 2132034806)};
                                                            }
                                                            C24750yX.A0F(string3);
                                                            if (!z8) {
                                                                C24750yX.A0G(c2maA02, 0);
                                                                if (c2maA02 == C2MA.BLOCKED_ON_MESSENGER) {
                                                                    z5 = fna != FNA.A0C;
                                                                } else if (c2maA02 != C2MA.FULLY_BLOCKED) {
                                                                }
                                                                if (zA1W && !z8) {
                                                                    z7 = true;
                                                                }
                                                                arrayListA0u.add(new GCv(viewOnClickListenerC34480GaA, string3, strA1E5, true, z7, z5));
                                                                C18P.A18(c1ye);
                                                                if (GT1.A03(gt1)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockmessagesandcalls.BlockMessagesAndCallsRowImplementation", "getRowData");
                                                                    try {
                                                                        try {
                                                                            BlockMessagesAndCallsRowImplementation blockMessagesAndCallsRowImplementation = gt1.A09;
                                                                            User user3 = blockMessagesAndCallsRowImplementation.A04;
                                                                            Enum enumA02 = user3.A02();
                                                                            boolean z9 = false;
                                                                            boolean zA1W2 = C18O.A1W(enumA02, C2MA.NOT_BLOCKED);
                                                                            boolean z10 = user3.A2E;
                                                                            C31762EsC c31762EsC4 = (C31762EsC) blockMessagesAndCallsRowImplementation.A05.get(0);
                                                                            if (c31762EsC4 != null) {
                                                                                boolean z11 = c31762EsC4.A08 == zA1W2;
                                                                                ViewOnClickListenerC34480GaA viewOnClickListenerC34480GaA2 = new ViewOnClickListenerC34480GaA(4, c34150G9l, zA1W2);
                                                                                Resources resources2 = blockMessagesAndCallsRowImplementation.A01;
                                                                                if (zA1W2) {
                                                                                    strA0k3 = resources2.getString(z11 ? 2132019272 : 2132019253);
                                                                                    C24750yX.A0F(strA0k3);
                                                                                } else if (z11) {
                                                                                    strA0k3 = AbstractC93744aC.A0k(resources2, 2132034804);
                                                                                } else if (blockMessagesAndCallsRowImplementation.A03 == FNA.A0C) {
                                                                                    int i13 = (AbstractC93764aE.A1G() || blockMessagesAndCallsRowImplementation.A04.A05) ? 2132034793 : 2132019302;
                                                                                    strA0k3 = AbstractC93744aC.A0k(resources2, i13);
                                                                                }
                                                                                ECF.A1Y(strA0k3);
                                                                                String strA032 = user3.A0a.A03();
                                                                                C24750yX.A0C(strA032);
                                                                                C24750yX.A0F(enumA02);
                                                                                if (zA1W2) {
                                                                                    boolean z12 = AbstractC93764aE.A1G() || blockMessagesAndCallsRowImplementation.A04.A05;
                                                                                    Resources resources3 = blockMessagesAndCallsRowImplementation.A01;
                                                                                    if (z12) {
                                                                                        strA1E4 = ECF.A1E(resources3, new Object[]{strA032, ECG.A0x(resources3)}, 2132019247);
                                                                                        strA0k4 = AbstractC93744aC.A0k(resources3, 2132019249);
                                                                                    } else {
                                                                                        String strA0k5 = AbstractC93744aC.A0k(resources3, 2132022450);
                                                                                        strA0k4 = AbstractC93744aC.A0k(resources3, 2132019250);
                                                                                        if (z10) {
                                                                                            strA1E4 = ECF.A1E(resources3, new Object[]{strA0k5, strA032}, 2132019245);
                                                                                        } else {
                                                                                            charSequenceArr4 = new CharSequence[]{ECF.A1E(resources3, new Object[]{strA0k5, strA032}, 2132019246), ECF.A1E(resources3, new Object[]{strA0k5, strA032}, 2132019248), strA0k4};
                                                                                            string2 = AbstractC33429FpU.A00(charSequenceArr4);
                                                                                        }
                                                                                    }
                                                                                    charSequenceArr4 = new CharSequence[]{strA1E4, strA0k4};
                                                                                    string2 = AbstractC33429FpU.A00(charSequenceArr4);
                                                                                } else {
                                                                                    if (blockMessagesAndCallsRowImplementation.A03 == FNA.A0C) {
                                                                                        boolean z13 = AbstractC93764aE.A1G() || blockMessagesAndCallsRowImplementation.A04.A05;
                                                                                        Resources resources4 = blockMessagesAndCallsRowImplementation.A01;
                                                                                        string2 = z13 ? resources4.getString(2132034790, strA032) : resources4.getString(2132019300);
                                                                                    } else if (enumA02 == C2MA.FULLY_BLOCKED) {
                                                                                        Resources resources5 = blockMessagesAndCallsRowImplementation.A01;
                                                                                        string2 = ECF.A1E(resources5, new Object[]{strA032, ECG.A0w(resources5)}, 2132019301);
                                                                                    } else {
                                                                                        User user4 = blockMessagesAndCallsRowImplementation.A04;
                                                                                        if (AbstractC93764aE.A1G() || user4.A05) {
                                                                                            string2 = blockMessagesAndCallsRowImplementation.A01.getString(2132034790, strA032);
                                                                                        } else {
                                                                                            int i14 = z10 ? 2132034787 : 2132034788;
                                                                                            Resources resources6 = blockMessagesAndCallsRowImplementation.A01;
                                                                                            string2 = AbstractC33429FpU.A00(ECF.A1E(resources6, new Object[]{ECG.A0w(resources6), strA032}, i14), AbstractC93744aC.A0k(resources6, 2132034806));
                                                                                        }
                                                                                    }
                                                                                    C24750yX.A0F(string2);
                                                                                }
                                                                                if (z11) {
                                                                                    z4 = false;
                                                                                    if (zA1W2 && !z11) {
                                                                                        z9 = true;
                                                                                    }
                                                                                    arrayListA0u.add(new GCv(viewOnClickListenerC34480GaA2, string2, strA0k3, true, z9, z4));
                                                                                    C18P.A18(c1ye);
                                                                                } else {
                                                                                    if (enumA02 == C2MA.BLOCKED_ON_MESSENGER) {
                                                                                        enumA02 = blockMessagesAndCallsRowImplementation.A03;
                                                                                        r3 = FNA.A0C;
                                                                                    } else {
                                                                                        r3 = C2MA.FULLY_BLOCKED;
                                                                                    }
                                                                                    z4 = true;
                                                                                    if (enumA02 == r3) {
                                                                                    }
                                                                                    if (zA1W2) {
                                                                                        z9 = true;
                                                                                    }
                                                                                    arrayListA0u.add(new GCv(viewOnClickListenerC34480GaA2, string2, strA0k3, true, z9, z4));
                                                                                    C18P.A18(c1ye);
                                                                                }
                                                                            }
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                                throw th;
                                                                            }
                                                                            C0CT.A00(j, 820237276);
                                                                            throw th;
                                                                        }
                                                                    } catch (Exception e) {
                                                                        throw e;
                                                                    }
                                                                }
                                                                if (!GT1.A02(gt1)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockiguser.BlockIGUserOnMessengerRowImplementation", "getRowData");
                                                                    try {
                                                                        try {
                                                                            Resources resources7 = gt1.A02;
                                                                            User user5 = gt1.A0B;
                                                                            FNA fna2 = gt1.A07;
                                                                            ImmutableMap immutableMap4 = gt1.A0C;
                                                                            boolean zA1a = AbstractC22361AkM.A1a(resources7, user5, fna2);
                                                                            C24750yX.A0G(immutableMap4, 3);
                                                                            boolean z14 = false;
                                                                            boolean z15 = true;
                                                                            if (user5.A02() != C2MA.NOT_BLOCKED) {
                                                                                z15 = false;
                                                                                boolean z16 = fna2 != FNA.A0C;
                                                                                C31762EsC c31762EsC5 = (C31762EsC) immutableMap4.get(0);
                                                                                if (c31762EsC5 != null) {
                                                                                    boolean z17 = c31762EsC5.A08 == z15;
                                                                                    ViewOnClickListenerC34480GaA viewOnClickListenerC34480GaA3 = new ViewOnClickListenerC34480GaA(3, c34150G9l, z15);
                                                                                    if (z15) {
                                                                                        strA0k2 = resources7.getString(z17 ? 2132019272 : 2132019253);
                                                                                        C24750yX.A0F(strA0k2);
                                                                                    } else if (z17) {
                                                                                        strA0k2 = AbstractC93744aC.A0k(resources7, 2132034804);
                                                                                    } else {
                                                                                        strA0k2 = AbstractC93744aC.A0k(resources7, z16 ? 2132034793 : 2132019302);
                                                                                    }
                                                                                    ECF.A1Y(strA0k2);
                                                                                    String str = user5.A1S;
                                                                                    String str2 = user5.A0a.displayName;
                                                                                    if (str2 == null || str2.length() == 0) {
                                                                                        z3 = false;
                                                                                        String strA0k6 = AbstractC93744aC.A0k(resources7, 2132022450);
                                                                                        if (z15) {
                                                                                            if (z3) {
                                                                                                i10 = 2132034791;
                                                                                                objArr3 = new Object[]{strA0k6, str2, str};
                                                                                            } else {
                                                                                                i10 = 2132034792;
                                                                                                objArr3 = new Object[]{strA0k6, str};
                                                                                            }
                                                                                            String string4 = resources7.getString(i10, objArr3);
                                                                                            C24750yX.A0F(string4);
                                                                                            charSequenceA00 = AbstractC33429FpU.A00(string4, AbstractC93744aC.A0k(resources7, 2132034789));
                                                                                            if (!z16) {
                                                                                                charSequenceA00 = resources7.getString(2132019300);
                                                                                                C24750yX.A0F(charSequenceA00);
                                                                                            }
                                                                                        } else {
                                                                                            if (z3) {
                                                                                                i11 = 2132019251;
                                                                                                objArr4 = new Object[]{strA0k6, str2, str};
                                                                                            } else {
                                                                                                i11 = 2132019252;
                                                                                                objArr4 = new Object[]{strA0k6, str};
                                                                                            }
                                                                                            charSequenceA00 = resources7.getString(i11, objArr4);
                                                                                            C24750yX.A0F(charSequenceA00);
                                                                                        }
                                                                                        if (z17) {
                                                                                            boolean z18 = z16;
                                                                                            if (z15 && !z17) {
                                                                                                z14 = true;
                                                                                            }
                                                                                            arrayListA0u.add(new GCv(viewOnClickListenerC34480GaA3, charSequenceA00, strA0k2, zA1a, z14, z18));
                                                                                            C18P.A18(c1ye);
                                                                                            if (GT1.A04(gt1)) {
                                                                                                if (GT1.A01(gt1)) {
                                                                                                }
                                                                                                if (GT1.A08(gt1)) {
                                                                                                }
                                                                                            } else {
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockpage.BlockPageOnMessengerRowImplementation", "getRowData");
                                                                                                try {
                                                                                                    try {
                                                                                                        FbUserSession fbUserSession2 = gt1.A03;
                                                                                                        Resources resources8 = gt1.A02;
                                                                                                        User user6 = gt1.A0B;
                                                                                                        ImmutableMap immutableMap5 = gt1.A0C;
                                                                                                        C24750yX.A0G(fbUserSession2, 0);
                                                                                                        AbstractC93764aE.A0j(1, resources8, user6, immutableMap5);
                                                                                                        boolean z19 = false;
                                                                                                        boolean zA1W3 = C18O.A1W(user6.A02(), C2MA.NOT_BLOCKED);
                                                                                                        if (!immutableMap5.containsKey(0) || (c31762EsC2 = (C31762EsC) immutableMap5.get(0)) == null) {
                                                                                                            z2 = false;
                                                                                                            ViewOnClickListenerC34480GaA viewOnClickListenerC34480GaA4 = new ViewOnClickListenerC34480GaA(5, c34150G9l, zA1W3);
                                                                                                            if (zA1W3) {
                                                                                                                if (z2) {
                                                                                                                    i9 = 2132034804;
                                                                                                                } else if (AbstractC93754aD.A1Y(BlockPageOnMessengerRowImplementation.A00)) {
                                                                                                                    i9 = 2132034793;
                                                                                                                } else {
                                                                                                                    i8 = 2132034807;
                                                                                                                    string = resources8.getString(i8, ECG.A0x(resources8));
                                                                                                                }
                                                                                                                string = resources8.getString(i9);
                                                                                                            } else {
                                                                                                                if (z2) {
                                                                                                                    i9 = 2132019272;
                                                                                                                } else if (AbstractC93754aD.A1Y(BlockPageOnMessengerRowImplementation.A00)) {
                                                                                                                    i9 = 2132019253;
                                                                                                                } else {
                                                                                                                    i8 = 2132019276;
                                                                                                                    string = resources8.getString(i8, ECG.A0x(resources8));
                                                                                                                }
                                                                                                                string = resources8.getString(i9);
                                                                                                            }
                                                                                                            C24750yX.A0F(string);
                                                                                                            ECF.A1Y(string);
                                                                                                            String strA1E6 = ECF.A1E(resources8, new Object[]{ECG.A0w(resources8)}, 2132019282);
                                                                                                            CharSequence charSequenceA0k2 = AbstractC93744aC.A0k(resources8, 2132019283);
                                                                                                            String strA0k7 = AbstractC93744aC.A0k(resources8, 2132034808);
                                                                                                            String strA0k8 = AbstractC93744aC.A0k(resources8, 2132034809);
                                                                                                            if (zA1W3) {
                                                                                                                charSequenceArr3 = new CharSequence[]{strA0k7, strA0k8};
                                                                                                            } else {
                                                                                                                if (!AbstractC93754aD.A1Y(BlockPageOnMessengerRowImplementation.A00)) {
                                                                                                                    charSequenceArr3 = new CharSequence[]{strA1E6, charSequenceA0k2};
                                                                                                                }
                                                                                                                boolean z20 = !z2;
                                                                                                                if (zA1W3 && !z2) {
                                                                                                                    z19 = true;
                                                                                                                }
                                                                                                                arrayListA0u.add(new GCv(viewOnClickListenerC34480GaA4, charSequenceA0k2, string, true, z19, z20));
                                                                                                                C18P.A18(c1ye);
                                                                                                                if (GT1.A01(gt1)) {
                                                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                                                    c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockfacebooknative.BlockUserOnFacebookNativeRowImplementation", "getRowData");
                                                                                                                    BlockUserOnFacebookNativeRowImplementation blockUserOnFacebookNativeRowImplementation = gt1.A08;
                                                                                                                    User user7 = blockUserOnFacebookNativeRowImplementation.A05;
                                                                                                                    C2MA c2maA022 = user7.A02();
                                                                                                                    C2MA c2ma = C2MA.FULLY_BLOCKED;
                                                                                                                    boolean z21 = false;
                                                                                                                    boolean zA1X = AbstractC93744aC.A1X(c2maA022, c2ma);
                                                                                                                    String strA033 = user7.A0a.A03();
                                                                                                                    if (zA1X) {
                                                                                                                        boolean z22 = true;
                                                                                                                        if (!((C34137G8o) C273418w.A0D(blockUserOnFacebookNativeRowImplementation.A02)).A00(user7)) {
                                                                                                                            z22 = false;
                                                                                                                            boolean z23 = zA1X || blockUserOnFacebookNativeRowImplementation.A04 != FNA.A0C;
                                                                                                                            C31762EsC c31762EsC6 = (C31762EsC) blockUserOnFacebookNativeRowImplementation.A06.get(1);
                                                                                                                            if (c31762EsC6 != null) {
                                                                                                                                boolean z24 = c31762EsC6.A08 == zA1X;
                                                                                                                                ViewOnClickListenerC34480GaA viewOnClickListenerC34480GaA5 = new ViewOnClickListenerC34480GaA(2, c34150G9l, zA1X);
                                                                                                                                C24750yX.A0F(strA033);
                                                                                                                                Resources resources9 = blockUserOnFacebookNativeRowImplementation.A00;
                                                                                                                                if (zA1X) {
                                                                                                                                    i6 = 2132019267;
                                                                                                                                    if (z24) {
                                                                                                                                        i6 = 2132019264;
                                                                                                                                    }
                                                                                                                                } else if (z24) {
                                                                                                                                    i6 = 2132034798;
                                                                                                                                } else {
                                                                                                                                    if (z23) {
                                                                                                                                        i4 = 2132034800;
                                                                                                                                        i5 = 2132022450;
                                                                                                                                        objArr = new Object[]{resources9.getString(2132022450)};
                                                                                                                                    } else {
                                                                                                                                        i4 = 2132026190;
                                                                                                                                        i5 = 2132022450;
                                                                                                                                        objArr = new Object[]{strA033, ECG.A0x(resources9), resources9.getString(2132022450)};
                                                                                                                                    }
                                                                                                                                    strA1E = ECF.A1E(resources9, objArr, i4);
                                                                                                                                    FbUserSession fbUserSession3 = blockUserOnFacebookNativeRowImplementation.A01;
                                                                                                                                    C24750yX.A0C(c2maA022);
                                                                                                                                    boolean z25 = user7.A28;
                                                                                                                                    C273418w.A0G(blockUserOnFacebookNativeRowImplementation.A03);
                                                                                                                                    boolean zA00 = C182508iO.A00(fbUserSession3);
                                                                                                                                    Resources resources10 = blockUserOnFacebookNativeRowImplementation.A00;
                                                                                                                                    if (c2maA022 == c2ma) {
                                                                                                                                        if (z22) {
                                                                                                                                            i7 = 2132019266;
                                                                                                                                            objArr2 = new Object[]{strA033};
                                                                                                                                            charSequenceA0k = resources10.getString(i7, objArr2);
                                                                                                                                            C24750yX.A0F(charSequenceA0k);
                                                                                                                                        } else if (zA00) {
                                                                                                                                            charSequenceA0k = ECF.A1E(resources10, new Object[]{strA033}, 2132019303);
                                                                                                                                            strA1E3 = ECF.A1E(resources10, new Object[]{strA033}, 2132031517);
                                                                                                                                            if (C18N.A1X(C1CO.A08(), 36317689404207883L)) {
                                                                                                                                                String strA1E7 = ECF.A1E(resources10, new Object[]{strA033}, 2132019307);
                                                                                                                                                String strA1E8 = ECF.A1E(resources10, new Object[]{strA033}, 2132019308);
                                                                                                                                                if (z25) {
                                                                                                                                                    charSequenceA0k = strA1E3;
                                                                                                                                                }
                                                                                                                                                charSequenceA0k = AbstractC33429FpU.A00(charSequenceA0k, strA1E7, strA1E8);
                                                                                                                                            } else if (z25) {
                                                                                                                                                charSequenceA0k = strA1E3;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            String strA1E9 = ECF.A1E(resources10, new Object[]{strA033, resources10.getString(i5)}, 2132019265);
                                                                                                                                            strA1E2 = ECF.A1E(resources10, new Object[]{strA033, resources10.getString(2132026101)}, 2132018569);
                                                                                                                                            String strA1E10 = ECF.A1E(resources10, new Object[]{strA033, resources10.getString(2132026101)}, 2132031516);
                                                                                                                                            charSequenceArr2 = new CharSequence[2];
                                                                                                                                            charSequenceArr2[0] = strA1E9;
                                                                                                                                            if (z25) {
                                                                                                                                                strA1E2 = strA1E10;
                                                                                                                                            }
                                                                                                                                            charSequenceArr2[1] = strA1E2;
                                                                                                                                            charSequenceA0k = AbstractC33429FpU.A00(charSequenceArr2);
                                                                                                                                        }
                                                                                                                                    } else if (!z23) {
                                                                                                                                        i7 = 2132026189;
                                                                                                                                        objArr2 = new Object[]{strA033, ECG.A0x(resources10), resources10.getString(i5)};
                                                                                                                                        charSequenceA0k = resources10.getString(i7, objArr2);
                                                                                                                                        C24750yX.A0F(charSequenceA0k);
                                                                                                                                    } else if (zA00) {
                                                                                                                                        charSequenceA0k = AbstractC93744aC.A0k(resources10, 2132018572);
                                                                                                                                        strA1E3 = ECF.A1E(resources10, new Object[]{strA033}, 2132031517);
                                                                                                                                        if (z25) {
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        String strA1E11 = ECF.A1E(resources10, new Object[]{strA033, resources10.getString(i5)}, 2132034799);
                                                                                                                                        strA1E2 = ECF.A1E(resources10, new Object[]{strA033, ECG.A0x(resources10)}, 2132018571);
                                                                                                                                        charSequenceArr2 = new CharSequence[2];
                                                                                                                                        charSequenceArr2[0] = strA1E11;
                                                                                                                                        charSequenceArr2[1] = strA1E2;
                                                                                                                                        charSequenceA0k = AbstractC33429FpU.A00(charSequenceArr2);
                                                                                                                                    }
                                                                                                                                    if (z24) {
                                                                                                                                        boolean z26 = true;
                                                                                                                                        if (!z23) {
                                                                                                                                            z26 = false;
                                                                                                                                            if (!z24) {
                                                                                                                                                if (zA1X && !z22) {
                                                                                                                                                    z21 = true;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            arrayListA0u.add(new GCv(viewOnClickListenerC34480GaA5, charSequenceA0k, strA1E, true, z21, z26));
                                                                                                                                            C18P.A18(c1ye);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                i5 = 2132022450;
                                                                                                                                strA1E = ECF.A1E(resources9, new Object[]{resources9.getString(2132022450)}, i6);
                                                                                                                                FbUserSession fbUserSession32 = blockUserOnFacebookNativeRowImplementation.A01;
                                                                                                                                C24750yX.A0C(c2maA022);
                                                                                                                                boolean z252 = user7.A28;
                                                                                                                                C273418w.A0G(blockUserOnFacebookNativeRowImplementation.A03);
                                                                                                                                boolean zA002 = C182508iO.A00(fbUserSession32);
                                                                                                                                Resources resources102 = blockUserOnFacebookNativeRowImplementation.A00;
                                                                                                                                if (c2maA022 == c2ma) {
                                                                                                                                }
                                                                                                                                if (z24) {
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                if (GT1.A08(gt1)) {
                                                                                                                    if (GT1.A07(gt1)) {
                                                                                                                    }
                                                                                                                    if (GT1.A06(gt1)) {
                                                                                                                    }
                                                                                                                    while (arrayListA0u.size() < GT1.A00(gt1)) {
                                                                                                                    }
                                                                                                                    c1ye.A00();
                                                                                                                    AbstractC272018e.A05(100201);
                                                                                                                    MigColorScheme migColorScheme = gtd.A0P;
                                                                                                                    ImmutableList.Builder builderA0j = ECG.A0j(migColorScheme, 1);
                                                                                                                    it = arrayListA0u.iterator();
                                                                                                                    while (it.hasNext()) {
                                                                                                                    }
                                                                                                                    immutableListBuild = builderA0j.build();
                                                                                                                } else {
                                                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                                                    c1ye.A04("messaging.wellbeing.selfremediation.block.core.pageblockusermessagesandcalls.PageBlockUserMessagesAndCallsRowImplementation", "getRowData");
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            FbUserSession fbUserSession4 = gt1.A03;
                                                                                                                            Resources resources11 = gt1.A02;
                                                                                                                            User user8 = gt1.A0B;
                                                                                                                            ImmutableMap immutableMap6 = gt1.A0C;
                                                                                                                            ThreadSummary threadSummary = gt1.A05;
                                                                                                                            C24750yX.A0G(fbUserSession4, 0);
                                                                                                                            AbstractC93764aE.A0j(1, resources11, user8, immutableMap6);
                                                                                                                            C273418w c273418wA00 = C273518x.A00(100600);
                                                                                                                            boolean zA003 = AbstractC33212Flo.A00(threadSummary, user8);
                                                                                                                            boolean z27 = false;
                                                                                                                            boolean zA1W4 = C18O.A1W(user8.A02(), C2MA.NOT_BLOCKED);
                                                                                                                            if (immutableMap6.containsKey(0)) {
                                                                                                                                Object obj = immutableMap6.get(0);
                                                                                                                                C24750yX.A0F(obj);
                                                                                                                                boolean z28 = ((C31762EsC) obj).A08 == zA1W4;
                                                                                                                                ViewOnClickListenerC48801NbE viewOnClickListenerC48801NbE = new ViewOnClickListenerC48801NbE(0, fbUserSession4, c273418wA00, c34150G9l, zA1W4);
                                                                                                                                if (!zA1W4 || zA003) {
                                                                                                                                    i2 = 2132034793;
                                                                                                                                    if (z28) {
                                                                                                                                        i2 = 2132034804;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    i2 = 2132019253;
                                                                                                                                    if (z28) {
                                                                                                                                        i2 = 2132019272;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                String string5 = resources11.getString(i2);
                                                                                                                                C24750yX.A0F(string5);
                                                                                                                                ECF.A1Y(string5);
                                                                                                                                if (zA003) {
                                                                                                                                    charSequenceArr = new CharSequence[]{AbstractC93744aC.A0k(resources11, 2132030058)};
                                                                                                                                } else {
                                                                                                                                    if (zA1W4) {
                                                                                                                                        strA0k = AbstractC93744aC.A0k(resources11, 2132030006);
                                                                                                                                        i3 = 2132030007;
                                                                                                                                    } else {
                                                                                                                                        strA0k = AbstractC93744aC.A0k(resources11, 2132030056);
                                                                                                                                        i3 = 2132030057;
                                                                                                                                    }
                                                                                                                                    charSequenceArr = new CharSequence[]{strA0k, AbstractC93744aC.A0k(resources11, i3)};
                                                                                                                                }
                                                                                                                                SpannableStringBuilder spannableStringBuilderA00 = AbstractC33429FpU.A00(charSequenceArr);
                                                                                                                                if (!z28) {
                                                                                                                                    boolean z29 = zA003 ? false : true;
                                                                                                                                    if (zA1W4 && !zA003 && !z28) {
                                                                                                                                        z27 = true;
                                                                                                                                    }
                                                                                                                                    arrayListA0u.add(new GCv(viewOnClickListenerC48801NbE, spannableStringBuilderA00, string5, true, z27, z29));
                                                                                                                                    C18P.A18(c1ye);
                                                                                                                                    if (GT1.A07(gt1)) {
                                                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                                                        c1ye.A04("messaging.wellbeing.selfremediation.block.core.pagebanuser.PageBanUserRowImplementation", "getRowData");
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                FbUserSession fbUserSession5 = gt1.A03;
                                                                                                                                                Resources resources12 = gt1.A02;
                                                                                                                                                User user9 = gt1.A0B;
                                                                                                                                                ImmutableMap immutableMap7 = gt1.A0C;
                                                                                                                                                ThreadSummary threadSummary2 = gt1.A05;
                                                                                                                                                C24750yX.A0G(fbUserSession5, 0);
                                                                                                                                                AbstractC93764aE.A0j(1, resources12, user9, immutableMap7);
                                                                                                                                                C273418w c273418wA002 = C273518x.A00(100600);
                                                                                                                                                boolean zA004 = AbstractC33212Flo.A00(threadSummary2, user9);
                                                                                                                                                boolean z30 = !zA004;
                                                                                                                                                boolean z31 = false;
                                                                                                                                                if (!immutableMap7.containsKey(1) || (c31762EsC = (C31762EsC) immutableMap7.get(1)) == null) {
                                                                                                                                                    z = false;
                                                                                                                                                    GaD gaD = new GaD(25, c273418wA002, c34150G9l, fbUserSession5);
                                                                                                                                                    if (z30) {
                                                                                                                                                        i = 2132030052;
                                                                                                                                                        if (z) {
                                                                                                                                                            i = 2132030049;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        i = 2132030002;
                                                                                                                                                        if (z) {
                                                                                                                                                            i = 2132029998;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    String string6 = resources12.getString(i);
                                                                                                                                                    C24750yX.A0F(string6);
                                                                                                                                                    ECF.A1Y(string6);
                                                                                                                                                    SpannableStringBuilder spannableStringBuilderA002 = AbstractC33429FpU.A00(!z30 ? new CharSequence[]{AbstractC93744aC.A0k(resources12, 2132029999), AbstractC93744aC.A0k(resources12, 2132030000), AbstractC93744aC.A0k(resources12, 2132030001)} : new CharSequence[]{AbstractC93744aC.A0k(resources12, 2132030050), AbstractC93744aC.A0k(resources12, 2132030051)});
                                                                                                                                                    boolean z32 = !z;
                                                                                                                                                    if (!zA004 && !z) {
                                                                                                                                                        z31 = true;
                                                                                                                                                    }
                                                                                                                                                    arrayListA0u.add(new GCv(gaD, spannableStringBuilderA002, string6, true, z31, z32));
                                                                                                                                                    C18P.A18(c1ye);
                                                                                                                                                } else {
                                                                                                                                                    z = true;
                                                                                                                                                    if (c31762EsC.A08 != z30) {
                                                                                                                                                    }
                                                                                                                                                    GaD gaD2 = new GaD(25, c273418wA002, c34150G9l, fbUserSession5);
                                                                                                                                                    if (z30) {
                                                                                                                                                    }
                                                                                                                                                    String string62 = resources12.getString(i);
                                                                                                                                                    C24750yX.A0F(string62);
                                                                                                                                                    ECF.A1Y(string62);
                                                                                                                                                    SpannableStringBuilder spannableStringBuilderA0022 = AbstractC33429FpU.A00(!z30 ? new CharSequence[]{AbstractC93744aC.A0k(resources12, 2132029999), AbstractC93744aC.A0k(resources12, 2132030000), AbstractC93744aC.A0k(resources12, 2132030001)} : new CharSequence[]{AbstractC93744aC.A0k(resources12, 2132030050), AbstractC93744aC.A0k(resources12, 2132030051)});
                                                                                                                                                    boolean z322 = !z;
                                                                                                                                                    if (!zA004) {
                                                                                                                                                        z31 = true;
                                                                                                                                                    }
                                                                                                                                                    arrayListA0u.add(new GCv(gaD2, spannableStringBuilderA0022, string62, true, z31, z322));
                                                                                                                                                    C18P.A18(c1ye);
                                                                                                                                                }
                                                                                                                                            } catch (Exception e2) {
                                                                                                                                                throw e2;
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th2) {
                                                                                                                                            th = th2;
                                                                                                                                            j = c1ye.A00;
                                                                                                                                            if (!Systrace.A0F(j)) {
                                                                                                                                                throw th;
                                                                                                                                            }
                                                                                                                                            C0CT.A00(j, 820237276);
                                                                                                                                            throw th;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    if (GT1.A06(gt1)) {
                                                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                                                        c1ye.A04("messaging.wellbeing.selfremediation.block.core.learnmore.LearnMoreRowImplementation", "getRowData");
                                                                                                                                        LearnMoreRowImplementation learnMoreRowImplementation = gt1.A0A;
                                                                                                                                        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(c34150G9l, 15);
                                                                                                                                        String string7 = learnMoreRowImplementation.A00.getString(2132023200);
                                                                                                                                        ECF.A1Y(string7);
                                                                                                                                        arrayListA0u.add(new GCv(viewOnClickListenerC34509GahA00, null, string7, false, false, true));
                                                                                                                                        C18P.A18(c1ye);
                                                                                                                                    }
                                                                                                                                    while (arrayListA0u.size() < GT1.A00(gt1)) {
                                                                                                                                        arrayListA0u.add(null);
                                                                                                                                    }
                                                                                                                                    c1ye.A00();
                                                                                                                                    AbstractC272018e.A05(100201);
                                                                                                                                    MigColorScheme migColorScheme2 = gtd.A0P;
                                                                                                                                    ImmutableList.Builder builderA0j2 = ECG.A0j(migColorScheme2, 1);
                                                                                                                                    it = arrayListA0u.iterator();
                                                                                                                                    while (it.hasNext()) {
                                                                                                                                        GCv gCv = (GCv) it.next();
                                                                                                                                        boolean z33 = gCv.A05;
                                                                                                                                        CharSequence charSequence = gCv.A02;
                                                                                                                                        C24750yX.A0C(charSequence);
                                                                                                                                        CJ8 cj8 = CJ8.REGULAR;
                                                                                                                                        Integer num = C0RG.A00;
                                                                                                                                        LinkedList linkedListA11 = C18N.A11();
                                                                                                                                        LightColorScheme.A00();
                                                                                                                                        long jA06 = AbstractC165607oQ.A06(charSequence);
                                                                                                                                        if (gCv.A04) {
                                                                                                                                            C5DQ c5dq = new C5DQ();
                                                                                                                                            c5dq.A00 = charSequence;
                                                                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                                            c5dgA00 = c5dq;
                                                                                                                                        } else {
                                                                                                                                            c5dgA00 = AbstractC113435Tt.A00(charSequence);
                                                                                                                                        }
                                                                                                                                        C5DG c5dg = c5dgA00;
                                                                                                                                        if (c5dg == null) {
                                                                                                                                            throw AnonymousClass001.A0O();
                                                                                                                                        }
                                                                                                                                        if (gCv.A03) {
                                                                                                                                            View.OnClickListener onClickListener = gCv.A00;
                                                                                                                                            C24750yX.A0C(onClickListener);
                                                                                                                                            anonymousClass576A02 = z33 ? DAC.A02(EnumC34141dR.A2P, C2JK.SIZE_32, new Gw3(onClickListener, 17), migColorScheme2, charSequence.toString()) : DAC.A04(EnumC34141dR.A2P, C2JK.SIZE_32, migColorScheme2);
                                                                                                                                        } else {
                                                                                                                                            anonymousClass576A02 = null;
                                                                                                                                        }
                                                                                                                                        if (z33) {
                                                                                                                                            View.OnClickListener onClickListener2 = gCv.A00;
                                                                                                                                            C24750yX.A0C(onClickListener2);
                                                                                                                                            linkedListA11.add(C57A.A09.A00(Gv5.A03(onClickListener2, 109), null));
                                                                                                                                        }
                                                                                                                                        InterfaceC163557ke interfaceC163557keA00 = AnonymousClass575.A00(new C1086658n(c5dg, null, null, anonymousClass576A02, cj8, migColorScheme2, null, num, jA06, z33), linkedListA11);
                                                                                                                                        C24750yX.A0C(interfaceC163557keA00);
                                                                                                                                        builderA0j2.add((Object) interfaceC163557keA00);
                                                                                                                                        CharSequence charSequence2 = gCv.A01;
                                                                                                                                        if (charSequence2 != null && charSequence2.length() != 0) {
                                                                                                                                            int i15 = D9Y.A01;
                                                                                                                                            LightColorScheme.A00();
                                                                                                                                            builderA0j2.add((Object) D9Y.A02(migColorScheme2, charSequence2, AbstractC22353AkE.A00(), AbstractC22353AkE.A01(), 0));
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    immutableListBuild = builderA0j2.build();
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } catch (Throwable th3) {
                                                                                                                            th = th3;
                                                                                                                            j = c1ye.A00;
                                                                                                                            if (!Systrace.A0F(j)) {
                                                                                                                                throw th;
                                                                                                                            }
                                                                                                                            C0CT.A00(j, 820237276);
                                                                                                                            throw th;
                                                                                                                        }
                                                                                                                    } catch (Exception e3) {
                                                                                                                        throw e3;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            charSequenceA0k2 = AbstractC33429FpU.A00(charSequenceArr3);
                                                                                                            boolean z202 = !z2;
                                                                                                            if (zA1W3) {
                                                                                                                z19 = true;
                                                                                                            }
                                                                                                            arrayListA0u.add(new GCv(viewOnClickListenerC34480GaA4, charSequenceA0k2, string, true, z19, z202));
                                                                                                            C18P.A18(c1ye);
                                                                                                            if (GT1.A01(gt1)) {
                                                                                                            }
                                                                                                            if (GT1.A08(gt1)) {
                                                                                                            }
                                                                                                        } else {
                                                                                                            z2 = true;
                                                                                                            if (c31762EsC2.A08 != zA1W3) {
                                                                                                            }
                                                                                                            ViewOnClickListenerC34480GaA viewOnClickListenerC34480GaA42 = new ViewOnClickListenerC34480GaA(5, c34150G9l, zA1W3);
                                                                                                            if (zA1W3) {
                                                                                                            }
                                                                                                            C24750yX.A0F(string);
                                                                                                            ECF.A1Y(string);
                                                                                                            String strA1E62 = ECF.A1E(resources8, new Object[]{ECG.A0w(resources8)}, 2132019282);
                                                                                                            CharSequence charSequenceA0k22 = AbstractC93744aC.A0k(resources8, 2132019283);
                                                                                                            String strA0k72 = AbstractC93744aC.A0k(resources8, 2132034808);
                                                                                                            String strA0k82 = AbstractC93744aC.A0k(resources8, 2132034809);
                                                                                                            if (zA1W3) {
                                                                                                            }
                                                                                                            charSequenceA0k22 = AbstractC33429FpU.A00(charSequenceArr3);
                                                                                                            boolean z2022 = !z2;
                                                                                                            if (zA1W3) {
                                                                                                            }
                                                                                                            arrayListA0u.add(new GCv(viewOnClickListenerC34480GaA42, charSequenceA0k22, string, true, z19, z2022));
                                                                                                            C18P.A18(c1ye);
                                                                                                            if (GT1.A01(gt1)) {
                                                                                                            }
                                                                                                            if (GT1.A08(gt1)) {
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (Exception e4) {
                                                                                                        throw e4;
                                                                                                    }
                                                                                                } catch (Throwable th4) {
                                                                                                    th = th4;
                                                                                                    j = c1ye.A00;
                                                                                                    if (!Systrace.A0F(j)) {
                                                                                                        throw th;
                                                                                                    }
                                                                                                    C0CT.A00(j, 820237276);
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        z3 = true;
                                                                                        if (str2.equals(str)) {
                                                                                        }
                                                                                        String strA0k62 = AbstractC93744aC.A0k(resources7, 2132022450);
                                                                                        if (z15) {
                                                                                        }
                                                                                        if (z17) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } catch (Exception e5) {
                                                                            throw e5;
                                                                        }
                                                                    } finally {
                                                                        th = th;
                                                                        if (!zA0F) {
                                                                        }
                                                                        C0CT.A00(j, 820237276);
                                                                        throw th;
                                                                    }
                                                                } else if (GT1.A04(gt1)) {
                                                                }
                                                            }
                                                        } else {
                                                            charSequenceArr5 = new CharSequence[]{ECF.A1E(resources, new Object[]{strA03, ECG.A0w(resources)}, 2132019273), ECF.A1E(resources, new Object[]{strA03}, 2132019274), ECF.A1E(resources, new Object[]{strA03}, 2132019275)};
                                                        }
                                                        string3 = AbstractC33429FpU.A00(charSequenceArr5);
                                                        if (!z8) {
                                                        }
                                                    } else {
                                                        strA1E5 = resources.getString(2132019276, ECG.A0x(resources));
                                                        C24750yX.A0F(strA1E5);
                                                        ECF.A1Y(strA1E5);
                                                        String strA034 = user2.A0a.A03();
                                                        C24750yX.A0C(strA034);
                                                        C24750yX.A0F(c2maA02);
                                                        if (zA1W) {
                                                        }
                                                        string3 = AbstractC33429FpU.A00(charSequenceArr5);
                                                        if (!z8) {
                                                        }
                                                    }
                                                } else if (z8) {
                                                    i12 = 2132034804;
                                                    strA1E5 = resources.getString(i12);
                                                    C24750yX.A0F(strA1E5);
                                                    ECF.A1Y(strA1E5);
                                                    String strA0342 = user2.A0a.A03();
                                                    C24750yX.A0C(strA0342);
                                                    C24750yX.A0F(c2maA02);
                                                    if (zA1W) {
                                                    }
                                                    string3 = AbstractC33429FpU.A00(charSequenceArr5);
                                                    if (!z8) {
                                                    }
                                                } else {
                                                    strA1E5 = ECF.A1E(resources, new Object[]{ECG.A0x(resources)}, fna == FNA.A0C ? 2132019305 : 2132034807);
                                                    C24750yX.A0F(strA1E5);
                                                    ECF.A1Y(strA1E5);
                                                    String strA03422 = user2.A0a.A03();
                                                    C24750yX.A0C(strA03422);
                                                    C24750yX.A0F(c2maA02);
                                                    if (zA1W) {
                                                    }
                                                    string3 = AbstractC33429FpU.A00(charSequenceArr5);
                                                    if (!z8) {
                                                    }
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    } catch (Exception e6) {
                                        throw e6;
                                    }
                                } else {
                                    if (GT1.A03(gt1)) {
                                    }
                                    if (!GT1.A02(gt1)) {
                                    }
                                }
                            } catch (Throwable th6) {
                                c1ye.A00();
                                throw th6;
                            }
                        }
                    } else {
                        immutableListBuild = ImmutableList.m410of();
                    }
                    C24750yX.A0C(immutableListBuild);
                }
            }
            g4f.A01 = immutableListBuild;
            g4f.A04 = false;
            g4f.A02 = immutableMapCopyOf;
            return new C34212GCs(g4f);
        }
        C24750yX.A0O("state");
        throw C0RU.createAndThrow();
    }

    public static final User A04(GTD gtd) {
        C48332Ba c48332Ba = (C48332Ba) C273418w.A0D(gtd.A0K);
        BlockUserPersistingState blockUserPersistingState = gtd.A0N;
        if (blockUserPersistingState != null) {
            return c48332Ba.A00(blockUserPersistingState.A04);
        }
        C24750yX.A0O("state");
        throw C0RU.createAndThrow();
    }

    public static final Long A05(GTD gtd) {
        BlockUserPersistingState blockUserPersistingState = gtd.A0N;
        if (blockUserPersistingState == null) {
            C24750yX.A0O("state");
            throw C0RU.createAndThrow();
        }
        ThreadSummary threadSummary = blockUserPersistingState.A01;
        if (threadSummary != null) {
            return threadSummary.A1Y;
        }
        return null;
    }

    public static final void A06(GTD gtd) {
        if (A0E(gtd)) {
            FTS fts = (FTS) AbstractC29061Hl.A04(gtd.A00, gtd.A02, 100597);
            ThreadKey threadKeyA00 = A00(gtd);
            BlockUserPersistingState blockUserPersistingState = gtd.A0N;
            if (blockUserPersistingState == null) {
                C24750yX.A0O("state");
                throw C0RU.createAndThrow();
            }
            ThreadSummary threadSummary = blockUserPersistingState.A01;
            C145146q2 c145146q2 = (C145146q2) C273418w.A0D(fts.A00);
            C145146q2.A01(c145146q2, threadKeyA00, threadSummary, c145146q2.A01, ImmutableList.m410of(), 5, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(GTD gtd, C34212GCs c34212GCs) {
        C30379EKm c30379EKm;
        boolean z;
        Gw3 gw3;
        FbUserSession fbUserSession;
        String str;
        InterfaceC30151EAl interfaceC30151EAl;
        if (A0E(gtd)) {
            gtd.A0O = c34212GCs;
            BlockUserFragment blockUserFragmentA02 = A02(gtd);
            LithoView lithoView = blockUserFragmentA02.A01;
            if (lithoView == null) {
                throw AnonymousClass001.A0O();
            }
            if (!blockUserFragmentA02.mShowsDialog && (interfaceC30151EAl = blockUserFragmentA02.A05) != null) {
                interfaceC30151EAl.CrA(c34212GCs.A03);
                InterfaceC30151EAl interfaceC30151EAl2 = blockUserFragmentA02.A05;
                if (interfaceC30151EAl2 != null) {
                    interfaceC30151EAl2.D4c(false);
                }
            }
            if (c34212GCs.A00 != null) {
                c30379EKm = new C30379EKm(blockUserFragmentA02, 35);
                GTD gtd2 = blockUserFragmentA02.A0A;
                if (gtd2 == null) {
                    str = "blockUserPresenter";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                BlockUserPersistingState blockUserPersistingState = gtd2.A0N;
                if (blockUserPersistingState != null && blockUserPersistingState.A00() == FNA.A02) {
                    z = true;
                    gw3 = new Gw3(blockUserFragmentA02, 13);
                }
                fbUserSession = blockUserFragmentA02.A00;
                if (fbUserSession != null) {
                    str = "fbUserSession";
                } else {
                    MigColorScheme migColorScheme = blockUserFragmentA02.A0B;
                    if (migColorScheme != null) {
                        C28262DSi c28262DSi = c30379EKm != null ? new C28262DSi((Function0) c30379EKm, 14) : null;
                        C31940Ew6 c31940Ew6 = new C31940Ew6();
                        c31940Ew6.A00 = fbUserSession;
                        c31940Ew6.A01 = c34212GCs;
                        c31940Ew6.A05 = true;
                        c31940Ew6.A06 = z;
                        c31940Ew6.A04 = c28262DSi;
                        c31940Ew6.A02 = gw3;
                        c31940Ew6.A03 = migColorScheme;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ECI.A1N(c31940Ew6, lithoView.A0A, lithoView);
                        return;
                    }
                    str = "colorScheme";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            c30379EKm = null;
            z = false;
            gw3 = null;
            fbUserSession = blockUserFragmentA02.A00;
            if (fbUserSession != null) {
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A08(GTD gtd, ImmutableMap immutableMap) {
        if (A0E(gtd)) {
            Context context = gtd.A00;
            if (context == null) {
                throw AnonymousClass001.A0O();
            }
            C30299EHe c30299EHe = (C30299EHe) AbstractC272018e.A07(context, 66697);
            BlockUserPersistingState blockUserPersistingState = gtd.A0N;
            if (blockUserPersistingState == null) {
                C24750yX.A0O("state");
                throw C0RU.createAndThrow();
            }
            UserKey userKey = blockUserPersistingState.A04;
            C24750yX.A0C(userKey);
            LiveData liveDataA00 = c30299EHe.A00(userKey);
            liveDataA00.observeForever(new C34560GbX(6, liveDataA00, immutableMap, gtd));
        }
    }

    public static final void A09(GTD gtd, Integer num) {
        FbUserSession fbUserSession;
        Long lValueOf;
        List listA0u;
        int i;
        HashMap mapA0D;
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        ThreadKey threadKey;
        BlockUserPersistingState blockUserPersistingState = gtd.A0N;
        if (blockUserPersistingState != null) {
            if (!C2TH.A08(blockUserPersistingState.A01)) {
                return;
            }
            C272118f.A01(100340);
            BlockUserPersistingState blockUserPersistingState2 = gtd.A0N;
            if (blockUserPersistingState2 != null) {
                ThreadSummary threadSummary = blockUserPersistingState2.A01;
                long jA0w = 0;
                if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                    jA0w = threadKey.A0w();
                }
                C113355Tl c113355Tl = (C113355Tl) C273418w.A0D(gtd.A0A);
                BlockUserPersistingState blockUserPersistingState3 = gtd.A0N;
                if (blockUserPersistingState3 != null) {
                    boolean zA09 = c113355Tl.A09(blockUserPersistingState3.A01);
                    BlockUserPersistingState blockUserPersistingState4 = gtd.A0N;
                    if (blockUserPersistingState4 != null) {
                        long jA09 = AbstractC93734aB.A09(blockUserPersistingState4.A04.f3830id);
                        switch (num.intValue()) {
                            case 0:
                                fbUserSession = gtd.A02;
                                lValueOf = Long.valueOf(jA0w);
                                C24750yX.A0G(fbUserSession, 0);
                                listA0u = AbstractC22360AkL.A0u(jA09);
                                i = 1;
                                mapA0D = ECL.A0D(zA09);
                                str = null;
                                i2 = 6;
                                i3 = 2;
                                i5 = 3;
                                i4 = 14;
                                break;
                            case 1:
                                fbUserSession = gtd.A02;
                                lValueOf = Long.valueOf(jA0w);
                                C24750yX.A0G(fbUserSession, 0);
                                listA0u = AbstractC22360AkL.A0u(jA09);
                                i3 = 1;
                                mapA0D = ECL.A0D(zA09);
                                str = null;
                                i2 = 8;
                                i5 = 12;
                                i4 = 13;
                                i = i3;
                                break;
                            case 2:
                                fbUserSession = gtd.A02;
                                lValueOf = Long.valueOf(jA0w);
                                C24750yX.A0G(fbUserSession, 0);
                                listA0u = AbstractC22360AkL.A0u(jA09);
                                i3 = 1;
                                mapA0D = ECL.A0D(zA09);
                                str = null;
                                i2 = 7;
                                i5 = 12;
                                i4 = 13;
                                i = i3;
                                break;
                            case 3:
                                fbUserSession = gtd.A02;
                                lValueOf = Long.valueOf(jA0w);
                                C24750yX.A0G(fbUserSession, 0);
                                listA0u = AbstractC22360AkL.A0u(jA09);
                                i = 1;
                                mapA0D = ECL.A0D(zA09);
                                str = null;
                                i2 = 3;
                                i3 = 2;
                                i4 = 14;
                                i5 = 3;
                                break;
                            case 4:
                                fbUserSession = gtd.A02;
                                lValueOf = Long.valueOf(jA0w);
                                C24750yX.A0G(fbUserSession, 0);
                                listA0u = AbstractC22360AkL.A0u(jA09);
                                i3 = 1;
                                mapA0D = ECL.A0D(zA09);
                                str = null;
                                i2 = 5;
                                i5 = 12;
                                i4 = 13;
                                i = i3;
                                break;
                            default:
                                fbUserSession = gtd.A02;
                                lValueOf = Long.valueOf(jA0w);
                                C24750yX.A0G(fbUserSession, 0);
                                listA0u = AbstractC22360AkL.A0u(jA09);
                                i3 = 1;
                                mapA0D = ECL.A0D(zA09);
                                str = null;
                                i2 = 4;
                                i5 = 12;
                                i4 = 13;
                                i = i3;
                                break;
                        }
                        C30185ECc.A0A(fbUserSession, lValueOf, str, listA0u, mapA0D, i2, i3, i5, i4, i);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("state");
        throw C0RU.createAndThrow();
    }

    public static final void A0A(GTD gtd, String str, boolean z) {
        C27760D2v.A00((C27760D2v) C273418w.A0D(gtd.A06), "block_on_messenger_failed", z ? "block" : "unblock");
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(gtd.A0E);
        int i = R.attr.accessibilityDataSensitive;
        if (z) {
            i = R.attr.handwritingBoundsOffsetBottom;
        }
        quickPerformanceLoggerA0C.markerEnd(i, (short) 3);
        C34212GCs c34212GCs = gtd.A0O;
        Map map = c34212GCs != null ? c34212GCs.A02 : null;
        if (map == null) {
            map = AbstractC34294GGw.A00;
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (AnonymousClass001.A01(entryA13.getKey()) != 0) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        A08(gtd, ImmutableMap.copyOf((Map) linkedHashMapA10));
        if (A0E(gtd)) {
            if (!C18N.A1X(C180958fI.A00((C180958fI) C273418w.A0D(gtd.A0I)), 36313467451743444L)) {
                AbstractC22355AkG.A1V(ECH.A0e(gtd.A0J), AbstractC93744aC.A0l(AbstractC93744aC.A06(gtd.A0F), str, z ? 2132019232 : 2132034779));
                return;
            }
            BlockUserFragment blockUserFragmentA02 = A02(gtd);
            GQZ gqz = blockUserFragmentA02.A03;
            if (gqz != null) {
                if (blockUserFragmentA02.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                Context contextRequireContext = blockUserFragmentA02.requireContext();
                String strA11 = AbstractC22359AkK.A11((HT1) C273418w.A0D(gqz.A03), str, z ? 2132019232 : 2132034779);
                C273418w.A0G(gqz.A01);
                MigColorScheme migColorScheme = gqz.A04;
                C24750yX.A0I(contextRequireContext, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                c23061AwO.A0J(strA11);
                c23061AwO.A0K(true);
                c23061AwO.A0C(null, R.string.ok);
                gqz.A00 = c23061AwO.A03();
            }
        }
    }

    public static final void A0B(GTD gtd, boolean z) {
        C27760D2v.A00((C27760D2v) C273418w.A0D(gtd.A06), "block_on_messenger_completed", z ? "block" : "unblock");
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(gtd.A0E);
        int i = R.attr.accessibilityDataSensitive;
        if (z) {
            i = R.attr.handwritingBoundsOffsetBottom;
        }
        quickPerformanceLoggerA0C.markerEnd(i, (short) 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0C(GTD gtd, boolean z, boolean z2) {
        GTD gtd2;
        C56332fO c56332fOA0I;
        AbstractC09640Lv erc;
        AbstractC09640Lv erb;
        EU2 eu2A01;
        long jGenerateNewFlowId = AbstractC93744aC.A0O(gtd.A0L).generateNewFlowId(57151977);
        C18O.A1I(AbstractC93744aC.A0O(gtd.A0L), "block_presenter", jGenerateNewFlowId, false);
        AbstractC93744aC.A0O(gtd.A0L).flowAnnotate(jGenerateNewFlowId, "isBlock", z);
        AbstractC93744aC.A0O(gtd.A0L).flowAnnotate(jGenerateNewFlowId, "isRetry", z2);
        if (!A0E(gtd)) {
            AbstractC93744aC.A0O(gtd.A0L).flowEndFail(jGenerateNewFlowId, "no_view", null);
            return;
        }
        BlockUserPersistingState blockUserPersistingState = gtd.A0N;
        if (blockUserPersistingState == null) {
            C24750yX.A0O("state");
        } else {
            if (blockUserPersistingState.A00() == null) {
                throw AnonymousClass001.A0O();
            }
            C27760D2v.A00((C27760D2v) C273418w.A0D(gtd.A06), "block_on_facebook_tapped", z ? "block" : "unblock");
            BlockUserFragment blockUserFragmentA02 = A02(gtd);
            BlockUserPersistingState blockUserPersistingState2 = gtd.A0N;
            if (blockUserPersistingState2 != null) {
                String str = blockUserPersistingState2.A07;
                C24750yX.A0C(str);
                GTX gtx = new GTX(blockUserFragmentA02, 1, jGenerateNewFlowId, z);
                GTX gtx2 = new GTX(blockUserFragmentA02, 0, jGenerateNewFlowId, z);
                String str2 = "fbUserSession";
                GQZ gqz = blockUserFragmentA02.A03;
                if (z) {
                    if (gqz != null) {
                        if (blockUserFragmentA02.A00 != null) {
                            GQZ.A00(blockUserFragmentA02.requireContext(), gtx, gtx2, gqz, AbstractC22359AkK.A11((HT1) C273418w.A0D(gqz.A03), ECG.A0w((HT1) C273418w.A0D(gqz.A03)), 2132019263), AbstractC22359AkK.A11((HT1) C273418w.A0D(gqz.A03), str, 2132019262));
                            gtd2 = blockUserFragmentA02.A0A;
                            if (gtd2 != null) {
                                str2 = "blockUserPresenter";
                            } else {
                                C27760D2v.A00((C27760D2v) C273418w.A0D(gtd2.A06), "block_on_facebook_confirmation_shown", z ? "block" : "unblock");
                                String strA0i = C18P.A0i();
                                BlockUserPersistingState blockUserPersistingState3 = gtd.A0N;
                                if (blockUserPersistingState3 != null) {
                                    long jA09 = AbstractC93734aB.A09(blockUserPersistingState3.A04.f3830id);
                                    str2 = "sourceType";
                                    C34447GSv c34447GSv = (C34447GSv) gtd.A0Q.getValue();
                                    ThreadKey threadKeyA00 = A00(gtd);
                                    BlockUserPersistingState blockUserPersistingState4 = gtd.A0N;
                                    if (z) {
                                        if (blockUserPersistingState4 != null) {
                                            FOX foxA01 = blockUserPersistingState4.A00().A01();
                                            EnumC32520FNw enumC32520FNw = gtd.A01;
                                            if (enumC32520FNw != null) {
                                                Long lA05 = A05(gtd);
                                                c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv.A01), C18M.A00(1505)), 78);
                                                if (C0JZ.A00(c56332fOA0I)) {
                                                    erc = new ER4();
                                                    String strA02 = C34447GSv.A02(erc, threadKeyA00, lA05);
                                                    erb = new ER3();
                                                    ECG.A1E(erb, strA02, jA09);
                                                    eu2A01 = C34447GSv.A01(foxA01, enumC32520FNw, threadKeyA00, c34447GSv, strA0i);
                                                    ECJ.A0u(c56332fOA0I, eu2A01, erc, erb);
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                    } else if (blockUserPersistingState4 != null) {
                                        FOX foxA012 = blockUserPersistingState4.A00().A01();
                                        EnumC32520FNw enumC32520FNw2 = gtd.A01;
                                        if (enumC32520FNw2 != null) {
                                            Long lA052 = A05(gtd);
                                            c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv.A01), C18M.A00(1508)), 82);
                                            if (C0JZ.A00(c56332fOA0I)) {
                                                erc = new ERC();
                                                String strA022 = C34447GSv.A02(erc, threadKeyA00, lA052);
                                                erb = new ERB();
                                                ECG.A1E(erb, strA022, jA09);
                                                eu2A01 = C34447GSv.A01(foxA012, enumC32520FNw2, threadKeyA00, c34447GSv, strA0i);
                                                ECJ.A0u(c56332fOA0I, eu2A01, erc, erb);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                                C24750yX.A0O("state");
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                    C24750yX.A0O("blockDialogManager");
                } else {
                    if (gqz != null) {
                        if (blockUserFragmentA02.A00 != null) {
                            Context contextRequireContext = blockUserFragmentA02.requireContext();
                            String strA11 = AbstractC22359AkK.A11((HT1) C273418w.A0D(gqz.A03), ((HT1) C273418w.A0D(gqz.A03)).getString(2132022450), 2132034797);
                            String strA0t = AbstractC165617oR.A0t((HT1) C273418w.A0D(gqz.A03), str, ((HT1) C273418w.A0D(gqz.A03)).getString(2132022450), 2132034796);
                            C24750yX.A0C(strA0t);
                            GQZ.A01(contextRequireContext, gtx, gtx2, gqz, strA11, strA0t);
                            gtd2 = blockUserFragmentA02.A0A;
                            if (gtd2 != null) {
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                    C24750yX.A0O("blockDialogManager");
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0D(ImmutableMap immutableMap, ImmutableMap immutableMap2, int i) {
        boolean z;
        BlockUserPersistingState blockUserPersistingState;
        BlockUserPersistingState blockUserPersistingState2;
        ThreadKey threadKeyA00;
        C31762EsC c31762EsC;
        boolean z2 = ((immutableMap == null || (c31762EsC = (C31762EsC) immutableMap.get(Integer.valueOf(i))) == null) ? null : Boolean.valueOf(c31762EsC.A08)) == true;
        C31762EsC c31762EsC2 = (C31762EsC) immutableMap2.get(Integer.valueOf(i));
        if (c31762EsC2 != null) {
            z = Boolean.valueOf(c31762EsC2.A08) == true;
        }
        if (!z2 || z) {
            return;
        }
        BlockUserPersistingState blockUserPersistingState3 = this.A0N;
        String str = "state";
        if (blockUserPersistingState3 != null) {
            ThreadSummary threadSummary = blockUserPersistingState3.A01;
            if (threadSummary == null || blockUserPersistingState3.A0B || !A0E(this)) {
                return;
            }
            BlockUserPersistingState blockUserPersistingState4 = this.A0N;
            if (blockUserPersistingState4 != null) {
                FNA fnaA00 = blockUserPersistingState4.A00();
                if (fnaA00 == FNA.A0c || fnaA00 == FNA.A0I) {
                    User userA04 = A04(this);
                    blockUserPersistingState = this.A0N;
                    if (blockUserPersistingState != null) {
                        ThreadSummary threadSummary2 = blockUserPersistingState.A01;
                        Capabilities capabilities = threadSummary2 != null ? threadSummary2.A13 : null;
                        if (userA04 != null && userA04.A0C() && capabilities != null && capabilities.A00(30)) {
                            return;
                        }
                        BlockUserFragment blockUserFragmentA02 = A02(this);
                        BlockUserPersistingState blockUserPersistingState5 = this.A0N;
                        if (blockUserPersistingState5 != null) {
                            String str2 = blockUserPersistingState5.A06;
                            C24750yX.A0C(str2);
                            if (this.A0N != null) {
                                if (blockUserFragmentA02.getContext() == null) {
                                    blockUserPersistingState2 = this.A0N;
                                    if (blockUserPersistingState2 != null) {
                                        this.A0N = new BlockUserPersistingState(blockUserPersistingState2.A00, blockUserPersistingState2.A01, blockUserPersistingState2.A02, blockUserPersistingState2.A03, blockUserPersistingState2.A04, blockUserPersistingState2.A05, blockUserPersistingState2.A06, blockUserPersistingState2.A07, C18N.A0y(blockUserPersistingState2.A08), blockUserPersistingState2.A09, blockUserPersistingState2.A0A, true);
                                        return;
                                    }
                                } else {
                                    C34217GDa c34217GDa = blockUserFragmentA02.A02;
                                    if (c34217GDa == null) {
                                        str = "upsellAfterBlockHandler";
                                    } else {
                                        FbUserSession fbUserSession = blockUserFragmentA02.A00;
                                        if (fbUserSession == null) {
                                            str = "fbUserSession";
                                        } else {
                                            c34217GDa.A03(fbUserSession, blockUserFragmentA02.A0H, str2, null);
                                            blockUserPersistingState2 = this.A0N;
                                            if (blockUserPersistingState2 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (A00(this) == null || (threadKeyA00 = A00(this)) == null || !threadKeyA00.A1C()) {
                        return;
                    }
                    BlockUserPersistingState blockUserPersistingState6 = this.A0N;
                    if (blockUserPersistingState6 != null) {
                        if (blockUserPersistingState6.A00() != FNA.A0E || AbstractC118605iD.A01(threadSummary)) {
                            return;
                        }
                        User userA042 = A04(this);
                        blockUserPersistingState = this.A0N;
                        if (blockUserPersistingState != null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static boolean A0E(GTD gtd) {
        return Optional.fromNullable(gtd.A0M).isPresent();
    }

    public void A0F(boolean z, long j) {
        if (!A0E(this)) {
            AbstractC93744aC.A0O(this.A0L).flowEndFail(j, "no_view", null);
            return;
        }
        C27760D2v.A00((C27760D2v) C273418w.A0D(this.A06), "block_on_messenger_confirmed", z ? "block" : "unblock");
        C31762EsC c31762EsCA01 = A01(this, z);
        User userA04 = A04(this);
        C34212GCs c34212GCs = this.A0O;
        A07(this, A03(this, userA04, ImmutableMap.copyOf(AbstractC34294GGw.A00(c31762EsCA01, c34212GCs != null ? c34212GCs.A02 : null, 0))));
        BlockUserPersistingState blockUserPersistingState = this.A0N;
        if (z) {
            if (blockUserPersistingState != null) {
                String str = blockUserPersistingState.A06;
                C24750yX.A0C(str);
                C273418w.A0C(this.A0E).markerStart(R.attr.handwritingBoundsOffsetBottom);
                ((GLE) C273418w.A0D(this.A0D)).A05(this.A02, c31762EsCA01, new GvY(this, c31762EsCA01.A07, str, j, true));
                A06(this);
                return;
            }
        } else if (blockUserPersistingState != null) {
            String str2 = blockUserPersistingState.A06;
            C24750yX.A0C(str2);
            C273418w.A0C(this.A0E).markerStart(R.attr.accessibilityDataSensitive);
            ((GLE) C273418w.A0D(this.A0D)).A05(this.A02, c31762EsCA01, new GvY(this, c31762EsCA01.A07, str2, j, false));
            return;
        }
        C24750yX.A0O("state");
        throw C0RU.createAndThrow();
    }
}
