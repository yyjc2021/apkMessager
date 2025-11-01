package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.Asv */
/* loaded from: classes6.dex */
public final class C22863Asv extends AbstractC89334Eq {
    public final InterfaceC164137le A00;

    public C22863Asv(Context context, QuickPerformanceLogger quickPerformanceLogger) {
        this.A00 = new S23(context, new HTB(quickPerformanceLogger, "bloks.scroll_perf", 36712094));
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        InterfaceC164137le interfaceC164137le = this.A00;
        if (i == 0) {
            interfaceC164137le.disable();
        } else {
            interfaceC164137le.enable();
        }
    }

    public C22863Asv() {
    }
}
