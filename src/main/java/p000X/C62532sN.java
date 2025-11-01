package p000X;

import com.google.common.base.Supplier;
import com.google.common.collect.RegularImmutableSet;

/* renamed from: X.2sN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62532sN implements Supplier {

    /* renamed from: $t */
    public final int f173$t;
    public final Object A00;

    public C62532sN(Object obj, int i) {
        this.f173$t = i;
        this.A00 = obj;
    }

    @Override // com.google.common.base.Supplier
    public /* bridge */ /* synthetic */ Object get() {
        switch (this.f173$t) {
            case 0:
                ((C1D5) this.A00).A00.get();
                return RegularImmutableSet.A05;
            case 1:
                return ((C1D5) this.A00).A00();
            case 2:
                C1D5 c1d5 = (C1D5) this.A00;
                C1F6 c1f6 = new C1F6();
                c1d5.A00.get();
                c1f6.A07(c1d5.A00());
                c1f6.A08("en");
                return c1f6.build();
            case 3:
                C36051h5 c36051h5 = (C36051h5) this.A00;
                C61612qq c61612qq = (C61612qq) C273418w.A0D(c36051h5.A0C);
                C36041h4 c36041h4 = c36051h5.A02;
                return Boolean.valueOf(c61612qq.A00(c36041h4 != null ? c36041h4.A01 : null).A00(AbstractC103994te.A02, -1L) <= 0);
            default:
                return Integer.valueOf(((C52Q) this.A00).A03.A02());
        }
    }
}
