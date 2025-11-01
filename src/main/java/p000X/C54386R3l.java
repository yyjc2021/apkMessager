package p000X;

import android.content.Context;
import android.os.Process;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector;
import com.facebook.common.fury.reliability.sapienz.StackTraceChainCreator;
import com.facebook.common.fury.reliability.sapienz.StackTraceReportCreator;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.R3l, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54386R3l implements InterfaceC17040jX {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ SapienzStacktraceFlowCollector A01;

    public C54386R3l(Context context, SapienzStacktraceFlowCollector sapienzStacktraceFlowCollector) {
        this.A01 = sapienzStacktraceFlowCollector;
        this.A00 = context;
    }

    public static ArrayList A00(C23670vf c23670vf, List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ReqContext reqContext = ((C23670vf) it.next()).A04;
            mapA0w.put(StackTraceChainCreator.A00(reqContext.getCurrentTid(), reqContext.getCurrentSeqId()), StackTraceChainCreator.A00(reqContext.getParentTid(), reqContext.getParentSeqId()));
        }
        ReqContext reqContext2 = c23670vf.A04;
        Object objA00 = StackTraceChainCreator.A00(reqContext2.getParentTid(), reqContext2.getParentSeqId());
        HashSet hashSetA0x = AnonymousClass001.A0x();
        while (mapA0w.containsKey(objA00)) {
            hashSetA0x.add(objA00);
            Object obj = mapA0w.get(objA00);
            mapA0w.remove(objA00);
            objA00 = obj;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C23670vf c23670vf2 = (C23670vf) it2.next();
            ReqContext reqContext3 = c23670vf2.A04;
            if (hashSetA0x.contains(StackTraceChainCreator.A00(reqContext3.getCurrentTid(), reqContext3.getCurrentSeqId()))) {
                arrayListA0t.add(c23670vf2);
            }
        }
        return arrayListA0t;
    }

    public static JSONObject A01(ArrayList arrayList) throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 2);
            jSONObjectA15.put("event_chain_size", arrayList.size());
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                C23670vf c23670vf = (C23670vf) arrayList.get(i);
                boolean zA1P = AnonymousClass001.A1P(i, size - 1);
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C18M.A00(257));
                long j = c23670vf.A03;
                String str = simpleDateFormat.format(new Date(j));
                int i2 = c23670vf.A01;
                String str2 = c23670vf.A05;
                long j2 = c23670vf.A02;
                jSONObjectA152.put("time", j);
                jSONObjectA152.put("date", str);
                jSONObjectA152.put("event_type", i2 != 3 ? i2 != 4 ? i2 != 5 ? "UNKNOWN_REASON" : "REQ_CONTEXT_FAIL" : "REQ_CONTEXT_DEACTIVATION" : "REQ_CONTEXT_ACTIVATION");
                jSONObjectA152.put("thread_name", str2);
                jSONObjectA152.put("thread_id", j2);
                ReqContext reqContext = c23670vf.A04;
                jSONObjectA152.put("req_context_tag", reqContext.getTag());
                String strResolveType = ReqContextTypeResolver.resolveType(reqContext.getType());
                if (strResolveType == null) {
                    strResolveType = "UNKNOWN_TYPE";
                }
                jSONObjectA152.put("req_context_type", strResolveType);
                jSONObjectA152.put("req_context_flag_is_direct", reqContext.isFlagOn(1));
                jSONObjectA152.put("req_context_flag_is_point", reqContext.isFlagOn(2));
                AbstractC50867Og2.A0y(reqContext, jSONObjectA152);
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) SapienzStacktraceFlowCollector.A07.get(reqContext);
                if (stackTraceElementArr != null) {
                    AbstractC53795QbR.A02(zA1P ? Arrays.asList(stackTraceElementArr) : AbstractC53795QbR.A00(stackTraceElementArr), jSONObjectA152);
                }
                jSONArrayA12.put(jSONObjectA152);
            }
            jSONObjectA15.put("event_chain", jSONArrayA12);
            return jSONObjectA15;
        } catch (JSONException e) {
            C18960nH.A0H("StacktraceFlowCollectorUtil", "Error in formatReport. JSON exception while formatting report", e);
            return null;
        }
    }

    @Override // p000X.InterfaceC17040jX
    public void BR5(Thread thread, Throwable th) throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C23670vf c23670vf;
        String str;
        JSONObject jSONObjectA01;
        Throwable th2;
        SapienzStacktraceFlowCollector sapienzStacktraceFlowCollector = this.A01;
        boolean z = SapienzStacktraceFlowCollector.A09;
        if (sapienzStacktraceFlowCollector.isStackTraceReportCreationStarted.compareAndSet(false, true)) {
            C23680vh c23680vh = sapienzStacktraceFlowCollector.A03;
            c23680vh.A02 = C0w0.NONE;
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(this.A00);
            if (SapienzStacktraceFlowCollector.A08 && !SapienzStacktraceFlowCollector.A09) {
                try {
                    ArrayList arrayListA0v = AnonymousClass001.A0v(c23680vh.A01);
                    C18960nH.A0E("com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector", AbstractC10760Rg.A0i("There are ", " unprocessed events in the queue", arrayListA0v.size()));
                    if (!arrayListA0v.isEmpty()) {
                        Context context = sapienzStacktraceFlowCollector.A02;
                        Map map = SapienzStacktraceFlowCollector.A07;
                        RunnableC54725RKi runnableC54725RKi = new RunnableC54725RKi();
                        runnableC54725RKi.A01 = arrayListA0v;
                        runnableC54725RKi.A00 = context;
                        runnableC54725RKi.A02 = map;
                        runnableC54725RKi.A03 = false;
                        sapienzStacktraceFlowCollector.A00.execute(runnableC54725RKi);
                    }
                    ExecutorService executorService = sapienzStacktraceFlowCollector.A00;
                    executorService.shutdown();
                    int i = SapienzStacktraceFlowCollector.A06;
                    if (!executorService.awaitTermination(i, TimeUnit.SECONDS)) {
                        C18960nH.A0E("com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector", AbstractC10760Rg.A0i("Fury events file writer threads couldn't finish in ", " seconds!", i));
                        return;
                    }
                    C47P c47p = StackTraceReportCreator.A08;
                    Context context2 = sapienzStacktraceFlowCollector.A02;
                    String str2 = sapienzStacktraceFlowCollector.A04;
                    Thread threadCurrentThread = Thread.currentThread();
                    int iMyTid = Process.myTid();
                    StackTraceReportCreator stackTraceReportCreator = new StackTraceReportCreator();
                    stackTraceReportCreator.A02 = fbUserSessionA0N;
                    stackTraceReportCreator.A04 = thread;
                    stackTraceReportCreator.A06 = th;
                    stackTraceReportCreator.A01 = context2;
                    stackTraceReportCreator.A03 = str2;
                    stackTraceReportCreator.A05 = threadCurrentThread;
                    stackTraceReportCreator.A00 = iMyTid;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    sapienzStacktraceFlowCollector.A01.execute(stackTraceReportCreator);
                    return;
                } catch (InterruptedException e) {
                    C18960nH.A0Q("com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector", e, "Failed while waiting for fury writer threads to finish");
                    return;
                }
            }
            Map map2 = SapienzStacktraceFlowCollector.A07;
            Context context3 = sapienzStacktraceFlowCollector.A02;
            String str3 = sapienzStacktraceFlowCollector.A04;
            ArrayList arrayListA0v2 = AnonymousClass001.A0v(c23680vh.A01);
            int size = arrayListA0v2.size();
            loop0: while (true) {
                size--;
                if (size < 0) {
                    c23670vf = null;
                    break;
                }
                c23670vf = (C23670vf) arrayListA0v2.get(size);
                if (c23670vf.A01 == 5 && (th2 = c23670vf.A06) != null) {
                    for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                        if (th2 == cause) {
                            break loop0;
                        }
                    }
                }
            }
            str = "Fury can't find a chain for this crash";
            if (c23670vf != null) {
                ArrayList arrayListA00 = A00(c23670vf, arrayListA0v2);
                arrayListA00.add(c23670vf);
                if (arrayListA00.size() > 1) {
                    jSONObjectA01 = A01(arrayListA00);
                    str = jSONObjectA01 == null ? "Report couldn't be created" : "Fury can't find a chain for this crash";
                }
                C18960nH.A0E("com.facebook.common.fury.reliability.sapienz.StackTraceChainCreator", str);
                return;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            StackTraceElement[] stackTrace = th.getStackTrace();
            int size2 = arrayListA0v2.size() - 1;
            int i2 = 0;
            loop2: while (true) {
                if (size2 < 0) {
                    break;
                }
                C23670vf c23670vf2 = (C23670vf) arrayListA0v2.get(size2);
                if (c23670vf2.A02 == thread.getId() && c23670vf2.A01 == 3) {
                    if (!map2.containsKey(c23670vf2.A04)) {
                        break;
                    }
                    StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) map2.get(c23670vf2.A04);
                    int length = stackTrace.length;
                    int length2 = stackTraceElementArr.length;
                    int i3 = 0;
                    int i4 = 0;
                    while (stackTrace[(length - 1) - i3].equals(stackTraceElementArr[(length2 - 1) - i4])) {
                        i3++;
                        i4++;
                        if (i3 == length) {
                            arrayListA0t.clear();
                            arrayListA0t.add(c23670vf2);
                            break loop2;
                        }
                    }
                    if (i2 < i3) {
                        arrayListA0t.clear();
                        arrayListA0t.add(c23670vf2);
                        i2 = i3;
                    } else if (i2 == i3 && i3 != 0) {
                        arrayListA0t.add(c23670vf2);
                    }
                }
                size2--;
            }
            if (arrayListA0t.size() == 0 || arrayListA0t.size() != 1) {
                return;
            }
            C23670vf c23670vf3 = (C23670vf) arrayListA0t.get(0);
            StackTraceElement[] stackTraceElementArr2 = (StackTraceElement[]) map2.get(c23670vf3.A04);
            if (stackTraceElementArr2 != null) {
                StackTraceElement[] stackTrace2 = th.getStackTrace();
                int length3 = stackTraceElementArr2.length;
                int length4 = stackTrace2.length;
                String[] strArr = {"com.android.internal.os.ZygoteInit", "java.lang.reflect", "android.os.Looper", "android.os.Handler", AbstractC44809L6o.A00(318)};
                int i5 = 0;
                int i6 = 0;
                while (stackTraceElementArr2[(length3 - i5) - 1].equals(stackTrace2[(length4 - i6) - 1])) {
                    String className = stackTraceElementArr2[(length3 - i5) - 1].getClassName();
                    int i7 = 0;
                    while (!className.contains(strArr[i7])) {
                        i7++;
                        if (i7 >= 5) {
                            ArrayList arrayListA002 = A00(c23670vf3, arrayListA0v2);
                            if (arrayListA002.size() > 1) {
                                jSONObjectA01 = A01(arrayListA002);
                                if (jSONObjectA01 == null) {
                                    return;
                                }
                            }
                        }
                    }
                    i5++;
                    i6++;
                    if (i5 == length3 || i6 == length4) {
                        break;
                    }
                }
                str = "Found event doesn't contain useful stacktrace information";
            } else {
                str = "Found event doesn't contain useful stacktrace information";
            }
            C18960nH.A0E("com.facebook.common.fury.reliability.sapienz.StackTraceChainCreator", str);
            return;
            AbstractC53795QbR.A01(context3, str3, jSONObjectA01);
        }
    }
}
