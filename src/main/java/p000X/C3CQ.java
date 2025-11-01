package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3CQ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3CQ {
    /* JADX WARN: Multi-variable type inference failed */
    public void A06(C3L3 c3l3, int i) {
        if (!(this instanceof C60712p7)) {
            if (!(this instanceof C60372oZ)) {
                if (this instanceof C60722p9) {
                    C24750yX.A0G(c3l3, 1);
                    Iterator it = ((C60722p9) this).A00.iterator();
                    while (it.hasNext()) {
                        ((C3CQ) it.next()).A06(c3l3, i);
                    }
                    return;
                }
                return;
            }
            C24750yX.A0G(c3l3, 1);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(i);
            sbA0k.append(" ");
            sbA0k.append("onDownloadStart");
            sbA0k.append(" ");
            sbA0k.append(c3l3.A01);
            sbA0k.append(" ");
            C60372oZ.A02(sbA0k, c3l3.A02);
            C60372oZ.A01((C60372oZ) this, sbA0k);
            return;
        }
        C60712p7 c60712p7 = (C60712p7) this;
        C24750yX.A0G(c3l3, 1);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60712p7.A01;
        int i2 = c60712p7.A00;
        int i3 = c3l3.A00;
        lightweightQuickPerformanceLogger.markerStartWithCancelPolicy(i2, false, i3, -1L, TimeUnit.NANOSECONDS);
        Set set = c3l3.A02;
        set.size();
        int i4 = 0;
        String[] strArr = (String[]) set.toArray(new String[0]);
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            strArr[i4] = it2.next();
            i4++;
        }
        EnumC60882pR enumC60882pR = c3l3.A01;
        lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "total_module_count", set.size());
        String string = enumC60882pR.toString();
        if (string == null) {
            string = StrictModeDI.empty;
        }
        lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "use_case", string);
        lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "task_modules", strArr);
    }
}
