package p000X;

import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bk3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24702Bk3 extends C1H4 {
    public MigColorScheme A00;
    public EnumC25966CLm A01;
    public InterfaceC36401HRb A02;
    public CharSequence A03;
    public CharSequence A04;
    public List A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C4A4 c4a4;
        C26T c26tA0Y;
        C2H9 c2h9A2N;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165637oT.A12(c41681s6.A0C);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C2GI c2gi = null;
        C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 0.0f, 1)), num, 56.0d, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(3.0d);
        EnumC25966CLm enumC25966CLm = this.A01;
        List list = this.A05;
        if (list != null && !list.isEmpty()) {
            list.get(AnonymousClass001.A05(list));
            throw AnonymousClass001.A0R("getEdgePaddingDp");
        }
        long jA052 = AbstractC22352AkD.A05(enumC25966CLm != null ? enumC25966CLm.iconSizeDp : enumC45451zD.A00());
        Integer num2 = C0RG.A1G;
        C29X c29xA0W = AbstractC22362AkN.A0W(c29xA0O, AbstractC165607oQ.A0s(num2, 0, jA05), 0, jDoubleToRawLongBits);
        Integer num3 = C0RG.A02;
        C29X c29xA0K = AbstractC165637oT.A0K(c29xA0W, AbstractC165607oQ.A0s(num3, 0, jA052), 0, jDoubleToRawLongBits);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0N = AbstractC22362AkN.A0N(C61672qw.A00(null, num, 0.0f, 1), 1.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        InterfaceC36401HRb interfaceC36401HRb = this.A02;
        if (enumC25966CLm == null || interfaceC36401HRb == null) {
            c4a4 = null;
        } else {
            MigColorScheme migColorScheme = this.A00;
            EnumC34131dQ enumC34131dQ = enumC25966CLm.iconName;
            EnumC45771zl enumC45771zl = enumC25966CLm.iconSize;
            EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
            long jA053 = AbstractC22352AkD.A05(enumC25966CLm.iconSizeDp);
            Integer num4 = C0RG.A00;
            C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165637oT.A0N(C61682qx.A00(null, num4, 0, jA053), AbstractC165607oQ.A0s(num, 0, AbstractC22352AkD.A05(enumC25966CLm.iconSizeDp)), num4, c28u, 1), num2, new ECa(interfaceC36401HRb, 47));
            Integer num5 = C0RG.A01;
            c4a4 = new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, enumC45771zl, AbstractC22362AkN.A0d(C61692qy.A01(c29xA0T, num5, "android.widget.ImageView", 0), c2h4A0V2, enumC25966CLm.contentDescriptionResId, 0), enumC45781zm, migColorScheme, num5);
        }
        c2h4A0V2.A00(c4a4);
        c2h4A0V.A00(C2H5.A0f(c41681s62, c2h4A0V2, c29xA0N));
        Integer num6 = C0RG.A01;
        C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC22361AkM.A0O(null, num6, 1), AbstractC22353AkE.A00(), 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        CharSequence charSequence = this.A04;
        CharSequence charSequence2 = this.A03;
        boolean z = this.A06;
        if (charSequence == null || charSequence.length() == 0) {
            c26tA0Y = null;
        } else {
            C41681s6 c41681s63 = c2h4A0V3.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            C4A4 c4a42 = null;
            C29X c29xA0H = AbstractC22362AkN.A0H(C61682qx.A00(null, num3, 0, AbstractC165617oR.A03()), z ? -1 : 0, 0);
            C41681s6 c41681s64 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
            if (z) {
                MigColorScheme migColorScheme2 = this.A00;
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A4n;
                EnumC45771zl enumC45771zl2 = AbstractC26658ChS.A00;
                EnumC45781zm enumC45781zm2 = EnumC45781zm.A0J;
                long jA0E = AbstractC165627oS.A0E();
                c4a42 = new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ2, enumC45771zl2, AbstractC22362AkN.A0O(C61682qx.A00(C61682qx.A00(null, C0RG.A00, 0, jA0E), num, 0, jA0E), AbstractC22352AkD.A00(EnumC45451zD.A07), 0), enumC45781zm2, migColorScheme2, num6);
            }
            c2h4A0V5.A00(c4a42);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V5, 0);
            c2heA0p.A2q(charSequence);
            c2heA0p.A2g(1);
            AbstractC22358AkJ.A1O(this.A00, c2heA0p);
            c2heA0p.A01.A0X = false;
            c2heA0p.A2R();
            AbstractC93744aC.A1H(c2h4A0V5, c2heA0p);
            c2h4A0V4.A00(C2H5.A0k(c41681s64, c2h4A0V5, c29xA0H, c28u, c28u, null));
            if (charSequence2 == null || charSequence2.length() == 0) {
                c2h9A2N = null;
            } else {
                C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s64, charSequence2, 0);
                c2heA0f.A2g(1);
                c2heA0f.A2p(this.A00);
                c2heA0f.A2W();
                c2heA0f.A2V();
                c2heA0f.A01.A0X = false;
                c2heA0f.A2R();
                c2h9A2N = c2heA0f.A2N();
            }
            c26tA0Y = AbstractC22354AkF.A0Y(c2h9A2N, c41681s63, c2h4A0V4);
        }
        AbstractC22358AkJ.A1B(c26tA0Y, c41681s62, c2h4A0V3, c2h4A0V, c29xA0Q);
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
            C2GK c2gkA05 = C2GI.A05(c41681s62);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                it2.next();
                throw AnonymousClass001.A0R("createComponent");
            }
            c2gkA05.A2Q(arrayListA0t);
            c2gkA05.A0L();
            c2gkA05.A0D();
            c2gi = c2gkA05.A01;
            C24750yX.A0C(c2gi);
        }
        return AbstractC22354AkF.A0b(c2gi, c41681s6, c2h4A0V, c29xA0K);
    }
}
