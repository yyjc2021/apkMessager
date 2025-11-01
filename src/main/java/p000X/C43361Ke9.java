package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Ke9 */
/* loaded from: classes8.dex */
public final class C43361Ke9 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2539$t;
    public final float A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43361Ke9(float f, int i) {
        super(0);
        this.f2539$t = i;
        this.A00 = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        float f;
        switch (this.f2539$t) {
            case 0:
                f = this.A00 * 0.5625f;
                break;
            case 1:
                return AbstractC22352AkD.A0f(AbstractC165617oR.A07((int) this.A00));
            case 2:
            case 3:
            default:
                f = this.A00;
                break;
            case 4:
                return C0Es.A00;
        }
        return Float.valueOf(f);
    }
}
