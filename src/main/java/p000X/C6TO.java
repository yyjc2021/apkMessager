package p000X;

import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.message.detail.plugins.core.secondarydataload.MessageDetailThreadViewDataManager;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.6TO */
/* loaded from: classes4.dex */
public final class C6TO {
    public C6CV A00;
    public C6CV A01;
    public final Set A02;

    public C6TO() {
        C6CV c6cv = C6CV.A02;
        this.A01 = c6cv;
        this.A00 = c6cv;
        this.A02 = new HashSet();
    }

    public static final boolean A00(C6CV c6cv, C6CV c6cv2) {
        String str;
        String str2;
        C6CV c6cv3 = C6CV.A02;
        if (c6cv == c6cv3 || c6cv2 == c6cv3) {
            return false;
        }
        String str3 = c6cv.A00;
        if (str3 != null && (str2 = c6cv2.A00) != null && str3.equals(str2)) {
            return true;
        }
        String str4 = c6cv.A01;
        if (str4 == null || (str = c6cv2.A01) == null) {
            return false;
        }
        return str4.equals(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0076 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(C6CV c6cv) {
        ThreadSummary threadSummary;
        String str;
        String strA0g;
        ThreadSummary threadSummary2;
        ThreadKey threadKey;
        C6CV c6cv2 = c6cv;
        C6CV c6cv3 = this.A01;
        C6CV c6cv4 = C6CV.A02;
        if (c6cv3 != c6cv4 && A00(c6cv3, c6cv2)) {
            c6cv2 = c6cv4;
        }
        this.A01 = c6cv2;
        synchronized (this) {
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                MessageDetailThreadViewDataManager messageDetailThreadViewDataManager = ((C97D) it.next()).A00;
                C180548eO c180548eO = messageDetailThreadViewDataManager.A05;
                c180548eO.A01(C6CV.class, c6cv2);
                C60P c60p = messageDetailThreadViewDataManager.A00;
                if (c60p != null && (threadSummary = c60p.A02) != null) {
                    boolean zA07 = C2TH.A07(threadSummary);
                    ThreadKey threadKey2 = messageDetailThreadViewDataManager.A04;
                    boolean zA17 = threadKey2.A17();
                    if (zA17) {
                        if (zA07) {
                        }
                        if (!AbstractC52392Tx.A01(threadSummary)) {
                            C273418w c273418wA02 = AbstractC29061Hl.A02(messageDetailThreadViewDataManager.A01, 69386);
                            str = c6cv2.A00;
                            Object objA0D = C273418w.A0D(c273418wA02);
                            if (str != null) {
                                ((LBZ) objA0D).A04(messageDetailThreadViewDataManager.A07);
                            } else {
                                C6CQ c6cqA01 = ((LBZ) objA0D).A01(messageDetailThreadViewDataManager.A07, str, threadSummary.A0i.A0w());
                                c180548eO.A01(C6CQ.class, c6cqA01);
                                if (c6cqA01.A01 == null) {
                                    C22724AqU c22724AqU = (C22724AqU) C273418w.A0D(messageDetailThreadViewDataManager.A02);
                                    String strA0g2 = C18O.A0g(threadKey2);
                                    C60P c60p2 = messageDetailThreadViewDataManager.A00;
                                    Long lValueOf = null;
                                    if (c60p2 == null || (threadSummary2 = c60p2.A02) == null || (threadKey = threadSummary2.A0g) == null) {
                                        strA0g = null;
                                        if (c60p2 != null) {
                                        }
                                        c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strA0g, String.valueOf(lValueOf), strA0g2, null, "message_bubble", "thread_view", "render_seen_count", null, null, C18O.A0x("mid", String.valueOf(str))));
                                    } else {
                                        strA0g = C18O.A0g(threadKey);
                                    }
                                    ThreadSummary threadSummary3 = c60p2.A02;
                                    if (threadSummary3 != null) {
                                        lValueOf = Long.valueOf(threadSummary3.A06);
                                    }
                                    c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strA0g, String.valueOf(lValueOf), strA0g2, null, "message_bubble", "thread_view", "render_seen_count", null, null, C18O.A0x("mid", String.valueOf(str))));
                                }
                            }
                        }
                    } else if (!zA07) {
                    }
                    if (!C18N.A1V(C1DO.A0A, C273418w.A08(messageDetailThreadViewDataManager.A03), 36318990783298356L)) {
                        if (zA17) {
                            if (!AbstractC52392Tx.A01(threadSummary)) {
                            }
                        }
                        C273418w c273418wA022 = AbstractC29061Hl.A02(messageDetailThreadViewDataManager.A01, 69386);
                        str = c6cv2.A00;
                        Object objA0D2 = C273418w.A0D(c273418wA022);
                        if (str != null) {
                        }
                    }
                }
            }
        }
    }
}
