package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195399Jm extends C1H4 {
    public FbUserSession A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CharSequence charSequence;
        String str;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C21714AYb.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, AYZ.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C21713AYa.A00);
        Object objA00 = C2J4.A00(c479229a, new C22464Am4(this, 48), new Object[0]);
        AbstractC36459HTy abstractC36459HTy = (AbstractC36459HTy) C2J4.A00(c479229a, new C22688Apo(21, c2jgA003, this), new Object[0]);
        C2JI.A00(c479229a, new C22472AmC(45, objA00, c2jgA00, c2jgA002), new Object[]{objA00});
        C2JI.A00(c479229a, new C22688Apo(20, objA00, c479229a), new Object[]{objA00});
        if (!AbstractC165627oS.A1Y(c2jgA00) || (charSequence = (CharSequence) c2jgA002.A00()) == null || AbstractC18130li.A0Q(charSequence) || (str = (String) c2jgA002.A00()) == null) {
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A03(c41681s6, AbstractC165627oS.A0V(c41681s6));
        }
        Uri uriA0F = AbstractC93734aB.A0F(str);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0T = AbstractC165637oT.A0T(C61692qy.A01(C61672qw.A00(C61672qw.A00(null, num, 100.0f, 0), C0RG.A01, 100.0f, 0), num, C28u.CENTER, 1), C0RG.A1G, new C29976E3r(objA00, 24));
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C53E c53eA06 = C53C.A06(c2h4A0V.A00);
        c53eA06.A00.A03 = C53D.A04;
        c53eA06.A2P(uriA0F);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0J = true;
        c53gA0E.A0K = true;
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2Q(abstractC36459HTy);
        c53eA06.A1J(500);
        c53eA06.A19(500);
        c53eA06.A0b(100.0f);
        c53eA06.A0q(100.0f);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        return C2H5.A0F(c41681s62, c2h4A0V, c29xA0T);
    }
}
