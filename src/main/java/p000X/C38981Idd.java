package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.confirmation.tetra.TetraConfirmationMessageRowView;

/* renamed from: X.Idd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38981Idd extends LMA {
    public FbUserSession A00;

    @Override // p000X.LMA
    public /* bridge */ /* synthetic */ void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) {
        AnonymousClass271 anonymousClass271;
        C1GB c1gbA06;
        C49698Nui c49698Nui = (C49698Nui) interfaceC44120KrQ;
        TetraConfirmationMessageRowView tetraConfirmationMessageRowView = (TetraConfirmationMessageRowView) this.A0I;
        C26u c26uA01 = C26D.A01(tetraConfirmationMessageRowView.A00, null, 0);
        String str = c49698Nui.A03;
        if (str == null) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(tetraConfirmationMessageRowView.A00, null);
            anonymousClass273A01.A0y(20.0f);
            anonymousClass273A01.A0x(12.0f);
            anonymousClass273A01.A0P();
            anonymousClass273A01.A2U();
            I14 i14A08 = AbstractC42040JuP.A08(tetraConfirmationMessageRowView.A00, 0);
            i14A08.A06 = str;
            i14A08.A04 = EnumC40022Iym.A0F;
            i14A08.A0o(true);
            AbstractC42040JuP.A0D(CallerContext.A08, i14A08, anonymousClass273A01);
            anonymousClass271 = anonymousClass273A01.A00;
        }
        c26uA01.A2P(anonymousClass271);
        Lf3 lf3 = c49698Nui.A00;
        if (lf3 == null && c49698Nui.A01 == null) {
            c1gbA06 = null;
        } else {
            CharSequence charSequence = c49698Nui.A01;
            C41681s6 c41681s6 = tetraConfirmationMessageRowView.A00;
            if (charSequence != null) {
                I14 i14A082 = AbstractC42040JuP.A08(c41681s6, 0);
                i14A082.A06 = charSequence;
                i14A082.A04 = EnumC40022Iym.A0H;
                i14A082.A0t(AnonymousClass277.HORIZONTAL, 16.0f);
                i14A082.A0t(AnonymousClass277.TOP, 12.0f);
                i14A082.A0t(AnonymousClass277.BOTTOM, 23.0f);
                c1gbA06 = i14A082.A0T(CallerContext.A08);
            } else {
                C38392IJp c38392IJpA06 = C38688IVd.A06(c41681s6, C01942._name_removed__res_0x7f1f0449);
                c38392IJpA06.A2O(lf3);
                c38392IJpA06.A0P();
                c38392IJpA06.A0y(12.0f);
                c38392IJpA06.A0x(23.0f);
                c1gbA06 = C38392IJp.A06(c38392IJpA06);
            }
        }
        c26uA01.A2P(c1gbA06);
        AbstractC36440HSv.A14(c26uA01, tetraConfirmationMessageRowView.A00);
        tetraConfirmationMessageRowView.A01.A12(AbstractC36440HSv.A0O(c26uA01.A00, tetraConfirmationMessageRowView.A00));
    }

    @Override // p000X.LMA
    public void A0B(AbstractC48678NGv abstractC48678NGv) {
    }
}
