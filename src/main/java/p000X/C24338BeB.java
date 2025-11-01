package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.chatcaptain.educationalsheet.ChatCaptainEducationSheetParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.BeB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24338BeB extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public ChatCaptainEducationSheetParams A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A06));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, zA1b ? 1 : 0);
        c49312FhA05.A0F();
        c49312FhA05.A0L();
        AbstractC165617oR.A1J(c49312FhA05, EnumC45451zD.A03, AnonymousClass277.RIGHT);
        c49312FhA05.A2R(C01892.f3540xe8152581);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, zA1b ? 1 : 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V2, 2132019957);
        c2heA05.A2X();
        c2heA05.A2U();
        c2heA05.A2g(1);
        MigColorScheme migColorScheme = this.A03;
        c2heA05.A2p(migColorScheme);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        c2heA05.A2O(alignment);
        c2heA05.A0K();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s63, c2h4A0V2, c2heA05, zA1b ? 1 : 0);
        int i = this.A00;
        c2heA0e.A2q(i > 0 ? AbstractC480029j.A0A(c2h4A0V2, AnonymousClass001.A1a(this.A02.A03, i), 2132019955) : AbstractC480029j.A09(c2h4A0V2, this.A02.A03, 2132019956));
        c2heA0e.A2c();
        AbstractC165617oR.A1D(c2heA0e, EnumC45451zD.A09);
        c2heA0e.A2V();
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2O(alignment);
        c2heA0e.A0K();
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0e);
        return AbstractC165617oR.A0J(C2H5.A0J(c41681s62, c2h4A0V2, null, c28u, null), c41681s6, c2h4A0V, c29xA00);
    }
}
