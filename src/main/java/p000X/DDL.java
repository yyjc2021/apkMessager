package p000X;

import android.content.DialogInterface;
import android.widget.Button;
import com.facebook.messaging.business.common.calltoaction.model.CTACustomerFeedback;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackIndicatorData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPageData;
import com.facebook.messaging.business.customerfeedback.view.CustomerFeedbackActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class DDL implements DialogInterface.OnShowListener {

    /* renamed from: $t */
    public final int f1163$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public DDL(int i, Object obj, Object obj2, boolean z) {
        this.f1163$t = i;
        this.A00 = obj;
        this.A02 = z;
        this.A01 = obj2;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        String strName;
        String strName2;
        String str;
        switch (this.f1163$t) {
            case 0:
                if (this.A02) {
                    CustomerFeedbackActivity customerFeedbackActivity = (CustomerFeedbackActivity) this.A01;
                    C273418w.A0G(customerFeedbackActivity.A02);
                    customerFeedbackActivity.A2g();
                    CTACustomerFeedback cTACustomerFeedback = (CTACustomerFeedback) this.A00;
                    String str2 = cTACustomerFeedback.A06;
                    String str3 = cTACustomerFeedback.A05;
                    CustomerFeedbackPageData customerFeedbackPageData = cTACustomerFeedback.A03;
                    if (str2 != null && str3 != null && customerFeedbackPageData != null) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "customer_feedback_open");
                        if (c62112rgA0A.isSampled()) {
                            AbstractC22363AkO.A1C(new C23246Aze(), c62112rgA0A, str2);
                            AbstractC09640Lv c23245Azd = new C23245Azd();
                            c23245Azd.A07("form_id", str3);
                            String str4 = customerFeedbackPageData.A03;
                            String str5 = "";
                            if (str4 == null) {
                                str4 = "";
                            }
                            EnumC25964CLk enumC25964CLk = customerFeedbackPageData.A02;
                            if (enumC25964CLk == null) {
                                strName = "";
                                strName2 = "";
                            } else {
                                strName = enumC25964CLk.scoreType.name();
                                strName2 = enumC25964CLk.name();
                            }
                            CustomerFeedbackIndicatorData customerFeedbackIndicatorData = customerFeedbackPageData.A01;
                            if (customerFeedbackIndicatorData != null && (str = customerFeedbackIndicatorData.A02) != null) {
                                str5 = str;
                            }
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            B2F b2f = new B2F();
                            b2f.A07(AbstractC56223RyW.A00(42), str4);
                            b2f.A07(C18M.A00(567), strName);
                            b2f.A07("score_option", strName2);
                            b2f.A07("indicator_type", str5);
                            arrayListA0t.add(b2f);
                            c23245Azd.A08("question", arrayListA0t);
                            c62112rgA0A.A7h(c23245Azd, "feedback");
                            c62112rgA0A.Beo();
                        }
                    }
                    customerFeedbackActivity.A01 = false;
                    break;
                }
                break;
            case 1:
                Button button = ((DialogInterfaceC37358Hog) this.A00).A00.A0K;
                if (button != null && this.A02) {
                    button.setTextColor(((MigColorScheme) this.A01).Amk());
                    break;
                }
                break;
        }
    }
}
