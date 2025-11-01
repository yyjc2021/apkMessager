package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.papaya.log.LogSink;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.5iW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118725iW extends LogSink {
    public FbUserSession A00;
    public C0M4 A01;
    public String A02;
    public Map A03;
    public boolean A04;

    public static void A00(C118725iW c118725iW) {
        Map map = c118725iW.A03;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            List list = (List) entryA13.getValue();
            if (list.size() == 1) {
                C18N.A0V(c118725iW.A01).markerAnnotate(188224997, AnonymousClass001.A0j(entryA13), C18N.A0w(list, 0));
            } else {
                C18N.A0V(c118725iW.A01).markerAnnotate(188224997, AnonymousClass001.A0j(entryA13), C18N.A1b(list, 0));
            }
        }
        map.clear();
    }

    public synchronized void A01() {
        A00(this);
        C18N.A0V(this.A01).markerEnd(188224997, this.A04 ? (short) 3 : (short) 2);
    }

    public synchronized void A02() {
        this.A04 = false;
        C0M4 c0m4 = this.A01;
        C18N.A0V(c0m4).markerEnd(188224997, (short) 4);
        C18N.A0V(c0m4).markerStart(188224997, false);
        A03("population", this.A02);
    }

    public synchronized void A03(String str, String str2) {
        Map map = this.A03;
        if (!map.containsKey(str)) {
            map.put(str, AnonymousClass001.A0t());
        }
        List list = (List) map.get(str);
        Preconditions.checkNotNull(list);
        list.add(str2);
    }

    public synchronized void A04(Throwable th) {
        String message = (th.getCause() == null || AbstractC93744aC.A0w(th) == null) ? th.getMessage() : AbstractC93744aC.A0w(th);
        if (message != null) {
            C18N.A0V(this.A01).markerAnnotate(188224997, "java_failure_reason", message);
        }
        A00(this);
        C18N.A0V(this.A01).markerEnd(188224997, this.A04 ? (short) 3 : (short) 2);
    }

    @Override // com.facebook.papaya.log.LogSink
    public synchronized void event(long j, long j2, long j3, int i, Map map, String str) {
        int i2;
        String str2;
        for (Integer num : C0RG.A00(30)) {
            switch (num.intValue()) {
                case 1:
                    i2 = 1;
                    break;
                case 2:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 3;
                    break;
                case 4:
                    i2 = 4;
                    break;
                case 5:
                    i2 = 5;
                    break;
                case 6:
                    i2 = 6;
                    break;
                case 7:
                    i2 = 7;
                    break;
                case 8:
                    i2 = 8;
                    break;
                case 9:
                    i2 = 9;
                    break;
                case 10:
                    i2 = 10;
                    break;
                case 11:
                    i2 = 11;
                    break;
                case 12:
                    i2 = 12;
                    break;
                case 13:
                    i2 = 13;
                    break;
                case 14:
                    i2 = 14;
                    break;
                case 15:
                    i2 = 15;
                    break;
                case 16:
                    i2 = 16;
                    break;
                case 17:
                    i2 = 17;
                    break;
                case 18:
                    i2 = 18;
                    break;
                case 19:
                    i2 = 19;
                    break;
                case 20:
                    i2 = 20;
                    break;
                case 21:
                    i2 = 21;
                    break;
                case 22:
                    i2 = 22;
                    break;
                case 23:
                    i2 = 23;
                    break;
                case 24:
                    i2 = 24;
                    break;
                case 25:
                    i2 = 25;
                    break;
                case 26:
                    i2 = 26;
                    break;
                case 27:
                    i2 = 27;
                    break;
                case 28:
                    i2 = 28;
                    break;
                case 29:
                    i2 = 29;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            if (i2 == i) {
                C0M4 c0m4 = this.A01;
                QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                switch (num.intValue()) {
                    case 1:
                        str2 = "SUBMIT";
                        break;
                    case 2:
                        str2 = "SUBMIT_FINISH";
                        break;
                    case 3:
                        str2 = "LAUNCH";
                        break;
                    case 4:
                        str2 = "START";
                        break;
                    case 5:
                        str2 = "MATCH";
                        break;
                    case 6:
                        str2 = "MATCH_REJECTED";
                        break;
                    case 7:
                        str2 = "CHECKIN";
                        break;
                    case 8:
                        str2 = "CHECKIN_ACCEPTED";
                        break;
                    case 9:
                        str2 = "CHECKIN_REJECTED";
                        break;
                    case 10:
                        str2 = "DOWNLOAD_DATASET";
                        break;
                    case 11:
                        str2 = "DOWNLOAD_TASK";
                        break;
                    case 12:
                        str2 = "EXECUTE";
                        break;
                    case 13:
                        str2 = "EXECUTE_FINISH";
                        break;
                    case 14:
                        str2 = "REPORT";
                        break;
                    case 15:
                        str2 = "UPLOAD";
                        break;
                    case 16:
                        str2 = "FINISH";
                        break;
                    case 17:
                        str2 = "CANCEL";
                        break;
                    case 18:
                        str2 = "TERMINATE";
                        break;
                    case 19:
                        str2 = "KILL_PROCESS";
                        break;
                    case 20:
                        str2 = "EARLY_TERMINATE";
                        break;
                    case 21:
                        str2 = "PUBLISH";
                        break;
                    case 22:
                        str2 = "BATCH_PROCESSING_START";
                        break;
                    case 23:
                        str2 = "BATCH_PROCESSING_FINISH";
                        break;
                    case 24:
                        str2 = "BATCH_CHECKIN";
                        break;
                    case 25:
                        str2 = "BATCH_FILTER";
                        break;
                    case 26:
                        str2 = "BATCH_SHARD";
                        break;
                    case 27:
                        str2 = "BATCH_EXECUTE";
                        break;
                    case 28:
                        str2 = "BATCH_SECURE_AGGREGATION_FETCH";
                        break;
                    case 29:
                        str2 = "BATCH_REPORT";
                        break;
                    default:
                        str2 = "ERROR";
                        break;
                }
                quickPerformanceLoggerA0V.markerPoint(188224997, str2);
                if (map != null && !map.isEmpty()) {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        if (!C7WB.A00.contains(entryA13.getKey())) {
                            A03(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                        }
                    }
                }
                if (num == C0RG.A00) {
                    if (!TextUtils.isEmpty(str)) {
                        A03("failure_reason", str);
                    }
                    this.A04 = true;
                } else if (num == C0RG.A09 && !TextUtils.isEmpty(str)) {
                    A03("cancel_reason", str);
                } else if (num == C0RG.A0u && !TextUtils.isEmpty(str)) {
                    A03("rejection_reason", str);
                } else if (num == C0RG.A0B) {
                    C18N.A0V(c0m4).markerEnd(188224997, (short) 105);
                }
            }
        }
        throw AnonymousClass001.A0L("Unsupported event!");
    }

    @Override // com.facebook.papaya.log.LogSink
    public void log(long j, long j2, long j3, int i, String str, int i2, String str2) {
    }
}
