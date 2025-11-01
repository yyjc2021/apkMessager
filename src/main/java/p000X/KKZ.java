package p000X;

import android.content.Context;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKZ implements InterfaceC44797L6b {
    public final Integer A00;
    public final Integer A01;
    public final Integer A02;

    public KKZ(Integer num, Integer num2, Integer num3) {
        C18Q.A0W(num, num2, num3);
        this.A01 = num;
        this.A02 = num2;
        this.A00 = num3;
    }

    public static final float A00(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 0.97f;
        }
        if (iIntValue == 1) {
            return 0.98f;
        }
        if (iIntValue == 2) {
            return 0.99f;
        }
        if (iIntValue == 3) {
            return 1.0f;
        }
        throw C18N.A16();
    }

    public static final long A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 100L;
            case 1:
                return 150L;
            case 2:
                return 200L;
            case 3:
            case 4:
                return 350L;
            case 5:
                return 1000L;
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        float f;
        int iIntValue = this.A01.intValue();
        if (iIntValue == 1) {
            f = 0.8f;
        } else {
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            f = 0.75f;
        }
        Integer num = this.A00;
        long jA01 = A01(num);
        C39395IoL c39395IoL = new C39395IoL();
        c39395IoL.A01 = 1.0f;
        c39395IoL.A00 = f;
        c39395IoL.A02 = jA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Integer num2 = this.A02;
        float fA00 = A00(num2);
        long jA012 = A01(num);
        C39397IoN c39397IoN = new C39397IoN();
        c39397IoN.A01 = 1.0f;
        c39397IoN.A00 = fA00;
        c39397IoN.A02 = jA012;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        float fA002 = A00(num2);
        long jA013 = A01(num);
        C39398IoO c39398IoO = new C39398IoO();
        c39398IoO.A01 = 1.0f;
        c39398IoO.A00 = fA002;
        c39398IoO.A02 = jA013;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA1H = AbstractC16250gj.A1H(c39395IoL, c39397IoN, c39398IoO);
        C40299J8u c40299J8u = new C40299J8u();
        c40299J8u.A00 = listA1H;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40299J8u;
    }
}
