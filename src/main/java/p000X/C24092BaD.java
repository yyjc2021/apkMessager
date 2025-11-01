package p000X;

import android.graphics.Typeface;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.BaD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24092BaD extends C1H4 {
    public FbUserSession A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29593DvA.A00, AbstractC22352AkD.A1b(c479229a));
        C273418w c273418w = (C273418w) C2J4.A00(c479229a, C29675DwU.A00(c479229a, 49), new Object[0]);
        int i = C18N.A1X(C1CO.A08(), 36321052385166542L) ? 2132022989 : 2132022988;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC22362AkN.A0d(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, "android.widget.Button", 0)), c479229a, 2132022987, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A2T(ImageView.ScaleType.CENTER);
        AbstractC49322Fi.A00(c49312FhA05, AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC22357AkI.A0A()));
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3y;
        C0M4 c0m4 = c273418w.A00;
        AbstractC22353AkE.A1D(enumC34131dQ, c45761zk, c49312FhA05, AbstractC22354AkF.A0i(c0m4).B7S());
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        long jA0A = AbstractC165637oT.A0A(12.0f);
        int iB7S = AbstractC22354AkF.A0i(c0m4).B7S();
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, 0, iB7S);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165637oT.A1E(c2h4A0V, c2imA0Y, jA04);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0d);
    }
}
