package p000X;

import android.os.Debug;
import android.os.SystemClock;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0bb */
/* loaded from: classes.dex */
public final class C13290bb implements InterfaceC13260bY {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public RunnableC13340bg A04;
    public String A05;
    public LinkedList A06;
    public List A07;
    public boolean A08;
    public Class[] A09;
    public Class[] A0A;
    public long A0B;
    public C13320be A0C;
    public String A0D;

    @Override // p000X.InterfaceC13260bY
    public synchronized C13320be Ahi() {
        return this.A0C;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x002d A[Catch: all -> 0x0082, TryCatch #0 {, blocks: (B:78:0x0008, B:80:0x0010, B:81:0x0015, B:83:0x0019, B:85:0x001d, B:99:0x0050, B:102:0x0055, B:104:0x005b, B:106:0x005f, B:109:0x0064, B:110:0x0067, B:112:0x006b, B:114:0x006f, B:116:0x007a, B:97:0x004e, B:87:0x0021, B:89:0x002d, B:90:0x0034, B:92:0x003c, B:94:0x0042, B:95:0x0045), top: B:124:0x0008 }] */
    @Override // p000X.InterfaceC13250bX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bk8(C13320be c13320be) {
        LinkedList linkedList;
        synchronized (this) {
            this.A0C = null;
        }
        LinkedList linkedList2 = this.A06;
        synchronized (linkedList2) {
            if (c13320be.A05(this.A03)) {
                this.A02 = ((C13160bO) c13320be).A05;
                linkedList = this.A06;
                if (!linkedList.isEmpty()) {
                }
            } else {
                Class[] clsArr = this.A0A;
                int length = clsArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        Class cls = clsArr[i];
                        if (cls != null && ((C13160bO) c13320be).A09 == cls && ((C13160bO) c13320be).A07 == null) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        Class[] clsArr2 = this.A09;
                        int length2 = clsArr2.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length2) {
                                Class cls2 = clsArr2[i2];
                                if (cls2 != null && ((C13160bO) c13320be).A07 == cls2) {
                                    break;
                                } else {
                                    i2++;
                                }
                            } else {
                                if (c13320be.A02 != 0 || c13320be.A00 != 0 || ((C13160bO) c13320be).A02 - this.A02 >= 500) {
                                    break;
                                }
                                c13320be.A07();
                                linkedList2.removeFirst();
                            }
                        }
                    }
                }
                this.A02 = ((C13160bO) c13320be).A05;
                linkedList = this.A06;
                if (!linkedList.isEmpty()) {
                    long jUptimeMillis = SystemClock.uptimeMillis() - this.A00;
                    do {
                        C13320be c13320be2 = (C13320be) linkedList.peekLast();
                        if (c13320be2 != null) {
                            if (((C13160bO) c13320be2).A05 > jUptimeMillis) {
                                break;
                            }
                            c13320be2.A07();
                            linkedList.removeLast();
                        } else {
                            linkedList.removeLast();
                        }
                    } while (!linkedList.isEmpty());
                }
            }
        }
    }

    @Override // p000X.InterfaceC13250bX
    public void BkD(C13320be c13320be) {
        synchronized (this) {
            this.A0C = c13320be;
        }
        LinkedList linkedList = this.A06;
        synchronized (linkedList) {
            c13320be.A01++;
            linkedList.addFirst(c13320be);
        }
    }

    @Override // p000X.InterfaceC13260bY
    public void Bpf(String str) {
        this.A0D = str;
        RunnableC13340bg runnableC13340bg = this.A04;
        if (runnableC13340bg != null && !Debug.isDebuggerConnected()) {
            runnableC13340bg.A00(0L, false);
        }
        this.A0B = SystemClock.uptimeMillis();
    }

    @Override // p000X.InterfaceC13250bX
    public String getName() {
        return this.A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x0119 A[Catch: all -> 0x0274, TryCatch #0 {all -> 0x0274, blocks: (B:182:0x009d, B:184:0x00ab, B:186:0x00af, B:187:0x00b6, B:189:0x00ba, B:190:0x00c3, B:192:0x00cc, B:193:0x00d5, B:195:0x00dd, B:197:0x00e4, B:198:0x00e9, B:200:0x00f1, B:201:0x00f6, B:203:0x00fd, B:213:0x0119, B:215:0x0123, B:216:0x012f, B:218:0x0133, B:219:0x013f, B:220:0x0142, B:223:0x0154, B:237:0x0192, B:238:0x0197, B:239:0x01a9, B:241:0x01af, B:242:0x01b5, B:244:0x01ba, B:245:0x01bd, B:247:0x01c1, B:253:0x01da, B:255:0x01e3, B:256:0x01e9, B:258:0x01ef, B:262:0x0202, B:279:0x0265, B:280:0x0269, B:282:0x026f, B:254:0x01df, B:228:0x0164, B:230:0x016f, B:231:0x0174, B:233:0x017a, B:235:0x0184, B:236:0x018e, B:206:0x0103, B:209:0x010b), top: B:296:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0154 A[Catch: all -> 0x0274, TRY_ENTER, TryCatch #0 {all -> 0x0274, blocks: (B:182:0x009d, B:184:0x00ab, B:186:0x00af, B:187:0x00b6, B:189:0x00ba, B:190:0x00c3, B:192:0x00cc, B:193:0x00d5, B:195:0x00dd, B:197:0x00e4, B:198:0x00e9, B:200:0x00f1, B:201:0x00f6, B:203:0x00fd, B:213:0x0119, B:215:0x0123, B:216:0x012f, B:218:0x0133, B:219:0x013f, B:220:0x0142, B:223:0x0154, B:237:0x0192, B:238:0x0197, B:239:0x01a9, B:241:0x01af, B:242:0x01b5, B:244:0x01ba, B:245:0x01bd, B:247:0x01c1, B:253:0x01da, B:255:0x01e3, B:256:0x01e9, B:258:0x01ef, B:262:0x0202, B:279:0x0265, B:280:0x0269, B:282:0x026f, B:254:0x01df, B:228:0x0164, B:230:0x016f, B:231:0x0174, B:233:0x017a, B:235:0x0184, B:236:0x018e, B:206:0x0103, B:209:0x010b), top: B:296:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0164 A[Catch: all -> 0x0274, TryCatch #0 {all -> 0x0274, blocks: (B:182:0x009d, B:184:0x00ab, B:186:0x00af, B:187:0x00b6, B:189:0x00ba, B:190:0x00c3, B:192:0x00cc, B:193:0x00d5, B:195:0x00dd, B:197:0x00e4, B:198:0x00e9, B:200:0x00f1, B:201:0x00f6, B:203:0x00fd, B:213:0x0119, B:215:0x0123, B:216:0x012f, B:218:0x0133, B:219:0x013f, B:220:0x0142, B:223:0x0154, B:237:0x0192, B:238:0x0197, B:239:0x01a9, B:241:0x01af, B:242:0x01b5, B:244:0x01ba, B:245:0x01bd, B:247:0x01c1, B:253:0x01da, B:255:0x01e3, B:256:0x01e9, B:258:0x01ef, B:262:0x0202, B:279:0x0265, B:280:0x0269, B:282:0x026f, B:254:0x01df, B:228:0x0164, B:230:0x016f, B:231:0x0174, B:233:0x017a, B:235:0x0184, B:236:0x018e, B:206:0x0103, B:209:0x010b), top: B:296:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01af A[Catch: all -> 0x0274, TryCatch #0 {all -> 0x0274, blocks: (B:182:0x009d, B:184:0x00ab, B:186:0x00af, B:187:0x00b6, B:189:0x00ba, B:190:0x00c3, B:192:0x00cc, B:193:0x00d5, B:195:0x00dd, B:197:0x00e4, B:198:0x00e9, B:200:0x00f1, B:201:0x00f6, B:203:0x00fd, B:213:0x0119, B:215:0x0123, B:216:0x012f, B:218:0x0133, B:219:0x013f, B:220:0x0142, B:223:0x0154, B:237:0x0192, B:238:0x0197, B:239:0x01a9, B:241:0x01af, B:242:0x01b5, B:244:0x01ba, B:245:0x01bd, B:247:0x01c1, B:253:0x01da, B:255:0x01e3, B:256:0x01e9, B:258:0x01ef, B:262:0x0202, B:279:0x0265, B:280:0x0269, B:282:0x026f, B:254:0x01df, B:228:0x0164, B:230:0x016f, B:231:0x0174, B:233:0x017a, B:235:0x0184, B:236:0x018e, B:206:0x0103, B:209:0x010b), top: B:296:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x01c1 A[Catch: all -> 0x0274, TryCatch #0 {all -> 0x0274, blocks: (B:182:0x009d, B:184:0x00ab, B:186:0x00af, B:187:0x00b6, B:189:0x00ba, B:190:0x00c3, B:192:0x00cc, B:193:0x00d5, B:195:0x00dd, B:197:0x00e4, B:198:0x00e9, B:200:0x00f1, B:201:0x00f6, B:203:0x00fd, B:213:0x0119, B:215:0x0123, B:216:0x012f, B:218:0x0133, B:219:0x013f, B:220:0x0142, B:223:0x0154, B:237:0x0192, B:238:0x0197, B:239:0x01a9, B:241:0x01af, B:242:0x01b5, B:244:0x01ba, B:245:0x01bd, B:247:0x01c1, B:253:0x01da, B:255:0x01e3, B:256:0x01e9, B:258:0x01ef, B:262:0x0202, B:279:0x0265, B:280:0x0269, B:282:0x026f, B:254:0x01df, B:228:0x0164, B:230:0x016f, B:231:0x0174, B:233:0x017a, B:235:0x0184, B:236:0x018e, B:206:0x0103, B:209:0x010b), top: B:296:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0274 A[SYNTHETIC] */
    @Override // p000X.InterfaceC13260bY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String BFR(long j) {
        ArrayList arrayListA0v;
        boolean z;
        Integer num;
        Object obj;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Object obj2 = this.A0D;
            if (obj2 != null) {
                jSONObjectA15.put("interceptor_mode", obj2);
            }
            jSONObjectA15.put("history_start_uptime", this.A0B);
            jSONObjectA15.put(AsyncBroadcastReceiverObserver.CURRENT_UPTIME_MS, jUptimeMillis);
            jSONObjectA15.put("anr_received_uptime_ms", j);
            jSONObjectA15.put("from_anr_time_to_current", jUptimeMillis - j);
            long j2 = this.A00;
            jSONObjectA15.put("config_duration_ms", j2);
            jSONObjectA15.put("config_threshold_ms", this.A03);
            List list = this.A07;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC13140bM) it.next()).A02(jSONObjectA15, jUptimeMillis);
            }
            if (this.A08) {
                jSONObjectA15.put("exec_monitor_threshold_ms", this.A01);
            }
            JSONArray jSONArray = new JSONArray();
            jSONObjectA15.put("history", jSONArray);
            LinkedList linkedList = this.A06;
            synchronized (linkedList) {
                arrayListA0v = AnonymousClass001.A0v(linkedList);
                Iterator it2 = arrayListA0v.iterator();
                while (it2.hasNext()) {
                    ((C13320be) it2.next()).A01++;
                }
            }
            long j3 = jUptimeMillis - j2;
            Iterator it3 = arrayListA0v.iterator();
            while (it3.hasNext()) {
                C13320be c13320be = (C13320be) it3.next();
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                try {
                    JSONObject jSONObjectA153 = AnonymousClass001.A15();
                    if (((C13160bO) c13320be).A0A) {
                        jSONObjectA153.put("msg_target", c13320be.A07 == C0RG.A01 ? "nativePollOnce:bg" : "nativePollOnce");
                        jSONObjectA153.put("msg_what", 0);
                    } else {
                        Class cls = ((C13160bO) c13320be).A09;
                        if (cls != null) {
                            jSONObjectA153.put("msg_target", cls.getName());
                        }
                        Class cls2 = ((C13160bO) c13320be).A07;
                        if (cls2 != null) {
                            jSONObjectA153.put("msg_callback", cls2.getName());
                        }
                        jSONObjectA153.put("msg_what", ((C13160bO) c13320be).A00);
                        Class cls3 = ((C13160bO) c13320be).A08;
                        if (cls3 != null) {
                            jSONObjectA153.put("msg_obj", cls3.getName());
                        }
                        long j4 = ((C13160bO) c13320be).A06;
                        if (j4 > 0) {
                            long j5 = ((C13160bO) c13320be).A02 - j4;
                            if (j5 > 0) {
                                jSONObjectA153.put("wait_time_ms", j5);
                            }
                        }
                    }
                    long j6 = c13320be.A05;
                    if (j6 != -1) {
                        jSONObjectA153.put("msg_sequence", j6);
                    }
                    jSONObjectA152.put("msg", jSONObjectA153);
                    if (c13320be.A02 == 0) {
                        z = c13320be.A00 != 0;
                        if (z) {
                            JSONObject jSONObjectA154 = AnonymousClass001.A15();
                            int i = c13320be.A02;
                            if (i != 0) {
                                jSONObjectA154.put("touch_count", i);
                                jSONObjectA154.put("max_touch_delay", c13320be.A04);
                            }
                            int i2 = c13320be.A00;
                            if (i2 != 0) {
                                jSONObjectA154.put(E2eeLoggingConstants.ANNOTATION_KEY_COUNT, i2);
                                jSONObjectA154.put("max_key_delay", c13320be.A04);
                            }
                            jSONObjectA152.put("touch", jSONObjectA154);
                        }
                        long j7 = ((C13160bO) c13320be).A02;
                        long j8 = jUptimeMillis - j7;
                        long j9 = j - j7;
                        long j10 = -1;
                        if (AnonymousClass001.A1N((((C13160bO) c13320be).A05 > (-1L) ? 1 : (((C13160bO) c13320be).A05 == (-1L) ? 0 : -1)))) {
                            jSONObjectA152.put("current-running_ms", j8);
                            if (j > ((C13160bO) c13320be).A02) {
                                jSONObjectA152.put("sigquit-running_ms", j9);
                            }
                            C13580c5 c13580c5 = C13580c5.A03;
                            if (c13580c5 != null) {
                                C13090bH c13090bH = c13580c5.A00;
                                long[] jArr = c13090bH.A06;
                                if (C13090bH.A02(c13090bH, jArr)) {
                                    j10 = ((jArr[0] - c13090bH.A01) / 1000) / 1000;
                                }
                            }
                            jSONObjectA152.put("current-running_cpu_ms", j10);
                        } else {
                            jSONObjectA152.put("current-from_ms_ago", j8);
                            if (j > ((C13160bO) c13320be).A02 && j > j3) {
                                jSONObjectA152.put("sigquit-from_ms_ago", j9);
                            }
                            jSONObjectA152.put("duration_ms", c13320be.A01());
                            jSONObjectA152.put("duration_cpu_ms", c13320be.A00());
                        }
                        num = c13320be.A06;
                        if (num != C0RG.A00) {
                            switch (num.intValue()) {
                                case 1:
                                    obj = "bg";
                                    break;
                                case 2:
                                    obj = "fg";
                                    break;
                                default:
                                    obj = XplatRemoteAsset.UNKNOWN;
                                    break;
                            }
                            jSONObjectA152.put("app_finishing_status", obj);
                        }
                        if (c13320be.A0A == null) {
                            JSONArray jSONArray2 = new JSONArray();
                            long jA01 = AnonymousClass001.A1N((((C13160bO) c13320be).A05 > (-1L) ? 1 : (((C13160bO) c13320be).A05 == (-1L) ? 0 : -1))) ? c13320be.A01() : jUptimeMillis - ((C13160bO) c13320be).A02;
                            for (C13280ba c13280ba : c13320be.A0A) {
                                long j11 = ((C13160bO) c13320be).A02;
                                if (c13280ba.A02 - j11 < jA01) {
                                    JSONObject jSONObjectA155 = AnonymousClass001.A15();
                                    try {
                                        jSONObjectA155.put(TraceFieldType.StartTime, c13280ba.A02 - j11);
                                        jSONObjectA155.put("start_time_delay", c13280ba.A00);
                                        jSONObjectA155.put("time_spent_in_capture", c13280ba.A01 - c13280ba.A02);
                                        jSONObjectA155.put("is_capture_interrupted", c13280ba.A05);
                                        if (c13280ba.A07 != null) {
                                            JSONArray jSONArray3 = new JSONArray();
                                            for (StackTraceElement stackTraceElement : c13280ba.A07) {
                                                jSONArray3.put(stackTraceElement.toString());
                                            }
                                            jSONObjectA155.put("stack_trace", jSONArray3);
                                        }
                                        String str = c13280ba.A04;
                                        if (str != null) {
                                            jSONObjectA155.put("thread_state", str);
                                        }
                                        jSONObjectA155.put("app_status", c13280ba.A06 ? "fg" : "bg");
                                        AbstractC13570c4 abstractC13570c4 = c13280ba.A03;
                                        if (abstractC13570c4 != null) {
                                            abstractC13570c4.A00(jSONObjectA155);
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    jSONArray2.put(jSONObjectA155);
                                }
                            }
                            if (jSONArray2.length() > 0) {
                                jSONObjectA152.put("exec_record", jSONArray2);
                            }
                        }
                    } else {
                        if (z) {
                        }
                        long j72 = ((C13160bO) c13320be).A02;
                        long j82 = jUptimeMillis - j72;
                        long j92 = j - j72;
                        long j102 = -1;
                        if (AnonymousClass001.A1N((((C13160bO) c13320be).A05 > (-1L) ? 1 : (((C13160bO) c13320be).A05 == (-1L) ? 0 : -1)))) {
                        }
                        num = c13320be.A06;
                        if (num != C0RG.A00) {
                        }
                        if (c13320be.A0A == null) {
                        }
                    }
                } catch (Throwable unused2) {
                }
                jSONArray.put(jSONObjectA152);
                c13320be.A07();
            }
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                it4.next();
            }
        } catch (Throwable unused3) {
        }
        return jSONObjectA15.toString();
    }

    @Override // p000X.InterfaceC13260bY
    public void BkC(C13320be c13320be) {
    }
}
