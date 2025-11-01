package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BgV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24482BgV extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29673DwS.A00(this, 38));
        int iA08 = AbstractC165627oS.A08(c2jgA00);
        C2JI.A00(c479229a, new C22457Alx(iA08, 8, this), AnonymousClass001.A1Z(iA08));
        C41681s6 c41681s6 = c479229a.A06;
        C44101wk c44101wk = new C44101wk(c41681s6);
        String str = this.A03;
        int i = 2132020359;
        int i2 = 2132020363;
        int i3 = 2132020361;
        int i4 = 2132020353;
        int i5 = 2132020357;
        int i6 = 2132020355;
        if (C24750yX.areEqual(str, "group_chat_upgrades")) {
            i = 2132020358;
            i2 = 2132020362;
            i3 = 2132020360;
            i4 = 2132020352;
            i5 = 2132020356;
            i6 = 2132020354;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        D9f d9fA0T = AbstractC22359AkK.A0T();
        boolean zAreEqual = C24750yX.areEqual(str, "group_chat_upgrades");
        MigColorScheme migColorScheme = this.A02;
        int iA03 = d9fA0T.A03(zAreEqual ? CO9.A0I : CO9.A0J, migColorScheme);
        CTo cTo = new CTo();
        cTo.A03 = i;
        cTo.A02 = i4;
        cTo.A00 = iA03;
        cTo.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iA032 = d9fA0T.A03(C24750yX.areEqual(str, "group_chat_upgrades") ? CO9.A0J : CO9.A0I, migColorScheme);
        CTo cTo2 = new CTo();
        cTo2.A03 = i2;
        cTo2.A02 = i5;
        cTo2.A00 = iA032;
        cTo2.A01 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iA033 = d9fA0T.A03(CO9.A0K, migColorScheme);
        CTo cTo3 = new CTo();
        cTo3.A03 = i3;
        cTo3.A02 = i6;
        cTo3.A00 = iA033;
        cTo3.A01 = 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA1H = AbstractC16250gj.A1H(cTo, cTo2, cTo3);
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, listA1H);
        c2q1A0U.A05(AbstractC165607oQ.A0b(new C22732Aqe(19, c479229a, this, c2jgA00)));
        Object objA00 = C2J4.A00(c479229a, C22496Ama.A00(c2q1A0U.A01(), c479229a, c2jgA00, 3), new Object[0]);
        C24750yX.A0C(objA00);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(AbstractC165637oT.A0P(null, C0RG.A00, 0), C0RG.A0A, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190107)), C0RG.A01, 1.0f, 1);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O((C1GB) objA00, c41681s6);
        int iA082 = AbstractC165627oS.A08(c2jgA00);
        C24750yX.A0G(migColorScheme, 1);
        C24185Bbi c24185Bbi = new C24185Bbi();
        c24185Bbi.A01 = migColorScheme;
        c24185Bbi.A00 = iA082;
        c24185Bbi.A02 = listA1H;
        return AbstractC22358AkJ.A0S(c24185Bbi, c41681s6, c2h4A0O, c29xA00);
    }
}
