package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kkw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43774Kkw extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2587$t;
    public final float A00;
    public final float A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43774Kkw(Object obj, float f, float f2, int i) {
        super(1);
        this.f2587$t = i;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f2587$t != 0) {
            AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
            C24750yX.A0G(abstractC58758TcA, 0);
            abstractC58758TcA.A06((TUX) this.A02, 0.0f, C09670Ly.A01(this.A00), C09670Ly.A01(this.A01));
        } else {
            ((Function1) this.A02).invoke(Float.valueOf(AbstractC36435HSq.A00(this.A00, this.A01, C18N.A00(obj))));
        }
        return C0Es.A00;
    }
}
