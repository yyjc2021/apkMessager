package p000X;

import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.1NV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1NV implements C4G0 {
    public final C4LR A00;
    public final C4G0 A01;

    public C1NV(C4LR c4lr, C4G0 c4g0) {
        this.A00 = c4lr;
        this.A01 = c4g0;
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        return this.A00.BQg(this.A01, c1nl);
    }
}
