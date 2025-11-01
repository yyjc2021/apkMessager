package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKY implements InterfaceC44797L6b {
    public final float A00;
    public final float A01;
    public final Integer A02;
    public final Integer A03;
    public final boolean A04;

    public KKY(Integer num, Integer num2, float f, float f2, boolean z) {
        C24750yX.A0G(num, 3);
        this.A00 = f;
        this.A01 = f2;
        this.A03 = num;
        this.A02 = num2;
        this.A04 = z;
    }

    public static final long A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0L;
            case 1:
                return 100L;
            case 2:
                return 150L;
            default:
                return 200L;
        }
    }

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        float f = this.A00;
        Integer num = this.A03;
        long jA00 = A00(num);
        C39395IoL c39395IoL = new C39395IoL();
        c39395IoL.A01 = 1.0f;
        c39395IoL.A00 = f;
        c39395IoL.A02 = jA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        float f2 = this.A01;
        long jA002 = A00(num);
        C39397IoN c39397IoN = new C39397IoN();
        c39397IoN.A01 = 1.0f;
        c39397IoN.A00 = f2;
        c39397IoN.A02 = jA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        long jA003 = A00(num);
        C39398IoO c39398IoO = new C39398IoO();
        c39398IoO.A01 = 1.0f;
        c39398IoO.A00 = f2;
        c39398IoO.A02 = jA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(c39395IoL);
        arrayListA0t.add(c39397IoN);
        arrayListA0t.add(c39398IoO);
        Integer num2 = this.A02;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            long jA004 = A00(num);
            boolean z = this.A04;
            C39396IoM c39396IoM = new C39396IoM();
            c39396IoM.A00 = iIntValue;
            c39396IoM.A01 = jA004;
            c39396IoM.A02 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(c39396IoM);
        }
        List listA0m = AbstractC12100Xa.A0m(arrayListA0t);
        C40299J8u c40299J8u = new C40299J8u();
        c40299J8u.A00 = listA0m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40299J8u;
    }
}
