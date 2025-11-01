package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BsY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25221BsY extends C1H4 {
    public static final CallerContext A0B = CallerContext.A0B("SharedAttachmentContentItemLayout");
    public static final C53F A0C;
    public final InterfaceC30125E9l A00;
    public final boolean A01;
    public final Uri A02;
    public final FbUserSession A03;
    public final EnumC34131dQ A04;
    public final EnumC34131dQ A05;
    public final MigColorScheme A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = C53U.A01(18.0f, 0.0f, 0.0f, 18.0f);
        A0C = AbstractC22352AkD.A0G(c53gA0E);
    }

    public C25221BsY(Uri uri, FbUserSession fbUserSession, EnumC34131dQ enumC34131dQ, EnumC34131dQ enumC34131dQ2, InterfaceC30125E9l interfaceC30125E9l, MigColorScheme migColorScheme, String str, String str2, String str3, String str4, boolean z) {
        C24750yX.A0J(str, str2);
        C24750yX.A0G(migColorScheme, 5);
        this.A03 = fbUserSession;
        this.A0A = str;
        this.A09 = str2;
        this.A05 = enumC34131dQ;
        this.A06 = migColorScheme;
        this.A08 = str3;
        this.A07 = str4;
        this.A04 = enumC34131dQ2;
        this.A01 = z;
        this.A00 = interfaceC30125E9l;
        this.A02 = uri;
    }

    private final C22593AoC A05(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme) {
        C22594AoD c22594AoDA05 = C22593AoC.A05(interfaceC881248q.AgU());
        c22594AoDA05.A0p(80.0f);
        c22594AoDA05.A0b(100.0f);
        c22594AoDA05.A2R(18.0f);
        C22594AoD.A07(c22594AoDA05, migColorScheme);
        c22594AoDA05.A2W(9);
        c22594AoDA05.A0L();
        C29Y c29y = C29X.A02;
        C29X c29xA0f = AbstractC22362AkN.A0f(AbstractC93754aD.A0S(C0RG.A01, 100.0f, 0), C0RG.A00, migColorScheme.B7V());
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V, 0);
        AbstractC22353AkE.A1D(enumC34131dQ, c45761zk, c49312FhA0V, migColorScheme.B7P());
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0V);
        return C22594AoD.A06(c22594AoDA05, C2H5.A0Z(c41681s6AgU, c2h4A0V, c29xA0f));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA05;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C22605AoO.A01(this, 44));
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C41681s6 c41681s6 = c479229a.A06;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
        c22594AoDA05.A0q(100.0f);
        c22594AoDA05.A0a(80.0f);
        c22594AoDA05.A2R(18.0f);
        MigColorScheme migColorScheme = this.A06;
        C22594AoD.A07(c22594AoDA05, migColorScheme);
        c22594AoDA05.A2P();
        String str = this.A0A;
        String str2 = this.A09;
        Uri uri = this.A02;
        EnumC34131dQ enumC34131dQ = this.A05;
        String str3 = this.A08;
        String str4 = this.A07;
        EnumC34131dQ enumC34131dQ2 = this.A04;
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (zA1Y) {
            c1gbA05 = A05(enumC34131dQ2, c45761zkA0O, c2h4A0V, migColorScheme);
        } else if (uri != null) {
            C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
            c53eA0L.A1B(4);
            c53eA0L.A2P(uri);
            c53eA0L.A2T(A0B);
            c53eA0L.A2R(A0C);
            c53eA0L.A0p(80.0f);
            c53eA0L.A0b(100.0f);
            c53eA0L.A0L();
            c1gbA05 = AbstractC165617oR.A0E(c53eA0L);
        } else {
            c1gbA05 = A05(enumC34131dQ, c45761zkA0O, c2h4A0V, migColorScheme);
        }
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(c1gbA05, c2h4A0V);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
        if (!zA1Y) {
            str3 = str;
            str4 = str2;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22363AkO.A0P(AbstractC22363AkO.A0J(null, EnumC45451zD.A04, 0), C0RG.A01, 1.0f);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29T c29t = C29T.A0C;
        C29V c29v = C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str3, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false));
        AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, str4, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V3, c2h4A0V2, c29xA0P);
        c22594AoDA05.A2Y(AbstractC22355AkG.A0K(C2H5.A0V(c41681s6A0M, c2h4A0V2), c41681s6, c2h4A0V));
        c22594AoDA05.A15(migColorScheme.Az7());
        AbstractC165617oR.A1L(c22594AoDA05, new C22667ApT(26, c479229a, this, c2jgA00));
        c22594AoDA05.A27("SharedAttachmentContentItemLayout");
        return c22594AoDA05.A2N();
    }
}
