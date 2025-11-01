package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.DGWClient;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mqttbypass.IMqttBypassClientHolder;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.2if */
/* loaded from: classes2.dex */
public final class C57962if {
    public final DGWClient A00;
    public final C80943pN A01;
    public final XAnalyticsHolder A02;
    public final String A03;
    public final ScheduledExecutorService A04;
    public volatile IMqttBypassClientHolder A05;

    public C57962if() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        String strBGD;
        String strBGD2;
        boolean zAc4;
        int iA03;
        int iA032;
        int iA033;
        int iA034;
        boolean zAc42;
        boolean zAc43;
        boolean zAc44;
        long j;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Object objA01 = C272118f.A01(131141);
        C80943pN c80943pN = null;
        if (objA01 == C02P.A0D) {
            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (mobileConfigUnsafeContext.Ac4(36322048796019225L)) {
                strBGD = mobileConfigUnsafeContext.BGD(36884998749554252L);
                C24750yX.A0C(strBGD);
                strBGD2 = mobileConfigUnsafeContext.BGD(36884998749488715L);
                C24750yX.A0C(strBGD2);
                zAc4 = mobileConfigUnsafeContext.Ac4(36322048796412442L);
                iA03 = C18N.A03(mobileConfigUnsafeContext, 36603523772914568L);
                iA032 = C18N.A03(mobileConfigUnsafeContext, 36603523773176715L);
                iA033 = C18N.A03(mobileConfigUnsafeContext, 36603523773045642L);
                iA034 = C18N.A03(mobileConfigUnsafeContext, 36603523772980105L);
                zAc42 = mobileConfigUnsafeContext.Ac4(36322048796543515L);
                zAc43 = mobileConfigUnsafeContext.Ac4(36322048796609052L);
                zAc44 = mobileConfigUnsafeContext.Ac4(36322048796674589L);
                j = 36322048796740126L;
                c80943pN = new C80943pN(strBGD, strBGD2, iA03, iA032, iA033, iA034, zAc4, zAc42, zAc43, zAc44, mobileConfigUnsafeContext.Ac4(j));
            }
        } else if (objA01 == C02P.A0Q) {
            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (mobileConfigUnsafeContext.Ac4(36323182667649019L)) {
                strBGD = mobileConfigUnsafeContext.BGD(36886132621444767L);
                C24750yX.A0C(strBGD);
                strBGD2 = mobileConfigUnsafeContext.BGD(36886132621510304L);
                C24750yX.A0C(strBGD2);
                zAc4 = mobileConfigUnsafeContext.Ac4(36323182667714556L);
                iA03 = C18N.A03(mobileConfigUnsafeContext, 36604657644477708L);
                iA032 = C18N.A03(mobileConfigUnsafeContext, 36604657644543245L);
                iA033 = C18N.A03(mobileConfigUnsafeContext, 36604657644608782L);
                iA034 = C18N.A03(mobileConfigUnsafeContext, 36604657644674319L);
                zAc42 = mobileConfigUnsafeContext.Ac4(36323182667452408L);
                zAc43 = mobileConfigUnsafeContext.Ac4(36323182667386871L);
                zAc44 = mobileConfigUnsafeContext.Ac4(36323182667517945L);
                j = 36323182667583482L;
                c80943pN = new C80943pN(strBGD, strBGD2, iA03, iA032, iA033, iA034, zAc4, zAc42, zAc43, zAc44, mobileConfigUnsafeContext.Ac4(j));
            }
        } else {
            C18960nH.A0F("MqttBypassClientProviderDi", "Unsupported app for bypass");
        }
        String strA04 = ((C30841Pv) C272118f.A01(65570)).A04(C1QL.A0p);
        strA04 = strA04 == null ? "" : strA04;
        DGWClient dGWClientA00 = ((C1VO) C272118f.A01(65938)).A00();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) AbstractC272018e.A05(16417);
        XAnalyticsHolder xAnalyticsHolderBP9 = ((InterfaceC873644t) AbstractC272018e.A05(66224)).BP9();
        C24750yX.A0C(xAnalyticsHolderBP9);
        C24750yX.A0G(scheduledExecutorService, 4);
        this.A01 = c80943pN;
        this.A03 = strA04;
        this.A00 = dGWClientA00;
        this.A04 = scheduledExecutorService;
        this.A02 = xAnalyticsHolderBP9;
    }
}
