package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.message.detail.plugins.core.rowitemgrouping.DetailRowItemGrouping;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8gD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181388gD {
    public final C181368gB A00;

    public C181388gD(C181368gB c181368gB) {
        this.A00 = c181368gB;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b7 A[Catch: all -> 0x0252, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01bd A[Catch: all -> 0x0252, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0207 A[Catch: all -> 0x0252, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a A[Catch: all -> 0x0252, TRY_LEAVE, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092 A[Catch: all -> 0x0252, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098 A[Catch: all -> 0x0252, TRY_LEAVE, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0 A[Catch: all -> 0x0252, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6 A[Catch: all -> 0x0252, TRY_LEAVE, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010e A[Catch: all -> 0x0252, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0114 A[Catch: all -> 0x0252, TRY_LEAVE, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014f A[Catch: all -> 0x0252, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0155 A[Catch: all -> 0x0252, TRY_LEAVE, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0183 A[Catch: all -> 0x0252, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0189 A[Catch: all -> 0x0252, TRY_LEAVE, TryCatch #0 {all -> 0x0252, blocks: (B:3:0x0012, B:5:0x0018, B:17:0x0046, B:19:0x004e, B:124:0x01ea, B:141:0x022d, B:150:0x0249, B:151:0x024c, B:20:0x0054, B:22:0x005a, B:33:0x0084, B:35:0x008c, B:36:0x0092, B:38:0x0098, B:49:0x00c2, B:51:0x00ca, B:52:0x00d0, B:54:0x00d6, B:65:0x0100, B:67:0x0108, B:68:0x010e, B:70:0x0114, B:81:0x0141, B:83:0x0149, B:84:0x014f, B:86:0x0155, B:94:0x0175, B:96:0x017d, B:97:0x0183, B:99:0x0189, B:107:0x01a9, B:109:0x01b1, B:110:0x01b7, B:112:0x01bd, B:127:0x01f3, B:129:0x01fb, B:130:0x0201, B:132:0x0207, B:139:0x0225, B:144:0x0237, B:146:0x023f, B:6:0x0020, B:8:0x002c, B:10:0x0032, B:15:0x003c, B:148:0x0247, B:23:0x0062, B:26:0x0070, B:31:0x007a, B:39:0x00a0, B:42:0x00ae, B:47:0x00b8, B:55:0x00de, B:58:0x00ec, B:63:0x00f6, B:71:0x011c, B:74:0x012d, B:79:0x0137, B:87:0x015d, B:89:0x0163, B:92:0x016b, B:100:0x0191, B:102:0x0197, B:105:0x019f, B:116:0x01cc, B:121:0x01df, B:134:0x0211, B:137:0x021b), top: B:157:0x0012, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C0Kf c0Kf, Message message, Message message2, Message message3, Message message4, C181388gD c181388gD, C6CV c6cv, Map map) {
        boolean z;
        long j;
        MessageReactionsCount messageReactionsCount;
        C181378gC c181378gC = c181388gD.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c181378gC.A09;
        c1ye.A05("messaging.threadview.rowitemgrouping.RowItemGroupingInterfaceSpec", "shouldPreventGroupingWithNewerMessage");
        try {
            try {
                if (C181378gC.A05(c181378gC)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.reactions.reactions.rowitemgrouping.ReactionsRowItemGrouping", "shouldPreventGroupingWithNewerMessage");
                    try {
                        z = !message.A00().A00.isEmpty() || ((messageReactionsCount = message.A0l) != null && messageReactionsCount.A00 > 0);
                        if (!c0Kf.test(Boolean.valueOf(z))) {
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (!C181378gC.A01(c181378gC)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.powerups.fire.rowitemgrouping.FireMessageRowItemGrouping", "shouldPreventGroupingWithNewerMessage");
                                C272118f.A01(68075);
                                z = C8YL.A00(message) || (message2 != null && C8YL.A00(message2));
                                if (!c0Kf.test(Boolean.valueOf(z))) {
                                    long j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, 820237276);
                                    }
                                    if (!C181378gC.A02(c181378gC)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.powerups.giftbox.rowitemgrouping.GiftBoxRowItemGrouping", "shouldPreventGroupingWithNewerMessage");
                                        C272118f.A01(68074);
                                        z = C8YM.A00(message) || (message2 != null && C8YM.A00(message2));
                                        if (!c0Kf.test(Boolean.valueOf(z))) {
                                            long j4 = c1ye.A00;
                                            if (Systrace.A0F(j4)) {
                                                C0CT.A00(j4, 820237276);
                                            }
                                            if (!C181378gC.A03(c181378gC)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.powerups.hearts.rowitemgrouping.HeartsMessageRowItemGrouping", "shouldPreventGroupingWithNewerMessage");
                                                C272118f.A01(68073);
                                                z = C8YN.A00(message) || (message2 != null && C8YN.A00(message2));
                                                if (!c0Kf.test(Boolean.valueOf(z))) {
                                                    long j5 = c1ye.A00;
                                                    if (Systrace.A0F(j5)) {
                                                        C0CT.A00(j5, 820237276);
                                                    }
                                                    if (!C181378gC.A04(c181378gC)) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.powerupsavatar.common.rowitemgrouping.AvatarPowerUpRowItemGrouping", "shouldPreventGroupingWithNewerMessage");
                                                        C8YO c8yo = (C8YO) C272118f.A01(68071);
                                                        z = c8yo.A01(message) || (message2 != null && c8yo.A01(message2));
                                                        if (!c0Kf.test(Boolean.valueOf(z))) {
                                                            long j6 = c1ye.A00;
                                                            if (Systrace.A0F(j6)) {
                                                                C0CT.A00(j6, 820237276);
                                                            }
                                                            if (!C181378gC.A07(c181378gC)) {
                                                                atomicInteger.getAndIncrement();
                                                                c1ye.A04("messaging.threadview.sendstatus.rowitemgrouping.SendStatusRowItemGrouping", "shouldPreventGroupingWithNewerMessage");
                                                                if (!C2A7.A0y(message, message3)) {
                                                                    z = C2A7.A0y(message, message4);
                                                                    if (!c0Kf.test(Boolean.valueOf(z))) {
                                                                        long j7 = c1ye.A00;
                                                                        if (Systrace.A0F(j7)) {
                                                                            C0CT.A00(j7, 820237276);
                                                                        }
                                                                        if (C181378gC.A06(c181378gC)) {
                                                                            if (C181378gC.A08(c181378gC)) {
                                                                            }
                                                                            if (C181378gC.A00(c181378gC)) {
                                                                            }
                                                                            c1ye.A00();
                                                                            return false;
                                                                        }
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A04("messaging.threadview.message.detail.core.rowitemgrouping.DetailRowItemGrouping", "shouldPreventGroupingWithNewerMessage");
                                                                        if (!DetailRowItemGrouping.A00(message, c6cv)) {
                                                                            z = DetailRowItemGrouping.A00(message2, c6cv);
                                                                            if (!c0Kf.test(Boolean.valueOf(z))) {
                                                                                long j8 = c1ye.A00;
                                                                                if (Systrace.A0F(j8)) {
                                                                                    C0CT.A00(j8, 820237276);
                                                                                }
                                                                                if (C181378gC.A08(c181378gC)) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A04("messaging.threadview.seenheads.core.rowitemgrouping.SeenHeadsRowItemGrouping", "shouldPreventGroupingWithNewerMessage");
                                                                                    z = message2 == null || (map != null && map.containsKey(new C8YB(message.A1f, message.A1q)));
                                                                                    if (!c0Kf.test(Boolean.valueOf(z))) {
                                                                                        long j9 = c1ye.A00;
                                                                                        if (Systrace.A0F(j9)) {
                                                                                            C0CT.A00(j9, 820237276);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (C181378gC.A00(c181378gC)) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A04("messaging.editmessage.editmessage.rowitemgrouping.EditedMessageGroupingImplementation", "shouldPreventGroupingWithNewerMessage");
                                                                                    if (message2 != null) {
                                                                                        z = message2.A1I.intValue() > 0;
                                                                                        if (c0Kf.test(Boolean.valueOf(z))) {
                                                                                            j = c1ye.A00;
                                                                                            if (Systrace.A0F(j)) {
                                                                                                C0CT.A00(j, 820237276);
                                                                                            }
                                                                                        } else {
                                                                                            long j10 = c1ye.A00;
                                                                                            if (Systrace.A0F(j10)) {
                                                                                                C0CT.A00(j10, 820237276);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c1ye.A00();
                                                                                return false;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else if (C181378gC.A06(c181378gC)) {
                                                            }
                                                        }
                                                    } else if (!C181378gC.A07(c181378gC)) {
                                                    }
                                                }
                                            } else if (!C181378gC.A04(c181378gC)) {
                                            }
                                        }
                                    } else if (!C181378gC.A03(c181378gC)) {
                                    }
                                }
                            } else if (!C181378gC.A02(c181378gC)) {
                            }
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } else if (!C181378gC.A01(c181378gC)) {
                }
                return z;
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}
