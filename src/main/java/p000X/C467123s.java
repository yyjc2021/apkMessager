package p000X;

import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.23s */
/* loaded from: classes2.dex */
public final class C467123s {
    public final C273418w A05 = C273518x.A00(16397);
    public final C273418w A04 = C273518x.A00(67026);
    public final C273418w A09 = C273518x.A00(65750);
    public final C273418w A08 = C273518x.A00(16518);
    public final C273418w A07 = C273318u.A00(65785);
    public final C273418w A06 = C273518x.A00(16715);
    public final C273418w A03 = C273518x.A00(65783);
    public final C273418w A02 = C273318u.A00(67025);
    public final AtomicBoolean A0A = new AtomicBoolean(true);
    public final AnonymousClass243 A01 = new AnonymousClass243((AnonymousClass242) this.A03.A00.get(), (InterfaceC89564Ft) this.A06.A00.get(), false);
    public AnonymousClass243 A00 = new AnonymousClass243((AnonymousClass242) this.A03.A00.get(), (InterfaceC89564Ft) this.A06.A00.get(), true);

    public void A00(String str) {
        ((Executor) this.A05.A00.get()).execute(C0w1.A01(new Runnable(this) { // from class: X.245
            public static final String __redex_internal_original_name = "AppJobsSchedulerImpl$onTrigger$1";
            public final /* synthetic */ long A00;
            public final /* synthetic */ C467123s A01;
            public final /* synthetic */ String A02;

            public AnonymousClass245(C467123s this, String str2, long j) {
                str = str2;
                this.A01 = this;
                j = j;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:101:0x00c5  */
            /* JADX WARN: Removed duplicated region for block: B:102:0x00cd  */
            /* JADX WARN: Removed duplicated region for block: B:103:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x00f0  */
            /* JADX WARN: Removed duplicated region for block: B:116:0x00fb  */
            /* JADX WARN: Removed duplicated region for block: B:119:0x0107  */
            /* JADX WARN: Removed duplicated region for block: B:120:0x010a  */
            /* JADX WARN: Removed duplicated region for block: B:121:0x010d  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x0117  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x0121  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x012d  */
            /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0035  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x006c  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x0092  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x00aa  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x00b5  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x00bc  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                String[] strArr;
                long j;
                int iHashCode;
                String str2;
                C0M4 c0m4;
                String str3;
                boolean zEquals;
                C62112rg c62112rgA00;
                String str4 = str;
                C467123s c467123s = this.A01;
                if (!C24750yX.areEqual(str4, "login_complete")) {
                    if (C24750yX.areEqual(str4, "logout_complete")) {
                        strArr = new String[]{"com.facebook.video.bgaudio.BgAudioPlayerService"};
                    }
                    j = j;
                    iHashCode = str4.hashCode();
                    int i = 3;
                    switch (iHashCode) {
                        case -1548185592:
                            str2 = "login_queries_complete";
                            if (!str4.equals(str2)) {
                                i = 0;
                                break;
                            }
                            break;
                        case -1466853626:
                            str2 = "action_network_connectivity_changed";
                            if (!str4.equals(str2)) {
                            }
                            break;
                        case -1210009265:
                            if (str4.equals("login_complete")) {
                                i = 9;
                                break;
                            }
                            break;
                        case -1007622066:
                            str2 = "logout_complete";
                            if (!str4.equals(str2)) {
                            }
                            break;
                        case -494931790:
                            if (str4.equals("app_foregrounded_immediate")) {
                                i = 44;
                                break;
                            }
                            break;
                        case 130218923:
                            if (str4.equals("app_backgrounded")) {
                                i = 15;
                                break;
                            }
                            break;
                    }
                    AnonymousClass243 anonymousClass243 = c467123s.A00;
                    c0m4 = c467123s.A07.A00;
                    anonymousClass243.A01((C467924a) c0m4.get(), str4, i, j);
                    if ("app_foregrounded".equals(str4) && c467123s.A0A.compareAndSet(true, false)) {
                        c467123s.A01.A01((C467924a) c0m4.get(), "first_app_foregrounded", 94, j);
                    }
                    int i2 = 2;
                    switch (iHashCode) {
                        case -1548185592:
                            if (!str4.equals("login_queries_complete")) {
                                i2 = 0;
                                break;
                            } else {
                                i2 = 10;
                                break;
                            }
                        case -1466853626:
                            zEquals = str4.equals("action_network_connectivity_changed");
                            if (!zEquals) {
                            }
                            break;
                        case -1210009265:
                            if (str4.equals("login_complete")) {
                                i2 = 50;
                                break;
                            }
                            break;
                        case -1007622066:
                            zEquals = str4.equals("logout_complete");
                            i2 = 6;
                            if (!zEquals) {
                            }
                            break;
                        case -240517244:
                            str3 = "native_newsfeed_exit";
                            zEquals = str4.equals(str3);
                            i2 = 1;
                            if (!zEquals) {
                            }
                            break;
                        case 453279:
                            if (str4.equals("application_init")) {
                                i2 = HucClient.BODY_UPLOAD_TIMEOUT_SECONDS;
                                break;
                            }
                            break;
                        case 130218923:
                            if (str4.equals("app_backgrounded")) {
                                i2 = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
                                break;
                            }
                            break;
                        case 566124160:
                            if (str4.equals("app_foregrounded")) {
                                i2 = 93;
                                break;
                            }
                            break;
                        case 1133612338:
                            str3 = "native_newsfeed_enter";
                            zEquals = str4.equals(str3);
                            i2 = 1;
                            if (!zEquals) {
                            }
                            break;
                        case 1887609903:
                            if (str4.equals("first_app_foregrounded")) {
                                i2 = 94;
                                break;
                            }
                            break;
                    }
                    AnonymousClass243 anonymousClass2432 = c467123s.A01;
                    anonymousClass2432.A01((C467924a) c0m4.get(), str4, i2, j);
                    c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c467123s.A08.A00.get()), C1OD.A02, "appjobs_android_trigger_fired");
                    if (c62112rgA00.isSampled()) {
                        return;
                    }
                    c62112rgA00.A7f("trigger_name", str4);
                    c62112rgA00.A69("num_fg_bg_triggers_in_queue", Integer.valueOf(anonymousClass2432.A00.get()));
                    c62112rgA00.Beo();
                    return;
                }
                strArr = new String[0];
                C24750yX.A0C(Arrays.toString(strArr));
                if (0 < strArr.length && strArr[0].equals("com.facebook.video.bgaudio.BgAudioPlayerService")) {
                    AbstractC105714xv.A00.clear();
                }
                j = j;
                iHashCode = str4.hashCode();
                int i3 = 3;
                switch (iHashCode) {
                    case -1548185592:
                        break;
                    case -1466853626:
                        break;
                    case -1210009265:
                        break;
                    case -1007622066:
                        break;
                    case -494931790:
                        break;
                    case 130218923:
                        break;
                }
                AnonymousClass243 anonymousClass2433 = c467123s.A00;
                c0m4 = c467123s.A07.A00;
                anonymousClass2433.A01((C467924a) c0m4.get(), str4, i3, j);
                if ("app_foregrounded".equals(str4)) {
                    c467123s.A01.A01((C467924a) c0m4.get(), "first_app_foregrounded", 94, j);
                }
                int i22 = 2;
                switch (iHashCode) {
                    case -1548185592:
                        break;
                    case -1466853626:
                        break;
                    case -1210009265:
                        break;
                    case -1007622066:
                        break;
                    case -240517244:
                        break;
                    case 453279:
                        break;
                    case 130218923:
                        break;
                    case 566124160:
                        break;
                    case 1133612338:
                        break;
                    case 1887609903:
                        break;
                }
                AnonymousClass243 anonymousClass24322 = c467123s.A01;
                anonymousClass24322.A01((C467924a) c0m4.get(), str4, i22, j);
                c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c467123s.A08.A00.get()), C1OD.A02, "appjobs_android_trigger_fired");
                if (c62112rgA00.isSampled()) {
                }
            }
        }, "AppJobsSchedulerImpl", ReqContextTypeResolver.sProvider == null ? 0 : 4));
    }
}
