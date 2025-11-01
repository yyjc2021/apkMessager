package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GPd {
    public static final SimpleDateFormat A03 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
    public final LinkedList A01 = C18N.A11();
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final Set A02 = AnonymousClass001.A0x();

    public static final void A00(GPd gPd, ThreadSummary threadSummary, Integer num) {
        while (true) {
            LinkedList linkedList = gPd.A01;
            if (linkedList.size() < 250) {
                ((InterfaceC17960lN) C273418w.A0D(gPd.A00)).now();
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                C24750yX.A0G(num, 1);
                C31725ErQ c31725ErQ = new C31725ErQ();
                c31725ErQ.A00 = threadKeyA0b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                linkedList.add(c31725ErQ);
                return;
            }
            linkedList.removeFirst();
        }
    }
}
