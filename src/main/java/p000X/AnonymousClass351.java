package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.351, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass351 extends AbstractC882549g {
    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        return C19510oB.A01();
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            quickEventImpl.B04().A06("start_endpoint", obj);
            quickEventImpl.B04().A06("end_endpoint", obj2);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "endpoint";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 29;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return String.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }
}
