package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.mccoreevents.plugins.threadviewinitparamsmetadataprovider.MessengerCommunityCoreEventsThreadInitParamsMetadataProviderImpl;
import com.facebook.messaging.communitymessaging.plugins.threadview.initparams.MessengerCommunityThreadInitParamsMetadataProviderImpl;
import com.facebook.messaging.publicchats.plugins.threadpreview.metadata.ThreadPreviewMetadataImplementation;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.87l */
/* loaded from: classes5.dex */
public abstract class AbstractC1733587l {
    /* JADX WARN: Removed duplicated region for block: B:138:0x0065 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x008c A[Catch: all -> 0x0241, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0092 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00b9 A[Catch: all -> 0x0241, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00bf A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00e6 A[Catch: all -> 0x0241, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00ec A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0113 A[Catch: all -> 0x0241, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0119 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x013a A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0163 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x018a A[Catch: all -> 0x0241, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0190 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x01c6 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01e7 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0214 A[Catch: all -> 0x0241, LOOP:0: B:225:0x020a->B:227:0x0214, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:127:0x0029, B:129:0x0038, B:133:0x0051, B:135:0x0059, B:220:0x01f8, B:221:0x01fb, B:136:0x005f, B:138:0x0065, B:142:0x007e, B:144:0x0086, B:145:0x008c, B:147:0x0092, B:151:0x00ab, B:153:0x00b3, B:154:0x00b9, B:156:0x00bf, B:160:0x00d8, B:162:0x00e0, B:163:0x00e6, B:165:0x00ec, B:169:0x0105, B:171:0x010d, B:172:0x0113, B:174:0x0119, B:176:0x0126, B:178:0x012e, B:179:0x0134, B:181:0x013a, B:183:0x014f, B:185:0x0157, B:186:0x015d, B:188:0x0163, B:192:0x017c, B:194:0x0184, B:195:0x018a, B:197:0x0190, B:203:0x01b2, B:205:0x01ba, B:206:0x01c0, B:208:0x01c6, B:210:0x01d3, B:212:0x01db, B:213:0x01e1, B:215:0x01e7, B:222:0x01fc, B:224:0x0204, B:225:0x020a, B:227:0x0214, B:130:0x0040, B:132:0x004e, B:201:0x01aa, B:202:0x01b1, B:218:0x01f6, B:139:0x006d, B:141:0x007b, B:148:0x009a, B:150:0x00a8, B:157:0x00c7, B:159:0x00d5, B:166:0x00f4, B:168:0x0102, B:175:0x0121, B:182:0x0142, B:189:0x016b, B:191:0x0179, B:198:0x0198, B:200:0x01a6, B:209:0x01ce, B:216:0x01ef), top: B:240:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HeterogeneousMap A00(FbUserSession fbUserSession, ThreadViewParams threadViewParams) {
        Iterator it;
        Object obj;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = C35811gf.A00();
        C1733787n c1733787n = ((C1733687m) C1Y5.A00("com_facebook_messaging_threadview_initparams_plugins_interfaces_threadinitparamsmetadataprovider_ThreadInitParamsMetadataProviderInterfaceSpec", "Msys", new Object[]{fbUserSession})).A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1733787n.A0K;
        c1ye.A05("messaging.threadview.initparams.threadinitparamsmetadataprovider.ThreadInitParamsMetadataProviderInterfaceSpec", "getMetadataProvider");
        try {
            ArrayList arrayList = new ArrayList(C1733787n.A00(c1733787n));
            try {
                if (C1733787n.A09(c1733787n)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.initparams.core.implementations.navigationtrigger.NavigationTriggerProviderImplementation", "getMetadataProvider");
                    try {
                        obj = (C88I) c1733787n.A05.A00.getValue();
                        str = "null cannot be cast to non-null type com.facebook.messaging.threadview.initparams.plugins.interfaces.threadinitparamsmetadataprovider.ThreadInitParamsMetadataProvider<out com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata>";
                        if (obj != null) {
                            arrayList.add(obj);
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            if (!C1733787n.A0B(c1733787n)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.threadview.initparams.core.implementations.threadviewsource.ThreadViewSourceProviderImplementation", "getMetadataProvider");
                                obj = (C88J) c1733787n.A07.A00.getValue();
                                str = "null cannot be cast to non-null type com.facebook.messaging.threadview.initparams.plugins.interfaces.threadinitparamsmetadataprovider.ThreadInitParamsMetadataProvider<out com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata>";
                                if (obj != null) {
                                    arrayList.add(obj);
                                    long j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    if (!C1733787n.A03(c1733787n)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.dma.initparams.implementations.dmanotconsented.DmaConsentImplementation", "getMetadataProvider");
                                        obj = (C88K) c1733787n.A00.A00.getValue();
                                        str = "null cannot be cast to non-null type com.facebook.messaging.threadview.initparams.plugins.interfaces.threadinitparamsmetadataprovider.ThreadInitParamsMetadataProvider<out com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata>";
                                        if (obj != null) {
                                            arrayList.add(obj);
                                            long j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, 820237276);
                                            }
                                            if (!C1733787n.A06(c1733787n)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.search.aiagent.implementations.openandsend.OpenAndSendProviderImplementation", "getMetadataProvider");
                                                obj = (C88L) c1733787n.A02.A00.getValue();
                                                str = "null cannot be cast to non-null type com.facebook.messaging.threadview.initparams.plugins.interfaces.threadinitparamsmetadataprovider.ThreadInitParamsMetadataProvider<out com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata>";
                                                if (obj != null) {
                                                    arrayList.add(obj);
                                                    long j4 = c1ye.A00;
                                                    if (Systrace.A0F(j4)) {
                                                        C0CT.A00(j4, 820237276);
                                                    }
                                                    if (C1733787n.A07(c1733787n)) {
                                                        if (C1733787n.A05(c1733787n)) {
                                                        }
                                                        if (C1733787n.A04(c1733787n)) {
                                                        }
                                                        if (C1733787n.A0A(c1733787n)) {
                                                        }
                                                    } else {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.search.aiagent.implementations.sendonwelcomemessage.SendOnWelcomeMessageProviderImplementation", "getMetadataProvider");
                                                        obj = (C88M) c1733787n.A03.A00.getValue();
                                                        str = "null cannot be cast to non-null type com.facebook.messaging.threadview.initparams.plugins.interfaces.threadinitparamsmetadataprovider.ThreadInitParamsMetadataProvider<out com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata>";
                                                        if (obj != null) {
                                                            arrayList.add(obj);
                                                            long j5 = c1ye.A00;
                                                            if (Systrace.A0F(j5)) {
                                                                C0CT.A00(j5, 820237276);
                                                            }
                                                            if (C1733787n.A05(c1733787n)) {
                                                                atomicInteger.getAndIncrement();
                                                                c1ye.A04("messaging.publicchats.threadpreview.metadata.ThreadPreviewMetadataImplementation", "getMetadataProvider");
                                                                arrayList.add(ThreadPreviewMetadataImplementation.A00);
                                                                long j6 = c1ye.A00;
                                                                if (Systrace.A0F(j6)) {
                                                                    C0CT.A00(j6, 820237276);
                                                                }
                                                            }
                                                            if (C1733787n.A04(c1733787n)) {
                                                                atomicInteger.getAndIncrement();
                                                                c1ye.A04("messaging.followup.threadinitparams.composerfocus.ComposerFocusImplementation", "getMetadataProvider");
                                                                arrayList.add((C88O) c1733787n.A01.A00.getValue());
                                                                long j7 = c1ye.A00;
                                                                if (Systrace.A0F(j7)) {
                                                                    C0CT.A00(j7, 820237276);
                                                                }
                                                            }
                                                            if (C1733787n.A0A(c1733787n)) {
                                                                if (C1733787n.A08(c1733787n)) {
                                                                }
                                                                if (C1733787n.A02(c1733787n)) {
                                                                }
                                                                if (C1733787n.A01(c1733787n)) {
                                                                }
                                                                while (arrayList.size() < C1733787n.A00(c1733787n)) {
                                                                }
                                                                c1ye.A00();
                                                                it = arrayList.iterator();
                                                                while (it.hasNext()) {
                                                                }
                                                                return c35821ggA00.A00();
                                                            }
                                                            atomicInteger.getAndIncrement();
                                                            c1ye.A04("messaging.threadview.initparams.core.implementations.rtc.RtcProviderImplementation", "getMetadataProvider");
                                                            obj = (C88P) c1733787n.A06.A00.getValue();
                                                            str = "null cannot be cast to non-null type com.facebook.messaging.threadview.initparams.plugins.interfaces.threadinitparamsmetadataprovider.ThreadInitParamsMetadataProvider<out com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata>";
                                                            if (obj != null) {
                                                                arrayList.add(obj);
                                                                long j8 = c1ye.A00;
                                                                if (Systrace.A0F(j8)) {
                                                                    C0CT.A00(j8, 820237276);
                                                                }
                                                                if (C1733787n.A08(c1733787n)) {
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.threadview.initparams.core.implementations.metaaithreadsummary.MetaAiThreadSummaryProviderImplementation", "getMetadataProvider");
                                                                    obj = (C88Q) c1733787n.A04.A00.getValue();
                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.threadview.initparams.plugins.interfaces.threadinitparamsmetadataprovider.ThreadInitParamsMetadataProvider<out com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata>";
                                                                    if (obj != null) {
                                                                        arrayList.add(obj);
                                                                        long j9 = c1ye.A00;
                                                                        if (Systrace.A0F(j9)) {
                                                                            C0CT.A00(j9, 820237276);
                                                                        }
                                                                    }
                                                                }
                                                                if (C1733787n.A02(c1733787n)) {
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.communitymessaging.threadview.initparams.MessengerCommunityThreadInitParamsMetadataProviderImpl", "getMetadataProvider");
                                                                    arrayList.add(MessengerCommunityThreadInitParamsMetadataProviderImpl.A00);
                                                                    long j10 = c1ye.A00;
                                                                    if (Systrace.A0F(j10)) {
                                                                        C0CT.A00(j10, 820237276);
                                                                    }
                                                                }
                                                                if (C1733787n.A01(c1733787n)) {
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.communitymessaging.mccoreevents.threadviewinitparamsmetadataprovider.MessengerCommunityCoreEventsThreadInitParamsMetadataProviderImpl", "getMetadataProvider");
                                                                    arrayList.add(MessengerCommunityCoreEventsThreadInitParamsMetadataProviderImpl.A00);
                                                                    long j11 = c1ye.A00;
                                                                    if (Systrace.A0F(j11)) {
                                                                        C0CT.A00(j11, 820237276);
                                                                    }
                                                                }
                                                                while (arrayList.size() < C1733787n.A00(c1733787n)) {
                                                                    arrayList.add(null);
                                                                }
                                                                c1ye.A00();
                                                                it = arrayList.iterator();
                                                                while (it.hasNext()) {
                                                                    InterfaceC22114Afw interfaceC22114Afw = (InterfaceC22114Afw) it.next();
                                                                    if (interfaceC22114Afw == null) {
                                                                        C24750yX.A0F(interfaceC22114Afw);
                                                                    }
                                                                    c35821ggA00.A02(interfaceC22114Afw.Auy(), interfaceC22114Afw.B08(threadViewParams));
                                                                }
                                                                return c35821ggA00.A00();
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (C1733787n.A07(c1733787n)) {
                                            }
                                        }
                                    } else if (!C1733787n.A06(c1733787n)) {
                                    }
                                }
                            } else if (!C1733787n.A03(c1733787n)) {
                            }
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } else if (!C1733787n.A0B(c1733787n)) {
                }
                C24750yX.A0K(obj, str);
                throw C0RU.createAndThrow();
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }
}
