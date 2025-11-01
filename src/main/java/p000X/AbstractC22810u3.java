package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

/* renamed from: X.0u3 */
/* loaded from: classes.dex */
public abstract class AbstractC22810u3 {
    public static final String A00(Throwable th) throws IOException {
        C24750yX.A0G(th, 0);
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return C24750yX.A03(stringWriter);
    }

    @NeverInline
    public static final void A01(Throwable th, Throwable th2) {
        C24750yX.A0I(th, th2);
        if (th != th2) {
            AbstractC268416t.A00.A01(th, th2);
        }
    }
}
