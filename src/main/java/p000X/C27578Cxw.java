package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import java.lang.ref.WeakReference;

/* renamed from: X.Cxw */
/* loaded from: classes6.dex */
public final class C27578Cxw {
    public final /* synthetic */ D9q A00;

    public C27578Cxw(D9q d9q) {
        this.A00 = d9q;
    }

    public void A00() {
        D9q d9q = this.A00;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = d9q.A06.A0A;
        if (metaAiRsysSdkRealTimeSession != null) {
            metaAiRsysSdkRealTimeSession.A02(9);
        }
        D9q.A03(d9q, true);
    }

    public void A01(boolean z, String str) {
        C27477Cvm c27477Cvm;
        Object value;
        C24750yX.A0G(str, 1);
        D9q d9q = this.A00;
        WeakReference weakReference = d9q.A0A;
        if (weakReference != null && (c27477Cvm = (C27477Cvm) weakReference.get()) != null) {
            C23154Ay6 c23154Ay6 = c27477Cvm.A00;
            long j = C23154Ay6.A0k;
            C0WC c0wc = c23154Ay6.A0V;
            do {
                value = c0wc.getValue();
            } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, str, null, 0, -9, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
        }
        if (z) {
            d9q.A09 = str;
            d9q.A04();
            return;
        }
        C273418w.A0C(d9q.A03).markerEnd(544418043, d9q.A00, (short) 4);
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = d9q.A06.A0A;
        if (metaAiRsysSdkRealTimeSession != null) {
            AbstractC42681u7.A02(null, null, C29053DmF.A01(metaAiRsysSdkRealTimeSession, D9q.A01(str), str, null, 44), metaAiRsysSdkRealTimeSession.A0K, 3);
        }
        D9q.A03(d9q, true);
    }
}
