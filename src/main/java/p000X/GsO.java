package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GsO implements InterfaceC36425HSf {
    public double A00;
    public FOT A01;
    public ThreadSummary A02;
    public DataSourceIdentifier A03;
    public C51b A04;
    public InterfaceC36423HSd A05;
    public String A06;
    public String A07;

    public GsO(FOT fot, ThreadSummary threadSummary, String str) {
        C51b c51b = C51b.A0T;
        EL0 el0 = EL0.A11;
        EnumC38231l6 enumC38231l6 = EnumC38231l6.A04;
        this.A02 = threadSummary;
        this.A01 = fot;
        this.A06 = null;
        this.A07 = str;
        this.A00 = 0.0d;
        this.A05 = el0;
        this.A04 = c51b;
        this.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.HPQ
    public String BLd() {
        return this.A07;
    }

    @Override // p000X.HPQ
    public String getId() {
        ThreadSummary threadSummary = this.A02;
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0q(threadKey)) {
            return Long.toString(threadKey.A02);
        }
        if (!threadKey.A15()) {
            return threadKey.A1E() ? C18O.A0g(threadKey) : threadKey.toString();
        }
        Long l = threadSummary.A1Y;
        return l == null ? threadKey.A0z() : String.valueOf(l);
    }
}
