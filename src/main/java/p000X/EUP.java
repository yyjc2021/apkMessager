package p000X;

import android.content.Context;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class EUP extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$51";
    public final /* synthetic */ N1A A00;
    public final /* synthetic */ C48087MtP A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public EUP(N1A n1a, C48087MtP c48087MtP, QuickPerformanceLogger quickPerformanceLogger, Class cls, AtomicInteger atomicInteger) {
        String strA00 = AbstractC44809L6o.A00(45);
        this.A00 = n1a;
        this.A01 = c48087MtP;
        super(quickPerformanceLogger, cls, "BeforeLogout", "BubblesShortcutsOnLogoutListener", strA00, "type", atomicInteger, 9699331, true);
    }

    @Override // p000X.OGL
    public void A01() {
        FYb fYb = (FYb) this.A00.A0A.get();
        AbstractC93754aD.A14((Context) ECG.A0s(fYb.A00));
        if (((C48202Ak) C273418w.A0D(fYb.A02)).A01()) {
            C273418w.A0G(fYb.A03);
            Context context = (Context) ECG.A0s(fYb.A00);
            C24750yX.A0G(context, 1);
            ArrayList arrayListA02 = C118905io.A02(context);
            if (arrayListA02.isEmpty()) {
                return;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = arrayListA02.iterator();
            while (it.hasNext()) {
                C122045os c122045os = (C122045os) it.next();
                String str = c122045os.A0D;
                C24750yX.A0C(str);
                if (C24750yX.A0W("thread_shortcut_", 1, str)) {
                    String str2 = c122045os.A0D;
                    C24750yX.A0C(str2);
                    arrayListA0t.add(str2);
                }
            }
            if (arrayListA0t.isEmpty()) {
                return;
            }
            C118905io.A07(context, arrayListA0t);
        }
    }
}
