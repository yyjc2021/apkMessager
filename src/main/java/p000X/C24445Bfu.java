package p000X;

import android.graphics.Typeface;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24445Bfu extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public boolean A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:16:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        int iCsG;
        int iBOd;
        int i;
        C24750yX.A0G(c479229a, 0);
        if (this.A02) {
            z = this.A03;
        }
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            C29Y c29y = C29X.A02;
            C29X c29xA0Q = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
            C25263BtJ c25263BtJ = new C25263BtJ();
            c25263BtJ.A00 = c29xA0Q;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c25263BtJ);
        }
        C33151bO c33151bO = (C33151bO) AbstractC29061Hl.A06(this.A00, 68393);
        C29Y c29y2 = C29X.A02;
        if (z) {
            iBOd = this.A01.Abh();
            i = 179;
        } else {
            boolean zA00 = c33151bO.A00();
            MigColorScheme migColorScheme = this.A01;
            if (!zA00) {
                iCsG = migColorScheme.CsG(EnumC44601xd.A09);
                Integer num = C0RG.A00;
                C29X c29xA0f = AbstractC22362AkN.A0f(null, num, iCsG);
                C2GD c2gd = C2GD.ABSOLUTE;
                Integer num2 = C0RG.A0Y;
                C29X c29xA00 = C61672qw.A00(C61692qy.A01(c29xA0f, num2, c2gd, 1), num, 100.0f, 0);
                Integer num3 = C0RG.A01;
                C29X c29xA0N = AbstractC165637oT.A0N(c29xA00, AbstractC165607oQ.A0q(num3, 100.0f, 0), num, c28u, 1);
                C41681s6 c41681s62 = c2h4A0V.A00;
                AbstractC22353AkE.A1K(c41681s62, c2h4A0V, c29xA0N);
                C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0N(C61692qy.A01(null, num3, "android.widget.Button", 0), AbstractC165607oQ.A0t(C0RG.A0N, AbstractC480029j.A08(c2h4A0V, 2132022992), 0), num2, c2gd, 1), num, c28u, 1);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                MigColorScheme migColorScheme2 = this.A01;
                c2h4A0V2.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, EnumC34131dQ.A1c, EnumC45771zl.SIZE_32, AbstractC165647oU.A0P(null, num, 0, AbstractC22357AkI.A0A()), !z ? EnumC45781zm.A04 : EnumC45781zm.A0J, migColorScheme2, num3));
                String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132022991);
                long jA0A = AbstractC165637oT.A0A(12.0f);
                int iAYk = !z ? migColorScheme2.AYk() : migColorScheme2.B7P();
                Typeface typeface = Typeface.DEFAULT;
                long jA04 = AbstractC165617oR.A04();
                C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, strA08, 0, iAYk);
                AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jA0A);
                AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
                c2imA0Y.A30(null);
                AbstractC165647oU.A18(c2imA0Y, false);
                AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, false);
                AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
                c2h4A0V.A00(C2H5.A0B(c41681s62, c2h4A0V2, c29xA01));
                return C2H5.A02(c41681s6, c2h4A0V);
            }
            iBOd = migColorScheme.BOd();
            i = 51;
        }
        iCsG = (iBOd & 16777215) | (i << 24);
        Integer num4 = C0RG.A00;
        C29X c29xA0f2 = AbstractC22362AkN.A0f(null, num4, iCsG);
        C2GD c2gd2 = C2GD.ABSOLUTE;
        Integer num22 = C0RG.A0Y;
        C29X c29xA002 = C61672qw.A00(C61692qy.A01(c29xA0f2, num22, c2gd2, 1), num4, 100.0f, 0);
        Integer num32 = C0RG.A01;
        C29X c29xA0N2 = AbstractC165637oT.A0N(c29xA002, AbstractC165607oQ.A0q(num32, 100.0f, 0), num4, c28u, 1);
        C41681s6 c41681s622 = c2h4A0V.A00;
        AbstractC22353AkE.A1K(c41681s622, c2h4A0V, c29xA0N2);
        C29X c29xA012 = C61692qy.A01(AbstractC165637oT.A0N(C61692qy.A01(null, num32, "android.widget.Button", 0), AbstractC165607oQ.A0t(C0RG.A0N, AbstractC480029j.A08(c2h4A0V, 2132022992), 0), num22, c2gd2, 1), num4, c28u, 1);
        C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s622);
        MigColorScheme migColorScheme22 = this.A01;
        c2h4A0V22.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, EnumC34131dQ.A1c, EnumC45771zl.SIZE_32, AbstractC165647oU.A0P(null, num4, 0, AbstractC22357AkI.A0A()), !z ? EnumC45781zm.A04 : EnumC45781zm.A0J, migColorScheme22, num32));
        String strA082 = AbstractC480029j.A08(c2h4A0V22, 2132022991);
        long jA0A2 = AbstractC165637oT.A0A(12.0f);
        if (!z) {
        }
        Typeface typeface2 = Typeface.DEFAULT;
        long jA042 = AbstractC165617oR.A04();
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c2h4A0V22.A00, strA082, 0, iAYk);
        AbstractC165637oT.A1D(c2h4A0V22, c2imA0Y2, 0, jA0A2);
        AbstractC165647oU.A0r(typeface2, c2h4A0V22, c2imA0Y2, jA042);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A18(c2imA0Y2, false);
        AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V22, c2imA0Y2, jA042), true, false);
        AbstractC165627oS.A1K(c2h4A0V22, c2imA0Y2);
        c2h4A0V.A00(C2H5.A0B(c41681s622, c2h4A0V22, c29xA012));
        return C2H5.A02(c41681s6, c2h4A0V);
    }
}
