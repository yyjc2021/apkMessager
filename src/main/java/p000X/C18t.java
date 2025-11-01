package p000X;

import android.os.Looper;
import com.facebook.base.startup.injectionreporter.impl.EarlyInjectionReporterImpl;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.18t */
/* loaded from: classes2.dex */
public final class C18t {
    public final Integer A00;
    public final Object A01;
    public final Function0 A02;
    public volatile Object A03;

    public C18t(Integer num, Function0 function0) {
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A02 = function0;
        this.A01 = new Object();
    }

    public final Object A00() {
        Object objInvoke = this.A03;
        if (objInvoke == null) {
            synchronized (this.A01) {
                objInvoke = this.A03;
                if (objInvoke == null) {
                    objInvoke = this.A02.invoke();
                    this.A03 = objInvoke;
                }
            }
        }
        return objInvoke;
    }

    public final Object A01() {
        int iIntValue;
        Object obj = this.A03;
        if (obj != null) {
            return obj;
        }
        EarlyInjectionReporterImpl earlyInjectionReporterImpl = (EarlyInjectionReporterImpl) C272118f.A01(66012);
        Integer num = this.A00;
        C24750yX.A0G(num, 0);
        if (C17890lF.A00().A05() && ((iIntValue = num.intValue()) != 0 || !C0RJ.A00.block(-1L) || Looper.getMainLooper().getThread() == Thread.currentThread())) {
            C1BP c1bp = new C1BP();
            earlyInjectionReporterImpl.A01.put(iIntValue, true);
            CopyOnWriteArrayList copyOnWriteArrayList = earlyInjectionReporterImpl.A00;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.add(new C1BQ(num, c1bp));
            }
        }
        return A00();
    }
}
