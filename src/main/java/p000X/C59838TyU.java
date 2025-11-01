package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TyU */
/* loaded from: classes11.dex */
public final class C59838TyU implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3451$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final boolean A0A;
    public final boolean A0B;

    public C59838TyU(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, int i, int i2, int i3, boolean z, boolean z2) {
        this.f3451$t = i3;
        this.A02 = obj7;
        this.A03 = obj5;
        this.A04 = obj4;
        this.A0A = z;
        this.A05 = obj3;
        this.A06 = obj6;
        this.A07 = obj2;
        this.A0B = z2;
        this.A08 = obj;
        this.A09 = obj8;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f3451$t;
        UCC ucc = (UCC) this.A02;
        LazyListState lazyListState = (LazyListState) this.A03;
        UBB ubb = (UBB) this.A04;
        boolean z = this.A0A;
        Object obj3 = this.A05;
        if (i != 0) {
            U64 u64 = (U64) this.A06;
            InterfaceC60047U5h interfaceC60047U5h = (InterfaceC60047U5h) this.A07;
            boolean z2 = this.A0B;
            U7J u7j = (U7J) this.A08;
            Function1 function1 = (Function1) this.A09;
            int i2 = this.A00;
            TSP.A01(u7j, interfaceC60047U5h, (U92) obj3, ubb, lazyListState, (InterfaceC10960Sg) obj, u64, ucc, function1, AbstractC58458THb.A00(i2), this.A01, z, z2);
        } else {
            InterfaceC60084U7b interfaceC60084U7b = (InterfaceC60084U7b) this.A06;
            InterfaceC60047U5h interfaceC60047U5h2 = (InterfaceC60047U5h) this.A07;
            boolean z3 = this.A0B;
            U7J u7j2 = (U7J) this.A08;
            Function1 function12 = (Function1) this.A09;
            int i3 = this.A00;
            TSP.A02(u7j2, interfaceC60047U5h2, (U93) obj3, ubb, lazyListState, (InterfaceC10960Sg) obj, interfaceC60084U7b, ucc, function12, AbstractC58458THb.A00(i3), this.A01, z, z3);
        }
        return C0Es.A00;
    }
}
