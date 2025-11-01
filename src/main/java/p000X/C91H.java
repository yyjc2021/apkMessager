package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.91H */
/* loaded from: classes5.dex */
public final class C91H extends L8T {
    public final Set A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C91H() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        super(contextA0H);
        this.A00 = AbstractC165607oQ.A1B();
    }

    @Override // p000X.L8T
    public void A02() {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C8GH.A06(((C8GL) it.next()).A00, true);
        }
    }

    @Override // p000X.C45X
    public String BEC() {
        return "CallScreenshotDetector";
    }
}
