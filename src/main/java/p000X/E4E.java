package p000X;

import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E4E extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1582$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4E(Object obj, Object obj2, Object obj3, Object obj4, int i, long j, boolean z) {
        super(2);
        this.f1582$t = i;
        this.A00 = j;
        this.A03 = obj;
        this.A05 = z;
        this.A04 = obj2;
        this.A01 = obj3;
        this.A02 = obj4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.f1582$t;
        List list = (List) obj2;
        C18O.A1K(obj, 0, list);
        C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0E(), C0RG.A15, 0, AbstractC165617oR.A07(C49502Gb.A00(this.A00)));
        Object obj3 = this.A03;
        boolean z = this.A05;
        Object obj4 = this.A04;
        C43788KlA c43788KlA = new C43788KlA(i != 0 ? 6 : 5, obj3, this.A01, this.A02, obj4, obj, z);
        C24450Bfz c24450Bfz = new C24450Bfz();
        c24450Bfz.A02 = list;
        c24450Bfz.A00 = 2;
        c24450Bfz.A01 = c29xA00;
        c24450Bfz.A03 = c43788KlA;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24450Bfz;
    }
}
