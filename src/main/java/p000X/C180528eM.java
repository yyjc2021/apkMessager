package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* renamed from: X.8eM */
/* loaded from: classes5.dex */
public final class C180528eM {
    public final LinkedList A01 = new LinkedList();
    public final C0M4 A00 = new C271818c(131160);

    @NeverInline
    public static void A00(C157797ad c157797ad, C180528eM c180528eM) {
        LinkedList linkedList = c180528eM.A01;
        synchronized (linkedList) {
            while (linkedList.size() >= 250) {
                linkedList.removeFirst();
            }
            linkedList.add(c157797ad);
        }
    }

    @NeverInline
    public static void A01(C180528eM c180528eM) {
        ((InterfaceC17960lN) c180528eM.A00.get()).now();
    }

    public static void A02(C180528eM c180528eM, ThreadKey threadKey) {
        if (threadKey != null) {
            threadKey.toString();
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585367482L)) {
            A01(c180528eM);
            A00(new C157797ad(threadKey, "set_tvmf_field"), c180528eM);
        }
    }

    public static void A03(C180528eM c180528eM, ThreadKey threadKey, String str) {
        C157797ad c157797ad = new C157797ad();
        c157797ad.A01 = str;
        c157797ad.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(c157797ad, c180528eM);
    }

    @NeverInline
    public static boolean A04(C180528eM c180528eM, ThreadKey threadKey, String str) {
        C157797ad c157797ad;
        LinkedList linkedList = c180528eM.A01;
        synchronized (linkedList) {
            c157797ad = (C157797ad) linkedList.peekLast();
        }
        return c157797ad != null && Objects.equal(c157797ad.A00, threadKey) && c157797ad.A01.equals(str);
    }

    @NeverInline
    public void A05() {
        if (C18N.A1X(C1CO.A08(), 36323938585367482L)) {
            A01(this);
            A03(this, null, "operation_submitted");
        }
    }

    public void A06(ThreadKey threadKey) {
        if (C18N.A1X(C1CO.A08(), 36323938585367482L)) {
            A01(this);
            A03(this, threadKey, "cancel_no_threadsummary_in_cache");
        }
    }
}
