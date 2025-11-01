package p000X;

import android.graphics.Rect;
import com.facebook.rtc.views.omnigrid.GridItemType;
import com.facebook.rtc.views.omnigrid.GridLayoutConfigForLayoutInput;
import com.facebook.rtc.views.omnigrid.GridLayoutInput;
import com.facebook.rtc.views.omnigrid.GridLayoutInputItem;
import com.facebook.rtc.views.omnigrid.GridSelfViewLocation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.9ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203779ly {
    /* JADX WARN: Removed duplicated region for block: B:100:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0183 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0196 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01aa A[Catch: all -> 0x02f4, LOOP:3: B:111:0x01a4->B:113:0x01aa, LOOP_END, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e6 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f5 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0222 A[Catch: all -> 0x02f4, TRY_ENTER, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02b9 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fc A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010e A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012d A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0140 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014b A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0178 A[Catch: all -> 0x02f4, TryCatch #0 {all -> 0x02f4, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001a, B:8:0x001c, B:9:0x0028, B:11:0x002e, B:13:0x003b, B:16:0x0044, B:18:0x004d, B:20:0x0051, B:21:0x0057, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:37:0x009b, B:39:0x00a1, B:52:0x00c7, B:53:0x00c9, B:66:0x00ec, B:68:0x00f0, B:69:0x00f4, B:71:0x00fc, B:73:0x0102, B:74:0x0108, B:76:0x010e, B:78:0x011b, B:79:0x0127, B:81:0x012d, B:83:0x013a, B:95:0x0161, B:97:0x0178, B:99:0x017c, B:103:0x0183, B:114:0x01d8, B:109:0x0196, B:110:0x0198, B:111:0x01a4, B:113:0x01aa, B:120:0x01ea, B:122:0x01f5, B:160:0x02ca, B:157:0x02b9, B:159:0x02bd, B:129:0x0222, B:131:0x0230, B:132:0x023e, B:134:0x0244, B:138:0x025c, B:139:0x0260, B:141:0x026a, B:142:0x0278, B:144:0x027e, B:150:0x0299, B:151:0x029d, B:153:0x02a3, B:155:0x02ad, B:118:0x01e3, B:119:0x01e6, B:107:0x0192, B:85:0x0140, B:86:0x0145, B:88:0x014b, B:90:0x0157, B:163:0x02e5, B:166:0x02f3, B:165:0x02ed, B:59:0x00d3, B:61:0x00de, B:64:0x00e7, B:63:0x00e4, B:65:0x00e9, B:42:0x00a8, B:43:0x00ac, B:45:0x00b2, B:36:0x0097, B:32:0x0074, B:35:0x0092), top: B:170:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C8H8 A00(GridLayoutInput gridLayoutInput) {
        C9HU c9hu;
        Object obj;
        Integer num;
        C9HU c9hu2;
        int i;
        Integer num2;
        boolean zA1W;
        Integer num3;
        int i2;
        int iIntValue;
        List list;
        Iterator it;
        boolean z;
        int iFloatValue;
        List list2;
        Iterator it2;
        int i3;
        Iterator it3;
        Object next;
        GridLayoutInputItem gridLayoutInputItem;
        Object obj2;
        C9HU c9hu3;
        Integer num4;
        Integer num5;
        int i4;
        Iterator it4;
        C189998xD c189998xD;
        ArrayList arrayListA0t;
        C51033Oir c51033Oir;
        int iIntValue2;
        Integer num6;
        Integer num7;
        C02M.A05("computeChicletLayout", 666114749);
        try {
            int i5 = gridLayoutInput.height;
            GridLayoutConfigForLayoutInput gridLayoutConfigForLayoutInput = gridLayoutInput.config;
            Object obj3 = gridLayoutConfigForLayoutInput.layoutExtras;
            if (obj3 instanceof C9HU) {
                c9hu = (C9HU) obj3;
                Float f = c9hu != null ? c9hu.A01 : null;
                int iIntValue3 = 0;
                List list3 = gridLayoutInput.items;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj4 : list3) {
                    if (((GridLayoutInputItem) obj4).itemType != GridItemType.OTHER) {
                        arrayListA0t2.add(obj4);
                    }
                }
                int i6 = gridLayoutInput.width;
                obj = gridLayoutConfigForLayoutInput.layoutExtras;
                num = null;
                if (!(obj instanceof C9HU)) {
                    c9hu2 = (C9HU) obj;
                    if (c9hu2 != null) {
                        i = c9hu2.A00;
                        num2 = c9hu2.A02;
                        num = c9hu2.A04;
                    }
                    Integer num8 = C0RG.A00;
                    zA1W = C18O.A1W(num2, num8);
                    num3 = C0RG.A01;
                    if (num != num3 || (num7 = c9hu2.A03) == null) {
                        int iMax = Math.max(3, Math.min(i, arrayListA0t2.size()));
                        i2 = (i6 - ((gridLayoutConfigForLayoutInput.leftPadding + gridLayoutConfigForLayoutInput.rightPadding) + ((iMax - 1) * gridLayoutConfigForLayoutInput.horizontalSpacing))) / iMax;
                        iIntValue = !zA1W ? i2 : (i2 * 5) / 3;
                    } else {
                        iIntValue = num7.intValue();
                        i2 = zA1W ? iIntValue : (iIntValue * 3) / 5;
                    }
                    list = gridLayoutInput.items;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (((GridLayoutInputItem) it.next()).itemType == GridItemType.OTHER) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    boolean z2 = (c9hu != null ? c9hu.A04 : null) == C0RG.A0C;
                    if (c9hu != null && (num6 = c9hu.A06) != null) {
                        iFloatValue = num6.intValue();
                    } else if (f == null) {
                        iFloatValue = (int) (f.floatValue() * (i5 - iIntValue));
                    } else if (z || z2) {
                        int i7 = i5 - gridLayoutConfigForLayoutInput.bottomPadding;
                        iFloatValue = i7 - iIntValue;
                    } else {
                        iFloatValue = gridLayoutConfigForLayoutInput.topPadding;
                    }
                    list2 = gridLayoutInput.items;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        it2 = list2.iterator();
                        i3 = 0;
                        while (it2.hasNext()) {
                            if (((GridLayoutInputItem) it2.next()).itemType == GridItemType.OTHER && (i3 = i3 + 1) < 0) {
                                AbstractC16250gj.A1K();
                                throw C0RU.createAndThrow();
                            }
                        }
                        if (i3 > 1) {
                            throw AnonymousClass001.A0P("Only one GridItemType.OTHER item type is supported!");
                        }
                    }
                    it3 = gridLayoutInput.items.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        if (((GridLayoutInputItem) next).itemType == GridItemType.OTHER) {
                            break;
                        }
                    }
                    gridLayoutInputItem = (GridLayoutInputItem) next;
                    List list4 = gridLayoutInput.items;
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    for (Object obj5 : list4) {
                        if (((GridLayoutInputItem) obj5).itemType != GridItemType.OTHER) {
                            arrayListA0t3.add(obj5);
                        }
                    }
                    int i8 = gridLayoutInput.width;
                    int i9 = gridLayoutInput.height;
                    GridLayoutConfigForLayoutInput gridLayoutConfigForLayoutInput2 = gridLayoutInput.config;
                    int size = arrayListA0t3.size();
                    int i10 = (i2 * size) + (gridLayoutConfigForLayoutInput2.horizontalSpacing * (size - 1));
                    obj2 = gridLayoutConfigForLayoutInput2.layoutExtras;
                    if (obj2 instanceof C9HU) {
                        c9hu3 = (C9HU) obj2;
                        num4 = c9hu3 != null ? c9hu3.A05 : null;
                        if (num4 == num3) {
                            if (c9hu3 == null || (num5 = c9hu3.A05) == null) {
                                i4 = gridLayoutConfigForLayoutInput2.leftPadding;
                            }
                            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t3);
                            it4 = arrayListA0t3.iterator();
                            while (it4.hasNext()) {
                                C189998xD c189998xD2 = new C189998xD(new C51033Oir(i4, iFloatValue, i4 + i2, iFloatValue + iIntValue), C0RG.A0j, num8, 0, ((GridLayoutInputItem) it4.next()).f3823id, false);
                                i4 += gridLayoutConfigForLayoutInput2.horizontalSpacing + i2;
                                arrayListA1R.add(c189998xD2);
                            }
                            arrayListA0t4.addAll(arrayListA1R);
                            int i11 = i4 + (gridLayoutConfigForLayoutInput2.rightPadding - gridLayoutConfigForLayoutInput2.horizontalSpacing);
                            if (gridLayoutInputItem != null) {
                                c189998xD = new C189998xD(new C51033Oir(0, 0, i8, iFloatValue - gridLayoutConfigForLayoutInput2.topPadding), C0RG.A0j, num8, 0, gridLayoutInputItem.f3823id, true);
                                arrayListA0t4.add(c189998xD);
                            } else {
                                c189998xD = null;
                            }
                            boolean zA1W2 = AbstractC165627oS.A1W(i11, i8);
                            if (gridLayoutInputItem != null) {
                                arrayListA0t = null;
                            } else {
                                List listA0m = AbstractC12100Xa.A0m(arrayListA0t4);
                                Iterator it5 = listA0m.iterator();
                                if (it5.hasNext()) {
                                    Integer numValueOf = Integer.valueOf(((C189998xD) it5.next()).A02.A03);
                                    while (it5.hasNext()) {
                                        Integer numValueOf2 = Integer.valueOf(((C189998xD) it5.next()).A02.A03);
                                        if (numValueOf.compareTo(numValueOf2) > 0) {
                                            numValueOf = numValueOf2;
                                        }
                                    }
                                    if (numValueOf != null) {
                                        iIntValue3 = numValueOf.intValue();
                                    }
                                }
                                Iterator it6 = listA0m.iterator();
                                if (it6.hasNext()) {
                                    Integer numValueOf3 = Integer.valueOf(((C189998xD) it6.next()).A02.A00);
                                    while (it6.hasNext()) {
                                        Integer numValueOf4 = Integer.valueOf(((C189998xD) it6.next()).A02.A00);
                                        if (numValueOf3.compareTo(numValueOf4) < 0) {
                                            numValueOf3 = numValueOf4;
                                        }
                                    }
                                    int iIntValue4 = numValueOf3 != null ? numValueOf3.intValue() : 0;
                                    arrayListA0t = AnonymousClass001.A0t();
                                    if (iIntValue3 > 0) {
                                        arrayListA0t.add(new C51033Oir(0, 0, i8, iIntValue3));
                                    }
                                    if (iIntValue4 < i9) {
                                        arrayListA0t.add(new C51033Oir(0, iIntValue4, i8, i9));
                                    }
                                }
                            }
                            C8H8 c8h8 = new C8H8((c189998xD == null || (c51033Oir = c189998xD.A02) == null) ? null : new Rect(c51033Oir.A01, c51033Oir.A03, c51033Oir.A02, c51033Oir.A00), GridSelfViewLocation.TOP_RIGHT, num8, num8, null, arrayListA0t4, arrayListA0t, i11, i9, zA1W2 ? 1 : 0, false);
                            C02M.A00(-1547354032);
                            return c8h8;
                        }
                        num5 = num8;
                        if ((i8 - gridLayoutConfigForLayoutInput2.leftPadding) - gridLayoutConfigForLayoutInput2.rightPadding > i10) {
                            num5 = num3;
                        }
                        iIntValue2 = num5.intValue();
                        if (iIntValue2 != 1) {
                            i4 = (i8 - i10) / 2;
                        } else if (iIntValue2 != 0 && iIntValue2 == 2) {
                            i4 = gridLayoutConfigForLayoutInput2.rightPadding;
                        }
                        ArrayList arrayListA0t42 = AnonymousClass001.A0t();
                        ArrayList arrayListA1R2 = AnonymousClass177.A1R(arrayListA0t3);
                        it4 = arrayListA0t3.iterator();
                        while (it4.hasNext()) {
                        }
                        arrayListA0t42.addAll(arrayListA1R2);
                        int i112 = i4 + (gridLayoutConfigForLayoutInput2.rightPadding - gridLayoutConfigForLayoutInput2.horizontalSpacing);
                        if (gridLayoutInputItem != null) {
                        }
                        boolean zA1W22 = AbstractC165627oS.A1W(i112, i8);
                        if (gridLayoutInputItem != null) {
                        }
                        C8H8 c8h82 = new C8H8((c189998xD == null || (c51033Oir = c189998xD.A02) == null) ? null : new Rect(c51033Oir.A01, c51033Oir.A03, c51033Oir.A02, c51033Oir.A00), GridSelfViewLocation.TOP_RIGHT, num8, num8, null, arrayListA0t42, arrayListA0t, i112, i9, zA1W22 ? 1 : 0, false);
                        C02M.A00(-1547354032);
                        return c8h82;
                    }
                    c9hu3 = null;
                    if (num4 == num3) {
                    }
                    iIntValue2 = num5.intValue();
                    if (iIntValue2 != 1) {
                    }
                    ArrayList arrayListA0t422 = AnonymousClass001.A0t();
                    ArrayList arrayListA1R22 = AnonymousClass177.A1R(arrayListA0t3);
                    it4 = arrayListA0t3.iterator();
                    while (it4.hasNext()) {
                    }
                    arrayListA0t422.addAll(arrayListA1R22);
                    int i1122 = i4 + (gridLayoutConfigForLayoutInput2.rightPadding - gridLayoutConfigForLayoutInput2.horizontalSpacing);
                    if (gridLayoutInputItem != null) {
                    }
                    boolean zA1W222 = AbstractC165627oS.A1W(i1122, i8);
                    if (gridLayoutInputItem != null) {
                    }
                    C8H8 c8h822 = new C8H8((c189998xD == null || (c51033Oir = c189998xD.A02) == null) ? null : new Rect(c51033Oir.A01, c51033Oir.A03, c51033Oir.A02, c51033Oir.A00), GridSelfViewLocation.TOP_RIGHT, num8, num8, null, arrayListA0t422, arrayListA0t, i1122, i9, zA1W222 ? 1 : 0, false);
                    C02M.A00(-1547354032);
                    return c8h822;
                }
                c9hu2 = null;
                i = 6;
                num2 = null;
                Integer num82 = C0RG.A00;
                zA1W = C18O.A1W(num2, num82);
                num3 = C0RG.A01;
                if (num != num3) {
                    int iMax2 = Math.max(3, Math.min(i, arrayListA0t2.size()));
                    i2 = (i6 - ((gridLayoutConfigForLayoutInput.leftPadding + gridLayoutConfigForLayoutInput.rightPadding) + ((iMax2 - 1) * gridLayoutConfigForLayoutInput.horizontalSpacing))) / iMax2;
                    if (!zA1W) {
                    }
                }
                list = gridLayoutInput.items;
                if (!(list instanceof Collection)) {
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    z = false;
                }
                if ((c9hu != null ? c9hu.A04 : null) == C0RG.A0C) {
                }
                if (c9hu != null) {
                    if (f == null) {
                    }
                }
                list2 = gridLayoutInput.items;
                if (!(list2 instanceof Collection)) {
                    it2 = list2.iterator();
                    i3 = 0;
                    while (it2.hasNext()) {
                    }
                    if (i3 > 1) {
                    }
                }
                it3 = gridLayoutInput.items.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                    }
                }
                gridLayoutInputItem = (GridLayoutInputItem) next;
                List list42 = gridLayoutInput.items;
                ArrayList arrayListA0t32 = AnonymousClass001.A0t();
                while (r6.hasNext()) {
                }
                int i82 = gridLayoutInput.width;
                int i92 = gridLayoutInput.height;
                GridLayoutConfigForLayoutInput gridLayoutConfigForLayoutInput22 = gridLayoutInput.config;
                int size2 = arrayListA0t32.size();
                int i102 = (i2 * size2) + (gridLayoutConfigForLayoutInput22.horizontalSpacing * (size2 - 1));
                obj2 = gridLayoutConfigForLayoutInput22.layoutExtras;
                if (obj2 instanceof C9HU) {
                }
                if (num4 == num3) {
                }
                iIntValue2 = num5.intValue();
                if (iIntValue2 != 1) {
                }
                ArrayList arrayListA0t4222 = AnonymousClass001.A0t();
                ArrayList arrayListA1R222 = AnonymousClass177.A1R(arrayListA0t32);
                it4 = arrayListA0t32.iterator();
                while (it4.hasNext()) {
                }
                arrayListA0t4222.addAll(arrayListA1R222);
                int i11222 = i4 + (gridLayoutConfigForLayoutInput22.rightPadding - gridLayoutConfigForLayoutInput22.horizontalSpacing);
                if (gridLayoutInputItem != null) {
                }
                boolean zA1W2222 = AbstractC165627oS.A1W(i11222, i82);
                if (gridLayoutInputItem != null) {
                }
                C8H8 c8h8222 = new C8H8((c189998xD == null || (c51033Oir = c189998xD.A02) == null) ? null : new Rect(c51033Oir.A01, c51033Oir.A03, c51033Oir.A02, c51033Oir.A00), GridSelfViewLocation.TOP_RIGHT, num82, num82, null, arrayListA0t4222, arrayListA0t, i11222, i92, zA1W2222 ? 1 : 0, false);
                C02M.A00(-1547354032);
                return c8h8222;
            }
            c9hu = null;
            int iIntValue32 = 0;
            List list32 = gridLayoutInput.items;
            ArrayList arrayListA0t22 = AnonymousClass001.A0t();
            while (r4.hasNext()) {
            }
            int i62 = gridLayoutInput.width;
            obj = gridLayoutConfigForLayoutInput.layoutExtras;
            num = null;
            if (!(obj instanceof C9HU)) {
            }
            i = 6;
            num2 = null;
            Integer num822 = C0RG.A00;
            zA1W = C18O.A1W(num2, num822);
            num3 = C0RG.A01;
            if (num != num3) {
            }
            list = gridLayoutInput.items;
            if (!(list instanceof Collection)) {
            }
            if ((c9hu != null ? c9hu.A04 : null) == C0RG.A0C) {
            }
            if (c9hu != null) {
            }
            list2 = gridLayoutInput.items;
            if (!(list2 instanceof Collection)) {
            }
            it3 = gridLayoutInput.items.iterator();
            while (true) {
                if (!it3.hasNext()) {
                }
            }
            gridLayoutInputItem = (GridLayoutInputItem) next;
            List list422 = gridLayoutInput.items;
            ArrayList arrayListA0t322 = AnonymousClass001.A0t();
            while (r6.hasNext()) {
            }
            int i822 = gridLayoutInput.width;
            int i922 = gridLayoutInput.height;
            GridLayoutConfigForLayoutInput gridLayoutConfigForLayoutInput222 = gridLayoutInput.config;
            int size22 = arrayListA0t322.size();
            int i1022 = (i2 * size22) + (gridLayoutConfigForLayoutInput222.horizontalSpacing * (size22 - 1));
            obj2 = gridLayoutConfigForLayoutInput222.layoutExtras;
            if (obj2 instanceof C9HU) {
            }
            if (num4 == num3) {
            }
            iIntValue2 = num5.intValue();
            if (iIntValue2 != 1) {
            }
            ArrayList arrayListA0t42222 = AnonymousClass001.A0t();
            ArrayList arrayListA1R2222 = AnonymousClass177.A1R(arrayListA0t322);
            it4 = arrayListA0t322.iterator();
            while (it4.hasNext()) {
            }
            arrayListA0t42222.addAll(arrayListA1R2222);
            int i112222 = i4 + (gridLayoutConfigForLayoutInput222.rightPadding - gridLayoutConfigForLayoutInput222.horizontalSpacing);
            if (gridLayoutInputItem != null) {
            }
            boolean zA1W22222 = AbstractC165627oS.A1W(i112222, i822);
            if (gridLayoutInputItem != null) {
            }
            C8H8 c8h82222 = new C8H8((c189998xD == null || (c51033Oir = c189998xD.A02) == null) ? null : new Rect(c51033Oir.A01, c51033Oir.A03, c51033Oir.A02, c51033Oir.A00), GridSelfViewLocation.TOP_RIGHT, num822, num822, null, arrayListA0t42222, arrayListA0t, i112222, i922, zA1W22222 ? 1 : 0, false);
            C02M.A00(-1547354032);
            return c8h82222;
        } catch (Throwable th) {
            C02M.A00(659715733);
            throw th;
        }
    }
}
