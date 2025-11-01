package p000X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bpo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25059Bpo extends C1H4 {
    public static final long A07 = Double.doubleToRawLongBits(70.0d);
    public C0X0 A00;
    public FbUserSession A01;
    public MsgrQuicksnapArchive A02;
    public MigColorScheme A03;
    public Function0 A04;
    public Function1 A05;
    public Function1 A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA08;
        int i;
        C2H1 c2h1;
        C24750yX.A0G(c479229a, 0);
        float fA07 = ((HTD) C272118f.A01(67301)).A07() * 0.8f;
        if (fA07 > 1000.0f) {
            fA07 = 1000.0f;
        }
        C78543ks c78543ks = (C78543ks) C272118f.A01(82004);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        int[] iArr = new int[3];
        C2JG c2jgA00 = C2JB.A00(c479229a, C29429DsU.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29428DsT.A00);
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, new C29112DnL(c479229a, c2jgA00, c2jgA002, this, fA07), new Object[0]);
        C1GB c1gb2 = (C1GB) C2J4.A00(c479229a, new C29104DnD(c479229a, fA07, 1), new Object[0]);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22362AkN.A0P(null, 4.0d, 0);
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0P, num, 100.0f, 0);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93994ad c93994adA05 = C93974ab.A05(c41681s62);
        c93994adA05.A2P(this.A01);
        MigColorScheme migColorScheme = this.A03;
        c93994adA05.A2R(migColorScheme);
        c93994adA05.A2W(false);
        c93994adA05.A2S(EnumC34121dP.A03);
        c93994adA05.A2T(new C28262DSi(this.A04, 9));
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2p(this.A03);
        MsgrQuicksnapArchive msgrQuicksnapArchive = this.A02;
        if (msgrQuicksnapArchive.A08) {
            strA08 = msgrQuicksnapArchive.A04;
        } else {
            String str = msgrQuicksnapArchive.A04;
            if (AbstractC18130li.A0Q(str)) {
                List list = msgrQuicksnapArchive.A06;
                int size = list.size();
                if (size == 0) {
                    strA08 = AbstractC480029j.A08(c2h4A0V, 2132027484);
                } else if (size != 1) {
                    if (size != 2) {
                        i = 2132027496;
                        if (size == 3) {
                            strA08 = AbstractC480029j.A0A(c2h4A0V, new Object[]{String.valueOf(AbstractC22355AkG.A0u(list, 0)), String.valueOf(AbstractC22355AkG.A0u(list, 1)), String.valueOf(AbstractC22355AkG.A0u(list, 2))}, 2132027497);
                        }
                    } else {
                        i = 2132027498;
                    }
                    strA08 = AbstractC22356AkH.A0t(c2h4A0V, String.valueOf(AbstractC22355AkG.A0u(list, 0)), String.valueOf(AbstractC22355AkG.A0u(list, 1)), i);
                } else {
                    strA08 = AbstractC480029j.A09(c2h4A0V, String.valueOf(((MsgrQuicksnapAudience) list.get(0)).A01), 2132027495);
                }
            } else {
                strA08 = AbstractC10760Rg.A0b(msgrQuicksnapArchive.A03, str, ' ');
            }
        }
        SpannableString spannableString = new SpannableString(strA08);
        C271918d c271918dA00 = C271918d.A00(101105);
        ImmutableList.Builder builder = ImmutableList.builder();
        for (MsgrQuicksnapAudience msgrQuicksnapAudience : this.A02.A06) {
            builder.add((Object) new MsgrQuicksnapAudience(msgrQuicksnapAudience.A00, msgrQuicksnapAudience.A01, msgrQuicksnapAudience.A02, null, false));
        }
        AbstractC30254EFd abstractC30254EFdA01 = ((EFW) c271918dA00.get()).A01(C41681s6.A00(c41681s62), new ViewOnClickListenerC27916DEp(builder, this, strA08, 5), this.A03, num2);
        int length = strA08.length();
        spannableString.setSpan(abstractC30254EFdA01, 0, length, 0);
        spannableString.setSpan(new ForegroundColorSpan(-1), 0, length, 0);
        spannableString.setSpan(abstractC30254EFdA01, 0, length, 0);
        c2heA05.A2q(spannableString);
        c2heA05.A2d();
        C29V c29v = C29V.A09;
        c2heA05.A2n(c29v);
        c2heA05.A2g(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        c2heA05.A2i(truncateAt);
        c93994adA05.A2Q(c2heA05.A2N());
        c93994adA05.A01.A0F = true;
        int i2 = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ(null);
        c141436jZ.A00(migColorScheme);
        c141436jZ.A00 = C01903.fb_ic_dots_3_horizontal_24;
        c93994adA05.A2U(AbstractC22354AkF.A0m(new DS3(c2h4A0V, this, 34), c141436jZ));
        c2h4A0V.A00(c93994adA05.A2N());
        C29X c29xA003 = C61672qw.A00(null, num2, 100.0f, 0);
        long jA07 = AbstractC165617oR.A07((int) fA07);
        Integer num3 = C0RG.A0C;
        C29X c29xA004 = C61682qx.A00(c29xA003, num3, 0, jA07);
        long jA06 = AbstractC165617oR.A06();
        Integer num4 = C0RG.A0A;
        C29X c29xA005 = C61682qx.A00(c29xA004, num4, 0, jA06);
        Integer num5 = C0RG.A0D;
        C29X c29xA006 = C61682qx.A00(c29xA005, num5, 0, 9221401712017801220L);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA007 = C61682qx.A00(C61682qx.A00(null, num2, 0, jA07), num3, 0, jA07);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s63);
        if (!AbstractC165627oS.A1Y(c2jgA00) && !AbstractC165627oS.A1Y(c2jgA002)) {
            c2h4A0O.A00(c1gb2);
        }
        AbstractC22354AkF.A1J(c41681s63, c2h4A0O, c2h4A0V2, c29xA007);
        c2h4A0V.A00(C2H5.A07(c41681s62, c2h4A0V2, c29xA006));
        Integer num6 = C0RG.A0a;
        MsgrQuicksnapArchive msgrQuicksnapArchive2 = this.A02;
        String strA09 = AbstractC480029j.A09(c2h4A0V, C24750yX.A04(AbstractC22354AkF.A0y(c78543ks, num6, msgrQuicksnapArchive2.A00)), 2132027481);
        C29T c29t = C29T.A04;
        MigColorScheme migColorScheme2 = this.A03;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29V c29v2 = C29V.A0B;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA008 = C61682qx.A00(null, num4, 0, jA0B);
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA008, null, enumC49722Gy, c29v2, null, c29t, migColorScheme2, null, strA09, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132027477);
        C29T c29t2 = C29T.A03;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        C29X c29xA009 = C61682qx.A00(C61682qx.A00(null, num4, 0, jA06), num5, 0, jA06);
        Integer num7 = C0RG.A0E;
        c2h4A0V.A00(new C2H1(alignment2, truncateAt, interfaceC90634Ku, null, C61682qx.A00(c29xA009, num7, 0, jA06), null, enumC49722Gy, c29v, null, c29t2, migColorScheme2, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        List list2 = msgrQuicksnapArchive2.A07;
        if (list2.isEmpty()) {
            c2h1 = new C2H1(alignment2, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61682qx.A00(null, num4, 0, jA0B), num7, 0, jA06), null, enumC49722Gy, c29v, null, C29T.A02, migColorScheme2, null, AbstractC480029j.A08(c2h4A0V, 2132027476), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        } else {
            C29X c29xA0010 = C61672qw.A00(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num2, C28u.FLEX_END, 1), num2, 100.0f, 0), num, 30.0f, 0);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            C120895ms c120895ms = new C120895ms(c41681s62);
            C120895ms.A04(c120895ms, list2, C29902E0v.A00, new E46(((HTD) C272118f.A01(67301)).A07(), 2, this, iArr));
            c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, c29xA0010, null, AnonymousClass657.A00(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), 5, z), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
            C29711Dx4 c29711Dx4 = new C29711Dx4(c2h4A0V, this, c03gA0x, iArr);
            C29X c29xA0011 = C61682qx.A00(AbstractC22361AkM.A0L(AbstractC165647oU.A0Q(null, num2, num, 100.0f, 0), 1), num, 1, jA04);
            C25248Bt1 c25248Bt1 = new C25248Bt1();
            c25248Bt1.A01 = c29711Dx4;
            c25248Bt1.A00 = c29xA0011;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h1 = c25248Bt1;
        }
        return AbstractC165607oQ.A0Y(c2h1, c41681s6, c2h4A0V, c29xA002);
    }
}
