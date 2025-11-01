package p000X;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableSet;
import java.util.List;

/* renamed from: X.94C, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C94C extends C94B {
    public MigColorScheme A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final String A08;
    public final MigColorScheme A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C94C(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A08 = "GenericXmaTemplateRenderer";
        this.A03 = C273518x.A00(284);
        this.A06 = C273518x.A00(67539);
        this.A01 = C273318u.A01(context, 66326);
        this.A07 = C273318u.A00(68373);
        this.A04 = C273318u.A00(67923);
        this.A05 = C273318u.A00(67540);
        this.A00 = LightColorScheme.A00();
        this.A09 = (MigColorScheme) AbstractC272018e.A07(context, 66204);
        this.A02 = C273518x.A00(68133);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x021b A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0261 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0270 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0282 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x036b A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0508 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x050d A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x056f A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05ba A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05c4 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x05f2 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e3 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0101 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0133 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b3 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e8 A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020a A[Catch: all -> 0x0605, TryCatch #0 {all -> 0x0605, blocks: (B:3:0x001f, B:5:0x0025, B:7:0x002b, B:9:0x0033, B:12:0x003d, B:15:0x004c, B:19:0x0058, B:21:0x0061, B:23:0x006b, B:35:0x0094, B:37:0x009f, B:38:0x00a4, B:40:0x00b7, B:41:0x00bb, B:44:0x00c4, B:48:0x00cc, B:49:0x00d0, B:51:0x00d8, B:53:0x00e3, B:54:0x00ea, B:56:0x0101, B:60:0x0133, B:62:0x0152, B:64:0x0158, B:65:0x015c, B:69:0x016c, B:71:0x0175, B:73:0x017e, B:75:0x0184, B:77:0x018d, B:79:0x01ba, B:82:0x01cb, B:86:0x01d8, B:88:0x01e1, B:91:0x01e8, B:93:0x0204, B:108:0x023a, B:110:0x0256, B:111:0x0258, B:113:0x0261, B:114:0x026c, B:116:0x0270, B:117:0x0272, B:124:0x028c, B:128:0x0296, B:129:0x029a, B:139:0x02bf, B:142:0x02e0, B:143:0x02e7, B:172:0x0344, B:182:0x03af, B:188:0x03e7, B:190:0x03ef, B:193:0x03f7, B:196:0x03ff, B:198:0x0403, B:199:0x0409, B:207:0x044d, B:254:0x0508, B:259:0x0534, B:260:0x0542, B:264:0x054f, B:266:0x0555, B:268:0x055b, B:270:0x0561, B:274:0x056f, B:275:0x0573, B:279:0x05be, B:283:0x05c8, B:285:0x05f2, B:286:0x05fa, B:282:0x05c4, B:278:0x05ba, B:255:0x050d, B:214:0x045c, B:217:0x0463, B:220:0x046e, B:229:0x0481, B:231:0x0487, B:237:0x049c, B:238:0x04ae, B:241:0x04bb, B:243:0x04c1, B:245:0x04f0, B:246:0x04f8, B:233:0x048e, B:215:0x045f, B:175:0x036b, B:177:0x0383, B:179:0x0387, B:180:0x0389, B:181:0x038f, B:183:0x03d1, B:184:0x03d4, B:147:0x02f2, B:148:0x02f6, B:150:0x02fb, B:160:0x0318, B:163:0x0323, B:169:0x0332, B:166:0x032b, B:171:0x0339, B:157:0x030a, B:159:0x0310, B:136:0x02b4, B:120:0x0282, B:122:0x0287, B:101:0x021b, B:103:0x0224, B:104:0x0227, B:106:0x0235, B:94:0x0207, B:95:0x020a, B:97:0x0213, B:98:0x0216, B:78:0x01b3, B:28:0x007b, B:29:0x0084, B:11:0x0039, B:13:0x0042), top: B:292:0x001f }] */
    @Override // p000X.C94B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        String strA0i;
        MigColorScheme migColorSchemeA00;
        Integer numValueOf;
        int iA00;
        boolean zA1W;
        String strA04;
        HT4 ht4;
        String strA0q;
        int i;
        C29V c29v;
        C29V c29v2;
        int i2;
        int intValue;
        C0M4 c0m4;
        String strA0t;
        C186418px c186418px;
        C26T c26tA04;
        AnonymousClass832 anonymousClass832;
        int iB7P;
        ITZ itzA00;
        C183238jm c183238jm;
        boolean zA00;
        boolean z;
        boolean zA02;
        String strA0t2;
        String strA0t3;
        EnumC142696ls enumC142696ls;
        C1732186w c1732186wA2N;
        boolean z2;
        CharSequence charSequence;
        C186418px c186418px2;
        String strA0t4;
        String strA0t5;
        Integer numA00;
        C119085j7 c119085j7A0y;
        ImmutableSet immutableSet;
        C118285hP c118285hPA11;
        String strA16;
        Capabilities capabilities;
        int intValue2;
        String strA0t6;
        int length;
        Long lA0g;
        String strA0t7;
        C24750yX.A0I(fbUserSession, c181488gO);
        int iA0A = AbstractC165627oS.A0A(interfaceC22305AjS, c41681s6, 2);
        C02M.A05("BaseGenericXmaTemplateRenderer.createComponent", -1532924267);
        try {
            C183048jR c183048jRAje = interfaceC22305AjS.Aje();
            if (c183048jRAje == null || (strA0i = c183048jRAje.A0k()) == null) {
                strA0i = ((HT4) interfaceC22305AjS).A0i();
            }
            C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
            if (interfaceC187048r6 == null || (migColorSchemeA00 = interfaceC187048r6.B0P()) == null) {
                migColorSchemeA00 = LightColorScheme.A00();
            }
            this.A00 = migColorSchemeA00;
            int intValue3 = c118275hOAzx != null ? c118275hOAzx.getIntValue(619724639) : -1;
            if (c118275hOAzx != null && (strA0t7 = c118275hOAzx.A0t(2036780306)) != null) {
                iA00 = Color.parseColor(strA0t7);
                numValueOf = Integer.valueOf(iA00);
                if (numValueOf != null) {
                    C273418w.A0G(this.A06);
                    if (AnonymousClass831.A00(fbUserSession)) {
                    }
                }
                C183098jX c183098jX = (intValue3 == iA0A || c118275hOAzx == null || c118275hOAzx.getIntValue(1208616083) != 2009) ? null : new C183098jX();
                C0M4 c0m42 = this.A05.A00;
                c0m42.get();
                Message message = c181488gO.A03;
                ThreadKey threadKey = message.A0V;
                EnumC183068jT enumC183068jTA0w = c118275hOAzx == null ? c118275hOAzx.A0w() : null;
                EnumC183068jT enumC183068jT = EnumC183068jT.OVERLAY_PREVIEW;
                boolean zA1W2 = C18O.A1W(enumC183068jTA0w, enumC183068jT);
                c0m42.get();
                EnumC183068jT enumC183068jTA0w2 = c118275hOAzx == null ? c118275hOAzx.A0w() : null;
                EnumC183068jT enumC183068jT2 = EnumC183068jT.BELOW_PREVIEW;
                zA1W = C18O.A1W(enumC183068jTA0w2, enumC183068jT2);
                c0m42.get();
                boolean zA01 = C183058jS.A01(fbUserSession, c118275hOAzx);
                String strA0t8 = c118275hOAzx == null ? c118275hOAzx.A0t(285928380) : null;
                MigColorScheme migColorScheme = this.A00;
                C183078jU c183078jU = (C183078jU) C273418w.A0D(this.A07);
                C24750yX.A0G(migColorScheme, iA0A);
                Integer numA002 = c183078jU.A00(interfaceC22305AjS, c181488gO);
                C1GB c1gbA00 = numA002 == null ? ((C183108jY) C1Y5.A00("com_facebook_messaging_xma_template_plugins_interfaces_media_GenericXmaMediaSpec", "All", new Object[]{c41681s6.A0C, c181488gO, interfaceC22305AjS, fbUserSession, interfaceC187048r6, null, c183098jX})).A00(c41681s6, migColorScheme, numA002.intValue()) : null;
                if (c118275hOAzx == null) {
                    C0C9 c0c9 = (C0C9) C273418w.A0D(this.A03);
                    String strA0t9 = c118275hOAzx.A0t(243764420);
                    String strA0t10 = c118275hOAzx.A0t(-1103796227);
                    String strA0t11 = c118275hOAzx.A0t(-1383636348);
                    strA04 = c0c9.A04(Long.valueOf((strA0t11 == null || (lA0g = AbstractC18180ln.A0g(strA0t11)) == null) ? 0L : lA0g.longValue()), strA0t9, strA0t10, false);
                } else {
                    strA04 = null;
                }
                if (c118275hOAzx != null || !c118275hOAzx.getBooleanValue(-1865817888) || (strA0t6 = c118275hOAzx.A0t(-628465240)) == null || (length = strA0t6.length()) == 0 || c118275hOAzx.getBooleanValue(543605389)) {
                    ht4 = (HT4) interfaceC22305AjS;
                    strA0q = ht4.A0q();
                } else {
                    ht4 = (HT4) interfaceC22305AjS;
                    SpannableString spannableString = new SpannableString(AbstractC165607oQ.A09(c41681s6).getString(2132023224, strA0t6, ht4.A0q()));
                    spannableString.setSpan(new StyleSpan(1), 0, length, 33);
                    strA0q = spannableString;
                }
                C0M4 c0m43 = this.A06.A00;
                c0m43.get();
                boolean zA012 = AnonymousClass831.A01(fbUserSession);
                i = 3;
                if (c118275hOAzx != null && !zA012 && (intValue2 = c118275hOAzx.getIntValue(-1297891331)) > 0) {
                    i = intValue2;
                }
                C29T c29t = (c118275hOAzx == null && c118275hOAzx.getBooleanValue(-1865817888)) ? C29T.A02 : null;
                if (numValueOf == null) {
                    int iIntValue = numValueOf.intValue();
                    c29v = AbstractC43351vP.A01(this.A00.BOc(), iIntValue) >= AbstractC43351vP.A01(this.A00.Abf(), iIntValue) ? C29V.A0G : C29V.A04;
                } else {
                    c0m43.get();
                    c29v = AnonymousClass831.A01(fbUserSession) ? C29V.A0G : C29V.A09;
                }
                if (numValueOf == null) {
                    int iIntValue2 = numValueOf.intValue();
                    c29v2 = AbstractC43351vP.A01(this.A00.BOc(), iIntValue2) >= AbstractC43351vP.A01(this.A00.Abf(), iIntValue2) ? C29V.A0G : C29V.A04;
                } else {
                    c0m43.get();
                    c29v2 = AnonymousClass831.A01(fbUserSession) ? C29V.A0G : ((AnonymousClass832) C273418w.A0D(this.A01)).A02(c118275hOAzx) ? C29V.A09 : null;
                }
                String strA0t12 = ht4.A0t(1752000145);
                int i3 = ((c118275hOAzx == null ? (EnumC142696ls) c118275hOAzx.A0h(EnumC142696ls.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1224923567) : null) != EnumC142696ls.VERIFIED_FOOTER ? EnumC183138jc.A04 : EnumC183138jc.A03).captionBodyType;
                c0m43.get();
                int i4 = AnonymousClass831.A01(fbUserSession) ? 1 : 5;
                C273418w.A0G(this.A02);
                boolean zA013 = C51682Qq.A01(threadKey == null ? C18O.A0g(threadKey) : null);
                c0m43.get();
                if (!AnonymousClass831.A01(fbUserSession)) {
                    i2 = 1;
                } else if (zA013) {
                    i2 = Integer.MAX_VALUE;
                } else {
                    i2 = 3;
                    if (c118275hOAzx != null && (intValue = c118275hOAzx.getIntValue(-190685101)) > 0) {
                        i2 = intValue;
                    }
                }
                C138726ee c138726eeBEp = interfaceC22305AjS.BEp();
                C58462jc c58462jcA0K = C18N.A0K(ht4, 1787871172, -1473848428);
                c0m4 = this.A01.A00;
                C186418px c186418px3 = null;
                c186418px3 = null;
                if (((AnonymousClass832) c0m4.get()).A02(c118275hOAzx)) {
                    String strA0k = c138726eeBEp != null ? c138726eeBEp.A0k() : null;
                    c0m42.get();
                    if (c118275hOAzx != null) {
                        EnumC183068jT enumC183068jTA0w3 = c118275hOAzx.A0w();
                        if (enumC183068jTA0w3 == enumC183068jT || enumC183068jTA0w3 == enumC183068jT2) {
                            if (c58462jcA0K != null) {
                                c186418px = new C186418px(c58462jcA0K.A0l(), C0RG.A01, (String) null);
                            } else if (strA0k != null && strA0k.length() != 0) {
                                c186418px = new C186418px(strA0k, C0RG.A01, (String) null);
                            }
                        }
                        strA0t = c118275hOAzx.A0t(-1052004909);
                    } else {
                        strA0t = null;
                    }
                    if ((strA0k != null && strA0k.length() != 0) || (strA0t != null && strA0t.length() != 0)) {
                        c186418px3 = new C186418px(strA0t, strA0k);
                    }
                    c186418px = c186418px3;
                } else {
                    c186418px = new C186418px((String) null, c118275hOAzx != null ? c118275hOAzx.A0t(1696235899) : null);
                }
                c26tA04 = AbstractC183168jf.A04((C183148jd) C1Y5.A00("com_facebook_messaging_xma_template_plugins_interfaces_bodyextra_GenericXmaBodyExtraSpec", "All", new Object[]{c181488gO, interfaceC22305AjS, fbUserSession, null}), c41681s6, this.A00);
                anonymousClass832 = (AnonymousClass832) c0m4.get();
                if (anonymousClass832.A02(c118275hOAzx)) {
                    itzA00 = null;
                } else {
                    String strA0t13 = c118275hOAzx.A0t(1009578334);
                    C06D.A02(strA0t13);
                    Uri uriA00 = AnonymousClass832.A00(Long.valueOf(c181488gO.Auf()), strA0t13);
                    if (interfaceC187048r6 != null) {
                        iB7P = AbstractC179568cG.A00(interfaceC187048r6, c181488gO.A0a ? C0RG.A00 : C0RG.A01, C0RG.A00);
                    } else {
                        iB7P = ((MigColorScheme) anonymousClass832.A02.get()).B7P();
                    }
                    itzA00 = AbstractC40436JEf.A00(uriA00, fbUserSession, c41681s6, message, (C203449kp) anonymousClass832.A01.get(), iB7P, ((MigColorScheme) anonymousClass832.A02.get()).BPB());
                }
                Context contextA00 = C41681s6.A00(c41681s6);
                C183208jj c183208jjA01 = C183208jj.A01(contextA00, fbUserSession);
                c183238jm = (C183238jm) C273418w.A0D(this.A04);
                ThreadSummary threadSummary = c181488gO.A05;
                zA00 = false;
                if (C18N.A1X(C1CO.A08(), 36321748148570249L) && c118275hOAzx != null) {
                    immutableSet = c183238jm.A00;
                    c118285hPA11 = c118275hOAzx.A11();
                    if (c118285hPA11 != null || (strA16 = AbstractC165607oQ.A16(c118285hPA11)) == null) {
                        strA16 = "";
                    }
                    if (immutableSet.contains(strA16) && threadSummary != null && (capabilities = threadSummary.A13) != null) {
                        zA00 = capabilities.A00(192);
                    }
                }
                C183248jn c183248jn = (C183248jn) C28231Dh.A01(contextA00, 68378);
                MigColorScheme migColorScheme2 = this.A00;
                String str = this.A08;
                C8YU c8yu = c181488gO.A04;
                C24750yX.A0B(c8yu);
                AnonymousClass834 anonymousClass834A02 = c183248jn.A02(contextA00, fbUserSession, interfaceC22305AjS, message, c8yu, threadKey, interfaceC187018r0, c183208jjA01, migColorScheme2, str, zA00);
                if (c26tA04 != null && itzA00 == null && strA0q == null && strA0i == null) {
                    z = false;
                    if (strA04 != null) {
                    }
                } else {
                    z = true;
                }
                zA02 = c181488gO.A02();
                if (zA02) {
                    MigColorScheme migColorScheme3 = (zA1W2 || (zA01 && zA1W)) ? this.A09 : this.A00;
                    String strA0t14 = c118275hOAzx != null ? c118275hOAzx.A0t(-628465240) : null;
                    if (c118275hOAzx != null) {
                        z2 = c118275hOAzx.A0w() == enumC183068jT2 && !z;
                        strA0t2 = c118275hOAzx.A0t(271657354);
                        if (c118275hOAzx == null) {
                            strA0t3 = c118275hOAzx.A0t(1149221114);
                            enumC142696ls = (EnumC142696ls) c118275hOAzx.A0h(EnumC142696ls.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1224923567);
                        } else {
                            strA0t3 = null;
                            enumC142696ls = null;
                        }
                        c0m42.get();
                        boolean zA1S = AnonymousClass001.A1S(C183058jS.A00(c118275hOAzx));
                        if (strA0t14 != null || strA0t14.length() == 0) {
                            c1732186wA2N = null;
                        } else {
                            C1732286x c1732286xA05 = C1732186w.A05(c41681s6);
                            c1732286xA05.A2P(fbUserSession);
                            c1732286xA05.A2Q(migColorScheme3);
                            C1732186w c1732186w = c1732286xA05.A01;
                            c1732186w.A08 = zA1W2;
                            c1732286xA05.A2S(strA0t3);
                            c1732286xA05.A2R(strA0t14);
                            c1732186w.A06 = strA0t2;
                            c1732186w.A00 = enumC142696ls;
                            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                            AbstractC93744aC.A1E(c1732286xA05, enumC45451zD);
                            AbstractC165617oR.A1G(c1732286xA05, enumC45451zD);
                            AbstractC93744aC.A1D(c1732286xA05, enumC45451zD);
                            c1732186w.A07 = zA1S;
                            if (zA1W) {
                                EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
                                AbstractC93744aC.A1E(c1732286xA05, enumC45451zD2);
                                AbstractC165617oR.A1G(c1732286xA05, enumC45451zD2);
                            }
                            c1732186wA2N = c1732286xA05.A2N();
                        }
                    }
                    strA0t2 = null;
                    if (z2) {
                        if (c186418px != null && (charSequence = (CharSequence) c186418px.A01) != null) {
                            strA0t2 = charSequence.toString();
                        }
                    } else if (c118275hOAzx != null) {
                        strA0t2 = c118275hOAzx.A0t(271657354);
                    }
                    if (c118275hOAzx == null) {
                    }
                    c0m42.get();
                    boolean zA1S2 = AnonymousClass001.A1S(C183058jS.A00(c118275hOAzx));
                    if (strA0t14 != null) {
                        c1732186wA2N = null;
                    }
                } else {
                    c1732186wA2N = null;
                }
                if (!zA1W) {
                    c186418px2 = null;
                    if (z) {
                        c186418px2 = c186418px;
                    }
                }
                List listA0t = !zA02 ? AnonymousClass001.A0t() : ((C183248jn) C28231Dh.A01(contextA00, 68378)).A03(contextA00, fbUserSession, interfaceC22305AjS, message, c8yu, threadKey, interfaceC187018r0, new C183258jo(interfaceC22305AjS), c183208jjA01, this.A00, str, iA0A, zA00);
                if (c118275hOAzx == null) {
                    strA0t4 = c118275hOAzx.A0t(-330832521);
                    strA0t5 = c118275hOAzx.A0t(-331186479);
                } else {
                    strA0t4 = null;
                    strA0t5 = null;
                }
                c0m42.get();
                numA00 = C183058jS.A00(c118275hOAzx);
                if (numA00 == null) {
                    if (strA0q == null && strA0i == null && listA0t.isEmpty()) {
                        C138736ef c138736efAyI = interfaceC22305AjS.AyI();
                        numA00 = (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null) ? null : Integer.valueOf(AbstractC165607oQ.A05(c119085j7A0y));
                    } else {
                        numA00 = null;
                    }
                }
                String strA12 = c118275hOAzx != null ? c118275hOAzx.A12() : null;
                MigColorScheme migColorScheme4 = this.A00;
                C24750yX.A0G(migColorScheme4, 2);
                C24750yX.A0G(listA0t, 20);
                AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
                anonymousClass837A05.A2R(migColorScheme4);
                anonymousClass837A05.A2P(c1732186wA2N);
                anonymousClass837A05.A2Q(c1gbA00);
                AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
                anonymousClass835.A0S = strA04;
                anonymousClass835.A0P = strA0q;
                anonymousClass835.A04 = i;
                anonymousClass835.A0E = c29t;
                anonymousClass835.A0D = c29v;
                anonymousClass835.A05 = c186418px2;
                anonymousClass835.A0L = strA0t12;
                anonymousClass835.A00 = i3;
                anonymousClass835.A01 = i4;
                anonymousClass835.A0O = strA0i;
                anonymousClass835.A03 = i2;
                anonymousClass835.A0C = c29v2;
                anonymousClass835.A07 = c26tA04 != null ? null : c26tA04.makeShallowCopy();
                anonymousClass835.A06 = itzA00 != null ? null : itzA00.makeShallowCopy();
                anonymousClass835.A0H = anonymousClass834A02;
                anonymousClass835.A0V = listA0t;
                anonymousClass837A05.A2L(strA0t4);
                anonymousClass835.A0N = strA0t5;
                anonymousClass835.A0I = c183098jX;
                anonymousClass835.A0c = zA1W2;
                anonymousClass835.A0d = zA1W;
                anonymousClass835.A0b = zA01;
                anonymousClass837A05.A15(iA00);
                anonymousClass835.A0T = strA0t8;
                anonymousClass835.A0U = strA12;
                if (numA00 != null) {
                    anonymousClass837A05.A0e(numA00.intValue());
                }
                AnonymousClass835 anonymousClass835A2N = anonymousClass837A05.A2N();
                C02M.A00(-45872327);
                return anonymousClass835A2N;
            }
            numValueOf = null;
            iA00 = interfaceC187048r6 != null ? AbstractC179568cG.A00(interfaceC187048r6, C0RG.A01, C0RG.A00) : this.A00.Az7();
            if (intValue3 == iA0A) {
            }
            C0M4 c0m422 = this.A05.A00;
            c0m422.get();
            Message message2 = c181488gO.A03;
            ThreadKey threadKey2 = message2.A0V;
            if (c118275hOAzx == null) {
            }
            EnumC183068jT enumC183068jT3 = EnumC183068jT.OVERLAY_PREVIEW;
            boolean zA1W22 = C18O.A1W(enumC183068jTA0w, enumC183068jT3);
            c0m422.get();
            if (c118275hOAzx == null) {
            }
            EnumC183068jT enumC183068jT22 = EnumC183068jT.BELOW_PREVIEW;
            zA1W = C18O.A1W(enumC183068jTA0w2, enumC183068jT22);
            c0m422.get();
            boolean zA014 = C183058jS.A01(fbUserSession, c118275hOAzx);
            if (c118275hOAzx == null) {
            }
            MigColorScheme migColorScheme5 = this.A00;
            C183078jU c183078jU2 = (C183078jU) C273418w.A0D(this.A07);
            C24750yX.A0G(migColorScheme5, iA0A);
            Integer numA0022 = c183078jU2.A00(interfaceC22305AjS, c181488gO);
            if (numA0022 == null) {
            }
            if (c118275hOAzx == null) {
            }
            if (c118275hOAzx != null) {
                ht4 = (HT4) interfaceC22305AjS;
                strA0q = ht4.A0q();
            }
            C0M4 c0m432 = this.A06.A00;
            c0m432.get();
            boolean zA0122 = AnonymousClass831.A01(fbUserSession);
            i = 3;
            if (c118275hOAzx != null) {
                i = intValue2;
            }
            if (c118275hOAzx == null) {
            }
            if (numValueOf == null) {
            }
            if (numValueOf == null) {
            }
            String strA0t122 = ht4.A0t(1752000145);
            int i32 = ((c118275hOAzx == null ? (EnumC142696ls) c118275hOAzx.A0h(EnumC142696ls.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1224923567) : null) != EnumC142696ls.VERIFIED_FOOTER ? EnumC183138jc.A04 : EnumC183138jc.A03).captionBodyType;
            c0m432.get();
            if (AnonymousClass831.A01(fbUserSession)) {
            }
            C273418w.A0G(this.A02);
            boolean zA0132 = C51682Qq.A01(threadKey2 == null ? C18O.A0g(threadKey2) : null);
            c0m432.get();
            if (!AnonymousClass831.A01(fbUserSession)) {
            }
            C138726ee c138726eeBEp2 = interfaceC22305AjS.BEp();
            C58462jc c58462jcA0K2 = C18N.A0K(ht4, 1787871172, -1473848428);
            c0m4 = this.A01.A00;
            C186418px c186418px32 = null;
            c186418px32 = null;
            if (((AnonymousClass832) c0m4.get()).A02(c118275hOAzx)) {
            }
            c26tA04 = AbstractC183168jf.A04((C183148jd) C1Y5.A00("com_facebook_messaging_xma_template_plugins_interfaces_bodyextra_GenericXmaBodyExtraSpec", "All", new Object[]{c181488gO, interfaceC22305AjS, fbUserSession, null}), c41681s6, this.A00);
            anonymousClass832 = (AnonymousClass832) c0m4.get();
            if (anonymousClass832.A02(c118275hOAzx)) {
            }
            Context contextA002 = C41681s6.A00(c41681s6);
            C183208jj c183208jjA012 = C183208jj.A01(contextA002, fbUserSession);
            c183238jm = (C183238jm) C273418w.A0D(this.A04);
            ThreadSummary threadSummary2 = c181488gO.A05;
            zA00 = false;
            if (C18N.A1X(C1CO.A08(), 36321748148570249L)) {
                immutableSet = c183238jm.A00;
                c118285hPA11 = c118275hOAzx.A11();
                if (c118285hPA11 != null) {
                    strA16 = "";
                    if (immutableSet.contains(strA16)) {
                        zA00 = capabilities.A00(192);
                    }
                }
            }
            C183248jn c183248jn2 = (C183248jn) C28231Dh.A01(contextA002, 68378);
            MigColorScheme migColorScheme22 = this.A00;
            String str2 = this.A08;
            C8YU c8yu2 = c181488gO.A04;
            C24750yX.A0B(c8yu2);
            AnonymousClass834 anonymousClass834A022 = c183248jn2.A02(contextA002, fbUserSession, interfaceC22305AjS, message2, c8yu2, threadKey2, interfaceC187018r0, c183208jjA012, migColorScheme22, str2, zA00);
            if (c26tA04 != null) {
                z = true;
            }
            zA02 = c181488gO.A02();
            if (zA02) {
            }
            if (!zA1W) {
            }
            if (!zA02) {
            }
            if (c118275hOAzx == null) {
            }
            c0m422.get();
            numA00 = C183058jS.A00(c118275hOAzx);
            if (numA00 == null) {
            }
            if (c118275hOAzx != null) {
            }
            MigColorScheme migColorScheme42 = this.A00;
            C24750yX.A0G(migColorScheme42, 2);
            C24750yX.A0G(listA0t, 20);
            AnonymousClass837 anonymousClass837A052 = AnonymousClass835.A05(c41681s6);
            anonymousClass837A052.A2R(migColorScheme42);
            anonymousClass837A052.A2P(c1732186wA2N);
            anonymousClass837A052.A2Q(c1gbA00);
            AnonymousClass835 anonymousClass8352 = anonymousClass837A052.A01;
            anonymousClass8352.A0S = strA04;
            anonymousClass8352.A0P = strA0q;
            anonymousClass8352.A04 = i;
            anonymousClass8352.A0E = c29t;
            anonymousClass8352.A0D = c29v;
            anonymousClass8352.A05 = c186418px2;
            anonymousClass8352.A0L = strA0t122;
            anonymousClass8352.A00 = i32;
            anonymousClass8352.A01 = i4;
            anonymousClass8352.A0O = strA0i;
            anonymousClass8352.A03 = i2;
            anonymousClass8352.A0C = c29v2;
            anonymousClass8352.A07 = c26tA04 != null ? null : c26tA04.makeShallowCopy();
            anonymousClass8352.A06 = itzA00 != null ? null : itzA00.makeShallowCopy();
            anonymousClass8352.A0H = anonymousClass834A022;
            anonymousClass8352.A0V = listA0t;
            anonymousClass837A052.A2L(strA0t4);
            anonymousClass8352.A0N = strA0t5;
            anonymousClass8352.A0I = c183098jX;
            anonymousClass8352.A0c = zA1W22;
            anonymousClass8352.A0d = zA1W;
            anonymousClass8352.A0b = zA014;
            anonymousClass837A052.A15(iA00);
            anonymousClass8352.A0T = strA0t8;
            anonymousClass8352.A0U = strA12;
            if (numA00 != null) {
            }
            AnonymousClass835 anonymousClass835A2N2 = anonymousClass837A052.A2N();
            C02M.A00(-45872327);
            return anonymousClass835A2N2;
        } catch (Throwable th) {
            C02M.A00(473017414);
            throw th;
        }
    }
}
