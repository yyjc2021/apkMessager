package com.facebook.common.fury.reliability.sapienz;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50867Og2;
import p000X.AbstractC53795QbR;
import p000X.AbstractC78133k5;
import p000X.AbstractC79203mA;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C23670vf;
import p000X.C23760vs;
import p000X.C36V;
import p000X.C38441lR;
import p000X.C47P;
import p000X.PJT;
import p000X.RKO;

/* loaded from: classes10.dex */
public final class StackTraceReportCreator implements Runnable {
    public static ReqContext A07;
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public String A03;
    public Thread A04;
    public Thread A05;
    public Throwable A06;
    public static Map parentCtxIds = AnonymousClass001.A0w();
    public static C47P A08 = new C47P();

    static {
        C36V c36v = new C36V();
        CustomEventDeserializer customEventDeserializer = new CustomEventDeserializer();
        PJT pjt = c36v._deserializers;
        if (pjt == null) {
            pjt = new PJT();
            c36v._deserializers = pjt;
        }
        RKO rko = new RKO(C23670vf.class);
        HashMap mapA0w = pjt._classMappings;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            pjt._classMappings = mapA0w;
        }
        mapA0w.put(rko, customEventDeserializer);
        A08.A0W(c36v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0123 A[EDGE_INSN: B:124:0x0123->B:51:0x0123 BREAK  A[LOOP:3: B:44:0x00f8->B:127:0x00f8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc A[LOOP:2: B:38:0x00c4->B:40:0x00cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0101 A[Catch: all -> 0x0127, TryCatch #2 {all -> 0x0127, blocks: (B:43:0x00e9, B:44:0x00f8, B:46:0x0101, B:48:0x010b, B:50:0x011f), top: B:95:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0168 A[Catch: JSONException -> 0x022a, TRY_LEAVE, TryCatch #4 {JSONException -> 0x022a, blocks: (B:59:0x0149, B:61:0x0168, B:63:0x0174, B:64:0x0196, B:74:0x01b8, B:77:0x01e0, B:79:0x01fa, B:81:0x0200, B:82:0x0208, B:85:0x0216, B:84:0x0211, B:86:0x021d), top: B:98:0x0149, inners: #7 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ReqContext reqContext;
        FileInputStream fileInputStream;
        AbstractC78133k5 abstractC78133k5A0I;
        Thread thread = this.A04;
        Throwable th = this.A06;
        Context context = this.A01;
        String str = this.A03;
        Thread thread2 = this.A05;
        int i = this.A00;
        File fileA0F = AnonymousClass001.A0F(context.getFilesDir(), "fury_events.txt");
        try {
            fileInputStream = new FileInputStream(fileA0F);
        } catch (AbstractC79203mA | IOException unused) {
            fileA0F.getName();
        }
        try {
            AbstractC78133k5 abstractC78133k5A0I2 = new C38441lR(null).A0I(fileInputStream);
            abstractC78133k5A0I2.A1t(A08);
            abstractC78133k5A0I2.A22();
            while (true) {
                if (!abstractC78133k5A0I2.A1U()) {
                    fileInputStream.close();
                    break;
                }
                C23670vf c23670vf = (C23670vf) abstractC78133k5A0I2.A1G(C23670vf.class);
                if (c23670vf != null) {
                    reqContext = c23670vf.A04;
                    parentCtxIds.put(StackTraceChainCreator.A00(reqContext.getCurrentTid(), reqContext.getCurrentSeqId()), StackTraceChainCreator.A00(reqContext.getParentTid(), reqContext.getParentSeqId()));
                    abstractC78133k5A0I2.A22();
                    int i2 = c23670vf.A01;
                    if (i2 == 5) {
                        Throwable th2 = c23670vf.A06;
                        if (th2 != null) {
                            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                                if (th2 == cause) {
                                    fileInputStream.close();
                                    if (reqContext == null) {
                                        break;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    } else if (thread2 == thread && i2 == 3 && c23670vf.A04.getCurrentTid() == i) {
                        A07 = reqContext;
                    }
                }
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            String strA00 = StackTraceChainCreator.A00(reqContext.getParentTid(), reqContext.getParentSeqId());
            HashSet hashSetA0x = AnonymousClass001.A0x();
            while (parentCtxIds.containsKey(strA00)) {
                hashSetA0x.add(strA00);
                Object obj = parentCtxIds.get(strA00);
                parentCtxIds.remove(strA00);
                strA00 = obj;
            }
            File fileA0F2 = AnonymousClass001.A0F(context.getFilesDir(), "fury_events.txt");
            try {
                fileInputStream = new FileInputStream(fileA0F2);
                try {
                    abstractC78133k5A0I = new C38441lR(null).A0I(fileInputStream);
                    abstractC78133k5A0I.A1t(A08);
                    while (true) {
                        abstractC78133k5A0I.A22();
                        if (abstractC78133k5A0I.A1U()) {
                            break;
                        }
                        C23670vf c23670vf2 = (C23670vf) abstractC78133k5A0I.A1G(C23670vf.class);
                        if (c23670vf2 != null) {
                            ReqContext reqContext2 = c23670vf2.A04;
                            if (hashSetA0x.contains(StackTraceChainCreator.A00(reqContext2.getCurrentTid(), reqContext2.getCurrentSeqId()))) {
                                arrayListA0t.add(c23670vf2);
                            }
                        }
                    }
                    fileInputStream.close();
                } finally {
                }
            } catch (AbstractC79203mA | IOException unused2) {
                fileA0F2.getName();
            }
            arrayListA0t.size();
            arrayListA0t.add(new C23670vf(reqContext, th, 4, System.currentTimeMillis()));
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 2);
                jSONObjectA15.put("event_chain_size", arrayListA0t.size());
                JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                int size = arrayListA0t.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C23670vf c23670vf3 = (C23670vf) arrayListA0t.get(i3);
                    boolean zA1P = AnonymousClass001.A1P(i3, size - 1);
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C18M.A00(257), Locale.US);
                    long j = c23670vf3.A03;
                    String str2 = simpleDateFormat.format(new Date(j));
                    int i4 = c23670vf3.A01;
                    String str3 = c23670vf3.A05;
                    long j2 = c23670vf3.A02;
                    try {
                        jSONObjectA152.put("time", j);
                        jSONObjectA152.put("date", str2);
                        jSONObjectA152.put("event_type", i4 != 3 ? i4 != 4 ? i4 != 5 ? "UNKNOWN_REASON" : "REQ_CONTEXT_FAIL" : "REQ_CONTEXT_DEACTIVATION" : "REQ_CONTEXT_ACTIVATION");
                        jSONObjectA152.put("thread_name", str3);
                        jSONObjectA152.put("thread_id", j2);
                        ReqContext reqContext3 = c23670vf3.A04;
                        jSONObjectA152.put("req_context_tag", reqContext3.getTag());
                        String strResolveType = ReqContextTypeResolver.resolveType(reqContext3.getType());
                        if (strResolveType == null) {
                            strResolveType = "UNKNOWN_TYPE";
                        }
                        jSONObjectA152.put("req_context_type", strResolveType);
                        AbstractC50867Og2.A0y(reqContext3, jSONObjectA152);
                        C23760vs c23760vs = (C23760vs) reqContext3;
                        jSONObjectA152.put("req_context_req_chain_props", c23760vs.A06);
                        jSONObjectA152.put("req_context_req_context_props", c23760vs.A07);
                        Throwable th3 = c23670vf3.A06;
                        if (th3 != null) {
                            StackTraceElement[] stackTrace = th3.getStackTrace();
                            if (zA1P) {
                                AbstractC53795QbR.A02(Arrays.asList(stackTrace), jSONObjectA152);
                            } else {
                                AbstractC53795QbR.A02(AbstractC53795QbR.A00(stackTrace), jSONObjectA152);
                            }
                        }
                    } catch (JSONException e) {
                        C18960nH.A0H("StacktraceFlowCollectorUtil", "Error while processing the event json", e);
                    }
                    jSONArrayA12.put(jSONObjectA152);
                }
                jSONObjectA15.put("event_chain", jSONArrayA12);
                AbstractC53795QbR.A01(context, str, jSONObjectA15);
                reqContext = A07;
                if (reqContext == null) {
                    C18960nH.A0E("com.facebook.common.fury.reliability.sapienz.StackTraceReportCreator", "There is no failed or open ReqContext found, report is not created");
                    return;
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                String strA002 = StackTraceChainCreator.A00(reqContext.getParentTid(), reqContext.getParentSeqId());
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                while (parentCtxIds.containsKey(strA002)) {
                }
                File fileA0F22 = AnonymousClass001.A0F(context.getFilesDir(), "fury_events.txt");
                fileInputStream = new FileInputStream(fileA0F22);
                abstractC78133k5A0I = new C38441lR(null).A0I(fileInputStream);
                abstractC78133k5A0I.A1t(A08);
                while (true) {
                    abstractC78133k5A0I.A22();
                    if (abstractC78133k5A0I.A1U()) {
                    }
                }
                fileInputStream.close();
                arrayListA0t2.size();
                arrayListA0t2.add(new C23670vf(reqContext, th, 4, System.currentTimeMillis()));
                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                jSONObjectA153.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 2);
                jSONObjectA153.put("event_chain_size", arrayListA0t2.size());
                JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
                int size2 = arrayListA0t2.size();
                while (i3 < size2) {
                }
                jSONObjectA153.put("event_chain", jSONArrayA122);
                AbstractC53795QbR.A01(context, str, jSONObjectA153);
            } catch (JSONException e2) {
                C18960nH.A0H("StacktraceFlowCollectorUtil", "Error in formatReport. JSON exception while formatting report", e2);
            }
        } finally {
        }
    }
}
