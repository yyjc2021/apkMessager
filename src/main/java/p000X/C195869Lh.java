package p000X;

import android.graphics.Typeface;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9Lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195869Lh extends C1H4 {
    public InterfaceC187048r6 A00;
    public C9YH A01;
    public Function0 A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Object c22443Alj;
        C29X c29xA00;
        int iBOW;
        String strA08;
        int i;
        int i2;
        C24750yX.A0G(c479229a, 0);
        C9YH c9yh = this.A01;
        if (c9yh == C9YH.A04 || (c9yh == C9YH.A02 && this.A05)) {
            c22443Alj = AYU.A00;
        } else {
            if ((c9yh != C9YH.A06 && c9yh != C9YH.A05) || !this.A03) {
                return new C479929i();
            }
            c22443Alj = new C22443Alj(this, 34);
        }
        C29Y c29y = C29X.A02;
        C29X c29xA002 = C61682qx.A00(null, C0RG.A07, 0, C18O.A05(EnumC45451zD.A07));
        if (this.A04) {
            c29xA00 = C61682qx.A00(AbstractC165637oT.A0S(c29xA002, C0RG.A00, C28u.FLEX_END), C0RG.A0B, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190015));
        } else {
            c29xA00 = C61682qx.A00(AbstractC165637oT.A0S(c29xA002, C0RG.A00, C28u.FLEX_START), C0RG.A09, 0, AbstractC480029j.A05(c479229a, 2132344848));
        }
        C29X c29xA01 = C61692qy.A01(c29xA00, C0RG.A1G, new C22439Ald(c22443Alj, 37), 2);
        C41681s6 c41681s6AgU = c479229a.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C9YH c9yh2 = this.A01;
        if (c9yh2 == null) {
            iBOW = this.A00.BOW();
        } else {
            int iOrdinal = c9yh2.ordinal();
            if (iOrdinal == 2 || iOrdinal == 3) {
                iBOW = this.A00.B7U();
            } else if (iOrdinal == 4) {
                iBOW = this.A00.B0P().Amk();
            }
        }
        C9YH c9yh3 = this.A01;
        if (c9yh3 == null) {
            strA08 = "";
        } else {
            int iOrdinal2 = c9yh3.ordinal();
            if (iOrdinal2 == 2) {
                i2 = 2132035310;
            } else if (iOrdinal2 == 3) {
                i2 = 2132035318;
            } else if (iOrdinal2 != 4) {
                if (iOrdinal2 == 1) {
                    i2 = 2132034667;
                }
                strA08 = "";
            } else {
                strA08 = AbstractC10760Rg.A0k(AbstractC480029j.A08(c2h4A0V, 2132022509), " \u00b7 ", AbstractC480029j.A08(c2h4A0V, 2132022508));
            }
            strA08 = AbstractC480029j.A08(c2h4A0V, i2);
        }
        C9YH c9yh4 = this.A01;
        if (c9yh4 != null) {
            int iOrdinal3 = c9yh4.ordinal();
            i = 1;
            if (iOrdinal3 != 2 && iOrdinal3 != 3) {
                i = 0;
            }
        }
        long jA05 = AbstractC480029j.A05(c2h4A0V, AbstractC49822Hj.A03(C29T.A05).textSizeResId);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, strA08, 0, iBOW);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, i, jA05);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165637oT.A1E(c2h4A0V, c2imA0Y, jA04);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA01);
    }
}
