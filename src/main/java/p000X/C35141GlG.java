package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.messagelongpress.reportappattributionmenuitemplugin.ReportAppAttributionMenuItemPluginImplementation;

/* renamed from: X.GlG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35141GlG implements InterfaceC36348HOz {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C273418w A04;
    public final /* synthetic */ C273418w A05;
    public final /* synthetic */ C273418w A06;
    public final /* synthetic */ EnumC113335Tj A07;
    public final /* synthetic */ Message A08;
    public final /* synthetic */ ThreadSummary A09;

    public C35141GlG(C0X0 c0x0, FbUserSession fbUserSession, C273418w c273418w, C273418w c273418w2, C273418w c273418w3, C273418w c273418w4, C273418w c273418w5, EnumC113335Tj enumC113335Tj, Message message, ThreadSummary threadSummary) {
        this.A01 = fbUserSession;
        this.A00 = c0x0;
        this.A09 = threadSummary;
        this.A07 = enumC113335Tj;
        this.A08 = message;
        this.A04 = c273418w;
        this.A05 = c273418w2;
        this.A06 = c273418w3;
        this.A02 = c273418w4;
        this.A03 = c273418w5;
    }

    @Override // p000X.InterfaceC36348HOz
    public void CPV() {
        FbUserSession fbUserSession = this.A01;
        C0X0 c0x0 = this.A00;
        ThreadSummary threadSummary = this.A09;
        C181278g2 c181278g2 = (C181278g2) C273418w.A0D(this.A04);
        C02P c02p = (C02P) C273418w.A0D(this.A05);
        C273418w.A0G(this.A06);
        ReportAppAttributionMenuItemPluginImplementation.A00(c0x0, fbUserSession, c02p, ECH.A0J(this.A02), this.A07, (GE3) C273418w.A0D(this.A03), this.A08, c181278g2, threadSummary, EnumC113315Th.A0P);
    }

    @Override // p000X.InterfaceC36348HOz
    public void CPW() {
        FbUserSession fbUserSession = this.A01;
        C0X0 c0x0 = this.A00;
        ThreadSummary threadSummary = this.A09;
        C181278g2 c181278g2 = (C181278g2) C273418w.A0D(this.A04);
        C02P c02p = (C02P) C273418w.A0D(this.A05);
        C273418w.A0G(this.A06);
        ReportAppAttributionMenuItemPluginImplementation.A00(c0x0, fbUserSession, c02p, ECH.A0J(this.A02), this.A07, (GE3) C273418w.A0D(this.A03), this.A08, c181278g2, threadSummary, EnumC113315Th.A09);
    }
}
