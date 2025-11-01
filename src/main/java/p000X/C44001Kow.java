package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kow */
/* loaded from: classes8.dex */
public final class C44001Kow extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2615$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44001Kow(Object obj, Object obj2, Object obj3, int i, int i2, int i3) {
        super(2);
        this.f2615$t = i3;
        this.A04 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A00 = i;
        this.A01 = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x005e  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        switch (this.f2615$t) {
            case 0:
                AbstractC22352AkD.A1P(obj2);
                TIp.A00((InterfaceC10960Sg) obj, (UCC) this.A03, (TLB) this.A04, (Function2) this.A02, AbstractC58458THb.A01(this.A00 | 1), this.A01);
                break;
            case 1:
                AbstractC22352AkD.A1P(obj2);
                AbstractC58498TJr.A00((InterfaceC10960Sg) obj, (UCC) this.A03, (Function0) this.A04, (Function2) this.A02, AbstractC58458THb.A01(this.A00 | 1), this.A01);
                break;
            case 2:
                AbstractC22352AkD.A1P(obj2);
                AbstractC58552TNo.A00((InterfaceC10960Sg) obj, (UCC) this.A03, (BTL) this.A02, (InterfaceC60067U6c) this.A04, AbstractC58458THb.A01(this.A00 | 1), this.A01);
                break;
            default:
                C0BU c0bu = (C0BU) obj2;
                boolean zA0V = C24750yX.A0V(obj, c0bu);
                IP5 ip5 = (IP5) this.A04;
                List list = ip5.A03;
                int i = (list.size() <= 2 || (list.size() == 3 && c0bu.A00 == 0)) ? 204 : 100;
                int i2 = c0bu.A00;
                int size = ((List) this.A03).size();
                int i3 = this.A00;
                int i4 = size % i3;
                C53V c53vA01 = C53U.A01(i2 == 0 ? 30.0f : 6.0f, i2 == i3 + (-1) ? 30.0f : 6.0f, i2 == size - (zA0V ? 1 : 0) ? 30.0f : 6.0f, (i4 != zA0V ? !(i4 == 0 && i2 == size - i3) : i2 != 0) ? 6.0f : 30.0f);
                if (i2 == 3) {
                    z = list.size() > 4;
                }
                MigColorScheme migColorScheme = ip5.A01;
                C23907BQk c23907BQk = (C23907BQk) c0bu.A01;
                int i5 = this.A01;
                C08Q c08q = (C08Q) this.A02;
                C24750yX.A0H(migColorScheme, zA0V ? 1 : 0, c23907BQk);
                C24750yX.A0G(c08q, 8);
                INZ inz = new INZ();
                inz.A04 = migColorScheme;
                inz.A05 = c23907BQk;
                inz.A01 = i2;
                inz.A00 = i;
                inz.A07 = z;
                inz.A02 = i5;
                inz.A03 = c53vA01;
                inz.A06 = c08q;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return inz;
        }
        return C0Es.A00;
    }
}
