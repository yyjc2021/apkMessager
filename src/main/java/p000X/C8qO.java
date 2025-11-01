package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.8qO */
/* loaded from: classes5.dex */
public final class C8qO extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f448$t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8qO(int i, Object obj, boolean z) {
        super(0);
        this.f448$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f448$t) {
            case 0:
                boolean z = this.A01;
                C140626hx c140626hx = (C140626hx) this.A00;
                return new AN4(c140626hx.Af7(), z, c140626hx.BIw().A15());
            case 1:
                return new C86J(C86I.A01, (InterfaceC22053Aep) ((C0K4) this.A00).getValue(), this.A01);
            default:
                C140626hx c140626hx2 = (C140626hx) this.A00;
                AbstractC90674Kz abstractC90674KzBJK = c140626hx2.BJK();
                InterfaceC875945w interfaceC875945wAmx = c140626hx2.Amx();
                C0K4 c0k4AzG = c140626hx2.AzG();
                return new ANU(abstractC90674KzBJK, interfaceC875945wAmx, c0k4AzG != null ? (InterfaceC22136AgM) c0k4AzG.getValue() : null, this.A01);
        }
    }
}
