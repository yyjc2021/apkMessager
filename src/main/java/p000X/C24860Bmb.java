package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.adminviewmemberlistemptystate.AdminViewMemberListEmptyStateImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.memberrequestheader.MemberRequestHeaderImplementation;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinchatheader.RequestToJoinChatHeaderImplementation;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoincommunityheader.RequestToJoinCommunityHeaderImplementation;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.groups.members.model.EmptyStateDecorImage;
import com.facebook.messaging.groups.plugins.core.defaultmemberlistemptystate.DefaultMemberListEmptyStateImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bmb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24860Bmb extends C1H4 {
    public int A00;
    public C0X0 A01;
    public AbstractC89334Eq A02;
    public FbUserSession A03;
    public C6Xc A04;
    public InterfaceC30070E7h A05;
    public E9W A06;
    public InterfaceC30040E6d A07;
    public InterfaceC30071E7i A08;
    public EnumC28011By A09;
    public ThreadSummary A0A;
    public C45J A0B;
    public C134936Up A0C;
    public MigColorScheme A0D;
    public ParcelableSecondaryData A0E;
    public Integer A0F;
    public HashMap A0G;
    public List A0H;
    public List A0I;
    public List A0J;
    public List A0K;
    public List A0L;
    public List A0M;
    public Set A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02e0 A[Catch: all -> 0x0c56, TRY_ENTER, TryCatch #11 {all -> 0x0c56, blocks: (B:26:0x0142, B:28:0x0146, B:84:0x0269, B:81:0x025f, B:277:0x0656, B:278:0x0659, B:85:0x026c, B:87:0x0272, B:98:0x02c9, B:265:0x062d, B:274:0x0649, B:103:0x02e0, B:105:0x02e4, B:134:0x0381, B:131:0x0377, B:135:0x0384, B:137:0x0388, B:263:0x0623, B:189:0x0476, B:191:0x047a, B:238:0x0577, B:235:0x056a, B:239:0x057a, B:241:0x057e, B:260:0x0618, B:88:0x027e, B:93:0x029b, B:95:0x02a5, B:97:0x02ab, B:101:0x02d5, B:270:0x0645, B:272:0x0647, B:138:0x0394, B:140:0x03ae, B:142:0x03ba, B:144:0x03c2, B:146:0x03c6, B:148:0x03d0, B:150:0x03d4, B:152:0x03de, B:153:0x03e0, B:155:0x03e4, B:160:0x03ed, B:162:0x03f3, B:168:0x0402, B:169:0x040a, B:171:0x0415, B:173:0x041f, B:174:0x0421, B:179:0x042c, B:181:0x0436, B:187:0x0442, B:188:0x0470, B:242:0x058a, B:244:0x059b, B:247:0x05a3, B:249:0x05b4, B:251:0x05be, B:254:0x05cc, B:256:0x05d4, B:259:0x05db, B:269:0x0641, B:267:0x0637, B:268:0x063c, B:192:0x048a, B:194:0x048e, B:196:0x0494, B:204:0x04b0, B:206:0x04bc, B:208:0x04c4, B:210:0x04ce, B:212:0x04e2, B:214:0x04e8, B:216:0x04ee, B:218:0x052b, B:222:0x053b, B:224:0x0541, B:226:0x0549, B:227:0x0558, B:228:0x055b, B:230:0x0564, B:229:0x0560, B:197:0x0499, B:199:0x049f, B:201:0x04a3, B:202:0x04a8, B:232:0x0566, B:233:0x0568, B:106:0x02f4, B:108:0x02f8, B:110:0x02fe, B:118:0x031a, B:120:0x0324, B:125:0x032f, B:126:0x036f, B:111:0x0303, B:113:0x0309, B:115:0x030d, B:116:0x0312, B:128:0x0373, B:129:0x0375, B:29:0x0156, B:31:0x015a, B:33:0x0160, B:41:0x017c, B:43:0x0192, B:45:0x019c, B:47:0x01a8, B:49:0x01ae, B:51:0x01b4, B:53:0x01c8, B:55:0x01d2, B:57:0x01dc, B:60:0x01e8, B:62:0x021c, B:68:0x022e, B:70:0x0234, B:72:0x023c, B:73:0x024b, B:74:0x024e, B:76:0x0257, B:75:0x0253, B:65:0x0221, B:67:0x022b, B:34:0x0165, B:36:0x016b, B:38:0x016f, B:39:0x0174, B:78:0x0259, B:79:0x025d), top: B:476:0x0142, inners: #3, #5, #10, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0388 A[Catch: all -> 0x0c56, TRY_LEAVE, TryCatch #11 {all -> 0x0c56, blocks: (B:26:0x0142, B:28:0x0146, B:84:0x0269, B:81:0x025f, B:277:0x0656, B:278:0x0659, B:85:0x026c, B:87:0x0272, B:98:0x02c9, B:265:0x062d, B:274:0x0649, B:103:0x02e0, B:105:0x02e4, B:134:0x0381, B:131:0x0377, B:135:0x0384, B:137:0x0388, B:263:0x0623, B:189:0x0476, B:191:0x047a, B:238:0x0577, B:235:0x056a, B:239:0x057a, B:241:0x057e, B:260:0x0618, B:88:0x027e, B:93:0x029b, B:95:0x02a5, B:97:0x02ab, B:101:0x02d5, B:270:0x0645, B:272:0x0647, B:138:0x0394, B:140:0x03ae, B:142:0x03ba, B:144:0x03c2, B:146:0x03c6, B:148:0x03d0, B:150:0x03d4, B:152:0x03de, B:153:0x03e0, B:155:0x03e4, B:160:0x03ed, B:162:0x03f3, B:168:0x0402, B:169:0x040a, B:171:0x0415, B:173:0x041f, B:174:0x0421, B:179:0x042c, B:181:0x0436, B:187:0x0442, B:188:0x0470, B:242:0x058a, B:244:0x059b, B:247:0x05a3, B:249:0x05b4, B:251:0x05be, B:254:0x05cc, B:256:0x05d4, B:259:0x05db, B:269:0x0641, B:267:0x0637, B:268:0x063c, B:192:0x048a, B:194:0x048e, B:196:0x0494, B:204:0x04b0, B:206:0x04bc, B:208:0x04c4, B:210:0x04ce, B:212:0x04e2, B:214:0x04e8, B:216:0x04ee, B:218:0x052b, B:222:0x053b, B:224:0x0541, B:226:0x0549, B:227:0x0558, B:228:0x055b, B:230:0x0564, B:229:0x0560, B:197:0x0499, B:199:0x049f, B:201:0x04a3, B:202:0x04a8, B:232:0x0566, B:233:0x0568, B:106:0x02f4, B:108:0x02f8, B:110:0x02fe, B:118:0x031a, B:120:0x0324, B:125:0x032f, B:126:0x036f, B:111:0x0303, B:113:0x0309, B:115:0x030d, B:116:0x0312, B:128:0x0373, B:129:0x0375, B:29:0x0156, B:31:0x015a, B:33:0x0160, B:41:0x017c, B:43:0x0192, B:45:0x019c, B:47:0x01a8, B:49:0x01ae, B:51:0x01b4, B:53:0x01c8, B:55:0x01d2, B:57:0x01dc, B:60:0x01e8, B:62:0x021c, B:68:0x022e, B:70:0x0234, B:72:0x023c, B:73:0x024b, B:74:0x024e, B:76:0x0257, B:75:0x0253, B:65:0x0221, B:67:0x022b, B:34:0x0165, B:36:0x016b, B:38:0x016f, B:39:0x0174, B:78:0x0259, B:79:0x025d), top: B:476:0x0142, inners: #3, #5, #10, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03f3 A[Catch: Exception -> 0x0646, all -> 0x0648, TryCatch #13 {Exception -> 0x0646, blocks: (B:88:0x027e, B:93:0x029b, B:95:0x02a5, B:97:0x02ab, B:101:0x02d5, B:270:0x0645, B:138:0x0394, B:140:0x03ae, B:142:0x03ba, B:144:0x03c2, B:146:0x03c6, B:148:0x03d0, B:150:0x03d4, B:152:0x03de, B:153:0x03e0, B:155:0x03e4, B:160:0x03ed, B:162:0x03f3, B:168:0x0402, B:169:0x040a, B:171:0x0415, B:173:0x041f, B:174:0x0421, B:179:0x042c, B:181:0x0436, B:187:0x0442, B:188:0x0470, B:242:0x058a, B:244:0x059b, B:247:0x05a3, B:249:0x05b4, B:251:0x05be, B:254:0x05cc, B:256:0x05d4, B:259:0x05db, B:269:0x0641, B:267:0x0637, B:268:0x063c), top: B:467:0x0270, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0476 A[Catch: all -> 0x0c56, TRY_ENTER, TryCatch #11 {all -> 0x0c56, blocks: (B:26:0x0142, B:28:0x0146, B:84:0x0269, B:81:0x025f, B:277:0x0656, B:278:0x0659, B:85:0x026c, B:87:0x0272, B:98:0x02c9, B:265:0x062d, B:274:0x0649, B:103:0x02e0, B:105:0x02e4, B:134:0x0381, B:131:0x0377, B:135:0x0384, B:137:0x0388, B:263:0x0623, B:189:0x0476, B:191:0x047a, B:238:0x0577, B:235:0x056a, B:239:0x057a, B:241:0x057e, B:260:0x0618, B:88:0x027e, B:93:0x029b, B:95:0x02a5, B:97:0x02ab, B:101:0x02d5, B:270:0x0645, B:272:0x0647, B:138:0x0394, B:140:0x03ae, B:142:0x03ba, B:144:0x03c2, B:146:0x03c6, B:148:0x03d0, B:150:0x03d4, B:152:0x03de, B:153:0x03e0, B:155:0x03e4, B:160:0x03ed, B:162:0x03f3, B:168:0x0402, B:169:0x040a, B:171:0x0415, B:173:0x041f, B:174:0x0421, B:179:0x042c, B:181:0x0436, B:187:0x0442, B:188:0x0470, B:242:0x058a, B:244:0x059b, B:247:0x05a3, B:249:0x05b4, B:251:0x05be, B:254:0x05cc, B:256:0x05d4, B:259:0x05db, B:269:0x0641, B:267:0x0637, B:268:0x063c, B:192:0x048a, B:194:0x048e, B:196:0x0494, B:204:0x04b0, B:206:0x04bc, B:208:0x04c4, B:210:0x04ce, B:212:0x04e2, B:214:0x04e8, B:216:0x04ee, B:218:0x052b, B:222:0x053b, B:224:0x0541, B:226:0x0549, B:227:0x0558, B:228:0x055b, B:230:0x0564, B:229:0x0560, B:197:0x0499, B:199:0x049f, B:201:0x04a3, B:202:0x04a8, B:232:0x0566, B:233:0x0568, B:106:0x02f4, B:108:0x02f8, B:110:0x02fe, B:118:0x031a, B:120:0x0324, B:125:0x032f, B:126:0x036f, B:111:0x0303, B:113:0x0309, B:115:0x030d, B:116:0x0312, B:128:0x0373, B:129:0x0375, B:29:0x0156, B:31:0x015a, B:33:0x0160, B:41:0x017c, B:43:0x0192, B:45:0x019c, B:47:0x01a8, B:49:0x01ae, B:51:0x01b4, B:53:0x01c8, B:55:0x01d2, B:57:0x01dc, B:60:0x01e8, B:62:0x021c, B:68:0x022e, B:70:0x0234, B:72:0x023c, B:73:0x024b, B:74:0x024e, B:76:0x0257, B:75:0x0253, B:65:0x0221, B:67:0x022b, B:34:0x0165, B:36:0x016b, B:38:0x016f, B:39:0x0174, B:78:0x0259, B:79:0x025d), top: B:476:0x0142, inners: #3, #5, #10, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x062d A[Catch: all -> 0x0c56, PHI: r3 r9
      0x062d: PHI (r3v201 long) = (r3v62 long), (r3v115 long), (r3v209 long) binds: [B:262:0x0622, B:264:0x062b, B:100:0x02d3] A[DONT_GENERATE, DONT_INLINE]
      0x062d: PHI (r9v21 X.Bm9) = (r9v25 X.Bm9), (r9v26 X.Bm9), (r9v27 X.Bm9) binds: [B:262:0x0622, B:264:0x062b, B:100:0x02d3] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #11 {all -> 0x0c56, blocks: (B:26:0x0142, B:28:0x0146, B:84:0x0269, B:81:0x025f, B:277:0x0656, B:278:0x0659, B:85:0x026c, B:87:0x0272, B:98:0x02c9, B:265:0x062d, B:274:0x0649, B:103:0x02e0, B:105:0x02e4, B:134:0x0381, B:131:0x0377, B:135:0x0384, B:137:0x0388, B:263:0x0623, B:189:0x0476, B:191:0x047a, B:238:0x0577, B:235:0x056a, B:239:0x057a, B:241:0x057e, B:260:0x0618, B:88:0x027e, B:93:0x029b, B:95:0x02a5, B:97:0x02ab, B:101:0x02d5, B:270:0x0645, B:272:0x0647, B:138:0x0394, B:140:0x03ae, B:142:0x03ba, B:144:0x03c2, B:146:0x03c6, B:148:0x03d0, B:150:0x03d4, B:152:0x03de, B:153:0x03e0, B:155:0x03e4, B:160:0x03ed, B:162:0x03f3, B:168:0x0402, B:169:0x040a, B:171:0x0415, B:173:0x041f, B:174:0x0421, B:179:0x042c, B:181:0x0436, B:187:0x0442, B:188:0x0470, B:242:0x058a, B:244:0x059b, B:247:0x05a3, B:249:0x05b4, B:251:0x05be, B:254:0x05cc, B:256:0x05d4, B:259:0x05db, B:269:0x0641, B:267:0x0637, B:268:0x063c, B:192:0x048a, B:194:0x048e, B:196:0x0494, B:204:0x04b0, B:206:0x04bc, B:208:0x04c4, B:210:0x04ce, B:212:0x04e2, B:214:0x04e8, B:216:0x04ee, B:218:0x052b, B:222:0x053b, B:224:0x0541, B:226:0x0549, B:227:0x0558, B:228:0x055b, B:230:0x0564, B:229:0x0560, B:197:0x0499, B:199:0x049f, B:201:0x04a3, B:202:0x04a8, B:232:0x0566, B:233:0x0568, B:106:0x02f4, B:108:0x02f8, B:110:0x02fe, B:118:0x031a, B:120:0x0324, B:125:0x032f, B:126:0x036f, B:111:0x0303, B:113:0x0309, B:115:0x030d, B:116:0x0312, B:128:0x0373, B:129:0x0375, B:29:0x0156, B:31:0x015a, B:33:0x0160, B:41:0x017c, B:43:0x0192, B:45:0x019c, B:47:0x01a8, B:49:0x01ae, B:51:0x01b4, B:53:0x01c8, B:55:0x01d2, B:57:0x01dc, B:60:0x01e8, B:62:0x021c, B:68:0x022e, B:70:0x0234, B:72:0x023c, B:73:0x024b, B:74:0x024e, B:76:0x0257, B:75:0x0253, B:65:0x0221, B:67:0x022b, B:34:0x0165, B:36:0x016b, B:38:0x016f, B:39:0x0174, B:78:0x0259, B:79:0x025d), top: B:476:0x0142, inners: #3, #5, #10, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x093e  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x09cb A[Catch: all -> 0x0c34, TRY_LEAVE, TryCatch #9 {all -> 0x0c34, blocks: (B:350:0x0950, B:352:0x0954, B:366:0x09a9, B:377:0x09c4, B:374:0x09ba, B:450:0x0c2c, B:451:0x0c2f, B:378:0x09c7, B:380:0x09cb, B:441:0x0c0f, B:443:0x0c17, B:447:0x0c21, B:390:0x0ae8, B:392:0x0aec, B:422:0x0b75, B:433:0x0b93, B:430:0x0b86, B:434:0x0b96, B:436:0x0b9a, B:438:0x0c06, B:381:0x09d3, B:385:0x0a3e, B:387:0x0ab3, B:388:0x0ad4, B:384:0x09f1, B:445:0x0c1f, B:437:0x0ba2, B:393:0x0afc, B:395:0x0b00, B:397:0x0b06, B:405:0x0b22, B:407:0x0b2b, B:409:0x0b31, B:411:0x0b3b, B:413:0x0b3f, B:415:0x0b51, B:418:0x0b57, B:421:0x0b5d, B:424:0x0b7a, B:425:0x0b7e, B:398:0x0b0b, B:400:0x0b11, B:402:0x0b15, B:403:0x0b1a, B:427:0x0b82, B:428:0x0b84, B:353:0x0964, B:355:0x0968, B:357:0x096e, B:363:0x0988, B:365:0x0991, B:368:0x09ae, B:369:0x09b2, B:358:0x0973, B:360:0x097b, B:361:0x0980, B:371:0x09b6, B:372:0x09b8), top: B:474:0x0950, inners: #0, #1, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0ae8 A[Catch: all -> 0x0c34, TRY_ENTER, TryCatch #9 {all -> 0x0c34, blocks: (B:350:0x0950, B:352:0x0954, B:366:0x09a9, B:377:0x09c4, B:374:0x09ba, B:450:0x0c2c, B:451:0x0c2f, B:378:0x09c7, B:380:0x09cb, B:441:0x0c0f, B:443:0x0c17, B:447:0x0c21, B:390:0x0ae8, B:392:0x0aec, B:422:0x0b75, B:433:0x0b93, B:430:0x0b86, B:434:0x0b96, B:436:0x0b9a, B:438:0x0c06, B:381:0x09d3, B:385:0x0a3e, B:387:0x0ab3, B:388:0x0ad4, B:384:0x09f1, B:445:0x0c1f, B:437:0x0ba2, B:393:0x0afc, B:395:0x0b00, B:397:0x0b06, B:405:0x0b22, B:407:0x0b2b, B:409:0x0b31, B:411:0x0b3b, B:413:0x0b3f, B:415:0x0b51, B:418:0x0b57, B:421:0x0b5d, B:424:0x0b7a, B:425:0x0b7e, B:398:0x0b0b, B:400:0x0b11, B:402:0x0b15, B:403:0x0b1a, B:427:0x0b82, B:428:0x0b84, B:353:0x0964, B:355:0x0968, B:357:0x096e, B:363:0x0988, B:365:0x0991, B:368:0x09ae, B:369:0x09b2, B:358:0x0973, B:360:0x097b, B:361:0x0980, B:371:0x09b6, B:372:0x09b8), top: B:474:0x0950, inners: #0, #1, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0b56  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0b78  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022b A[Catch: Exception -> 0x0258, all -> 0x025e, TRY_ENTER, TryCatch #4 {Exception -> 0x0258, blocks: (B:29:0x0156, B:31:0x015a, B:33:0x0160, B:41:0x017c, B:43:0x0192, B:45:0x019c, B:47:0x01a8, B:49:0x01ae, B:51:0x01b4, B:53:0x01c8, B:55:0x01d2, B:57:0x01dc, B:60:0x01e8, B:62:0x021c, B:68:0x022e, B:70:0x0234, B:72:0x023c, B:73:0x024b, B:74:0x024e, B:76:0x0257, B:75:0x0253, B:65:0x0221, B:67:0x022b, B:34:0x0165, B:36:0x016b, B:38:0x016f, B:39:0x0174), top: B:468:0x0156, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0272 A[Catch: all -> 0x0c56, TRY_LEAVE, TryCatch #11 {all -> 0x0c56, blocks: (B:26:0x0142, B:28:0x0146, B:84:0x0269, B:81:0x025f, B:277:0x0656, B:278:0x0659, B:85:0x026c, B:87:0x0272, B:98:0x02c9, B:265:0x062d, B:274:0x0649, B:103:0x02e0, B:105:0x02e4, B:134:0x0381, B:131:0x0377, B:135:0x0384, B:137:0x0388, B:263:0x0623, B:189:0x0476, B:191:0x047a, B:238:0x0577, B:235:0x056a, B:239:0x057a, B:241:0x057e, B:260:0x0618, B:88:0x027e, B:93:0x029b, B:95:0x02a5, B:97:0x02ab, B:101:0x02d5, B:270:0x0645, B:272:0x0647, B:138:0x0394, B:140:0x03ae, B:142:0x03ba, B:144:0x03c2, B:146:0x03c6, B:148:0x03d0, B:150:0x03d4, B:152:0x03de, B:153:0x03e0, B:155:0x03e4, B:160:0x03ed, B:162:0x03f3, B:168:0x0402, B:169:0x040a, B:171:0x0415, B:173:0x041f, B:174:0x0421, B:179:0x042c, B:181:0x0436, B:187:0x0442, B:188:0x0470, B:242:0x058a, B:244:0x059b, B:247:0x05a3, B:249:0x05b4, B:251:0x05be, B:254:0x05cc, B:256:0x05d4, B:259:0x05db, B:269:0x0641, B:267:0x0637, B:268:0x063c, B:192:0x048a, B:194:0x048e, B:196:0x0494, B:204:0x04b0, B:206:0x04bc, B:208:0x04c4, B:210:0x04ce, B:212:0x04e2, B:214:0x04e8, B:216:0x04ee, B:218:0x052b, B:222:0x053b, B:224:0x0541, B:226:0x0549, B:227:0x0558, B:228:0x055b, B:230:0x0564, B:229:0x0560, B:197:0x0499, B:199:0x049f, B:201:0x04a3, B:202:0x04a8, B:232:0x0566, B:233:0x0568, B:106:0x02f4, B:108:0x02f8, B:110:0x02fe, B:118:0x031a, B:120:0x0324, B:125:0x032f, B:126:0x036f, B:111:0x0303, B:113:0x0309, B:115:0x030d, B:116:0x0312, B:128:0x0373, B:129:0x0375, B:29:0x0156, B:31:0x015a, B:33:0x0160, B:41:0x017c, B:43:0x0192, B:45:0x019c, B:47:0x01a8, B:49:0x01ae, B:51:0x01b4, B:53:0x01c8, B:55:0x01d2, B:57:0x01dc, B:60:0x01e8, B:62:0x021c, B:68:0x022e, B:70:0x0234, B:72:0x023c, B:73:0x024b, B:74:0x024e, B:76:0x0257, B:75:0x0253, B:65:0x0221, B:67:0x022b, B:34:0x0165, B:36:0x016b, B:38:0x016f, B:39:0x0174, B:78:0x0259, B:79:0x025d), top: B:476:0x0142, inners: #3, #5, #10, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029a  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        boolean z;
        long j;
        boolean zA00;
        Boolean bool;
        Object obj;
        CommunityExtraData communityExtraData;
        MemberRequestApprovalSetting memberRequestApprovalSettingA03;
        List listA11;
        Fragment fragment;
        Boolean boolBZU;
        int i;
        Object obj2;
        Object obj3;
        Community community;
        long j2;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        CommunityExtraData communityExtraData2;
        List listA112;
        Fragment fragment2;
        Boolean boolBZU2;
        boolean z2;
        RequestToJoinChatInfo requestToJoinChatInfo;
        RequestToJoinChatInfo requestToJoinChatInfo2;
        boolean zA003;
        Boolean bool3;
        Object obj5;
        Boolean boolBZU3;
        long j3;
        int i2;
        long j4;
        boolean zA0F;
        boolean zA004;
        Boolean bool4;
        Object obj6;
        CommunityExtraData communityExtraDataA0a;
        Community community2;
        CommunityMessagingFbGroupType communityMessagingFbGroupType;
        Boolean boolBZU4;
        C26T c26t;
        C25457Bwv c25457BwvA06;
        boolean zBooleanValue;
        Object obj7;
        Boolean boolBZU5;
        ImmutableList immutableListA08;
        Uri uriA04;
        boolean z3;
        boolean z4;
        ThreadKey threadKey;
        C24832Bm9 c24832Bm9;
        C24832Bm9 c24832Bm92;
        boolean zA0F2;
        C26719CiS c26719CiS = null;
        C24750yX.A0G(c479229a, 0);
        List list = (List) C2J4.A00(c479229a, new C29678DwX(37, this, c479229a), new Object[]{this.A0M});
        DB5 db5 = (DB5) AbstractC22355AkG.A0q(c479229a, 82988);
        FbUserSession fbUserSession = this.A03;
        ThreadSummary threadSummary = this.A0A;
        MigColorScheme migColorScheme = this.A0D;
        Integer num = this.A0F;
        ParcelableSecondaryData parcelableSecondaryData = this.A0E;
        C0X0 c0x0 = this.A01;
        List list2 = this.A0K;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1GB c1gb = null;
        C26720CiT c26720CiT = (C26720CiT) C1Y5.A00("com_facebook_messaging_groups_plugins_interfaces_memberlistheader_MemberListHeaderInterfaceSpec", "All", new Object[]{AbstractC480329m.A00(c479229a), fbUserSession, migColorScheme, list2, threadSummary, num, parcelableSecondaryData, c0x0});
        InterfaceC30040E6d interfaceC30040E6d = this.A07;
        if (interfaceC30040E6d == null) {
            z = false;
        } else {
            c41681s6 = c479229a.A06;
            c26719CiS = (C26719CiS) C1Y5.A00("com_facebook_messaging_groups_plugins_interfaces_memberlistemptystateconfig_MemberListEmptyStateConfigInterfaceSpec", "All", new Object[]{fbUserSession, c41681s6, migColorScheme, interfaceC30040E6d, parcelableSecondaryData});
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            z = true;
        }
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num2, 1.0f, 1);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C1YE c1ye = c41681s6;
        if (!list.isEmpty()) {
            c1ye = c41681s6;
            if (!this.A0R) {
                C120685mW c120685mW = new C120685mW();
                int i3 = 0;
                for (Object obj8 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    String str = (String) obj8;
                    Set set = this.A0N;
                    c120685mW.A02((set == null || !set.contains(Integer.valueOf(i3))) ? null : new BTS(C0RG.A00, num2, 7), str);
                    i3 = i4;
                }
                c2h4A0V.A00(new C120725mb(null, null, EnumC44251wz.A04, null, migColorScheme, EnumC120715ma.A03, new DST(this, 6), c120685mW.A00(), this.A00, true, false, false));
                c1ye = i3;
            }
        }
        CWB cwb = c26720CiT.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = cwb.A08;
        c1ye2.A05("messaging.groups.memberlistheader.MemberListHeaderInterfaceSpec", "getMemberListHeaderText");
        C24832Bm9 c24832Bm93 = null;
        c1ye2.A00();
        boolean zA1S = AnonymousClass001.A1S(interfaceC30040E6d);
        atomicIntegerA15.getAndIncrement();
        C1YE c1ye3 = cwb.A08;
        c1ye3.A05("messaging.groups.memberlistheader.MemberListHeaderInterfaceSpec", "getMemberListHeaderComponent");
        try {
            if (cwb.A0C != null) {
                obj2 = cwb.A0C;
                obj3 = C1Y5.A03;
                if (obj2 != obj3) {
                }
                c2h4A0V.A00(c24832Bm93);
                if (this.A0O) {
                }
                if (interfaceC30040E6d == null) {
                }
                return AbstractC165607oQ.A0Y(c1gb, c41681s62, c2h4A0V, c29xA00);
            }
            try {
                atomicIntegerA15.getAndIncrement();
                c1ye = cwb.A08;
                String strA00 = AbstractC165597oP.A00(17);
                c1ye.A02("messaging.communitymessaging.memberrequest.memberrequestheader.MemberRequestHeaderImplementation");
                try {
                    C4H2 c4h2 = cwb.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i5 = C1Y5.A00;
                        zA00 = (AbstractC26684Chs.A00 != i5 || (bool = AbstractC26684Chs.A01) == null) ? AbstractC26684Chs.A00(c1ye, atomicIntegerA15, i5) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = cwb.A00;
                        FbUserSession fbUserSession2 = cwb.A02;
                        Integer num3 = cwb.A0B;
                        ParcelableSecondaryData parcelableSecondaryData2 = cwb.A0A;
                        C24750yX.A0G(fbUserSession2, 1);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession2, 67855);
                        if (parcelableSecondaryData2 == null || (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData2, CommunityExtraData.class, null)) == null) {
                            obj = C1Y5.A03;
                            cwb.A0C = obj;
                            C18P.A17(c1ye);
                            obj2 = cwb.A0C;
                            obj3 = C1Y5.A03;
                            try {
                                try {
                                    if (obj2 != obj3) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye3.A04("messaging.communitymessaging.memberrequest.memberrequestheader.MemberRequestHeaderImplementation", "getMemberListHeaderComponent");
                                        MemberRequestHeaderImplementation memberRequestHeaderImplementation = cwb.A04;
                                        FbUserSession fbUserSession3 = memberRequestHeaderImplementation.A03;
                                        boolean zA005 = ((C52712Wn) AbstractC29061Hl.A06(fbUserSession3, 67855)).A00(48, memberRequestHeaderImplementation.A07.A00);
                                        if (!zA005) {
                                            boolean z5 = zA1S ? false : true;
                                            boolean z6 = !zA1S;
                                            MigColorScheme migColorScheme2 = memberRequestHeaderImplementation.A08;
                                            EA7 ea7 = memberRequestHeaderImplementation.A06;
                                            MemberRequestApprovalSetting memberRequestApprovalSetting = MemberRequestHeaderImplementation.A0B;
                                            if (memberRequestApprovalSetting == null) {
                                                C24750yX.A0O("approvalSetting");
                                                throw C0RU.createAndThrow();
                                            }
                                            boolean zA1W = C18O.A1W(memberRequestApprovalSetting, MemberRequestApprovalSetting.A03);
                                            AbstractC93764aE.A0j(1, fbUserSession3, migColorScheme2, ea7);
                                            C24758Bkx c24758Bkx = new C24758Bkx();
                                            c24758Bkx.A00 = fbUserSession3;
                                            c24758Bkx.A02 = migColorScheme2;
                                            c24758Bkx.A01 = ea7;
                                            c24758Bkx.A05 = zA1W;
                                            c24758Bkx.A08 = zA005;
                                            c24758Bkx.A07 = z5;
                                            c24758Bkx.A06 = z6;
                                            c24758Bkx.A04 = false;
                                            c24758Bkx.A03 = true;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (zA0F2) {
                                                c24832Bm92 = c24758Bkx;
                                                C0CT.A00(j2, 820237276);
                                                c24832Bm9 = c24832Bm92;
                                            }
                                        }
                                    } else if (cwb.A0D == null) {
                                        atomicIntegerA15.getAndIncrement();
                                        C1YE c1ye4 = cwb.A08;
                                        String strA002 = AbstractC165597oP.A00(32);
                                        c1ye4.A02("messaging.communitymessaging.requesttojoin.requesttojoinchatheader.RequestToJoinChatHeaderImplementation");
                                        try {
                                            try {
                                                C4H2 c4h22 = cwb.A03;
                                                if (c4h22 == null || (boolBZU3 = c4h22.BZU(strA002)) == null) {
                                                    int i6 = C1Y5.A00;
                                                    zA003 = (AbstractC26686Chu.A00 != i6 || (bool3 = AbstractC26686Chu.A01) == null) ? AbstractC26686Chu.A00(c1ye4, atomicIntegerA15, i6) : bool3.booleanValue();
                                                } else {
                                                    zA003 = boolBZU3.booleanValue();
                                                }
                                                if (zA003) {
                                                    Integer num4 = cwb.A0B;
                                                    ThreadSummary threadSummary2 = cwb.A07;
                                                    int i7 = CommunityMemberListSource.A0L.value;
                                                    if (num4 == null || num4.intValue() != i7 || threadSummary2 == null) {
                                                        obj5 = obj3;
                                                    } else {
                                                        Context context2 = cwb.A00;
                                                        FbUserSession fbUserSession4 = cwb.A02;
                                                        MigColorScheme migColorScheme3 = cwb.A09;
                                                        ParcelableSecondaryData parcelableSecondaryData3 = cwb.A0A;
                                                        List list3 = cwb.A0F;
                                                        AbstractC93764aE.A0j(1, context2, fbUserSession4, migColorScheme3);
                                                        C24750yX.A0G(list3, 6);
                                                        RequestToJoinChatHeaderImplementation requestToJoinChatHeaderImplementation = new RequestToJoinChatHeaderImplementation();
                                                        requestToJoinChatHeaderImplementation.A00 = context2;
                                                        requestToJoinChatHeaderImplementation.A01 = fbUserSession4;
                                                        requestToJoinChatHeaderImplementation.A06 = migColorScheme3;
                                                        requestToJoinChatHeaderImplementation.A05 = threadSummary2;
                                                        requestToJoinChatHeaderImplementation.A07 = parcelableSecondaryData3;
                                                        requestToJoinChatHeaderImplementation.A08 = list3;
                                                        requestToJoinChatHeaderImplementation.A02 = AbstractC22354AkF.A0O();
                                                        requestToJoinChatHeaderImplementation.A03 = C273518x.A00(83060);
                                                        requestToJoinChatHeaderImplementation.A04 = new DLL(requestToJoinChatHeaderImplementation);
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        cwb.A05 = requestToJoinChatHeaderImplementation;
                                                        obj5 = C1Y5.A02;
                                                    }
                                                    cwb.A0D = obj5;
                                                    C18P.A17(c1ye4);
                                                    if (cwb.A0D == obj3) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye3.A04("messaging.communitymessaging.requesttojoin.requesttojoinchatheader.RequestToJoinChatHeaderImplementation", "getMemberListHeaderComponent");
                                                        RequestToJoinChatHeaderImplementation requestToJoinChatHeaderImplementation2 = cwb.A05;
                                                        FbUserSession fbUserSession5 = requestToJoinChatHeaderImplementation2.A01;
                                                        CY6 cy6 = (CY6) AbstractC29061Hl.A06(fbUserSession5, 83062);
                                                        MigColorScheme migColorScheme4 = requestToJoinChatHeaderImplementation2.A06;
                                                        EBw eBw = requestToJoinChatHeaderImplementation2.A04;
                                                        ThreadSummary threadSummary3 = requestToJoinChatHeaderImplementation2.A05;
                                                        if (threadSummary3 == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        GroupThreadData groupThreadDataAqk = threadSummary3.Aqk();
                                                        boolean zA1W2 = C18O.A1W(groupThreadDataAqk.A03, MessengerJoinRequestApprovalSetting.A03);
                                                        boolean zA1W3 = C18O.A1W(groupThreadDataAqk.A05, C2Mz.A02);
                                                        ThreadKey threadKey2 = threadSummary3.A0g;
                                                        if (threadKey2 != null && cy6.A00(threadKey2.A0w())) {
                                                            ParcelableSecondaryData parcelableSecondaryData4 = requestToJoinChatHeaderImplementation2.A07;
                                                            RequestToJoinVersion requestToJoinVersion = (parcelableSecondaryData4 == null || (requestToJoinChatInfo2 = (RequestToJoinChatInfo) ParcelableSecondaryData.A01(parcelableSecondaryData4, RequestToJoinChatInfo.class, null)) == null) ? null : requestToJoinChatInfo2.A00;
                                                            if (requestToJoinVersion != RequestToJoinVersion.A03) {
                                                                z2 = requestToJoinVersion != RequestToJoinVersion.A02;
                                                                if (!cy6.A01(threadSummary3)) {
                                                                }
                                                            }
                                                        } else if (!cy6.A01(threadSummary3)) {
                                                            boolean z7 = requestToJoinChatHeaderImplementation2.A08.isEmpty() ? false : true;
                                                            boolean z8 = !(threadKey2 != null ? cy6.A00(threadKey2.A0w()) : false);
                                                            requestToJoinChatHeaderImplementation2.A08.size();
                                                            ParcelableSecondaryData parcelableSecondaryData5 = requestToJoinChatHeaderImplementation2.A07;
                                                            if (((parcelableSecondaryData5 == null || (requestToJoinChatInfo = (RequestToJoinChatInfo) ParcelableSecondaryData.A01(parcelableSecondaryData5, RequestToJoinChatInfo.class, null)) == null) ? null : requestToJoinChatInfo.A00) == RequestToJoinVersion.A04) {
                                                                try {
                                                                    if (((C27618Cyj) C272118f.A01(83061)).A01(fbUserSession5, threadSummary3.A06)) {
                                                                        boolean z9 = cy6.A01(threadSummary3);
                                                                        AbstractC93764aE.A0j(1, fbUserSession5, migColorScheme4, eBw);
                                                                        C24832Bm9 c24832Bm94 = new C24832Bm9();
                                                                        c24832Bm94.A00 = fbUserSession5;
                                                                        c24832Bm94.A02 = migColorScheme4;
                                                                        c24832Bm94.A01 = eBw;
                                                                        c24832Bm94.A07 = zA1W2;
                                                                        c24832Bm94.A03 = zA1W3;
                                                                        c24832Bm94.A0B = z2;
                                                                        c24832Bm94.A04 = true;
                                                                        c24832Bm94.A08 = false;
                                                                        c24832Bm94.A0A = z7;
                                                                        c24832Bm94.A0C = z8;
                                                                        c24832Bm94.A09 = z9;
                                                                        c24832Bm94.A06 = false;
                                                                        c24832Bm94.A05 = false;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        j2 = c1ye3.A00;
                                                                        c24832Bm92 = c24832Bm94;
                                                                        c24832Bm9 = c24832Bm94;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                            c24832Bm9 = c24832Bm92;
                                                                        }
                                                                    } else {
                                                                        AbstractC93764aE.A0j(1, fbUserSession5, migColorScheme4, eBw);
                                                                        C24832Bm9 c24832Bm942 = new C24832Bm9();
                                                                        c24832Bm942.A00 = fbUserSession5;
                                                                        c24832Bm942.A02 = migColorScheme4;
                                                                        c24832Bm942.A01 = eBw;
                                                                        c24832Bm942.A07 = zA1W2;
                                                                        c24832Bm942.A03 = zA1W3;
                                                                        c24832Bm942.A0B = z2;
                                                                        c24832Bm942.A04 = true;
                                                                        c24832Bm942.A08 = false;
                                                                        c24832Bm942.A0A = z7;
                                                                        c24832Bm942.A0C = z8;
                                                                        c24832Bm942.A09 = z9;
                                                                        c24832Bm942.A06 = false;
                                                                        c24832Bm942.A05 = false;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        j2 = c1ye3.A00;
                                                                        c24832Bm92 = c24832Bm942;
                                                                        c24832Bm9 = c24832Bm942;
                                                                        if (Systrace.A0F(j2)) {
                                                                        }
                                                                    }
                                                                } catch (Throwable th) {
                                                                    throw th;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (cwb.A0E == null) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            C1YE c1ye5 = cwb.A08;
                                                            String strA003 = AbstractC165597oP.A00(32);
                                                            c1ye5.A02("messaging.communitymessaging.requesttojoin.requesttojoincommunityheader.RequestToJoinCommunityHeaderImplementation");
                                                            try {
                                                                try {
                                                                    C4H2 c4h23 = cwb.A03;
                                                                    if (c4h23 == null || (boolBZU2 = c4h23.BZU(strA003)) == null) {
                                                                        int i8 = C1Y5.A00;
                                                                        zA002 = (AbstractC26686Chu.A00 != i8 || (bool2 = AbstractC26686Chu.A01) == null) ? AbstractC26686Chu.A00(c1ye5, atomicIntegerA15, i8) : bool2.booleanValue();
                                                                    } else {
                                                                        zA002 = boolBZU2.booleanValue();
                                                                    }
                                                                    if (zA002) {
                                                                        Context context3 = cwb.A00;
                                                                        FbUserSession fbUserSession6 = cwb.A02;
                                                                        Integer num5 = cwb.A0B;
                                                                        ParcelableSecondaryData parcelableSecondaryData6 = cwb.A0A;
                                                                        if (parcelableSecondaryData6 == null || ParcelableSecondaryData.A01(parcelableSecondaryData6, Community.class, null) == null || (communityExtraData2 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData6, CommunityExtraData.class, null)) == null) {
                                                                            obj4 = obj3;
                                                                            cwb.A0E = obj4;
                                                                            C18P.A17(c1ye5);
                                                                        } else if (C1289065j.A01(Long.valueOf(communityExtraData2.A00), Long.parseLong(communityExtraData2.A07))) {
                                                                            int i9 = CommunityMemberListSource.A0K.value;
                                                                            if (num5 != null && num5.intValue() == i9) {
                                                                                MigColorScheme migColorScheme5 = cwb.A09;
                                                                                List list4 = cwb.A0F;
                                                                                C0X0 c0x02 = cwb.A01;
                                                                                AbstractC93764aE.A0j(1, context3, fbUserSession6, migColorScheme5);
                                                                                C24750yX.A0G(list4, 5);
                                                                                RequestToJoinCommunityHeaderImplementation requestToJoinCommunityHeaderImplementation = new RequestToJoinCommunityHeaderImplementation();
                                                                                requestToJoinCommunityHeaderImplementation.A00 = context3;
                                                                                requestToJoinCommunityHeaderImplementation.A03 = fbUserSession6;
                                                                                requestToJoinCommunityHeaderImplementation.A09 = migColorScheme5;
                                                                                requestToJoinCommunityHeaderImplementation.A0A = parcelableSecondaryData6;
                                                                                requestToJoinCommunityHeaderImplementation.A0B = list4;
                                                                                requestToJoinCommunityHeaderImplementation.A02 = c0x02;
                                                                                requestToJoinCommunityHeaderImplementation.A04 = AbstractC22354AkF.A0O();
                                                                                requestToJoinCommunityHeaderImplementation.A05 = C273318u.A00(83078);
                                                                                CommunityExtraData communityExtraData3 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData6, CommunityExtraData.class, null);
                                                                                if (communityExtraData3 == null) {
                                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                                }
                                                                                requestToJoinCommunityHeaderImplementation.A08 = communityExtraData3;
                                                                                requestToJoinCommunityHeaderImplementation.A06 = C273518x.A00(83060);
                                                                                if (c0x02 == null || (listA112 = AbstractC22353AkE.A11(c0x02)) == null || (fragment2 = (Fragment) AbstractC12100Xa.A0X(listA112)) == null) {
                                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                                }
                                                                                requestToJoinCommunityHeaderImplementation.A01 = fragment2;
                                                                                requestToJoinCommunityHeaderImplementation.A07 = new DLM(requestToJoinCommunityHeaderImplementation);
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                cwb.A06 = requestToJoinCommunityHeaderImplementation;
                                                                                obj4 = C1Y5.A02;
                                                                            }
                                                                            cwb.A0E = obj4;
                                                                            C18P.A17(c1ye5);
                                                                        }
                                                                    }
                                                                } catch (Exception e) {
                                                                    cwb.A0E = obj3;
                                                                    throw e;
                                                                }
                                                            } finally {
                                                                th = th;
                                                                j = c1ye5.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                }
                                                                i = -1763805368;
                                                                C0CT.A00(j, i);
                                                                throw th;
                                                            }
                                                        }
                                                        if (cwb.A0E != obj3) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye3.A04("messaging.communitymessaging.requesttojoin.requesttojoincommunityheader.RequestToJoinCommunityHeaderImplementation", "getMemberListHeaderComponent");
                                                            RequestToJoinCommunityHeaderImplementation requestToJoinCommunityHeaderImplementation2 = cwb.A06;
                                                            FbUserSession fbUserSession7 = requestToJoinCommunityHeaderImplementation2.A03;
                                                            C52712Wn c52712Wn = (C52712Wn) AbstractC29061Hl.A06(fbUserSession7, 67855);
                                                            ParcelableSecondaryData parcelableSecondaryData7 = requestToJoinCommunityHeaderImplementation2.A0A;
                                                            CommunityExtraData communityExtraDataA0a2 = parcelableSecondaryData7 != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData7) : null;
                                                            if (communityExtraDataA0a2 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            CY6 cy62 = (CY6) AbstractC29061Hl.A06(fbUserSession7, 83062);
                                                            MigColorScheme migColorScheme6 = requestToJoinCommunityHeaderImplementation2.A09;
                                                            EBw eBw2 = requestToJoinCommunityHeaderImplementation2.A07;
                                                            if (parcelableSecondaryData7 == null || (community = (Community) ParcelableSecondaryData.A01(parcelableSecondaryData7, Community.class, null)) == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            boolean zA1W4 = C18O.A1W(community.A03(), MemberRequestApprovalSetting.A03);
                                                            Community community3 = (Community) ParcelableSecondaryData.A01(parcelableSecondaryData7, Community.class, null);
                                                            if (community3 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            boolean z10 = community3.A0L == CommunityMessagingFbGroupType.A02;
                                                            long j5 = communityExtraDataA0a2.A00;
                                                            boolean zA006 = cy62.A00(j5);
                                                            boolean zA007 = c52712Wn.A00(9, j5);
                                                            boolean z11 = !zA1S;
                                                            requestToJoinCommunityHeaderImplementation2.A0B.size();
                                                            AbstractC93764aE.A0j(1, fbUserSession7, migColorScheme6, eBw2);
                                                            C24832Bm9 c24832Bm95 = new C24832Bm9();
                                                            c24832Bm95.A00 = fbUserSession7;
                                                            c24832Bm95.A02 = migColorScheme6;
                                                            c24832Bm95.A01 = eBw2;
                                                            c24832Bm95.A07 = zA1W4;
                                                            c24832Bm95.A03 = z10;
                                                            c24832Bm95.A0B = zA006;
                                                            c24832Bm95.A04 = zA007;
                                                            c24832Bm95.A08 = z11;
                                                            c24832Bm95.A0A = z11;
                                                            c24832Bm95.A0C = false;
                                                            c24832Bm95.A09 = false;
                                                            c24832Bm95.A06 = true;
                                                            c24832Bm95.A05 = true;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            j2 = c1ye3.A00;
                                                            c24832Bm9 = c24832Bm95;
                                                            if (Systrace.A0F(j2)) {
                                                                c24832Bm92 = c24832Bm95;
                                                                C0CT.A00(j2, 820237276);
                                                                c24832Bm9 = c24832Bm92;
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j = c1ye4.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        } catch (Exception e2) {
                                            cwb.A0D = obj3;
                                            throw e2;
                                        }
                                    } else if (cwb.A0D == obj3) {
                                    }
                                    c2h4A0V.A00(c24832Bm93);
                                    if (this.A0O) {
                                        C45J c45j = this.A0B;
                                        C480129k c480129kA05 = C29h.A05(c2h4A0V.A00);
                                        c480129kA05.A2P(fbUserSession);
                                        AbstractC22353AkE.A1G(c480129kA05, migColorScheme);
                                        c480129kA05.A2A("omnipicker_search_bar");
                                        c480129kA05.A2Q(c45j);
                                        c480129kA05.A01.A05 = null;
                                        AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
                                        c480129kA05.A0L();
                                        c2h4A0V.A00(c480129kA05.A2N());
                                    }
                                    if (interfaceC30040E6d == null) {
                                        C22957AuU c22957AuUA05 = C22945AuI.A05(c2h4A0V.A00);
                                        AbstractC22353AkE.A1G(c22957AuUA05, migColorScheme);
                                        c22957AuUA05.A0W(1.0f);
                                        EnumC28011By enumC28011By = this.A09;
                                        if (enumC28011By == EnumC28011By.A0F || this.A0P || this.A0S) {
                                            Context contextA00 = AbstractC480329m.A00(c2h4A0V);
                                            C134936Up c134936Up = this.A0C;
                                            boolean z12 = this.A0Q;
                                            E9W e9w = this.A06;
                                            C6Xc c6Xc = this.A04;
                                            HashMap mapA0w = this.A0G;
                                            if (mapA0w == null) {
                                                mapA0w = AnonymousClass001.A0w();
                                            }
                                            immutableListA08 = db5.A08(contextA00, c0x0, fbUserSession, c6Xc, e9w, this.A08, enumC28011By, threadSummary, c134936Up, parcelableSecondaryData, num, Integer.valueOf(this.A00), mapA0w, list2, z12, this.A0P, this.A0S, false);
                                        } else {
                                            Context contextA002 = AbstractC480329m.A00(c2h4A0V);
                                            List<C28565Dct> list5 = this.A0L;
                                            List list6 = this.A0J;
                                            List list7 = this.A0I;
                                            List<C23950BSn> list8 = this.A0H;
                                            C134936Up c134936Up2 = this.A0C;
                                            int i10 = this.A00;
                                            InterfaceC30070E7h interfaceC30070E7h = this.A05;
                                            E9W e9w2 = this.A06;
                                            C18Q.A0J(0, fbUserSession, list2, list5, list6);
                                            AbstractC165617oR.A1V(list7, 5, interfaceC30070E7h);
                                            C24750yX.A0G(e9w2, 13);
                                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                            if (!list6.isEmpty()) {
                                                boolean zA1N = AnonymousClass001.A1N(i10);
                                                Resources resources = contextA002.getResources();
                                                int i11 = R.plurals._name_removed__res_0x7f12003f;
                                                if (zA1N) {
                                                    i11 = R.plurals._name_removed__res_0x7f120040;
                                                }
                                                DB5.A06(db5, builderA0x, AbstractC29281Ij.A06(" ", AbstractC22362AkN.A0y(resources, list6, i11)));
                                                if ((AbstractC93754aD.A1Y(((C27746D2h) C273418w.A0D(db5.A02)).A00) || !C18N.A1X(C1CO.A08(), 36324011596076135L)) && !C18N.A1X(AbstractC165617oR.A0Q(db5.A02), 72341972412670016L)) {
                                                    Iterator it = list6.iterator();
                                                    while (it.hasNext()) {
                                                        builderA0x.add((Object) DB5.A01(contextA002, null, fbUserSession, e9w2, db5, EnumC25897CIv.A03, enumC28011By, null, (C28565Dct) it.next(), c134936Up2, AnonymousClass001.A0w(), false));
                                                    }
                                                } else if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
                                                    z4 = false;
                                                    DB5.A03(contextA002, c0x0, fbUserSession, e9w2, db5, EnumC25897CIv.A03, enumC28011By, threadSummary, c134936Up2, builderA0x, Integer.valueOf(i10), list6, false, z4, C18N.A1X(AbstractC165617oR.A0Q(db5.A02), 72341972412670016L));
                                                } else {
                                                    z4 = true;
                                                    if (!threadKey.A1N()) {
                                                    }
                                                    DB5.A03(contextA002, c0x0, fbUserSession, e9w2, db5, EnumC25897CIv.A03, enumC28011By, threadSummary, c134936Up2, builderA0x, Integer.valueOf(i10), list6, false, z4, C18N.A1X(AbstractC165617oR.A0Q(db5.A02), 72341972412670016L));
                                                }
                                            }
                                            if (!list5.isEmpty()) {
                                                DB5.A06(db5, builderA0x, AbstractC29281Ij.A06(" ", AbstractC22362AkN.A0y(contextA002.getResources(), list5, R.plurals._name_removed__res_0x7f120043)));
                                                for (C28565Dct c28565Dct : list5) {
                                                    User user = c28565Dct.A03;
                                                    C24750yX.A0B(user);
                                                    if (DB5.A07(user)) {
                                                        z3 = true;
                                                        if (!C18N.A1X(AbstractC165617oR.A0Q(db5.A02), 72341972412670016L)) {
                                                            z3 = false;
                                                        }
                                                    }
                                                    builderA0x.add((Object) DB5.A00(contextA002, c0x0, fbUserSession, null, e9w2, db5, EnumC25897CIv.A03, null, enumC28011By, null, c28565Dct, c134936Up2, null, null, AnonymousClass001.A0w(), false, false, true, z3));
                                                }
                                            }
                                            if (!list7.isEmpty()) {
                                                DB5.A06(db5, builderA0x, AbstractC22362AkN.A0y(contextA002.getResources(), list7, R.plurals._name_removed__res_0x7f120041));
                                                Iterator it2 = list7.iterator();
                                                while (it2.hasNext()) {
                                                    builderA0x.add((Object) DB5.A01(contextA002, c0x0, fbUserSession, e9w2, db5, EnumC25897CIv.A03, enumC28011By, null, (C28565Dct) it2.next(), c134936Up2, AnonymousClass001.A0w(), false));
                                                }
                                            }
                                            if (list8 != null && !list8.isEmpty()) {
                                                DB5.A06(db5, builderA0x, AbstractC22362AkN.A0y(contextA002.getResources(), list8, R.plurals._name_removed__res_0x7f120042));
                                                for (C23950BSn c23950BSn : list8) {
                                                    C36571hz c36571hz = (C36571hz) AbstractC93754aD.A0m(db5.A01, fbUserSession, 16670);
                                                    String str2 = c23950BSn.A02;
                                                    String str3 = c23950BSn.A01;
                                                    C1083956z c1083956zA00 = AbstractC1083856y.A00(str3);
                                                    if (c1083956zA00 == null) {
                                                        c1083956zA00 = new C1083956z(AbstractC93744aC.A0k(C18N.A0F(db5.A00), 2132026132), null);
                                                    }
                                                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                                                    long j6 = c23950BSn.A00;
                                                    c1083656wA0c.A00 = j6;
                                                    c1083656wA0c.A05(AbstractC165627oS.A0o(db5.A04));
                                                    String str4 = c23950BSn.A03;
                                                    c1083656wA0c.A07(str4);
                                                    if (str2 == null) {
                                                        uriA04 = null;
                                                    } else {
                                                        try {
                                                            uriA04 = C0C4.A04(str2);
                                                        } catch (SecurityException | UnsupportedOperationException unused) {
                                                            uriA04 = null;
                                                        }
                                                    }
                                                    c1083656wA0c.A08 = c36571hz.A0F(uriA04, ImmutableList.m411of((Object) AbstractC93744aC.A0P(j6)));
                                                    c1083656wA0c.A03(c1083956zA00);
                                                    c1083656wA0c.A0A = AbstractC10760Rg.A0b(str3, str4, ' ');
                                                    AbstractC22358AkJ.A1N(c1083656wA0c, builderA0x);
                                                }
                                            }
                                            immutableListA08 = C1C4.A01(builderA0x);
                                        }
                                        c22957AuUA05.A2O(immutableListA08);
                                        c22957AuUA05.A01.A00 = this.A02;
                                        c22957AuUA05.A0D();
                                        c1gb = c22957AuUA05.A01;
                                    } else if (z) {
                                        CW2 cw2 = c26719CiS.A00;
                                        atomicIntegerA15.getAndIncrement();
                                        C1YE c1ye6 = cw2.A06;
                                        c1ye6.A05("messaging.groups.memberlistemptystateconfig.MemberListEmptyStateConfigInterfaceSpec", "getEmptyStateComponent");
                                        try {
                                            if (cw2.A0A == null) {
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye7 = cw2.A06;
                                                String strA004 = AbstractC165597oP.A00(168);
                                                c1ye7.A02("messaging.groups.core.defaultmemberlistemptystate.DefaultMemberListEmptyStateImplementation");
                                                try {
                                                    try {
                                                        C4H2 c4h24 = cw2.A01;
                                                        if (c4h24 == null || (boolBZU5 = c4h24.BZU(strA004)) == null) {
                                                            int i12 = C1Y5.A00;
                                                            Boolean boolA00 = C5S6.A00(i12);
                                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5S6.A01(c1ye7, atomicIntegerA15, i12);
                                                        } else {
                                                            zBooleanValue = boolBZU5.booleanValue();
                                                        }
                                                        if (zBooleanValue) {
                                                            InterfaceC30040E6d interfaceC30040E6d2 = cw2.A04;
                                                            C24750yX.A0G(interfaceC30040E6d2, 0);
                                                            if (interfaceC30040E6d2 instanceof C23965BVe) {
                                                                C41681s6 c41681s63 = cw2.A02;
                                                                MigColorScheme migColorScheme7 = cw2.A07;
                                                                FbUserSession fbUserSession8 = cw2.A00;
                                                                AbstractC165637oT.A11(1, c41681s63, migColorScheme7, fbUserSession8);
                                                                DefaultMemberListEmptyStateImplementation defaultMemberListEmptyStateImplementation = new DefaultMemberListEmptyStateImplementation();
                                                                defaultMemberListEmptyStateImplementation.A01 = c41681s63;
                                                                defaultMemberListEmptyStateImplementation.A03 = migColorScheme7;
                                                                defaultMemberListEmptyStateImplementation.A02 = interfaceC30040E6d2;
                                                                defaultMemberListEmptyStateImplementation.A00 = fbUserSession8;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                cw2.A05 = defaultMemberListEmptyStateImplementation;
                                                                obj7 = C1Y5.A02;
                                                            } else {
                                                                obj7 = obj3;
                                                            }
                                                            cw2.A0A = obj7;
                                                            C18P.A17(c1ye7);
                                                            try {
                                                                try {
                                                                    if (cw2.A0A == obj3) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye6.A04("messaging.groups.core.defaultmemberlistemptystate.DefaultMemberListEmptyStateImplementation", "getEmptyStateComponent");
                                                                        DefaultMemberListEmptyStateImplementation defaultMemberListEmptyStateImplementation2 = cw2.A05;
                                                                        InterfaceC30040E6d interfaceC30040E6d3 = defaultMemberListEmptyStateImplementation2.A02;
                                                                        C24750yX.A0K(interfaceC30040E6d3, "null cannot be cast to non-null type com.facebook.messaging.groups.members.model.Default");
                                                                        C23965BVe c23965BVe = (C23965BVe) interfaceC30040E6d3;
                                                                        C41681s6 c41681s64 = defaultMemberListEmptyStateImplementation2.A01;
                                                                        C26u c26uA01 = C26D.A01(c41681s64, null, 0);
                                                                        InterfaceC30040E6d interfaceC30040E6d4 = defaultMemberListEmptyStateImplementation2.A02;
                                                                        C24750yX.A0K(interfaceC30040E6d4, "null cannot be cast to non-null type com.facebook.messaging.groups.members.model.Default");
                                                                        EmptyStateDecorImage emptyStateDecorImage = ((C23965BVe) interfaceC30040E6d4).A02;
                                                                        if (emptyStateDecorImage == null) {
                                                                            c26t = null;
                                                                        } else {
                                                                            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
                                                                            AbstractC22353AkE.A1O(c33291beA0Z, emptyStateDecorImage.A03);
                                                                            C33331bj c33331bjA0S = AbstractC22359AkK.A0S(c33291beA0Z, emptyStateDecorImage.A02);
                                                                            C33291be c33291beA0Z2 = AbstractC22352AkD.A0Z();
                                                                            AbstractC22353AkE.A1O(c33291beA0Z2, emptyStateDecorImage.A01);
                                                                            C33331bj c33331bjA0S2 = AbstractC22359AkK.A0S(c33291beA0Z2, emptyStateDecorImage.A00);
                                                                            C26u c26uA012 = C26D.A01(defaultMemberListEmptyStateImplementation2.A01, null, 0);
                                                                            MigColorScheme migColorScheme8 = defaultMemberListEmptyStateImplementation2.A03;
                                                                            c26uA012.A2P(new C24935Bno(AbstractC165637oT.A0J(AbstractC22361AkM.A0J(null, 180.0d, 0), 120.0d, 0), 0.0f, AbstractC22359AkK.A02(c33331bjA0S2, migColorScheme8), AbstractC22359AkK.A02(c33331bjA0S, migColorScheme8)));
                                                                            AbstractC165617oR.A1B(c26uA012, EnumC45451zD.A03);
                                                                            c26t = c26uA012.A00;
                                                                        }
                                                                        c26uA01.A2P(c26t);
                                                                        String strA0P = c41681s64.A0P(c23965BVe.A01);
                                                                        C29T c29t = C29T.A08;
                                                                        C29V c29v = C29V.A09;
                                                                        MigColorScheme migColorScheme9 = defaultMemberListEmptyStateImplementation2.A03;
                                                                        C29X c29xA0L = AbstractC22363AkO.A0L(null, EnumC45451zD.A05, 0);
                                                                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                                                                        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                                                                        c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0L, null, enumC49722Gy, c29v, null, c29t, migColorScheme9, null, strA0P, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                                                                        c26uA01.A2P(new C2H1(Layout.Alignment.ALIGN_CENTER, truncateAt, interfaceC90634Ku, null, AbstractC22361AkM.A0J(null, 262.0d, 0), null, enumC49722Gy, C29V.A0B, null, C29T.A03, migColorScheme9, null, c41681s64.A0Q(c23965BVe.A00, null), null, null, 1.2f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                                                                        Integer num6 = c23965BVe.A03;
                                                                        if (num6 != null) {
                                                                            C24067BZo c24067BZoA05 = C25457Bwv.A05(defaultMemberListEmptyStateImplementation2.A01);
                                                                            c24067BZoA05.A2P(num6.intValue());
                                                                            c24067BZoA05.A2R(defaultMemberListEmptyStateImplementation2.A03);
                                                                            AbstractC93744aC.A1E(c24067BZoA05, EnumC45451zD.A03);
                                                                            c25457BwvA06 = C24067BZo.A06(DFH.A01(c23965BVe, 21), c24067BZoA05);
                                                                        } else {
                                                                            c25457BwvA06 = null;
                                                                        }
                                                                        c26uA01.A2P(c25457BwvA06);
                                                                        c26uA01.A2U();
                                                                        c26uA01.A2V();
                                                                        c26uA01.A0Y(1.0f);
                                                                        c1gb = c26uA01.A00;
                                                                        j4 = c1ye6.A00;
                                                                        if (Systrace.A0F(j4)) {
                                                                            C0CT.A00(j4, 820237276);
                                                                        }
                                                                    } else {
                                                                        if (cw2.A09 == null) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            C1YE c1ye8 = cw2.A06;
                                                                            String strA005 = AbstractC165597oP.A00(17);
                                                                            c1ye8.A02("messaging.communitymessaging.memberrequest.adminviewmemberlistemptystate.AdminViewMemberListEmptyStateImplementation");
                                                                            try {
                                                                                try {
                                                                                    C4H2 c4h25 = cw2.A01;
                                                                                    if (c4h25 == null || (boolBZU4 = c4h25.BZU(strA005)) == null) {
                                                                                        int i13 = C1Y5.A00;
                                                                                        zA004 = (AbstractC26684Chs.A00 != i13 || (bool4 = AbstractC26684Chs.A01) == null) ? AbstractC26684Chs.A00(c1ye8, atomicIntegerA15, i13) : bool4.booleanValue();
                                                                                    } else {
                                                                                        zA004 = boolBZU4.booleanValue();
                                                                                    }
                                                                                    if (zA004) {
                                                                                        InterfaceC30040E6d interfaceC30040E6d5 = cw2.A04;
                                                                                        ParcelableSecondaryData parcelableSecondaryData8 = cw2.A08;
                                                                                        C24750yX.A0G(interfaceC30040E6d5, 0);
                                                                                        if (parcelableSecondaryData8 == null || (communityExtraDataA0a = AbstractC22358AkJ.A0a(parcelableSecondaryData8)) == null || (community2 = (Community) ParcelableSecondaryData.A01(parcelableSecondaryData8, Community.class, null)) == null || (communityMessagingFbGroupType = community2.A0L) == null) {
                                                                                            obj6 = obj3;
                                                                                            cw2.A09 = obj6;
                                                                                            C18P.A17(c1ye8);
                                                                                        } else if (C1289065j.A01(Long.valueOf(communityExtraDataA0a.A00), Long.parseLong(communityExtraDataA0a.A07))) {
                                                                                            boolean z13 = communityMessagingFbGroupType == CommunityMessagingFbGroupType.A03;
                                                                                            if ((interfaceC30040E6d5 instanceof C23964BVd) && !z13) {
                                                                                                FbUserSession fbUserSession9 = cw2.A00;
                                                                                                C41681s6 c41681s65 = cw2.A02;
                                                                                                MigColorScheme migColorScheme10 = cw2.A07;
                                                                                                AbstractC93764aE.A0j(1, fbUserSession9, c41681s65, migColorScheme10);
                                                                                                AdminViewMemberListEmptyStateImplementation adminViewMemberListEmptyStateImplementation = new AdminViewMemberListEmptyStateImplementation();
                                                                                                adminViewMemberListEmptyStateImplementation.A00 = fbUserSession9;
                                                                                                adminViewMemberListEmptyStateImplementation.A01 = c41681s65;
                                                                                                adminViewMemberListEmptyStateImplementation.A03 = migColorScheme10;
                                                                                                adminViewMemberListEmptyStateImplementation.A02 = interfaceC30040E6d5;
                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                cw2.A03 = adminViewMemberListEmptyStateImplementation;
                                                                                                obj6 = C1Y5.A02;
                                                                                            }
                                                                                            cw2.A09 = obj6;
                                                                                            C18P.A17(c1ye8);
                                                                                        }
                                                                                    }
                                                                                } catch (Exception e3) {
                                                                                    cw2.A09 = obj3;
                                                                                    throw e3;
                                                                                }
                                                                            } finally {
                                                                                th = th;
                                                                                j3 = c1ye8.A00;
                                                                                if (!Systrace.A0F(j3)) {
                                                                                }
                                                                                i2 = -1763805368;
                                                                                C0CT.A00(j3, i2);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (cw2.A09 != obj3) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye6.A04("messaging.communitymessaging.memberrequest.adminviewmemberlistemptystate.AdminViewMemberListEmptyStateImplementation", "getEmptyStateComponent");
                                                                            AdminViewMemberListEmptyStateImplementation adminViewMemberListEmptyStateImplementation2 = cw2.A03;
                                                                            InterfaceC30040E6d interfaceC30040E6d6 = adminViewMemberListEmptyStateImplementation2.A02;
                                                                            C24750yX.A0K(interfaceC30040E6d6, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.memberrequest.model.AdminViewMemberRequests");
                                                                            C23964BVd c23964BVd = (C23964BVd) interfaceC30040E6d6;
                                                                            C41681s6 c41681s66 = adminViewMemberListEmptyStateImplementation2.A01;
                                                                            C26u c26uA013 = C26D.A01(c41681s66, null, 0);
                                                                            C2HE c2heA05 = C2H9.A05(c41681s66, 0);
                                                                            AbstractC165607oQ.A1P(c41681s66, c2heA05, c23964BVd.A01);
                                                                            MigColorScheme migColorScheme11 = adminViewMemberListEmptyStateImplementation2.A03;
                                                                            c2heA05.A2p(migColorScheme11);
                                                                            c2heA05.A2V();
                                                                            c2heA05.A2c();
                                                                            EnumC45451zD enumC45451zD = EnumC45451zD.A06;
                                                                            AbstractC165617oR.A1D(c2heA05, enumC45451zD);
                                                                            AbstractC165617oR.A1B(c2heA05, enumC45451zD);
                                                                            AbstractC165607oQ.A1L(c26uA013, c2heA05);
                                                                            C2HE c2heA052 = C2H9.A05(c41681s66, 0);
                                                                            AbstractC165607oQ.A1P(c41681s66, c2heA052, c23964BVd.A00);
                                                                            c2heA052.A2p(migColorScheme11);
                                                                            c2heA052.A2V();
                                                                            c2heA052.A2W();
                                                                            c2heA052.A01.A06 = 1.2f;
                                                                            AbstractC165607oQ.A1L(c26uA013, c2heA052);
                                                                            c26uA013.A2R(C28u.FLEX_START);
                                                                            c26uA013.A2S(EnumC49622Gn.FLEX_START);
                                                                            C18O.A13(c26uA013, EnumC45451zD.A03, AnonymousClass277.START);
                                                                            c26uA013.A0Y(1.0f);
                                                                            c1gb = c26uA013.A00;
                                                                            if (zA0F) {
                                                                                C0CT.A00(j4, 820237276);
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (Exception e4) {
                                                                    throw e4;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                j3 = c1ye6.A00;
                                                                if (!Systrace.A0F(j3)) {
                                                                    throw th;
                                                                }
                                                                i2 = 820237276;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        j3 = c1ye7.A00;
                                                        if (!Systrace.A0F(j3)) {
                                                            throw th;
                                                        }
                                                        i2 = -1763805368;
                                                        C0CT.A00(j3, i2);
                                                        throw th;
                                                    }
                                                } catch (Exception e5) {
                                                    cw2.A0A = obj3;
                                                    throw e5;
                                                }
                                            } else if (cw2.A0A == obj3) {
                                            }
                                            C0CT.A00(j3, i2);
                                            throw th;
                                        } finally {
                                            c1ye6.A00();
                                        }
                                    }
                                    return AbstractC165607oQ.A0Y(c1gb, c41681s62, c2h4A0V, c29xA00);
                                } catch (Exception e6) {
                                    throw e6;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j = c1ye3.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } else {
                            MemberRequestHeaderImplementation.A0A = communityExtraData;
                            Community community4 = (Community) ParcelableSecondaryData.A01(parcelableSecondaryData2, Community.class, null);
                            if (community4 != null && (memberRequestApprovalSettingA03 = community4.A03()) != null) {
                                MemberRequestHeaderImplementation.A0B = memberRequestApprovalSettingA03;
                                CommunityExtraData communityExtraData4 = MemberRequestHeaderImplementation.A0A;
                                if (communityExtraData4 != null) {
                                    boolean zA01 = C1289065j.A01(Long.valueOf(communityExtraData4.A00), Long.parseLong(communityExtraData4.A07));
                                    if (num3 != null) {
                                        if (num3.intValue() == CommunityMemberListSource.A0K.value) {
                                            C52712Wn c52712Wn2 = (C52712Wn) c29931LmA0L.get();
                                            CommunityExtraData communityExtraData5 = MemberRequestHeaderImplementation.A0A;
                                            if (communityExtraData5 != null) {
                                                if (c52712Wn2.A00(49, communityExtraData5.A00) && !zA01) {
                                                    MigColorScheme migColorScheme12 = cwb.A09;
                                                    C0X0 c0x03 = cwb.A01;
                                                    C18O.A1L(context, 1, migColorScheme12);
                                                    MemberRequestHeaderImplementation memberRequestHeaderImplementation2 = new MemberRequestHeaderImplementation();
                                                    memberRequestHeaderImplementation2.A00 = context;
                                                    memberRequestHeaderImplementation2.A03 = fbUserSession2;
                                                    memberRequestHeaderImplementation2.A08 = migColorScheme12;
                                                    memberRequestHeaderImplementation2.A09 = parcelableSecondaryData2;
                                                    memberRequestHeaderImplementation2.A02 = c0x03;
                                                    memberRequestHeaderImplementation2.A04 = C273318u.A00(83078);
                                                    memberRequestHeaderImplementation2.A05 = C273518x.A00(83060);
                                                    CommunityExtraData communityExtraData6 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData2, CommunityExtraData.class, null);
                                                    if (communityExtraData6 == null) {
                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                    }
                                                    memberRequestHeaderImplementation2.A07 = communityExtraData6;
                                                    if (c0x03 == null || (listA11 = AbstractC22353AkE.A11(c0x03)) == null || (fragment = (Fragment) AbstractC12100Xa.A0X(listA11)) == null) {
                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                    }
                                                    memberRequestHeaderImplementation2.A01 = fragment;
                                                    memberRequestHeaderImplementation2.A06 = new DLK(memberRequestHeaderImplementation2);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    cwb.A04 = memberRequestHeaderImplementation2;
                                                    obj = C1Y5.A02;
                                                }
                                                cwb.A0C = obj;
                                                C18P.A17(c1ye);
                                                obj2 = cwb.A0C;
                                                obj3 = C1Y5.A03;
                                                if (obj2 != obj3) {
                                                }
                                                c2h4A0V.A00(c24832Bm93);
                                                if (this.A0O) {
                                                }
                                                if (interfaceC30040E6d == null) {
                                                }
                                                return AbstractC165607oQ.A0Y(c1gb, c41681s62, c2h4A0V, c29xA00);
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O("communityExtraData");
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                } catch (Exception e7) {
                    cwb.A0C = C1Y5.A03;
                    throw e7;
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
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye3.A00();
        }
    }
}
