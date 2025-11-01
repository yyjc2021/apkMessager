package p000X;

import android.view.ViewPropertyAnimator;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Cqa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27205Cqa {
    public final long A00;
    public final List A01;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27205Cqa(List list) {
        long jLongValue;
        C24750yX.A0G(list, 1);
        this.A01 = list;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) it.next();
            Long lValueOf = Long.valueOf(viewPropertyAnimator.getDuration() + viewPropertyAnimator.getStartDelay());
            while (it.hasNext()) {
                ViewPropertyAnimator viewPropertyAnimator2 = (ViewPropertyAnimator) it.next();
                Long lValueOf2 = Long.valueOf(viewPropertyAnimator2.getDuration() + viewPropertyAnimator2.getStartDelay());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            jLongValue = lValueOf != null ? lValueOf.longValue() : 500L;
        }
        this.A00 = jLongValue;
    }
}
