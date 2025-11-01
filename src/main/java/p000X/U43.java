package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U43 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3482$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;
    public final String A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U43(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, String str2, int i, int i2, int i3) {
        super(2);
        this.f3482$t = i3;
        this.A03 = obj;
        this.A04 = obj2;
        this.A05 = obj3;
        this.A08 = str;
        this.A06 = obj4;
        this.A07 = str2;
        this.A02 = obj5;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.f3482$t;
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        if (i != 0) {
            UCC ucc = (UCC) this.A03;
            EnumC681338p enumC681338p = (EnumC681338p) this.A04;
            Function0 function0 = (Function0) this.A05;
            String str = this.A08;
            AbstractC58559TSd.A00(interfaceC10960SgA0R, ucc, (InterfaceC60068U6d) this.A02, enumC681338p, (SU3) this.A06, str, this.A07, function0, AbstractC58458THb.A00(this.A00), this.A01);
        } else {
            C53512a1 c53512a1 = (C53512a1) this.A06;
            C53512a1 c53512a12 = (C53512a1) this.A03;
            C53292Zf c53292Zf = (C53292Zf) this.A05;
            AbstractC58551TNn.A01(interfaceC10960SgA0R, (UCC) this.A04, (SHT) this.A02, c53292Zf, c53512a1, c53512a12, this.A08, this.A07, AbstractC58458THb.A00(this.A00), this.A01);
        }
        return C0Es.A00;
    }
}
