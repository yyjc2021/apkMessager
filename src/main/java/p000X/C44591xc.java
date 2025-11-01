package p000X;

import android.content.Context;
import android.media.AudioManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.bugreporter.plugins.inbox.pulltorefreshlistener.InboxPullToRefreshListenerImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.inboxpulltorefreshzerorating.InboxPullToRefreshZeroRatingImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.pulltorefreshsound.InboxPullToRefreshSoundImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.events.common.data.RefreshCurrentData;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44591xc {
    public C44621xf A00;
    public final SwipeRefreshLayout A01;

    public C44591xc(SwipeRefreshLayout swipeRefreshLayout, MigColorScheme migColorScheme) {
        C24750yX.A0G(swipeRefreshLayout, 1);
        this.A01 = swipeRefreshLayout;
        swipeRefreshLayout.A0A.setBackgroundColor(migColorScheme.AeB());
        swipeRefreshLayout.A09(migColorScheme.B7L());
        swipeRefreshLayout.A0C = new C4L9() { // from class: X.1xe
            /* JADX WARN: Removed duplicated region for block: B:119:0x0219 A[Catch: all -> 0x032c, TRY_LEAVE, TryCatch #5 {all -> 0x032c, blocks: (B:13:0x0043, B:15:0x0047, B:29:0x00a4, B:33:0x00b0, B:129:0x0245, B:165:0x0295, B:166:0x0298, B:34:0x00b3, B:36:0x00b9, B:42:0x00e0, B:142:0x025f, B:43:0x00e3, B:45:0x00e7, B:62:0x0125, B:136:0x0253, B:63:0x0128, B:65:0x012c, B:67:0x0145, B:68:0x0148, B:70:0x014c, B:84:0x0188, B:88:0x0193, B:149:0x026d, B:89:0x0196, B:91:0x019a, B:95:0x01bc, B:162:0x028a, B:96:0x01bf, B:98:0x01c3, B:112:0x0207, B:116:0x0212, B:156:0x027b, B:117:0x0215, B:119:0x0219, B:121:0x0230, B:16:0x0053, B:18:0x0057, B:20:0x005d, B:28:0x0077, B:31:0x00aa, B:32:0x00ae, B:30:0x00a7, B:21:0x0062, B:23:0x0068, B:25:0x006c, B:26:0x0071, B:126:0x023f, B:127:0x0243, B:92:0x01a2, B:94:0x01b9, B:160:0x0288, B:120:0x0221, B:71:0x0158, B:73:0x015c, B:75:0x0162, B:83:0x017c, B:86:0x018d, B:87:0x0191, B:76:0x0167, B:78:0x016d, B:80:0x0171, B:81:0x0176, B:146:0x0269, B:147:0x026b, B:46:0x00f3, B:48:0x00f7, B:50:0x00fd, B:60:0x011a, B:61:0x0123, B:51:0x0102, B:53:0x0108, B:55:0x010c, B:56:0x0111, B:133:0x024f, B:134:0x0251, B:99:0x01cf, B:101:0x01d3, B:103:0x01d9, B:111:0x01f3, B:114:0x020c, B:115:0x0210, B:104:0x01de, B:106:0x01e4, B:108:0x01e8, B:109:0x01ed, B:153:0x0277, B:154:0x0279, B:37:0x00c1, B:39:0x00cc, B:41:0x00d2, B:140:0x025d, B:66:0x0134), top: B:200:0x0043, inners: #1, #2, #4, #6, #11, #12 }] */
            /* JADX WARN: Removed duplicated region for block: B:124:0x023a  */
            /* JADX WARN: Removed duplicated region for block: B:167:0x0299  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00b9 A[Catch: all -> 0x032c, TRY_LEAVE, TryCatch #5 {all -> 0x032c, blocks: (B:13:0x0043, B:15:0x0047, B:29:0x00a4, B:33:0x00b0, B:129:0x0245, B:165:0x0295, B:166:0x0298, B:34:0x00b3, B:36:0x00b9, B:42:0x00e0, B:142:0x025f, B:43:0x00e3, B:45:0x00e7, B:62:0x0125, B:136:0x0253, B:63:0x0128, B:65:0x012c, B:67:0x0145, B:68:0x0148, B:70:0x014c, B:84:0x0188, B:88:0x0193, B:149:0x026d, B:89:0x0196, B:91:0x019a, B:95:0x01bc, B:162:0x028a, B:96:0x01bf, B:98:0x01c3, B:112:0x0207, B:116:0x0212, B:156:0x027b, B:117:0x0215, B:119:0x0219, B:121:0x0230, B:16:0x0053, B:18:0x0057, B:20:0x005d, B:28:0x0077, B:31:0x00aa, B:32:0x00ae, B:30:0x00a7, B:21:0x0062, B:23:0x0068, B:25:0x006c, B:26:0x0071, B:126:0x023f, B:127:0x0243, B:92:0x01a2, B:94:0x01b9, B:160:0x0288, B:120:0x0221, B:71:0x0158, B:73:0x015c, B:75:0x0162, B:83:0x017c, B:86:0x018d, B:87:0x0191, B:76:0x0167, B:78:0x016d, B:80:0x0171, B:81:0x0176, B:146:0x0269, B:147:0x026b, B:46:0x00f3, B:48:0x00f7, B:50:0x00fd, B:60:0x011a, B:61:0x0123, B:51:0x0102, B:53:0x0108, B:55:0x010c, B:56:0x0111, B:133:0x024f, B:134:0x0251, B:99:0x01cf, B:101:0x01d3, B:103:0x01d9, B:111:0x01f3, B:114:0x020c, B:115:0x0210, B:104:0x01de, B:106:0x01e4, B:108:0x01e8, B:109:0x01ed, B:153:0x0277, B:154:0x0279, B:37:0x00c1, B:39:0x00cc, B:41:0x00d2, B:140:0x025d, B:66:0x0134), top: B:200:0x0043, inners: #1, #2, #4, #6, #11, #12 }] */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00e7 A[Catch: all -> 0x032c, TRY_LEAVE, TryCatch #5 {all -> 0x032c, blocks: (B:13:0x0043, B:15:0x0047, B:29:0x00a4, B:33:0x00b0, B:129:0x0245, B:165:0x0295, B:166:0x0298, B:34:0x00b3, B:36:0x00b9, B:42:0x00e0, B:142:0x025f, B:43:0x00e3, B:45:0x00e7, B:62:0x0125, B:136:0x0253, B:63:0x0128, B:65:0x012c, B:67:0x0145, B:68:0x0148, B:70:0x014c, B:84:0x0188, B:88:0x0193, B:149:0x026d, B:89:0x0196, B:91:0x019a, B:95:0x01bc, B:162:0x028a, B:96:0x01bf, B:98:0x01c3, B:112:0x0207, B:116:0x0212, B:156:0x027b, B:117:0x0215, B:119:0x0219, B:121:0x0230, B:16:0x0053, B:18:0x0057, B:20:0x005d, B:28:0x0077, B:31:0x00aa, B:32:0x00ae, B:30:0x00a7, B:21:0x0062, B:23:0x0068, B:25:0x006c, B:26:0x0071, B:126:0x023f, B:127:0x0243, B:92:0x01a2, B:94:0x01b9, B:160:0x0288, B:120:0x0221, B:71:0x0158, B:73:0x015c, B:75:0x0162, B:83:0x017c, B:86:0x018d, B:87:0x0191, B:76:0x0167, B:78:0x016d, B:80:0x0171, B:81:0x0176, B:146:0x0269, B:147:0x026b, B:46:0x00f3, B:48:0x00f7, B:50:0x00fd, B:60:0x011a, B:61:0x0123, B:51:0x0102, B:53:0x0108, B:55:0x010c, B:56:0x0111, B:133:0x024f, B:134:0x0251, B:99:0x01cf, B:101:0x01d3, B:103:0x01d9, B:111:0x01f3, B:114:0x020c, B:115:0x0210, B:104:0x01de, B:106:0x01e4, B:108:0x01e8, B:109:0x01ed, B:153:0x0277, B:154:0x0279, B:37:0x00c1, B:39:0x00cc, B:41:0x00d2, B:140:0x025d, B:66:0x0134), top: B:200:0x0043, inners: #1, #2, #4, #6, #11, #12 }] */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0128 A[Catch: all -> 0x032c, TryCatch #5 {all -> 0x032c, blocks: (B:13:0x0043, B:15:0x0047, B:29:0x00a4, B:33:0x00b0, B:129:0x0245, B:165:0x0295, B:166:0x0298, B:34:0x00b3, B:36:0x00b9, B:42:0x00e0, B:142:0x025f, B:43:0x00e3, B:45:0x00e7, B:62:0x0125, B:136:0x0253, B:63:0x0128, B:65:0x012c, B:67:0x0145, B:68:0x0148, B:70:0x014c, B:84:0x0188, B:88:0x0193, B:149:0x026d, B:89:0x0196, B:91:0x019a, B:95:0x01bc, B:162:0x028a, B:96:0x01bf, B:98:0x01c3, B:112:0x0207, B:116:0x0212, B:156:0x027b, B:117:0x0215, B:119:0x0219, B:121:0x0230, B:16:0x0053, B:18:0x0057, B:20:0x005d, B:28:0x0077, B:31:0x00aa, B:32:0x00ae, B:30:0x00a7, B:21:0x0062, B:23:0x0068, B:25:0x006c, B:26:0x0071, B:126:0x023f, B:127:0x0243, B:92:0x01a2, B:94:0x01b9, B:160:0x0288, B:120:0x0221, B:71:0x0158, B:73:0x015c, B:75:0x0162, B:83:0x017c, B:86:0x018d, B:87:0x0191, B:76:0x0167, B:78:0x016d, B:80:0x0171, B:81:0x0176, B:146:0x0269, B:147:0x026b, B:46:0x00f3, B:48:0x00f7, B:50:0x00fd, B:60:0x011a, B:61:0x0123, B:51:0x0102, B:53:0x0108, B:55:0x010c, B:56:0x0111, B:133:0x024f, B:134:0x0251, B:99:0x01cf, B:101:0x01d3, B:103:0x01d9, B:111:0x01f3, B:114:0x020c, B:115:0x0210, B:104:0x01de, B:106:0x01e4, B:108:0x01e8, B:109:0x01ed, B:153:0x0277, B:154:0x0279, B:37:0x00c1, B:39:0x00cc, B:41:0x00d2, B:140:0x025d, B:66:0x0134), top: B:200:0x0043, inners: #1, #2, #4, #6, #11, #12 }] */
            /* JADX WARN: Removed duplicated region for block: B:65:0x012c A[Catch: all -> 0x032c, TRY_LEAVE, TryCatch #5 {all -> 0x032c, blocks: (B:13:0x0043, B:15:0x0047, B:29:0x00a4, B:33:0x00b0, B:129:0x0245, B:165:0x0295, B:166:0x0298, B:34:0x00b3, B:36:0x00b9, B:42:0x00e0, B:142:0x025f, B:43:0x00e3, B:45:0x00e7, B:62:0x0125, B:136:0x0253, B:63:0x0128, B:65:0x012c, B:67:0x0145, B:68:0x0148, B:70:0x014c, B:84:0x0188, B:88:0x0193, B:149:0x026d, B:89:0x0196, B:91:0x019a, B:95:0x01bc, B:162:0x028a, B:96:0x01bf, B:98:0x01c3, B:112:0x0207, B:116:0x0212, B:156:0x027b, B:117:0x0215, B:119:0x0219, B:121:0x0230, B:16:0x0053, B:18:0x0057, B:20:0x005d, B:28:0x0077, B:31:0x00aa, B:32:0x00ae, B:30:0x00a7, B:21:0x0062, B:23:0x0068, B:25:0x006c, B:26:0x0071, B:126:0x023f, B:127:0x0243, B:92:0x01a2, B:94:0x01b9, B:160:0x0288, B:120:0x0221, B:71:0x0158, B:73:0x015c, B:75:0x0162, B:83:0x017c, B:86:0x018d, B:87:0x0191, B:76:0x0167, B:78:0x016d, B:80:0x0171, B:81:0x0176, B:146:0x0269, B:147:0x026b, B:46:0x00f3, B:48:0x00f7, B:50:0x00fd, B:60:0x011a, B:61:0x0123, B:51:0x0102, B:53:0x0108, B:55:0x010c, B:56:0x0111, B:133:0x024f, B:134:0x0251, B:99:0x01cf, B:101:0x01d3, B:103:0x01d9, B:111:0x01f3, B:114:0x020c, B:115:0x0210, B:104:0x01de, B:106:0x01e4, B:108:0x01e8, B:109:0x01ed, B:153:0x0277, B:154:0x0279, B:37:0x00c1, B:39:0x00cc, B:41:0x00d2, B:140:0x025d, B:66:0x0134), top: B:200:0x0043, inners: #1, #2, #4, #6, #11, #12 }] */
            /* JADX WARN: Removed duplicated region for block: B:70:0x014c A[Catch: all -> 0x032c, TRY_LEAVE, TryCatch #5 {all -> 0x032c, blocks: (B:13:0x0043, B:15:0x0047, B:29:0x00a4, B:33:0x00b0, B:129:0x0245, B:165:0x0295, B:166:0x0298, B:34:0x00b3, B:36:0x00b9, B:42:0x00e0, B:142:0x025f, B:43:0x00e3, B:45:0x00e7, B:62:0x0125, B:136:0x0253, B:63:0x0128, B:65:0x012c, B:67:0x0145, B:68:0x0148, B:70:0x014c, B:84:0x0188, B:88:0x0193, B:149:0x026d, B:89:0x0196, B:91:0x019a, B:95:0x01bc, B:162:0x028a, B:96:0x01bf, B:98:0x01c3, B:112:0x0207, B:116:0x0212, B:156:0x027b, B:117:0x0215, B:119:0x0219, B:121:0x0230, B:16:0x0053, B:18:0x0057, B:20:0x005d, B:28:0x0077, B:31:0x00aa, B:32:0x00ae, B:30:0x00a7, B:21:0x0062, B:23:0x0068, B:25:0x006c, B:26:0x0071, B:126:0x023f, B:127:0x0243, B:92:0x01a2, B:94:0x01b9, B:160:0x0288, B:120:0x0221, B:71:0x0158, B:73:0x015c, B:75:0x0162, B:83:0x017c, B:86:0x018d, B:87:0x0191, B:76:0x0167, B:78:0x016d, B:80:0x0171, B:81:0x0176, B:146:0x0269, B:147:0x026b, B:46:0x00f3, B:48:0x00f7, B:50:0x00fd, B:60:0x011a, B:61:0x0123, B:51:0x0102, B:53:0x0108, B:55:0x010c, B:56:0x0111, B:133:0x024f, B:134:0x0251, B:99:0x01cf, B:101:0x01d3, B:103:0x01d9, B:111:0x01f3, B:114:0x020c, B:115:0x0210, B:104:0x01de, B:106:0x01e4, B:108:0x01e8, B:109:0x01ed, B:153:0x0277, B:154:0x0279, B:37:0x00c1, B:39:0x00cc, B:41:0x00d2, B:140:0x025d, B:66:0x0134), top: B:200:0x0043, inners: #1, #2, #4, #6, #11, #12 }] */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0196 A[Catch: all -> 0x032c, TryCatch #5 {all -> 0x032c, blocks: (B:13:0x0043, B:15:0x0047, B:29:0x00a4, B:33:0x00b0, B:129:0x0245, B:165:0x0295, B:166:0x0298, B:34:0x00b3, B:36:0x00b9, B:42:0x00e0, B:142:0x025f, B:43:0x00e3, B:45:0x00e7, B:62:0x0125, B:136:0x0253, B:63:0x0128, B:65:0x012c, B:67:0x0145, B:68:0x0148, B:70:0x014c, B:84:0x0188, B:88:0x0193, B:149:0x026d, B:89:0x0196, B:91:0x019a, B:95:0x01bc, B:162:0x028a, B:96:0x01bf, B:98:0x01c3, B:112:0x0207, B:116:0x0212, B:156:0x027b, B:117:0x0215, B:119:0x0219, B:121:0x0230, B:16:0x0053, B:18:0x0057, B:20:0x005d, B:28:0x0077, B:31:0x00aa, B:32:0x00ae, B:30:0x00a7, B:21:0x0062, B:23:0x0068, B:25:0x006c, B:26:0x0071, B:126:0x023f, B:127:0x0243, B:92:0x01a2, B:94:0x01b9, B:160:0x0288, B:120:0x0221, B:71:0x0158, B:73:0x015c, B:75:0x0162, B:83:0x017c, B:86:0x018d, B:87:0x0191, B:76:0x0167, B:78:0x016d, B:80:0x0171, B:81:0x0176, B:146:0x0269, B:147:0x026b, B:46:0x00f3, B:48:0x00f7, B:50:0x00fd, B:60:0x011a, B:61:0x0123, B:51:0x0102, B:53:0x0108, B:55:0x010c, B:56:0x0111, B:133:0x024f, B:134:0x0251, B:99:0x01cf, B:101:0x01d3, B:103:0x01d9, B:111:0x01f3, B:114:0x020c, B:115:0x0210, B:104:0x01de, B:106:0x01e4, B:108:0x01e8, B:109:0x01ed, B:153:0x0277, B:154:0x0279, B:37:0x00c1, B:39:0x00cc, B:41:0x00d2, B:140:0x025d, B:66:0x0134), top: B:200:0x0043, inners: #1, #2, #4, #6, #11, #12 }] */
            /* JADX WARN: Removed duplicated region for block: B:91:0x019a A[Catch: all -> 0x032c, TRY_LEAVE, TryCatch #5 {all -> 0x032c, blocks: (B:13:0x0043, B:15:0x0047, B:29:0x00a4, B:33:0x00b0, B:129:0x0245, B:165:0x0295, B:166:0x0298, B:34:0x00b3, B:36:0x00b9, B:42:0x00e0, B:142:0x025f, B:43:0x00e3, B:45:0x00e7, B:62:0x0125, B:136:0x0253, B:63:0x0128, B:65:0x012c, B:67:0x0145, B:68:0x0148, B:70:0x014c, B:84:0x0188, B:88:0x0193, B:149:0x026d, B:89:0x0196, B:91:0x019a, B:95:0x01bc, B:162:0x028a, B:96:0x01bf, B:98:0x01c3, B:112:0x0207, B:116:0x0212, B:156:0x027b, B:117:0x0215, B:119:0x0219, B:121:0x0230, B:16:0x0053, B:18:0x0057, B:20:0x005d, B:28:0x0077, B:31:0x00aa, B:32:0x00ae, B:30:0x00a7, B:21:0x0062, B:23:0x0068, B:25:0x006c, B:26:0x0071, B:126:0x023f, B:127:0x0243, B:92:0x01a2, B:94:0x01b9, B:160:0x0288, B:120:0x0221, B:71:0x0158, B:73:0x015c, B:75:0x0162, B:83:0x017c, B:86:0x018d, B:87:0x0191, B:76:0x0167, B:78:0x016d, B:80:0x0171, B:81:0x0176, B:146:0x0269, B:147:0x026b, B:46:0x00f3, B:48:0x00f7, B:50:0x00fd, B:60:0x011a, B:61:0x0123, B:51:0x0102, B:53:0x0108, B:55:0x010c, B:56:0x0111, B:133:0x024f, B:134:0x0251, B:99:0x01cf, B:101:0x01d3, B:103:0x01d9, B:111:0x01f3, B:114:0x020c, B:115:0x0210, B:104:0x01de, B:106:0x01e4, B:108:0x01e8, B:109:0x01ed, B:153:0x0277, B:154:0x0279, B:37:0x00c1, B:39:0x00cc, B:41:0x00d2, B:140:0x025d, B:66:0x0134), top: B:200:0x0043, inners: #1, #2, #4, #6, #11, #12 }] */
            /* JADX WARN: Removed duplicated region for block: B:98:0x01c3 A[Catch: all -> 0x032c, TRY_LEAVE, TryCatch #5 {all -> 0x032c, blocks: (B:13:0x0043, B:15:0x0047, B:29:0x00a4, B:33:0x00b0, B:129:0x0245, B:165:0x0295, B:166:0x0298, B:34:0x00b3, B:36:0x00b9, B:42:0x00e0, B:142:0x025f, B:43:0x00e3, B:45:0x00e7, B:62:0x0125, B:136:0x0253, B:63:0x0128, B:65:0x012c, B:67:0x0145, B:68:0x0148, B:70:0x014c, B:84:0x0188, B:88:0x0193, B:149:0x026d, B:89:0x0196, B:91:0x019a, B:95:0x01bc, B:162:0x028a, B:96:0x01bf, B:98:0x01c3, B:112:0x0207, B:116:0x0212, B:156:0x027b, B:117:0x0215, B:119:0x0219, B:121:0x0230, B:16:0x0053, B:18:0x0057, B:20:0x005d, B:28:0x0077, B:31:0x00aa, B:32:0x00ae, B:30:0x00a7, B:21:0x0062, B:23:0x0068, B:25:0x006c, B:26:0x0071, B:126:0x023f, B:127:0x0243, B:92:0x01a2, B:94:0x01b9, B:160:0x0288, B:120:0x0221, B:71:0x0158, B:73:0x015c, B:75:0x0162, B:83:0x017c, B:86:0x018d, B:87:0x0191, B:76:0x0167, B:78:0x016d, B:80:0x0171, B:81:0x0176, B:146:0x0269, B:147:0x026b, B:46:0x00f3, B:48:0x00f7, B:50:0x00fd, B:60:0x011a, B:61:0x0123, B:51:0x0102, B:53:0x0108, B:55:0x010c, B:56:0x0111, B:133:0x024f, B:134:0x0251, B:99:0x01cf, B:101:0x01d3, B:103:0x01d9, B:111:0x01f3, B:114:0x020c, B:115:0x0210, B:104:0x01de, B:106:0x01e4, B:108:0x01e8, B:109:0x01ed, B:153:0x0277, B:154:0x0279, B:37:0x00c1, B:39:0x00cc, B:41:0x00d2, B:140:0x025d, B:66:0x0134), top: B:200:0x0043, inners: #1, #2, #4, #6, #11, #12 }] */
            @Override // p000X.C4L9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void COd() {
                Object obj;
                Object obj2;
                long j;
                boolean zA0F;
                InterfaceC875945w interfaceC875945w;
                String str;
                boolean zA00;
                Boolean bool;
                Object obj3;
                Boolean boolBZU;
                boolean zA002;
                Boolean bool2;
                Object obj4;
                Boolean boolBZU2;
                boolean zA003;
                Boolean bool3;
                Object obj5;
                Boolean boolBZU3;
                int i;
                boolean zA004;
                Boolean bool4;
                Object obj6;
                Boolean boolBZU4;
                C44621xf c44621xf = this.A00.A00;
                if (c44621xf != null) {
                    C34871er c34871er = c44621xf.A00;
                    CallerContext callerContext = C34871er.A1R;
                    FbUserSession fbUserSession = c34871er.A09;
                    if (fbUserSession == null) {
                        str = "fbUserSession";
                    } else {
                        Context context = c34871er.A05;
                        if (context != null) {
                            C3GA c3ga = (C3GA) C1Y5.A00("com_facebook_messaging_inbox_plugins_interfaces_fragment_pulltorefreshlistener_FragmentPullToRefreshListenerInterfaceSpec", "All", new Object[]{fbUserSession, context, c34871er.A0n});
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C3CH c3ch = c3ga.A00;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = c3ch.A07;
                            c1ye.A05("messaging.inbox.fragment.pulltorefreshlistener.FragmentPullToRefreshListenerInterfaceSpec", "onPullToRefresh");
                            try {
                                if (c3ch.A0B == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye2 = c3ch.A07;
                                    c1ye2.A02("messaging.inbox.fragment.core.pulltorefreshsound.InboxPullToRefreshSoundImplementation");
                                    try {
                                        try {
                                            C4H2 c4h2 = c3ch.A02;
                                            if (c4h2 == null || (boolBZU4 = c4h2.BZU("com.facebook.messaging.inbox.fragment.plugins.core.InboxFragmentCoreKillSwitch")) == null) {
                                                int i2 = C1Y5.A00;
                                                zA004 = (AbstractC39571o0.A00 != i2 || (bool4 = AbstractC39571o0.A01) == null) ? AbstractC39571o0.A00(c1ye2, atomicIntegerA15, i2) : bool4.booleanValue();
                                            } else {
                                                zA004 = boolBZU4.booleanValue();
                                            }
                                            if (zA004) {
                                                Context context2 = c3ch.A00;
                                                FbUserSession fbUserSession2 = c3ch.A01;
                                                C24750yX.A0G(context2, 1);
                                                C24750yX.A0G(fbUserSession2, 2);
                                                InboxPullToRefreshSoundImplementation inboxPullToRefreshSoundImplementation = new InboxPullToRefreshSoundImplementation();
                                                inboxPullToRefreshSoundImplementation.A00 = context2;
                                                inboxPullToRefreshSoundImplementation.A01 = fbUserSession2;
                                                inboxPullToRefreshSoundImplementation.A02 = C27791Ba.A00(context2, 131211);
                                                inboxPullToRefreshSoundImplementation.A04 = C273518x.A00(68226);
                                                inboxPullToRefreshSoundImplementation.A03 = C273518x.A00(16437);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c3ch.A06 = inboxPullToRefreshSoundImplementation;
                                                obj6 = C1Y5.A02;
                                            } else {
                                                obj6 = C1Y5.A03;
                                            }
                                            c3ch.A0B = obj6;
                                            C18P.A17(c1ye2);
                                            obj = c3ch.A0B;
                                            obj2 = C1Y5.A03;
                                            if (obj != obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.inbox.fragment.core.pulltorefreshsound.InboxPullToRefreshSoundImplementation", "onPullToRefresh");
                                                try {
                                                    try {
                                                        final InboxPullToRefreshSoundImplementation inboxPullToRefreshSoundImplementation2 = c3ch.A06;
                                                        Runnable runnable = new Runnable() { // from class: X.3WU
                                                            public static final String __redex_internal_original_name = "InboxPullToRefreshSoundImplementation$createOnRequestToPlayRefreshSoundRunnable$1";

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                InboxPullToRefreshSoundImplementation inboxPullToRefreshSoundImplementation3 = inboxPullToRefreshSoundImplementation2;
                                                                if (((AudioManager) C273418w.A0D(inboxPullToRefreshSoundImplementation3.A02)).isMusicActive()) {
                                                                    return;
                                                                }
                                                                ((C114775aW) C273418w.A0D(inboxPullToRefreshSoundImplementation3.A04)).A0C("recents_pull_down");
                                                            }
                                                        };
                                                        Future future = inboxPullToRefreshSoundImplementation2.A05;
                                                        if (future == null || future.isDone()) {
                                                            inboxPullToRefreshSoundImplementation2.A05 = ((ExecutorService) C273418w.A0D(inboxPullToRefreshSoundImplementation2.A03)).submit(runnable);
                                                        }
                                                        C18P.A18(c1ye);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = 820237276;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            if (c3ch.A09 != null) {
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye3 = c3ch.A07;
                                                c1ye3.A02("messaging.bugreporter.inbox.pulltorefreshlistener.InboxPullToRefreshListenerImplementation");
                                                try {
                                                    try {
                                                        C4H2 c4h22 = c3ch.A02;
                                                        if (c4h22 == null || (boolBZU3 = c4h22.BZU("com.facebook.messaging.bugreporter.plugins.inbox.BugreporterInboxKillSwitch")) == null) {
                                                            int i3 = C1Y5.A00;
                                                            zA003 = (AbstractC480829u.A00 != i3 || (bool3 = AbstractC480829u.A01) == null) ? AbstractC480829u.A00(c1ye3, atomicIntegerA15, i3) : bool3.booleanValue();
                                                        } else {
                                                            zA003 = boolBZU3.booleanValue();
                                                        }
                                                        if (zA003) {
                                                            c3ch.A04 = new InboxPullToRefreshListenerImplementation();
                                                            obj5 = C1Y5.A02;
                                                        } else {
                                                            obj5 = obj2;
                                                        }
                                                        c3ch.A09 = obj5;
                                                        C18P.A17(c1ye3);
                                                        if (c3ch.A09 != obj2) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.bugreporter.inbox.pulltorefreshlistener.InboxPullToRefreshListenerImplementation", "onPullToRefresh");
                                                            ((C40371pX) C273418w.A0D(c3ch.A04.A00)).A00("pull to refresh", C0RG.A01);
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (c3ch.A0C != null) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            C1YE c1ye4 = c3ch.A07;
                                                            c1ye4.A02("messaging.quickpromotion.threadlist.pulltorefreshlistener.InboxPullToRefreshListenerImplementation");
                                                            try {
                                                                try {
                                                                    C4H2 c4h23 = c3ch.A02;
                                                                    if (c4h23 == null || (boolBZU2 = c4h23.BZU("com.facebook.messaging.quickpromotion.plugins.threadlist.QuickpromotionThreadlistKillSwitch")) == null) {
                                                                        int i4 = C1Y5.A00;
                                                                        zA002 = (C22t.A00 != i4 || (bool2 = C22t.A01) == null) ? C22t.A00(c1ye4, atomicIntegerA15, i4) : bool2.booleanValue();
                                                                    } else {
                                                                        zA002 = boolBZU2.booleanValue();
                                                                    }
                                                                    if (zA002) {
                                                                        FbUserSession fbUserSession3 = c3ch.A01;
                                                                        C24750yX.A0G(fbUserSession3, 1);
                                                                        com.facebook.messaging.quickpromotion.plugins.threadlist.pulltorefreshlistener.InboxPullToRefreshListenerImplementation inboxPullToRefreshListenerImplementation = new com.facebook.messaging.quickpromotion.plugins.threadlist.pulltorefreshlistener.InboxPullToRefreshListenerImplementation();
                                                                        inboxPullToRefreshListenerImplementation.A00 = fbUserSession3;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c3ch.A08 = inboxPullToRefreshListenerImplementation;
                                                                        obj4 = C1Y5.A02;
                                                                    } else {
                                                                        obj4 = obj2;
                                                                    }
                                                                    c3ch.A0C = obj4;
                                                                    C18P.A17(c1ye4);
                                                                } catch (Exception e2) {
                                                                    c3ch.A0C = obj2;
                                                                    throw e2;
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
                                                            try {
                                                                if (c3ch.A0C != obj2) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.quickpromotion.threadlist.pulltorefreshlistener.InboxPullToRefreshListenerImplementation", "onPullToRefresh");
                                                                    try {
                                                                        Context context3 = c3ch.A00;
                                                                        AbstractC90674Kz abstractC90674Kz = c3ch.A03;
                                                                        C24750yX.A0G(context3, 0);
                                                                        C24750yX.A0G(abstractC90674Kz, 1);
                                                                        C4CH c4ch = ((AnonymousClass230) abstractC90674Kz.A00(68138)).A00;
                                                                        if (c4ch != null) {
                                                                            c4ch.CNM();
                                                                        }
                                                                        C18P.A18(c1ye);
                                                                    } catch (Exception e3) {
                                                                        throw e3;
                                                                    }
                                                                }
                                                                if (c3ch.A0A == null) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye = c3ch.A07;
                                                                    c1ye.A02("messaging.inbox.fragment.core.inboxpulltorefreshzerorating.InboxPullToRefreshZeroRatingImplementation");
                                                                    try {
                                                                        try {
                                                                            C4H2 c4h24 = c3ch.A02;
                                                                            if (c4h24 == null || (boolBZU = c4h24.BZU("com.facebook.messaging.inbox.fragment.plugins.core.InboxFragmentCoreKillSwitch")) == null) {
                                                                                int i5 = C1Y5.A00;
                                                                                zA00 = (AbstractC39571o0.A00 != i5 || (bool = AbstractC39571o0.A01) == null) ? AbstractC39571o0.A00(c1ye, atomicIntegerA15, i5) : bool.booleanValue();
                                                                            } else {
                                                                                zA00 = boolBZU.booleanValue();
                                                                            }
                                                                            if (zA00) {
                                                                                FbUserSession fbUserSession4 = c3ch.A01;
                                                                                C24750yX.A0G(fbUserSession4, 1);
                                                                                InboxPullToRefreshZeroRatingImplementation inboxPullToRefreshZeroRatingImplementation = new InboxPullToRefreshZeroRatingImplementation();
                                                                                inboxPullToRefreshZeroRatingImplementation.A00 = fbUserSession4;
                                                                                inboxPullToRefreshZeroRatingImplementation.A01 = C273518x.A00(16825);
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                c3ch.A05 = inboxPullToRefreshZeroRatingImplementation;
                                                                                obj3 = C1Y5.A02;
                                                                            } else {
                                                                                obj3 = obj2;
                                                                            }
                                                                            c3ch.A0A = obj3;
                                                                            C18P.A17(c1ye);
                                                                        } finally {
                                                                            th = th;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                            }
                                                                            i = -1763805368;
                                                                            C0CT.A00(j, i);
                                                                            throw th;
                                                                        }
                                                                    } catch (Exception e4) {
                                                                        c3ch.A0A = obj2;
                                                                        throw e4;
                                                                    }
                                                                }
                                                                if (c3ch.A0A != obj2) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.inbox.fragment.core.inboxpulltorefreshzerorating.InboxPullToRefreshZeroRatingImplementation", "onPullToRefresh");
                                                                    ((ZeroBalancePingController) C273418w.A0D(c3ch.A05.A01)).A07("inbox_pull_to_refresh");
                                                                    C18P.A18(c1ye);
                                                                }
                                                                c1ye.A00();
                                                                interfaceC875945w = c34871er.A0b;
                                                                if (interfaceC875945w == null) {
                                                                    interfaceC875945w.Cjl(RefreshCurrentData.A00);
                                                                    C35521g8 c35521g8 = c34871er.A0O;
                                                                    if (c35521g8 == null) {
                                                                        throw C18N.A0j();
                                                                    }
                                                                    C24750yX.A0G(C0RG.A01, 0);
                                                                    C37671jw c37671jw = c35521g8.A09;
                                                                    c37671jw.setValue(true);
                                                                    ScheduledFuture scheduledFuture = c37671jw.A00;
                                                                    if (scheduledFuture != null) {
                                                                        scheduledFuture.cancel(false);
                                                                    }
                                                                    c37671jw.A00 = ((ScheduledExecutorService) C273418w.A0D(c37671jw.A01)).schedule(c37671jw.A02, 1000L, TimeUnit.MILLISECONDS);
                                                                    long jA00 = C273418w.A00(c35521g8.A03);
                                                                    if (jA00 - c35521g8.A00 >= C18N.A0B(C31991Xn.A00(c35521g8.A05.A00), 72622687180686447L) * 1000) {
                                                                        c35521g8.A00 = jA00;
                                                                        C35541gA c35541gA = c35521g8.A07;
                                                                        C02M.A05("InboxLoaderCoordinator.refreshOnUserRequest", 922210305);
                                                                        try {
                                                                            C35651gL c35651gL = c35541gA.A01;
                                                                            if (c35651gL == null) {
                                                                                C24750yX.A0O("itemSupplierPluginLifecycle");
                                                                                throw C0RU.createAndThrow();
                                                                            }
                                                                            Iterator it = c35651gL.A01.iterator();
                                                                            while (it.hasNext()) {
                                                                                ((C35681gO) it.next()).A00.A00.Clw();
                                                                            }
                                                                            C02M.A00(1752268336);
                                                                            return;
                                                                        } catch (Throwable th3) {
                                                                            C02M.A00(-858510758);
                                                                            throw th3;
                                                                        }
                                                                    }
                                                                    return;
                                                                }
                                                                str = "publisher";
                                                            } finally {
                                                                th = th;
                                                                if (!zA0F) {
                                                                }
                                                                i = 820237276;
                                                                C0CT.A00(j, i);
                                                                throw th;
                                                            }
                                                        } else {
                                                            if (c3ch.A0C != obj2) {
                                                            }
                                                            if (c3ch.A0A == null) {
                                                            }
                                                            if (c3ch.A0A != obj2) {
                                                            }
                                                            c1ye.A00();
                                                            interfaceC875945w = c34871er.A0b;
                                                            if (interfaceC875945w == null) {
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        j = c1ye3.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } catch (Exception e5) {
                                                    c3ch.A09 = obj2;
                                                    throw e5;
                                                }
                                            } else {
                                                if (c3ch.A09 != obj2) {
                                                }
                                                if (c3ch.A0C != null) {
                                                }
                                            }
                                        } catch (Exception e6) {
                                            c3ch.A0B = C1Y5.A03;
                                            throw e6;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        j = c1ye2.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } else {
                                    obj = c3ch.A0B;
                                    obj2 = C1Y5.A03;
                                    if (obj != obj2) {
                                    }
                                    if (c3ch.A09 != null) {
                                    }
                                }
                                C0CT.A00(j, i);
                                throw th;
                            } catch (Throwable th6) {
                                c1ye.A00();
                                throw th6;
                            }
                        }
                        str = "themedContext";
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
            }
        };
    }
}
