package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bbp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24192Bbp extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A01;
        String strA08 = AbstractC480029j.A08(c479229a, 2132034038);
        CAZ cazA00 = CAZ.A00(COA.A0l, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A50;
        String strA0x = AbstractC22362AkN.A0x(c479229a.A06.A0C, c479229a, 2132034035);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA0w = AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, strA0x), BSR.A00(EnumC34131dQ.A2k, c29v, c29t, D0I.A00(C18N.A0F(AbstractC480329m.A00(c479229a)), this.A00, migColorScheme, AbstractC480029j.A08(c479229a, 2132034036), "https://www.facebook.com/legal/messenger_supplemental_privacy_policy", "[[Supplemental Privacy Policy]]", AbstractC480029j.A08(c479229a, 2132034037))));
        String strA082 = AbstractC480029j.A08(c479229a, 2132034034);
        return new C25014Bp5(null, CJ9.A02, null, new BW6(null, new BT7(DFG.A00(this, 77), DFI.A01(c479229a, this, 21), strA082, AbstractC480029j.A08(c479229a, 2132034044)), null, cazA00, strA08, null, null, null, null, listA0w, false, true), migColorScheme, false);
    }
}
