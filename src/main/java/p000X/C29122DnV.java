package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DnV */
/* loaded from: classes6.dex */
public final class C29122DnV extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1495$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29122DnV(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2) {
        super(0);
        this.f1495$t = i;
        this.A00 = obj;
        this.A04 = z;
        this.A05 = z2;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f1495$t) {
            case 0:
                if (!this.A04 || !this.A05) {
                    return null;
                }
                C27101Cos c27101Cos = (C27101Cos) this.A01;
                C25169Bra c25169Bra = (C25169Bra) this.A03;
                int[] iArr = C25169Bra.A06;
                String str = c25169Bra.A03;
                C24750yX.A0G(str, 0);
                if (C273418w.A0B(c27101Cos.A00).Atr(c27101Cos.A01.A06(str), 0) >= 1) {
                    return null;
                }
                ((Handler) AbstractC165617oR.A0o(this.A02)).postDelayed(new RunnableC28791Dgq((C27768D3d) this.A00, c25169Bra, c27101Cos), 300L);
                return null;
            case 1:
                boolean z = this.A05;
                return new JYC((EnumC39778Iul) this.A01, (Function0) this.A02, (Function0) this.A03, (Function1) this.A00, z, this.A04);
            default:
                Context context = (Context) this.A00;
                Activity activityA00 = AbstractC460220k.A00(context);
                if (activityA00 == null) {
                    throw AnonymousClass001.A0P("Context is not an Activity");
                }
                View viewA0B = AbstractC22355AkG.A0B(activityA00);
                C24750yX.A0C(viewA0B);
                boolean z2 = this.A05;
                boolean z3 = this.A04;
                C0B9.A00(viewA0B, new C27948DFw(context, (C479229a) this.A03, (C2JG) this.A02, (C2JG) this.A01, z2, z3));
                if (z3) {
                    NP3.A02(context, null, null, EnumC44982LFw.A0A, null);
                }
                return AbstractC22352AkD.A0K(new C43748KkW(viewA0B, 10));
        }
    }
}
