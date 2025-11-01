package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bnb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24922Bnb extends C1H4 {
    public C27772D3i A00;
    public C27644CzF A01;
    public CXl A02;

    private final C6G3 A05(Drawable drawable, InterfaceC881248q interfaceC881248q, String str, Function1 function1) {
        C27772D3i c27772D3i = this.A00;
        int i = c27772D3i.A0G;
        long jA05 = AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f19000a);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22361AkM.A0P(C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0N, 50.0f, 1)), C0RG.A0G, 0, AbstractC22352AkD.A05(c27772D3i.A0H)), function1);
        long jA0H = AbstractC165627oS.A0H();
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6AgU, true);
        c6g4A0O.A2W(i);
        c6g4A0O.A2T(AbstractC22356AkH.A02(interfaceC881248q, jA05));
        c6g4A0O.A2V(AbstractC22356AkH.A02(interfaceC881248q, jA0H));
        c6g4A0O.A2P();
        c6g4A0O.A2R();
        c6g4A0O.A2Q();
        AbstractC22361AkM.A1N(c6g4A0O, false);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29X c29xA0e = AbstractC22362AkN.A0e(null, c2h4A0V, C01882._name_removed__res_0x7f190015, 0);
        long jA052 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190015);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(c29xA0e, num, 0, jA052);
        long jA053 = AbstractC22352AkD.A05(c27772D3i.A0I);
        C29X c29xA0K = AbstractC22362AkN.A0K(c29xA00, c27772D3i.A0J, 0);
        Integer num2 = C0RG.A0D;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(c29xA0K, num2, 0, jA053), num, C28u.CENTER, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        AbstractC22363AkO.A0w(drawable, c41681s6, c2h4A0V, c29xA01, 0);
        long jA04 = AbstractC22352AkD.A04(c27772D3i.A06);
        int i2 = c27772D3i.A0E;
        C29X c29xA0O = AbstractC165637oT.A0O(null, num2, c27772D3i.A0K, 0);
        Typeface typeface = Typeface.DEFAULT;
        long jA042 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, str, 0, i2);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA04);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA042);
        c2imA0Y.A2Q();
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA042), true, false);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA0O, c2imA0Y);
        return AbstractC22359AkK.A0Q(C2H5.A03(c41681s6AgU, c2h4A0V), c29xA0P, c6g4A0O);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C27772D3i c27772D3i = this.A00;
        long jA05 = AbstractC22352AkD.A05(c27772D3i.A0H);
        long jA052 = AbstractC22352AkD.A05(c27772D3i.A0L);
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22361AkM.A0Q(C0RG.A06, zA1b ? 1 : 0, jA05), AbstractC22353AkE.A0l(zA1b ? 1 : 0, jA052), zA1b ? 1 : 0, AbstractC22352AkD.A05(c27772D3i.A0F));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(A05(c27772D3i.A0P, c2h4A0V, AbstractC480029j.A08(c2h4A0V, 2132034016), new C22405Al5(this, 43)));
        return AbstractC165617oR.A0J(A05(c27772D3i.A0S, c2h4A0V, AbstractC480029j.A08(c2h4A0V, 2132034017), new C22405Al5(this, 44)), c41681s6, c2h4A0V, c29xA0K);
    }
}
