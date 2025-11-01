package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;

/* loaded from: classes9.dex */
public final class LEQ implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f2696$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public LEQ(int i, Object obj, Object obj2, Object obj3) {
        this.f2696$t = i;
        this.A01 = obj3;
        this.A00 = obj2;
        this.A02 = obj;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        switch (this.f2696$t) {
            case 0:
                ((QuickPerformanceLogger) this.A02).markerPoint(637739903, AnonymousClass001.A01(this.A01), "mek_register_graphql_request_error");
                ((C48346Mzj) this.A00).A00(th.getMessage(), -2);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                Number number = (Number) this.A01;
                if (number != null) {
                    LEM lem = (LEM) this.A02;
                    int iIntValue = number.intValue();
                    C0M4 c0m4 = lem.A02.A00;
                    C18N.A0W(c0m4).markerPoint(iIntValue, "bloks_network_request_end");
                    C18N.A0W(c0m4).markerAnnotate(iIntValue, "bloks_network_request_result", "failure");
                }
                ((AbstractC62992t9) this.A00).setException(th);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                C99444kj c99444kj = (C99444kj) this.A02;
                C99434ki c99434ki = c99444kj.A02;
                String str = c99444kj.A04;
                EnumC99524kr enumC99524kr = EnumC99524kr.A03;
                ContactEntryModel contactEntryModel = (ContactEntryModel) this.A00;
                String str2 = contactEntryModel.A04;
                List listA0m = AbstractC12100Xa.A0m(AbstractC100254m8.A06(contactEntryModel.A00).keySet());
                NMS.A00(enumC99524kr, (EnumC46598MHg) this.A01, c99434ki, null, null, null, C0RG.A0C, str, str2, th.getMessage(), listA0m);
                break;
            default:
                C18960nH.A0E("PushabilityChecker", "check pushability failed");
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A01;
                if (quickPerformanceLogger != null) {
                    C0CN c0cn = (C0CN) this.A00;
                    quickPerformanceLogger.markerAnnotate(c0cn.element, "error_message", th.getMessage());
                    quickPerformanceLogger.markerEnd(c0cn.element, (short) 3);
                    break;
                }
                break;
        }
    }
}
