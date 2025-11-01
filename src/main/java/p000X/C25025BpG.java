package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Pending;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpG */
/* loaded from: classes6.dex */
public final class C25025BpG extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public C124925uN A02;
    public C27168Cpz A03;
    public MigColorScheme A04;
    public List A05;

    private final C26T A05(InterfaceC881248q interfaceC881248q, int i, boolean z) {
        int i2 = 148;
        int i3 = 263;
        if (z) {
            i2 = 296;
            i3 = 526;
        }
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        UnreadReelModel unreadReelModel = (UnreadReelModel) this.A05.get(i);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        C45761zk c45761zk = this.A01;
        C124925uN c124925uN = this.A02;
        C27168Cpz c27168Cpz = this.A03;
        long j = C25094BqN.A0B;
        C24750yX.A0G(unreadReelModel, 1);
        AbstractC93764aE.A14(fbUserSession, migColorScheme, c45761zk);
        AbstractC165637oT.A1O(c124925uN, c27168Cpz);
        C25094BqN c25094BqN = new C25094BqN();
        c25094BqN.A07 = unreadReelModel;
        c25094BqN.A01 = i;
        c25094BqN.A02 = i2;
        c25094BqN.A00 = i3;
        c25094BqN.A03 = fbUserSession;
        c25094BqN.A08 = migColorScheme;
        c25094BqN.A04 = c45761zk;
        c25094BqN.A05 = c124925uN;
        c25094BqN.A06 = c27168Cpz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(c25094BqN, c41681s6AgU, c2h4A0V);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = this.A05;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next() instanceof UnreadReelModel$ReceiverFetch$Pending) {
                    z = true;
                    break;
                }
            }
        }
        C29Y c29y = C29X.A02;
        if (z) {
            C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
            MigColorScheme migColorScheme = this.A04;
            C29X c29xA0Q = AbstractC165637oT.A0Q(c29xA00, C0RG.A00, migColorScheme.BHB(), 2);
            C41681s6 c41681s6 = c479229a.A06;
            return AbstractC165607oQ.A0a(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0Q);
        }
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(null, num, 1.0f, 1), num, 100.0f, 0);
        Integer num2 = C0RG.A00;
        C29X c29xA003 = C61672qw.A00(c29xA002, num2, 100.0f, 0);
        long jA0F = AbstractC165627oS.A0F();
        long jA0D = AbstractC165627oS.A0D();
        Integer num3 = C0RG.A06;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0K(c29xA003, AbstractC165607oQ.A0s(num3, 0, jA0F), 0, jA0D), num2, C22690Apq.A01(this, 38));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA004 = C61672qw.A00(null, num2, 100.0f, 0);
        long jA0G = AbstractC165627oS.A0G();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(34.0d);
        C29X c29xA0X = AbstractC22362AkN.A0X(c29xA004, AbstractC22353AkE.A0n(0, jA0G), 0, jA0G);
        Integer num4 = C0RG.A0D;
        C29X c29xA005 = C61682qx.A00(c29xA0X, num4, 0, jDoubleToRawLongBits);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s64);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A0P, this.A01);
        AbstractC22357AkI.A1E(c2ggA05);
        c2ggA05.A2O();
        c2ggA05.A2P(this.A04.AYk());
        c2h4A0V2.A00(AbstractC165617oR.A0C(c2ggA05));
        C29X c29xA006 = C61672qw.A00(null, num, 1.0f, 1);
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA007 = C61682qx.A00(c29xA006, C0RG.A09, 0, jA0B);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
        String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132034927);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0A;
        MigColorScheme migColorScheme2 = this.A04;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false));
        String strA082 = AbstractC480029j.A08(c2h4A0V3, 2132034926);
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61672qw.A00(null, num2, 100.0f, 0), null, enumC49722Gy, C29V.A0D, null, c29t, this.A04, null, strA082, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false));
        c2h4A0V2.A00(C2H5.A0G(c41681s64, c2h4A0V3, c29xA007));
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_END;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        Integer num5 = C0RG.A0B;
        C29X c29xA008 = C61682qx.A00(null, num5, 0, jA0B);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
        String strA0C = AbstractC480329m.A01(c2h4A0V5).A0C(EnumC34121dP.A05.contentDescriptionResId);
        C94034ah c94034ahA05 = C94024ag.A05(c2h4A0V5.A00);
        MigColorScheme migColorScheme3 = this.A04;
        c94034ahA05.A2T(migColorScheme3);
        c94034ahA05.A28("android.widget.Button");
        c94034ahA05.A2P(32.0f);
        c94034ahA05.A2R(migColorScheme3.AYk());
        AbstractC22353AkE.A1F(EnumC34131dQ.A2l, this.A01, c94034ahA05);
        c94034ahA05.A2L(strA0C);
        c94034ahA05.A01.A09 = true;
        c94034ahA05.A27("options-button");
        c94034ahA05.A0L();
        c94034ahA05.A2S(new DS3(c2h4A0V5, this, 37));
        AbstractC165627oS.A1I(c94034ahA05.A2N(), c41681s65, c2h4A0V5, c2h4A0V4, c29xA008);
        String strA0C2 = AbstractC480329m.A01(c2h4A0V4).A0C(EnumC34121dP.A03.contentDescriptionResId);
        C94034ah c94034ahA052 = C94024ag.A05(c41681s65);
        MigColorScheme migColorScheme4 = this.A04;
        c94034ahA052.A2T(migColorScheme4);
        c94034ahA052.A28("android.widget.Button");
        c94034ahA052.A2P(32.0f);
        c94034ahA052.A2R(migColorScheme4.AYk());
        c94034ahA052.A2Q(this.A01.A00());
        c94034ahA052.A2L(strA0C2);
        c94034ahA052.A27("close-button");
        c94034ahA052.A2S(new DS3(c2h4A0V4, this, 36));
        c2h4A0V4.A00(c94034ahA052.A2N());
        AbstractC22358AkJ.A1B(C2H5.A0n(c41681s64, c2h4A0V4, null, enumC49622Gn2), c41681s63, c2h4A0V2, c2h4A0V, c29xA005);
        C29X c29xA009 = C61682qx.A00(AbstractC165647oU.A0Q(null, num2, num, 100.0f, 0), num3, 0, jA0G);
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s63);
        int size = this.A05.size();
        if (size == 1) {
            C29X c29xA0S = AbstractC93754aD.A0S(num2, 100.0f, 0);
            C41681s6 c41681s6AgU = c2h4A0V6.AgU();
            C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s6AgU);
            c2h4A0V6.A00(AbstractC22354AkF.A0b(A05(c2h4A0V7, 0, true), c41681s6AgU, c2h4A0V7, c29xA0S));
        } else {
            C09710Mg c09710MgA08 = AbstractC066207a.A08(AbstractC066207a.A09(0, size), 2);
            int i = c09710MgA08.A00;
            int i2 = c09710MgA08.A01;
            int i3 = c09710MgA08.A02;
            if (i3 <= 0 ? !(i3 >= 0 || i2 > i) : i <= i2) {
                while (true) {
                    if (i + 1 < size) {
                        long jA06 = AbstractC165617oR.A06();
                        C29X c29xA0010 = C61682qx.A00(null, num4, 0, jA06);
                        C41681s6 c41681s66 = c2h4A0V6.A00;
                        C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s66);
                        C29X c29xA0011 = C61672qw.A00(null, num2, 100.0f, 0);
                        C41681s6 c41681s67 = c2h4A0V8.A00;
                        C2H4 c2h4A0V9 = AbstractC165627oS.A0V(c41681s67);
                        C29X c29xA0012 = C61682qx.A00(null, num5, 0, jA06);
                        C41681s6 c41681s68 = c2h4A0V9.A00;
                        C2H4 c2h4A0V10 = AbstractC165627oS.A0V(c41681s68);
                        AbstractC165627oS.A1I(A05(c2h4A0V10, i, false), c41681s68, c2h4A0V10, c2h4A0V9, c29xA0012);
                        AbstractC165627oS.A1I(AbstractC22354AkF.A0b(A05(c2h4A0V9, i + 1, false), c41681s67, c2h4A0V9, c29xA0011), c41681s66, c2h4A0V8, c2h4A0V6, c29xA0010);
                    } else {
                        C29X c29xA0S2 = AbstractC93754aD.A0S(num2, 100.0f, 0);
                        C41681s6 c41681s6AgU2 = c2h4A0V6.AgU();
                        C2H4 c2h4A0V11 = AbstractC165627oS.A0V(c41681s6AgU2);
                        c2h4A0V6.A00(AbstractC22354AkF.A0b(A05(c2h4A0V11, i, false), c41681s6AgU2, c2h4A0V11, c29xA0S2));
                    }
                    if (i == i2) {
                        break;
                    }
                    i += i3;
                }
            }
        }
        return AbstractC22354AkF.A0Z(C2H5.A0B(c41681s63, c2h4A0V6, c29xA009), c41681s62, c2h4A0V, c29xA0Y, enumC49622Gn);
    }
}
