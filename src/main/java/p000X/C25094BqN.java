package p000X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Fetched;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Pending;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BqN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25094BqN extends C1H4 {
    public static final long A09 = AbstractC22356AkH.A05();
    public static final long A0A;
    public static final long A0B;
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public C45761zk A04;
    public C124925uN A05;
    public C27168Cpz A06;
    public UnreadReelModel A07;
    public MigColorScheme A08;

    static {
        long jA0G = AbstractC165627oS.A0G();
        A0A = jA0G;
        A0B = jA0G;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0340  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws NumberFormatException {
        Uri uriA04;
        Integer num;
        long j;
        C41681s6 c41681s6;
        C1GB c1gbA0Q;
        C24750yX.A0G(c479229a, 0);
        UnreadReelModel unreadReelModel = this.A07;
        C29Y c29y = C29X.A02;
        long jA05 = AbstractC22352AkD.A05(this.A02);
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num2, 0, jA05);
        long jA052 = AbstractC22352AkD.A05(this.A00);
        Integer num3 = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(AbstractC165627oS.A0Y(C61682qx.A00(c29xA00, num3, 0, jA052), num2, C22690Apq.A01(this, 37)), C0RG.A1G, new C29707Dx0(12, unreadReelModel, this), 2);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        UnreadReelModel unreadReelModel2 = this.A07;
        if (unreadReelModel2 instanceof UnreadReelModel.SenderCopy) {
            uriA04 = ((C208699vr) AbstractC272018e.A05(69518)).A00(AbstractC93734aB.A0F(((UnreadReelModel.SenderCopy) unreadReelModel2).A03));
        } else if (unreadReelModel2 instanceof UnreadReelModel$ReceiverFetch$Pending) {
            uriA04 = null;
        } else {
            if (!(unreadReelModel2 instanceof UnreadReelModel$ReceiverFetch$Fetched)) {
                throw C18N.A16();
            }
            String str = ((UnreadReelModel$ReceiverFetch$Fetched) unreadReelModel2).A01;
            if (str != null) {
                uriA04 = C0C4.A04(str);
            }
        }
        if (uriA04 != null) {
            C41681s6 c41681s63 = c2h4A0V.A00;
            c41681s6 = c41681s63;
            C53E c53eA06 = AbstractC22354AkF.A06(uriA04, c41681s63);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            j = A09;
            AbstractC22358AkJ.A19(c53eA06, c53gA0E, C53U.A00(AbstractC22358AkJ.A01(c2h4A0V, j)));
            c53eA06.A2T("UnreadReelComponent");
            C29X c29xA002 = C61672qw.A00(null, num2, 100.0f, 0);
            num = C0RG.A01;
            AbstractC49322Fi.A00(c53eA06, C61672qw.A00(c29xA002, num, 100.0f, 0));
            c1gbA0Q = AbstractC22352AkD.A0F(c53eA06);
            C24750yX.A0F(c1gbA0Q);
        } else {
            C29X c29xA003 = C61672qw.A00(null, num2, 100.0f, 0);
            num = C0RG.A01;
            C29X c29xA004 = AbstractC120875mq.A00(C61672qw.A00(c29xA003, num, 100.0f, 0), 0.3f);
            int iAeB = this.A08.AeB();
            j = A09;
            long jA04 = AbstractC165617oR.A04();
            c41681s6 = c2h4A0V.A00;
            C6G4 c6g4A05 = C6G3.A05(c41681s6);
            c6g4A05.A2i(true);
            AbstractC22361AkM.A1L(c2h4A0V, c6g4A05, iAeB, j);
            AbstractC22360AkL.A1H(c2h4A0V, c6g4A05, jA04);
            c6g4A05.A2X(0);
            c6g4A05.A2R();
            c6g4A05.A2Q();
            AbstractC22361AkM.A1N(c6g4A05, false);
            c1gbA0Q = AbstractC22359AkK.A0Q(C2H5.A0q(c41681s6, AbstractC165647oU.A0Q(null, num2, num, 100.0f, 0)), c29xA004, c6g4A05);
        }
        c2h4A0V.A00(c1gbA0Q);
        float fA01 = AbstractC22358AkJ.A01(c2h4A0V, j);
        float[] fArr = {fA01, fA01, fA01, fA01, 0.0f, 0.0f, 0.0f, 0.0f};
        AbstractC165637oT.A1U(fArr, 0.0f);
        C29X c29xA005 = C61672qw.A00(null, num2, 100.0f, 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(42.0d);
        C29X c29xA006 = C61682qx.A00(c29xA005, num3, 0, jDoubleToRawLongBits);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        GradientDrawable gradientDrawable = new GradientDrawable();
        MigColorScheme migColorScheme = this.A08;
        EnumC84673wg enumC84673wg = EnumC84673wg.A0B;
        int iCsG = migColorScheme.CsG(enumC84673wg);
        EnumC41021qm enumC41021qm = EnumC41021qm.A0F;
        gradientDrawable.setColors(new int[]{iCsG, migColorScheme.CsG(enumC41021qm)});
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(fArr);
        C29X c29xA012 = C61692qy.A01(c29xA006, num2, gradientDrawable, 2);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num4 = C0RG.A0Y;
        C29X c29xA013 = C61692qy.A01(c29xA012, num4, c2gd, 1);
        long jA042 = AbstractC165617oR.A04();
        Integer num5 = C0RG.A0N;
        c2h4A0V.A00(C2H5.A0B(c41681s6, null, C61682qx.A00(c29xA013, num5, 1, jA042)));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C28u c28u = C28u.FLEX_START;
        C29X c29xA007 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num4, c2gd, 1), num3, 1, jA042), num5, 1, jA042);
        long j2 = A0B;
        long j3 = A0A;
        Integer num6 = C0RG.A09;
        C29X c29xA0X = AbstractC22362AkN.A0X(c29xA007, AbstractC165607oQ.A0s(num6, 0, j3), 0, j2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA008 = C61672qw.A00(null, num, 100.0f, 0);
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V3);
        AbstractC22354AkF.A1E(c53eA0L, this.A07.BD2().A03);
        AbstractC22358AkJ.A19(c53eA0L, AbstractC165607oQ.A0E(), C53V.A05);
        c53eA0L.A0p(28.0f);
        c53eA0L.A0a(28.0f);
        AbstractC22358AkJ.A1C(AbstractC22355AkG.A0G(c53eA0L, "UnreadReelComponent"), c41681s64, c2h4A0V3, c2h4A0V2, c29xA008);
        C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165637oT.A0O(C61672qw.A00(null, num, 100.0f, 0), num6, 8.0d, 0), num2, this.A02 - 44, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132034916);
        C29T c29t = C29T.A04;
        C29W c29w = C29W.A08;
        C29V c29v = C29V.A0A;
        MigColorScheme migColorScheme2 = this.A08;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, C29T.A05, migColorScheme2, null, this.A07.BD2().A00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c2h4A0V2.A00(C2H5.A0N(c41681s64, c2h4A0V4, c29xA0O, enumC49622Gn));
        c2h4A0V.A00(C2H5.A0m(c41681s6, c2h4A0V2, c29xA0X, c28u, enumC49622Gn));
        float fA012 = AbstractC22358AkJ.A01(c2h4A0V, j);
        float[] fArr2 = new float[8];
        AbstractC22353AkE.A1W(fArr2, 0.0f, 0, 1, 2);
        fArr2[3] = 0.0f;
        AbstractC165637oT.A1U(fArr2, fA012);
        C29X c29xA009 = C61682qx.A00(C61672qw.A00(null, num2, 100.0f, 0), num3, 0, jDoubleToRawLongBits);
        GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.TOP_BOTTOM;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        MigColorScheme migColorScheme3 = this.A08;
        gradientDrawable2.setColors(new int[]{migColorScheme3.CsG(enumC84673wg), migColorScheme3.CsG(enumC41021qm)});
        gradientDrawable2.setOrientation(orientation2);
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadii(fArr2);
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA009, AbstractC165607oQ.A0t(num2, gradientDrawable2, 2), num4, c2gd, 1);
        Integer num7 = C0RG.A0j;
        c2h4A0V.A00(C2H5.A0B(c41681s6, null, C61682qx.A00(c29xA0N, num7, 1, jA042)));
        C29X c29xA0Y = AbstractC22362AkN.A0Y(C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num4, c2gd, 1), num3, 1, jA042), num7, 1, jA042), AbstractC165607oQ.A0s(num6, 0, j3), 0, j2);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V5, 0);
        C45761zk c45761zk = this.A04;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0J;
        MigColorScheme migColorScheme4 = this.A08;
        AbstractC22353AkE.A1D(enumC34131dQ, c45761zk, c49312FhA0V, migColorScheme4.AYk());
        c49312FhA0V.A0a(18.0f);
        AbstractC165607oQ.A1Q(c2h4A0V5, c49312FhA0V);
        c2h4A0V5.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, C29T.A0A, migColorScheme4, null, AbstractC480029j.A08(c2h4A0V5, 2132034915), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        return AbstractC165607oQ.A0a(C2H5.A0m(c41681s6, c2h4A0V5, c29xA0Y, c28u, enumC49622Gn), c41681s62, c2h4A0V, c29xA01);
    }
}
