package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.43T, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C43T {
    public C43U A00;
    public C43V A01;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.43V] */
    @NeverInline
    public C43T() {
        final C43U c43u = new C43U();
        this.A00 = c43u;
        this.A01 = new C4ZC(c43u) { // from class: X.43V
            public final C43U A00;

            {
                this.A00 = c43u;
            }

            @Override // p000X.C4ZC
            public C871843s BQo(C30631Ou c30631Ou, C43S c43s, AbstractC78133k5 abstractC78133k5) {
                Preconditions.checkNotNull(c43s.A04, "All operations in a streaming batch must be named");
                return this.A00.BQo(c30631Ou, c43s, abstractC78133k5);
            }

            @Override // p000X.C4ZC
            public void CjE(C06T c06t) {
                C06T.A00(c06t, ConstantsKt.CAMERA_ID_BACK, "flush");
            }
        };
    }
}
