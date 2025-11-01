package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.5fp */
/* loaded from: classes4.dex */
public final class C117575fp implements CallerContextable {
    public static final String __redex_internal_original_name = "ReadThreadManager";
    public final FbUserSession A00;
    public final C0M4 A02;
    public final C0M4 A05;
    public final C0M4 A0B = new C271818c(16587);
    public final C0M4 A09 = new C271918d(65947);
    public final C0M4 A08 = new C271818c(16422);
    public final C0M4 A0E = new C271818c(16421);
    public final C0M4 A07 = new C271818c(147528);
    public final C0M4 A0C = new C271818c(16588);
    public final C0M4 A01 = new C271818c(16661);
    public final C0M4 A04 = new C271818c(66537);
    public final C0M4 A0A = new C271818c(65727);
    public final C0M4 A03 = new C271918d(147864);
    public final C0M4 A0D = new C271918d(68151);
    public final Map A06 = Collections.synchronizedMap(new HashMap());

    public C117575fp(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        Integer num = C1C7.A00;
        this.A02 = new C29931Lm(fbUserSession, 16671);
        this.A05 = new C29931Lm(fbUserSession, 49696);
    }

    public static void A00(ThreadSummary threadSummary, C117575fp c117575fp, long j, boolean z, boolean z2, boolean z3) {
        if (!z3) {
            ((C1OG) c117575fp.A0C.get()).A01(threadSummary.A0i);
        }
        ThreadKey threadKey = threadSummary.A0i;
        long j2 = threadSummary.A0L;
        EnumC28011By enumC28011By = threadSummary.A0c;
        Preconditions.checkNotNull(enumC28011By);
        MarkThreadFields markThreadFields = new MarkThreadFields(enumC28011By, threadKey, -1L, j2, threadSummary.A0N, j, z);
        ImmutableList.Builder builder = ImmutableList.builder();
        Integer num = C0RG.A00;
        builder.add((Object) markThreadFields);
        A03(c117575fp, new MarkThreadsParams(builder, num, z2), z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(ThreadSummary threadSummary, C117575fp c117575fp, boolean z, boolean z2) {
        C82663sU c82663sU;
        Object obj;
        String str;
        long j;
        C36611i3 c36611i3 = (C36611i3) c117575fp.A02.get();
        ThreadKey threadKey = threadSummary.A0i;
        MessagesCollection messagesCollectionA04 = c36611i3.A04(threadKey);
        C35261ff c35261ff = (C35261ff) c117575fp.A01.get();
        c117575fp.A0A.get();
        Object obj2 = c117575fp.A0D.get();
        FbUserSession fbUserSession = c117575fp.A00;
        boolean zA0u = ThreadKey.A0u(threadKey);
        long j2 = threadSummary.A0N;
        long j3 = j2;
        if (zA0u) {
            c82663sU = new C82663sU(Long.valueOf(j3), true);
        } else {
            if (messagesCollectionA04 == null || messagesCollectionA04.A01.size() == 0) {
                j3 = threadSummary.A0A;
                if (j3 != -1) {
                    str = "android_messaging_mark_read_ts_tm";
                } else {
                    j3 = j2;
                    str = "android_messaging_mark_read_ts_t";
                }
                if (messagesCollectionA04 != null) {
                }
                j = threadSummary.A0D;
                if (j > j3 || obj2 == null || fbUserSession == null) {
                    if (str == null) {
                        c82663sU = new C82663sU(Long.valueOf(j3), C18N.A0g());
                    }
                    if (c35261ff != null) {
                        c35261ff.A01(str);
                    }
                    c82663sU = new C82663sU(Long.valueOf(j3), true);
                } else {
                    if (C18N.A1V(C1DO.A0A, C1CO.A08(), 2342157816695038799L)) {
                        j3 = j;
                        str = "android_messaging_mark_read_snippet_update_tm";
                    }
                    if (c35261ff != null) {
                    }
                    c82663sU = new C82663sU(Long.valueOf(j3), true);
                }
            } else {
                str = null;
            }
            C4GG it = messagesCollectionA04.A01.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Message messageA0h = AbstractC93734aB.A0h(it);
                if (Publicity.A01.equals(messageA0h.A06())) {
                    j3 = messageA0h.A05;
                    str = "android_messaging_mark_read_m_p";
                    break;
                } else if (!messageA0h.A2C) {
                    j3 = messageA0h.A05;
                    str = "android_messaging_mark_read_m_a";
                    break;
                }
            }
            j = threadSummary.A0D;
            if (j > j3) {
                if (str == null) {
                }
                if (c35261ff != null) {
                }
                c82663sU = new C82663sU(Long.valueOf(j3), true);
            }
        }
        Object obj3 = c82663sU.A00;
        if (obj3 == null || (obj = c82663sU.A01) == null) {
            return;
        }
        A00(threadSummary, c117575fp, ((Number) obj3).longValue(), z, ((Boolean) obj).booleanValue(), z2);
    }

    public static void A02(C117575fp c117575fp, MarkThreadsParams markThreadsParams, boolean z) {
        ImmutableList immutableList;
        A04(markThreadsParams);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(C18M.A00(474), markThreadsParams);
        C0M4 c0m4 = c117575fp.A04;
        c0m4.get();
        FbUserSession fbUserSession = c117575fp.A00;
        if (C18N.A1X(C1CO.A08(), 36323938585367482L)) {
            C180528eM c180528eM = (C180528eM) c0m4.get();
            C4GG it = markThreadsParams.A00.iterator();
            while (it.hasNext()) {
                ((MarkThreadFields) it.next()).A00();
            }
            if (C1CO.A0C(36323938585367482L)) {
                ((InterfaceC17960lN) c180528eM.A00.get()).now();
                C157797ad c157797ad = new C157797ad();
                c157797ad.A01 = "operation_running";
                c157797ad.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C180528eM.A00(c157797ad, c180528eM);
            }
        }
        C117585fq c117585fq = (C117585fq) c117575fp.A05.get();
        synchronized (c117585fq) {
            A04(markThreadsParams);
            immutableList = markThreadsParams.A00;
            C4GG it2 = immutableList.iterator();
            while (it2.hasNext()) {
                MarkThreadFields markThreadFields = (MarkThreadFields) it2.next();
                C0SJ c0sj = c117585fq.A01;
                ThreadKey threadKey = markThreadFields.A06;
                MarkThreadFields markThreadFields2 = (MarkThreadFields) c0sj.get(threadKey);
                if (markThreadFields2 == null || markThreadFields.A02 >= markThreadFields2.A02) {
                    c117585fq.A01.put(threadKey, markThreadFields);
                    if (c117585fq.A00 == -1) {
                        c117585fq.A00 = 0;
                    }
                }
            }
        }
        C4GG it3 = immutableList.iterator();
        while (it3.hasNext()) {
            MarkThreadFields markThreadFields3 = (MarkThreadFields) it3.next();
            ThreadKey threadKey2 = markThreadFields3.A06;
            boolean z2 = markThreadFields3.A07;
            C7TI c7ti = new C7TI();
            c7ti.A00 = threadKey2;
            c7ti.A01 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((C35261ff) c117575fp.A01.get()).A01(z ? "android_messaging_mark_read_t_r_start" : "android_messaging_mark_read_t_start");
            C18N.A1O(c7ti, z, c117575fp.A06);
        }
        C1E6.A0C(c117575fp.A0E, new C9Cs(c117575fp, markThreadsParams), C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, AbstractC93744aC.A0C(c117575fp), (BlueServiceOperationFactory) c117575fp.A09.get(), C18M.A00(1519), -1333174007), true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A03(C117575fp c117575fp, MarkThreadsParams markThreadsParams, boolean z) {
        C0M4 c0m4 = c117575fp.A04;
        c0m4.get();
        FbUserSession fbUserSession = c117575fp.A00;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585367482L)) {
            C180528eM c180528eM = (C180528eM) c0m4.get();
            A04(markThreadsParams);
            C4GG it = markThreadsParams.A00.iterator();
            while (it.hasNext()) {
                ((MarkThreadFields) it.next()).A00();
            }
            c180528eM.A05();
        }
        C36611i3 c36611i3 = (C36611i3) c117575fp.A02.get();
        ImmutableList immutableList = markThreadsParams.A00;
        C4GG it2 = immutableList.iterator();
        while (it2.hasNext()) {
            MarkThreadFields markThreadFields = (MarkThreadFields) it2.next();
            C36611i3.A00(c36611i3, markThreadFields.A06).Bla(markThreadFields);
        }
        ((InterfaceC88614Az) c117575fp.A07.get()).DDo(C0RG.A0C, C0RG.A00, new Runnable() { // from class: X.8X5
            public static final String __redex_internal_original_name = "ReadThreadManager$1";
            public final /* synthetic */ MarkThreadsParams A01;

            public C8X5(MarkThreadsParams markThreadsParams2) {
                markThreadsParams = markThreadsParams2;
            }

            @Override // java.lang.Runnable
            public void run() {
                C117575fp c117575fp2 = this.A00;
                ((C35261ff) c117575fp2.A01.get()).A01("android_messaging_mark_read_start");
                C117575fp.A02(c117575fp2, markThreadsParams, false);
            }
        }, "markThreadsRead");
        if (!immutableList.isEmpty() && !((MarkThreadFields) immutableList.get(0)).A07) {
            ((C1OF) c117575fp.A0B.get()).A0C(fbUserSession, markThreadsParams2.A01, __redex_internal_original_name);
            return;
        }
        C1OF c1of = (C1OF) c117575fp.A0B.get();
        ImmutableList immutableList2 = markThreadsParams2.A01;
        Boolean boolValueOf = Boolean.valueOf(z);
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.facebook.orca.ACTION_CLEAR_NOTIFICATION", boolValueOf.booleanValue());
        C1OF.A03(bundle, fbUserSession, c1of, "com.facebook.orca.ACTION_MULTIPLE_THREADS_READ_FOR_UI", __redex_internal_original_name, new ArrayList(immutableList2));
    }

    public static void A04(MarkThreadsParams markThreadsParams) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C4GG it = markThreadsParams.A00.iterator();
        while (it.hasNext()) {
            sbA0k.append(((MarkThreadFields) it.next()).A06);
            sbA0k.append(" ");
        }
        if (sbA0k.length() > 0) {
            sbA0k.substring(0, sbA0k.length() - 1);
        }
    }

    public void A05() {
        C0M4 c0m4 = this.A05;
        C117585fq c117585fq = (C117585fq) c0m4.get();
        synchronized (c117585fq) {
            int i = c117585fq.A00;
            if (i != -1 && i < 3) {
                C0SJ c0sj = c117585fq.A01;
                if (!c0sj.isEmpty()) {
                    c117585fq.A01 = new C0SJ(0);
                    c117585fq.A00 = i + 1;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Integer num = C0RG.A00;
                    int size = c0sj.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Object objA06 = c0sj.A06(i2);
                        Preconditions.checkNotNull(objA06);
                        MarkThreadFields markThreadFields = (MarkThreadFields) objA06;
                        ThreadSummary threadSummaryA05 = ((C36611i3) this.A02.get()).A05(markThreadFields.A06);
                        if (threadSummaryA05 == null || markThreadFields.A02 < threadSummaryA05.A0L) {
                            ((C35261ff) this.A01.get()).A01("android_messaging_mark_read_t_r_skip");
                        } else {
                            builder.add((Object) markThreadFields);
                        }
                    }
                    MarkThreadsParams markThreadsParams = new MarkThreadsParams(builder, num, true);
                    if (!markThreadsParams.A00.isEmpty()) {
                        C18N.A14(this.A08).execute(new RunnableC21574ARy(this, markThreadsParams));
                        return;
                    }
                    C117585fq c117585fq2 = (C117585fq) c0m4.get();
                    synchronized (c117585fq2) {
                        c117585fq2.A00 = -1;
                    }
                }
            }
        }
    }

    public void A06(ImmutableList immutableList, boolean z) {
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            ThreadKey threadKey = (ThreadKey) it.next();
            C7TI c7ti = new C7TI();
            c7ti.A00 = threadKey;
            c7ti.A01 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Boolean bool = (Boolean) this.A06.remove(c7ti);
            if (bool != null) {
                C0M4 c0m4 = this.A01;
                ((C35261ff) c0m4.get()).A01("android_messaging_mark_read_t_success");
                if (bool.booleanValue()) {
                    ((C35261ff) c0m4.get()).A01("android_messaging_mark_read_t_r_success");
                }
            }
        }
    }
}
