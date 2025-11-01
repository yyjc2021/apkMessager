package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I0d extends AbstractC42040JuP {
    public C40600JKr A00;
    public C41681s6 A01;
    public ImmutableList.Builder A02;
    public Runnable A03;

    public I0d A0Q(ImmutableList immutableList) {
        if (immutableList == null) {
            super.A00 = true;
            return this;
        }
        this.A02.addAll(immutableList.iterator());
        return this;
    }

    public final C26T A0R(CallerContext callerContext) {
        C22826AsK c22826AsKA05;
        C24750yX.A0G(callerContext, 0);
        C41681s6 c41681s6 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C37916I0j c37916I0j = new C37916I0j(c41681s6);
        c37916I0j.A01 = ImmutableList.builder();
        c37916I0j.A00 = JIY.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4GG c4ggA0e = C18N.A0e(this.A02.build());
        while (c4ggA0e.hasNext()) {
            C40599JKq c40599JKq = (C40599JKq) c4ggA0e.next();
            Runnable runnable = this.A03;
            I1E i1e = c40599JKq.A00;
            i1e.A06 = runnable;
            c37916I0j.A01.add((Object) i1e);
        }
        if (c37916I0j.A0T(callerContext) != null) {
            c22826AsKA05 = C22827AsL.A05(c41681s6);
            c22826AsKA05.A01.A06 = true;
            c22826AsKA05.A2R(c37916I0j.A0T(callerContext));
        } else {
            c22826AsKA05 = null;
        }
        C40600JKr c40600JKr = this.A00;
        C1GB c1gbA0T = c40600JKr != null ? c40600JKr.A00.A0T(callerContext) : null;
        C26u c26uA00 = C26D.A00(c41681s6);
        AbstractC36440HSv.A14(c26uA00, c41681s6);
        c26uA00.A2P(c1gbA0T);
        c26uA00.A2O(c22826AsKA05);
        return c26uA00.A00;
    }
}
