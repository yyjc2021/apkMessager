package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.8rf */
/* loaded from: classes5.dex */
public final class C187368rf extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f494$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187368rf(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, boolean z, boolean z2, boolean z3) {
        super(1);
        this.f494$t = i;
        this.A04 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
        this.A02 = obj4;
        this.A05 = obj5;
        this.A06 = z;
        this.A03 = obj6;
        this.A08 = z2;
        this.A07 = z3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
        if (this.f494$t != 0) {
            C24750yX.A0G(anonymousClass706, 0);
            C5W3 c5w3 = C5W3.A04;
            Object obj2 = this.A04;
            anonymousClass706.A04(c5w3, new C187498rt(this.A01, obj2, this.A00, this.A02, this.A05, this.A03, 3, this.A06, this.A08, this.A07));
        } else {
            C24750yX.A0G(anonymousClass706, 0);
            C5W3 c5w32 = C5W3.A02;
            Object obj3 = this.A05;
            AnonymousClass709 anonymousClass709 = AnonymousClass709.A02;
            boolean z = this.A07;
            Object obj4 = this.A00;
            Object obj5 = this.A01;
            boolean z2 = this.A08;
            boolean z3 = this.A06;
            anonymousClass706.A02(c5w32, C186848qi.A02(anonymousClass709, C149366xb.A00, new C187498rt(obj5, this.A04, obj4, this.A02, obj3, this.A03, 1, z3, z2, z)), new InterfaceC22152Agc[0]);
        }
        return C0Es.A00;
    }
}
