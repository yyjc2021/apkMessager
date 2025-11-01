package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.DSv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28275DSv implements MailboxCallback {

    /* renamed from: $t */
    public final int f1327$t;
    public final int A00;
    public final int A01;
    public final Object A02;

    public C28275DSv(QuickPerformanceLogger quickPerformanceLogger, int i, int i2, int i3) {
        this.f1327$t = i3;
        this.A02 = quickPerformanceLogger;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Throwable thA00;
        String strA00;
        int i;
        switch (this.f1327$t) {
            case 0:
                C5RU c5ru = (C5RU) obj;
                boolean zA1O = AnonymousClass001.A1O(c5ru.A00);
                ((QuickPerformanceLogger) this.A02).markerEnd(89340499, this.A01, zA1O ? (short) 2 : (short) 3);
                if (!zA1O) {
                    thA00 = AbstractC48457N5x.A00(c5ru);
                    strA00 = AbstractC26407Ccy.A00(this.A00);
                    i = 589444797;
                    break;
                } else {
                    return;
                }
            case 1:
                C5RU c5ru2 = (C5RU) obj;
                boolean zA1O2 = AnonymousClass001.A1O(c5ru2.A00);
                ((QuickPerformanceLogger) this.A02).markerEnd(89336617, this.A01, zA1O2 ? (short) 2 : (short) 3);
                if (!zA1O2) {
                    thA00 = AbstractC48457N5x.A00(c5ru2);
                    strA00 = AbstractC26407Ccy.A00(this.A00);
                    i = 589441590;
                    break;
                } else {
                    return;
                }
            default:
                return;
        }
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl("msys_request_failure", i);
        interfaceC09250JqACl.A8c("surface", strA00);
        interfaceC09250JqACl.CxF(thA00);
        interfaceC09250JqACl.report();
    }
}
