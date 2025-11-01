package p000X;

import android.util.Pair;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import java.io.DataInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.15B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C15B {
    public int A00;
    public C255211o A01;
    public AnonymousClass145 A02;
    public DataInputStream A03;
    public boolean A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x04bb A[Catch: all -> 0x059e, TRY_ENTER, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x04e0 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04fd A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0509 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0513 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x051d A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0527 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0531 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x053b A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0545 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x054b A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0553 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0568 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0188 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01bd A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e0 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0245 A[Catch: all -> 0x059e, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0034, B:11:0x0044, B:12:0x0074, B:36:0x0176, B:37:0x0182, B:125:0x04bb, B:155:0x059d, B:133:0x04f3, B:134:0x04fa, B:135:0x04fd, B:136:0x0509, B:145:0x055a, B:147:0x0568, B:150:0x0578, B:137:0x0513, B:138:0x051d, B:139:0x0527, B:140:0x0531, B:141:0x053b, B:142:0x0545, B:143:0x054b, B:144:0x0553, B:39:0x0188, B:41:0x018e, B:42:0x01ac, B:43:0x01bd, B:45:0x01c3, B:46:0x01cf, B:47:0x01e0, B:49:0x01e6, B:50:0x020f, B:54:0x0225, B:55:0x023f, B:56:0x0245, B:58:0x0269, B:61:0x02a4, B:63:0x02a8, B:64:0x02c0, B:66:0x02d6, B:68:0x02dc, B:69:0x02e8, B:71:0x02f8, B:72:0x02fc, B:74:0x0302, B:75:0x0310, B:79:0x034e, B:83:0x0365, B:87:0x037b, B:91:0x039d, B:97:0x03bd, B:98:0x03d7, B:100:0x03e9, B:104:0x0405, B:105:0x0409, B:114:0x0422, B:118:0x047c, B:119:0x047f, B:121:0x0483, B:122:0x049b, B:107:0x040e, B:108:0x0411, B:109:0x0414, B:110:0x0417, B:111:0x041a, B:112:0x041d, B:113:0x0420, B:103:0x03fd, B:94:0x03b3, B:90:0x0395, B:86:0x0373, B:82:0x035d, B:78:0x0346, B:126:0x04e0, B:130:0x04ea, B:132:0x04ee, B:16:0x007d, B:18:0x0099, B:20:0x00a5, B:22:0x00ab, B:23:0x00b7, B:25:0x00bb, B:26:0x00c8, B:28:0x00d5, B:29:0x00eb, B:30:0x00fc, B:32:0x011e, B:34:0x015e, B:154:0x0594, B:153:0x058e), top: B:163:0x0003 }] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r11v1, types: [X.14f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.14m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v4, types: [X.14w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r3v10, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v37, types: [X.150, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v40, types: [X.14y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v42, types: [X.153, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v9, types: [byte[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized C261814c A00() {
        int i;
        C262514j c262514j;
        int unsignedByte;
        C262514j c262514j2;
        EnumC262814n enumC262814n;
        ?? A01;
        String str;
        String str2;
        C262414i c262414i;
        int i2;
        Byte bValueOf;
        EnumC24480xt enumC24480xt;
        String str3;
        C262314h c262314h;
        EnumC262814n enumC262814n2;
        C261814c anonymousClass151;
        String str4;
        String strA01;
        if (!AnonymousClass001.A1S(this.A03)) {
            throw new IllegalArgumentException();
        }
        DataInputStream dataInputStream = this.A03;
        int unsignedByte2 = dataInputStream.readUnsignedByte();
        EnumC262814n enumC262814n3 = (EnumC262814n) EnumC262814n.A00.get(Integer.valueOf(unsignedByte2 >> 4));
        int i3 = 0;
        boolean zA1P = AnonymousClass001.A1P(unsignedByte2 & 8, 8);
        int i4 = (unsignedByte2 & 6) >> 1;
        boolean zA1N = AnonymousClass001.A1N(unsignedByte2 & 1);
        int i5 = 1;
        int i6 = 1;
        while (true) {
            int unsignedByte3 = dataInputStream.readUnsignedByte();
            i = ((unsignedByte3 & StringTreeSet.OFFSET_BASE_ENCODING) * i5) + i3;
            i5 *= 128;
            i6++;
            if ((unsignedByte3 & 128) == 0) {
                break;
            }
            i3 = i;
        }
        C262614k c262614k = new C262614k();
        c262614k.A02 = enumC262814n3;
        c262614k.A03 = zA1P;
        c262614k.A00 = i4;
        c262614k.A04 = zA1N;
        c262614k.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Pair pair = new Pair(c262614k, Integer.valueOf(i6 + i));
        C262614k c262614k2 = (C262614k) pair.first;
        int i7 = c262614k2.A01;
        C255211o c255211o = this.A01;
        boolean z = this.A04;
        DataInputStream dataInputStream2 = this.A03;
        switch (c262614k2.A02) {
            case CONNECT:
                int unsignedByte4 = dataInputStream2.readUnsignedByte() | (dataInputStream2.readUnsignedByte() << 8);
                byte[] bArr = new byte[unsignedByte4];
                dataInputStream2.readFully(bArr);
                int i8 = (i7 - 2) - unsignedByte4;
                if (!"MQIsdp".equals(new String(bArr, "UTF-8"))) {
                    dataInputStream2.close();
                    throw AnonymousClass001.A0H("Invalid input - missing header");
                }
                byte b = dataInputStream2.readByte();
                int unsignedByte5 = dataInputStream2.readUnsignedByte();
                i7 = (i8 - 2) - 2;
                int unsignedByte6 = dataInputStream2.readUnsignedByte() | (dataInputStream2.readUnsignedByte() << 8);
                boolean zA1P2 = AnonymousClass001.A1P(unsignedByte5 & 128, 128);
                boolean zA1P3 = AnonymousClass001.A1P(unsignedByte5 & 64, 64);
                boolean zA1P4 = AnonymousClass001.A1P(unsignedByte5 & 4, 4);
                boolean zA1P5 = AnonymousClass001.A1P(unsignedByte5 & 32, 32);
                int i9 = (unsignedByte5 & 24) >> 3;
                boolean zA1P6 = AnonymousClass001.A1P(unsignedByte5 & 2, 2);
                C262514j c262514j3 = new C262514j();
                c262514j3.A01 = b;
                c262514j3.A05 = zA1P2;
                c262514j3.A04 = zA1P3;
                c262514j3.A06 = zA1P4;
                c262514j3.A07 = zA1P5;
                c262514j3.A02 = i9;
                c262514j3.A03 = zA1P6;
                c262514j3.A00 = unsignedByte6;
                c262514j = c262514j3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c262514j2 = c262514j;
                int i10 = this.A00;
                ?? r10 = this.A03;
                enumC262814n = c262614k2.A02;
                switch (enumC262814n) {
                    case null:
                        C262514j c262514j4 = c262514j2;
                        int unsignedByte7 = r10.readUnsignedByte() | (r10.readUnsignedByte() << 8);
                        byte[] bArr2 = new byte[unsignedByte7];
                        r10.readFully(bArr2);
                        i7 = (i7 - 2) - unsignedByte7;
                        String str5 = new String(bArr2, "UTF-8");
                        String str6 = null;
                        if (c262514j4.A06) {
                            int unsignedByte8 = r10.readUnsignedByte() | (r10.readUnsignedByte() << 8);
                            byte[] bArr3 = new byte[unsignedByte8];
                            r10.readFully(bArr3);
                            int i11 = (i7 - 2) - unsignedByte8;
                            str = new String(bArr3, "UTF-8");
                            int unsignedByte9 = r10.readUnsignedByte() | (r10.readUnsignedByte() << 8);
                            byte[] bArr4 = new byte[unsignedByte9];
                            r10.readFully(bArr4);
                            i7 = (i11 - 2) - unsignedByte9;
                            str2 = new String(bArr4, "UTF-8");
                        } else {
                            str = null;
                            str2 = null;
                        }
                        if (i7 > 0) {
                            if (c262514j4.A05) {
                                int unsignedByte10 = r10.readUnsignedByte() | (r10.readUnsignedByte() << 8);
                                byte[] bArr5 = new byte[unsignedByte10];
                                r10.readFully(bArr5);
                                i7 = (i7 - 2) - unsignedByte10;
                                try {
                                    JSONObject jSONObject = new JSONObject(new String(bArr5, "UTF-8"));
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AbstractC261714b.A00(C0RG.A06));
                                    if (jSONArrayOptJSONArray != null) {
                                        for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                                            arrayListA0t.add(jSONArrayOptJSONArray.getString(i12));
                                        }
                                    }
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbstractC261714b.A00(C0RG.A0J));
                                    if (jSONObjectOptJSONObject != null) {
                                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                        while (itKeys.hasNext()) {
                                            String strA0h = AnonymousClass001.A0h(itKeys);
                                            mapA0w.put(strA0h, jSONObjectOptJSONObject.getString(strA0h));
                                        }
                                    }
                                    Long lA00 = C262414i.A00(C0RG.A00, jSONObject);
                                    String strA012 = C262414i.A01(C0RG.A0C, jSONObject);
                                    Long lA002 = C262414i.A00(C0RG.A0N, jSONObject);
                                    Long lA003 = C262414i.A00(C0RG.A05, jSONObject);
                                    Integer numValueOf = Integer.valueOf(jSONObject.optInt(AbstractC261714b.A00(C0RG.A03), -1));
                                    String strA00 = AbstractC261714b.A00(C0RG.A04);
                                    Integer numValueOf2 = !jSONObject.has(strA00) ? null : Integer.valueOf(jSONObject.optInt(strA00));
                                    String strA002 = AbstractC261714b.A00(C0RG.A15);
                                    Boolean boolValueOf = !jSONObject.has(strA002) ? null : Boolean.valueOf(jSONObject.optBoolean(strA002));
                                    String strA003 = AbstractC261714b.A00(C0RG.A0u);
                                    Boolean boolValueOf2 = !jSONObject.has(strA003) ? null : Boolean.valueOf(jSONObject.optBoolean(strA003));
                                    String strA013 = C262414i.A01(C0RG.A1O, jSONObject);
                                    String strA014 = C262414i.A01(C0RG.A02, jSONObject);
                                    String strA004 = AbstractC261714b.A00(C0RG.A1G);
                                    Boolean boolValueOf3 = !jSONObject.has(strA004) ? null : Boolean.valueOf(jSONObject.optBoolean(strA004));
                                    Long lA004 = C262414i.A00(C0RG.A0Y, jSONObject);
                                    String strA015 = C262414i.A01(C0RG.A0j, jSONObject);
                                    if ("jz".equals(strA015)) {
                                        i2 = 1;
                                    } else {
                                        i2 = 0;
                                        if ("jzo".equals(strA015)) {
                                            i2 = 2;
                                        }
                                    }
                                    String strA016 = C262414i.A01(C0RG.A07, jSONObject);
                                    String strA017 = C262414i.A01(C0RG.A08, jSONObject);
                                    String strA018 = C262414i.A01(C0RG.A0B, jSONObject);
                                    String strA019 = C262414i.A01(C0RG.A0A, jSONObject);
                                    try {
                                        bValueOf = Byte.valueOf(Byte.parseByte(jSONObject.optString(AbstractC261714b.A00(C0RG.A0I))));
                                    } catch (Exception unused) {
                                        bValueOf = null;
                                    }
                                    Long lA005 = C262414i.A00(C0RG.A0H, jSONObject);
                                    String strA005 = AbstractC261714b.A00(C0RG.A0K);
                                    switch ((!jSONObject.has(strA005) ? null : Integer.valueOf(jSONObject.optInt(strA005))).intValue()) {
                                        case 1:
                                            enumC24480xt = EnumC24480xt.DEFAULT;
                                            break;
                                        case 2:
                                            enumC24480xt = EnumC24480xt.G2;
                                            break;
                                        case 3:
                                            enumC24480xt = EnumC24480xt.G3;
                                            break;
                                        case 4:
                                            enumC24480xt = EnumC24480xt.G4;
                                            break;
                                        case 5:
                                            enumC24480xt = EnumC24480xt.G5;
                                            break;
                                        case 6:
                                            enumC24480xt = EnumC24480xt.LTE;
                                            break;
                                        case 7:
                                            enumC24480xt = EnumC24480xt.WIFI;
                                            break;
                                        default:
                                            enumC24480xt = null;
                                            break;
                                    }
                                    c262414i = new C262414i();
                                    c262414i.A0C = lA00;
                                    c262414i.A0J = strA012;
                                    c262414i.A08 = lA002;
                                    c262414i.A0B = lA003;
                                    c262414i.A07 = numValueOf;
                                    c262414i.A06 = numValueOf2;
                                    c262414i.A02 = boolValueOf;
                                    c262414i.A04 = boolValueOf2;
                                    c262414i.A0H = strA013;
                                    c262414i.A0I = strA014;
                                    c262414i.A03 = boolValueOf3;
                                    c262414i.A0A = lA004;
                                    c262414i.A00 = i2;
                                    c262414i.A0E = strA016;
                                    c262414i.A0D = strA017;
                                    c262414i.A0K = arrayListA0t;
                                    c262414i.A0F = strA018;
                                    c262414i.A0G = strA019;
                                    c262414i.A05 = bValueOf;
                                    c262414i.A0L = mapA0w;
                                    c262414i.A09 = lA005;
                                    c262414i.A01 = enumC24480xt;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } catch (JSONException unused2) {
                                    c262414i = null;
                                }
                            } else {
                                c262414i = null;
                            }
                            if (c262514j4.A04) {
                                int unsignedByte11 = r10.readUnsignedByte() | (r10.readUnsignedByte() << 8);
                                byte[] bArr6 = new byte[unsignedByte11];
                                r10.readFully(bArr6);
                                i7 = (i7 - 2) - unsignedByte11;
                                str6 = new String(bArr6, "UTF-8");
                            }
                        } else {
                            c262414i = null;
                        }
                        List listEmptyList = Collections.emptyList();
                        C262314h c262314h2 = new C262314h();
                        c262314h2.A01 = str5;
                        c262314h2.A05 = str;
                        c262314h2.A04 = str2;
                        c262314h2.A00 = c262414i;
                        c262314h2.A02 = str6;
                        c262314h2.A06 = listEmptyList;
                        c262314h = c262314h2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A01 = c262314h;
                        if (i7 != 0) {
                            c255211o.A0H("mqtt_invalid_message", C10W.A01("message_type", enumC262814n.name(), "message_size", Integer.toString(c262614k2.A01)));
                            throw AnonymousClass001.A0H("Unexpected bytes remaining in payload");
                        }
                        enumC262814n2 = c262614k2.A02;
                        switch (enumC262814n2) {
                            case null:
                                anonymousClass151 = new C262214g(c262614k2, c262514j2, (C262314h) A01);
                                break;
                            case 1:
                                anonymousClass151 = new C261914d(c262614k2, (C262114f) c262514j2, (C262014e) A01);
                                break;
                            case 2:
                                anonymousClass151 = new C263614v(c262614k2, (C263714w) c262514j2, (byte[]) A01);
                                break;
                            case 3:
                                anonymousClass151 = new C263514u(c262614k2, (C262714m) c262514j2, null);
                                break;
                            case 4:
                            case 5:
                            case 6:
                            default:
                                throw AbstractC10760Rg.A04("Unknown message type: ", enumC262814n2.toString());
                            case 7:
                                anonymousClass151 = new C264014z(c262614k2, (C262714m) c262514j2, (AnonymousClass150) A01);
                                break;
                            case 8:
                                anonymousClass151 = new C263814x(c262614k2, (C262714m) c262514j2, (C263914y) A01);
                                break;
                            case 9:
                                anonymousClass151 = new AnonymousClass152(c262614k2, (C262714m) c262514j2, (AnonymousClass153) A01);
                                break;
                            case 10:
                                anonymousClass151 = new AnonymousClass151(c262614k2, (C262714m) c262514j2, null);
                                break;
                            case 11:
                            case 12:
                            case 13:
                                anonymousClass151 = new C261814c(c262614k2, null, null);
                                break;
                        }
                        String strName = anonymousClass151.A00.A02.name();
                        str4 = "";
                        if ((anonymousClass151 instanceof C263614v) && (strA01 = C0C5.A01((str4 = ((C263714w) ((C263614v) anonymousClass151).A02).A01))) != null) {
                            str4 = strA01;
                        }
                        AnonymousClass145 anonymousClass145 = this.A02;
                        anonymousClass145.A00(AnonymousClass001.A02(pair.second));
                        anonymousClass145.A03(strName, str4, AnonymousClass001.A02(pair.second));
                        break;
                    case 1:
                        if (i7 > 0) {
                            int unsignedByte12 = r10.readUnsignedByte() | (r10.readUnsignedByte() << 8);
                            byte[] bArr7 = new byte[unsignedByte12];
                            r10.readFully(bArr7);
                            i7 = (i7 - 2) - unsignedByte12;
                            str3 = new String(bArr7, "UTF-8");
                        } else {
                            str3 = null;
                        }
                        A01 = C262014e.A00(str3);
                        if (i7 != 0) {
                        }
                        enumC262814n2 = c262614k2.A02;
                        switch (enumC262814n2) {
                        }
                        String strName2 = anonymousClass151.A00.A02.name();
                        str4 = "";
                        if (anonymousClass151 instanceof C263614v) {
                            str4 = strA01;
                            break;
                        }
                        AnonymousClass145 anonymousClass1452 = this.A02;
                        anonymousClass1452.A00(AnonymousClass001.A02(pair.second));
                        anonymousClass1452.A03(strName2, str4, AnonymousClass001.A02(pair.second));
                        break;
                    case 2:
                        A01 = new byte[i7];
                        r10.readFully(A01);
                        if (1 == i10 || (2 == i10 && !c262614k2.A04)) {
                            A01 = AbstractC12580aL.A01(A01, 0, i7);
                        }
                        enumC262814n2 = c262614k2.A02;
                        switch (enumC262814n2) {
                        }
                        String strName22 = anonymousClass151.A00.A02.name();
                        str4 = "";
                        if (anonymousClass151 instanceof C263614v) {
                        }
                        AnonymousClass145 anonymousClass14522 = this.A02;
                        anonymousClass14522.A00(AnonymousClass001.A02(pair.second));
                        anonymousClass14522.A03(strName22, str4, AnonymousClass001.A02(pair.second));
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    default:
                        A01 = 0;
                        if (i7 != 0) {
                        }
                        enumC262814n2 = c262614k2.A02;
                        switch (enumC262814n2) {
                        }
                        String strName222 = anonymousClass151.A00.A02.name();
                        str4 = "";
                        if (anonymousClass151 instanceof C263614v) {
                        }
                        AnonymousClass145 anonymousClass145222 = this.A02;
                        anonymousClass145222.A00(AnonymousClass001.A02(pair.second));
                        anonymousClass145222.A03(strName222, str4, AnonymousClass001.A02(pair.second));
                        break;
                    case 7:
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        while (i7 > 0) {
                            int unsignedByte13 = r10.readUnsignedByte() | (r10.readUnsignedByte() << 8);
                            byte[] bArr8 = new byte[unsignedByte13];
                            r10.readFully(bArr8);
                            i7 = ((i7 - 2) - unsignedByte13) - 1;
                            arrayListA0t2.add(new SubscribeTopic(new String(bArr8, "UTF-8"), r10.readUnsignedByte()));
                        }
                        ?? anonymousClass150 = new AnonymousClass150();
                        anonymousClass150.A00 = Collections.unmodifiableList(AnonymousClass001.A0v(arrayListA0t2));
                        c262314h = anonymousClass150;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A01 = c262314h;
                        if (i7 != 0) {
                        }
                        enumC262814n2 = c262614k2.A02;
                        switch (enumC262814n2) {
                        }
                        String strName2222 = anonymousClass151.A00.A02.name();
                        str4 = "";
                        if (anonymousClass151 instanceof C263614v) {
                        }
                        AnonymousClass145 anonymousClass1452222 = this.A02;
                        anonymousClass1452222.A00(AnonymousClass001.A02(pair.second));
                        anonymousClass1452222.A03(strName2222, str4, AnonymousClass001.A02(pair.second));
                        break;
                    case 8:
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        while (i7 > 0) {
                            i7--;
                            AnonymousClass001.A1J(arrayListA0t3, r10.readUnsignedByte() & (-4));
                        }
                        ?? c263914y = new C263914y();
                        c263914y.A00 = Collections.unmodifiableList(AnonymousClass001.A0v(arrayListA0t3));
                        c262314h = c263914y;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A01 = c262314h;
                        if (i7 != 0) {
                        }
                        enumC262814n2 = c262614k2.A02;
                        switch (enumC262814n2) {
                        }
                        String strName22222 = anonymousClass151.A00.A02.name();
                        str4 = "";
                        if (anonymousClass151 instanceof C263614v) {
                        }
                        AnonymousClass145 anonymousClass14522222 = this.A02;
                        anonymousClass14522222.A00(AnonymousClass001.A02(pair.second));
                        anonymousClass14522222.A03(strName22222, str4, AnonymousClass001.A02(pair.second));
                        break;
                    case 9:
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        while (i7 > 0) {
                            int unsignedByte14 = r10.readUnsignedByte() | (r10.readUnsignedByte() << 8);
                            byte[] bArr9 = new byte[unsignedByte14];
                            r10.readFully(bArr9);
                            i7 = (i7 - 2) - unsignedByte14;
                            arrayListA0t4.add(new String(bArr9, "UTF-8"));
                        }
                        ?? anonymousClass153 = new AnonymousClass153();
                        anonymousClass153.A00 = Collections.unmodifiableList(AnonymousClass001.A0v(arrayListA0t4));
                        c262314h = anonymousClass153;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A01 = c262314h;
                        if (i7 != 0) {
                        }
                        enumC262814n2 = c262614k2.A02;
                        switch (enumC262814n2) {
                        }
                        String strName222222 = anonymousClass151.A00.A02.name();
                        str4 = "";
                        if (anonymousClass151 instanceof C263614v) {
                        }
                        AnonymousClass145 anonymousClass145222222 = this.A02;
                        anonymousClass145222222.A00(AnonymousClass001.A02(pair.second));
                        anonymousClass145222222.A03(strName222222, str4, AnonymousClass001.A02(pair.second));
                        break;
                }
            case CONNACK:
                dataInputStream2.readUnsignedByte();
                byte b2 = dataInputStream2.readByte();
                i7 -= 2;
                ?? c262114f = new C262114f();
                c262114f.A00 = b2;
                c262514j = c262114f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c262514j2 = c262514j;
                int i102 = this.A00;
                ?? r102 = this.A03;
                enumC262814n = c262614k2.A02;
                switch (enumC262814n) {
                }
            case PUBLISH:
                int unsignedByte15 = dataInputStream2.readUnsignedByte() | (dataInputStream2.readUnsignedByte() << 8);
                byte[] bArr10 = new byte[unsignedByte15];
                dataInputStream2.readFully(bArr10);
                i7 = (i7 - 2) - unsignedByte15;
                String str7 = new String(bArr10, "UTF-8");
                if (z) {
                    AnonymousClass156 anonymousClass156A00 = AnonymousClass155.A00(str7);
                    String str8 = anonymousClass156A00.A02;
                    if (!str8.isEmpty() && anonymousClass156A00.A00()) {
                        str7 = str8;
                        c255211o.A0D(anonymousClass156A00.A03, anonymousClass156A00.A01, anonymousClass156A00.A00);
                    }
                }
                if (c262614k2.A00 > 0) {
                    i7 -= 2;
                    unsignedByte = dataInputStream2.readUnsignedByte() | (dataInputStream2.readUnsignedByte() << 8);
                } else {
                    unsignedByte = -1;
                }
                ?? c263714w = new C263714w();
                c263714w.A01 = str7;
                c263714w.A00 = unsignedByte;
                c262514j = c263714w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c262514j2 = c262514j;
                int i1022 = this.A00;
                ?? r1022 = this.A03;
                enumC262814n = c262614k2.A02;
                switch (enumC262814n) {
                }
            case PUBACK:
            case SUBSCRIBE:
            case SUBACK:
            case UNSUBSCRIBE:
            case UNSUBACK:
                i7 -= 2;
                int unsignedByte16 = dataInputStream2.readUnsignedByte() | (dataInputStream2.readUnsignedByte() << 8);
                ?? c262714m = new C262714m();
                c262714m.A00 = unsignedByte16;
                c262514j = c262714m;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c262514j2 = c262514j;
                int i10222 = this.A00;
                ?? r10222 = this.A03;
                enumC262814n = c262614k2.A02;
                switch (enumC262814n) {
                }
            case PUBREC:
            case PUBREL:
            case PUBCOMP:
            default:
                c262514j2 = 0;
                int i102222 = this.A00;
                ?? r102222 = this.A03;
                enumC262814n = c262614k2.A02;
                switch (enumC262814n) {
                }
        }
        return anonymousClass151;
    }
}
