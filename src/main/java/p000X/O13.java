package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cutover.plugins.rollbackmessage.calltoactionhandler.RollbackMessageCallToActionHandler;
import com.facebook.messaging.cutover.plugins.viewcopiedmessage.calltoactionhandler.ViewCopiedMessageCallToActionHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.plugins.viewpinnedmessages.calltoactionhandler.ViewPinnedMessagesCallToActionHandler;
import com.facebook.messaging.msys.thread.admin.plugins.icdc.icdccalltoactionhandler.IcdcCallToActionHandler;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O13 implements InterfaceC22036AeY {
    public final FbUserSession A00;
    public final C62082rd A01;
    public final ThreadKey A02;
    public final InterfaceC164637mW A03;

    public O13(FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey, InterfaceC164637mW interfaceC164637mW) {
        this.A03 = interfaceC164637mW;
        this.A02 = threadKey;
        this.A01 = c62082rd;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0213 A[Catch: all -> 0x032f, TRY_LEAVE, TryCatch #10 {all -> 0x032f, blocks: (B:3:0x0037, B:5:0x003b, B:14:0x0068, B:25:0x0085, B:22:0x007b, B:140:0x0327, B:141:0x032a, B:26:0x0088, B:28:0x008e, B:32:0x00cb, B:137:0x031c, B:33:0x00ce, B:35:0x00d2, B:44:0x0103, B:55:0x011e, B:52:0x0114, B:56:0x0121, B:58:0x0125, B:62:0x017f, B:63:0x0182, B:65:0x0186, B:74:0x01bf, B:85:0x01da, B:82:0x01d0, B:86:0x01dd, B:88:0x01e1, B:98:0x020c, B:99:0x020f, B:101:0x0213, B:115:0x0253, B:126:0x0271, B:123:0x0264, B:127:0x0274, B:129:0x0278, B:133:0x0315, B:102:0x0223, B:104:0x0227, B:106:0x022d, B:114:0x0247, B:117:0x0258, B:118:0x025c, B:107:0x0232, B:109:0x0238, B:111:0x023c, B:112:0x0241, B:120:0x0260, B:121:0x0262, B:36:0x00de, B:38:0x00e2, B:40:0x00e8, B:43:0x00f3, B:46:0x0108, B:47:0x010c, B:41:0x00ed, B:49:0x0110, B:50:0x0112, B:6:0x0047, B:8:0x004b, B:10:0x0051, B:13:0x005c, B:15:0x006a, B:17:0x0071, B:16:0x006f, B:11:0x0056, B:19:0x0075, B:20:0x0079, B:29:0x0096, B:31:0x009e, B:135:0x031a, B:59:0x012d, B:61:0x0135, B:89:0x01e9, B:91:0x01f1, B:93:0x01f5, B:95:0x01f9, B:97:0x01fd, B:130:0x0280, B:132:0x0288, B:66:0x0192, B:68:0x0196, B:70:0x019c, B:73:0x01a7, B:76:0x01c4, B:77:0x01c8, B:71:0x01a1, B:79:0x01cc, B:80:0x01ce), top: B:161:0x0037, inners: #2, #3, #6, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0278 A[Catch: all -> 0x032f, TRY_LEAVE, TryCatch #10 {all -> 0x032f, blocks: (B:3:0x0037, B:5:0x003b, B:14:0x0068, B:25:0x0085, B:22:0x007b, B:140:0x0327, B:141:0x032a, B:26:0x0088, B:28:0x008e, B:32:0x00cb, B:137:0x031c, B:33:0x00ce, B:35:0x00d2, B:44:0x0103, B:55:0x011e, B:52:0x0114, B:56:0x0121, B:58:0x0125, B:62:0x017f, B:63:0x0182, B:65:0x0186, B:74:0x01bf, B:85:0x01da, B:82:0x01d0, B:86:0x01dd, B:88:0x01e1, B:98:0x020c, B:99:0x020f, B:101:0x0213, B:115:0x0253, B:126:0x0271, B:123:0x0264, B:127:0x0274, B:129:0x0278, B:133:0x0315, B:102:0x0223, B:104:0x0227, B:106:0x022d, B:114:0x0247, B:117:0x0258, B:118:0x025c, B:107:0x0232, B:109:0x0238, B:111:0x023c, B:112:0x0241, B:120:0x0260, B:121:0x0262, B:36:0x00de, B:38:0x00e2, B:40:0x00e8, B:43:0x00f3, B:46:0x0108, B:47:0x010c, B:41:0x00ed, B:49:0x0110, B:50:0x0112, B:6:0x0047, B:8:0x004b, B:10:0x0051, B:13:0x005c, B:15:0x006a, B:17:0x0071, B:16:0x006f, B:11:0x0056, B:19:0x0075, B:20:0x0079, B:29:0x0096, B:31:0x009e, B:135:0x031a, B:59:0x012d, B:61:0x0135, B:89:0x01e9, B:91:0x01f1, B:93:0x01f5, B:95:0x01f9, B:97:0x01fd, B:130:0x0280, B:132:0x0288, B:66:0x0192, B:68:0x0196, B:70:0x019c, B:73:0x01a7, B:76:0x01c4, B:77:0x01c8, B:71:0x01a1, B:79:0x01cc, B:80:0x01ce), top: B:161:0x0037, inners: #2, #3, #6, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e A[Catch: all -> 0x032f, TRY_LEAVE, TryCatch #10 {all -> 0x032f, blocks: (B:3:0x0037, B:5:0x003b, B:14:0x0068, B:25:0x0085, B:22:0x007b, B:140:0x0327, B:141:0x032a, B:26:0x0088, B:28:0x008e, B:32:0x00cb, B:137:0x031c, B:33:0x00ce, B:35:0x00d2, B:44:0x0103, B:55:0x011e, B:52:0x0114, B:56:0x0121, B:58:0x0125, B:62:0x017f, B:63:0x0182, B:65:0x0186, B:74:0x01bf, B:85:0x01da, B:82:0x01d0, B:86:0x01dd, B:88:0x01e1, B:98:0x020c, B:99:0x020f, B:101:0x0213, B:115:0x0253, B:126:0x0271, B:123:0x0264, B:127:0x0274, B:129:0x0278, B:133:0x0315, B:102:0x0223, B:104:0x0227, B:106:0x022d, B:114:0x0247, B:117:0x0258, B:118:0x025c, B:107:0x0232, B:109:0x0238, B:111:0x023c, B:112:0x0241, B:120:0x0260, B:121:0x0262, B:36:0x00de, B:38:0x00e2, B:40:0x00e8, B:43:0x00f3, B:46:0x0108, B:47:0x010c, B:41:0x00ed, B:49:0x0110, B:50:0x0112, B:6:0x0047, B:8:0x004b, B:10:0x0051, B:13:0x005c, B:15:0x006a, B:17:0x0071, B:16:0x006f, B:11:0x0056, B:19:0x0075, B:20:0x0079, B:29:0x0096, B:31:0x009e, B:135:0x031a, B:59:0x012d, B:61:0x0135, B:89:0x01e9, B:91:0x01f1, B:93:0x01f5, B:95:0x01f9, B:97:0x01fd, B:130:0x0280, B:132:0x0288, B:66:0x0192, B:68:0x0196, B:70:0x019c, B:73:0x01a7, B:76:0x01c4, B:77:0x01c8, B:71:0x01a1, B:79:0x01cc, B:80:0x01ce), top: B:161:0x0037, inners: #2, #3, #6, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d2 A[Catch: all -> 0x032f, TRY_LEAVE, TryCatch #10 {all -> 0x032f, blocks: (B:3:0x0037, B:5:0x003b, B:14:0x0068, B:25:0x0085, B:22:0x007b, B:140:0x0327, B:141:0x032a, B:26:0x0088, B:28:0x008e, B:32:0x00cb, B:137:0x031c, B:33:0x00ce, B:35:0x00d2, B:44:0x0103, B:55:0x011e, B:52:0x0114, B:56:0x0121, B:58:0x0125, B:62:0x017f, B:63:0x0182, B:65:0x0186, B:74:0x01bf, B:85:0x01da, B:82:0x01d0, B:86:0x01dd, B:88:0x01e1, B:98:0x020c, B:99:0x020f, B:101:0x0213, B:115:0x0253, B:126:0x0271, B:123:0x0264, B:127:0x0274, B:129:0x0278, B:133:0x0315, B:102:0x0223, B:104:0x0227, B:106:0x022d, B:114:0x0247, B:117:0x0258, B:118:0x025c, B:107:0x0232, B:109:0x0238, B:111:0x023c, B:112:0x0241, B:120:0x0260, B:121:0x0262, B:36:0x00de, B:38:0x00e2, B:40:0x00e8, B:43:0x00f3, B:46:0x0108, B:47:0x010c, B:41:0x00ed, B:49:0x0110, B:50:0x0112, B:6:0x0047, B:8:0x004b, B:10:0x0051, B:13:0x005c, B:15:0x006a, B:17:0x0071, B:16:0x006f, B:11:0x0056, B:19:0x0075, B:20:0x0079, B:29:0x0096, B:31:0x009e, B:135:0x031a, B:59:0x012d, B:61:0x0135, B:89:0x01e9, B:91:0x01f1, B:93:0x01f5, B:95:0x01f9, B:97:0x01fd, B:130:0x0280, B:132:0x0288, B:66:0x0192, B:68:0x0196, B:70:0x019c, B:73:0x01a7, B:76:0x01c4, B:77:0x01c8, B:71:0x01a1, B:79:0x01cc, B:80:0x01ce), top: B:161:0x0037, inners: #2, #3, #6, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0121 A[Catch: all -> 0x032f, TryCatch #10 {all -> 0x032f, blocks: (B:3:0x0037, B:5:0x003b, B:14:0x0068, B:25:0x0085, B:22:0x007b, B:140:0x0327, B:141:0x032a, B:26:0x0088, B:28:0x008e, B:32:0x00cb, B:137:0x031c, B:33:0x00ce, B:35:0x00d2, B:44:0x0103, B:55:0x011e, B:52:0x0114, B:56:0x0121, B:58:0x0125, B:62:0x017f, B:63:0x0182, B:65:0x0186, B:74:0x01bf, B:85:0x01da, B:82:0x01d0, B:86:0x01dd, B:88:0x01e1, B:98:0x020c, B:99:0x020f, B:101:0x0213, B:115:0x0253, B:126:0x0271, B:123:0x0264, B:127:0x0274, B:129:0x0278, B:133:0x0315, B:102:0x0223, B:104:0x0227, B:106:0x022d, B:114:0x0247, B:117:0x0258, B:118:0x025c, B:107:0x0232, B:109:0x0238, B:111:0x023c, B:112:0x0241, B:120:0x0260, B:121:0x0262, B:36:0x00de, B:38:0x00e2, B:40:0x00e8, B:43:0x00f3, B:46:0x0108, B:47:0x010c, B:41:0x00ed, B:49:0x0110, B:50:0x0112, B:6:0x0047, B:8:0x004b, B:10:0x0051, B:13:0x005c, B:15:0x006a, B:17:0x0071, B:16:0x006f, B:11:0x0056, B:19:0x0075, B:20:0x0079, B:29:0x0096, B:31:0x009e, B:135:0x031a, B:59:0x012d, B:61:0x0135, B:89:0x01e9, B:91:0x01f1, B:93:0x01f5, B:95:0x01f9, B:97:0x01fd, B:130:0x0280, B:132:0x0288, B:66:0x0192, B:68:0x0196, B:70:0x019c, B:73:0x01a7, B:76:0x01c4, B:77:0x01c8, B:71:0x01a1, B:79:0x01cc, B:80:0x01ce), top: B:161:0x0037, inners: #2, #3, #6, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0125 A[Catch: all -> 0x032f, TRY_LEAVE, TryCatch #10 {all -> 0x032f, blocks: (B:3:0x0037, B:5:0x003b, B:14:0x0068, B:25:0x0085, B:22:0x007b, B:140:0x0327, B:141:0x032a, B:26:0x0088, B:28:0x008e, B:32:0x00cb, B:137:0x031c, B:33:0x00ce, B:35:0x00d2, B:44:0x0103, B:55:0x011e, B:52:0x0114, B:56:0x0121, B:58:0x0125, B:62:0x017f, B:63:0x0182, B:65:0x0186, B:74:0x01bf, B:85:0x01da, B:82:0x01d0, B:86:0x01dd, B:88:0x01e1, B:98:0x020c, B:99:0x020f, B:101:0x0213, B:115:0x0253, B:126:0x0271, B:123:0x0264, B:127:0x0274, B:129:0x0278, B:133:0x0315, B:102:0x0223, B:104:0x0227, B:106:0x022d, B:114:0x0247, B:117:0x0258, B:118:0x025c, B:107:0x0232, B:109:0x0238, B:111:0x023c, B:112:0x0241, B:120:0x0260, B:121:0x0262, B:36:0x00de, B:38:0x00e2, B:40:0x00e8, B:43:0x00f3, B:46:0x0108, B:47:0x010c, B:41:0x00ed, B:49:0x0110, B:50:0x0112, B:6:0x0047, B:8:0x004b, B:10:0x0051, B:13:0x005c, B:15:0x006a, B:17:0x0071, B:16:0x006f, B:11:0x0056, B:19:0x0075, B:20:0x0079, B:29:0x0096, B:31:0x009e, B:135:0x031a, B:59:0x012d, B:61:0x0135, B:89:0x01e9, B:91:0x01f1, B:93:0x01f5, B:95:0x01f9, B:97:0x01fd, B:130:0x0280, B:132:0x0288, B:66:0x0192, B:68:0x0196, B:70:0x019c, B:73:0x01a7, B:76:0x01c4, B:77:0x01c8, B:71:0x01a1, B:79:0x01cc, B:80:0x01ce), top: B:161:0x0037, inners: #2, #3, #6, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0186 A[Catch: all -> 0x032f, TRY_LEAVE, TryCatch #10 {all -> 0x032f, blocks: (B:3:0x0037, B:5:0x003b, B:14:0x0068, B:25:0x0085, B:22:0x007b, B:140:0x0327, B:141:0x032a, B:26:0x0088, B:28:0x008e, B:32:0x00cb, B:137:0x031c, B:33:0x00ce, B:35:0x00d2, B:44:0x0103, B:55:0x011e, B:52:0x0114, B:56:0x0121, B:58:0x0125, B:62:0x017f, B:63:0x0182, B:65:0x0186, B:74:0x01bf, B:85:0x01da, B:82:0x01d0, B:86:0x01dd, B:88:0x01e1, B:98:0x020c, B:99:0x020f, B:101:0x0213, B:115:0x0253, B:126:0x0271, B:123:0x0264, B:127:0x0274, B:129:0x0278, B:133:0x0315, B:102:0x0223, B:104:0x0227, B:106:0x022d, B:114:0x0247, B:117:0x0258, B:118:0x025c, B:107:0x0232, B:109:0x0238, B:111:0x023c, B:112:0x0241, B:120:0x0260, B:121:0x0262, B:36:0x00de, B:38:0x00e2, B:40:0x00e8, B:43:0x00f3, B:46:0x0108, B:47:0x010c, B:41:0x00ed, B:49:0x0110, B:50:0x0112, B:6:0x0047, B:8:0x004b, B:10:0x0051, B:13:0x005c, B:15:0x006a, B:17:0x0071, B:16:0x006f, B:11:0x0056, B:19:0x0075, B:20:0x0079, B:29:0x0096, B:31:0x009e, B:135:0x031a, B:59:0x012d, B:61:0x0135, B:89:0x01e9, B:91:0x01f1, B:93:0x01f5, B:95:0x01f9, B:97:0x01fd, B:130:0x0280, B:132:0x0288, B:66:0x0192, B:68:0x0196, B:70:0x019c, B:73:0x01a7, B:76:0x01c4, B:77:0x01c8, B:71:0x01a1, B:79:0x01cc, B:80:0x01ce), top: B:161:0x0037, inners: #2, #3, #6, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01dd A[Catch: all -> 0x032f, TryCatch #10 {all -> 0x032f, blocks: (B:3:0x0037, B:5:0x003b, B:14:0x0068, B:25:0x0085, B:22:0x007b, B:140:0x0327, B:141:0x032a, B:26:0x0088, B:28:0x008e, B:32:0x00cb, B:137:0x031c, B:33:0x00ce, B:35:0x00d2, B:44:0x0103, B:55:0x011e, B:52:0x0114, B:56:0x0121, B:58:0x0125, B:62:0x017f, B:63:0x0182, B:65:0x0186, B:74:0x01bf, B:85:0x01da, B:82:0x01d0, B:86:0x01dd, B:88:0x01e1, B:98:0x020c, B:99:0x020f, B:101:0x0213, B:115:0x0253, B:126:0x0271, B:123:0x0264, B:127:0x0274, B:129:0x0278, B:133:0x0315, B:102:0x0223, B:104:0x0227, B:106:0x022d, B:114:0x0247, B:117:0x0258, B:118:0x025c, B:107:0x0232, B:109:0x0238, B:111:0x023c, B:112:0x0241, B:120:0x0260, B:121:0x0262, B:36:0x00de, B:38:0x00e2, B:40:0x00e8, B:43:0x00f3, B:46:0x0108, B:47:0x010c, B:41:0x00ed, B:49:0x0110, B:50:0x0112, B:6:0x0047, B:8:0x004b, B:10:0x0051, B:13:0x005c, B:15:0x006a, B:17:0x0071, B:16:0x006f, B:11:0x0056, B:19:0x0075, B:20:0x0079, B:29:0x0096, B:31:0x009e, B:135:0x031a, B:59:0x012d, B:61:0x0135, B:89:0x01e9, B:91:0x01f1, B:93:0x01f5, B:95:0x01f9, B:97:0x01fd, B:130:0x0280, B:132:0x0288, B:66:0x0192, B:68:0x0196, B:70:0x019c, B:73:0x01a7, B:76:0x01c4, B:77:0x01c8, B:71:0x01a1, B:79:0x01cc, B:80:0x01ce), top: B:161:0x0037, inners: #2, #3, #6, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e1 A[Catch: all -> 0x032f, TRY_LEAVE, TryCatch #10 {all -> 0x032f, blocks: (B:3:0x0037, B:5:0x003b, B:14:0x0068, B:25:0x0085, B:22:0x007b, B:140:0x0327, B:141:0x032a, B:26:0x0088, B:28:0x008e, B:32:0x00cb, B:137:0x031c, B:33:0x00ce, B:35:0x00d2, B:44:0x0103, B:55:0x011e, B:52:0x0114, B:56:0x0121, B:58:0x0125, B:62:0x017f, B:63:0x0182, B:65:0x0186, B:74:0x01bf, B:85:0x01da, B:82:0x01d0, B:86:0x01dd, B:88:0x01e1, B:98:0x020c, B:99:0x020f, B:101:0x0213, B:115:0x0253, B:126:0x0271, B:123:0x0264, B:127:0x0274, B:129:0x0278, B:133:0x0315, B:102:0x0223, B:104:0x0227, B:106:0x022d, B:114:0x0247, B:117:0x0258, B:118:0x025c, B:107:0x0232, B:109:0x0238, B:111:0x023c, B:112:0x0241, B:120:0x0260, B:121:0x0262, B:36:0x00de, B:38:0x00e2, B:40:0x00e8, B:43:0x00f3, B:46:0x0108, B:47:0x010c, B:41:0x00ed, B:49:0x0110, B:50:0x0112, B:6:0x0047, B:8:0x004b, B:10:0x0051, B:13:0x005c, B:15:0x006a, B:17:0x0071, B:16:0x006f, B:11:0x0056, B:19:0x0075, B:20:0x0079, B:29:0x0096, B:31:0x009e, B:135:0x031a, B:59:0x012d, B:61:0x0135, B:89:0x01e9, B:91:0x01f1, B:93:0x01f5, B:95:0x01f9, B:97:0x01fd, B:130:0x0280, B:132:0x0288, B:66:0x0192, B:68:0x0196, B:70:0x019c, B:73:0x01a7, B:76:0x01c4, B:77:0x01c8, B:71:0x01a1, B:79:0x01cc, B:80:0x01ce), top: B:161:0x0037, inners: #2, #3, #6, #7, #9 }] */
    @Override // p000X.InterfaceC22036AeY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        Object obj;
        Object obj2;
        long j;
        boolean zA00;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        C62082rd c62082rd;
        ThreadKey threadKey;
        InterfaceC164637mW interfaceC164637mW;
        Object obj4;
        Boolean boolBZU2;
        Object obj5;
        Boolean boolBZU3;
        boolean zA0F;
        int i;
        Object obj6;
        Boolean boolBZU4;
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC1519178w);
        C47694Mme c47694Mme = (C47694Mme) C1Y5.A00("com_facebook_messaging_msys_thread_plugins_interfaces_actionhandler_CallToActionHandlerInterfaceSpec", "All", new Object[]{this.A03, this.A02, this.A01, this.A00});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MW6 mw6 = c47694Mme.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = mw6.A08;
        c1ye.A05("messaging.msys.thread.actionhandler.CallToActionHandlerInterfaceSpec", "handle");
        try {
            if (mw6.A0B == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = mw6.A08;
                c1ye2.A02("messaging.cutover.viewcopiedmessage.calltoactionhandler.ViewCopiedMessageCallToActionHandler");
                try {
                    try {
                        C4H2 c4h2 = mw6.A02;
                        if ((c4h2 == null || (boolBZU4 = c4h2.BZU("com.facebook.messaging.cutover.plugins.CutoverKillSwitch")) == null) ? AbstractC44813L6s.A1H(c1ye2, atomicIntegerA15) : boolBZU4.booleanValue()) {
                            FbUserSession fbUserSession = mw6.A00;
                            C24750yX.A0G(fbUserSession, zA0Q ? 1 : 0);
                            ViewCopiedMessageCallToActionHandler viewCopiedMessageCallToActionHandler = new ViewCopiedMessageCallToActionHandler();
                            viewCopiedMessageCallToActionHandler.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            mw6.A04 = viewCopiedMessageCallToActionHandler;
                            obj6 = C1Y5.A02;
                        } else {
                            obj6 = C1Y5.A03;
                        }
                        mw6.A0B = obj6;
                        C18P.A17(c1ye2);
                        obj = mw6.A0B;
                        obj2 = C1Y5.A03;
                        if (obj != obj2) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.cutover.viewcopiedmessage.calltoactionhandler.ViewCopiedMessageCallToActionHandler", "handle");
                            try {
                                try {
                                    ViewCopiedMessageCallToActionHandler viewCopiedMessageCallToActionHandler2 = mw6.A04;
                                    if (C9IA.A00(zA0Q ? 1 : 0, interfaceC1519178w)) {
                                        ((G7m) AbstractC272018e.A05(99723)).A00(viewCopiedMessageCallToActionHandler2.A00, new EDK(context, C27791Ba.A00(context, 65901), 15), Long.parseLong(((C9IA) interfaceC1519178w).A02), false);
                                    }
                                    C18P.A18(c1ye);
                                } catch (Throwable th) {
                                    th = th;
                                    if (!zA0F) {
                                        throw th;
                                    }
                                    i = 820237276;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (mw6.A0A != null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye3 = mw6.A08;
                            c1ye3.A02("messaging.cutover.rollbackmessage.calltoactionhandler.RollbackMessageCallToActionHandler");
                            try {
                                try {
                                    C4H2 c4h22 = mw6.A02;
                                    if ((c4h22 == null || (boolBZU3 = c4h22.BZU("com.facebook.messaging.cutover.plugins.CutoverKillSwitch")) == null) ? AbstractC44813L6s.A1H(c1ye3, atomicIntegerA15) : boolBZU3.booleanValue()) {
                                        FbUserSession fbUserSession2 = mw6.A00;
                                        ThreadKey threadKey2 = mw6.A05;
                                        C24750yX.A0G(fbUserSession2, zA0Q ? 1 : 0);
                                        RollbackMessageCallToActionHandler rollbackMessageCallToActionHandler = new RollbackMessageCallToActionHandler();
                                        rollbackMessageCallToActionHandler.A00 = fbUserSession2;
                                        rollbackMessageCallToActionHandler.A01 = threadKey2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        mw6.A03 = rollbackMessageCallToActionHandler;
                                        obj5 = C1Y5.A02;
                                    } else {
                                        obj5 = obj2;
                                    }
                                    mw6.A0A = obj5;
                                    C18P.A17(c1ye3);
                                    if (mw6.A0A != obj2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.cutover.rollbackmessage.calltoactionhandler.RollbackMessageCallToActionHandler", "handle");
                                        RollbackMessageCallToActionHandler rollbackMessageCallToActionHandler2 = mw6.A03;
                                        if (C9IA.A00(0, interfaceC1519178w)) {
                                            C112695Px c112695Px = (C112695Px) AbstractC272018e.A07(context, 82912);
                                            C273418w c273418wA00 = C27791Ba.A00(context, 65901);
                                            long j2 = Long.parseLong(((C9IA) interfaceC1519178w).A02);
                                            FbUserSession fbUserSession3 = rollbackMessageCallToActionHandler2.A00;
                                            C22570Anp c22570Anp = new C22570Anp(33, context, rollbackMessageCallToActionHandler2, c273418wA00);
                                            C24750yX.A0G(fbUserSession3, zA0Q ? 1 : 0);
                                            C131266Fs c131266FsA00 = C112695Px.A00(fbUserSession3, c112695Px);
                                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c131266FsA00, 0);
                                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new LBQ(2, j2, c131266FsA00, mailboxFutureImplA04), false);
                                            mailboxFutureImplA04.Cwv(C112695Px.A01(c112695Px)).D4A(c22570Anp);
                                        }
                                        C18P.A18(c1ye);
                                    }
                                    if (mw6.A0C == null) {
                                        if (mw6.A0C != obj2) {
                                        }
                                        if (mw6.A0D == null) {
                                        }
                                        if (mw6.A0D != obj2) {
                                        }
                                        return;
                                    }
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye4 = mw6.A08;
                                    c1ye4.A02("messaging.msys.advancedcrypto.viewpinnedmessages.calltoactionhandler.ViewPinnedMessagesCallToActionHandler");
                                    try {
                                        try {
                                            C4H2 c4h23 = mw6.A02;
                                            if ((c4h23 == null || (boolBZU2 = c4h23.BZU("com.facebook.messaging.msys.advancedcrypto.plugins.MsysAdvancedcryptoKillSwitch")) == null) ? AbstractC44813L6s.A1G(c1ye4, atomicIntegerA15) : boolBZU2.booleanValue()) {
                                                FbUserSession fbUserSession4 = mw6.A00;
                                                ThreadKey threadKey3 = mw6.A05;
                                                C62082rd c62082rd2 = mw6.A01;
                                                InterfaceC164637mW interfaceC164637mW2 = mw6.A09;
                                                C24750yX.A0G(fbUserSession4, zA0Q ? 1 : 0);
                                                ViewPinnedMessagesCallToActionHandler viewPinnedMessagesCallToActionHandler = new ViewPinnedMessagesCallToActionHandler();
                                                viewPinnedMessagesCallToActionHandler.A00 = fbUserSession4;
                                                viewPinnedMessagesCallToActionHandler.A02 = threadKey3;
                                                viewPinnedMessagesCallToActionHandler.A01 = c62082rd2;
                                                viewPinnedMessagesCallToActionHandler.A03 = interfaceC164637mW2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                mw6.A06 = viewPinnedMessagesCallToActionHandler;
                                                obj4 = C1Y5.A02;
                                            } else {
                                                obj4 = obj2;
                                            }
                                            mw6.A0C = obj4;
                                            C18P.A17(c1ye4);
                                            if (mw6.A0C != obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.msys.advancedcrypto.viewpinnedmessages.calltoactionhandler.ViewPinnedMessagesCallToActionHandler", "handle");
                                                ViewPinnedMessagesCallToActionHandler viewPinnedMessagesCallToActionHandler2 = mw6.A06;
                                                if (C9IB.A00(0, interfaceC1519178w) && (c62082rd = viewPinnedMessagesCallToActionHandler2.A01) != null && (threadKey = viewPinnedMessagesCallToActionHandler2.A02) != null && (interfaceC164637mW = viewPinnedMessagesCallToActionHandler2.A03) != null) {
                                                    interfaceC164637mW.BdU(c62082rd, threadKey, null, 1025, zA0Q);
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (mw6.A0D == null) {
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye5 = mw6.A08;
                                                String strA00 = AbstractC165597oP.A00(171);
                                                c1ye5.A02("messaging.msys.thread.admin.icdc.icdccalltoactionhandler.IcdcCallToActionHandler");
                                                try {
                                                    try {
                                                        C4H2 c4h24 = mw6.A02;
                                                        if (c4h24 == null || (boolBZU = c4h24.BZU(strA00)) == null) {
                                                            int i2 = C1Y5.A00;
                                                            zA00 = (AbstractC47579Mkj.A00 != i2 || (bool = AbstractC47579Mkj.A01) == null) ? AbstractC47579Mkj.A00(c1ye5, atomicIntegerA15, i2) : bool.booleanValue();
                                                        } else {
                                                            zA00 = boolBZU.booleanValue();
                                                        }
                                                        if (zA00) {
                                                            FbUserSession fbUserSession5 = mw6.A00;
                                                            C24750yX.A0G(fbUserSession5, zA0Q ? 1 : 0);
                                                            IcdcCallToActionHandler icdcCallToActionHandler = new IcdcCallToActionHandler();
                                                            icdcCallToActionHandler.A00 = fbUserSession5;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            mw6.A07 = icdcCallToActionHandler;
                                                            obj3 = C1Y5.A02;
                                                        } else {
                                                            obj3 = obj2;
                                                        }
                                                        mw6.A0D = obj3;
                                                        C18P.A17(c1ye5);
                                                    } finally {
                                                        th = th;
                                                        j = c1ye5.A00;
                                                        if (!Systrace.A0F(j)) {
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } catch (Exception e2) {
                                                    mw6.A0D = obj2;
                                                    throw e2;
                                                }
                                            }
                                            if (mw6.A0D != obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.msys.thread.admin.icdc.icdccalltoactionhandler.IcdcCallToActionHandler", "handle");
                                                IcdcCallToActionHandler icdcCallToActionHandler2 = mw6.A07;
                                                if (C9IB.A00(zA0Q ? 1 : 0, interfaceC1519178w)) {
                                                    AbstractC22359AkK.A0W().A0B(context, AbstractC93734aB.A0H("https://www.facebook.com/help/147596532316790?ref=learn_more"), icdcCallToActionHandler2.A00);
                                                    String str = AbstractC47555MkL.A01;
                                                    Long lA0Z = C18O.A0Z();
                                                    PrivacyContext privacyContext = AbstractC47555MkL.A00;
                                                    String str2 = AbstractC47555MkL.A01;
                                                    Object[] objArr = new Object[40];
                                                    Byte bValueOf = Byte.valueOf(zA0Q ? (byte) 1 : (byte) 0);
                                                    System.arraycopy(new Object[]{3, lA0Z, (byte) 0, str2, 22, lA0Z, (byte) 0, null, 0, lA0Z, bValueOf, 161L, 22, lA0Z, (byte) 0, lA0Z, 0, lA0Z, bValueOf, 205L, 22, lA0Z, (byte) 0, null, 22, lA0Z, (byte) 0}, 0, objArr, 0, 27);
                                                    System.arraycopy(new Object[]{lA0Z, 22, lA0Z, (byte) 0, null, 0, lA0Z, bValueOf, 2008L, 3, lA0Z, (byte) 0, null}, 0, objArr, 27, 13);
                                                    TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 10, objArr, C3FU.A00);
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            return;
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
                                    } catch (Exception e3) {
                                        mw6.A0C = obj2;
                                        throw e3;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    j = c1ye3.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e4) {
                                mw6.A0A = obj2;
                                throw e4;
                            }
                        }
                        if (mw6.A0A != obj2) {
                        }
                        if (mw6.A0C == null) {
                        }
                    } catch (Exception e5) {
                        mw6.A0B = C1Y5.A03;
                        throw e5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                    C0CT.A00(j, i);
                    throw th;
                }
            } else {
                obj = mw6.A0B;
                obj2 = C1Y5.A03;
                if (obj != obj2) {
                }
                if (mw6.A0A != null) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
