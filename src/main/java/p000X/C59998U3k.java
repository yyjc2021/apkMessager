package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3k */
/* loaded from: classes11.dex */
public final class C59998U3k extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3474$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59998U3k(Object obj, Object obj2, int i, int i2, int i3, boolean z, boolean z2) {
        super(2);
        this.f3474$t = i3;
        this.A02 = obj;
        this.A04 = z;
        this.A05 = z2;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.f3474$t;
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        UCC ucc = (UCC) this.A02;
        boolean z = this.A04;
        boolean z2 = this.A05;
        Object obj3 = this.A03;
        if (i != 0) {
            AbstractC57482SoF.A00(interfaceC10960SgA0R, ucc, (SU2) obj3, AbstractC58458THb.A00(this.A00), this.A01, z, z2);
        } else {
            AbstractC57476So9.A00(interfaceC10960SgA0R, ucc, (SU0) obj3, AbstractC58458THb.A00(this.A00), this.A01, z, z2);
        }
        return C0Es.A00;
    }
}
