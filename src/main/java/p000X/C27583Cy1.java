package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cy1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27583Cy1 {
    public long A00;
    public UserFlowLogger A01;

    public C27583Cy1(UserFlowLogger userFlowLogger, long j) {
        this.A01 = userFlowLogger;
        this.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final void A00(String str) {
        this.A01.flowMarkPoint(this.A00, str);
    }

    public final void A01(String str, String str2) {
        C24750yX.A0G(str2, 1);
        this.A01.flowAnnotate(this.A00, str, str2);
    }
}
