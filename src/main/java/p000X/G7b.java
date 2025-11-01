package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public final class G7b {
    public final C273418w A00 = ECG.A0G();

    public final void A00(ThreadSummary threadSummary, String str) {
        C24750yX.A0G(str, 2);
        ThreadKey threadKeyA0O = ECI.A0O(threadSummary);
        String strA00 = C18M.A00(1661);
        C35291fi c35291fiA08 = ECH.A08(this.A00);
        if (C30478EPg.A00 == null) {
            synchronized (C30478EPg.class) {
                if (C30478EPg.A00 == null) {
                    C30478EPg.A00 = new C30478EPg(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30478EPg.A00, strA00);
        if (abstractC62122riA0G.A0C()) {
            if (threadKeyA0O != null) {
                abstractC62122riA0G.A08("user_id", threadKeyA0O.A05);
                abstractC62122riA0G.A08("page_id", threadKeyA0O.A02);
            }
            abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "messegner_commerce");
            abstractC62122riA0G.A09(TraceFieldType.AdhocEventName, str);
            abstractC62122riA0G.A09("entry_point", "TDA");
            abstractC62122riA0G.A09("mid", null);
            abstractC62122riA0G.A03();
        }
    }
}
