package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.communityhighlights.model.CommunityHighlightsMediaViewerArgs;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;

/* renamed from: X.Bcf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24244Bcf extends C1H4 {
    public FbUserSession A00;
    public CommunityHighlightsMediaViewerArgs A01;
    public MigColorScheme A02;

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d A[PHI: r9
      0x001d: PHI (r9v11 java.lang.String) = (r9v0 java.lang.String), (r9v12 java.lang.String) binds: [B:12:0x001b, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0023 A[PHI: r9
      0x0023: PHI (r9v10 java.lang.String) = (r9v0 java.lang.String), (r9v11 java.lang.String) binds: [B:12:0x001b, B:14:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0027 A[PHI: r9 r26
      0x0027: PHI (r9v1 java.lang.String) = (r9v10 java.lang.String), (r9v11 java.lang.String) binds: [B:16:0x0025, B:14:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r26v0 java.lang.String) = (r26v4 java.lang.String), (r26v5 java.lang.String) binds: [B:16:0x0025, B:14:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002d A[PHI: r9 r26
      0x002d: PHI (r9v9 java.lang.String) = (r9v1 java.lang.String), (r9v10 java.lang.String) binds: [B:18:0x002b, B:16:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r26v3 java.lang.String) = (r26v0 java.lang.String), (r26v4 java.lang.String) binds: [B:18:0x002b, B:16:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0229 A[PHI: r9 r25 r26
      0x0229: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v9 java.lang.String) binds: [B:18:0x002b, B:20:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0229: PHI (r25v1 java.lang.String) = (r25v0 java.lang.String), (r25v3 java.lang.String) binds: [B:18:0x002b, B:20:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0229: PHI (r26v1 java.lang.String) = (r26v0 java.lang.String), (r26v3 java.lang.String) binds: [B:18:0x002b, B:20:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String str;
        String str2;
        String str3;
        String str4;
        C24750yX.A0G(c479229a, 0);
        CommunityHighlightsMediaViewerArgs communityHighlightsMediaViewerArgs = this.A01;
        String str5 = communityHighlightsMediaViewerArgs != null ? communityHighlightsMediaViewerArgs.A00 : null;
        if (str5 == null) {
            str5 = "";
        }
        if (communityHighlightsMediaViewerArgs == null || (str = communityHighlightsMediaViewerArgs.A01) == null) {
            str = "";
            if (communityHighlightsMediaViewerArgs != null) {
                String str6 = communityHighlightsMediaViewerArgs.A04;
                str2 = str6;
                if (str6 == null) {
                    str2 = "";
                    if (communityHighlightsMediaViewerArgs != null) {
                        String str7 = communityHighlightsMediaViewerArgs.A03;
                        str3 = str7;
                        if (str7 == null) {
                            str3 = "";
                            str4 = communityHighlightsMediaViewerArgs == null ? null : communityHighlightsMediaViewerArgs.A05;
                        }
                    }
                }
            }
        }
        UserKey userKeyA0a = C18N.A0a(str5);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0F(userKeyA0a);
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        long jA06 = AbstractC165617oR.A06();
        long jA0F = AbstractC165627oS.A0F();
        Integer num2 = C0RG.A06;
        C29X c29xA003 = C61682qx.A00(c29xA002, num2, 0, jA06);
        Integer num3 = C0RG.A07;
        C29X c29xA004 = C61682qx.A00(c29xA003, num3, 0, jA0F);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        MigColorScheme migColorScheme = this.A02;
        FbUserSession fbUserSession2 = this.A00;
        C53292Zf c53292Zf = AbstractC53282Ze.A06;
        C24750yX.A0D(c53292Zf);
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        AbstractC22359AkK.A1H(new C64792wc(fbUserSession2, c29xA01, c53292Zf, null, enumC53342Zk, enumC53342Zk, EnumC53392Zp.A04, migColorScheme, userKeyA0a, null, 0), c41681s63, c2h4A0V3, c2h4A0V2);
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(C0RG.A04, 0, AbstractC165627oS.A0G()), num, 100.0f, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme2 = this.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        AbstractC22359AkK.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s64, c2h4A0V5, c2h4A0V4);
        C29X c29xA0P = AbstractC22361AkM.A0P(null, new HK8(fbUserSession, c2h4A0V4, str4, 8));
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
        C29X c29xA005 = C61672qw.A00(null, C0RG.A0N, 50.0f, 0);
        C41681s6 c41681s65 = c2h4A0V6.A00;
        C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s65);
        C29X c29xA006 = C61682qx.A00(null, C0RG.A05, 0, AbstractC22357AkI.A05());
        C41681s6 c41681s66 = c2h4A0V7.A00;
        C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s66);
        C29T c29t2 = C29T.A04;
        C29V c29v2 = C29V.A0B;
        MigColorScheme migColorScheme3 = this.A02;
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        AbstractC165627oS.A1H(new C2H1(alignment, truncateAt2, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v2, null, c29t2, migColorScheme3, null, str3, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s66, c2h4A0V8, c2h4A0V7, c29xA006);
        C2H4 c2h4A0V9 = AbstractC165627oS.A0V(c41681s66);
        AbstractC22359AkK.A1H(new C2H1(alignment, truncateAt2, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v2, null, c29t2, migColorScheme3, null, AbstractC480029j.A08(c2h4A0V9, 2132020393), null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s66, c2h4A0V9, c2h4A0V7);
        c2h4A0V6.A00(C2H5.A0X(c41681s65, c2h4A0V7, c29xA005));
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29X c29xA007 = C61682qx.A00(null, C0RG.A08, 0, jA0F);
        C2H4 c2h4A0V10 = AbstractC165627oS.A0V(c41681s65);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V10, 0);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0J;
        MigColorScheme migColorScheme4 = this.A02;
        AbstractC22353AkE.A1D(enumC34131dQ, c45761zkA0O, c49312FhA0V, migColorScheme4.BCP());
        c49312FhA0V.A0p(20.0f);
        c49312FhA0V.A0a(20.0f);
        c49312FhA0V.A2Q();
        AbstractC165607oQ.A1Q(c2h4A0V10, c49312FhA0V);
        AbstractC22359AkK.A1J(new C2H1(alignment, truncateAt2, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v2, null, c29t2, migColorScheme4, null, AbstractC480029j.A08(c2h4A0V10, 2132020394), null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s65, c2h4A0V10, c2h4A0V6, c29xA007);
        AbstractC165627oS.A1I(C2H5.A0W(c41681s64, c2h4A0V6, c29xA0P), c41681s63, c2h4A0V4, c2h4A0V2, c29xA0M);
        c2h4A0V.A00(C2H5.A0f(c41681s62, c2h4A0V2, c29xA004));
        AbstractC165627oS.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, C29T.A02, this.A02, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, C61682qx.A00(C61682qx.A00(null, num2, 0, jA06), num3, 0, AbstractC165627oS.A0B()));
        return C2H5.A09(c41681s6, c2h4A0V, c29xA00);
    }
}
