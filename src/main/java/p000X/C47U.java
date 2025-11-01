package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.47U, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C47U extends AbstractC882549g {
    public final AbstractC882549g A00;

    public C47U(AbstractC882549g abstractC882549g) {
        this.A00 = abstractC882549g;
    }

    @Override // p000X.AbstractC882549g
    public Object A02() {
        return this.A00.A02();
    }

    @Override // p000X.C4J1
    public ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        return this.A00.ANI(quickEventImpl, obj, obj2);
    }

    @Override // p000X.C4J1
    public String B84() {
        return this.A00.B84();
    }

    @Override // p000X.C4J1
    public int B85() {
        return this.A00.B85();
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return this.A00.BEY();
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return this.A00.BWv(c31081Rc);
    }
}
