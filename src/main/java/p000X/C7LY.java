package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.7LY */
/* loaded from: classes4.dex */
public final class C7LY extends AbstractC882549g {
    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        C94794cD c94794cDA00;
        int[] iArrA18;
        synchronized (C94794cD.class) {
            c94794cDA00 = C94794cD.A05.A00();
        }
        synchronized (c94794cDA00) {
            iArrA18 = AbstractC12100Xa.A18(c94794cDA00.A01);
        }
        return iArrA18;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            quickEventImpl.B04().A06("active_ttrc_markers_at_start", obj);
            quickEventImpl.B04().A06("active_ttrc_markers_at_stop", obj2);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "active_ttrc_markers";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 30;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return int[].class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }
}
