package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.Bpy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25069Bpy extends C1H4 {
    public final C33899Fxo A00;
    public final int A01;
    public final FbUserSession A02;
    public final C29X A03;
    public final MigColorScheme A04;
    public final CharSequence A05;
    public final boolean A06;
    public final boolean A07;

    public C25069Bpy(FbUserSession fbUserSession, C29X c29x, C33899Fxo c33899Fxo, MigColorScheme migColorScheme, CharSequence charSequence, int i, boolean z, boolean z2) {
        C18Q.A0W(fbUserSession, migColorScheme, charSequence);
        this.A02 = fbUserSession;
        this.A04 = migColorScheme;
        this.A05 = charSequence;
        this.A07 = z;
        this.A06 = z2;
        this.A01 = i;
        this.A00 = c33899Fxo;
        this.A03 = c29x;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C272118f.A01(66086);
        C273418w c273418wA00 = C273518x.A00(67756);
        if (this.A06) {
            z = AbstractC165607oQ.A09(c479229a.A06).getBoolean(R.bool._name_removed__res_0x7f050002);
        }
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A04;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(migColorScheme));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            C273418w.A0G(c273418wA00);
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V, 0);
            c49312FhA0V.A2Q();
            c49312FhA0V.A0a(200.0f);
            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
            AbstractC22353AkE.A1O(c33291beA0Z, C01892.search_no_result_logo_light);
            Object objCsK = migColorScheme.CsK(AbstractC22359AkK.A0S(c33291beA0Z, C01892.search_no_result_logo_dark));
            C24750yX.A0F(objCsK);
            c49312FhA0V.A2R(AnonymousClass001.A01(objCsK));
            AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0V);
        }
        int i = this.A01;
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C41681s6 c41681s62 = c2h4A0V.A00;
        String strA0C = c41681s62.A0E.A0C(i);
        long jA04 = AbstractC22352AkD.A04(z ? AbstractC22353AkE.A02() : 0.0f);
        Integer num = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA04);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA0C, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        CharSequence charSequenceA04 = this.A05;
        JTW jtwA00 = JTW.A00(20, 1);
        if (AbstractC42005Jtd.A05(jtwA00, charSequenceA04, null)) {
            charSequenceA04 = AbstractC42005Jtd.A04(null, jtwA00, charSequenceA04, null);
            C24750yX.A0K(charSequenceA04, C18M.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
        }
        String strA09 = AbstractC480029j.A09(c2h4A0V, charSequenceA04, 2132032689);
        C29T c29t2 = C29T.A09;
        C29V c29v2 = C29V.A0B;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0c(null, enumC45451zD, num, 0), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, strA09, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        if (this.A07) {
            C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
            c24067BZoA05.A2R(migColorScheme);
            c24067BZoA05.A2P(2132032688);
            AbstractC22362AkN.A1N(c24067BZoA05, EnumC45451zD.A06, enumC45451zD);
            AbstractC165617oR.A1L(c24067BZoA05, new C22538AnI(29, c2h4A0V, this));
            C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
            C24750yX.A0C(c25457BwvA2N);
            c2h4A0V.A00(c25457BwvA2N);
        }
        C26T c26tA0E = C2H5.A0E(c41681s6, c2h4A0V, c29xA0d);
        C29X c29xA002 = AbstractC22362AkN.A0b(AbstractC22363AkO.A0N(null, EnumC45451zD.A03, 0, Double.doubleToRawLongBits(30.0d)), EnumC49692Gu.A05, C0RG.A0j, 0).A00(this.A03);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c2h4A0V2.A00);
        c22826AsKA05.A1o(c28u);
        C22826AsK.A07(c26tA0E, c2h4A0V2, c22826AsKA05);
        return C2H5.A0C(c41681s6, c2h4A0V2, c29xA002);
    }
}
