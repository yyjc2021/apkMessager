package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bck, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24249Bck extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29354DrH.A00);
        EnumC34141dR enumC34141dR = AbstractC165627oS.A1Y(c2jgA00) ? EnumC34141dR.A36 : EnumC34141dR.A34;
        C2JK c2jk = C2JK.SIZE_36;
        MigColorScheme migColorScheme = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        String string = c41681s6.A0K(2132027204).toString();
        EnumC79033lr enumC79033lr = EnumC79033lr.A04;
        C4VK c4vk = new C4VK(C29T.A0A, c41681s6.A0K(AbstractC165627oS.A1Y(c2jgA00) ? 2132027241 : 2132027242).toString(), 0.0f, false, false);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C22660ApM.A00(c2jgA00, this, 11));
        EnumC45781zm enumC45781zm = EnumC45781zm.A04;
        return new C79043ls(enumC34141dR, c2jk, c49332FjA0b, null, null, enumC45781zm, null, enumC45781zm, enumC79033lr, c4vk, migColorScheme, string, true);
    }
}
