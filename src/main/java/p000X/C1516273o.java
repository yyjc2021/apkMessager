package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.communitymessaging.plugins.participation.participationlocalcomposerreplacement.ParticipationLocalComposerReplacementImplementation;
import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.pando.TreeWithGraphQL;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.73o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1516273o {
    public final C273418w A05 = C273318u.A00(69001);
    public final C273418w A0A = C273318u.A00(68571);
    public final C273418w A08 = C273318u.A00(68383);
    public final C273418w A07 = C273318u.A00(68347);
    public final C273418w A0D = C273518x.A00(65574);
    public final C273418w A09 = C273518x.A00(67656);
    public final C273418w A06 = C273318u.A00(69491);
    public final C273418w A0C = C273318u.A00(67013);
    public final C273418w A0B = C273318u.A00(99692);
    public final C273418w A04 = C273318u.A00(148154);
    public final C273418w A03 = C273318u.A00(114824);
    public final C273418w A02 = C273318u.A00(67734);
    public final C273418w A01 = C273518x.A00(68133);
    public final C273418w A00 = C273318u.A00(99214);

    private final HT1 A00() {
        return (HT1) C273418w.A0D(this.A0D);
    }

    private final C142566lf A01(C5W0 c5w0, String str, int i, int i2) {
        C74D c74d = new C74D();
        c74d.A02(A00().getString(i));
        c74d.A0B = AbstractC93744aC.A0l(A00(), "", i2);
        c74d.A09 = new C9IB(0, 3, 9);
        c74d.A06 = 400;
        String str2 = c5w0.A06;
        C24750yX.A0C(str2);
        c74d.A0H = C18O.A0c(str2);
        c74d.A01 = 10012;
        c74d.A0V = str;
        return new C142566lf(c74d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1010:0x1ad3  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:1023:0x1b1e  */
    /* JADX WARN: Removed duplicated region for block: B:1024:0x1b21  */
    /* JADX WARN: Removed duplicated region for block: B:1037:0x1b98  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0207 A[Catch: all -> 0x1c69, TRY_LEAVE, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023f A[Catch: all -> 0x1c69, TRY_ENTER, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e0 A[Catch: all -> 0x1c69, TRY_LEAVE, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x031a A[Catch: all -> 0x1c69, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0392 A[Catch: Exception -> 0x03b9, all -> 0x03bd, TryCatch #16 {all -> 0x03bd, blocks: (B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1078:0x032e, outer: #6, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03d0 A[Catch: all -> 0x1c69, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03dd A[Catch: all -> 0x1c69, TRY_LEAVE, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0417 A[Catch: all -> 0x1c69, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04a9 A[Catch: all -> 0x1c69, TRY_LEAVE, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0516 A[Catch: all -> 0x1c69, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: Exception -> 0x00ab, all -> 0x00b1, TryCatch #3 {Exception -> 0x00ab, blocks: (B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d), top: B:1064:0x0041, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x064c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3 A[Catch: all -> 0x1c69, TRY_LEAVE, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0d14 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0d36  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0d46  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0da0  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0eca  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0f32  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0f51  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0f82  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0fbd  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0fd4  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0fd6  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x1000  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x1040  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x106b  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x1088  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x108c  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x10b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017e A[Catch: all -> 0x1c69, TryCatch #6 {all -> 0x1c69, blocks: (B:3:0x002d, B:5:0x0032, B:38:0x00bc, B:40:0x00c4, B:35:0x00b2, B:301:0x063d, B:302:0x0640, B:41:0x00ca, B:45:0x00d3, B:59:0x0161, B:61:0x0169, B:65:0x0174, B:68:0x017e, B:70:0x0183, B:96:0x01f2, B:98:0x01fa, B:93:0x01e8, B:99:0x0200, B:103:0x0207, B:291:0x061d, B:293:0x0625, B:298:0x0632, B:105:0x023f, B:107:0x0244, B:135:0x02cb, B:137:0x02d3, B:132:0x02c1, B:138:0x02d9, B:142:0x02e0, B:144:0x0310, B:147:0x031a, B:149:0x031f, B:190:0x03c8, B:192:0x03d0, B:187:0x03be, B:193:0x03d6, B:197:0x03dd, B:199:0x040d, B:202:0x0417, B:204:0x041c, B:231:0x0494, B:233:0x049c, B:228:0x048a, B:234:0x04a2, B:238:0x04a9, B:246:0x050c, B:249:0x0516, B:251:0x051b, B:279:0x0593, B:281:0x059b, B:276:0x0586, B:282:0x05a1, B:286:0x05a8, B:288:0x0614, B:108:0x0253, B:110:0x025b, B:118:0x0275, B:120:0x028b, B:123:0x02ad, B:126:0x02b7, B:127:0x02b9, B:111:0x0260, B:113:0x0266, B:115:0x026a, B:116:0x026f, B:129:0x02bd, B:130:0x02bf, B:252:0x052a, B:254:0x0532, B:264:0x054f, B:266:0x056b, B:268:0x0571, B:270:0x057c, B:271:0x057e, B:255:0x0537, B:257:0x053d, B:259:0x0541, B:260:0x0546, B:273:0x0582, B:274:0x0584, B:71:0x0192, B:73:0x019a, B:83:0x01b7, B:85:0x01d0, B:87:0x01de, B:88:0x01e0, B:74:0x019f, B:76:0x01a5, B:78:0x01a9, B:79:0x01ae, B:90:0x01e4, B:91:0x01e6, B:205:0x042b, B:207:0x0433, B:215:0x044d, B:217:0x0462, B:219:0x0472, B:222:0x047e, B:223:0x0482, B:208:0x0438, B:210:0x043e, B:212:0x0442, B:213:0x0447, B:225:0x0486, B:226:0x0488, B:104:0x0210, B:296:0x0630, B:143:0x02e9, B:198:0x03e6, B:239:0x04b2, B:242:0x04e3, B:245:0x04fc, B:287:0x05b1, B:6:0x0041, B:8:0x0049, B:16:0x0063, B:18:0x0077, B:19:0x0080, B:27:0x0095, B:29:0x00a6, B:30:0x00a8, B:25:0x0091, B:26:0x0092, B:9:0x004e, B:11:0x0054, B:13:0x0058, B:14:0x005d, B:32:0x00ac, B:33:0x00b0, B:46:0x00dc, B:48:0x00e8, B:50:0x00f3, B:52:0x011f, B:53:0x0133, B:56:0x0145, B:57:0x014e, B:63:0x0172, B:150:0x032e, B:152:0x0336, B:162:0x0353, B:164:0x0367, B:166:0x0375, B:172:0x038d, B:173:0x038f, B:168:0x037b, B:170:0x0387, B:174:0x0392, B:176:0x03a0, B:178:0x03a6, B:180:0x03b2, B:153:0x033b, B:155:0x0341, B:157:0x0345, B:158:0x034a, B:184:0x03ba, B:185:0x03bc), top: B:1067:0x002d, inners: #0, #2, #4, #5, #9, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:694:0x1241  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x133f  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x135c  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x13e9 A[PHI: r15
      0x13e9: PHI (r15v1 boolean) = (r15v0 boolean), (r15v3 boolean) binds: [B:743:0x135a, B:750:0x136e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:794:0x148a  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x14b1  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x1532  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x1564  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:855:0x15fc  */
    /* JADX WARN: Removed duplicated region for block: B:874:0x169d  */
    /* JADX WARN: Removed duplicated region for block: B:912:0x17c9  */
    /* JADX WARN: Removed duplicated region for block: B:914:0x17cc  */
    /* JADX WARN: Removed duplicated region for block: B:920:0x181f  */
    /* JADX WARN: Removed duplicated region for block: B:924:0x184a  */
    /* JADX WARN: Removed duplicated region for block: B:947:0x1912  */
    /* JADX WARN: Removed duplicated region for block: B:965:0x1963  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C03R A02(Context context, FbUserSession fbUserSession, C1516273o c1516273o, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, HeterogeneousMap heterogeneousMap, HeterogeneousMap heterogeneousMap2, C5W0 c5w0, List list, int i) {
        long j;
        boolean zA00;
        Boolean bool;
        int i2;
        Object obj;
        Object obj2;
        C03R c03r;
        long j2;
        boolean zA002;
        Boolean bool2;
        ThreadMetadata threadMetadataB03;
        boolean zA003;
        Boolean bool3;
        Object obj3;
        boolean zA004;
        Boolean bool4;
        Object obj4;
        long j3;
        boolean zA005;
        Boolean bool5;
        boolean zA006;
        Boolean bool6;
        int i3;
        C03R c03r2;
        EnumC198489Zf enumC198489Zf;
        int iValueOf;
        C74D c74d;
        AnonymousClass289 anonymousClass289;
        boolean z;
        Integer nullableInteger;
        C6FS c6fs;
        String string;
        CharSequence string2;
        HT1 ht1A00;
        int i4;
        C142566lf c142566lfA01;
        int integer;
        int iIntValue;
        int i5;
        int integer2;
        int i6;
        String str;
        String string3;
        int i7;
        Object[] objArr;
        HT1 ht1A002;
        int i8;
        String string4;
        HT1 ht1A003;
        int i9;
        HT1 ht1A004;
        int i10;
        String string5;
        int i11;
        HT1 ht1A005;
        int i12;
        String string6;
        FGN fgn;
        String str2;
        HeterogeneousMap heterogeneousMapA02;
        CommunityRoleParticipantMetadata communityRoleParticipantMetadata;
        C03R c03rA03;
        String str3;
        boolean z2;
        C6FS c6fs2;
        C03R c03r3;
        C6FS c6fs3;
        String string7;
        int i13;
        Pj8 pj8;
        String str4;
        boolean zAc4;
        int i14;
        CharSequence charSequenceA01;
        C7JM c7jm;
        C35821gg c35821ggA00;
        ThreadPreviewParams threadPreviewParams;
        C7JU c7ju;
        String str5;
        HT1 ht1A006;
        int i15;
        String string8;
        String string9;
        HT1 ht1A007;
        int i16;
        Object[] objArr2;
        String str6;
        HT1 ht1A008;
        int i17;
        C41594JkA c41594JkA;
        C9IE c9ie;
        Capabilities capabilities2;
        String string10;
        HT1 ht1A009;
        int i18;
        Pj8 pj82;
        C35821gg c35821gg;
        C9I7 c9i7;
        HeterogeneousMap heterogeneousMapA00;
        Pj8 pj83;
        Capabilities capabilities3;
        Capabilities capabilities4;
        Pj8 pj84;
        String string11;
        HeterogeneousMap heterogeneousMapA022;
        CommunityRoleParticipantMetadata communityRoleParticipantMetadata2;
        EnumC182658ij enumC182658ij;
        int iOrdinal;
        boolean z3;
        String string12;
        HT1 ht1A0010;
        int i19;
        C6FS c6fs4;
        int iCeil;
        HT1 ht1A0011;
        int i20;
        boolean zA0F;
        TreeWithGraphQL treeWithGraphQLA02;
        C1517178b c1517178b = ((C78a) C1Y5.A00("com_facebook_messaging_msys_thread_plugins_interfaces_composer_localcomposerreplacement_LocalComposerReplacementInterfaceSpec", "MTV", new Object[]{interfaceC162797jO, fbUserSession, capabilities})).A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1517178b.A09;
        c1ye.A05("messaging.msys.thread.composer.localcomposerreplacement.LocalComposerReplacementInterfaceSpec", "getComposerReplacement");
        try {
            if (c1517178b.A02 == null) {
                try {
                    atomicInteger.getAndIncrement();
                    String strA00 = C18M.A00(1145);
                    c1ye.A02("messaging.channels.pause.communitydeprecationhintcard.CommunityDeprecationComposerReplacementImplementation");
                    try {
                        Boolean boolBZU = c1517178b.A08.BZU(strA00);
                        if (boolBZU != null) {
                            zA00 = boolBZU.booleanValue();
                        } else {
                            int i21 = C1Y5.A00;
                            zA00 = (C2Ua.A00 != i21 || (bool = C2Ua.A01) == null) ? C2Ua.A00(c1ye, atomicInteger, i21) : bool.booleanValue();
                        }
                        if (zA00) {
                            InterfaceC162797jO interfaceC162797jO2 = c1517178b.A0A;
                            FbUserSession fbUserSession2 = c1517178b.A07;
                            C24750yX.A0G(interfaceC162797jO2, 0);
                            C24750yX.A0G(fbUserSession2, 1);
                            ThreadMetadata threadMetadataB032 = interfaceC162797jO2.B03();
                            if (C24750yX.areEqual(threadMetadataB032 != null ? threadMetadataB032.A00.A0B(-2037297419) : null, "paused_for_cc_deprecation")) {
                                C272118f.A01(82554);
                                Object obj5 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326313698679844L) ? C1Y5.A02 : C1Y5.A03;
                                c1517178b.A02 = obj5;
                                long j4 = c1ye.A00;
                                if (Systrace.A0F(j4)) {
                                    C0CT.A00(j4, -1763805368);
                                }
                                obj = c1517178b.A02;
                                obj2 = C1Y5.A03;
                                if (!(obj != obj2)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.channels.pause.communitydeprecationhintcard.CommunityDeprecationComposerReplacementImplementation", "getComposerReplacement");
                                    try {
                                        try {
                                            InterfaceC162797jO interfaceC162797jO3 = c1517178b.A0A;
                                            C24750yX.A0G(interfaceC162797jO3, 0);
                                            ThreadMetadata threadMetadataB033 = interfaceC162797jO3.B03();
                                            if (threadMetadataB033 == null || (treeWithGraphQLA02 = threadMetadataB033.A00.A02(930903576)) == null) {
                                                c03r = null;
                                            } else {
                                                TreeWithGraphQL treeWithGraphQLA01 = treeWithGraphQLA02.A01(1223088227);
                                                C24750yX.A0G(treeWithGraphQLA01, 1);
                                                C74D c74d2 = new C74D();
                                                c74d2.A02(treeWithGraphQLA01.A0B(110371416));
                                                c74d2.A0B = treeWithGraphQLA01.A0B(-47177258);
                                                String strA0B = treeWithGraphQLA01.A0B(-815905284);
                                                if (strA0B != null) {
                                                    c74d2.A0E = 0L;
                                                    c74d2.A03(strA0B);
                                                    c74d2.A02 = 1;
                                                    c74d2.A04(C6FS.A0Y.actionName);
                                                }
                                                String strA0B2 = treeWithGraphQLA01.A0B(-546384996);
                                                String strA0B3 = treeWithGraphQLA01.A0B(-1957286624);
                                                if (strA0B2 != null && strA0B3 != null) {
                                                    c74d2.A09 = new C9IE(C6FS.A0Z, strA0B2);
                                                }
                                                c03r = new C03R(31, new C142566lf(c74d2));
                                            }
                                            if (zA0F) {
                                                C0CT.A00(c1ye.A00, 820237276);
                                            }
                                            if (c03r != null) {
                                                return c03r;
                                            }
                                            C4A5 c4a5A03 = C1CO.A03();
                                            ECS ecs = (ECS) interfaceC162797jO;
                                            long j5 = ecs.mResultSet.getLong(0, 43);
                                            boolean z4 = true;
                                            if (!(j5 == 1 || j5 == 8 || j5 == 16)) {
                                                c1516273o.A01.A00.get();
                                                if (!C51682Qq.A01(ecs.mResultSet.getString(0, 0))) {
                                                    Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 99);
                                                    int i22 = C2MT.A05.value;
                                                    if (nullableInteger2 != null && nullableInteger2.intValue() == i22) {
                                                        int i23 = 1;
                                                        if (capabilities.A00(249)) {
                                                            C272118f.A01(82554);
                                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324179100718455L)) {
                                                                z3 = false;
                                                                string12 = c1516273o.A00().getString(2132023283);
                                                                ht1A0010 = c1516273o.A00();
                                                                i19 = 2132023282;
                                                            } else {
                                                                z3 = true;
                                                                string12 = null;
                                                                ht1A0010 = c1516273o.A00();
                                                                i19 = 2132023281;
                                                            }
                                                            String string13 = ht1A0010.getString(i19);
                                                            C24750yX.A0F(string13);
                                                            if (z3) {
                                                                i23 = 2;
                                                                c6fs4 = C6FS.A0x;
                                                            } else {
                                                                c6fs4 = C6FS.A0y;
                                                            }
                                                            String str7 = c6fs4.actionName;
                                                            c74d = new C74D();
                                                            c74d.A02(string12);
                                                            c74d.A0E = 0L;
                                                            c74d.A02 = i23;
                                                            c74d.A04(str7);
                                                            c74d.A03(string13);
                                                            c74d.A06 = AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
                                                            i3 = 20;
                                                        }
                                                        return new C03R(iValueOf, c142566lfA01);
                                                    }
                                                    Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(0, 99);
                                                    if (i == 18) {
                                                        boolean z5 = true;
                                                        if (!capabilities.A00(202) && ((Map) C2MT.A00.getValue()).get(nullableInteger3) != C2MT.A04) {
                                                            z5 = false;
                                                        }
                                                        if (!z5) {
                                                            if (!ecs.mResultSet.getBoolean(0, 25)) {
                                                                i3 = 6;
                                                                if (C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(0, 79), true) || !C5OR.A04(i)) {
                                                                    if (ecs.mResultSet.getBoolean(0, 85) && C5OR.A05(i) && !C5OR.A04(i)) {
                                                                        String strA01 = AbstractC65092x8.A01(context, (C45661za) C272118f.A01(16709));
                                                                        C24750yX.A0C(strA01);
                                                                        boolean zIsEmpty = list.isEmpty();
                                                                        HT1 ht1A0012 = c1516273o.A00();
                                                                        String string14 = zIsEmpty ? ht1A0012.getString(2132021875, strA01) : ht1A0012.getString(2132021872, strA01, ((C5W0) AbstractC12100Xa.A0U(list)).A0A);
                                                                        C24750yX.A0F(string14);
                                                                        ThreadPreviewParams threadPreviewParams2 = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                                                                        String strValueOf = String.valueOf((threadPreviewParams2 == null || (pj84 = threadPreviewParams2.A01) == null) ? null : pj84.mValue);
                                                                        C139736gO c139736gO = (C139736gO) AbstractC272018e.A05(67786);
                                                                        String string15 = ecs.mResultSet.getString(0, 0);
                                                                        C24750yX.A0C(string15);
                                                                        c139736gO.A0F(null, string15, strValueOf);
                                                                        iValueOf = 9;
                                                                        c74d = new C74D();
                                                                        c74d.A02(c1516273o.A00().getString(2132021873));
                                                                        c74d.A0B = string14;
                                                                        c74d.A0E = 0L;
                                                                        c74d.A03(c1516273o.A00().getString(2132021871));
                                                                        c74d.A04(C6FS.A25.actionName);
                                                                        c74d.A02 = 1;
                                                                    } else {
                                                                        C5W0 c5w02 = (C5W0) AbstractC12100Xa.A0V(list);
                                                                        C5W0 c5w03 = c5w0;
                                                                        boolean z6 = false;
                                                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159457376021629L) && !C5OR.A04(i) && C5OR.A05(i) && c5w0 != null && (capabilities3 = c5w0.A04) != null && capabilities3.A00(80) && ((list.isEmpty() || (c5w03 = (C5W0) AbstractC12100Xa.A0U(list)) != null) && (capabilities4 = c5w03.A04) != null && capabilities4.A00(83))) {
                                                                            z6 = true;
                                                                        }
                                                                        if (z6) {
                                                                            ThreadPreviewParams threadPreviewParams3 = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                                                                            C139736gO.A07((C139736gO) AbstractC272018e.A05(67786), null, ecs.mResultSet.getString(0, 0), String.valueOf((threadPreviewParams3 == null || (pj83 = threadPreviewParams3.A01) == null) ? null : pj83.mValue));
                                                                            iValueOf = 8;
                                                                            c74d = new C74D();
                                                                            c74d.A0B = c1516273o.A00().getString(2132021486);
                                                                            c74d.A0E = 0L;
                                                                            c74d.A03(c1516273o.A00().getString(2132021485));
                                                                            c74d.A04(C6FS.A25.actionName);
                                                                            c74d.A02 = 1;
                                                                            c74d.A06 = 700;
                                                                            C35821gg c35821ggA002 = C35811gf.A00();
                                                                            anonymousClass289 = C7JT.A01;
                                                                            C7JT c7jt = new C7JT();
                                                                            c7jt.A00 = true;
                                                                            c9i7 = c7jt;
                                                                            c35821gg = c35821ggA002;
                                                                        } else if (!ecs.mResultSet.getBoolean(0, 84) || ecs.mResultSet.getBoolean(0, 85) || !C5OR.A05(i) || C5OR.A04(i)) {
                                                                            boolean z7 = false;
                                                                            if (i == 5 && !capabilities.A00(213)) {
                                                                                C5W0 c5w04 = (C5W0) AbstractC12100Xa.A0V(list);
                                                                                if (c5w04 == null) {
                                                                                    z7 = true;
                                                                                } else {
                                                                                    Capabilities capabilities5 = c5w04.A04;
                                                                                    if (capabilities5 != null && capabilities5.A00(88)) {
                                                                                        z7 = true;
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (z7) {
                                                                                iValueOf = 10;
                                                                                c74d = new C74D();
                                                                                c74d.A02(c1516273o.A00().getString(2132019101));
                                                                                ht1A00 = c1516273o.A00();
                                                                                i4 = 2132019100;
                                                                            } else {
                                                                                boolean z8 = false;
                                                                                if (i == 5 && capabilities.A00(271)) {
                                                                                    z8 = true;
                                                                                }
                                                                                if (z8) {
                                                                                    iValueOf = 10;
                                                                                    c74d = new C74D();
                                                                                    ht1A009 = c1516273o.A00();
                                                                                    i18 = 2132025274;
                                                                                } else {
                                                                                    boolean z9 = false;
                                                                                    if (i == 5 && capabilities.A00(272)) {
                                                                                        z9 = true;
                                                                                    }
                                                                                    if (z9) {
                                                                                        iValueOf = 10;
                                                                                        c74d = new C74D();
                                                                                        if (list.isEmpty()) {
                                                                                            ht1A009 = c1516273o.A00();
                                                                                            i18 = 2132025271;
                                                                                        } else {
                                                                                            string10 = c1516273o.A00().getString(2132025273, ((C5W0) AbstractC12100Xa.A0U(list)).A0A);
                                                                                            c74d.A02(string10);
                                                                                            ht1A00 = c1516273o.A00();
                                                                                            i4 = 2132025272;
                                                                                        }
                                                                                    } else if (!C65p.A00(i) && capabilities.A00(21)) {
                                                                                        boolean z10 = true;
                                                                                        if (!list.isEmpty() && ((capabilities2 = ((C5W0) list.get(0)).A04) == null || !capabilities2.A00(1))) {
                                                                                            z10 = false;
                                                                                        }
                                                                                        if (z10) {
                                                                                            c1516273o.A04.A00.get();
                                                                                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341276627835586L)) {
                                                                                                if (i != 2 && list.size() <= 1) {
                                                                                                    z4 = false;
                                                                                                }
                                                                                                iValueOf = 21;
                                                                                                c74d = new C74D();
                                                                                                c74d.A01 = z4 ? 10 : 4;
                                                                                                C0M4 c0m4 = c1516273o.A03.A00;
                                                                                                C41594JkA c41594JkA2 = (C41594JkA) c0m4.get();
                                                                                                if (z4) {
                                                                                                    str5 = "Interop";
                                                                                                    if ("Interop".equals(ecs.mResultSet.getString(0, 3))) {
                                                                                                        ht1A006 = C41594JkA.A00(c41594JkA2);
                                                                                                        i15 = 2132025907;
                                                                                                    } else {
                                                                                                        boolean zA007 = ((C1YA) c41594JkA2.A00.A00.get()).A00();
                                                                                                        ht1A006 = C41594JkA.A00(c41594JkA2);
                                                                                                        i15 = 2132025895;
                                                                                                        if (zA007) {
                                                                                                            i15 = 2132025921;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    str5 = "Interop";
                                                                                                    if (!list.isEmpty() && (str6 = ((C5W0) list.get(0)).A07) != null && !AbstractC18130li.A0Q(str6)) {
                                                                                                        if (((C1YA) c41594JkA2.A00.A00.get()).A00()) {
                                                                                                            ht1A008 = C41594JkA.A00(c41594JkA2);
                                                                                                            i17 = 2132025922;
                                                                                                        } else if ("Interop".equals(ecs.mResultSet.getString(0, 3))) {
                                                                                                            string8 = ((C5W0) list.get(0)).A07;
                                                                                                            C24750yX.A0C(string8);
                                                                                                            String string16 = ecs.mResultSet.getString(0, 114);
                                                                                                            if (string16 == null || string16.length() == 0) {
                                                                                                                ht1A007 = C41594JkA.A00(c41594JkA2);
                                                                                                                i16 = 2132025897;
                                                                                                            } else {
                                                                                                                ht1A007 = C41594JkA.A00(c41594JkA2);
                                                                                                                i16 = 2132025896;
                                                                                                                objArr2 = new Object[]{string8, string16};
                                                                                                                string9 = ht1A007.getString(i16, objArr2);
                                                                                                                C24750yX.A0C(string9);
                                                                                                                c74d.A0B = string9;
                                                                                                                c41594JkA = (C41594JkA) c0m4.get();
                                                                                                                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                                                                                                C1DO c1do = C1DO.A0A;
                                                                                                                boolean zAcD = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36323491905229058L);
                                                                                                                boolean zAcD2 = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 36323491905097985L);
                                                                                                                boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
                                                                                                                boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326622936718519L);
                                                                                                                c9ie = null;
                                                                                                                if (!((C1YA) c41594JkA.A00.A00.get()).A00()) {
                                                                                                                    String string17 = C41594JkA.A00(c41594JkA).getString(2132031392);
                                                                                                                    C24750yX.A0C(string17);
                                                                                                                    c9ie = new C9IE(C6FS.A1h, string17);
                                                                                                                }
                                                                                                                c74d.A09 = c9ie;
                                                                                                                c74d.A0E = 1L;
                                                                                                                c74d.A04((z4 ? C6FS.A1C : C6FS.A0K).actionName);
                                                                                                                c74d.A03(c1516273o.A00().getString(z4 ? 2132026295 : 2132025699));
                                                                                                                c74d.A02 = 6;
                                                                                                                c74d.A0F = 2L;
                                                                                                                c74d.A06(C6FS.A0i.actionName);
                                                                                                                c74d.A05(c1516273o.A00().getString(2132025931));
                                                                                                                c74d.A03 = 6;
                                                                                                                c74d.A0G = 3L;
                                                                                                                String str8 = C6FS.A02.actionName;
                                                                                                                c74d.A0N = str8;
                                                                                                                C2N6.A07(str8, "cta3Type");
                                                                                                                String string18 = c1516273o.A00().getString(2132025929);
                                                                                                                c74d.A0M = string18;
                                                                                                                C2N6.A07(string18, "cta3Title");
                                                                                                                c74d.A04 = 2;
                                                                                                                i6 = 800;
                                                                                                                if (z4) {
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            ht1A008 = C41594JkA.A00(c41594JkA2);
                                                                                                            i17 = 2132025900;
                                                                                                        }
                                                                                                        string9 = ht1A008.getString(i17, ((C5W0) list.get(0)).A07);
                                                                                                        C24750yX.A0F(string9);
                                                                                                        c74d.A0B = string9;
                                                                                                        c41594JkA = (C41594JkA) c0m4.get();
                                                                                                        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                                                                                                        C1DO c1do2 = C1DO.A0A;
                                                                                                        boolean zAcD3 = ((MobileConfigUnsafeContext) interfaceC90164IoA082).AcD(c1do2, 36323491905229058L);
                                                                                                        boolean zAcD22 = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do2, 36323491905097985L);
                                                                                                        boolean zBooleanValue2 = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
                                                                                                        boolean zAc422 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326622936718519L);
                                                                                                        c9ie = null;
                                                                                                        if (!((C1YA) c41594JkA.A00.A00.get()).A00()) {
                                                                                                        }
                                                                                                        c74d.A09 = c9ie;
                                                                                                        c74d.A0E = 1L;
                                                                                                        c74d.A04((z4 ? C6FS.A1C : C6FS.A0K).actionName);
                                                                                                        c74d.A03(c1516273o.A00().getString(z4 ? 2132026295 : 2132025699));
                                                                                                        c74d.A02 = 6;
                                                                                                        c74d.A0F = 2L;
                                                                                                        c74d.A06(C6FS.A0i.actionName);
                                                                                                        c74d.A05(c1516273o.A00().getString(2132025931));
                                                                                                        c74d.A03 = 6;
                                                                                                        c74d.A0G = 3L;
                                                                                                        String str82 = C6FS.A02.actionName;
                                                                                                        c74d.A0N = str82;
                                                                                                        C2N6.A07(str82, "cta3Type");
                                                                                                        String string182 = c1516273o.A00().getString(2132025929);
                                                                                                        c74d.A0M = string182;
                                                                                                        C2N6.A07(string182, "cta3Title");
                                                                                                        c74d.A04 = 2;
                                                                                                        i6 = 800;
                                                                                                        if (z4) {
                                                                                                        }
                                                                                                    } else if (((C1YA) c41594JkA2.A00.A00.get()).A00()) {
                                                                                                        ht1A006 = C41594JkA.A00(c41594JkA2);
                                                                                                        i15 = 2132025923;
                                                                                                    } else if ("Interop".equals(ecs.mResultSet.getString(0, 3))) {
                                                                                                        string8 = ecs.mResultSet.getString(0, 114);
                                                                                                        if (string8 == null || string8.length() == 0) {
                                                                                                            string9 = C41594JkA.A00(c41594JkA2).getString(2132025898);
                                                                                                            C24750yX.A0C(string9);
                                                                                                            c74d.A0B = string9;
                                                                                                            c41594JkA = (C41594JkA) c0m4.get();
                                                                                                            InterfaceC90164Io interfaceC90164IoA0822 = C1CO.A08();
                                                                                                            C1DO c1do22 = C1DO.A0A;
                                                                                                            boolean zAcD32 = ((MobileConfigUnsafeContext) interfaceC90164IoA0822).AcD(c1do22, 36323491905229058L);
                                                                                                            boolean zAcD222 = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do22, 36323491905097985L);
                                                                                                            boolean zBooleanValue22 = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
                                                                                                            boolean zAc4222 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326622936718519L);
                                                                                                            c9ie = null;
                                                                                                            if (!((C1YA) c41594JkA.A00.A00.get()).A00() && ((!z4 || zAcD32) && !str5.equals(ecs.mResultSet.getString(0, 3)) && zAcD222 && (zAc4222 || !zBooleanValue22))) {
                                                                                                                String string172 = C41594JkA.A00(c41594JkA).getString(2132031392);
                                                                                                                C24750yX.A0C(string172);
                                                                                                                c9ie = new C9IE(C6FS.A1h, string172);
                                                                                                            }
                                                                                                            c74d.A09 = c9ie;
                                                                                                            c74d.A0E = 1L;
                                                                                                            c74d.A04((z4 ? C6FS.A1C : C6FS.A0K).actionName);
                                                                                                            c74d.A03(c1516273o.A00().getString(z4 ? 2132026295 : 2132025699));
                                                                                                            c74d.A02 = 6;
                                                                                                            c74d.A0F = 2L;
                                                                                                            c74d.A06(C6FS.A0i.actionName);
                                                                                                            c74d.A05(c1516273o.A00().getString(2132025931));
                                                                                                            c74d.A03 = 6;
                                                                                                            c74d.A0G = 3L;
                                                                                                            String str822 = C6FS.A02.actionName;
                                                                                                            c74d.A0N = str822;
                                                                                                            C2N6.A07(str822, "cta3Type");
                                                                                                            String string1822 = c1516273o.A00().getString(2132025929);
                                                                                                            c74d.A0M = string1822;
                                                                                                            C2N6.A07(string1822, "cta3Title");
                                                                                                            c74d.A04 = 2;
                                                                                                            i6 = 800;
                                                                                                            if (z4) {
                                                                                                                i6 = 50;
                                                                                                            }
                                                                                                        } else {
                                                                                                            ht1A007 = C41594JkA.A00(c41594JkA2);
                                                                                                            i16 = 2132025899;
                                                                                                        }
                                                                                                    } else {
                                                                                                        ht1A006 = C41594JkA.A00(c41594JkA2);
                                                                                                        i15 = 2132025901;
                                                                                                    }
                                                                                                    objArr2 = new Object[]{string8};
                                                                                                    string9 = ht1A007.getString(i16, objArr2);
                                                                                                    C24750yX.A0C(string9);
                                                                                                    c74d.A0B = string9;
                                                                                                    c41594JkA = (C41594JkA) c0m4.get();
                                                                                                    InterfaceC90164Io interfaceC90164IoA08222 = C1CO.A08();
                                                                                                    C1DO c1do222 = C1DO.A0A;
                                                                                                    boolean zAcD322 = ((MobileConfigUnsafeContext) interfaceC90164IoA08222).AcD(c1do222, 36323491905229058L);
                                                                                                    boolean zAcD2222 = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do222, 36323491905097985L);
                                                                                                    boolean zBooleanValue222 = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
                                                                                                    boolean zAc42222 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326622936718519L);
                                                                                                    c9ie = null;
                                                                                                    if (!((C1YA) c41594JkA.A00.A00.get()).A00()) {
                                                                                                    }
                                                                                                    c74d.A09 = c9ie;
                                                                                                    c74d.A0E = 1L;
                                                                                                    c74d.A04((z4 ? C6FS.A1C : C6FS.A0K).actionName);
                                                                                                    c74d.A03(c1516273o.A00().getString(z4 ? 2132026295 : 2132025699));
                                                                                                    c74d.A02 = 6;
                                                                                                    c74d.A0F = 2L;
                                                                                                    c74d.A06(C6FS.A0i.actionName);
                                                                                                    c74d.A05(c1516273o.A00().getString(2132025931));
                                                                                                    c74d.A03 = 6;
                                                                                                    c74d.A0G = 3L;
                                                                                                    String str8222 = C6FS.A02.actionName;
                                                                                                    c74d.A0N = str8222;
                                                                                                    C2N6.A07(str8222, "cta3Type");
                                                                                                    String string18222 = c1516273o.A00().getString(2132025929);
                                                                                                    c74d.A0M = string18222;
                                                                                                    C2N6.A07(string18222, "cta3Title");
                                                                                                    c74d.A04 = 2;
                                                                                                    i6 = 800;
                                                                                                    if (z4) {
                                                                                                    }
                                                                                                }
                                                                                                string9 = ht1A006.getString(i15);
                                                                                                C24750yX.A0F(string9);
                                                                                                c74d.A0B = string9;
                                                                                                c41594JkA = (C41594JkA) c0m4.get();
                                                                                                InterfaceC90164Io interfaceC90164IoA082222 = C1CO.A08();
                                                                                                C1DO c1do2222 = C1DO.A0A;
                                                                                                boolean zAcD3222 = ((MobileConfigUnsafeContext) interfaceC90164IoA082222).AcD(c1do2222, 36323491905229058L);
                                                                                                boolean zAcD22222 = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do2222, 36323491905097985L);
                                                                                                boolean zBooleanValue2222 = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
                                                                                                boolean zAc422222 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326622936718519L);
                                                                                                c9ie = null;
                                                                                                if (!((C1YA) c41594JkA.A00.A00.get()).A00()) {
                                                                                                }
                                                                                                c74d.A09 = c9ie;
                                                                                                c74d.A0E = 1L;
                                                                                                c74d.A04((z4 ? C6FS.A1C : C6FS.A0K).actionName);
                                                                                                c74d.A03(c1516273o.A00().getString(z4 ? 2132026295 : 2132025699));
                                                                                                c74d.A02 = 6;
                                                                                                c74d.A0F = 2L;
                                                                                                c74d.A06(C6FS.A0i.actionName);
                                                                                                c74d.A05(c1516273o.A00().getString(2132025931));
                                                                                                c74d.A03 = 6;
                                                                                                c74d.A0G = 3L;
                                                                                                String str82222 = C6FS.A02.actionName;
                                                                                                c74d.A0N = str82222;
                                                                                                C2N6.A07(str82222, "cta3Type");
                                                                                                String string182222 = c1516273o.A00().getString(2132025929);
                                                                                                c74d.A0M = string182222;
                                                                                                C2N6.A07(string182222, "cta3Title");
                                                                                                c74d.A04 = 2;
                                                                                                i6 = 800;
                                                                                                if (z4) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else if (i == 153) {
                                                                                        C53222Yx c53222Yx = (C53222Yx) C272118f.A01(68618);
                                                                                        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66203);
                                                                                        C03R c03rA032 = A03(list);
                                                                                        Object objA00 = heterogeneousMap2.A00(AnonymousClass621.A03);
                                                                                        C159577dz c159577dz = objA00 instanceof C159577dz ? (C159577dz) objA00 : null;
                                                                                        boolean zAc43 = ((MobileConfigUnsafeContext) C53222Yx.A00(c53222Yx)).Ac4(36318990788148060L);
                                                                                        String str9 = c159577dz != null ? c159577dz.A00 : null;
                                                                                        if (zAc43) {
                                                                                            c6fs3 = C6FS.A14;
                                                                                            string7 = context.getString(2132021664);
                                                                                            C24750yX.A0C(string7);
                                                                                            i13 = 4;
                                                                                        } else {
                                                                                            ThreadPreviewParams threadPreviewParams4 = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                                                                                            String str10 = (threadPreviewParams4 == null || (pj8 = threadPreviewParams4.A01) == null) ? null : pj8.mValue;
                                                                                            if (C24750yX.areEqual(str10, Pj8.A0b.mValue) || C24750yX.areEqual(str10, Pj8.A0f.mValue) || C24750yX.areEqual(str10, Pj8.A0o.mValue)) {
                                                                                                z2 = true;
                                                                                                if ((!C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(0, 58), true) || C24750yX.areEqual(str10, Pj8.A0l.mValue)) && !z2) {
                                                                                                    C6FS c6fs5 = C6FS.A0h;
                                                                                                    String string19 = context.getString(2132021663);
                                                                                                    C24750yX.A0C(string19);
                                                                                                    C7JM c7jm2 = new C7JM(c6fs5, string19, str9 != null ? 4 : 2, 0L);
                                                                                                    c6fs2 = C6FS.A14;
                                                                                                    String string20 = context.getString(2132021664);
                                                                                                    C24750yX.A0C(string20);
                                                                                                    if (!C24750yX.areEqual(str9, c6fs2.actionName)) {
                                                                                                        int i24 = str9 != null ? 7 : 1;
                                                                                                        c03r3 = new C03R(c7jm2, new C7JM(c6fs2, string20, i24, 1L));
                                                                                                        iValueOf = 8;
                                                                                                        c74d = new C74D();
                                                                                                        if (c03rA032 == null) {
                                                                                                            str4 = (String) c03rA032.first;
                                                                                                            Boolean bool7 = (Boolean) c03rA032.second;
                                                                                                            boolean zBooleanValue3 = bool7 != null ? bool7.booleanValue() : false;
                                                                                                            zAc4 = ((MobileConfigUnsafeContext) C53222Yx.A00(c53222Yx)).Ac4(36318990788148060L);
                                                                                                            C24750yX.A0G(migColorScheme, 2);
                                                                                                            if (zAc4) {
                                                                                                                i14 = 2132034254;
                                                                                                            } else if (str4 == null || AbstractC18130li.A0Q(str4)) {
                                                                                                                i14 = 2132034253;
                                                                                                            } else {
                                                                                                                charSequenceA01 = C22727AqX.A00.A01(context, fbUserSession, migColorScheme, AbstractC165597oP.A00(46), str4, null, 2132034252, zBooleanValue3, false);
                                                                                                                c74d.A02(charSequenceA01);
                                                                                                                C7JM c7jm3 = (C7JM) c03r3.first;
                                                                                                                c74d.A0E = Long.valueOf(c7jm3.A01);
                                                                                                                c74d.A04(c7jm3.A02.actionName);
                                                                                                                c74d.A03(c7jm3.A03);
                                                                                                                c74d.A02 = c7jm3.A00;
                                                                                                                c7jm = (C7JM) c03r3.second;
                                                                                                                if (c7jm != null) {
                                                                                                                    c74d.A0F = Long.valueOf(c7jm.A01);
                                                                                                                    c74d.A06(c7jm.A02.actionName);
                                                                                                                    c74d.A05(c7jm.A03);
                                                                                                                    c74d.A03 = c7jm.A00;
                                                                                                                    Integer num = C0RG.A01;
                                                                                                                    c74d.A0D = num;
                                                                                                                    C2N6.A07(num, "clientBannerButtonLayout");
                                                                                                                    C74D.A00(c74d, "clientBannerButtonLayout");
                                                                                                                }
                                                                                                                c74d.A06 = 700;
                                                                                                                c35821ggA00 = C35811gf.A00();
                                                                                                                AnonymousClass289 anonymousClass2892 = C7JU.A01;
                                                                                                                threadPreviewParams = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                                                                                                                if (threadPreviewParams == null) {
                                                                                                                    Pj8 pj85 = threadPreviewParams.A01;
                                                                                                                    String str11 = pj85 != null ? pj85.mValue : null;
                                                                                                                    c7ju = new C7JU();
                                                                                                                    c7ju.A00 = str11;
                                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                } else {
                                                                                                                    c7ju = null;
                                                                                                                }
                                                                                                                c35821ggA00.A02(anonymousClass2892, c7ju);
                                                                                                            }
                                                                                                            charSequenceA01 = context.getString(i14);
                                                                                                            C24750yX.A0C(charSequenceA01);
                                                                                                            c74d.A02(charSequenceA01);
                                                                                                            C7JM c7jm32 = (C7JM) c03r3.first;
                                                                                                            c74d.A0E = Long.valueOf(c7jm32.A01);
                                                                                                            c74d.A04(c7jm32.A02.actionName);
                                                                                                            c74d.A03(c7jm32.A03);
                                                                                                            c74d.A02 = c7jm32.A00;
                                                                                                            c7jm = (C7JM) c03r3.second;
                                                                                                            if (c7jm != null) {
                                                                                                            }
                                                                                                            c74d.A06 = 700;
                                                                                                            c35821ggA00 = C35811gf.A00();
                                                                                                            AnonymousClass289 anonymousClass28922 = C7JU.A01;
                                                                                                            threadPreviewParams = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                                                                                                            if (threadPreviewParams == null) {
                                                                                                            }
                                                                                                            c35821ggA00.A02(anonymousClass28922, c7ju);
                                                                                                        } else {
                                                                                                            str4 = null;
                                                                                                        }
                                                                                                        zAc4 = ((MobileConfigUnsafeContext) C53222Yx.A00(c53222Yx)).Ac4(36318990788148060L);
                                                                                                        C24750yX.A0G(migColorScheme, 2);
                                                                                                        if (zAc4) {
                                                                                                        }
                                                                                                        charSequenceA01 = context.getString(i14);
                                                                                                        C24750yX.A0C(charSequenceA01);
                                                                                                        c74d.A02(charSequenceA01);
                                                                                                        C7JM c7jm322 = (C7JM) c03r3.first;
                                                                                                        c74d.A0E = Long.valueOf(c7jm322.A01);
                                                                                                        c74d.A04(c7jm322.A02.actionName);
                                                                                                        c74d.A03(c7jm322.A03);
                                                                                                        c74d.A02 = c7jm322.A00;
                                                                                                        c7jm = (C7JM) c03r3.second;
                                                                                                        if (c7jm != null) {
                                                                                                        }
                                                                                                        c74d.A06 = 700;
                                                                                                        c35821ggA00 = C35811gf.A00();
                                                                                                        AnonymousClass289 anonymousClass289222 = C7JU.A01;
                                                                                                        threadPreviewParams = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                                                                                                        if (threadPreviewParams == null) {
                                                                                                        }
                                                                                                        c35821ggA00.A02(anonymousClass289222, c7ju);
                                                                                                    }
                                                                                                } else {
                                                                                                    c6fs3 = C6FS.A14;
                                                                                                    string7 = context.getString(2132021664);
                                                                                                    C24750yX.A0C(string7);
                                                                                                    if (!C24750yX.areEqual(str9, c6fs3.actionName)) {
                                                                                                        i13 = 1;
                                                                                                        if (str9 != null) {
                                                                                                            i13 = 7;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                z2 = false;
                                                                                                if (C24750yX.areEqual(str10, Pj8.A0n.mValue)) {
                                                                                                }
                                                                                                if (C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(0, 58), true)) {
                                                                                                    C6FS c6fs52 = C6FS.A0h;
                                                                                                    String string192 = context.getString(2132021663);
                                                                                                    C24750yX.A0C(string192);
                                                                                                    C7JM c7jm22 = new C7JM(c6fs52, string192, str9 != null ? 4 : 2, 0L);
                                                                                                    c6fs2 = C6FS.A14;
                                                                                                    String string202 = context.getString(2132021664);
                                                                                                    C24750yX.A0C(string202);
                                                                                                    if (!C24750yX.areEqual(str9, c6fs2.actionName)) {
                                                                                                    }
                                                                                                } else {
                                                                                                    C6FS c6fs522 = C6FS.A0h;
                                                                                                    String string1922 = context.getString(2132021663);
                                                                                                    C24750yX.A0C(string1922);
                                                                                                    C7JM c7jm222 = new C7JM(c6fs522, string1922, str9 != null ? 4 : 2, 0L);
                                                                                                    c6fs2 = C6FS.A14;
                                                                                                    String string2022 = context.getString(2132021664);
                                                                                                    C24750yX.A0C(string2022);
                                                                                                    if (!C24750yX.areEqual(str9, c6fs2.actionName)) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        c03r3 = new C03R(new C7JM(c6fs3, string7, i13, 0L), null);
                                                                                        iValueOf = 8;
                                                                                        c74d = new C74D();
                                                                                        if (c03rA032 == null) {
                                                                                        }
                                                                                        zAc4 = ((MobileConfigUnsafeContext) C53222Yx.A00(c53222Yx)).Ac4(36318990788148060L);
                                                                                        C24750yX.A0G(migColorScheme, 2);
                                                                                        if (zAc4) {
                                                                                        }
                                                                                        charSequenceA01 = context.getString(i14);
                                                                                        C24750yX.A0C(charSequenceA01);
                                                                                        c74d.A02(charSequenceA01);
                                                                                        C7JM c7jm3222 = (C7JM) c03r3.first;
                                                                                        c74d.A0E = Long.valueOf(c7jm3222.A01);
                                                                                        c74d.A04(c7jm3222.A02.actionName);
                                                                                        c74d.A03(c7jm3222.A03);
                                                                                        c74d.A02 = c7jm3222.A00;
                                                                                        c7jm = (C7JM) c03r3.second;
                                                                                        if (c7jm != null) {
                                                                                        }
                                                                                        c74d.A06 = 700;
                                                                                        c35821ggA00 = C35811gf.A00();
                                                                                        AnonymousClass289 anonymousClass2892222 = C7JU.A01;
                                                                                        threadPreviewParams = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                                                                                        if (threadPreviewParams == null) {
                                                                                        }
                                                                                        c35821ggA00.A02(anonymousClass2892222, c7ju);
                                                                                    } else if (i != 152) {
                                                                                        String string21 = ecs.mResultSet.getString(0, 123);
                                                                                        Long lValueOf = null;
                                                                                        if (c5w02 == null || string21 == null || (string6 = ecs.mResultSet.getString(0, 124)) == null || !string6.equals(EnumC32491FMj.COMPOSER_BLOCK.toString())) {
                                                                                            c03r2 = null;
                                                                                            if (5 == i || c03r2 == null) {
                                                                                                if (!C5OR.A04(i) && list.size() == 1 && c5w02 != null) {
                                                                                                    boolean z11 = false;
                                                                                                    if (EnumC28011By.A01(ecs.mResultSet.getString(0, 6)) != EnumC28011By.A0N) {
                                                                                                        z11 = true;
                                                                                                        int iOrdinal2 = c5w02.A01().ordinal();
                                                                                                        boolean z12 = true;
                                                                                                        if (iOrdinal2 != 5 && iOrdinal2 != 6 && iOrdinal2 != 7) {
                                                                                                            z12 = false;
                                                                                                        }
                                                                                                        if (z12) {
                                                                                                            iValueOf = 4;
                                                                                                            c74d = new C74D();
                                                                                                            if (iOrdinal2 != 5) {
                                                                                                                if (iOrdinal2 == 6) {
                                                                                                                    i11 = 114;
                                                                                                                    String string22 = ecs.mResultSet.getString(0, 114);
                                                                                                                    if (string22 == null || string22.length() == 0) {
                                                                                                                        ht1A004 = c1516273o.A00();
                                                                                                                        i10 = 2132020658;
                                                                                                                    } else {
                                                                                                                        ht1A005 = c1516273o.A00();
                                                                                                                        i12 = 2132020657;
                                                                                                                        string5 = ht1A005.getString(i12, ecs.mResultSet.getString(0, i11));
                                                                                                                    }
                                                                                                                } else if (iOrdinal2 != 7) {
                                                                                                                    ht1A004 = c1516273o.A00();
                                                                                                                    i10 = 2132020659;
                                                                                                                } else {
                                                                                                                    i11 = 114;
                                                                                                                    String string23 = ecs.mResultSet.getString(0, 114);
                                                                                                                    if (string23 == null || string23.length() == 0) {
                                                                                                                        ht1A004 = c1516273o.A00();
                                                                                                                        i10 = 2132020656;
                                                                                                                    } else {
                                                                                                                        ht1A005 = c1516273o.A00();
                                                                                                                        i12 = 2132020655;
                                                                                                                        string5 = ht1A005.getString(i12, ecs.mResultSet.getString(0, i11));
                                                                                                                    }
                                                                                                                }
                                                                                                                c74d.A02(string5);
                                                                                                                i6 = 400;
                                                                                                            } else {
                                                                                                                ht1A004 = c1516273o.A00();
                                                                                                                i10 = 2132020654;
                                                                                                            }
                                                                                                        } else if (EnumC28011By.A01(ecs.mResultSet.getString(0, 6)) == EnumC28011By.A09 && i == 204) {
                                                                                                            iValueOf = 4;
                                                                                                            c74d = new C74D();
                                                                                                            ht1A004 = c1516273o.A00();
                                                                                                            i10 = 2132020652;
                                                                                                        } else {
                                                                                                            C2LD c2ldA01 = c5w02.A01();
                                                                                                            int iOrdinal3 = c2ldA01.ordinal();
                                                                                                            if (iOrdinal3 == 2) {
                                                                                                                enumC198489Zf = EnumC198489Zf.A06;
                                                                                                            } else if (iOrdinal3 == 3) {
                                                                                                                enumC198489Zf = EnumC198489Zf.A08;
                                                                                                            } else if (iOrdinal3 != 4) {
                                                                                                                HeterogeneousMap heterogeneousMapA023 = c5w02.A02();
                                                                                                                C1CQ c1cq = ((C6DA) heterogeneousMapA023.A01(C6DA.A01, C6DA.A02)).A00;
                                                                                                                C0M4 c0m42 = c1516273o.A0A.A00;
                                                                                                                c0m42.get();
                                                                                                                i3 = 15;
                                                                                                                if (C6FZ.A00(c2ldA01, true)) {
                                                                                                                    c74d = new C74D();
                                                                                                                    String str12 = c5w02.A0A;
                                                                                                                    int iOrdinal4 = c1cq.ordinal();
                                                                                                                    if (iOrdinal4 == 5 || iOrdinal4 == 4) {
                                                                                                                        ht1A002 = c1516273o.A00();
                                                                                                                        i8 = 2132031383;
                                                                                                                    } else {
                                                                                                                        ht1A002 = c1516273o.A00();
                                                                                                                        if (iOrdinal4 != 3) {
                                                                                                                            i8 = 2132020652;
                                                                                                                        } else {
                                                                                                                            string4 = ht1A002.getString(2132031384, str12);
                                                                                                                            C24750yX.A0C(string4);
                                                                                                                            c74d.A0B = string4;
                                                                                                                            c74d.A06 = 400;
                                                                                                                            String str13 = c5w02.A06;
                                                                                                                            C24750yX.A0C(str13);
                                                                                                                            c74d.A0H = Long.valueOf(Long.parseLong(str13));
                                                                                                                            c0m42.get();
                                                                                                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323015163793122L)) {
                                                                                                                                if (iOrdinal4 == 5) {
                                                                                                                                    c74d.A0E = 0L;
                                                                                                                                    c74d.A04(C6FS.A1q.actionName);
                                                                                                                                    ht1A003 = c1516273o.A00();
                                                                                                                                    i9 = 2132017965;
                                                                                                                                } else if (iOrdinal4 == 4) {
                                                                                                                                    c74d.A0E = 0L;
                                                                                                                                    c74d.A04(C6FS.A0S.actionName);
                                                                                                                                    c74d.A03(c1516273o.A00().getString(2132019762));
                                                                                                                                } else if (iOrdinal4 == 3) {
                                                                                                                                    c74d.A0E = 0L;
                                                                                                                                    c74d.A04(C6FS.A1j.actionName);
                                                                                                                                    ht1A003 = c1516273o.A00();
                                                                                                                                    i9 = 2132031732;
                                                                                                                                }
                                                                                                                                c74d.A03(ht1A003.getString(i9));
                                                                                                                                c74d.A02 = 1;
                                                                                                                            }
                                                                                                                            if (iOrdinal4 != 5) {
                                                                                                                                i3 = 13;
                                                                                                                            } else if (iOrdinal4 != 4) {
                                                                                                                                i3 = 14;
                                                                                                                                if (iOrdinal4 != 3) {
                                                                                                                                    i3 = 16;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    string4 = ht1A002.getString(i8);
                                                                                                                    C24750yX.A0C(string4);
                                                                                                                    c74d.A0B = string4;
                                                                                                                    c74d.A06 = 400;
                                                                                                                    String str132 = c5w02.A06;
                                                                                                                    C24750yX.A0C(str132);
                                                                                                                    c74d.A0H = Long.valueOf(Long.parseLong(str132));
                                                                                                                    c0m42.get();
                                                                                                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323015163793122L)) {
                                                                                                                    }
                                                                                                                    if (iOrdinal4 != 5) {
                                                                                                                    }
                                                                                                                } else if (c5w02.A00() != C2MA.NOT_BLOCKED) {
                                                                                                                    C272118f.A01(67132);
                                                                                                                    iValueOf = 2;
                                                                                                                    c74d = new C74D();
                                                                                                                    C0M4 c0m43 = c1516273o.A09.A00;
                                                                                                                    if (!((C1YA) c0m43.get()).A00()) {
                                                                                                                        boolean z13 = c5w02.A05 == C0RG.A0B;
                                                                                                                        if (z13) {
                                                                                                                            String str14 = c5w02.A07;
                                                                                                                            string3 = (str14 == null || str14.length() == 0) ? c1516273o.A00().getString(2132019331) : c1516273o.A00().getString(2132019339, str14);
                                                                                                                        } else {
                                                                                                                            C5W0 c5w05 = (C5W0) AbstractC12100Xa.A0Z(list);
                                                                                                                            boolean zA008 = c5w05 == null ? false : C7VT.A00(c5w05.A05);
                                                                                                                            C5W0 c5w06 = (C5W0) AbstractC12100Xa.A0Y(list);
                                                                                                                            if (zA008) {
                                                                                                                                str = c5w06.A07;
                                                                                                                            } else {
                                                                                                                                str = c5w06.A0A;
                                                                                                                                String string24 = z11 ? ecs.mResultSet.getString(0, 114) : null;
                                                                                                                                if (str != null || str.length() == 0) {
                                                                                                                                    string3 = c1516273o.A00().getString(2132019331);
                                                                                                                                } else {
                                                                                                                                    HT1 ht1A0013 = c1516273o.A00();
                                                                                                                                    if (string24 != null) {
                                                                                                                                        i7 = 2132019340;
                                                                                                                                        objArr = new Object[]{str, string24};
                                                                                                                                    } else {
                                                                                                                                        i7 = 2132019338;
                                                                                                                                        objArr = new Object[]{str};
                                                                                                                                    }
                                                                                                                                    string3 = ht1A0013.getString(i7, objArr);
                                                                                                                                }
                                                                                                                                C24750yX.A0F(string3);
                                                                                                                            }
                                                                                                                            if (str != null) {
                                                                                                                                string3 = c1516273o.A00().getString(2132019331);
                                                                                                                                C24750yX.A0F(string3);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        c74d.A02(string3);
                                                                                                                        if (!((C1YA) c0m43.get()).A00()) {
                                                                                                                            boolean z14 = c5w02.A05 == C0RG.A0B;
                                                                                                                            c74d.A0B = z14 ? null : c1516273o.A00().getString(2132019337);
                                                                                                                            c74d.A0E = 0L;
                                                                                                                            c74d.A04(C6FS.A1z.actionName);
                                                                                                                            c74d.A03(c1516273o.A00().getString(2132020651));
                                                                                                                            c74d.A0F = 0L;
                                                                                                                            c74d.A06((z11 ? C6FS.A0i : C6FS.A1i).actionName);
                                                                                                                            c74d.A05(c1516273o.A00().getString(z11 ? 2132025931 : 2132020647));
                                                                                                                            i6 = 500;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else if (c03r2 == null) {
                                                                                                                    Capabilities capabilities6 = c5w02.A04;
                                                                                                                    if (capabilities6 == null || !capabilities6.A00(66)) {
                                                                                                                        c1516273o.A08.A00.get();
                                                                                                                        int integer3 = ecs.mResultSet.getInteger(0, 1);
                                                                                                                        if ((integer3 == 1 || integer3 == 13 || integer3 == 15) && c2ldA01 == C2LD.A0H) {
                                                                                                                            boolean z15 = ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72339781980130183L);
                                                                                                                            if (z15) {
                                                                                                                                iValueOf = 12;
                                                                                                                                c74d = new C74D();
                                                                                                                                c74d.A02(c1516273o.A00().getString(2132025917));
                                                                                                                                c74d.A0B = c1516273o.A00().getString(2132025916);
                                                                                                                            } else {
                                                                                                                                C0M4 c0m44 = c1516273o.A05.A00;
                                                                                                                                c0m44.get();
                                                                                                                                boolean z16 = false;
                                                                                                                                if (((Boolean) AbstractC272018e.A05(98344)).booleanValue() && (((integer2 = ecs.mResultSet.getInteger(0, 1)) == 1 || integer2 == 13 || integer2 == 15) && (ecs.mResultSet.getLong(0, 15) & 2097152) == 0 && AbstractC16250gj.A1H(C2LD.A02, C2LD.A03).contains(c2ldA01))) {
                                                                                                                                    z16 = true;
                                                                                                                                }
                                                                                                                                if (z16) {
                                                                                                                                    C21049A0a c21049A0a = (C21049A0a) c1516273o.A06.A00.get();
                                                                                                                                    String str15 = c5w02.A06;
                                                                                                                                    C24750yX.A0C(str15);
                                                                                                                                    C21049A0a.A00(EnumC198489Zf.A0C, c21049A0a, Long.valueOf(Long.parseLong(str15)), ecs.mResultSet.getString(0, 0));
                                                                                                                                    String strValueOf2 = String.valueOf(ecs.mResultSet.getNullableLong(0, 5));
                                                                                                                                    if (((GJT) c1516273o.A00.A00.get()).A01(fbUserSession)) {
                                                                                                                                        c0m44.get();
                                                                                                                                        iIntValue = Integer.valueOf(c2ldA01 == C2LD.A03 ? 2132025917 : 2132018637).intValue();
                                                                                                                                        i5 = 2132018634;
                                                                                                                                    } else {
                                                                                                                                        iIntValue = 2132025910;
                                                                                                                                        i5 = 2132025909;
                                                                                                                                    }
                                                                                                                                    return new C03R(11, c1516273o.A01(c5w02, strValueOf2, iIntValue, i5));
                                                                                                                                }
                                                                                                                                c0m44.get();
                                                                                                                                if (capabilities6 != null && capabilities6.A00(64) && (ecs.mResultSet.getLong(0, 15) & 2097152) == 0 && (((integer = ecs.mResultSet.getInteger(0, 1)) == 1 || integer == 13 || integer == 15) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339781981113235L))) {
                                                                                                                                    z = true;
                                                                                                                                    if (c2ldA01 != C2LD.A0F) {
                                                                                                                                    }
                                                                                                                                    if (z) {
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    z = false;
                                                                                                                                    if (z) {
                                                                                                                                        C141476jd c141476jd = (C141476jd) c1516273o.A07.A00.get();
                                                                                                                                        c141476jd.A00.A00.get();
                                                                                                                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325987282410361L)) {
                                                                                                                                            boolean z17 = C141476jd.A00(fbUserSession, c141476jd);
                                                                                                                                            if (!z17 || i == 201) {
                                                                                                                                                if (i == 1 && c2ldA01 == C2LD.A04) {
                                                                                                                                                    iValueOf = 3;
                                                                                                                                                    c74d = new C74D();
                                                                                                                                                    c74d.A02(c1516273o.A00().getString(2132018622));
                                                                                                                                                    ht1A00 = c1516273o.A00();
                                                                                                                                                    i4 = 2132018621;
                                                                                                                                                } else {
                                                                                                                                                    ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
                                                                                                                                                    if (threadViewAiBotParamsMetadata == null || !threadViewAiBotParamsMetadata.A0P || ecs.mResultSet.getNullableLong(0, 5) != null) {
                                                                                                                                                        boolean z18 = capabilities6 != null ? capabilities6.A00(1) : false ? false : true;
                                                                                                                                                        if (z18) {
                                                                                                                                                            iValueOf = 3;
                                                                                                                                                            c74d = new C74D();
                                                                                                                                                            string2 = c1516273o.A00().getString(i == 201 ? 2132020653 : 2132020650, c1516273o.A00().getString(2132026101));
                                                                                                                                                            c74d.A02(string2);
                                                                                                                                                        } else {
                                                                                                                                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                                                                                                                                                            if (mobileConfigUnsafeContext.Ac4(72343144939726445L)) {
                                                                                                                                                                if (16 != i) {
                                                                                                                                                                    boolean z19 = 15 == i;
                                                                                                                                                                    boolean z20 = false;
                                                                                                                                                                    if (z19) {
                                                                                                                                                                        C6DB c6db = (C6DB) heterogeneousMapA023.A00(C6DB.A01);
                                                                                                                                                                        if ((c6db != null ? c6db.A00 : null) == C6DC.A0E) {
                                                                                                                                                                            z20 = true;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    if (z20) {
                                                                                                                                                                        iValueOf = 3;
                                                                                                                                                                        c74d = new C74D();
                                                                                                                                                                        HT1 ht1A0014 = c1516273o.A00();
                                                                                                                                                                        String str16 = c5w02.A0A;
                                                                                                                                                                        c74d.A02(ht1A0014.getString(2132020648, str16));
                                                                                                                                                                        string = c1516273o.A00().getString(2132020649, str16);
                                                                                                                                                                        c74d.A0B = string;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            if (capabilities.A00(290) && mobileConfigUnsafeContext.Ac4(72343600205473861L)) {
                                                                                                                                                                ((C27426Cut) C272118f.A01(82259)).A00(CNJ.CLIENT_THREAD_COMPOSER_IMPRESSION);
                                                                                                                                                                if (((C45611zV) AbstractC272018e.A05(98361)).A0H()) {
                                                                                                                                                                    iValueOf = 33;
                                                                                                                                                                    c74d = new C74D();
                                                                                                                                                                    c74d.A0E = 0L;
                                                                                                                                                                    c74d.A03(c1516273o.A00().getString(2132023590));
                                                                                                                                                                    c6fs = C6FS.A11;
                                                                                                                                                                }
                                                                                                                                                                iValueOf = 3;
                                                                                                                                                                c74d = new C74D();
                                                                                                                                                                string2 = c1516273o.A00().getString(2132023009);
                                                                                                                                                                c74d.A02(string2);
                                                                                                                                                            } else if (16 != i) {
                                                                                                                                                                boolean z21 = 15 == i;
                                                                                                                                                                boolean z22 = false;
                                                                                                                                                                if (z21 && (nullableInteger = ecs.mResultSet.getNullableInteger(0, 18)) != null && nullableInteger.intValue() > 0) {
                                                                                                                                                                    c1516273o.A02.A00.get();
                                                                                                                                                                    if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36314927743050851L)) {
                                                                                                                                                                        z22 = true;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                if (z22) {
                                                                                                                                                                    iValueOf = 22;
                                                                                                                                                                    c74d = new C74D();
                                                                                                                                                                    c74d.A01 = 15;
                                                                                                                                                                    c74d.A02(c1516273o.A00().getString(2132021681));
                                                                                                                                                                    c74d.A0B = c1516273o.A00().getString(2132021680, c1516273o.A00().getString(2132026101));
                                                                                                                                                                    c74d.A0E = 0L;
                                                                                                                                                                    c74d.A03(c1516273o.A00().getString(2132021682));
                                                                                                                                                                    c74d.A04(C6FS.A1v.actionName);
                                                                                                                                                                    c74d.A02 = 2;
                                                                                                                                                                    c74d.A0F = 1L;
                                                                                                                                                                    c74d.A05(c1516273o.A00().getString(2132021683));
                                                                                                                                                                    c74d.A06(C6FS.A22.actionName);
                                                                                                                                                                    c74d.A03 = 2;
                                                                                                                                                                    c74d.A06 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                                                                                                                                    Integer num2 = C0RG.A01;
                                                                                                                                                                    c74d.A0D = num2;
                                                                                                                                                                    C2N6.A07(num2, "clientBannerButtonLayout");
                                                                                                                                                                    C74D.A00(c74d, "clientBannerButtonLayout");
                                                                                                                                                                    c142566lfA01 = new C142566lf(c74d);
                                                                                                                                                                } else if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340860018366511L)) {
                                                                                                                                                                    AbstractC168947v7.A00();
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                ((C209249xD) AbstractC272018e.A05(69346)).A01(C9ZZ.IMPRESSION);
                                                                                                                                                iValueOf = 25;
                                                                                                                                                c74d = new C74D();
                                                                                                                                                c74d.A01 = 10024;
                                                                                                                                                c74d.A02(c1516273o.A00().getString(2132027061));
                                                                                                                                                c74d.A0B = c1516273o.A00().getString(2132027059);
                                                                                                                                                c74d.A09 = new C9IB(0, 3, 2);
                                                                                                                                                c74d.A0E = 0L;
                                                                                                                                                c74d.A03(c1516273o.A00().getString(2132027058));
                                                                                                                                                c74d.A04(C6FS.A0c.actionName);
                                                                                                                                                c74d.A02 = 2;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        C21049A0a c21049A0a2 = (C21049A0a) c1516273o.A06.A00.get();
                                                                                                                                        String str17 = c5w02.A06;
                                                                                                                                        C24750yX.A0C(str17);
                                                                                                                                        C21049A0a.A00(EnumC198489Zf.A0C, c21049A0a2, Long.valueOf(Long.parseLong(str17)), ecs.mResultSet.getString(0, 0));
                                                                                                                                        iValueOf = 11;
                                                                                                                                        c142566lfA01 = c1516273o.A01(c5w02, String.valueOf(ecs.mResultSet.getNullableLong(0, 5)), 2132025910, 2132025909);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            c74d.A06 = 400;
                                                                                                                            String str18 = c5w02.A06;
                                                                                                                            C24750yX.A0C(str18);
                                                                                                                            c74d.A0H = Long.valueOf(Long.parseLong(str18));
                                                                                                                            c74d.A0V = String.valueOf(ecs.mResultSet.getNullableLong(0, 5));
                                                                                                                            c142566lfA01 = new C142566lf(c74d);
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        iValueOf = 8;
                                                                                                                        c74d = new C74D();
                                                                                                                        c74d.A02(c1516273o.A00().getString(2132031811, c5w02.A0A));
                                                                                                                        c74d.A0B = c1516273o.A00().getString(((C1YA) c1516273o.A09.A00.get()).A00() ? 2132031810 : 2132031809);
                                                                                                                        c74d.A0E = 0L;
                                                                                                                        c74d.A04(C6FS.A21.actionName);
                                                                                                                        c74d.A03(c1516273o.A00().getString(2132034490));
                                                                                                                        i6 = 600;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                enumC198489Zf = EnumC198489Zf.A07;
                                                                                                            }
                                                                                                            iValueOf = 4;
                                                                                                            c74d = new C74D();
                                                                                                            c74d.A02(c1516273o.A00().getString(z11 ? 2132020659 : 2132020652));
                                                                                                            c74d.A06 = 400;
                                                                                                            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                                                                                                            C35821gg c35821ggA003 = C35811gf.A00();
                                                                                                            anonymousClass289 = C9I7.A01;
                                                                                                            C9I7 c9i72 = new C9I7();
                                                                                                            c9i72.A00 = enumC198489Zf;
                                                                                                            c9i7 = c9i72;
                                                                                                            c35821gg = c35821ggA003;
                                                                                                        }
                                                                                                        string5 = ht1A004.getString(i10);
                                                                                                        c74d.A02(string5);
                                                                                                        i6 = 400;
                                                                                                    }
                                                                                                }
                                                                                                return null;
                                                                                            }
                                                                                            return c03r2;
                                                                                        }
                                                                                        c1516273o.A0B.A00.get();
                                                                                        if (((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72340108397580553L)) {
                                                                                            if (C5OR.A05(i) || 5 == i) {
                                                                                                String string25 = ecs.mResultSet.getString(0, 0);
                                                                                                C24750yX.A0C(string25);
                                                                                                lValueOf = Long.valueOf(Long.parseLong(string25));
                                                                                            } else if (16 == i || 15 == i) {
                                                                                                lValueOf = ecs.mResultSet.getNullableLong(0, 5);
                                                                                            }
                                                                                            c1516273o.A0C.A00.get();
                                                                                            String str19 = c5w02.A06;
                                                                                            C24750yX.A0C(str19);
                                                                                            C186298pl c186298pl = new C186298pl(Long.parseLong(str19), lValueOf, 4);
                                                                                            AnonymousClass289 anonymousClass2893 = C7JV.A06;
                                                                                            String string26 = ecs.mResultSet.getString(0, 126);
                                                                                            if (string26 == null) {
                                                                                                string26 = "";
                                                                                            }
                                                                                            String string27 = ecs.mResultSet.getString(0, StringTreeSet.OFFSET_BASE_ENCODING);
                                                                                            if (string27 == null) {
                                                                                                string27 = "";
                                                                                            }
                                                                                            Long nullableLong = ecs.mResultSet.getNullableLong(0, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                                                                                            long jLongValue = nullableLong != null ? nullableLong.longValue() : 0L;
                                                                                            Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 129);
                                                                                            Long nullableLong3 = ecs.mResultSet.getNullableLong(0, 128);
                                                                                            long jLongValue2 = nullableLong3 != null ? nullableLong3.longValue() : 0L;
                                                                                            C7JV c7jv = new C7JV();
                                                                                            c7jv.A04 = string21;
                                                                                            c7jv.A03 = string26;
                                                                                            c7jv.A05 = string27;
                                                                                            c7jv.A00 = jLongValue;
                                                                                            c7jv.A02 = nullableLong2;
                                                                                            c7jv.A01 = jLongValue2;
                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            Map map = (Map) ((C168707uh) C1C7.A02(null, fbUserSession, 66674)).A00.get(c186298pl);
                                                                                            AbstractC32954Ffw abstractC32954Ffw = map != null ? (AbstractC32954Ffw) map.get(string21) : null;
                                                                                            c03r2 = null;
                                                                                            if ((abstractC32954Ffw instanceof FGN) && (fgn = (FGN) abstractC32954Ffw) != null) {
                                                                                                String str20 = fgn.A06;
                                                                                                if (str20.length() != 0 || fgn.A05.length() != 0) {
                                                                                                    C74D c74d3 = new C74D();
                                                                                                    c74d3.A0H = Long.valueOf(c186298pl.A00);
                                                                                                    c74d3.A0V = String.valueOf(c186298pl.A01);
                                                                                                    c74d3.A06 = 550;
                                                                                                    Parcelable.Creator creator2 = HeterogeneousMap.CREATOR;
                                                                                                    AnonymousClass289 anonymousClass2894 = C7JV.A06;
                                                                                                    C24750yX.A0G(anonymousClass2894, 0);
                                                                                                    C35821gg c35821ggA004 = C35811gf.A00();
                                                                                                    c35821ggA004.A01(anonymousClass2894, c7jv);
                                                                                                    c74d3.A01(c35821ggA004.A00());
                                                                                                    c74d3.A02(str20);
                                                                                                    c74d3.A0B = fgn.A05;
                                                                                                    c03r2 = new C03R(18, new C142566lf(c74d3));
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (5 == i) {
                                                                                            if (!C5OR.A04(i)) {
                                                                                                boolean z112 = false;
                                                                                                if (EnumC28011By.A01(ecs.mResultSet.getString(0, 6)) != EnumC28011By.A0N) {
                                                                                                }
                                                                                            }
                                                                                            return null;
                                                                                        }
                                                                                    } else {
                                                                                        if (capabilities.A00(254) && !capabilities.A00(223)) {
                                                                                            Object objA002 = heterogeneousMap2.A00(AnonymousClass620.A03);
                                                                                            C7e0 c7e0 = objA002 instanceof C7e0 ? (C7e0) objA002 : null;
                                                                                            C209339xO c209339xO = (C209339xO) C272118f.A01(69438);
                                                                                            if (((c7e0 != null ? c7e0.A00 : null) != C0RG.A0C || c209339xO.A01()) && (c03rA03 = A03(list)) != null && (str3 = (String) c03rA03.first) != null && str3.length() != 0) {
                                                                                                C6FS c6fs6 = C6FS.A0M;
                                                                                                String string28 = context.getString(2132024521);
                                                                                                C24750yX.A0C(string28);
                                                                                                C7JM c7jm4 = new C7JM(c6fs6, string28, (c7e0 != null ? c7e0.A00 : null) == C0RG.A00 ? 2 : 4, 1L);
                                                                                                C6FS c6fs7 = C6FS.A0L;
                                                                                                String string29 = context.getString(2132024527);
                                                                                                C24750yX.A0C(string29);
                                                                                                Integer num3 = c7e0 != null ? c7e0.A00 : null;
                                                                                                Integer num4 = C0RG.A01;
                                                                                                C03R c03r4 = new C03R(c7jm4, new C7JM(c6fs7, string29, num3 == num4 ? 7 : 1, 0L));
                                                                                                MigColorScheme migColorScheme2 = (MigColorScheme) AbstractC272018e.A07(context, 66203);
                                                                                                User user = (User) AbstractC272018e.A05(66265);
                                                                                                iValueOf = 8;
                                                                                                c74d = new C74D();
                                                                                                C7JM c7jm5 = (C7JM) c03r4.first;
                                                                                                c74d.A0E = Long.valueOf(c7jm5.A01);
                                                                                                c74d.A03(c7jm5.A03);
                                                                                                c74d.A02 = c7jm5.A00;
                                                                                                c74d.A04(c7jm5.A02.actionName);
                                                                                                C7JM c7jm6 = (C7JM) c03r4.second;
                                                                                                c74d.A0F = Long.valueOf(c7jm6.A01);
                                                                                                c74d.A05(c7jm6.A03);
                                                                                                c74d.A03 = c7jm6.A00;
                                                                                                c74d.A06(c7jm6.A02.actionName);
                                                                                                c74d.A0D = num4;
                                                                                                C2N6.A07(num4, "clientBannerButtonLayout");
                                                                                                C74D.A00(c74d, "clientBannerButtonLayout");
                                                                                                Boolean bool8 = (Boolean) c03rA03.second;
                                                                                                boolean zBooleanValue4 = bool8 != null ? bool8.booleanValue() : false;
                                                                                                String strA002 = user.A0a.A00();
                                                                                                C24750yX.A0C(strA002);
                                                                                                C24750yX.A0G(migColorScheme2, 1);
                                                                                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                                                                                                FbUserSession fbUserSession3 = C19p.A07;
                                                                                                SpannableString spannableStringA01 = C22727AqX.A00.A01(context, C1BN.A06(interfaceC90234Iy), migColorScheme2, AbstractC165597oP.A00(46), str3, null, 2132024522, zBooleanValue4, false);
                                                                                                Resources resources = context.getResources();
                                                                                                C24750yX.A0C(resources);
                                                                                                C0DK c0dk = new C0DK(resources);
                                                                                                c0dk.A03(spannableStringA01);
                                                                                                c0dk.A07(AbstractC22351AkC.A00(124), "");
                                                                                                c0dk.A07("[personal_profile_name]", strA002);
                                                                                                String string30 = new SpannableStringBuilder(c0dk.A00()).toString();
                                                                                                C24750yX.A0C(string30);
                                                                                                c74d.A0B = string30.toString();
                                                                                                c74d.A09 = new C9IB(0, 3, 7);
                                                                                            }
                                                                                        }
                                                                                        if (((c5w0 == null || (heterogeneousMapA02 = c5w0.A02()) == null || (communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) heterogeneousMapA02.A00(CommunityRoleParticipantMetadata.A01)) == null) ? null : communityRoleParticipantMetadata.A00) != EnumC182658ij.A02 && !capabilities.A00(223)) {
                                                                                            C03R c03rA033 = A03(list);
                                                                                            MigColorScheme migColorScheme3 = (MigColorScheme) AbstractC272018e.A07(context, 66203);
                                                                                            iValueOf = 8;
                                                                                            c74d = new C74D();
                                                                                            C1921894a c1921894a = C1921894a.A00;
                                                                                            if (c03rA033 != null) {
                                                                                                str2 = (String) c03rA033.first;
                                                                                                Boolean bool9 = (Boolean) c03rA033.second;
                                                                                                boolean zBooleanValue5 = bool9 != null ? bool9.booleanValue() : false;
                                                                                                string2 = c1921894a.A00(context, migColorScheme3, str2, zBooleanValue5);
                                                                                            } else {
                                                                                                str2 = null;
                                                                                            }
                                                                                            string2 = c1921894a.A00(context, migColorScheme3, str2, zBooleanValue5);
                                                                                        }
                                                                                        c74d.A02(string2);
                                                                                    }
                                                                                }
                                                                                string10 = ht1A009.getString(i18);
                                                                                c74d.A02(string10);
                                                                                ht1A00 = c1516273o.A00();
                                                                                i4 = 2132025272;
                                                                            }
                                                                            string = ht1A00.getString(i4);
                                                                            c74d.A0B = string;
                                                                        } else {
                                                                            ThreadPreviewParams threadPreviewParams5 = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                                                                            C139736gO.A06((C139736gO) AbstractC272018e.A05(67786), null, String.valueOf((threadPreviewParams5 == null || (pj82 = threadPreviewParams5.A01) == null) ? null : pj82.mValue), ecs.mResultSet.getString(0, 0));
                                                                            iValueOf = 8;
                                                                            c74d = new C74D();
                                                                            c74d.A0B = c1516273o.A00().getString(2132031409);
                                                                            c74d.A0E = 0L;
                                                                            c74d.A03(c1516273o.A00().getString(2132031410));
                                                                            c74d.A04(C6FS.A25.actionName);
                                                                            c74d.A02 = 1;
                                                                            c74d.A06 = 700;
                                                                            C35821gg c35821ggA005 = C35811gf.A00();
                                                                            anonymousClass289 = C7JT.A01;
                                                                            C7JT c7jt2 = new C7JT();
                                                                            c7jt2.A00 = false;
                                                                            c9i7 = c7jt2;
                                                                            c35821gg = c35821ggA005;
                                                                        }
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c35821gg.A01(anonymousClass289, c9i7);
                                                                        heterogeneousMapA00 = c35821gg.A00();
                                                                        c74d.A01(heterogeneousMapA00);
                                                                        c142566lfA01 = new C142566lf(c74d);
                                                                    }
                                                                    i6 = 700;
                                                                } else {
                                                                    c74d = new C74D();
                                                                    c74d.A02(c1516273o.A00().getString(2132024656));
                                                                    c74d.A0B = c1516273o.A00().getString(2132024655);
                                                                    c74d.A06 = MapboxConstants.ANIMATION_DURATION;
                                                                    MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) c4a5A03;
                                                                    if (mobileConfigUnsafeContext2.Ac4(72341147778947668L)) {
                                                                        c74d.A0E = 0L;
                                                                        c74d.A03(c1516273o.A00().getString(2132020946));
                                                                        c74d.A04(C6FS.A0j.actionName);
                                                                        if (mobileConfigUnsafeContext2.Ac4(72341147779275353L)) {
                                                                            c74d.A02 = 6;
                                                                        } else {
                                                                            c74d.A02 = 5;
                                                                        }
                                                                    }
                                                                }
                                                            } else if (capabilities.A00(44) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320429596950896L)) {
                                                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317474656367175L)) {
                                                                    iValueOf = 30;
                                                                    c74d = new C74D();
                                                                    c74d.A0E = 0L;
                                                                    c74d.A03(c1516273o.A00().getString(2132023015));
                                                                    c6fs = C6FS.A0t;
                                                                }
                                                                iValueOf = 3;
                                                                c74d = new C74D();
                                                                string2 = c1516273o.A00().getString(2132023009);
                                                                c74d.A02(string2);
                                                                i6 = 700;
                                                            } else {
                                                                C5W0 c5w07 = (C5W0) AbstractC12100Xa.A0Z(list);
                                                                if (c5w07 == null ? false : C7VT.A00(c5w07.A05)) {
                                                                    iValueOf = 24;
                                                                    c74d = new C74D();
                                                                    c74d.A0E = 0L;
                                                                    c74d.A03(c1516273o.A00().getString(2132023230));
                                                                    c6fs = C6FS.A0v;
                                                                } else {
                                                                    iValueOf = 5;
                                                                    c74d = new C74D();
                                                                    c74d.A02(c1516273o.A00().getString(2132031512, c1516273o.A00().getString(2132026101)));
                                                                    i6 = 200;
                                                                }
                                                            }
                                                            c74d.A06 = i6;
                                                            c142566lfA01 = new C142566lf(c74d);
                                                        } else if (c5w0 == null || (heterogeneousMapA022 = c5w0.A02()) == null || (communityRoleParticipantMetadata2 = (CommunityRoleParticipantMetadata) heterogeneousMapA022.A00(CommunityRoleParticipantMetadata.A01)) == null || (enumC182658ij = communityRoleParticipantMetadata2.A00) == null || !((iOrdinal = enumC182658ij.ordinal()) == 0 || iOrdinal == 2 || iOrdinal == 3)) {
                                                            iValueOf = 8;
                                                            c74d = new C74D();
                                                            c74d.A02(c1516273o.A00().getString(2132030140));
                                                            string11 = c1516273o.A00().getString(2132030141);
                                                        } else {
                                                            iValueOf = 8;
                                                            c74d = new C74D();
                                                            c74d.A0E = 0L;
                                                            c74d.A03(c1516273o.A00().getString(2132030136));
                                                            c6fs = C6FS.A0a;
                                                        }
                                                        c74d.A04(c6fs.actionName);
                                                        c74d.A02 = 1;
                                                        c142566lfA01 = new C142566lf(c74d);
                                                    }
                                                    return new C03R(iValueOf, c142566lfA01);
                                                    iValueOf = Integer.valueOf(i3);
                                                    c142566lfA01 = new C142566lf(c74d);
                                                    return new C03R(iValueOf, c142566lfA01);
                                                }
                                                iValueOf = 23;
                                                c74d = new C74D();
                                                string11 = context.getString(2132019969);
                                                c74d.A0B = string11;
                                                c142566lfA01 = new C142566lf(c74d);
                                                return new C03R(iValueOf, c142566lfA01);
                                            }
                                            long j6 = ecs.mResultSet.getLong(0, 43);
                                            EnumC198489Zf enumC198489Zf2 = j6 == 8 ? EnumC198489Zf.A03 : j6 == 16 ? EnumC198489Zf.A04 : EnumC198489Zf.A02;
                                            iValueOf = 1;
                                            c74d = new C74D();
                                            long j7 = (ecs.mResultSet.getLong(0, 44) * 1000) - ((InterfaceC17960lN) C272118f.A01(131160)).now();
                                            double d = j7;
                                            if (j7 < 82800000) {
                                                iCeil = (int) Math.ceil(d / 3600000.0d);
                                                ht1A0011 = c1516273o.A00();
                                                i20 = R.plurals._name_removed__res_0x7f1200f0;
                                            } else {
                                                iCeil = (int) Math.ceil(d / 8.64E7d);
                                                ht1A0011 = c1516273o.A00();
                                                i20 = R.plurals._name_removed__res_0x7f1200ef;
                                            }
                                            c74d.A02(ht1A0011.getQuantityString(i20, iCeil, Integer.valueOf(iCeil)));
                                            c74d.A0B = c1516273o.A00().getString(2132031412);
                                            c74d.A0E = 0L;
                                            c74d.A04(C6FS.A0r.actionName);
                                            c74d.A03(c1516273o.A00().getString(2132031411));
                                            c74d.A06 = 100;
                                            Parcelable.Creator creator3 = HeterogeneousMap.CREATOR;
                                            c35821ggA00 = C35811gf.A00();
                                            AnonymousClass289 anonymousClass2895 = C9I7.A01;
                                            C9I7 c9i73 = new C9I7();
                                            c9i73.A00 = enumC198489Zf2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c35821ggA00.A01(anonymousClass2895, c9i73);
                                            heterogeneousMapA00 = c35821ggA00.A00();
                                            c74d.A01(heterogeneousMapA00);
                                            c142566lfA01 = new C142566lf(c74d);
                                            return new C03R(iValueOf, c142566lfA01);
                                        } catch (Throwable th) {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i2 = 820237276;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                if (c1517178b.A04 == null) {
                                    atomicInteger.getAndIncrement();
                                    String strA003 = AbstractC165597oP.A00(472);
                                    c1ye.A02("messaging.communitymessaging.pages.pagesappluslocalcomposerreplacement.PagesAPPlusLocalComposerReplacementImplementation");
                                    try {
                                        try {
                                            Boolean boolBZU2 = c1517178b.A08.BZU(strA003);
                                            if (boolBZU2 != null) {
                                                zA006 = boolBZU2.booleanValue();
                                            } else {
                                                int i25 = C1Y5.A00;
                                                zA006 = (AbstractC141456jb.A00 != i25 || (bool6 = AbstractC141456jb.A01) == null) ? AbstractC141456jb.A00(c1ye, atomicInteger, i25) : bool6.booleanValue();
                                            }
                                            if (zA006) {
                                                InterfaceC162797jO interfaceC162797jO4 = c1517178b.A0A;
                                                FbUserSession fbUserSession4 = c1517178b.A07;
                                                C24750yX.A0G(interfaceC162797jO4, 0);
                                                C24750yX.A0G(fbUserSession4, 1);
                                                C112335Oa c112335Oa = (C112335Oa) interfaceC162797jO4;
                                                Object obj6 = (C65p.A00(c112335Oa.mResultSet.getInteger(0, 1)) && AbstractC209759yW.A01(c112335Oa.mResultSet.getString(0, 23))) ? C1Y5.A02 : obj2;
                                                c1517178b.A04 = obj6;
                                                long j8 = c1ye.A00;
                                                if (Systrace.A0F(j8)) {
                                                    C0CT.A00(j8, -1763805368);
                                                }
                                                try {
                                                    try {
                                                        if (c1517178b.A04 != obj2) {
                                                            if (c1517178b.A03 == null) {
                                                                atomicInteger.getAndIncrement();
                                                                String strA004 = AbstractC165597oP.A00(471);
                                                                c1ye.A02("messaging.communitymessaging.announcementchats.announcementchatlocalcomposerreplacement.AnnouncementChatLocalComposerReplacementImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU3 = c1517178b.A08.BZU(strA004);
                                                                        if (boolBZU3 != null) {
                                                                            zA005 = boolBZU3.booleanValue();
                                                                        } else {
                                                                            int i26 = C1Y5.A00;
                                                                            zA005 = (AbstractC141466jc.A00 != i26 || (bool5 = AbstractC141466jc.A01) == null) ? AbstractC141466jc.A00(c1ye, atomicInteger, i26) : bool5.booleanValue();
                                                                        }
                                                                        if (zA005) {
                                                                            InterfaceC162797jO interfaceC162797jO5 = c1517178b.A0A;
                                                                            Capabilities capabilities7 = c1517178b.A0B;
                                                                            C24750yX.A0G(interfaceC162797jO5, 0);
                                                                            C112335Oa c112335Oa2 = (C112335Oa) interfaceC162797jO5;
                                                                            Object obj7 = (C65p.A00(c112335Oa2.mResultSet.getInteger(0, 1)) && C7BS.A00.A00(c112335Oa2.mResultSet.getNullableInteger(0, 77), Integer.valueOf(c112335Oa2.mResultSet.getInteger(0, 1))).contains(EnumC22728AqY.A04) && (capabilities7 == null || !capabilities7.A00(60))) ? C1Y5.A02 : obj2;
                                                                            c1517178b.A03 = obj7;
                                                                            long j9 = c1ye.A00;
                                                                            if (Systrace.A0F(j9)) {
                                                                                C0CT.A00(j9, -1763805368);
                                                                            }
                                                                            if (c1517178b.A03 != obj2) {
                                                                                if (c1517178b.A06 == null) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    String strA005 = C18M.A00(1147);
                                                                                    c1ye.A02("messaging.communitymessaging.takedowns.disabledthreadlocalcomposerreplacement.DisabledThreadLocalComposerReplacementImplementation");
                                                                                    try {
                                                                                        try {
                                                                                            Boolean boolBZU4 = c1517178b.A08.BZU(strA005);
                                                                                            if (boolBZU4 != null) {
                                                                                                zA004 = boolBZU4.booleanValue();
                                                                                            } else {
                                                                                                int i27 = C1Y5.A00;
                                                                                                zA004 = (C2TE.A00 != i27 || (bool4 = C2TE.A01) == null) ? C2TE.A00(c1ye, atomicInteger, i27) : bool4.booleanValue();
                                                                                            }
                                                                                            if (zA004) {
                                                                                                InterfaceC162797jO interfaceC162797jO6 = c1517178b.A0A;
                                                                                                C24750yX.A0G(interfaceC162797jO6, 0);
                                                                                                C112335Oa c112335Oa3 = (C112335Oa) interfaceC162797jO6;
                                                                                                if (C65p.A00(c112335Oa3.mResultSet.getInteger(0, 1))) {
                                                                                                    Integer nullableInteger4 = c112335Oa3.mResultSet.getNullableInteger(0, 94);
                                                                                                    int i28 = C2TG.A05.takedownState;
                                                                                                    if (nullableInteger4 == null || nullableInteger4.intValue() != i28) {
                                                                                                        Integer nullableInteger5 = c112335Oa3.mResultSet.getNullableInteger(0, 94);
                                                                                                        int i29 = C2TG.A03.takedownState;
                                                                                                        if (nullableInteger5 == null || nullableInteger5.intValue() != i29) {
                                                                                                            Integer nullableInteger6 = c112335Oa3.mResultSet.getNullableInteger(0, 72);
                                                                                                            int i30 = EnumC50842Md.A05.value;
                                                                                                            if (nullableInteger6 == null || nullableInteger6.intValue() != i30) {
                                                                                                                Integer nullableInteger7 = c112335Oa3.mResultSet.getNullableInteger(0, 72);
                                                                                                                int i31 = EnumC50842Md.A03.value;
                                                                                                                if (nullableInteger7 != null && nullableInteger7.intValue() == i31) {
                                                                                                                }
                                                                                                                obj4 = obj2;
                                                                                                                c1517178b.A06 = obj4;
                                                                                                                j3 = c1ye.A00;
                                                                                                                if (Systrace.A0F(j3)) {
                                                                                                                    C0CT.A00(j3, -1763805368);
                                                                                                                }
                                                                                                                if (c1517178b.A06 != obj2) {
                                                                                                                    if (c1517178b.A05 == null) {
                                                                                                                        atomicInteger.getAndIncrement();
                                                                                                                        String strA006 = AbstractC165597oP.A00(473);
                                                                                                                        c1ye.A02("messaging.communitymessaging.participation.participationlocalcomposerreplacement.ParticipationLocalComposerReplacementImplementation");
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                Boolean boolBZU5 = c1517178b.A08.BZU(strA006);
                                                                                                                                if (boolBZU5 != null) {
                                                                                                                                    zA003 = boolBZU5.booleanValue();
                                                                                                                                } else {
                                                                                                                                    int i32 = C1Y5.A00;
                                                                                                                                    zA003 = (AbstractC141446ja.A00 != i32 || (bool3 = AbstractC141446ja.A01) == null) ? AbstractC141446ja.A00(c1ye, atomicInteger, i32) : bool3.booleanValue();
                                                                                                                                }
                                                                                                                                if (zA003) {
                                                                                                                                    InterfaceC162797jO interfaceC162797jO7 = c1517178b.A0A;
                                                                                                                                    C24750yX.A0G(interfaceC162797jO7, 0);
                                                                                                                                    C112335Oa c112335Oa4 = (C112335Oa) interfaceC162797jO7;
                                                                                                                                    if (!C65p.A00(c112335Oa4.mResultSet.getInteger(0, 1)) || AbstractC182178hg.A00(c112335Oa4.mResultSet.getNullableInteger(0, 78)) == C0RG.A00) {
                                                                                                                                        obj3 = obj2;
                                                                                                                                    } else {
                                                                                                                                        ParticipationLocalComposerReplacementImplementation participationLocalComposerReplacementImplementation = new ParticipationLocalComposerReplacementImplementation();
                                                                                                                                        participationLocalComposerReplacementImplementation.A00 = interfaceC162797jO7;
                                                                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                                        c1517178b.A00 = participationLocalComposerReplacementImplementation;
                                                                                                                                        obj3 = C1Y5.A02;
                                                                                                                                    }
                                                                                                                                    c1517178b.A05 = obj3;
                                                                                                                                    long j10 = c1ye.A00;
                                                                                                                                    if (Systrace.A0F(j10)) {
                                                                                                                                        C0CT.A00(j10, -1763805368);
                                                                                                                                    }
                                                                                                                                    if (c1517178b.A05 != obj2) {
                                                                                                                                        if (c1517178b.A01 == null) {
                                                                                                                                            atomicInteger.getAndIncrement();
                                                                                                                                            String strA007 = AbstractC165597oP.A00(81);
                                                                                                                                            c1ye.A02("messaging.business.marketingmessaging.byoslocalcomposerreplacement.BYOSLocalComposerReplacementImplementation");
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    Boolean boolBZU6 = c1517178b.A08.BZU(strA007);
                                                                                                                                                    if (boolBZU6 != null) {
                                                                                                                                                        zA002 = boolBZU6.booleanValue();
                                                                                                                                                    } else {
                                                                                                                                                        int i33 = C1Y5.A00;
                                                                                                                                                        zA002 = (AbstractC1282562d.A00 != i33 || (bool2 = AbstractC1282562d.A01) == null) ? AbstractC1282562d.A00(c1ye, atomicInteger, i33) : bool2.booleanValue();
                                                                                                                                                    }
                                                                                                                                                    if (zA002) {
                                                                                                                                                        InterfaceC162797jO interfaceC162797jO8 = c1517178b.A0A;
                                                                                                                                                        FbUserSession fbUserSession5 = c1517178b.A07;
                                                                                                                                                        C24750yX.A0G(interfaceC162797jO8, 0);
                                                                                                                                                        C24750yX.A0G(fbUserSession5, 1);
                                                                                                                                                        Object obj8 = (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343690399459470L) && (threadMetadataB03 = interfaceC162797jO8.B03()) != null && threadMetadataB03.A00.A0C(-1968746664)) ? C1Y5.A02 : obj2;
                                                                                                                                                        c1517178b.A01 = obj8;
                                                                                                                                                        long j11 = c1ye.A00;
                                                                                                                                                        if (Systrace.A0F(j11)) {
                                                                                                                                                            C0CT.A00(j11, -1763805368);
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                } catch (Exception e2) {
                                                                                                                                                    c1517178b.A01 = obj2;
                                                                                                                                                    throw e2;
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
                                                                                                                                        }
                                                                                                                                        if (c1517178b.A01 != obj2) {
                                                                                                                                            atomicInteger.getAndIncrement();
                                                                                                                                            c1ye.A04("messaging.business.marketingmessaging.byoslocalcomposerreplacement.BYOSLocalComposerReplacementImplementation", "getComposerReplacement");
                                                                                                                                            Resources resources2 = (Resources) C272118f.A01(65574);
                                                                                                                                            C74D c74d4 = new C74D();
                                                                                                                                            c74d4.A0B = resources2.getString(2132019605);
                                                                                                                                            Integer num5 = C0RG.A01;
                                                                                                                                            c74d4.A0D = num5;
                                                                                                                                            C2N6.A07(num5, "clientBannerButtonLayout");
                                                                                                                                            C74D.A00(c74d4, "clientBannerButtonLayout");
                                                                                                                                            c74d4.A0E = 0L;
                                                                                                                                            c74d4.A04(C6FS.A0R.actionName);
                                                                                                                                            c74d4.A03(resources2.getString(2132019610));
                                                                                                                                            c74d4.A0F = 0L;
                                                                                                                                            c74d4.A06(C6FS.A0P.actionName);
                                                                                                                                            c74d4.A05(resources2.getString(2132019609));
                                                                                                                                            c74d4.A03 = 1;
                                                                                                                                            c03r = new C03R(32, new C142566lf(c74d4));
                                                                                                                                            j2 = c1ye.A00;
                                                                                                                                            if (Systrace.A0F(j2)) {
                                                                                                                                                C0CT.A00(j2, 820237276);
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            c1ye.A00();
                                                                                                                                            c03r = null;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        atomicInteger.getAndIncrement();
                                                                                                                                        c1ye.A04("messaging.communitymessaging.participation.participationlocalcomposerreplacement.ParticipationLocalComposerReplacementImplementation", "getComposerReplacement");
                                                                                                                                        ParticipationLocalComposerReplacementImplementation participationLocalComposerReplacementImplementation2 = c1517178b.A00;
                                                                                                                                        Resources resources3 = (Resources) C272118f.A01(65574);
                                                                                                                                        C74D c74d5 = new C74D();
                                                                                                                                        C112335Oa c112335Oa5 = (C112335Oa) participationLocalComposerReplacementImplementation2.A00;
                                                                                                                                        Integer numA00 = AbstractC182178hg.A00(c112335Oa5.mResultSet.getNullableInteger(0, 78));
                                                                                                                                        Integer num6 = C0RG.A01;
                                                                                                                                        c74d5.A02(resources3.getString(numA00 == num6 ? 2132035327 : 2132035323));
                                                                                                                                        c74d5.A0B = resources3.getString(AbstractC182178hg.A00(c112335Oa5.mResultSet.getNullableInteger(0, 78)) == num6 ? 2132035324 : 2132035321);
                                                                                                                                        c03r = new C03R(29, new C142566lf(c74d5));
                                                                                                                                        j2 = c1ye.A00;
                                                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                                                            C0CT.A00(j2, 820237276);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } catch (Exception e3) {
                                                                                                                                c1517178b.A05 = obj2;
                                                                                                                                throw e3;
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
                                                                                                                    } else {
                                                                                                                        if (c1517178b.A05 != obj2) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    atomicInteger.getAndIncrement();
                                                                                                                    c1ye.A04("messaging.communitymessaging.takedowns.disabledthreadlocalcomposerreplacement.DisabledThreadLocalComposerReplacementImplementation", "getComposerReplacement");
                                                                                                                    Resources resources4 = (Resources) C272118f.A01(65574);
                                                                                                                    C74D c74d6 = new C74D();
                                                                                                                    c74d6.A0B = resources4.getString(2132021677);
                                                                                                                    c03r = new C03R(27, new C142566lf(c74d6));
                                                                                                                    j2 = c1ye.A00;
                                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                                        C0CT.A00(j2, 820237276);
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    obj4 = C1Y5.A02;
                                                                                                    c1517178b.A06 = obj4;
                                                                                                    j3 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j3)) {
                                                                                                    }
                                                                                                    if (c1517178b.A06 != obj2) {
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                obj4 = obj2;
                                                                                                c1517178b.A06 = obj4;
                                                                                                j3 = c1ye.A00;
                                                                                                if (Systrace.A0F(j3)) {
                                                                                                }
                                                                                                if (c1517178b.A06 != obj2) {
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th3) {
                                                                                            th = th3;
                                                                                            j = c1ye.A00;
                                                                                            if (!Systrace.A0F(j)) {
                                                                                                throw th;
                                                                                            }
                                                                                            i2 = -1763805368;
                                                                                            C0CT.A00(j, i2);
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Exception e4) {
                                                                                        c1517178b.A06 = obj2;
                                                                                        throw e4;
                                                                                    }
                                                                                } else {
                                                                                    if (c1517178b.A06 != obj2) {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A04("messaging.communitymessaging.announcementchats.announcementchatlocalcomposerreplacement.AnnouncementChatLocalComposerReplacementImplementation", "getComposerReplacement");
                                                                                Resources resources5 = (Resources) C272118f.A01(65574);
                                                                                C74D c74d7 = new C74D();
                                                                                c74d7.A0B = resources5.getString(2132018591);
                                                                                c03r = new C03R(26, new C142566lf(c74d7));
                                                                                j2 = c1ye.A00;
                                                                                if (Systrace.A0F(j2)) {
                                                                                    C0CT.A00(j2, 820237276);
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (Exception e5) {
                                                                        c1517178b.A03 = obj2;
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
                                                                if (c1517178b.A03 != obj2) {
                                                                }
                                                            }
                                                        } else {
                                                            atomicInteger.getAndIncrement();
                                                            c1ye.A04("messaging.communitymessaging.pages.pagesappluslocalcomposerreplacement.PagesAPPlusLocalComposerReplacementImplementation", "getComposerReplacement");
                                                            Resources resources6 = (Resources) C272118f.A01(65574);
                                                            C74D c74d8 = new C74D();
                                                            c74d8.A0B = resources6.getString(2132030061, "");
                                                            c03r = new C03R(28, new C142566lf(c74d8));
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        }
                                                        if (c03r != null) {
                                                        }
                                                    } finally {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                        }
                                                        i2 = 820237276;
                                                        C0CT.A00(j, i2);
                                                        throw th;
                                                    }
                                                } catch (Exception e6) {
                                                    throw e6;
                                                }
                                            }
                                        } catch (Exception e7) {
                                            c1517178b.A04 = obj2;
                                            throw e7;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i2 = -1763805368;
                                        C0CT.A00(j, i2);
                                        throw th;
                                    }
                                } else {
                                    if (c1517178b.A04 != obj2) {
                                    }
                                    if (c03r != null) {
                                    }
                                }
                            }
                        }
                    } catch (Exception e8) {
                        c1517178b.A02 = C1Y5.A03;
                        throw e8;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i2 = -1763805368;
                    C0CT.A00(j, i2);
                    throw th;
                }
            } else {
                obj = c1517178b.A02;
                obj2 = C1Y5.A03;
                if (!(obj != obj2)) {
                }
            }
            C0CT.A00(j, i2);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    public static final C03R A03(List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            CommunityRoleParticipantMetadata communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) ((C5W0) next).A02().A00(CommunityRoleParticipantMetadata.A01);
            if ((communityRoleParticipantMetadata != null ? communityRoleParticipantMetadata.A00 : null) == EnumC182658ij.A02) {
                break;
            }
        }
        C5W0 c5w0 = (C5W0) next;
        if (c5w0 == null) {
            return null;
        }
        String str = c5w0.A07;
        Capabilities capabilities = c5w0.A04;
        return C18N.A17(str, capabilities != null ? Boolean.valueOf(capabilities.A00(23)) : null);
    }
}
