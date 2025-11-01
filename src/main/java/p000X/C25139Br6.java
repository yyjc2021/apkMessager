package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Map;

/* renamed from: X.Br6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25139Br6 extends C1H4 {
    public static final CallerContext A0G = CallerContext.A0B("MediaComponent");
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public long A04;
    public Uri A05;
    public FbUserSession A06;
    public C4ZN A07;
    public InterfaceC44277Kty A08;
    public MigColorScheme A09;
    public InterfaceC147926v3 A0A;
    public InterfaceC22192AhL A0B;
    public Integer A0C;
    public Long A0D;
    public boolean A0E;
    public boolean A0F;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        Map mapAyY;
        C26T c26tA07;
        C26T c26tA072;
        C1GB c1gbA0H;
        String str;
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29329Dqs.A00, AbstractC22352AkD.A1b(c479229a));
        Object objA00 = C29691Dwk.A00(c479229a, this, new Object[]{Integer.valueOf(this.A03), this.A08}, 9);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61692qy.A01(C61672qw.A00(c29xA0d, num2, 100.0f, 0), C0RG.A0D, "media", 2), C0RG.A04, new C22554AnZ(objA00, 19), 2), C0RG.A03, new C22554AnZ(this, 20), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Uri uri = this.A05;
        if (uri == null) {
            BZJ bzjA05 = C25379Bvf.A05(c2h4A0V.A00);
            C27773D3j.A00(bzjA05, 0);
            bzjA05.A2R(EnumC25909CJh.A04);
            bzjA05.A0q(100.0f);
            bzjA05.A0b(100.0f);
            bzjA05.A2P(this.A00);
            c1gbA0H = bzjA05.A2N();
            C24750yX.A0C(c1gbA0H);
        } else {
            FbUserSession fbUserSession = this.A06;
            Integer num3 = this.A0C;
            boolean zA1W = C18O.A1W(num3, num2);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C26T c26tA0Y = null;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C53E c53eA06 = C53C.A06(c41681s63);
            InterfaceC147926v3 interfaceC147926v3 = this.A0A;
            if (interfaceC147926v3 != null) {
                C83A c83aA00 = AnonymousClass839.A00(C41681s6.A00(c41681s63), uri);
                int iIntValue = num3.intValue();
                if (iIntValue == 0) {
                    str = "ThreadImage";
                } else {
                    if (iIntValue != 1) {
                        throw C18N.A16();
                    }
                    str = "ThreadVideo";
                }
                c83aA00.A06 = str;
                mapAyY = interfaceC147926v3.AyY(fbUserSession, null, new C83B(c83aA00), 0);
            } else {
                mapAyY = null;
            }
            c53eA06.A2S(C5LL.A01(uri, mapAyY));
            c53eA06.A0p(this.A02);
            c53eA06.A0a(this.A01);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            MigColorScheme migColorScheme = this.A09;
            c53gA0E.A03(migColorScheme.Az7());
            c53gA0E.A0M = true;
            AbstractC22352AkD.A1F(c53gA0E);
            AbstractC165607oQ.A1J(c53gA0E, AbstractC165637oT.A05(c2h4A0V2, this.A00));
            ((HTF) c53gA0E).A0A = this.A07;
            if (this.A0E) {
                c53gA0E.A06(AbstractC22352AkD.A06(migColorScheme.BOb()));
            }
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A2T(A0G);
            c53eA06.A00.A07 = Boolean.valueOf(this.A0F);
            c53eA06.A2Q(new C189468wC(uri, this, 2));
            AbstractC22356AkH.A1B(c53eA06, c2h4A0V2);
            boolean z = this.A0E;
            if (z) {
                Drawable drawableA0A = c45761zk.A0A(EnumC34131dQ.A1p, this.A09.AWt());
                C29X c29xA0L = AbstractC22361AkM.A0L(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), 1);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c2h4A0V3.A00, 0);
                c49312FhA0g.A2Q();
                AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA0g);
                c26tA07 = C2H5.A07(c41681s63, c2h4A0V3, c29xA0L);
            } else {
                c26tA07 = null;
            }
            c2h4A0V2.A00(c26tA07);
            if (!zA1W || z) {
                c26tA072 = null;
            } else {
                Drawable drawableA0A2 = c45761zk.A0A(EnumC34131dQ.A5m, this.A09.AYk());
                C29X c29xA0Q = AbstractC165647oU.A0Q(AbstractC22361AkM.A0L(null, 1), num, num2, 100.0f, 0);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
                C49312Fh c49312FhA0g2 = AbstractC165607oQ.A0g(drawableA0A2, c2h4A0V4.A00, 0);
                AbstractC22356AkH.A1D(c49312FhA0g2);
                float fA05 = AbstractC165637oT.A05(c2h4A0V4, 16.0d);
                MigColorScheme migColorScheme2 = this.A09;
                c49312FhA0g2.A1Q(AbstractC50172Iv.A03(fA05, migColorScheme2.AbG(), migColorScheme2.AbG()));
                c49312FhA0g2.A2Q();
                AbstractC165607oQ.A1Q(c2h4A0V4, c49312FhA0g2);
                c26tA072 = C2H5.A07(c41681s63, c2h4A0V4, c29xA0Q);
            }
            c2h4A0V2.A00(c26tA072);
            if (zA1W) {
                String strA00 = ((C36480HUx) C272118f.A01(101334)).A00(this.A04);
                C29X c29xA0L2 = AbstractC22361AkM.A0L(null, 1);
                long jA0B = AbstractC165627oS.A0B();
                C29X c29xA0V = AbstractC22362AkN.A0V(c29xA0L2, AbstractC165607oQ.A0s(C0RG.A0C, 1, jA0B), 1, jA0B);
                float fA052 = AbstractC165637oT.A05(c2h4A0V2, 16.0d);
                MigColorScheme migColorScheme3 = this.A09;
                C29X c29xA0I = AbstractC22362AkN.A0I(C61692qy.A01(c29xA0V, num, AbstractC50172Iv.A03(fA052, migColorScheme3.AbG(), migColorScheme3.AbG()), 2), 4.0d, 0);
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
                C29T c29t = C29T.A04;
                c26tA0Y = AbstractC165607oQ.A0Y(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0G, null, c29t, this.A09, null, strA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s63, c2h4A0V5, c29xA0I);
            }
            c1gbA0H = AbstractC165617oR.A0H(c26tA0Y, c41681s62, c2h4A0V2);
        }
        return AbstractC165607oQ.A0a(c1gbA0H, c41681s6, c2h4A0V, c29xA01);
    }
}
