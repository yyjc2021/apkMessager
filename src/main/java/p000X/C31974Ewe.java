package p000X;

import android.R;
import android.content.res.Resources;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Ewe */
/* loaded from: classes7.dex */
public final class C31974Ewe extends C1H4 {
    public static final CallerContext A0A = CallerContext.A0B("ProfileBottomSheetHeaderComponentSpec");
    public FbUserSession A00;
    public EBN A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61672qw(num, 100.0f, zA1b ? 1 : 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), C0RG.A0Y, C2GD.RELATIVE, 1);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        String str = this.A03;
        boolean z = this.A07;
        C1GB c1gb = null;
        Uri uriA04 = null;
        if (str != null) {
            C53G c53gA0E = AbstractC165607oQ.A0E();
            C41681s6 c41681s63 = c2h4A002.A00;
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s63);
            ((HTF) c53gA0E).A05 = C53U.A01(resourcesA09.getDimension(C01882._name_removed__res_0x7f19000a), resourcesA09.getDimension(C01882._name_removed__res_0x7f19000a), 0.0f, 0.0f);
            c53gA0E.A02(AbstractC41929Jru.A00(AbstractC480329m.A00(c2h4A002), EnumC41571rt.A1C));
            c53gA0E.A0L = true;
            C53F c53f = new C53F(c53gA0E);
            C53E c53eA06 = C53C.A06(c41681s63);
            if (!AbstractC18130li.A0Q(str)) {
                try {
                    uriA04 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
            }
            c53eA06.A2P(uriA04);
            c53eA06.A0q(94.0f);
            c53eA06.A0a(128.0f);
            c53eA06.A2R(c53f);
            c53eA06.A2T(A0A);
            c53eA06.A0R();
            c53eA06.A17(2132020901);
            AbstractC165617oR.A1L(c53eA06, new C22400Al0(16, this, c2h4A002, z));
            c53eA06.A0D();
            c1gb = c53eA06.A00;
        }
        c2h4A002.A00(c1gb);
        String str2 = this.A06;
        MigColorScheme migColorScheme = this.A02;
        boolean z2 = this.A08;
        C64X c64x = new C64X(migColorScheme.AeB());
        c64x.CxJ(true);
        C53E c53eA062 = C53C.A06(c2h4A002.A00);
        c53eA062.A2T(A0A);
        c53eA062.A2S(C5LL.A02(str2, null));
        C53G c53gA0E2 = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E2).A05 = C53V.A05;
        ((HTF) c53gA0E2).A04 = new JZA(C0CS.A00(C41681s6.A00(r1), 4.0f), 0.0f, migColorScheme.AeB(), true);
        AbstractC165617oR.A18(c53eA062, c53gA0E2);
        c53eA062.A0p(108.0f);
        c53eA062.A0a(108.0f);
        c53eA062.A1Q(c64x);
        c53eA062.A0s(str != null ? 74 : 52);
        c53eA062.A0r(2.0f);
        AbstractC165617oR.A1L(c53eA062, new C22400Al0(17, this, c2h4A002, z2));
        c53eA062.A2H(true);
        c53eA062.A17(2132020908);
        c53eA062.A0D();
        c2h4A00.A00(AbstractC165607oQ.A0Z(c53eA062.A00, c41681s62, c2h4A002, c29xA01));
        String str3 = this.A04;
        C29T c29t = C29T.A06;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C49332Fj c49332Fj = new C49332Fj(new C29974E3p(39, this, c2h4A00));
        C29X c29xA0M = AbstractC22361AkM.A0M(null, new C61692qy(num, AbstractC480029j.A06(c2h4A00, this.A09 ? R.attr.selectableItemBackground : 0), 2), num, 100.0f, zA1b ? 1 : 0);
        long jA0B = AbstractC165627oS.A0B();
        return AbstractC165607oQ.A0Z(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, c49332Fj, C61682qx.A00(AbstractC22362AkN.A0W(c29xA0M, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, jA0B), zA1b ? 1 : 0, jA0B), C0RG.A03, zA1b ? 1 : 0, jA0B), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str3, null, null, 1.0f, Float.MAX_VALUE, 2, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A00, c29xA0d);
    }
}
