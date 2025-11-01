package p000X;

import android.util.LruCache;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.4nm */
/* loaded from: classes4.dex */
public final class C101084nm {
    public final C0M4 A00 = new C271818c(131160);
    public final Map A01 = new HashMap();
    public final LruCache A02 = new LruCache(MapboxConstants.ANIMATION_DURATION);

    @NeverInline
    public C101084nm() {
    }

    public static C7Q1 A00(List list, boolean z) {
        Iterator it = list.iterator();
        Message message = null;
        Message message2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Message messageA0h = AbstractC93734aB.A0h(it);
            if (messageA0h.A05 != 0 && (z || !messageA0h.A2C)) {
                if (message2 != null) {
                    message = messageA0h;
                    break;
                }
                message2 = messageA0h;
            }
        }
        C7Q1 c7q1 = new C7Q1();
        c7q1.A00 = message2;
        c7q1.A01 = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7q1;
    }

    public static C7ZA A01(C7Q1 c7q1, C101084nm c101084nm, ThreadKey threadKey, String str, String str2) {
        return A02(c7q1, c101084nm, threadKey, str, str2, false);
    }

    public static C7ZA A02(C7Q1 c7q1, C101084nm c101084nm, ThreadKey threadKey, String str, String str2, boolean z) {
        String string;
        if (z) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            for (int i = 0; i < Math.min(stackTrace.length, 15); i++) {
                AnonymousClass001.A1H(sbA0k, stackTrace[i]);
                sbA0k.append('\n');
            }
            string = sbA0k.toString();
        } else {
            string = null;
        }
        long jA0D = C18P.A0D(c101084nm.A00);
        Thread threadCurrentThread = Thread.currentThread();
        long id = threadCurrentThread.getId();
        String name = threadCurrentThread.getName();
        C7ZA c7za = new C7ZA();
        c7za.A00 = jA0D;
        c7za.A04 = threadKey;
        c7za.A01 = id;
        c7za.A08 = name;
        c7za.A05 = str;
        c7za.A03 = c7q1;
        c7za.A02 = -1L;
        c7za.A09 = null;
        c7za.A06 = str2;
        c7za.A07 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7za;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r17v0 X.4nm) */
    public static synchronized String A03(C101084nm c101084nm) {
        String string;
        synchronized (c101084nm) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.addAll(c101084nm.A02.snapshot().keySet());
            Collections.reverse(arrayListA0t);
            JSONArray jSONArray = new JSONArray();
            try {
                Iterator it = arrayListA0t.iterator();
                int i = 0;
                while (it.hasNext()) {
                    C7ZA c7za = (C7ZA) it.next();
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    SimpleDateFormat simpleDateFormat = C7ZA.A0A;
                    long j = c7za.A00;
                    jSONObjectA15.put("eventTimeMs", AbstractC10760Rg.A0v(simpleDateFormat.format(Long.valueOf(j)), " (", ")", j));
                    ThreadKey threadKey = c7za.A04;
                    if (threadKey != null) {
                        jSONObjectA15.put("threadKey", threadKey);
                    }
                    jSONObjectA15.put("OsTid", c7za.A01);
                    jSONObjectA15.put("OsThreadName", c7za.A08);
                    String str = c7za.A07;
                    if (str != null) {
                        jSONObjectA15.put("OsStackTrace", str);
                    }
                    jSONObjectA15.put("event", c7za.A05);
                    C7Q1 c7q1 = c7za.A03;
                    if (c7q1 != null) {
                        jSONObjectA15.put("latestTwoMessages", AbstractC10760Rg.A13("{", "latest=", C4IA.A02(c7q1.A00), ", secondLatest=", C4IA.A02(c7q1.A01), "}"));
                    }
                    long j2 = c7za.A02;
                    if (j2 != -1) {
                        jSONObjectA15.put("sequenceId", j2);
                    }
                    String str2 = c7za.A09;
                    if (str2 != null) {
                        jSONObjectA15.put("sequenceType", str2);
                    }
                    String str3 = c7za.A06;
                    if (str3 != null) {
                        jSONObjectA15.put("extra", str3);
                    }
                    jSONArray.put(jSONObjectA15);
                    i++;
                    if (i >= 300) {
                        break;
                    }
                }
            } catch (JSONException unused) {
            }
            string = jSONArray.toString();
        }
        return string;
    }

    public static void A04(C7ZA c7za, C101084nm c101084nm) {
        c101084nm.A02.put(c7za, c7za);
        C7ZA.A0A.format(Long.valueOf(c7za.A00));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.4nm) */
    public static synchronized void A05(C101084nm c101084nm, MessagesCollection messagesCollection, String str) {
        Message message;
        synchronized (c101084nm) {
            AbstractC93744aC.A17(FbInjector.A00());
            if (AbstractC93764aE.A1F()) {
                ThreadKey threadKey = messagesCollection.A00;
                if (A06(threadKey) && AbstractC93764aE.A1E()) {
                    ImmutableList immutableList = messagesCollection.A01;
                    C7Q1 c7q1A00 = A00(immutableList, false);
                    Map map = c101084nm.A01;
                    if (map.get(threadKey) == null && (message = c7q1A00.A00) != null) {
                        C7Q1 c7q1 = new C7Q1();
                        c7q1.A00 = message;
                        c7q1.A01 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map.put(threadKey, c7q1);
                    }
                    A04(A01(A00(immutableList, true), c101084nm, threadKey, str, null), c101084nm);
                }
            }
        }
    }

    public static boolean A06(ThreadKey threadKey) {
        if (threadKey != null) {
            return (threadKey.A1Q() || threadKey.A06 == C2M9.A0R) ? false : true;
        }
        return true;
    }

    public void A07(long j, long j2, String str) {
        if (AbstractC93764aE.A1F()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(j);
            AnonymousClass001.A1G(sbA0k);
            sbA0k.append(j2);
            A0B(null, AbstractC10760Rg.A0Z("Sync-", str), sbA0k.toString());
        }
    }

    public synchronized void A08(EnumC28011By enumC28011By, Object obj, String str) {
        AbstractC93744aC.A17(FbInjector.A00());
        if (AbstractC93764aE.A1F() && enumC28011By != null && enumC28011By == EnumC28011By.A0M && AbstractC93764aE.A1E()) {
            A04(A02(null, this, null, AbstractC10760Rg.A0Z("updateFolderCacheData-", str), obj.toString(), false), this);
        }
    }

    public synchronized void A09(Message message, ThreadKey threadKey) {
        Message message2;
        C7Q1 c7q1;
        AbstractC93744aC.A17(FbInjector.A00());
        if (AbstractC93764aE.A1F() && A06(threadKey)) {
            A0B(threadKey, "updateLatestMessageInDb", C4IA.A02(message));
            Message message3 = message;
            if (!message.A2C) {
                long j = message.A05;
                if (j != 0) {
                    Map map = this.A01;
                    C7Q1 c7q12 = (C7Q1) map.get(threadKey);
                    if (c7q12 == null) {
                        c7q1 = new C7Q1();
                        c7q1.A00 = message;
                        c7q1.A01 = null;
                    } else {
                        String str = message.A1f;
                        if (str != null && (message2 = c7q12.A00) != null) {
                            if (str.equals(message2.A1f)) {
                                message2 = c7q12.A01;
                            } else {
                                Message message4 = c7q12.A01;
                                if (message4 != null && str.equals(message4.A1f)) {
                                    if (j < message2.A05) {
                                        message3 = message2;
                                        message2 = message;
                                    }
                                }
                            }
                            c7q1 = new C7Q1();
                            c7q1.A00 = message3;
                            c7q1.A01 = message2;
                        }
                        message2 = c7q12.A00;
                        c7q1 = new C7Q1();
                        c7q1.A00 = message3;
                        c7q1.A01 = message2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    map.put(threadKey, c7q1);
                }
            }
        }
    }

    public synchronized void A0A(Message message, ThreadKey threadKey, String str) {
        AbstractC93744aC.A17(FbInjector.A00());
        if (AbstractC93764aE.A1F() && A06(threadKey)) {
            A04(A01(null, this, threadKey, AbstractC10760Rg.A0Z("markThreadStale-", str), C4IA.A02(message)), this);
        }
    }

    public synchronized void A0B(ThreadKey threadKey, String str, String str2) {
        if (AbstractC93764aE.A1F() && A06(threadKey)) {
            A04(A01(null, this, threadKey, str, str2), this);
        }
    }

    public synchronized void A0C(ThreadKey threadKey, String str, String str2, String str3, long j) {
        if (AbstractC93764aE.A1F() && A06(threadKey)) {
            long jA0D = C18P.A0D(this.A00);
            Thread threadCurrentThread = Thread.currentThread();
            long id = threadCurrentThread.getId();
            String name = threadCurrentThread.getName();
            C7ZA c7za = new C7ZA();
            c7za.A00 = jA0D;
            c7za.A04 = threadKey;
            c7za.A01 = id;
            c7za.A08 = name;
            c7za.A05 = str2;
            c7za.A03 = null;
            c7za.A02 = j;
            c7za.A09 = str;
            c7za.A06 = str3;
            c7za.A07 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A04(c7za, this);
        }
    }

    public void A0D(Exception exc, String str) {
        if (AbstractC93764aE.A1F()) {
            A0B(null, AbstractC10760Rg.A0Z("Sync-", str), exc.getMessage());
        }
    }

    @NeverInline
    public void A0E(String str) {
        A0B(null, "Sync", str);
    }

    public synchronized void A0F(String str, String str2, int i) {
        if (AbstractC93764aE.A1F()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("threadKeys: ");
            sbA0k.append(str);
            sbA0k.append(", values: ");
            sbA0k.append(str2);
            sbA0k.append(", rows:");
            A04(A01(null, this, null, "markThreadReadDb", AbstractC93734aB.A1A(sbA0k, i)), this);
        }
    }

    public synchronized void A0G(String str, String str2, String str3, long j) {
        A0C(null, str, str2, str3, j);
    }
}
