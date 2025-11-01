package p000X;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.RXs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class CallableC55030RXs implements Callable {

    /* renamed from: $t */
    public final int f3215$t;
    public final Object A00;
    public final String A01;
    public final String A02;

    public CallableC55030RXs(Context context, String str, String str2, int i) {
        this.f3215$t = i;
        this.A00 = context;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        Object obj;
        int i = this.f3215$t;
        Context context = (Context) this.A00;
        if (i != 0) {
            return C5ML.A00(context, this.A01, this.A02);
        }
        String str = this.A01;
        String str2 = this.A02;
        C52738PsW c52738PsW = AbstractC53320QCc.A00;
        if (c52738PsW == null) {
            synchronized (C52738PsW.class) {
                c52738PsW = AbstractC53320QCc.A00;
                if (c52738PsW == null) {
                    QYF qyfA00 = AbstractC53320QCc.A00(context);
                    c52738PsW = new C52738PsW();
                    c52738PsW.A00 = qyfA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC53320QCc.A00 = c52738PsW;
                }
            }
        }
        C5NP c5npA00 = c52738PsW.A00(context, str, str2);
        if (str2 != null && (obj = c5npA00.A00) != null) {
            C5MM.A01.A00.A05(str2, obj);
        }
        return c5npA00;
    }
}
