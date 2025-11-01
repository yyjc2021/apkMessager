package p000X;

import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.6jn */
/* loaded from: classes4.dex */
public final class C141566jn {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public final C273418w A05 = C273518x.A00(65687);

    public static final long A00(C141566jn c141566jn, String str, int i) {
        C0M4 c0m4 = c141566jn.A05.A00;
        long jGenerateNewFlowId = ((UserFlowLogger) c0m4.get()).generateNewFlowId(i);
        ((UserFlowLogger) c0m4.get()).flowStart(jGenerateNewFlowId, new UserFlowConfig("thread_item_content_listener", true));
        ((UserFlowLogger) c0m4.get()).flowAnnotate(jGenerateNewFlowId, "thread_type", str);
        return jGenerateNewFlowId;
    }

    public final void A01() {
        if (this.A02 != 0) {
            ((UserFlowLogger) this.A05.A00.get()).flowEndSuccess(this.A02);
            this.A02 = 0L;
        }
        if (this.A04 != 0) {
            AbstractC93744aC.A0O(this.A05).flowEndSuccess(this.A04);
            this.A04 = 0L;
        }
        if (this.A01 != 0) {
            ((UserFlowLogger) this.A05.A00.get()).flowEndSuccess(this.A01);
            this.A01 = 0L;
        }
        if (this.A00 != 0) {
            AbstractC93744aC.A0O(this.A05).flowEndSuccess(this.A00);
            this.A00 = 0L;
        }
        if (this.A03 != 0) {
            AbstractC93744aC.A0O(this.A05).flowEndSuccess(this.A03);
            this.A03 = 0L;
        }
    }
}
