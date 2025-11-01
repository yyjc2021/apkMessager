package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BnF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24900BnF extends C1H4 {
    public static final CallerContext A02 = CallerContext.A0C("CoplayCustomUpdateConsentDialogLayoutSpec", "CoplayCustomUpdateConsentDialogLayoutSpec");
    public FbUserSession A00;
    public LJV A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C194669Gg c194669GgA0w;
        BOE boeA0w;
        C24750yX.A0G(c479229a, 0);
        C194739Gn c194739Gn = ((CRV) AbstractC29061Hl.A06(this.A00, 68169)).A00;
        if (c194739Gn == null || (c194669GgA0w = c194739Gn.A0w()) == null || (boeA0w = c194669GgA0w.A0w()) == null) {
            LJV ljv = this.A01;
            DialogInterfaceC37358Hog dialogInterfaceC37358Hog = ljv.A00;
            if (dialogInterfaceC37358Hog != null) {
                dialogInterfaceC37358Hog.dismiss();
            }
            ljv.A00();
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A03(c41681s6, AbstractC165627oS.A0V(c41681s6));
        }
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66204);
        int iA04 = AbstractC93754aD.A0O().A04(EnumC34131dQ.A0R);
        BOD bodA0w = boeA0w.A0w();
        String strA0t = bodA0w != null ? bodA0w.A0t(-737588058) : null;
        if (strA0t == null) {
            strA0t = "";
        }
        Uri uriA0F = AbstractC93734aB.A0F(strA0t);
        C29Y c29y = C29X.A02;
        C29X c29xA0f = AbstractC22362AkN.A0f(AbstractC22362AkN.A0P(null, 16.0d, 0), C0RG.A00, migColorScheme.AeB());
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s63);
        c53eA06.A2T(A02);
        c53eA06.A2P(uriA0F);
        c53eA06.A17(2132021008);
        c53eA06.A0a(100.0f);
        c53eA06.A0p(100.0f);
        c53eA06.A0r(12.0f);
        c53eA06.A0s(48.0f);
        C53G c53gA0F = AbstractC22364AkP.A0F();
        AbstractC22352AkD.A1F(c53gA0F);
        AbstractC165617oR.A18(c53eA06, c53gA0F);
        AbstractC22356AkH.A1B(c53eA06, c2h4A0V);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s63, migColorScheme, 0);
        AbstractC165607oQ.A1S(c2heA0n, c2h4A0V, 2132020966);
        c2heA0n.A2T();
        c2heA0n.A2Y();
        c2heA0n.A2Q();
        c2heA0n.A0r(12.0f);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s63, c2h4A0V, migColorScheme, c2heA0n, 0);
        AbstractC165607oQ.A1S(c2heA0Y, c2h4A0V, 2132020964);
        c2heA0Y.A2T();
        c2heA0Y.A2Z();
        c2heA0Y.A2Q();
        c2heA0Y.A0r(12.0f);
        C2HE c2heA0Y2 = AbstractC22361AkM.A0Y(c41681s63, c2h4A0V, migColorScheme, c2heA0Y, 0);
        String strA0l = boeA0w.A0l();
        c2heA0Y2.A2q(AbstractC480029j.A09(c2h4A0V, strA0l != null ? strA0l : "", 2132020965));
        c2heA0Y2.A2T();
        c2heA0Y2.A2Z();
        c2heA0Y2.A2Q();
        c2heA0Y2.A0r(32.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0Y2);
        C22824AsI c22824AsIA06 = C22824AsI.A06(c41681s63, migColorScheme);
        c22824AsIA06.A2T(AbstractC480029j.A08(c2h4A0V, 2132020962));
        AbstractC165617oR.A1L(c22824AsIA06, new C22477AmH(12, this, c2h4A0V));
        c22824AsIA06.A2P(iA04);
        C22825AsJ c22825AsJ = c22824AsIA06.A01;
        c22825AsJ.A01 = 32;
        c22825AsJ.A00 = 2132344837;
        c2h4A0V.A00(c22824AsIA06.A2N());
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s63, migColorScheme, 0);
        AbstractC165607oQ.A1S(c2heA0n2, c2h4A0V, 2132020963);
        AbstractC22352AkD.A1N(c2heA0n2);
        c2heA0n2.A2d();
        c2heA0n2.A11(12.0f);
        c2heA0n2.A0r(16.0f);
        AbstractC22361AkM.A1H(c2h4A0V, c2heA0n2, new C22477AmH(13, this, c2h4A0V));
        return C2H5.A0E(c41681s62, c2h4A0V, c29xA0f);
    }
}
