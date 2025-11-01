package p000X;

import java.util.Map;

/* renamed from: X.HTh */
/* loaded from: classes8.dex */
public final class C36449HTh implements InterfaceC90384Js {

    /* renamed from: $t */
    public final int f2112$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final String A08;

    public C36449HTh(AnonymousClass431 anonymousClass431, C1076453r c1076453r, C53F c53f, InterfaceC162197iL interfaceC162197iL, C2DT c2dt, InterfaceC90054Ia interfaceC90054Ia, Object obj, String str, Map map, int i) {
        this.f2112$t = i;
        this.A05 = interfaceC162197iL;
        this.A04 = c1076453r;
        this.A02 = c53f;
        this.A03 = c2dt;
        this.A00 = obj;
        this.A06 = interfaceC90054Ia;
        this.A08 = str;
        this.A01 = map;
        this.A07 = anonymousClass431;
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        C53F c53f;
        C2CD c2cdA01;
        C2DT c2dt;
        Object obj;
        InterfaceC90054Ia interfaceC90054Ia;
        String str;
        EnumC49242Fa enumC49242Fa;
        int i = this.f2112$t;
        InterfaceC162197iL interfaceC162197iL = (InterfaceC162197iL) this.A05;
        if (i != 0) {
            C53Z c53z = (C53Z) interfaceC162197iL;
            C1076453r c1076453r = (C1076453r) this.A04;
            c53f = (C53F) this.A02;
            c2cdA01 = c53z.A00(c1076453r, c53f);
            c2dt = (C2DT) this.A03;
            obj = this.A00;
            interfaceC90054Ia = (InterfaceC90054Ia) this.A06;
            str = this.A08;
            enumC49242Fa = c53z.A00;
        } else {
            InterfaceC165267ne interfaceC165267ne = (InterfaceC165267ne) interfaceC162197iL;
            C1076453r c1076453r2 = (C1076453r) this.A04;
            c53f = (C53F) this.A02;
            C24750yX.A0G(interfaceC165267ne, 0);
            c2cdA01 = c1076453r2.A01(interfaceC165267ne.AsZ(), c53f);
            c2dt = (C2DT) this.A03;
            obj = this.A00;
            interfaceC90054Ia = (InterfaceC90054Ia) this.A06;
            str = this.A08;
            enumC49242Fa = EnumC49242Fa.FULL_FETCH;
        }
        return AbstractC1077053x.A01((AnonymousClass431) this.A07, c53f, c2dt, interfaceC90054Ia, enumC49242Fa, c2cdA01, obj, str, (Map) this.A01);
    }
}
