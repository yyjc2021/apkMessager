package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AXI extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f842$t;
    public final boolean A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public AXI(boolean z, int i) {
        super(0);
        this.f842$t = i;
        this.A00 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f842$t) {
            case 2:
                C165947oy c165947oy = C165947oy.A01;
                return new C7s9(new C2ZJ(0), new C2ZJ(0), new C2ZJ(0), new C2ZJ(0), null, c165947oy, c165947oy, c165947oy, c165947oy, this.A00, false);
            case 3:
                if (this.A00) {
                    return new C55197RcJ();
                }
                return null;
            default:
                return Boolean.valueOf(this.A00);
        }
    }
}
