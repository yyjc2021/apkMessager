package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2rH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61872rH extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f119$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61872rH(int i, Object obj, Object obj2) {
        super(2);
        this.f119$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Function0 c22532AnB;
        C45251ym c45251ym = (C45251ym) obj2;
        if (this.f119$t != 0) {
            C24750yX.A0G(obj, 0);
            C24750yX.A0G(c45251ym, 1);
            C2TT c2ttA00 = C2TZ.A00(c45251ym);
            C479229a c479229a = (C479229a) this.A00;
            C52202Sz c52202Sz = (C52202Sz) this.A01;
            boolean z = c52202Sz.A0H;
            boolean z2 = c52202Sz.A0K;
            int i = c52202Sz.A02;
            int i2 = c52202Sz.A07;
            int i3 = c52202Sz.A06;
            int i4 = c52202Sz.A00;
            boolean z3 = c52202Sz.A0J;
            boolean z4 = c52202Sz.A0N;
            boolean z5 = c52202Sz.A0L;
            boolean z6 = c52202Sz.A0R;
            boolean z7 = c52202Sz.A0M;
            boolean z8 = c52202Sz.A0P;
            boolean z9 = c52202Sz.A0Q;
            boolean z10 = c52202Sz.A0I;
            int i5 = c52202Sz.A01;
            int i6 = c52202Sz.A04;
            int i7 = c52202Sz.A03;
            C2TZ.A01(c52202Sz.A08, c52202Sz.A09, c479229a, c45251ym, null, c52202Sz.A0E, i, i2, i3, i4, 0, i5, i6, i7, c52202Sz.A05, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
            c52202Sz.A0C.Bka(c2ttA00);
            c22532AnB = new L8D(17, c2ttA00, c45251ym, c52202Sz);
        } else {
            C24750yX.A0G(c45251ym, 1);
            C2TT c2ttA002 = C2TZ.A00(c45251ym);
            C52202Sz c52202Sz2 = (C52202Sz) this.A01;
            List<C4CK> list = c52202Sz2.A0F;
            if (list != null) {
                Function1 function1 = (Function1) this.A00;
                for (C4CK c4ck : list) {
                    if (c4ck instanceof AbstractC52212Ta) {
                        C2IO.A02(null);
                        ((AbstractC52212Ta) c4ck).A00 = function1;
                    }
                    c2ttA002.A1E(c4ck);
                }
            }
            c22532AnB = new C22532AnB(0, c2ttA002, c52202Sz2);
        }
        return new C2K7(c22532AnB);
    }
}
