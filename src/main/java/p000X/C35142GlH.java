package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.messagelongpress.reportappattributionmenuitemplugin.ReportAppAttributionMenuItemPluginImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.GlH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35142GlH implements InterfaceC36348HOz {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C273418w A04;
    public final /* synthetic */ C273418w A05;
    public final /* synthetic */ C273418w A06;
    public final /* synthetic */ C273418w A07;
    public final /* synthetic */ InterfaceC187048r6 A08;
    public final /* synthetic */ EnumC113335Tj A09;
    public final /* synthetic */ Message A0A;
    public final /* synthetic */ ThreadSummary A0B;

    public C35142GlH(Context context, C0X0 c0x0, FbUserSession fbUserSession, C273418w c273418w, C273418w c273418w2, C273418w c273418w3, C273418w c273418w4, C273418w c273418w5, InterfaceC187048r6 interfaceC187048r6, EnumC113335Tj enumC113335Tj, Message message, ThreadSummary threadSummary) {
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A08 = interfaceC187048r6;
        this.A0B = threadSummary;
        this.A0A = message;
        this.A01 = c0x0;
        this.A09 = enumC113335Tj;
        this.A05 = c273418w;
        this.A06 = c273418w2;
        this.A07 = c273418w3;
        this.A03 = c273418w4;
        this.A04 = c273418w5;
    }

    @Override // p000X.InterfaceC36348HOz
    public void CPV() {
        FbUserSession fbUserSession = this.A02;
        C0X0 c0x0 = this.A01;
        ThreadSummary threadSummary = this.A0B;
        C181278g2 c181278g2 = (C181278g2) C273418w.A0D(this.A05);
        C02P c02p = (C02P) C273418w.A0D(this.A06);
        C273418w.A0G(this.A07);
        ReportAppAttributionMenuItemPluginImplementation.A00(c0x0, fbUserSession, c02p, ECH.A0J(this.A03), this.A09, (GE3) C273418w.A0D(this.A04), this.A0A, c181278g2, threadSummary, EnumC113315Th.A0P);
    }

    @Override // p000X.InterfaceC36348HOz
    public void CPW() {
        String string;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        MigColorScheme migColorSchemeB0P = this.A08.B0P();
        C24750yX.A0C(migColorSchemeB0P);
        ThreadSummary threadSummary = this.A0B;
        Message message = this.A0A;
        C34119G7u c34119G7u = (C34119G7u) AbstractC272018e.A05(100022);
        EnumC28011By enumC28011By = threadSummary.A0c;
        String strA0y = AbstractC22353AkE.A0y(threadSummary);
        ThreadKey threadKey = threadSummary.A0g;
        if (threadKey == null || (string = AbstractC165617oR.A0j(threadKey).toString()) == null) {
            string = "";
        }
        String strA0g = C18O.A0g(threadSummary.A0i);
        String str = message.A1f;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        c34119G7u.A00(context, fbUserSession, enumC28011By, migColorSchemeB0P, strA0y, string, strA0g, str);
    }
}
