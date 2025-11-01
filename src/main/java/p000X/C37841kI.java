package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.followup.plugins.threadlistobserver.followup.InboxFollowupImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.core.logging.inbox.BusinessInboxThreadListLoggingImplementation;
import com.facebook.messaging.threadcapabilities.graphql.cache.impl.ThreadKeyCapabilitiesGraphQLState;
import com.facebook.messaging.threadcapabilities.graphql.plugins.inbox.ThreadCapabilitiesGraphQLInboxImplementation;
import com.facebook.messaging.threadcapabilities.msys.plugins.inbox.ThreadCapabilitiesMsysInboxImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1kI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37841kI {
    public final C37821kG A00;

    public C37841kI(C37821kG c37821kG) {
        this.A00 = c37821kG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e4 A[Catch: all -> 0x0458, TryCatch #12 {all -> 0x0458, blocks: (B:3:0x0013, B:5:0x0018, B:37:0x007f, B:39:0x0087, B:34:0x0075, B:243:0x0450, B:244:0x0453, B:40:0x008d, B:42:0x0093, B:76:0x0141, B:78:0x0149, B:240:0x0445, B:79:0x014f, B:81:0x0153, B:116:0x01d6, B:118:0x01de, B:113:0x01cc, B:119:0x01e4, B:121:0x01e8, B:125:0x0231, B:126:0x0234, B:128:0x023a, B:132:0x025f, B:134:0x0267, B:135:0x026d, B:137:0x0271, B:170:0x02f0, B:172:0x02f8, B:167:0x02e6, B:173:0x02fe, B:175:0x0302, B:179:0x0331, B:181:0x0339, B:182:0x033f, B:184:0x0343, B:221:0x03db, B:223:0x03e3, B:218:0x03cf, B:224:0x03e9, B:226:0x03ed, B:234:0x0433, B:236:0x043b, B:43:0x009b, B:46:0x00c6, B:48:0x00d6, B:50:0x00e0, B:52:0x00e6, B:54:0x00ec, B:56:0x00f2, B:58:0x00f8, B:60:0x00fe, B:62:0x0104, B:64:0x010a, B:66:0x0116, B:68:0x011a, B:70:0x0122, B:71:0x012c, B:73:0x0137, B:74:0x0139, B:72:0x0134, B:75:0x013e, B:238:0x0443, B:122:0x01f0, B:124:0x01fe, B:129:0x0242, B:131:0x024e, B:176:0x030a, B:178:0x0318, B:227:0x03f5, B:229:0x0403, B:231:0x0409, B:233:0x0427, B:138:0x027b, B:140:0x0283, B:156:0x02ca, B:157:0x02d7, B:141:0x0288, B:143:0x028e, B:145:0x0292, B:146:0x0297, B:152:0x02bf, B:149:0x029d, B:151:0x02bc, B:161:0x02dd, B:162:0x02e0, B:164:0x02e2, B:165:0x02e4, B:82:0x015d, B:84:0x0165, B:100:0x019d, B:102:0x01b4, B:103:0x01bd, B:85:0x016a, B:87:0x0170, B:89:0x0174, B:90:0x0179, B:96:0x0192, B:93:0x017f, B:95:0x018f, B:107:0x01c3, B:108:0x01c6, B:110:0x01c8, B:111:0x01ca, B:185:0x034d, B:187:0x0355, B:207:0x03b5, B:208:0x03c0, B:188:0x035a, B:190:0x0360, B:192:0x0364, B:193:0x0369, B:203:0x03aa, B:196:0x036f, B:202:0x03a7, B:212:0x03c6, B:213:0x03c9, B:215:0x03cb, B:216:0x03cd, B:6:0x0022, B:8:0x002a, B:22:0x005f, B:24:0x0064, B:23:0x0062, B:9:0x002f, B:11:0x0035, B:13:0x0039, B:14:0x003e, B:20:0x0057, B:17:0x0044, B:19:0x0054, B:28:0x006a, B:29:0x006d, B:31:0x006f, B:32:0x0073), top: B:263:0x0013, inners: #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e8 A[Catch: all -> 0x0458, TRY_LEAVE, TryCatch #12 {all -> 0x0458, blocks: (B:3:0x0013, B:5:0x0018, B:37:0x007f, B:39:0x0087, B:34:0x0075, B:243:0x0450, B:244:0x0453, B:40:0x008d, B:42:0x0093, B:76:0x0141, B:78:0x0149, B:240:0x0445, B:79:0x014f, B:81:0x0153, B:116:0x01d6, B:118:0x01de, B:113:0x01cc, B:119:0x01e4, B:121:0x01e8, B:125:0x0231, B:126:0x0234, B:128:0x023a, B:132:0x025f, B:134:0x0267, B:135:0x026d, B:137:0x0271, B:170:0x02f0, B:172:0x02f8, B:167:0x02e6, B:173:0x02fe, B:175:0x0302, B:179:0x0331, B:181:0x0339, B:182:0x033f, B:184:0x0343, B:221:0x03db, B:223:0x03e3, B:218:0x03cf, B:224:0x03e9, B:226:0x03ed, B:234:0x0433, B:236:0x043b, B:43:0x009b, B:46:0x00c6, B:48:0x00d6, B:50:0x00e0, B:52:0x00e6, B:54:0x00ec, B:56:0x00f2, B:58:0x00f8, B:60:0x00fe, B:62:0x0104, B:64:0x010a, B:66:0x0116, B:68:0x011a, B:70:0x0122, B:71:0x012c, B:73:0x0137, B:74:0x0139, B:72:0x0134, B:75:0x013e, B:238:0x0443, B:122:0x01f0, B:124:0x01fe, B:129:0x0242, B:131:0x024e, B:176:0x030a, B:178:0x0318, B:227:0x03f5, B:229:0x0403, B:231:0x0409, B:233:0x0427, B:138:0x027b, B:140:0x0283, B:156:0x02ca, B:157:0x02d7, B:141:0x0288, B:143:0x028e, B:145:0x0292, B:146:0x0297, B:152:0x02bf, B:149:0x029d, B:151:0x02bc, B:161:0x02dd, B:162:0x02e0, B:164:0x02e2, B:165:0x02e4, B:82:0x015d, B:84:0x0165, B:100:0x019d, B:102:0x01b4, B:103:0x01bd, B:85:0x016a, B:87:0x0170, B:89:0x0174, B:90:0x0179, B:96:0x0192, B:93:0x017f, B:95:0x018f, B:107:0x01c3, B:108:0x01c6, B:110:0x01c8, B:111:0x01ca, B:185:0x034d, B:187:0x0355, B:207:0x03b5, B:208:0x03c0, B:188:0x035a, B:190:0x0360, B:192:0x0364, B:193:0x0369, B:203:0x03aa, B:196:0x036f, B:202:0x03a7, B:212:0x03c6, B:213:0x03c9, B:215:0x03cb, B:216:0x03cd, B:6:0x0022, B:8:0x002a, B:22:0x005f, B:24:0x0064, B:23:0x0062, B:9:0x002f, B:11:0x0035, B:13:0x0039, B:14:0x003e, B:20:0x0057, B:17:0x0044, B:19:0x0054, B:28:0x006a, B:29:0x006d, B:31:0x006f, B:32:0x0073), top: B:263:0x0013, inners: #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023a A[Catch: all -> 0x0458, TRY_LEAVE, TryCatch #12 {all -> 0x0458, blocks: (B:3:0x0013, B:5:0x0018, B:37:0x007f, B:39:0x0087, B:34:0x0075, B:243:0x0450, B:244:0x0453, B:40:0x008d, B:42:0x0093, B:76:0x0141, B:78:0x0149, B:240:0x0445, B:79:0x014f, B:81:0x0153, B:116:0x01d6, B:118:0x01de, B:113:0x01cc, B:119:0x01e4, B:121:0x01e8, B:125:0x0231, B:126:0x0234, B:128:0x023a, B:132:0x025f, B:134:0x0267, B:135:0x026d, B:137:0x0271, B:170:0x02f0, B:172:0x02f8, B:167:0x02e6, B:173:0x02fe, B:175:0x0302, B:179:0x0331, B:181:0x0339, B:182:0x033f, B:184:0x0343, B:221:0x03db, B:223:0x03e3, B:218:0x03cf, B:224:0x03e9, B:226:0x03ed, B:234:0x0433, B:236:0x043b, B:43:0x009b, B:46:0x00c6, B:48:0x00d6, B:50:0x00e0, B:52:0x00e6, B:54:0x00ec, B:56:0x00f2, B:58:0x00f8, B:60:0x00fe, B:62:0x0104, B:64:0x010a, B:66:0x0116, B:68:0x011a, B:70:0x0122, B:71:0x012c, B:73:0x0137, B:74:0x0139, B:72:0x0134, B:75:0x013e, B:238:0x0443, B:122:0x01f0, B:124:0x01fe, B:129:0x0242, B:131:0x024e, B:176:0x030a, B:178:0x0318, B:227:0x03f5, B:229:0x0403, B:231:0x0409, B:233:0x0427, B:138:0x027b, B:140:0x0283, B:156:0x02ca, B:157:0x02d7, B:141:0x0288, B:143:0x028e, B:145:0x0292, B:146:0x0297, B:152:0x02bf, B:149:0x029d, B:151:0x02bc, B:161:0x02dd, B:162:0x02e0, B:164:0x02e2, B:165:0x02e4, B:82:0x015d, B:84:0x0165, B:100:0x019d, B:102:0x01b4, B:103:0x01bd, B:85:0x016a, B:87:0x0170, B:89:0x0174, B:90:0x0179, B:96:0x0192, B:93:0x017f, B:95:0x018f, B:107:0x01c3, B:108:0x01c6, B:110:0x01c8, B:111:0x01ca, B:185:0x034d, B:187:0x0355, B:207:0x03b5, B:208:0x03c0, B:188:0x035a, B:190:0x0360, B:192:0x0364, B:193:0x0369, B:203:0x03aa, B:196:0x036f, B:202:0x03a7, B:212:0x03c6, B:213:0x03c9, B:215:0x03cb, B:216:0x03cd, B:6:0x0022, B:8:0x002a, B:22:0x005f, B:24:0x0064, B:23:0x0062, B:9:0x002f, B:11:0x0035, B:13:0x0039, B:14:0x003e, B:20:0x0057, B:17:0x0044, B:19:0x0054, B:28:0x006a, B:29:0x006d, B:31:0x006f, B:32:0x0073), top: B:263:0x0013, inners: #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0271 A[Catch: all -> 0x0458, TRY_LEAVE, TryCatch #12 {all -> 0x0458, blocks: (B:3:0x0013, B:5:0x0018, B:37:0x007f, B:39:0x0087, B:34:0x0075, B:243:0x0450, B:244:0x0453, B:40:0x008d, B:42:0x0093, B:76:0x0141, B:78:0x0149, B:240:0x0445, B:79:0x014f, B:81:0x0153, B:116:0x01d6, B:118:0x01de, B:113:0x01cc, B:119:0x01e4, B:121:0x01e8, B:125:0x0231, B:126:0x0234, B:128:0x023a, B:132:0x025f, B:134:0x0267, B:135:0x026d, B:137:0x0271, B:170:0x02f0, B:172:0x02f8, B:167:0x02e6, B:173:0x02fe, B:175:0x0302, B:179:0x0331, B:181:0x0339, B:182:0x033f, B:184:0x0343, B:221:0x03db, B:223:0x03e3, B:218:0x03cf, B:224:0x03e9, B:226:0x03ed, B:234:0x0433, B:236:0x043b, B:43:0x009b, B:46:0x00c6, B:48:0x00d6, B:50:0x00e0, B:52:0x00e6, B:54:0x00ec, B:56:0x00f2, B:58:0x00f8, B:60:0x00fe, B:62:0x0104, B:64:0x010a, B:66:0x0116, B:68:0x011a, B:70:0x0122, B:71:0x012c, B:73:0x0137, B:74:0x0139, B:72:0x0134, B:75:0x013e, B:238:0x0443, B:122:0x01f0, B:124:0x01fe, B:129:0x0242, B:131:0x024e, B:176:0x030a, B:178:0x0318, B:227:0x03f5, B:229:0x0403, B:231:0x0409, B:233:0x0427, B:138:0x027b, B:140:0x0283, B:156:0x02ca, B:157:0x02d7, B:141:0x0288, B:143:0x028e, B:145:0x0292, B:146:0x0297, B:152:0x02bf, B:149:0x029d, B:151:0x02bc, B:161:0x02dd, B:162:0x02e0, B:164:0x02e2, B:165:0x02e4, B:82:0x015d, B:84:0x0165, B:100:0x019d, B:102:0x01b4, B:103:0x01bd, B:85:0x016a, B:87:0x0170, B:89:0x0174, B:90:0x0179, B:96:0x0192, B:93:0x017f, B:95:0x018f, B:107:0x01c3, B:108:0x01c6, B:110:0x01c8, B:111:0x01ca, B:185:0x034d, B:187:0x0355, B:207:0x03b5, B:208:0x03c0, B:188:0x035a, B:190:0x0360, B:192:0x0364, B:193:0x0369, B:203:0x03aa, B:196:0x036f, B:202:0x03a7, B:212:0x03c6, B:213:0x03c9, B:215:0x03cb, B:216:0x03cd, B:6:0x0022, B:8:0x002a, B:22:0x005f, B:24:0x0064, B:23:0x0062, B:9:0x002f, B:11:0x0035, B:13:0x0039, B:14:0x003e, B:20:0x0057, B:17:0x0044, B:19:0x0054, B:28:0x006a, B:29:0x006d, B:31:0x006f, B:32:0x0073), top: B:263:0x0013, inners: #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02fe A[Catch: all -> 0x0458, TryCatch #12 {all -> 0x0458, blocks: (B:3:0x0013, B:5:0x0018, B:37:0x007f, B:39:0x0087, B:34:0x0075, B:243:0x0450, B:244:0x0453, B:40:0x008d, B:42:0x0093, B:76:0x0141, B:78:0x0149, B:240:0x0445, B:79:0x014f, B:81:0x0153, B:116:0x01d6, B:118:0x01de, B:113:0x01cc, B:119:0x01e4, B:121:0x01e8, B:125:0x0231, B:126:0x0234, B:128:0x023a, B:132:0x025f, B:134:0x0267, B:135:0x026d, B:137:0x0271, B:170:0x02f0, B:172:0x02f8, B:167:0x02e6, B:173:0x02fe, B:175:0x0302, B:179:0x0331, B:181:0x0339, B:182:0x033f, B:184:0x0343, B:221:0x03db, B:223:0x03e3, B:218:0x03cf, B:224:0x03e9, B:226:0x03ed, B:234:0x0433, B:236:0x043b, B:43:0x009b, B:46:0x00c6, B:48:0x00d6, B:50:0x00e0, B:52:0x00e6, B:54:0x00ec, B:56:0x00f2, B:58:0x00f8, B:60:0x00fe, B:62:0x0104, B:64:0x010a, B:66:0x0116, B:68:0x011a, B:70:0x0122, B:71:0x012c, B:73:0x0137, B:74:0x0139, B:72:0x0134, B:75:0x013e, B:238:0x0443, B:122:0x01f0, B:124:0x01fe, B:129:0x0242, B:131:0x024e, B:176:0x030a, B:178:0x0318, B:227:0x03f5, B:229:0x0403, B:231:0x0409, B:233:0x0427, B:138:0x027b, B:140:0x0283, B:156:0x02ca, B:157:0x02d7, B:141:0x0288, B:143:0x028e, B:145:0x0292, B:146:0x0297, B:152:0x02bf, B:149:0x029d, B:151:0x02bc, B:161:0x02dd, B:162:0x02e0, B:164:0x02e2, B:165:0x02e4, B:82:0x015d, B:84:0x0165, B:100:0x019d, B:102:0x01b4, B:103:0x01bd, B:85:0x016a, B:87:0x0170, B:89:0x0174, B:90:0x0179, B:96:0x0192, B:93:0x017f, B:95:0x018f, B:107:0x01c3, B:108:0x01c6, B:110:0x01c8, B:111:0x01ca, B:185:0x034d, B:187:0x0355, B:207:0x03b5, B:208:0x03c0, B:188:0x035a, B:190:0x0360, B:192:0x0364, B:193:0x0369, B:203:0x03aa, B:196:0x036f, B:202:0x03a7, B:212:0x03c6, B:213:0x03c9, B:215:0x03cb, B:216:0x03cd, B:6:0x0022, B:8:0x002a, B:22:0x005f, B:24:0x0064, B:23:0x0062, B:9:0x002f, B:11:0x0035, B:13:0x0039, B:14:0x003e, B:20:0x0057, B:17:0x0044, B:19:0x0054, B:28:0x006a, B:29:0x006d, B:31:0x006f, B:32:0x0073), top: B:263:0x0013, inners: #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0302 A[Catch: all -> 0x0458, TRY_LEAVE, TryCatch #12 {all -> 0x0458, blocks: (B:3:0x0013, B:5:0x0018, B:37:0x007f, B:39:0x0087, B:34:0x0075, B:243:0x0450, B:244:0x0453, B:40:0x008d, B:42:0x0093, B:76:0x0141, B:78:0x0149, B:240:0x0445, B:79:0x014f, B:81:0x0153, B:116:0x01d6, B:118:0x01de, B:113:0x01cc, B:119:0x01e4, B:121:0x01e8, B:125:0x0231, B:126:0x0234, B:128:0x023a, B:132:0x025f, B:134:0x0267, B:135:0x026d, B:137:0x0271, B:170:0x02f0, B:172:0x02f8, B:167:0x02e6, B:173:0x02fe, B:175:0x0302, B:179:0x0331, B:181:0x0339, B:182:0x033f, B:184:0x0343, B:221:0x03db, B:223:0x03e3, B:218:0x03cf, B:224:0x03e9, B:226:0x03ed, B:234:0x0433, B:236:0x043b, B:43:0x009b, B:46:0x00c6, B:48:0x00d6, B:50:0x00e0, B:52:0x00e6, B:54:0x00ec, B:56:0x00f2, B:58:0x00f8, B:60:0x00fe, B:62:0x0104, B:64:0x010a, B:66:0x0116, B:68:0x011a, B:70:0x0122, B:71:0x012c, B:73:0x0137, B:74:0x0139, B:72:0x0134, B:75:0x013e, B:238:0x0443, B:122:0x01f0, B:124:0x01fe, B:129:0x0242, B:131:0x024e, B:176:0x030a, B:178:0x0318, B:227:0x03f5, B:229:0x0403, B:231:0x0409, B:233:0x0427, B:138:0x027b, B:140:0x0283, B:156:0x02ca, B:157:0x02d7, B:141:0x0288, B:143:0x028e, B:145:0x0292, B:146:0x0297, B:152:0x02bf, B:149:0x029d, B:151:0x02bc, B:161:0x02dd, B:162:0x02e0, B:164:0x02e2, B:165:0x02e4, B:82:0x015d, B:84:0x0165, B:100:0x019d, B:102:0x01b4, B:103:0x01bd, B:85:0x016a, B:87:0x0170, B:89:0x0174, B:90:0x0179, B:96:0x0192, B:93:0x017f, B:95:0x018f, B:107:0x01c3, B:108:0x01c6, B:110:0x01c8, B:111:0x01ca, B:185:0x034d, B:187:0x0355, B:207:0x03b5, B:208:0x03c0, B:188:0x035a, B:190:0x0360, B:192:0x0364, B:193:0x0369, B:203:0x03aa, B:196:0x036f, B:202:0x03a7, B:212:0x03c6, B:213:0x03c9, B:215:0x03cb, B:216:0x03cd, B:6:0x0022, B:8:0x002a, B:22:0x005f, B:24:0x0064, B:23:0x0062, B:9:0x002f, B:11:0x0035, B:13:0x0039, B:14:0x003e, B:20:0x0057, B:17:0x0044, B:19:0x0054, B:28:0x006a, B:29:0x006d, B:31:0x006f, B:32:0x0073), top: B:263:0x0013, inners: #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03ed A[Catch: all -> 0x0458, TRY_LEAVE, TryCatch #12 {all -> 0x0458, blocks: (B:3:0x0013, B:5:0x0018, B:37:0x007f, B:39:0x0087, B:34:0x0075, B:243:0x0450, B:244:0x0453, B:40:0x008d, B:42:0x0093, B:76:0x0141, B:78:0x0149, B:240:0x0445, B:79:0x014f, B:81:0x0153, B:116:0x01d6, B:118:0x01de, B:113:0x01cc, B:119:0x01e4, B:121:0x01e8, B:125:0x0231, B:126:0x0234, B:128:0x023a, B:132:0x025f, B:134:0x0267, B:135:0x026d, B:137:0x0271, B:170:0x02f0, B:172:0x02f8, B:167:0x02e6, B:173:0x02fe, B:175:0x0302, B:179:0x0331, B:181:0x0339, B:182:0x033f, B:184:0x0343, B:221:0x03db, B:223:0x03e3, B:218:0x03cf, B:224:0x03e9, B:226:0x03ed, B:234:0x0433, B:236:0x043b, B:43:0x009b, B:46:0x00c6, B:48:0x00d6, B:50:0x00e0, B:52:0x00e6, B:54:0x00ec, B:56:0x00f2, B:58:0x00f8, B:60:0x00fe, B:62:0x0104, B:64:0x010a, B:66:0x0116, B:68:0x011a, B:70:0x0122, B:71:0x012c, B:73:0x0137, B:74:0x0139, B:72:0x0134, B:75:0x013e, B:238:0x0443, B:122:0x01f0, B:124:0x01fe, B:129:0x0242, B:131:0x024e, B:176:0x030a, B:178:0x0318, B:227:0x03f5, B:229:0x0403, B:231:0x0409, B:233:0x0427, B:138:0x027b, B:140:0x0283, B:156:0x02ca, B:157:0x02d7, B:141:0x0288, B:143:0x028e, B:145:0x0292, B:146:0x0297, B:152:0x02bf, B:149:0x029d, B:151:0x02bc, B:161:0x02dd, B:162:0x02e0, B:164:0x02e2, B:165:0x02e4, B:82:0x015d, B:84:0x0165, B:100:0x019d, B:102:0x01b4, B:103:0x01bd, B:85:0x016a, B:87:0x0170, B:89:0x0174, B:90:0x0179, B:96:0x0192, B:93:0x017f, B:95:0x018f, B:107:0x01c3, B:108:0x01c6, B:110:0x01c8, B:111:0x01ca, B:185:0x034d, B:187:0x0355, B:207:0x03b5, B:208:0x03c0, B:188:0x035a, B:190:0x0360, B:192:0x0364, B:193:0x0369, B:203:0x03aa, B:196:0x036f, B:202:0x03a7, B:212:0x03c6, B:213:0x03c9, B:215:0x03cb, B:216:0x03cd, B:6:0x0022, B:8:0x002a, B:22:0x005f, B:24:0x0064, B:23:0x0062, B:9:0x002f, B:11:0x0035, B:13:0x0039, B:14:0x003e, B:20:0x0057, B:17:0x0044, B:19:0x0054, B:28:0x006a, B:29:0x006d, B:31:0x006f, B:32:0x0073), top: B:263:0x0013, inners: #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0343 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093 A[Catch: all -> 0x0458, TRY_LEAVE, TryCatch #12 {all -> 0x0458, blocks: (B:3:0x0013, B:5:0x0018, B:37:0x007f, B:39:0x0087, B:34:0x0075, B:243:0x0450, B:244:0x0453, B:40:0x008d, B:42:0x0093, B:76:0x0141, B:78:0x0149, B:240:0x0445, B:79:0x014f, B:81:0x0153, B:116:0x01d6, B:118:0x01de, B:113:0x01cc, B:119:0x01e4, B:121:0x01e8, B:125:0x0231, B:126:0x0234, B:128:0x023a, B:132:0x025f, B:134:0x0267, B:135:0x026d, B:137:0x0271, B:170:0x02f0, B:172:0x02f8, B:167:0x02e6, B:173:0x02fe, B:175:0x0302, B:179:0x0331, B:181:0x0339, B:182:0x033f, B:184:0x0343, B:221:0x03db, B:223:0x03e3, B:218:0x03cf, B:224:0x03e9, B:226:0x03ed, B:234:0x0433, B:236:0x043b, B:43:0x009b, B:46:0x00c6, B:48:0x00d6, B:50:0x00e0, B:52:0x00e6, B:54:0x00ec, B:56:0x00f2, B:58:0x00f8, B:60:0x00fe, B:62:0x0104, B:64:0x010a, B:66:0x0116, B:68:0x011a, B:70:0x0122, B:71:0x012c, B:73:0x0137, B:74:0x0139, B:72:0x0134, B:75:0x013e, B:238:0x0443, B:122:0x01f0, B:124:0x01fe, B:129:0x0242, B:131:0x024e, B:176:0x030a, B:178:0x0318, B:227:0x03f5, B:229:0x0403, B:231:0x0409, B:233:0x0427, B:138:0x027b, B:140:0x0283, B:156:0x02ca, B:157:0x02d7, B:141:0x0288, B:143:0x028e, B:145:0x0292, B:146:0x0297, B:152:0x02bf, B:149:0x029d, B:151:0x02bc, B:161:0x02dd, B:162:0x02e0, B:164:0x02e2, B:165:0x02e4, B:82:0x015d, B:84:0x0165, B:100:0x019d, B:102:0x01b4, B:103:0x01bd, B:85:0x016a, B:87:0x0170, B:89:0x0174, B:90:0x0179, B:96:0x0192, B:93:0x017f, B:95:0x018f, B:107:0x01c3, B:108:0x01c6, B:110:0x01c8, B:111:0x01ca, B:185:0x034d, B:187:0x0355, B:207:0x03b5, B:208:0x03c0, B:188:0x035a, B:190:0x0360, B:192:0x0364, B:193:0x0369, B:203:0x03aa, B:196:0x036f, B:202:0x03a7, B:212:0x03c6, B:213:0x03c9, B:215:0x03cb, B:216:0x03cd, B:6:0x0022, B:8:0x002a, B:22:0x005f, B:24:0x0064, B:23:0x0062, B:9:0x002f, B:11:0x0035, B:13:0x0039, B:14:0x003e, B:20:0x0057, B:17:0x0044, B:19:0x0054, B:28:0x006a, B:29:0x006d, B:31:0x006f, B:32:0x0073), top: B:263:0x0013, inners: #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0153 A[Catch: all -> 0x0458, TRY_LEAVE, TryCatch #12 {all -> 0x0458, blocks: (B:3:0x0013, B:5:0x0018, B:37:0x007f, B:39:0x0087, B:34:0x0075, B:243:0x0450, B:244:0x0453, B:40:0x008d, B:42:0x0093, B:76:0x0141, B:78:0x0149, B:240:0x0445, B:79:0x014f, B:81:0x0153, B:116:0x01d6, B:118:0x01de, B:113:0x01cc, B:119:0x01e4, B:121:0x01e8, B:125:0x0231, B:126:0x0234, B:128:0x023a, B:132:0x025f, B:134:0x0267, B:135:0x026d, B:137:0x0271, B:170:0x02f0, B:172:0x02f8, B:167:0x02e6, B:173:0x02fe, B:175:0x0302, B:179:0x0331, B:181:0x0339, B:182:0x033f, B:184:0x0343, B:221:0x03db, B:223:0x03e3, B:218:0x03cf, B:224:0x03e9, B:226:0x03ed, B:234:0x0433, B:236:0x043b, B:43:0x009b, B:46:0x00c6, B:48:0x00d6, B:50:0x00e0, B:52:0x00e6, B:54:0x00ec, B:56:0x00f2, B:58:0x00f8, B:60:0x00fe, B:62:0x0104, B:64:0x010a, B:66:0x0116, B:68:0x011a, B:70:0x0122, B:71:0x012c, B:73:0x0137, B:74:0x0139, B:72:0x0134, B:75:0x013e, B:238:0x0443, B:122:0x01f0, B:124:0x01fe, B:129:0x0242, B:131:0x024e, B:176:0x030a, B:178:0x0318, B:227:0x03f5, B:229:0x0403, B:231:0x0409, B:233:0x0427, B:138:0x027b, B:140:0x0283, B:156:0x02ca, B:157:0x02d7, B:141:0x0288, B:143:0x028e, B:145:0x0292, B:146:0x0297, B:152:0x02bf, B:149:0x029d, B:151:0x02bc, B:161:0x02dd, B:162:0x02e0, B:164:0x02e2, B:165:0x02e4, B:82:0x015d, B:84:0x0165, B:100:0x019d, B:102:0x01b4, B:103:0x01bd, B:85:0x016a, B:87:0x0170, B:89:0x0174, B:90:0x0179, B:96:0x0192, B:93:0x017f, B:95:0x018f, B:107:0x01c3, B:108:0x01c6, B:110:0x01c8, B:111:0x01ca, B:185:0x034d, B:187:0x0355, B:207:0x03b5, B:208:0x03c0, B:188:0x035a, B:190:0x0360, B:192:0x0364, B:193:0x0369, B:203:0x03aa, B:196:0x036f, B:202:0x03a7, B:212:0x03c6, B:213:0x03c9, B:215:0x03cb, B:216:0x03cd, B:6:0x0022, B:8:0x002a, B:22:0x005f, B:24:0x0064, B:23:0x0062, B:9:0x002f, B:11:0x0035, B:13:0x0039, B:14:0x003e, B:20:0x0057, B:17:0x0044, B:19:0x0054, B:28:0x006a, B:29:0x006d, B:31:0x006f, B:32:0x0073), top: B:263:0x0013, inners: #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(final ImmutableList immutableList) {
        long j;
        boolean zBooleanValue;
        Boolean bool;
        boolean zA0F;
        int i;
        Object obj;
        Object obj2;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj3;
        boolean zBooleanValue3;
        Boolean bool3;
        Object obj4;
        boolean zBooleanValue4;
        Boolean bool4;
        Object obj5;
        long j2;
        String strValueOf;
        ThreadParticipant threadParticipantA02;
        C37831kH c37831kH = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c37831kH.A0C;
        c1ye.A05("messaging.threadlist.listobserver.ThreadListObserverInterfaceSpec", "onThreadsUpdated");
        try {
            if (c37831kH.A05 == null) {
                try {
                    atomicInteger.getAndIncrement();
                    c1ye.A02("messaging.montage.inboxunit.activenow.ranking.threadlistobserver.topthreads.TopThreadsPlugin");
                    try {
                        Boolean boolBZU = c37831kH.A0B.BZU("com.facebook.messaging.montage.inboxunit.activenow.ranking.plugins.threadlistobserver.MontageInboxunitActivenowRankingThreadlistobserverKillSwitch");
                        if (boolBZU != null) {
                            zBooleanValue = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            int i3 = C2AJ.A00;
                            if (i3 != i2 || (bool = C2AJ.A01) == null) {
                                if (C2AJ.A01 == null || i3 != i2) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A03("messaging.montage.inboxunit.activenow.ranking.threadlistobserver.MontageInboxunitActivenowRankingThreadlistobserverKillSwitch");
                                    try {
                                        try {
                                            C2AJ.A01 = true;
                                            C2AJ.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                    }
                                }
                                zBooleanValue = C2AJ.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        }
                        c37831kH.A05 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                        if (zA0F) {
                            C0CT.A00(c1ye.A00, -1763805368);
                        }
                        obj = c37831kH.A05;
                        obj2 = C1Y5.A03;
                        try {
                            if (obj != obj2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.montage.inboxunit.activenow.ranking.threadlistobserver.topthreads.TopThreadsPlugin", "onThreadsUpdated");
                                try {
                                    FbUserSession fbUserSession = c37831kH.A0A;
                                    C24750yX.A0G(immutableList, 0);
                                    C24750yX.A0G(fbUserSession, 2);
                                    AnonymousClass267 anonymousClass267 = (AnonymousClass267) C1C7.A01(null, null, fbUserSession, 16734);
                                    ImmutableList immutableListCopyOf = ImmutableList.copyOf(new C2AK(immutableList, 15));
                                    anonymousClass267.A00 = immutableListCopyOf;
                                    Map map = anonymousClass267.A01;
                                    map.clear();
                                    if (!immutableListCopyOf.isEmpty()) {
                                        int i4 = 0;
                                        while (true) {
                                            AnonymousClass267.A02.get();
                                            if (i4 >= Math.min(3, immutableListCopyOf.size())) {
                                                break;
                                            }
                                            ThreadKey threadKey = ((ThreadSummary) immutableListCopyOf.get(i4)).A0i;
                                            if (threadKey != null) {
                                                if (ThreadKey.A0q(threadKey) || threadKey.A13()) {
                                                    j2 = threadKey.A02;
                                                } else if (threadKey.A1L() || threadKey.A1P() || threadKey.A18() || threadKey.A14()) {
                                                    j2 = threadKey.A04;
                                                } else if (threadKey.A12() && (threadParticipantA02 = C2P5.A02((InterfaceC89344Er) immutableListCopyOf.get(i4))) != null && threadParticipantA02.A05 != null && threadParticipantA02.A05.A0G.f3830id != null) {
                                                    strValueOf = String.valueOf(threadParticipantA02.A05.A0G.f3830id);
                                                    map.put(strValueOf, Integer.valueOf(i4));
                                                }
                                                strValueOf = String.valueOf(j2);
                                                map.put(strValueOf, Integer.valueOf(i4));
                                            }
                                            i4++;
                                        }
                                    }
                                    long j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, 820237276);
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            }
                            if (c37831kH.A07 != null) {
                                atomicInteger.getAndIncrement();
                                c1ye.A02("messaging.threadcapabilities.msys.inbox.ThreadCapabilitiesMsysInboxImplementation");
                                try {
                                    try {
                                        Boolean boolBZU2 = c37831kH.A0B.BZU("com.facebook.messaging.threadcapabilities.msys.plugins.ThreadcapabilitiesMsysKillSwitch");
                                        if (boolBZU2 != null) {
                                            zBooleanValue4 = boolBZU2.booleanValue();
                                        } else {
                                            int i5 = C1Y5.A00;
                                            int i6 = C2AM.A00;
                                            if (i6 != i5 || (bool4 = C2AM.A01) == null) {
                                                if (C2AM.A01 == null || i6 != i5) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.threadcapabilities.msys.ThreadcapabilitiesMsysKillSwitch");
                                                    try {
                                                        try {
                                                            C2AM.A01 = true;
                                                            C2AM.A00 = i5;
                                                        } catch (Exception e3) {
                                                            throw e3;
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                zBooleanValue4 = C2AM.A01.booleanValue();
                                            } else {
                                                zBooleanValue4 = bool4.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue4) {
                                            FbUserSession fbUserSession2 = c37831kH.A0A;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343260902729493L)) {
                                                c37831kH.A03 = new ThreadCapabilitiesMsysInboxImplementation(fbUserSession2);
                                                obj5 = C1Y5.A02;
                                            } else {
                                                obj5 = obj2;
                                            }
                                            c37831kH.A07 = obj5;
                                            long j4 = c1ye.A00;
                                            if (Systrace.A0F(j4)) {
                                                C0CT.A00(j4, -1763805368);
                                            }
                                            if (c37831kH.A07 != obj2) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.threadcapabilities.msys.inbox.ThreadCapabilitiesMsysInboxImplementation", "onThreadsUpdated");
                                                ThreadCapabilitiesMsysInboxImplementation threadCapabilitiesMsysInboxImplementation = c37831kH.A03;
                                                C24750yX.A0G(immutableList, 0);
                                                if (!C24750yX.areEqual(threadCapabilitiesMsysInboxImplementation.A00, immutableList)) {
                                                    Set setA0x = AbstractC12100Xa.A0x(threadCapabilitiesMsysInboxImplementation.A00);
                                                    threadCapabilitiesMsysInboxImplementation.A00 = immutableList;
                                                    boolean zA1X = C18N.A1X(C1CO.A03(), 72343260902795030L);
                                                    C1I7 c1i7A0M = C18P.A0M();
                                                    c1i7A0M.A01 = new HEK(threadCapabilitiesMsysInboxImplementation, setA0x, zA1X);
                                                    c1i7A0M.A03("MessengerInboxReadTimeThreadCapabilities");
                                                    c1i7A0M.A02("ForNonUiThread");
                                                    C273418w.A0F(c1i7A0M.A01(), threadCapabilitiesMsysInboxImplementation.A01);
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C37831kH.A00(c37831kH)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.nativepagereply.core.logging.inbox.BusinessInboxThreadListLoggingImplementation", "onThreadsUpdated");
                                                BusinessInboxThreadListLoggingImplementation businessInboxThreadListLoggingImplementation = c37831kH.A01;
                                                C24750yX.A0G(immutableList, 0);
                                                if (!immutableList.isEmpty()) {
                                                    ((C51662Qn) businessInboxThreadListLoggingImplementation.A01.A00.get()).A01(businessInboxThreadListLoggingImplementation.A00, "none_empty");
                                                }
                                                long j5 = c1ye.A00;
                                                if (Systrace.A0F(j5)) {
                                                    C0CT.A00(j5, 820237276);
                                                }
                                            }
                                            if (c37831kH.A04 == null) {
                                                if (c37831kH.A04 != obj2) {
                                                }
                                                if (c37831kH.A06 == null) {
                                                }
                                                if (c37831kH.A06 != obj2) {
                                                }
                                                return;
                                            }
                                            atomicInteger.getAndIncrement();
                                            c1ye.A02("messaging.followup.threadlistobserver.followup.InboxFollowupImplementation");
                                            try {
                                                try {
                                                    Boolean boolBZU3 = c37831kH.A0B.BZU("com.facebook.messaging.followup.plugins.threadlistobserver.FollowupThreadlistobserverKillSwitch");
                                                    if (boolBZU3 != null) {
                                                        zBooleanValue3 = boolBZU3.booleanValue();
                                                    } else {
                                                        int i7 = C1Y5.A00;
                                                        int i8 = C2AR.A00;
                                                        if (i8 != i7 || (bool3 = C2AR.A01) == null) {
                                                            if (C2AR.A01 == null || i8 != i7) {
                                                                atomicInteger.getAndIncrement();
                                                                c1ye.A03("messaging.followup.threadlistobserver.FollowupThreadlistobserverKillSwitch");
                                                                try {
                                                                    try {
                                                                        C2AR.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342164972110498251L));
                                                                        C2AR.A00 = i7;
                                                                    } finally {
                                                                    }
                                                                } catch (Exception e4) {
                                                                    throw e4;
                                                                }
                                                            }
                                                            zBooleanValue3 = C2AR.A01.booleanValue();
                                                        } else {
                                                            zBooleanValue3 = bool3.booleanValue();
                                                        }
                                                    }
                                                    if (zBooleanValue3) {
                                                        c37831kH.A00 = new InboxFollowupImplementation(c37831kH.A0A, c37831kH.A09);
                                                        obj4 = C1Y5.A02;
                                                    } else {
                                                        obj4 = obj2;
                                                    }
                                                    c37831kH.A04 = obj4;
                                                    long j6 = c1ye.A00;
                                                    if (Systrace.A0F(j6)) {
                                                        C0CT.A00(j6, -1763805368);
                                                    }
                                                    if (c37831kH.A04 != obj2) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.followup.threadlistobserver.followup.InboxFollowupImplementation", "onThreadsUpdated");
                                                        InboxFollowupImplementation inboxFollowupImplementation = c37831kH.A00;
                                                        C24750yX.A0G(immutableList, 0);
                                                        if (!C24750yX.areEqual(inboxFollowupImplementation.A00, immutableList)) {
                                                            inboxFollowupImplementation.A00 = immutableList;
                                                            C2AT c2at = (C2AT) AbstractC29061Hl.A06(inboxFollowupImplementation.A02, 68239);
                                                            Context context = inboxFollowupImplementation.A01;
                                                            ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) immutableList);
                                                            C24750yX.A0C(immutableListCopyOf2);
                                                            c2at.A0C(context, immutableListCopyOf2);
                                                        }
                                                        long j7 = c1ye.A00;
                                                        if (Systrace.A0F(j7)) {
                                                            C0CT.A00(j7, 820237276);
                                                        }
                                                    }
                                                    if (c37831kH.A06 == null) {
                                                        try {
                                                            atomicInteger.getAndIncrement();
                                                            c1ye.A02("messaging.threadcapabilities.graphql.inbox.ThreadCapabilitiesGraphQLInboxImplementation");
                                                            try {
                                                                Boolean boolBZU4 = c37831kH.A0B.BZU("com.facebook.messaging.threadcapabilities.graphql.plugins.ThreadCapabilitiesGraphQLKillswitch");
                                                                if (boolBZU4 != null) {
                                                                    zBooleanValue2 = boolBZU4.booleanValue();
                                                                } else {
                                                                    int i9 = C1Y5.A00;
                                                                    int i10 = C2AY.A00;
                                                                    if (i10 != i9 || (bool2 = C2AY.A01) == null) {
                                                                        if (C2AY.A01 == null || i10 != i9) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A03("messaging.threadcapabilities.graphql.ThreadCapabilitiesGraphQLKillswitch");
                                                                            try {
                                                                                try {
                                                                                    C272118f.A01(68236);
                                                                                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                                                                    C24750yX.A0C(contextA00);
                                                                                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                                                    FbUserSession fbUserSession3 = C19p.A07;
                                                                                    C2AY.A01 = Boolean.valueOf(C2AZ.A00(C1BN.A06(interfaceC90234Iy)));
                                                                                    C2AY.A00 = i9;
                                                                                } catch (Exception e5) {
                                                                                    throw e5;
                                                                                }
                                                                            } finally {
                                                                            }
                                                                        }
                                                                        zBooleanValue2 = C2AY.A01.booleanValue();
                                                                    } else {
                                                                        zBooleanValue2 = bool2.booleanValue();
                                                                    }
                                                                }
                                                                if (zBooleanValue2) {
                                                                    c37831kH.A02 = new ThreadCapabilitiesGraphQLInboxImplementation(c37831kH.A0A);
                                                                    obj3 = C1Y5.A02;
                                                                } else {
                                                                    obj3 = obj2;
                                                                }
                                                                c37831kH.A06 = obj3;
                                                                long j8 = c1ye.A00;
                                                                if (Systrace.A0F(j8)) {
                                                                    C0CT.A00(j8, -1763805368);
                                                                }
                                                            } catch (Exception e6) {
                                                                c37831kH.A06 = obj2;
                                                                throw e6;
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
                                                    if (c37831kH.A06 != obj2) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.threadcapabilities.graphql.inbox.ThreadCapabilitiesGraphQLInboxImplementation", "onThreadsUpdated");
                                                        final ThreadCapabilitiesGraphQLInboxImplementation threadCapabilitiesGraphQLInboxImplementation = c37831kH.A02;
                                                        C24750yX.A0G(immutableList, 0);
                                                        if (!C24750yX.areEqual(threadCapabilitiesGraphQLInboxImplementation.A00, immutableList) && !immutableList.isEmpty()) {
                                                            threadCapabilitiesGraphQLInboxImplementation.A00 = immutableList;
                                                            threadCapabilitiesGraphQLInboxImplementation.A02.A00.get();
                                                            long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622867569050806L);
                                                            if (jAxI != 0) {
                                                                threadCapabilitiesGraphQLInboxImplementation.A03.schedule(new Runnable() { // from class: X.3hl
                                                                    public static final String __redex_internal_original_name = "ThreadCapabilitiesGraphQLInboxImplementation$onThreadsUpdated$1";

                                                                    /* JADX WARN: Type inference failed for: r4v0, types: [X.4TO] */
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String string;
                                                                        boolean zContains;
                                                                        final C48163Mv1 c48163Mv1 = (C48163Mv1) AbstractC29061Hl.A06(threadCapabilitiesGraphQLInboxImplementation.A01, 131962);
                                                                        ImmutableList immutableList2 = immutableList;
                                                                        final ?? r4 = new Object() { // from class: X.4TO
                                                                        };
                                                                        C273418w.A0G(c48163Mv1.A03);
                                                                        FbUserSession fbUserSession4 = c48163Mv1.A01;
                                                                        if (C2AZ.A00(fbUserSession4)) {
                                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                            Iterator<E> it = immutableList2.iterator();
                                                                            while (it.hasNext()) {
                                                                                Object next = it.next();
                                                                                ThreadSummary threadSummary = (ThreadSummary) next;
                                                                                InterfaceC93464Zg interfaceC93464Zg = c48163Mv1.A04;
                                                                                ThreadKey threadKey2 = threadSummary.A0i;
                                                                                C24750yX.A0C(threadKey2);
                                                                                ThreadKeyCapabilitiesGraphQLState threadKeyCapabilitiesGraphQLState = (ThreadKeyCapabilitiesGraphQLState) ((C49615NrU) interfaceC93464Zg).A04.get(threadKey2);
                                                                                if (threadKeyCapabilitiesGraphQLState != null) {
                                                                                    long j9 = threadKeyCapabilitiesGraphQLState.A00;
                                                                                    if (Long.valueOf(j9) == null || j9 < System.currentTimeMillis()) {
                                                                                    }
                                                                                }
                                                                                Set set = c48163Mv1.A05;
                                                                                C24750yX.A0B(set);
                                                                                synchronized (set) {
                                                                                    zContains = set.contains(threadKey2);
                                                                                }
                                                                                if (!zContains && threadSummary.A1Y != null) {
                                                                                    arrayListA0t.add(next);
                                                                                }
                                                                            }
                                                                            ArrayList arrayListA0u = AnonymousClass001.A0u(AnonymousClass177.A1Q(arrayListA0t, 10));
                                                                            Iterator it2 = arrayListA0t.iterator();
                                                                            while (it2.hasNext()) {
                                                                                arrayListA0u.add(((ThreadSummary) it2.next()).A0i);
                                                                            }
                                                                            final Set setA0x2 = AbstractC12100Xa.A0x(arrayListA0u);
                                                                            int iA00 = C03S.A00(AnonymousClass177.A1Q(arrayListA0t, 10));
                                                                            if (iA00 < 16) {
                                                                                iA00 = 16;
                                                                            }
                                                                            LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
                                                                            Iterator it3 = arrayListA0t.iterator();
                                                                            while (it3.hasNext()) {
                                                                                ThreadSummary threadSummary2 = (ThreadSummary) it3.next();
                                                                                Long l = threadSummary2.A1Y;
                                                                                if (l == null || (string = l.toString()) == null) {
                                                                                    throw AnonymousClass001.A0O();
                                                                                }
                                                                                linkedHashMap.put(string, threadSummary2.A0i);
                                                                            }
                                                                            if (linkedHashMap.isEmpty()) {
                                                                                return;
                                                                            }
                                                                            Set set2 = c48163Mv1.A05;
                                                                            C24750yX.A0B(set2);
                                                                            synchronized (set2) {
                                                                                set2.addAll(setA0x2);
                                                                            }
                                                                            GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                                                                            C58472je c58472je = new C58472je(145);
                                                                            c58472je.A0B("thread_keys", AbstractC12100Xa.A0m(linkedHashMap.keySet()));
                                                                            c58472je.A0B("capability_names", C4V9.A00);
                                                                            graphQlQueryParamSet.A01(c58472je, "params");
                                                                            C1O9.A02(fbUserSession4).ASc(new InterfaceC50456OTm() { // from class: X.4WQ
                                                                                @Override // p000X.InterfaceC50456OTm
                                                                                public final void BUl(Throwable th) {
                                                                                    th.getMessage();
                                                                                    C48163Mv1.A00(c48163Mv1, setA0x2);
                                                                                }
                                                                            }, new C49377Nn1(c48163Mv1, r4, linkedHashMap, setA0x2), C18O.A0F(graphQlQueryParamSet, new C84783ws(C91694Pu.class, null, "MessagingThreadCapabilitiesQuery", null, "fbandroid", null, -1682355270, 0, 4023129871L, 4023129871L, false, true)), C273418w.A0E(c48163Mv1.A02));
                                                                        }
                                                                    }
                                                                }, jAxI, TimeUnit.MILLISECONDS);
                                                            }
                                                        }
                                                        long j9 = c1ye.A00;
                                                        if (Systrace.A0F(j9)) {
                                                            C0CT.A00(j9, 820237276);
                                                        }
                                                    }
                                                    return;
                                                } catch (Exception e7) {
                                                    c37831kH.A04 = obj2;
                                                    throw e7;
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
                                        }
                                    } catch (Exception e8) {
                                        c37831kH.A07 = obj2;
                                        throw e8;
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
                            } else {
                                if (c37831kH.A07 != obj2) {
                                }
                                if (C37831kH.A00(c37831kH)) {
                                }
                                if (c37831kH.A04 == null) {
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Exception e9) {
                        c37831kH.A05 = C1Y5.A03;
                        throw e9;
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
                obj = c37831kH.A05;
                obj2 = C1Y5.A03;
                if (obj != obj2) {
                }
                if (c37831kH.A07 != null) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    public void A01(String str) {
        C37831kH c37831kH = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c37831kH.A0C;
        c1ye.A05("messaging.threadlist.listobserver.ThreadListObserverInterfaceSpec", "onThreadListLoadFailed");
        try {
            if (C37831kH.A00(c37831kH)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.core.logging.inbox.BusinessInboxThreadListLoggingImplementation", "onThreadListLoadFailed");
                try {
                    try {
                        BusinessInboxThreadListLoggingImplementation businessInboxThreadListLoggingImplementation = c37831kH.A01;
                        ((C51662Qn) C273418w.A0D(businessInboxThreadListLoggingImplementation.A01)).A00(businessInboxThreadListLoggingImplementation.A00, str);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
