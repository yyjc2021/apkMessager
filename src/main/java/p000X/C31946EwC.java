package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.EwC */
/* loaded from: classes7.dex */
public final class C31946EwC extends C1H4 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public C0X0 A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C209189wx A05;
    public C209109wp A06;
    public ThreadSummary A07;
    public MigColorScheme A08;
    public Capabilities A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(163);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        FbUserSession fbUserSession = this.A04;
        C6T5 c6t5A07 = c186188pa.A07(contextA00, fbUserSession);
        C41681s6 c41681s6 = c479229a.A06;
        C41731sB c41731sB = c41681s6.A0E;
        boolean z = this.A0A;
        String strA0C = c41731sB.A0C(z ? 2132026244 : 2132032793);
        if (strA0C == null) {
            strA0C = "";
        }
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        View.OnClickListener onClickListener = this.A00;
        MigColorScheme migColorScheme = this.A08;
        GwU gwUA00 = GwU.A00(onClickListener, 15);
        C18P.A1J(fbUserSession, migColorScheme);
        C31890EvH c31890EvH = new C31890EvH();
        c31890EvH.A00 = fbUserSession;
        c31890EvH.A02 = gwUA00;
        c31890EvH.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A00.A00(c31890EvH);
        C209189wx c209189wx = this.A05;
        C209109wp c209109wp = this.A06;
        ThreadSummary threadSummary = this.A07;
        Capabilities capabilities = this.A09;
        C0X0 c0x0 = this.A03;
        C0X0 c0x02 = this.A02;
        C24750yX.A0F(c6t5A07);
        C181628gl c181628glA03 = C181628gl.A03(AbstractC480329m.A00(c2h4A00), null, c0x0, c0x02, fbUserSession, threadSummary.A0i, threadSummary, null, new C35553GuG(), c6t5A07, new C35554GuH(), new C35555GuI(), new C35558GuL(), null, null, capabilities);
        C41681s6 c41681s62 = c2h4A00.A00;
        AbstractC22352AkD.A1I(c41681s62);
        C32109Ez7 c32109Ez7 = new C32109Ez7();
        c32109Ez7.A00 = fbUserSession;
        c32109Ez7.A02 = c209109wp;
        C6T9 c6t9 = c209189wx.A00;
        if (c6t9 == null) {
            C24750yX.A0O("_messageListComponentBinder");
            throw C0RU.createAndThrow();
        }
        c32109Ez7.A03 = c6t9;
        c32109Ez7.A04 = c181628glA03;
        c32109Ez7.A01 = c209189wx.A02;
        c32109Ez7.A05 = migColorScheme;
        C2Sd c2SdA05 = C2SV.A05(c41681s62);
        c2SdA05.A0K();
        c2SdA05.A2a(true);
        c2SdA05.A2W(c32109Ez7);
        c2h4A00.A00(c2SdA05.A2N());
        boolean z2 = !z;
        Gw3 gw3 = new Gw3(this, 2);
        C29Y c29y = C29X.A02;
        return AbstractC165617oR.A0H(new C25098BqR(C61692qy.A01(C61692qy.A01(AbstractC165637oT.A0Q(C80U.A00(null, C0RG.A1O, C18O.A05(EnumC45451zD.A04)), C0RG.A00, migColorScheme.BHB(), 2), C0RG.A05, ViewOutlineProvider.BOUNDS, 2), C0RG.A0F, Boolean.valueOf(z2), 2), C29V.A0B, gw3, EnumC94054aj.A02, migColorScheme, strA0C, strA0C, null, null, z2), c41681s6, c2h4A00);
    }
}
