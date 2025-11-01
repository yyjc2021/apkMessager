package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.publicchats.prompts.PromptUnsendResponseBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bcz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24264Bcz extends C1H4 {
    public FbUserSession A00;
    public PromptUnsendResponseBottomSheetFragment A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, C22404Al4.A0B(this, 44));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C58H c58hA05 = C58G.A05(c41681s62);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V, 2132034948);
        MigColorScheme migColorScheme = this.A02;
        c1083656wA0c.A05(migColorScheme);
        C158027b5 c158027b5 = C5D0.A05;
        Context contextA00 = C41681s6.A00(c41681s62);
        c1083656wA0c.A03 = c158027b5.A02(contextA00, "", c45761zkA0K.A01(), migColorScheme.Ajl());
        c1083656wA0c.A04(EnumC1083756x.DESTRUCTIVE);
        DRS.A02(c1083656wA0c, this, 161);
        AbstractC22359AkK.A1L(c2h4A0V, c1083656wA0c.A00(), c58hA05);
        C58H c58hA052 = C58G.A05(c41681s62);
        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
        AbstractC22354AkF.A1U(c1083656wA0c2, c2h4A0V, 2132031110);
        MigColorScheme migColorScheme2 = this.A02;
        c1083656wA0c2.A05(migColorScheme2);
        C24750yX.A0C(contextA00);
        c1083656wA0c2.A03 = c158027b5.A02(contextA00, "", c45761zkA0K.A00(), migColorScheme2.B7P());
        c1083656wA0c2.A01();
        DRS.A02(c1083656wA0c2, this, 160);
        AbstractC22359AkK.A1L(c2h4A0V, c1083656wA0c2.A00(), c58hA052);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}
