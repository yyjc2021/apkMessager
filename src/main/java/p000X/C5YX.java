package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.5YX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5YX {
    public final Set A00;

    public C5YX() {
        HashSet hashSet = new HashSet();
        this.A00 = hashSet;
        hashSet.addAll(C272118f.A02(236));
    }

    private synchronized HashSet A00() {
        return new HashSet(this.A00);
    }

    public void A01(CallerContext callerContext, ContextChain contextChain, C111725Lp c111725Lp, String str, String str2, int i, long j) {
        Iterator it = A00().iterator();
        while (it.hasNext()) {
            ((C4JI) it.next()).C8r(callerContext, contextChain, c111725Lp, str, str2, i, j);
        }
    }

    public void A02(CallerContext callerContext, C111725Lp c111725Lp, String str, int i, long j) {
        Iterator it = A00().iterator();
        while (it.hasNext()) {
            ((C4JI) it.next()).C8q(callerContext, c111725Lp, str, i, j);
        }
    }

    public void A03(CallerContext callerContext, C111725Lp c111725Lp, String str, int i, long j, long j2) {
        Iterator it = A00().iterator();
        while (it.hasNext()) {
            ((C4JI) it.next()).C8p(callerContext, c111725Lp, str, i, j, j2);
        }
    }

    public void A04(CallerContext callerContext, C111725Lp c111725Lp, String str, String str2, int i, long j, long j2) {
        Iterator it = A00().iterator();
        while (it.hasNext()) {
            ((C4JI) it.next()).C8t(callerContext, c111725Lp, str, str2, i, j, j2);
        }
    }
}
