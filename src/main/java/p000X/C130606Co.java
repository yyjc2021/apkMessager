package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.wellbeing.plugins.warningcard.processor.WarningCardProcessorMetadataFactoryImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130606Co {
    public WarningCardProcessorMetadataFactoryImplementation A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Context A07;
    public final FbUserSession A08;
    public final ThreadKey A0A;
    public final C4H2 A09 = C1Y9.A02;
    public final C1YE A0B = C1YE.A01;

    public C130606Co(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A07 = context;
        this.A08 = fbUserSession;
        this.A0A = threadKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f8 A[Catch: all -> 0x04db, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01fc A[Catch: all -> 0x04db, TRY_LEAVE, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #10 {Exception -> 0x005a, blocks: (B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f), top: B:321:0x0023, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ec A[Catch: all -> 0x04db, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02f0 A[Catch: all -> 0x04db, TRY_LEAVE, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x038d A[Catch: all -> 0x04db, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0391 A[Catch: all -> 0x04db, TRY_LEAVE, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03c6 A[Catch: all -> 0x04db, TRY_LEAVE, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0443 A[Catch: all -> 0x04db, TRY_LEAVE, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0317 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f A[Catch: all -> 0x04db, TRY_LEAVE, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6 A[Catch: all -> 0x04db, TRY_LEAVE, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013c A[Catch: all -> 0x04db, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0140 A[Catch: all -> 0x04db, TRY_LEAVE, TryCatch #23 {all -> 0x04db, blocks: (B:3:0x0010, B:5:0x0014, B:29:0x006b, B:31:0x0073, B:26:0x0061, B:313:0x04d3, B:314:0x04d6, B:32:0x0079, B:34:0x007f, B:38:0x0093, B:40:0x009b, B:310:0x04c8, B:41:0x00a1, B:43:0x00a6, B:78:0x012e, B:80:0x0136, B:75:0x0124, B:81:0x013c, B:83:0x0140, B:87:0x0164, B:89:0x016c, B:90:0x0172, B:92:0x0176, B:127:0x01ea, B:129:0x01f2, B:124:0x01e0, B:130:0x01f8, B:132:0x01fc, B:152:0x0264, B:154:0x026c, B:155:0x0272, B:157:0x0276, B:190:0x02de, B:192:0x02e6, B:187:0x02d4, B:193:0x02ec, B:195:0x02f0, B:197:0x0305, B:199:0x030d, B:200:0x0313, B:202:0x0317, B:235:0x037f, B:237:0x0387, B:232:0x0375, B:238:0x038d, B:240:0x0391, B:244:0x03b4, B:246:0x03bc, B:247:0x03c2, B:249:0x03c6, B:282:0x0431, B:284:0x0439, B:279:0x0424, B:285:0x043f, B:287:0x0443, B:304:0x04b6, B:306:0x04be, B:6:0x0023, B:8:0x002b, B:18:0x0049, B:20:0x0055, B:21:0x0057, B:17:0x0046, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:23:0x005b, B:24:0x005f, B:250:0x03d2, B:252:0x03da, B:268:0x0413, B:269:0x0415, B:253:0x03df, B:255:0x03e5, B:257:0x03e9, B:258:0x03ee, B:264:0x0408, B:261:0x03f4, B:263:0x0405, B:273:0x041b, B:274:0x041e, B:276:0x0420, B:277:0x0422, B:44:0x00b2, B:46:0x00ba, B:62:0x00f3, B:64:0x010a, B:65:0x0115, B:47:0x00bf, B:49:0x00c5, B:51:0x00c9, B:52:0x00ce, B:58:0x00e8, B:55:0x00d4, B:57:0x00e5, B:69:0x011b, B:70:0x011e, B:72:0x0120, B:73:0x0122, B:203:0x0323, B:205:0x032b, B:221:0x0364, B:222:0x0366, B:206:0x0330, B:208:0x0336, B:210:0x033a, B:211:0x033f, B:217:0x0359, B:214:0x0345, B:216:0x0356, B:226:0x036c, B:227:0x036f, B:229:0x0371, B:230:0x0373, B:35:0x0088, B:37:0x008c, B:308:0x04c6, B:84:0x0149, B:86:0x015d, B:133:0x0205, B:135:0x0211, B:138:0x021a, B:139:0x0223, B:141:0x022a, B:143:0x023f, B:144:0x0241, B:147:0x0246, B:149:0x024a, B:151:0x024e, B:196:0x02f9, B:241:0x039a, B:243:0x03a8, B:288:0x044c, B:290:0x045a, B:292:0x0465, B:294:0x0473, B:296:0x0485, B:298:0x0489, B:300:0x0496, B:302:0x049c, B:158:0x0282, B:160:0x028a, B:176:0x02c3, B:177:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:166:0x029e, B:172:0x02b8, B:169:0x02a4, B:171:0x02b5, B:181:0x02cb, B:182:0x02ce, B:184:0x02d0, B:185:0x02d2, B:93:0x0182, B:95:0x018a, B:111:0x01c3, B:113:0x01cf, B:114:0x01d1, B:96:0x018f, B:98:0x0195, B:100:0x0199, B:101:0x019e, B:107:0x01b8, B:104:0x01a4, B:106:0x01b5, B:118:0x01d7, B:119:0x01da, B:121:0x01dc, B:122:0x01de), top: B:346:0x0010, inners: #1, #2, #3, #8, #12, #17, #24 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C35821gg c35821gg, C130386Bn c130386Bn) {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        boolean zBooleanValue2;
        Boolean bool2;
        boolean zBooleanValue3;
        Boolean bool3;
        boolean zBooleanValue4;
        Boolean bool4;
        Object obj3;
        String str;
        boolean zBooleanValue5;
        Boolean bool5;
        Object obj4;
        boolean zA00;
        Boolean bool6;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = this.A0B;
        c1ye.A05("messaging.msys.thread.processor.ProcessorMetadataFactoryInterfaceSpec", "addProcessedMessagesStreamMetadata");
        try {
            if (this.A04 == null) {
                atomicInteger.getAndIncrement();
                String strA00 = AbstractC165597oP.A00(173);
                c1ye.A02("messaging.msys.thread.wellbeing.unsend.processor.UnsendProcessorMetadataFactoryImplementation");
                try {
                    try {
                        Boolean boolBZU = this.A09.BZU(strA00);
                        if (boolBZU != null) {
                            zA00 = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            zA00 = (AbstractC130616Cp.A00 != i2 || (bool6 = AbstractC130616Cp.A01) == null) ? AbstractC130616Cp.A00(c1ye, atomicInteger, i2) : bool6.booleanValue();
                        }
                        if (zA00) {
                            ThreadKey threadKey = this.A0A;
                            C24750yX.A0G(threadKey, 0);
                            Object obj5 = threadKey.A1S() ? C1Y5.A02 : C1Y5.A03;
                            this.A04 = obj5;
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, -1763805368);
                            }
                            obj = this.A04;
                            obj2 = C1Y5.A03;
                            try {
                                if (obj != obj2) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.msys.thread.wellbeing.unsend.processor.UnsendProcessorMetadataFactoryImplementation", "addProcessedMessagesStreamMetadata");
                                    try {
                                        if (c130386Bn.A0G) {
                                            c35821gg.A01(C6SO.A00, C6SO.A01);
                                        }
                                        long j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                boolean z = true;
                                if (this.A05 != null) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A02("messaging.msys.thread.wellbeing.warningcard.processor.WarningCardProcessorMetadataFactoryImplementation");
                                    try {
                                        try {
                                            Boolean boolBZU2 = this.A09.BZU("com.facebook.messaging.msys.thread.wellbeing.plugins.warningcard.MsysThreadWellbeingWarningcardKillSwitch");
                                            if (boolBZU2 != null) {
                                                zBooleanValue5 = boolBZU2.booleanValue();
                                            } else {
                                                int i3 = C1Y5.A00;
                                                int i4 = AbstractC130626Cq.A00;
                                                if (i4 != i3 || (bool5 = AbstractC130626Cq.A01) == null) {
                                                    if (AbstractC130626Cq.A01 == null || i4 != i3) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A03("messaging.msys.thread.wellbeing.warningcard.MsysThreadWellbeingWarningcardKillSwitch");
                                                        try {
                                                            try {
                                                                AbstractC130626Cq.A01 = true;
                                                                AbstractC130626Cq.A00 = i3;
                                                            } finally {
                                                            }
                                                        } catch (Exception e2) {
                                                            throw e2;
                                                        }
                                                    }
                                                    zBooleanValue5 = AbstractC130626Cq.A01.booleanValue();
                                                } else {
                                                    zBooleanValue5 = bool5.booleanValue();
                                                }
                                            }
                                            if (zBooleanValue5) {
                                                ThreadKey threadKey2 = this.A0A;
                                                FbUserSession fbUserSession = this.A08;
                                                C24750yX.A0G(threadKey2, 0);
                                                C24750yX.A0G(fbUserSession, 1);
                                                AbstractC272018e.A05(68068);
                                                if (C6CU.A00(threadKey2)) {
                                                    this.A00 = new WarningCardProcessorMetadataFactoryImplementation(this.A07, fbUserSession, threadKey2);
                                                    obj4 = C1Y5.A02;
                                                } else {
                                                    obj4 = obj2;
                                                }
                                                this.A05 = obj4;
                                                long j4 = c1ye.A00;
                                                if (Systrace.A0F(j4)) {
                                                    C0CT.A00(j4, -1763805368);
                                                }
                                                if (this.A05 != obj2) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.msys.thread.wellbeing.warningcard.processor.WarningCardProcessorMetadataFactoryImplementation", "addProcessedMessagesStreamMetadata");
                                                    WarningCardProcessorMetadataFactoryImplementation warningCardProcessorMetadataFactoryImplementation = this.A00;
                                                    if (warningCardProcessorMetadataFactoryImplementation.A03.A00(warningCardProcessorMetadataFactoryImplementation.A00, warningCardProcessorMetadataFactoryImplementation.A01, warningCardProcessorMetadataFactoryImplementation.A02, C6CS.A00(c130386Bn))) {
                                                        c35821gg.A01(AnonymousClass830.A01, AnonymousClass830.A00);
                                                    }
                                                    long j5 = c1ye.A00;
                                                    if (Systrace.A0F(j5)) {
                                                        C0CT.A00(j5, 820237276);
                                                    }
                                                }
                                                if (this.A06 != null) {
                                                    try {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A02("messaging.publicchats.messageaspage.pagemetadata.processor.MessageAsPageProcessorMetadataFactoryImplementation");
                                                        try {
                                                            Boolean boolBZU3 = this.A09.BZU("com.facebook.messaging.publicchats.messageaspage.plugins.pagemetadata.PublicchatsMessageaspagePagemetadataKillSwitch");
                                                            if (boolBZU3 != null) {
                                                                zBooleanValue = boolBZU3.booleanValue();
                                                            } else {
                                                                int i5 = C1Y5.A00;
                                                                int i6 = AbstractC130636Cr.A00;
                                                                if (i6 != i5 || (bool = AbstractC130636Cr.A01) == null) {
                                                                    if (AbstractC130636Cr.A01 == null || i6 != i5) {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A03("messaging.publicchats.messageaspage.pagemetadata.PublicchatsMessageaspagePagemetadataKillSwitch");
                                                                        try {
                                                                            try {
                                                                                AbstractC130636Cr.A01 = true;
                                                                                AbstractC130636Cr.A00 = i5;
                                                                            } finally {
                                                                            }
                                                                        } catch (Exception e3) {
                                                                            throw e3;
                                                                        }
                                                                    }
                                                                    zBooleanValue = AbstractC130636Cr.A01.booleanValue();
                                                                } else {
                                                                    zBooleanValue = bool.booleanValue();
                                                                }
                                                            }
                                                            if (zBooleanValue) {
                                                                ThreadKey threadKey3 = this.A0A;
                                                                C24750yX.A0G(threadKey3, 0);
                                                                Object obj6 = threadKey3.A1J() ? C1Y5.A02 : obj2;
                                                                this.A06 = obj6;
                                                                long j6 = c1ye.A00;
                                                                if (Systrace.A0F(j6)) {
                                                                    C0CT.A00(j6, -1763805368);
                                                                }
                                                                if (this.A06 != obj2) {
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.publicchats.messageaspage.pagemetadata.processor.MessageAsPageProcessorMetadataFactoryImplementation", "addProcessedMessagesStreamMetadata");
                                                                    Capabilities capabilitiesAe2 = c130386Bn.Ae2();
                                                                    if (capabilitiesAe2.A00(223) || capabilitiesAe2.A00(254)) {
                                                                        ImmutableList immutableList = c130386Bn.A0C;
                                                                        C24750yX.A0C(immutableList);
                                                                        Iterator<E> it = immutableList.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                break;
                                                                            }
                                                                            Object next = it.next();
                                                                            CommunityRoleParticipantMetadata communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) ((C5W0) next).A02().A00(CommunityRoleParticipantMetadata.A01);
                                                                            if ((communityRoleParticipantMetadata != null ? communityRoleParticipantMetadata.A00 : null) == EnumC182658ij.A02) {
                                                                                obj3 = next;
                                                                                break;
                                                                            }
                                                                        }
                                                                        C5W0 c5w0 = (C5W0) obj3;
                                                                        if (c5w0 != null && (str = c5w0.A07) != null) {
                                                                            String str2 = c5w0.A09;
                                                                            C24750yX.A0C(str2);
                                                                            AnonymousClass289 anonymousClass289 = C9HN.A02;
                                                                            C9HN c9hn = new C9HN();
                                                                            c9hn.A00 = str;
                                                                            c9hn.A01 = str2;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            c35821gg.A01(anonymousClass289, c9hn);
                                                                        }
                                                                    }
                                                                    long j7 = c1ye.A00;
                                                                    if (Systrace.A0F(j7)) {
                                                                        C0CT.A00(j7, 820237276);
                                                                    }
                                                                }
                                                                if (this.A01 != null) {
                                                                    try {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A02("messaging.msys.thread.mailbox.fetchresult.processor.MailboxFetchResultProcessorMetadataFactoryImplementation");
                                                                        try {
                                                                            Boolean boolBZU4 = this.A09.BZU("com.facebook.messaging.msys.thread.mailbox.plugins.fetchresult.MsysThreadMailboxFetchresultKillSwitch");
                                                                            if (boolBZU4 != null) {
                                                                                zBooleanValue2 = boolBZU4.booleanValue();
                                                                            } else {
                                                                                int i7 = C1Y5.A00;
                                                                                int i8 = AbstractC130646Cs.A00;
                                                                                if (i8 != i7 || (bool2 = AbstractC130646Cs.A01) == null) {
                                                                                    if (AbstractC130646Cs.A01 == null || i8 != i7) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A03("messaging.msys.thread.mailbox.fetchresult.MsysThreadMailboxFetchresultKillSwitch");
                                                                                        try {
                                                                                            try {
                                                                                                AbstractC130646Cs.A01 = true;
                                                                                                AbstractC130646Cs.A00 = i7;
                                                                                            } catch (Exception e4) {
                                                                                                throw e4;
                                                                                            }
                                                                                        } finally {
                                                                                        }
                                                                                    }
                                                                                    zBooleanValue2 = AbstractC130646Cs.A01.booleanValue();
                                                                                } else {
                                                                                    zBooleanValue2 = bool2.booleanValue();
                                                                                }
                                                                            }
                                                                            this.A01 = zBooleanValue2 ? C1Y5.A02 : obj2;
                                                                            long j8 = c1ye.A00;
                                                                            if (Systrace.A0F(j8)) {
                                                                                C0CT.A00(j8, -1763805368);
                                                                            }
                                                                            if (this.A01 != obj2) {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A04("messaging.msys.thread.mailbox.fetchresult.processor.MailboxFetchResultProcessorMetadataFactoryImplementation", "addProcessedMessagesStreamMetadata");
                                                                                c35821gg.A02(C130656Ct.A01, new C130656Ct(c130386Bn.A0D));
                                                                                long j9 = c1ye.A00;
                                                                                if (Systrace.A0F(j9)) {
                                                                                    C0CT.A00(j9, 820237276);
                                                                                }
                                                                            }
                                                                            if (this.A03 == null) {
                                                                                if (this.A03 != obj2) {
                                                                                }
                                                                                if (this.A02 == null) {
                                                                                }
                                                                                if (this.A02 != obj2) {
                                                                                }
                                                                                return;
                                                                            }
                                                                            try {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A02("messaging.msys.thread.threadcustomization.processor.ThreadCustomizationProcessorMetadataFactoryImplementation");
                                                                                try {
                                                                                    Boolean boolBZU5 = this.A09.BZU("com.facebook.messaging.msys.thread.threadcustomization.plugins.MsysThreadThreadcustomizationKillSwitch");
                                                                                    if (boolBZU5 != null) {
                                                                                        zBooleanValue3 = boolBZU5.booleanValue();
                                                                                    } else {
                                                                                        int i9 = C1Y5.A00;
                                                                                        int i10 = AbstractC130666Cu.A00;
                                                                                        if (i10 != i9 || (bool3 = AbstractC130666Cu.A01) == null) {
                                                                                            if (AbstractC130666Cu.A01 == null || i10 != i9) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.msys.thread.threadcustomization.MsysThreadThreadcustomizationKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        AbstractC130666Cu.A01 = true;
                                                                                                        AbstractC130666Cu.A00 = i9;
                                                                                                    } catch (Exception e5) {
                                                                                                        throw e5;
                                                                                                    }
                                                                                                } finally {
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue3 = AbstractC130666Cu.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue3 = bool3.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    this.A03 = zBooleanValue3 ? C1Y5.A02 : obj2;
                                                                                    long j10 = c1ye.A00;
                                                                                    if (Systrace.A0F(j10)) {
                                                                                        C0CT.A00(j10, -1763805368);
                                                                                    }
                                                                                    if (this.A03 != obj2) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.msys.thread.threadcustomization.processor.ThreadCustomizationProcessorMetadataFactoryImplementation", "addProcessedMessagesStreamMetadata");
                                                                                        C130676Cv c130676Cv = (C130676Cv) c130386Bn.B06().A00(C130676Cv.A01);
                                                                                        if (c130676Cv != null) {
                                                                                            c35821gg.A01(C131056Eo.A01, new C131056Eo(c130676Cv.A00));
                                                                                        }
                                                                                        long j11 = c1ye.A00;
                                                                                        if (Systrace.A0F(j11)) {
                                                                                            C0CT.A00(j11, 820237276);
                                                                                        }
                                                                                    }
                                                                                    if (this.A02 == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.msys.thread.restricted.processor.RestrictedModeProcessorMetadataFactoryImplementation");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolBZU6 = this.A09.BZU("com.facebook.messaging.msys.thread.restricted.plugins.MsysThreadRestrictedKillSwitch");
                                                                                                if (boolBZU6 != null) {
                                                                                                    zBooleanValue4 = boolBZU6.booleanValue();
                                                                                                } else {
                                                                                                    int i11 = C1Y5.A00;
                                                                                                    int i12 = C7OD.A00;
                                                                                                    if (i12 != i11 || (bool4 = C7OD.A01) == null) {
                                                                                                        if (C7OD.A01 == null || i12 != i11) {
                                                                                                            atomicInteger.getAndIncrement();
                                                                                                            c1ye.A03("messaging.msys.thread.restricted.MsysThreadRestrictedKillSwitch");
                                                                                                            try {
                                                                                                                try {
                                                                                                                    C7OD.A01 = true;
                                                                                                                    C7OD.A00 = i11;
                                                                                                                } finally {
                                                                                                                }
                                                                                                            } catch (Exception e6) {
                                                                                                                throw e6;
                                                                                                            }
                                                                                                        }
                                                                                                        zBooleanValue4 = C7OD.A01.booleanValue();
                                                                                                    } else {
                                                                                                        zBooleanValue4 = bool4.booleanValue();
                                                                                                    }
                                                                                                }
                                                                                                this.A02 = zBooleanValue4 ? C1Y5.A02 : obj2;
                                                                                                long j12 = c1ye.A00;
                                                                                                if (Systrace.A0F(j12)) {
                                                                                                    C0CT.A00(j12, -1763805368);
                                                                                                }
                                                                                            } catch (Exception e7) {
                                                                                                this.A02 = obj2;
                                                                                                throw e7;
                                                                                            }
                                                                                        } finally {
                                                                                            th = th;
                                                                                            j = c1ye.A00;
                                                                                            if (!Systrace.A0F(j)) {
                                                                                            }
                                                                                            i = -1763805368;
                                                                                            C0CT.A00(j, i);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    if (this.A02 != obj2) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.msys.thread.restricted.processor.RestrictedModeProcessorMetadataFactoryImplementation", "addProcessedMessagesStreamMetadata");
                                                                                        C154417Je c154417Je = (C154417Je) c130386Bn.B06().A00(C154417Je.A02);
                                                                                        if (c154417Je != null) {
                                                                                            ImmutableList immutableList2 = c130386Bn.A0C;
                                                                                            C24750yX.A0C(immutableList2);
                                                                                            if (immutableList2.size() == 1) {
                                                                                                if (((C5W0) AbstractC12100Xa.A0U(immutableList2)).A00() == C2MA.NOT_BLOCKED) {
                                                                                                    C5W0 c5w02 = (C5W0) AbstractC12100Xa.A0U(immutableList2);
                                                                                                    C24750yX.A0G(c5w02, 0);
                                                                                                    C2LD c2ldA01 = c5w02.A01();
                                                                                                    if (c2ldA01 == C2LD.A0K || c2ldA01 == C2LD.A09) {
                                                                                                        z = false;
                                                                                                    } else {
                                                                                                        C5W0 c5w03 = (C5W0) AbstractC12100Xa.A0U(immutableList2);
                                                                                                        C24750yX.A0G(c5w03, 0);
                                                                                                        Capabilities capabilities = c5w03.A04;
                                                                                                        if (capabilities == null || !capabilities.A00(1)) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            AnonymousClass289 anonymousClass2892 = C9HP.A03;
                                                                                            boolean z2 = c154417Je.A01;
                                                                                            boolean z3 = c154417Je.A00;
                                                                                            C9HP c9hp = new C9HP();
                                                                                            c9hp.A02 = z2;
                                                                                            c9hp.A01 = z3;
                                                                                            c9hp.A00 = z;
                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            c35821gg.A01(anonymousClass2892, c9hp);
                                                                                        }
                                                                                        long j13 = c1ye.A00;
                                                                                        if (Systrace.A0F(j13)) {
                                                                                            C0CT.A00(j13, 820237276);
                                                                                        }
                                                                                    }
                                                                                    return;
                                                                                } catch (Exception e8) {
                                                                                    this.A03 = obj2;
                                                                                    throw e8;
                                                                                }
                                                                            } catch (Throwable th) {
                                                                                th = th;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e9) {
                                                                            this.A01 = obj2;
                                                                            throw e9;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        i = -1763805368;
                                                                        C0CT.A00(j, i);
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (this.A01 != obj2) {
                                                                }
                                                                if (this.A03 == null) {
                                                                }
                                                            }
                                                        } catch (Exception e10) {
                                                            this.A06 = obj2;
                                                            throw e10;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } else {
                                                    if (this.A06 != obj2) {
                                                    }
                                                    if (this.A01 != null) {
                                                    }
                                                }
                                            }
                                        } catch (Exception e11) {
                                            this.A05 = obj2;
                                            throw e11;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } else {
                                    if (this.A05 != obj2) {
                                    }
                                    if (this.A06 != null) {
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                if (!zA0F) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        }
                    } catch (Exception e12) {
                        this.A04 = C1Y5.A03;
                        throw e12;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                    C0CT.A00(j, i);
                    throw th;
                }
            } else {
                obj = this.A04;
                obj2 = C1Y5.A03;
                if (obj != obj2) {
                }
                boolean z4 = true;
                if (this.A05 != null) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
