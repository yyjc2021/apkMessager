package p000X;

import android.content.Intent;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.iabadscontext.IABAdsBwIntegrationExtension;
import com.facebook.iabadscontext.IABAdsContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NG3 {
    public static int A06;
    public static NG3 A07;
    public static String A08;
    public C48007Mry A00;
    public OZ6 A01;
    public C46119Lqo A02;
    public String A03;
    public String A04;
    public String A05;

    public static final NG3 A00(Intent intent) {
        C24750yX.A0G(intent, 0);
        NG3 ng3A01 = A07;
        if (ng3A01 == null) {
            ng3A01 = A01(intent);
        }
        if (A06 != intent.hashCode() && A07 != null) {
            ng3A01 = A01(intent);
        }
        if (!C24750yX.areEqual(A07, ng3A01)) {
            A07 = ng3A01;
        }
        return ng3A01;
    }

    public static final NG3 A01(Intent intent) {
        String stringExtra;
        String stringExtra2;
        Object lu0;
        C48710NLy c48710NLy = NBY.A01;
        C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0V("Initializing new instance! hashCode ", intent.hashCode()));
        A06 = intent.hashCode();
        NG3 ng3 = new NG3();
        ng3.A01 = new C49093NgP();
        ng3.A00 = new C48007Mry();
        Integer num = C0RG.A00;
        ng3.A02 = new C46119Lqo(num, num, (Long) null, (String) null, (String) null, (String) null, (String) null);
        IabCommonTrait iabCommonTrait = (IabCommonTrait) intent.getParcelableExtra("EXTRA_IAB_CONTEXT");
        if (iabCommonTrait != null && (iabCommonTrait instanceof IABAdsContext)) {
            IABAdsContext iABAdsContext = (IABAdsContext) iabCommonTrait;
            IABAdsBwIntegrationExtension iABAdsBwIntegrationExtension = iABAdsContext.A01;
            if (iABAdsBwIntegrationExtension == null) {
                c48710NLy.A04("BwIContext", "Null BwI Extension!", new Object[0]);
            } else {
                Integer num2 = iABAdsBwIntegrationExtension.A01;
                if (num2 != num && num2 != C0RG.A0C) {
                    ng3.A02 = new C46119Lqo(iABAdsBwIntegrationExtension);
                    C48007Mry c48007Mry = ng3.A00;
                    long jIntValue = iABAdsBwIntegrationExtension.A00 != null ? r0.intValue() : 0L;
                    c48007Mry.A02 = iABAdsBwIntegrationExtension.A04;
                    c48007Mry.A00 = jIntValue;
                    c48007Mry.A01 = C0RG.A0N;
                    C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0W("Extracted token from ad with ttl ", jIntValue));
                    Object obj = ng3.A02.A02;
                    if (obj == C0RG.A03) {
                        lu0 = new LU2(intent);
                    } else {
                        Integer num3 = C0RG.A01;
                        if (num2 == num3 && obj == num3) {
                            C49094NgQ c49094NgQ = new C49094NgQ();
                            if (intent.getStringExtra("BWI_1P_COOKIE_DOMAIN") == null || (stringExtra = intent.getStringExtra("BWI_1P_COOKIE_DOMAIN")) == null || stringExtra.length() == 0) {
                                stringExtra = ".shop-external.amazon";
                            }
                            c49094NgQ.A03 = stringExtra;
                            if (intent.getStringExtra("BWI_ACCESS_TOKEN_COOKIE_NAME") == null || (stringExtra2 = intent.getStringExtra("BWI_ACCESS_TOKEN_COOKIE_NAME")) == null || stringExtra2.length() == 0) {
                                stringExtra2 = "SPC_ST";
                            }
                            c49094NgQ.A01 = stringExtra2;
                            c49094NgQ.A02 = AbstractC44814L6t.A0i(intent, "BWP_API_KEY_COOKIE_NAME");
                            c49094NgQ.A00 = intent.getLongExtra("BWP_API_KEY_TTL", 0L);
                            c49094NgQ.A05 = intent.getBooleanExtra("BWP_IS_MIGRATION_TO_BWI_ENABLED", false);
                            c49094NgQ.A04 = AbstractC44814L6t.A0i(intent, "BWP_1P_SUBTITLE_URL");
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lu0 = c49094NgQ;
                        } else if (obj == C0RG.A1G) {
                            lu0 = new C45157LTz(intent);
                        } else if (obj == C0RG.A02) {
                            lu0 = new LU1(intent);
                        } else if (obj == C0RG.A04) {
                            lu0 = new LU3(intent);
                        } else if (obj == C0RG.A05) {
                            lu0 = new LU4(intent);
                        } else {
                            if (obj == C0RG.A1O) {
                                lu0 = new LU0(intent);
                            }
                            ng3.A04 = iABAdsBwIntegrationExtension.A07;
                            ng3.A03 = iABAdsContext.A0K;
                            ng3.A05 = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                            C48710NLy.A01(c48710NLy, AnonymousClass001.A0Z(iABAdsBwIntegrationExtension, "Recharged with ", AnonymousClass001.A0k()));
                        }
                    }
                    ng3.A01 = (OZ6) lu0;
                    ng3.A04 = iABAdsBwIntegrationExtension.A07;
                    ng3.A03 = iABAdsContext.A0K;
                    ng3.A05 = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                    C48710NLy.A01(c48710NLy, AnonymousClass001.A0Z(iABAdsBwIntegrationExtension, "Recharged with ", AnonymousClass001.A0k()));
                }
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ng3;
    }

    public final boolean A02() {
        return this.A02.A00 == C0RG.A0N || A03();
    }

    public final boolean A03() {
        return this.A01.BVj() && this.A02.A00 == C0RG.A01;
    }
}
