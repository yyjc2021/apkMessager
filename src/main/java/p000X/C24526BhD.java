package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.publicchats.prompts.PromptResponsesThreeDotMenusBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;

/* renamed from: X.BhD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24526BhD extends C1H4 {
    public FbUserSession A00;
    public PromptResponsesThreeDotMenusBottomSheetFragment A01;
    public MigColorScheme A02;
    public PromptArgs A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C58G c58gA0Y;
        C58G c58gA0Y2;
        C58G c58gA0Y3;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        PromptArgs promptArgs = this.A03;
        if (promptArgs.A05 && this.A04 && promptArgs.A00 > C273418w.A00(D4E.A00)) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C58H c58hA05 = C58G.A05(c41681s62);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V, 2132022283);
            MigColorScheme migColorScheme = this.A02;
            c1083656wA0c.A05(migColorScheme);
            AbstractC22364AkP.A0j(C41681s6.A00(c41681s62), C5D0.A05, c1083656wA0c, migColorScheme, c45761zkA0K.A04(EnumC34131dQ.A2K));
            c58gA0Y = AbstractC22360AkL.A0Y(c58hA05, DRS.A00(this, 158), c1083656wA0c);
        } else {
            c58gA0Y = null;
        }
        c2h4A0V.A00(c58gA0Y);
        if (this.A03.A05 && this.A04) {
            C41681s6 c41681s63 = c2h4A0V.A00;
            C58H c58hA052 = C58G.A05(c41681s63);
            C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
            AbstractC22354AkF.A1U(c1083656wA0c2, c2h4A0V, 2132021555);
            MigColorScheme migColorScheme2 = this.A02;
            c1083656wA0c2.A05(migColorScheme2);
            c1083656wA0c2.A03 = C5D0.A05.A02(C41681s6.A00(c41681s63), "", c45761zkA0K.A01(), migColorScheme2.Ajl());
            c1083656wA0c2.A04(EnumC1083756x.DESTRUCTIVE);
            c58gA0Y2 = AbstractC22360AkL.A0Y(c58hA052, DRS.A00(this, 157), c1083656wA0c2);
        } else {
            c58gA0Y2 = null;
        }
        c2h4A0V.A00(c58gA0Y2);
        if (this.A03.A05) {
            c58gA0Y3 = null;
        } else {
            C41681s6 c41681s64 = c2h4A0V.A00;
            C58H c58hA053 = C58G.A05(c41681s64);
            C1083656w c1083656wA0c3 = AbstractC22352AkD.A0c();
            AbstractC22354AkF.A1U(c1083656wA0c3, c2h4A0V, 2132031644);
            MigColorScheme migColorScheme3 = this.A02;
            c1083656wA0c3.A05(migColorScheme3);
            AbstractC22364AkP.A0j(C41681s6.A00(c41681s64), C5D0.A05, c1083656wA0c3, migColorScheme3, c45761zkA0K.A04(EnumC34131dQ.A1h));
            c58gA0Y3 = AbstractC22360AkL.A0Y(c58hA053, DRS.A00(this, 159), c1083656wA0c3);
        }
        return AbstractC165617oR.A0H(c58gA0Y3, c41681s6, c2h4A0V);
    }
}
