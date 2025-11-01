package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.S4t, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56399S4t extends SZ3 {
    public int A00;
    public int A01;
    public int A02;
    public TMA[] A04 = new TMA[16];
    public int[] A03 = new int[16];
    public Object[] A05 = new Object[16];

    public static void A00(TMA tma, C56399S4t c56399S4t, Object obj) {
        c56399S4t.A03(tma);
        AbstractC57377SmH.A00(c56399S4t, obj, 0);
    }

    public final void A01() {
        this.A02 = 0;
        this.A00 = 0;
        C14O.A0O(this.A05, 0, this.A01);
        this.A01 = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[Catch: all -> 0x07fd, TryCatch #2 {all -> 0x07fd, blocks: (B:13:0x0035, B:15:0x003f, B:17:0x004a, B:19:0x004e, B:20:0x0052, B:22:0x0059, B:23:0x005b, B:25:0x006a, B:26:0x0074, B:29:0x007f, B:30:0x0085, B:32:0x0090, B:33:0x0093, B:35:0x009a, B:37:0x00a0, B:39:0x00a8, B:40:0x00b3, B:42:0x00b9, B:44:0x00c3, B:45:0x00d5, B:27:0x0079, B:355:0x07f6, B:356:0x07fc, B:46:0x00dc, B:48:0x00e0, B:50:0x00e9, B:51:0x00fb, B:53:0x0101, B:55:0x0111, B:56:0x011e, B:57:0x0129, B:59:0x012d, B:60:0x0143, B:62:0x0147, B:63:0x0152, B:65:0x0156, B:67:0x016c, B:68:0x0179, B:70:0x017d, B:71:0x0182, B:72:0x018b, B:74:0x018f, B:76:0x01af, B:77:0x01bd, B:79:0x01c5, B:81:0x01da, B:83:0x01e1, B:336:0x079b, B:84:0x01e6, B:86:0x01ea, B:88:0x01ee, B:89:0x01f3, B:91:0x01f7, B:92:0x0207, B:94:0x020b, B:96:0x0210, B:98:0x0227, B:100:0x022b, B:101:0x0241, B:103:0x0245, B:104:0x0255, B:106:0x0259, B:108:0x0270, B:110:0x0291, B:111:0x0296, B:113:0x02a4, B:114:0x02b0, B:116:0x02bb, B:118:0x02bf, B:119:0x02d9, B:121:0x02dd, B:123:0x02e9, B:126:0x02f3, B:128:0x02fe, B:130:0x030d, B:131:0x0310, B:133:0x034d, B:134:0x035e, B:137:0x0375, B:141:0x0388, B:144:0x0392, B:145:0x0398, B:146:0x03a1, B:148:0x03af, B:149:0x03b2, B:151:0x03b8, B:153:0x03be, B:155:0x03c8, B:158:0x03d1, B:159:0x03da, B:161:0x03e3, B:163:0x03ed, B:164:0x03f2, B:166:0x03f8, B:167:0x03fd, B:171:0x0409, B:172:0x040c, B:170:0x0406, B:333:0x0793, B:337:0x079f, B:339:0x07a8, B:174:0x0416, B:176:0x041a, B:187:0x045f, B:188:0x0462, B:190:0x0469, B:191:0x0470, B:193:0x0476, B:194:0x047e, B:197:0x048a, B:199:0x048e, B:201:0x0494, B:203:0x049d, B:260:0x0622, B:204:0x04dd, B:259:0x061d, B:352:0x07eb, B:353:0x07f0, B:350:0x07e6, B:184:0x044c, B:186:0x0450, B:262:0x062b, B:264:0x062f, B:266:0x064e, B:267:0x0653, B:268:0x0664, B:276:0x067f, B:278:0x0683, B:281:0x0689, B:283:0x068d, B:285:0x0698, B:331:0x078b, B:287:0x06a5, B:271:0x066a, B:273:0x066e, B:275:0x067a, B:289:0x06b3, B:291:0x06b7, B:293:0x06bb, B:294:0x06c1, B:296:0x06c5, B:298:0x06c9, B:300:0x06da, B:301:0x06e9, B:341:0x07b8, B:304:0x06f1, B:306:0x06f5, B:308:0x06f9, B:309:0x070a, B:311:0x070e, B:313:0x071f, B:314:0x0730, B:316:0x0734, B:317:0x073f, B:319:0x0743, B:321:0x0753, B:322:0x0760, B:324:0x0765, B:326:0x076d, B:327:0x0772, B:329:0x0783, B:330:0x0787, B:340:0x07ae, B:180:0x0439, B:181:0x0440, B:183:0x0446, B:347:0x07db, B:348:0x07e4, B:205:0x04e1, B:207:0x04fb, B:209:0x0506, B:211:0x0514, B:212:0x0517, B:214:0x051b, B:215:0x051e, B:220:0x055b, B:221:0x0565, B:223:0x056d, B:225:0x0571, B:226:0x0577, B:228:0x057f, B:229:0x0581, B:230:0x0584, B:232:0x0592, B:233:0x0595, B:235:0x059b, B:237:0x05a0, B:239:0x05a9, B:240:0x05bb, B:242:0x05c9, B:244:0x05d0, B:245:0x05da, B:247:0x05e0, B:250:0x05e8, B:252:0x05ef, B:253:0x05f9, B:255:0x0608, B:256:0x060d, B:258:0x061a, B:243:0x05cd), top: B:367:0x0035, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04dd A[Catch: all -> 0x07fd, TRY_LEAVE, TryCatch #2 {all -> 0x07fd, blocks: (B:13:0x0035, B:15:0x003f, B:17:0x004a, B:19:0x004e, B:20:0x0052, B:22:0x0059, B:23:0x005b, B:25:0x006a, B:26:0x0074, B:29:0x007f, B:30:0x0085, B:32:0x0090, B:33:0x0093, B:35:0x009a, B:37:0x00a0, B:39:0x00a8, B:40:0x00b3, B:42:0x00b9, B:44:0x00c3, B:45:0x00d5, B:27:0x0079, B:355:0x07f6, B:356:0x07fc, B:46:0x00dc, B:48:0x00e0, B:50:0x00e9, B:51:0x00fb, B:53:0x0101, B:55:0x0111, B:56:0x011e, B:57:0x0129, B:59:0x012d, B:60:0x0143, B:62:0x0147, B:63:0x0152, B:65:0x0156, B:67:0x016c, B:68:0x0179, B:70:0x017d, B:71:0x0182, B:72:0x018b, B:74:0x018f, B:76:0x01af, B:77:0x01bd, B:79:0x01c5, B:81:0x01da, B:83:0x01e1, B:336:0x079b, B:84:0x01e6, B:86:0x01ea, B:88:0x01ee, B:89:0x01f3, B:91:0x01f7, B:92:0x0207, B:94:0x020b, B:96:0x0210, B:98:0x0227, B:100:0x022b, B:101:0x0241, B:103:0x0245, B:104:0x0255, B:106:0x0259, B:108:0x0270, B:110:0x0291, B:111:0x0296, B:113:0x02a4, B:114:0x02b0, B:116:0x02bb, B:118:0x02bf, B:119:0x02d9, B:121:0x02dd, B:123:0x02e9, B:126:0x02f3, B:128:0x02fe, B:130:0x030d, B:131:0x0310, B:133:0x034d, B:134:0x035e, B:137:0x0375, B:141:0x0388, B:144:0x0392, B:145:0x0398, B:146:0x03a1, B:148:0x03af, B:149:0x03b2, B:151:0x03b8, B:153:0x03be, B:155:0x03c8, B:158:0x03d1, B:159:0x03da, B:161:0x03e3, B:163:0x03ed, B:164:0x03f2, B:166:0x03f8, B:167:0x03fd, B:171:0x0409, B:172:0x040c, B:170:0x0406, B:333:0x0793, B:337:0x079f, B:339:0x07a8, B:174:0x0416, B:176:0x041a, B:187:0x045f, B:188:0x0462, B:190:0x0469, B:191:0x0470, B:193:0x0476, B:194:0x047e, B:197:0x048a, B:199:0x048e, B:201:0x0494, B:203:0x049d, B:260:0x0622, B:204:0x04dd, B:259:0x061d, B:352:0x07eb, B:353:0x07f0, B:350:0x07e6, B:184:0x044c, B:186:0x0450, B:262:0x062b, B:264:0x062f, B:266:0x064e, B:267:0x0653, B:268:0x0664, B:276:0x067f, B:278:0x0683, B:281:0x0689, B:283:0x068d, B:285:0x0698, B:331:0x078b, B:287:0x06a5, B:271:0x066a, B:273:0x066e, B:275:0x067a, B:289:0x06b3, B:291:0x06b7, B:293:0x06bb, B:294:0x06c1, B:296:0x06c5, B:298:0x06c9, B:300:0x06da, B:301:0x06e9, B:341:0x07b8, B:304:0x06f1, B:306:0x06f5, B:308:0x06f9, B:309:0x070a, B:311:0x070e, B:313:0x071f, B:314:0x0730, B:316:0x0734, B:317:0x073f, B:319:0x0743, B:321:0x0753, B:322:0x0760, B:324:0x0765, B:326:0x076d, B:327:0x0772, B:329:0x0783, B:330:0x0787, B:340:0x07ae, B:180:0x0439, B:181:0x0440, B:183:0x0446, B:347:0x07db, B:348:0x07e4, B:205:0x04e1, B:207:0x04fb, B:209:0x0506, B:211:0x0514, B:212:0x0517, B:214:0x051b, B:215:0x051e, B:220:0x055b, B:221:0x0565, B:223:0x056d, B:225:0x0571, B:226:0x0577, B:228:0x057f, B:229:0x0581, B:230:0x0584, B:232:0x0592, B:233:0x0595, B:235:0x059b, B:237:0x05a0, B:239:0x05a9, B:240:0x05bb, B:242:0x05c9, B:244:0x05d0, B:245:0x05da, B:247:0x05e0, B:250:0x05e8, B:252:0x05ef, B:253:0x05f9, B:255:0x0608, B:256:0x060d, B:258:0x061a, B:243:0x05cd), top: B:367:0x0035, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06da A[Catch: all -> 0x07fd, TryCatch #2 {all -> 0x07fd, blocks: (B:13:0x0035, B:15:0x003f, B:17:0x004a, B:19:0x004e, B:20:0x0052, B:22:0x0059, B:23:0x005b, B:25:0x006a, B:26:0x0074, B:29:0x007f, B:30:0x0085, B:32:0x0090, B:33:0x0093, B:35:0x009a, B:37:0x00a0, B:39:0x00a8, B:40:0x00b3, B:42:0x00b9, B:44:0x00c3, B:45:0x00d5, B:27:0x0079, B:355:0x07f6, B:356:0x07fc, B:46:0x00dc, B:48:0x00e0, B:50:0x00e9, B:51:0x00fb, B:53:0x0101, B:55:0x0111, B:56:0x011e, B:57:0x0129, B:59:0x012d, B:60:0x0143, B:62:0x0147, B:63:0x0152, B:65:0x0156, B:67:0x016c, B:68:0x0179, B:70:0x017d, B:71:0x0182, B:72:0x018b, B:74:0x018f, B:76:0x01af, B:77:0x01bd, B:79:0x01c5, B:81:0x01da, B:83:0x01e1, B:336:0x079b, B:84:0x01e6, B:86:0x01ea, B:88:0x01ee, B:89:0x01f3, B:91:0x01f7, B:92:0x0207, B:94:0x020b, B:96:0x0210, B:98:0x0227, B:100:0x022b, B:101:0x0241, B:103:0x0245, B:104:0x0255, B:106:0x0259, B:108:0x0270, B:110:0x0291, B:111:0x0296, B:113:0x02a4, B:114:0x02b0, B:116:0x02bb, B:118:0x02bf, B:119:0x02d9, B:121:0x02dd, B:123:0x02e9, B:126:0x02f3, B:128:0x02fe, B:130:0x030d, B:131:0x0310, B:133:0x034d, B:134:0x035e, B:137:0x0375, B:141:0x0388, B:144:0x0392, B:145:0x0398, B:146:0x03a1, B:148:0x03af, B:149:0x03b2, B:151:0x03b8, B:153:0x03be, B:155:0x03c8, B:158:0x03d1, B:159:0x03da, B:161:0x03e3, B:163:0x03ed, B:164:0x03f2, B:166:0x03f8, B:167:0x03fd, B:171:0x0409, B:172:0x040c, B:170:0x0406, B:333:0x0793, B:337:0x079f, B:339:0x07a8, B:174:0x0416, B:176:0x041a, B:187:0x045f, B:188:0x0462, B:190:0x0469, B:191:0x0470, B:193:0x0476, B:194:0x047e, B:197:0x048a, B:199:0x048e, B:201:0x0494, B:203:0x049d, B:260:0x0622, B:204:0x04dd, B:259:0x061d, B:352:0x07eb, B:353:0x07f0, B:350:0x07e6, B:184:0x044c, B:186:0x0450, B:262:0x062b, B:264:0x062f, B:266:0x064e, B:267:0x0653, B:268:0x0664, B:276:0x067f, B:278:0x0683, B:281:0x0689, B:283:0x068d, B:285:0x0698, B:331:0x078b, B:287:0x06a5, B:271:0x066a, B:273:0x066e, B:275:0x067a, B:289:0x06b3, B:291:0x06b7, B:293:0x06bb, B:294:0x06c1, B:296:0x06c5, B:298:0x06c9, B:300:0x06da, B:301:0x06e9, B:341:0x07b8, B:304:0x06f1, B:306:0x06f5, B:308:0x06f9, B:309:0x070a, B:311:0x070e, B:313:0x071f, B:314:0x0730, B:316:0x0734, B:317:0x073f, B:319:0x0743, B:321:0x0753, B:322:0x0760, B:324:0x0765, B:326:0x076d, B:327:0x0772, B:329:0x0783, B:330:0x0787, B:340:0x07ae, B:180:0x0439, B:181:0x0440, B:183:0x0446, B:347:0x07db, B:348:0x07e4, B:205:0x04e1, B:207:0x04fb, B:209:0x0506, B:211:0x0514, B:212:0x0517, B:214:0x051b, B:215:0x051e, B:220:0x055b, B:221:0x0565, B:223:0x056d, B:225:0x0571, B:226:0x0577, B:228:0x057f, B:229:0x0581, B:230:0x0584, B:232:0x0592, B:233:0x0595, B:235:0x059b, B:237:0x05a0, B:239:0x05a9, B:240:0x05bb, B:242:0x05c9, B:244:0x05d0, B:245:0x05da, B:247:0x05e0, B:250:0x05e8, B:252:0x05ef, B:253:0x05f9, B:255:0x0608, B:256:0x060d, B:258:0x061a, B:243:0x05cd), top: B:367:0x0035, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x080e A[EDGE_INSN: B:385:0x080e->B:361:0x080e BREAK  A[LOOP:0: B:5:0x000f->B:387:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x06e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc A[Catch: all -> 0x07fd, TryCatch #2 {all -> 0x07fd, blocks: (B:13:0x0035, B:15:0x003f, B:17:0x004a, B:19:0x004e, B:20:0x0052, B:22:0x0059, B:23:0x005b, B:25:0x006a, B:26:0x0074, B:29:0x007f, B:30:0x0085, B:32:0x0090, B:33:0x0093, B:35:0x009a, B:37:0x00a0, B:39:0x00a8, B:40:0x00b3, B:42:0x00b9, B:44:0x00c3, B:45:0x00d5, B:27:0x0079, B:355:0x07f6, B:356:0x07fc, B:46:0x00dc, B:48:0x00e0, B:50:0x00e9, B:51:0x00fb, B:53:0x0101, B:55:0x0111, B:56:0x011e, B:57:0x0129, B:59:0x012d, B:60:0x0143, B:62:0x0147, B:63:0x0152, B:65:0x0156, B:67:0x016c, B:68:0x0179, B:70:0x017d, B:71:0x0182, B:72:0x018b, B:74:0x018f, B:76:0x01af, B:77:0x01bd, B:79:0x01c5, B:81:0x01da, B:83:0x01e1, B:336:0x079b, B:84:0x01e6, B:86:0x01ea, B:88:0x01ee, B:89:0x01f3, B:91:0x01f7, B:92:0x0207, B:94:0x020b, B:96:0x0210, B:98:0x0227, B:100:0x022b, B:101:0x0241, B:103:0x0245, B:104:0x0255, B:106:0x0259, B:108:0x0270, B:110:0x0291, B:111:0x0296, B:113:0x02a4, B:114:0x02b0, B:116:0x02bb, B:118:0x02bf, B:119:0x02d9, B:121:0x02dd, B:123:0x02e9, B:126:0x02f3, B:128:0x02fe, B:130:0x030d, B:131:0x0310, B:133:0x034d, B:134:0x035e, B:137:0x0375, B:141:0x0388, B:144:0x0392, B:145:0x0398, B:146:0x03a1, B:148:0x03af, B:149:0x03b2, B:151:0x03b8, B:153:0x03be, B:155:0x03c8, B:158:0x03d1, B:159:0x03da, B:161:0x03e3, B:163:0x03ed, B:164:0x03f2, B:166:0x03f8, B:167:0x03fd, B:171:0x0409, B:172:0x040c, B:170:0x0406, B:333:0x0793, B:337:0x079f, B:339:0x07a8, B:174:0x0416, B:176:0x041a, B:187:0x045f, B:188:0x0462, B:190:0x0469, B:191:0x0470, B:193:0x0476, B:194:0x047e, B:197:0x048a, B:199:0x048e, B:201:0x0494, B:203:0x049d, B:260:0x0622, B:204:0x04dd, B:259:0x061d, B:352:0x07eb, B:353:0x07f0, B:350:0x07e6, B:184:0x044c, B:186:0x0450, B:262:0x062b, B:264:0x062f, B:266:0x064e, B:267:0x0653, B:268:0x0664, B:276:0x067f, B:278:0x0683, B:281:0x0689, B:283:0x068d, B:285:0x0698, B:331:0x078b, B:287:0x06a5, B:271:0x066a, B:273:0x066e, B:275:0x067a, B:289:0x06b3, B:291:0x06b7, B:293:0x06bb, B:294:0x06c1, B:296:0x06c5, B:298:0x06c9, B:300:0x06da, B:301:0x06e9, B:341:0x07b8, B:304:0x06f1, B:306:0x06f5, B:308:0x06f9, B:309:0x070a, B:311:0x070e, B:313:0x071f, B:314:0x0730, B:316:0x0734, B:317:0x073f, B:319:0x0743, B:321:0x0753, B:322:0x0760, B:324:0x0765, B:326:0x076d, B:327:0x0772, B:329:0x0783, B:330:0x0787, B:340:0x07ae, B:180:0x0439, B:181:0x0440, B:183:0x0446, B:347:0x07db, B:348:0x07e4, B:205:0x04e1, B:207:0x04fb, B:209:0x0506, B:211:0x0514, B:212:0x0517, B:214:0x051b, B:215:0x051e, B:220:0x055b, B:221:0x0565, B:223:0x056d, B:225:0x0571, B:226:0x0577, B:228:0x057f, B:229:0x0581, B:230:0x0584, B:232:0x0592, B:233:0x0595, B:235:0x059b, B:237:0x05a0, B:239:0x05a9, B:240:0x05bb, B:242:0x05c9, B:244:0x05d0, B:245:0x05da, B:247:0x05e0, B:250:0x05e8, B:252:0x05ef, B:253:0x05f9, B:255:0x0608, B:256:0x060d, B:258:0x061a, B:243:0x05cd), top: B:367:0x0035, inners: #0, #1 }] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.AbstractCollection, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.TMA[]] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(U5y u5y, UA6 ua6, TWI twi, U7X u7x) {
        C57296Skj c57296Skj;
        int i;
        TWI twi2;
        String strA0C;
        int i2;
        int i3;
        int iA01;
        TsZ tsZ;
        C57296Skj c57296Skj2;
        C17700kr c17700kr;
        C58625TZy c58625TZy;
        int i4;
        int i5;
        int i6;
        ?? r2;
        if (this.A02 != 0) {
            C58391TCr c58391TCr = new C58391TCr(this);
            loop0: do {
                C56399S4t c56399S4t = c58391TCr.A03;
                ?? r22 = c56399S4t.A04;
                ?? r4 = r22[c58391TCr.A02];
                boolean z = r4 instanceof C56383S4c;
                try {
                    if (z) {
                        Object[] objArr = c56399S4t.A05;
                        i = c58391TCr.A01;
                        r2 = objArr;
                    } else if (!(r4 instanceof S4X)) {
                        c57296Skj = null;
                        twi2 = r22;
                        twi2 = twi;
                        if (!(r4 instanceof C56396S4q)) {
                            C58734Tbl c58734Tbl = (C58734Tbl) ((TZZ) u5y).A00;
                            if (c58734Tbl.A0F == null) {
                                throw AnonymousClass001.A0L("onReuse is only expected on attached node");
                            }
                            C58602TZa c58602TZa = c58734Tbl.A0A;
                            if (c58602TZa != null) {
                                C58602TZa.A04(c58602TZa, false);
                            }
                            c58734Tbl.A0N = false;
                            if (c58734Tbl.A0O) {
                                c58734Tbl.A0O = false;
                            } else {
                                C58734Tbl.A0A(c58734Tbl);
                            }
                            int i7 = c58734Tbl.A02;
                            int iAddAndGet = AbstractC58484TIv.A00.addAndGet(1);
                            c58734Tbl.A02 = iAddAndGet;
                            UCE uce = c58734Tbl.A0F;
                            if (uce != null) {
                                C56373S3s c56373S3s = ((AndroidComposeView) uce).A0Q;
                                c56373S3s.A05(i7);
                                c56373S3s.A06(iAddAndGet, c58734Tbl);
                            }
                            TV7 tv7 = c58734Tbl.A0a;
                            for (AbstractC58722TbZ abstractC58722TbZ = tv7.A03; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
                                abstractC58722TbZ.A08();
                            }
                            tv7.A07();
                            if (tv7.A09(8)) {
                                c58734Tbl.A0M();
                            }
                            C58734Tbl.A09(c58734Tbl);
                            UCE uce2 = c58734Tbl.A0F;
                            if (uce2 != null) {
                                AndroidComposeView androidComposeView = (AndroidComposeView) uce2;
                                A8Q a8q = androidComposeView.A0X;
                                if (a8q != null) {
                                    S1G s1g = a8q.A03;
                                    if (s1g.A06(i7)) {
                                        ((C58645TaI) a8q.A04).A00.notifyViewVisibilityChanged(a8q.A01, i7, false);
                                    }
                                    C59567Tsa c59567TsaBCx = c58734Tbl.BCx();
                                    if (c59567TsaBCx != null && c59567TsaBCx.A03.A05(T9h.A04)) {
                                        s1g.A05(c58734Tbl.A02);
                                        ((C58645TaI) a8q.A04).A00.notifyViewVisibilityChanged(a8q.A01, c58734Tbl.A02, true);
                                    }
                                }
                                androidComposeView.A0w.A08(c58734Tbl, true);
                            }
                        } else if (r4 instanceof C56395S4p) {
                            int i8 = c56399S4t.A03[c58391TCr.A00];
                            for (int i9 = 0; i9 < i8; i9++) {
                                TZZ tzz = (TZZ) u5y;
                                ArrayList arrayList = tzz.A02;
                                tzz.A00 = arrayList.remove(ECF.A06(arrayList));
                            }
                        } else if (r4 instanceof C56394S4o) {
                            Object obj = c56399S4t.A05[c58391TCr.A01];
                            int i10 = c56399S4t.A03[c58391TCr.A00];
                            if (obj instanceof TEg) {
                                C58611TZk c58611TZk = (C58611TZk) ua6;
                                c58611TZk.A01.A0E(obj);
                                c58611TZk.A00.A0C(obj);
                            }
                            TMA.A00(ua6, twi2.A0T(twi2.A00, i10, obj));
                        } else if (r4 instanceof C56393S4n) {
                            Object[] objArr2 = c56399S4t.A05;
                            int i11 = c58391TCr.A01;
                            ((Function2) objArr2[i11 + 1]).invoke(((TZZ) u5y).A00, objArr2[i11]);
                        } else if (r4 instanceof C56392S4m) {
                            twi2.A0g(c56399S4t.A05[c58391TCr.A01]);
                        } else if (r4 instanceof C56391S4l) {
                            Object[] objArr3 = c56399S4t.A05;
                            int i12 = c58391TCr.A01;
                            Object obj2 = objArr3[i12];
                            C57296Skj c57296Skj3 = (C57296Skj) objArr3[i12 + 1];
                            int i13 = c56399S4t.A03[c58391TCr.A00];
                            if (obj2 instanceof TEg) {
                                C58611TZk c58611TZk2 = (C58611TZk) ua6;
                                c58611TZk2.A01.A0E(obj2);
                                c58611TZk2.A00.A0C(obj2);
                            }
                            int iA012 = c57296Skj3.A00;
                            if (iA012 < 0) {
                                iA012 += TWI.A01(twi2);
                            }
                            TMA.A00(ua6, twi2.A0T(iA012, i13, obj2));
                        } else {
                            if (r4 instanceof C56390S4k) {
                                int i14 = c56399S4t.A03[c58391TCr.A00];
                                int i15 = twi2.A08;
                                int[] iArr = twi2.A0L;
                                int iA07 = TWI.A07(twi2, iArr, TWI.A03(twi2, i15));
                                int iA04 = TWI.A04(twi2, iArr, i15 + 1);
                                for (int iMax = Math.max(iA07, iA04 - i14); iMax < iA04; iMax++) {
                                    TMA.A00(ua6, twi2.A0M[TWI.A02(twi2, iMax)]);
                                }
                                strA0C = "Check failed";
                                if (C18O.A1T(i14)) {
                                    int i16 = twi2.A08;
                                    int[] iArr2 = twi2.A0L;
                                    int iA072 = TWI.A07(twi2, iArr2, TWI.A03(twi2, i16));
                                    int iA042 = TWI.A04(twi2, iArr2, i16 + 1) - i14;
                                    if (iA042 >= iA072) {
                                        TWI.A0H(twi2, iA042, i14, i16);
                                        int i17 = twi2.A02;
                                        if (i17 >= iA072) {
                                            twi2.A02 = i17 - i14;
                                        }
                                    }
                                }
                                AbstractC11020Sm.A0H(strA0C);
                                throw C0RU.createAndThrow();
                            }
                            if (!(r4 instanceof C56389S4j)) {
                                if (r4 instanceof S4i) {
                                    twi2.A0Y();
                                } else if (r4 instanceof C56388S4h) {
                                    ((C58611TZk) ua6).A07.A0E(c56399S4t.A05[c58391TCr.A01]);
                                } else if (r4 instanceof C56387S4g) {
                                    if (twi2.A06 != 0) {
                                        strA0C = "Cannot reset when inserting";
                                        AbstractC11020Sm.A0H(strA0C);
                                        throw C0RU.createAndThrow();
                                    }
                                    TWI.A09(twi2);
                                    twi2.A00 = 0;
                                    twi2.A01 = TWI.A01(twi2);
                                    twi2.A02 = 0;
                                    twi2.A03 = 0;
                                    twi2.A07 = 0;
                                } else if (r4 instanceof C56386S4f) {
                                    int[] iArr3 = c56399S4t.A03;
                                    int i18 = c58391TCr.A00;
                                    ((C58734Tbl) ((TZZ) u5y).A00).A0V(iArr3[i18], iArr3[i18 + 1]);
                                } else if (r4 instanceof C56385S4e) {
                                    twi2.A0h(new C264615g(ua6, 0), twi2.A00);
                                    twi2.A0X();
                                } else if (r4 instanceof C56384S4d) {
                                    Object obj3 = c56399S4t.A05[c58391TCr.A01];
                                    C58611TZk c58611TZk3 = (C58611TZk) ua6;
                                    c58611TZk3.A01.A0E(obj3);
                                    c58611TZk3.A00.A0C(obj3);
                                } else if (z) {
                                    C57296Skj c57296Skj4 = (C57296Skj) c56399S4t.A05[c58391TCr.A01];
                                    int i19 = c56399S4t.A03[c58391TCr.A00];
                                    TZZ tzz2 = (TZZ) u5y;
                                    ArrayList arrayList2 = tzz2.A02;
                                    Object objRemove = arrayList2.remove(ECF.A06(arrayList2));
                                    tzz2.A00 = objRemove;
                                    int iA013 = c57296Skj4.A00;
                                    if (iA013 < 0) {
                                        iA013 += TWI.A01(twi2);
                                    }
                                    int iA03 = TWI.A03(twi2, iA013);
                                    int[] iArr4 = twi2.A0L;
                                    ((C58734Tbl) objRemove).A0Z((C58734Tbl) (AbstractC56225RyY.A0G(iA03 * 5, iArr4) != 0 ? twi2.A0M[TWI.A02(twi2, TWI.A05(twi2, iArr4, iA03))] : null), i19);
                                } else if (r4 instanceof C56382S4b) {
                                    int[] iArr5 = c56399S4t.A03;
                                    int i20 = c58391TCr.A00;
                                    ((C58734Tbl) ((TZZ) u5y).A00).A0W(iArr5[i20], iArr5[i20 + 1], iArr5[i20 + 2]);
                                } else {
                                    if (r4 instanceof C56381S4a) {
                                        int i21 = c56399S4t.A03[c58391TCr.A00];
                                        if (twi2.A06 == 0) {
                                            strA0C = "Parameter offset is out of bounds";
                                            if (C18O.A1S(i21)) {
                                                if (i21 != 0) {
                                                    int i22 = twi2.A00;
                                                    int i23 = twi2.A08;
                                                    int i24 = twi2.A01;
                                                    int i25 = i22;
                                                    while (true) {
                                                        if (i21 > 0) {
                                                            i25 += twi2.A0L[(TWI.A03(twi2, i25) * 5) + 3];
                                                            if (i25 > i24) {
                                                                break loop0;
                                                            } else {
                                                                i21--;
                                                            }
                                                        } else {
                                                            int[] iArr6 = twi2.A0L;
                                                            int iA032 = TWI.A03(twi2, i25);
                                                            int i26 = iArr6[(iA032 * 5) + 3];
                                                            int iA043 = TWI.A04(twi2, iArr6, i22);
                                                            int iA05 = TWI.A05(twi2, iArr6, iA032);
                                                            int i27 = i25 + i26;
                                                            int iA044 = TWI.A04(twi2, iArr6, i27);
                                                            int i28 = iA044 - iA05;
                                                            TWI.A0E(twi2, i28, Math.max(i22 - 1, 0));
                                                            TWI.A0B(twi2, i26);
                                                            int[] iArr7 = twi2.A0L;
                                                            int iA033 = TWI.A03(twi2, i27) * 5;
                                                            C14O.A0N(iArr7, iArr7, TWI.A03(twi2, i22) * 5, iA033, (i26 * 5) + iA033);
                                                            if (i28 > 0) {
                                                                Object[] objArr4 = twi2.A0M;
                                                                int iA02 = TWI.A02(twi2, iA05 + i28);
                                                                System.arraycopy(objArr4, iA02, objArr4, iA043, TWI.A02(twi2, iA044 + i28) - iA02);
                                                            }
                                                            int i29 = iA05 + i28;
                                                            int i30 = i29 - iA043;
                                                            int i31 = twi2.A0B;
                                                            int i32 = twi2.A09;
                                                            int length = twi2.A0M.length;
                                                            int i33 = twi2.A0A;
                                                            int i34 = i22 + i26;
                                                            for (int i35 = i22; i35 < i34; i35++) {
                                                                int iA034 = TWI.A03(twi2, i35);
                                                                int iA052 = TWI.A05(twi2, iArr7, iA034) - i30;
                                                                int i36 = i31;
                                                                if (i33 < iA034) {
                                                                    i36 = 0;
                                                                }
                                                                if (iA052 > i36) {
                                                                    iA052 = -(((length - i32) - iA052) + 1);
                                                                }
                                                                if (iA052 > i31) {
                                                                    iA052 = -(((length - i32) - iA052) + 1);
                                                                }
                                                                iArr7[(iA034 * 5) + 4] = iA052;
                                                            }
                                                            int i37 = i26 + i27;
                                                            int iA014 = TWI.A01(twi2);
                                                            ArrayList arrayList3 = twi2.A0I;
                                                            int iA00 = AbstractC57374SmE.A00(arrayList3, i27, iA014);
                                                            if (iA00 < 0) {
                                                                iA00 = -(iA00 + 1);
                                                            }
                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                            if (iA00 >= 0) {
                                                                while (iA00 < arrayList3.size()) {
                                                                    C57296Skj c57296Skj5 = (C57296Skj) arrayList3.get(iA00);
                                                                    int iA015 = c57296Skj5.A00;
                                                                    if (iA015 < 0) {
                                                                        iA015 += TWI.A01(twi2);
                                                                    }
                                                                    if (iA015 < i27 || iA015 >= i37) {
                                                                        break;
                                                                    }
                                                                    arrayListA0t.add(c57296Skj5);
                                                                    arrayList3 = twi2.A0I;
                                                                    arrayList3.remove(iA00);
                                                                }
                                                            }
                                                            int i38 = i22 - i27;
                                                            int size = arrayListA0t.size();
                                                            for (int i39 = 0; i39 < size; i39++) {
                                                                C57296Skj c57296Skj6 = (C57296Skj) arrayListA0t.get(i39);
                                                                int iA016 = c57296Skj6.A00;
                                                                if (iA016 < 0) {
                                                                    iA016 += TWI.A01(twi2);
                                                                }
                                                                int i40 = iA016 + i38;
                                                                if (i40 >= twi2.A05) {
                                                                    c57296Skj6.A00 = -(iA014 - i40);
                                                                } else {
                                                                    c57296Skj6.A00 = i40;
                                                                }
                                                                ArrayList arrayList4 = twi2.A0I;
                                                                int iA002 = AbstractC57374SmE.A00(arrayList4, i40, iA014);
                                                                if (iA002 < 0) {
                                                                    iA002 = -(iA002 + 1);
                                                                }
                                                                arrayList4.add(iA002, c57296Skj6);
                                                            }
                                                            if (TWI.A0K(twi2, i27, i26)) {
                                                                strA0C = "Unexpectedly removed anchors";
                                                            } else {
                                                                TWI.A0G(twi2, i23, twi2.A01, i22);
                                                                if (i28 > 0) {
                                                                    TWI.A0H(twi2, i29, i28, i27 - 1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            strA0C = "Cannot move a group while inserting";
                                        }
                                        AbstractC11020Sm.A0H(strA0C);
                                        throw C0RU.createAndThrow();
                                    }
                                    if (r4 instanceof S4Z) {
                                        Object[] objArr5 = c56399S4t.A05;
                                        int i41 = c58391TCr.A01;
                                        tsZ = (TsZ) objArr5[i41 + 1];
                                        c57296Skj2 = (C57296Skj) objArr5[i41];
                                        C56398S4s c56398S4s = (C56398S4s) objArr5[i41 + 2];
                                        TWI twiA01 = tsZ.A01();
                                        if (u7x != null) {
                                            try {
                                                c58625TZy = new C58625TZy(twi2, u7x);
                                            } catch (Throwable th) {
                                                twiA01.A0i(false);
                                                throw th;
                                            }
                                        } else {
                                            c58625TZy = null;
                                        }
                                        if (c56398S4s.A01.A02 != 0) {
                                            AbstractC11020Sm.A0H("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                                            throw C0RU.createAndThrow();
                                        }
                                        c56398S4s.A00.A02(u5y, ua6, twiA01, c58625TZy);
                                        twiA01.A0i(true);
                                    } else if (r4 instanceof S4Y) {
                                        Object[] objArr6 = c56399S4t.A05;
                                        int i42 = c58391TCr.A01;
                                        tsZ = (TsZ) objArr6[i42 + 1];
                                        c57296Skj2 = (C57296Skj) objArr6[i42];
                                    } else {
                                        if (!(r4 instanceof S4X)) {
                                            if (r4 instanceof S4W) {
                                                iA01 = 0;
                                            } else if (r4 instanceof S4V) {
                                                iA01 = ((C57296Skj) c56399S4t.A05[c58391TCr.A01]).A00;
                                                if (iA01 < 0) {
                                                    iA01 += TWI.A01(twi2);
                                                }
                                            } else if (!(r4 instanceof S4U)) {
                                                if (r4 instanceof S4T) {
                                                    C24750yX.A0K(u5y, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                                                    while (true) {
                                                        int i43 = twi2.A08;
                                                        if (0 > i43) {
                                                            if (0 < twi2.A01) {
                                                                break;
                                                            }
                                                            twi2.A0Y();
                                                            if (AbstractC56225RyY.A0G(TWI.A03(twi2, i43) * 5, twi2.A0L) == 0) {
                                                                TZZ tzz3 = (TZZ) u5y;
                                                                ArrayList arrayList5 = tzz3.A02;
                                                                tzz3.A00 = arrayList5.remove(ECF.A06(arrayList5));
                                                            }
                                                            twi2.A0V();
                                                        } else {
                                                            if (i43 == 0) {
                                                                break;
                                                            }
                                                            twi2.A0Y();
                                                            if (AbstractC56225RyY.A0G(TWI.A03(twi2, i43) * 5, twi2.A0L) == 0) {
                                                            }
                                                            twi2.A0V();
                                                        }
                                                    }
                                                } else if (!(r4 instanceof S4S)) {
                                                    if (r4 instanceof S4R) {
                                                        Object[] objArr7 = c56399S4t.A05;
                                                        int i44 = c58391TCr.A01;
                                                        ((Function1) objArr7[i44]).invoke(objArr7[i44 + 1]);
                                                    } else if (r4 instanceof S4Q) {
                                                        C24750yX.A0K(u5y, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                                                        for (Object obj4 : (Object[]) c56399S4t.A05[c58391TCr.A01]) {
                                                            TZZ tzz4 = (TZZ) u5y;
                                                            tzz4.A02.add(tzz4.A00);
                                                            tzz4.A00 = obj4;
                                                        }
                                                    } else if (r4 instanceof S4P) {
                                                        twi2.A0h(new C11010Sl(ua6, twi2), twi2.A00);
                                                    } else if (r4 instanceof S4O) {
                                                        Object[] objArr8 = c56399S4t.A05;
                                                        int i45 = c58391TCr.A01;
                                                        C57296Skj c57296Skj7 = (C57296Skj) objArr8[i45];
                                                        Object obj5 = objArr8[i45 + 1];
                                                        if (obj5 instanceof TEg) {
                                                            C58611TZk c58611TZk4 = (C58611TZk) ua6;
                                                            c58611TZk4.A01.A0E(obj5);
                                                            c58611TZk4.A00.A0C(obj5);
                                                        }
                                                        if (twi2.A06 != 0) {
                                                            strA0C = "Can only append a slot if not current inserting";
                                                            AbstractC11020Sm.A0H(strA0C);
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        i2 = twi2.A02;
                                                        i3 = twi2.A03;
                                                        int iA017 = c57296Skj7.A00;
                                                        if (iA017 < 0) {
                                                            iA017 += TWI.A01(twi2);
                                                        }
                                                        int iA045 = TWI.A04(twi2, twi2.A0L, iA017 + 1);
                                                        twi2.A02 = iA045;
                                                        twi2.A03 = iA045;
                                                        TWI.A0E(twi2, 1, iA017);
                                                        if (i2 >= iA045) {
                                                            i2++;
                                                            i3++;
                                                        }
                                                        twi2.A0M[iA045] = obj5;
                                                        twi2.A02 = i2;
                                                        twi2.A03 = i3;
                                                    } else {
                                                        twi2.A0a(c56399S4t.A03[c58391TCr.A00]);
                                                    }
                                                }
                                                twi2.A0V();
                                            }
                                            int i46 = twi2.A06;
                                            if (i46 <= 0) {
                                                int i47 = twi2.A08;
                                                if (i47 != iA01) {
                                                    if (iA01 < i47 || iA01 >= twi2.A01) {
                                                        strA0C = AbstractC10760Rg.A0C(iA01, i47, "Started group at ", " must be a subgroup of the group at ");
                                                    } else {
                                                        int i48 = twi2.A00;
                                                        i2 = twi2.A02;
                                                        i3 = twi2.A03;
                                                        twi2.A00 = iA01;
                                                        if (i46 == 0) {
                                                            Object obj6 = C10950Sf.A00;
                                                            TWI.A0I(twi2, 0, obj6, obj6, false);
                                                            twi2.A00 = i48;
                                                            twi2.A02 = i2;
                                                            twi2.A03 = i3;
                                                        } else {
                                                            strA0C = "Key must be supplied when inserting";
                                                        }
                                                    }
                                                }
                                            } else {
                                                strA0C = "Cannot call ensureStarted() while inserting";
                                            }
                                            AbstractC11020Sm.A0H(strA0C);
                                            throw C0RU.createAndThrow();
                                        }
                                        Object objInvoke = ((Function0) c56399S4t.A05[c58391TCr.A01]).invoke();
                                        C57296Skj c57296Skj8 = (C57296Skj) c56399S4t.A05[c58391TCr.A01 + 1];
                                        C24750yX.A0K(u5y, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                                        int iA018 = c57296Skj8.A00;
                                        if (iA018 < 0) {
                                            iA018 += TWI.A01(twi2);
                                        }
                                        TWI.A0J(twi2, objInvoke, iA018);
                                        TZZ tzz5 = (TZZ) u5y;
                                        tzz5.A02.add(tzz5.A00);
                                        tzz5.A00 = objInvoke;
                                    }
                                    twi2.A0U();
                                    if (tsZ.A07) {
                                        AbstractC11020Sm.A0H("Use active SlotWriter to determine anchor location instead");
                                        throw C0RU.createAndThrow();
                                    }
                                    if (!c57296Skj2.A01()) {
                                        throw AnonymousClass001.A0L("Anchor refers to a group that was removed");
                                    }
                                    int i49 = c57296Skj2.A00;
                                    if (twi2.A06 <= 0) {
                                        strA0C = "Check failed";
                                        AbstractC11020Sm.A0H(strA0C);
                                        throw C0RU.createAndThrow();
                                    }
                                    if (i49 == 0 && twi2.A00 == 0 && twi2.A0H.A00 == 0) {
                                        int[] iArr8 = tsZ.A08;
                                        int i50 = iArr8[3];
                                        int i51 = tsZ.A00;
                                        if (i50 == i51) {
                                            int[] iArr9 = twi2.A0L;
                                            Object[] objArr9 = twi2.A0M;
                                            ArrayList arrayList6 = twi2.A0I;
                                            HashMap map = twi2.A0J;
                                            C56373S3s c56373S3s2 = twi2.A0C;
                                            Object[] objArr10 = tsZ.A09;
                                            int i52 = tsZ.A02;
                                            HashMap map2 = tsZ.A06;
                                            C56373S3s c56373S3s3 = tsZ.A04;
                                            twi2.A0L = iArr8;
                                            twi2.A0M = objArr10;
                                            twi2.A0I = tsZ.A05;
                                            twi2.A05 = i51;
                                            twi2.A04 = (iArr8.length / 5) - i51;
                                            twi2.A0B = i52;
                                            twi2.A09 = objArr10.length - i52;
                                            twi2.A0A = i51;
                                            twi2.A0J = map2;
                                            twi2.A0C = c56373S3s3;
                                            tsZ.A08 = iArr9;
                                            tsZ.A00 = 0;
                                            tsZ.A09 = objArr9;
                                            tsZ.A02 = 0;
                                            tsZ.A05 = arrayList6;
                                            tsZ.A06 = map;
                                            tsZ.A04 = c56373S3s2;
                                        }
                                        twi2.A0W();
                                    } else {
                                        TWI twiA012 = tsZ.A01();
                                        try {
                                            int[] iArr10 = twiA012.A0L;
                                            int iA035 = TWI.A03(twiA012, i49);
                                            int i53 = iA035 * 5;
                                            int i54 = iArr10[i53 + 3];
                                            int i55 = i49 + i54;
                                            int iA053 = TWI.A05(twiA012, iArr10, iA035);
                                            int iA046 = TWI.A04(twiA012, iArr10, i55);
                                            int i56 = iA046 - iA053;
                                            if (i49 >= 0) {
                                                boolean z2 = (iArr10[i53 + 1] & 201326592) != 0;
                                                TWI.A0B(twi2, i54);
                                                TWI.A0E(twi2, i56, twi2.A00);
                                                if (twiA012.A05 < i55) {
                                                    TWI.A0C(twiA012, i55);
                                                }
                                                if (twiA012.A0B < iA046) {
                                                    TWI.A0F(twiA012, iA046, i55);
                                                }
                                                int[] iArr11 = twi2.A0L;
                                                int i57 = twi2.A00;
                                                int i58 = i57 * 5;
                                                C14O.A0N(twiA012.A0L, iArr11, i58, i49 * 5, i55 * 5);
                                                Object[] objArr11 = twi2.A0M;
                                                int i59 = twi2.A02;
                                                System.arraycopy(twiA012.A0M, iA053, objArr11, i59, i56);
                                                int i60 = twi2.A08;
                                                iArr11[i58 + 2] = i60;
                                                int i61 = i57 - i49;
                                                int i62 = i57 + i54;
                                                int iA054 = i59 - TWI.A05(twi2, iArr11, i57);
                                                int i63 = twi2.A0A;
                                                int i64 = twi2.A09;
                                                int length2 = objArr11.length;
                                                int i65 = i57;
                                                while (true) {
                                                    if (i65 >= i62) {
                                                        break;
                                                    }
                                                    if (i65 != i57) {
                                                        int i66 = (i65 * 5) + 2;
                                                        iArr11[i66] = iArr11[i66] + i61;
                                                    }
                                                    int iA055 = TWI.A05(twi2, iArr11, i65) + iA054;
                                                    if (iA055 > (i63 >= i65 ? twi2.A0B : 0)) {
                                                        iA055 = -(((length2 - i64) - iA055) + 1);
                                                    }
                                                    iArr11[(i65 * 5) + 4] = iA055;
                                                    if (i65 == i63) {
                                                        i63++;
                                                    }
                                                    i65++;
                                                }
                                                twi2.A0A = i63;
                                                ArrayList arrayList7 = twiA012.A0I;
                                                int iA019 = TWI.A01(twiA012);
                                                int iA003 = AbstractC57374SmE.A00(arrayList7, i49, iA019);
                                                if (iA003 < 0) {
                                                    iA003 = -(iA003 + 1);
                                                }
                                                int iA004 = AbstractC57374SmE.A00(arrayList7, i55, iA019);
                                                if (iA004 < 0) {
                                                    iA004 = -(iA004 + 1);
                                                }
                                                if (iA003 < iA004) {
                                                    ?? A0u = AnonymousClass001.A0u(iA004 - iA003);
                                                    for (int i67 = iA003; i67 < iA004; i67++) {
                                                        C57296Skj c57296Skj9 = (C57296Skj) arrayList7.get(i67);
                                                        c57296Skj9.A00 += i61;
                                                        A0u.add(c57296Skj9);
                                                    }
                                                    ArrayList arrayList8 = twi2.A0I;
                                                    int iA005 = AbstractC57374SmE.A00(arrayList8, twi2.A00, TWI.A01(twi2));
                                                    if (iA005 < 0) {
                                                        iA005 = -(iA005 + 1);
                                                    }
                                                    arrayList8.addAll(iA005, A0u);
                                                    arrayList7.subList(iA003, iA004).clear();
                                                    c17700kr = A0u;
                                                } else {
                                                    c17700kr = C17700kr.A00;
                                                }
                                                if (!c17700kr.isEmpty()) {
                                                    HashMap map3 = twiA012.A0J;
                                                    HashMap map4 = twi2.A0J;
                                                    if (map3 != null && map4 != null) {
                                                        int size2 = c17700kr.size();
                                                        for (int i68 = 0; i68 < size2; i68++) {
                                                            map3.get(c17700kr.get(i68));
                                                        }
                                                    }
                                                }
                                                twi2.A0b(i60);
                                                int i69 = twi2.A07;
                                                int i70 = iArr11[i58 + 1];
                                                twi2.A07 = i69 + ((1073741824 & i70) == 0 ? i70 & 67108863 : 1);
                                                twi2.A00 = i62;
                                                twi2.A02 = i59 + i56;
                                                if (z2) {
                                                    TWI.A0D(twi2, i60);
                                                }
                                                twiA012.A0i(true);
                                                twi2.A0W();
                                            }
                                        } catch (Throwable th2) {
                                            twiA012.A0i(false);
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        }
                        i4 = c58391TCr.A02;
                        i5 = c56399S4t.A02;
                        if (i4 < i5) {
                            break;
                        }
                        TMA tma = c56399S4t.A04[i4];
                        c58391TCr.A00 += tma.A00;
                        c58391TCr.A01 += tma.A01;
                        i6 = i4 + 1;
                        c58391TCr.A02 = i6;
                    } else {
                        Object[] objArr12 = c56399S4t.A05;
                        i = c58391TCr.A01 + 1;
                        r2 = objArr12;
                    }
                    twi2 = twi;
                    if (!(r4 instanceof C56396S4q)) {
                    }
                    i4 = c58391TCr.A02;
                    i5 = c56399S4t.A02;
                    if (i4 < i5) {
                    }
                } catch (Throwable th3) {
                    if (u7x != null) {
                        N48.A01(th3, new C59817Ty9(4, u7x, c57296Skj, twi2));
                    }
                    throw th3;
                }
                c57296Skj = (C57296Skj) r2[i];
                twi2 = r2;
            } while (i6 < i5);
        }
        A01();
    }

    public final void A03(TMA tma) {
        int i = this.A02;
        TMA[] tmaArr = this.A04;
        if (i == tmaArr.length) {
            int i2 = i;
            if (i > 1024) {
                i2 = 1024;
            }
            TMA[] tmaArr2 = new TMA[i2 + i];
            System.arraycopy(tmaArr, 0, tmaArr2, 0, i);
            this.A04 = tmaArr2;
        }
        int i3 = this.A00;
        int i4 = tma.A00;
        int i5 = i3 + i4;
        int[] iArr = this.A03;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = length;
            if (length > 1024) {
                i6 = 1024;
            }
            int i7 = length + i6;
            if (i7 < i5) {
                i7 = i5;
            }
            int[] iArr2 = new int[i7];
            C14O.A0N(iArr, iArr2, 0, 0, length);
            this.A03 = iArr2;
        }
        int i8 = this.A01;
        int i9 = tma.A01;
        int i10 = i8 + i9;
        Object[] objArr = this.A05;
        int length2 = objArr.length;
        if (i10 > length2) {
            int i11 = length2;
            if (length2 > 1024) {
                i11 = 1024;
            }
            int i12 = length2 + i11;
            if (i12 < i10) {
                i12 = i10;
            }
            Object[] objArr2 = new Object[i12];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.A05 = objArr2;
        }
        TMA[] tmaArr3 = this.A04;
        int i13 = this.A02;
        this.A02 = i13 + 1;
        tmaArr3[i13] = tma;
        this.A00 += i4;
        this.A01 += i9;
    }
}
