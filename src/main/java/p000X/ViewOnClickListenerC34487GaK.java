package p000X;

import android.view.View;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.GaK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34487GaK implements View.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C186298pl A01;
    public final /* synthetic */ C166577qU A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public ViewOnClickListenerC34487GaK(C186298pl c186298pl, C166577qU c166577qU, String str, String str2, String str3, int i) {
        this.A02 = c166577qU;
        this.A04 = str;
        this.A01 = c186298pl;
        this.A03 = str2;
        this.A05 = str3;
        this.A00 = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-771986169);
        C166577qU c166577qU = this.A02;
        String str = this.A04;
        C186298pl c186298pl = this.A01;
        String str2 = this.A03;
        String str3 = this.A05;
        int i = this.A00;
        C7rN c7rN = c166577qU.A0B;
        C02M.A05("SafetyInterventionsPersistence.markSafetyInterventionAsDismissedForThread", -610545057);
        try {
            C140216hF c140216hF = (C140216hF) C273418w.A0D(c7rN.A00);
            Long lValueOf = Long.valueOf(c186298pl.A00);
            Long l = (Long) c186298pl.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c140216hF.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new GxG(lValueOf, l, c140216hF, mailboxFutureImplA04, str, 8), false);
            mailboxFutureImplA04.addResultCallback(new GxB(c186298pl, c7rN, str2, str3, i, 3));
            C02M.A00(-365708018);
            ((C7s6) C273418w.A0D(c166577qU.A07)).A02(C9ZS.DISMISSAL, c186298pl, str2, str3, str, C24750yX.A03(FMV.DISMISS), i);
            C273418w.A0G(c166577qU.A08);
            C210229zX.A00(c166577qU.A02, c186298pl, C0RG.A01, str);
            C0DX.A0B(-1432985755, iA05);
        } catch (Throwable th) {
            C02M.A00(-768510002);
            throw th;
        }
    }
}
