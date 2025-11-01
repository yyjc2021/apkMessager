package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.surveyplatform.remix.integration.SurveyEventLoggingParam;
import com.facebook.surveyplatform.remix.integration.SurveyResponsePostingParam;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class K4S implements CallerContextable {
    public static final String __redex_internal_original_name = "RemixSurveyFlowAnalytics";
    public Context A00;
    public C35261ff A01;
    public FbUserSession A02;
    public C58462jc A03;
    public C0M4 A04;
    public J5I A05;
    public boolean A06;

    public static void A00(C58462jc c58462jc, C32650FTk c32650FTk, EnumC39871IwG enumC39871IwG, K4S k4s, Integer num, Integer num2, Map map) throws J06 {
        String str;
        String str2;
        String str3;
        String str4;
        if (map == null) {
            map = AnonymousClass001.A0w();
        }
        if (c32650FTk != null) {
            map.putAll(ImmutableMap.copyOf(c32650FTk.A00));
        }
        try {
            String strA0m = c58462jc.A15().A0m();
            String strA0t = c58462jc.A0t(-686779482);
            switch (num2.intValue()) {
                case 0:
                    str = "impression";
                    break;
                case 1:
                    str = "start";
                    break;
                case 2:
                    str = "dismiss";
                    break;
                default:
                    str = "complete";
                    break;
            }
            switch (num.intValue()) {
                case 0:
                    str2 = "invitation_impression";
                    break;
                case 1:
                    str2 = "invitation_opened";
                    break;
                case 2:
                    str2 = "impression";
                    break;
                case 3:
                    str2 = "start";
                    break;
                case 4:
                    str2 = "completion";
                    break;
                default:
                    str2 = "skip";
                    break;
            }
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map);
            J5I j5i = k4s.A05;
            SurveyEventLoggingParam surveyEventLoggingParam = new SurveyEventLoggingParam();
            surveyEventLoggingParam.A05 = strA0m;
            surveyEventLoggingParam.A04 = strA0t;
            switch (j5i.A00.intValue()) {
                case 1:
                    str3 = "narf";
                    break;
                case 2:
                    str3 = "rf";
                    break;
                case 3:
                    str3 = "external";
                    break;
                case 4:
                    str3 = "custom";
                    break;
                default:
                    str3 = "remix";
                    break;
            }
            surveyEventLoggingParam.A03 = str3;
            surveyEventLoggingParam.A02 = enumC39871IwG.mUXPhase;
            surveyEventLoggingParam.A01 = str;
            surveyEventLoggingParam.A06 = str2;
            int iOrdinal = enumC39871IwG.ordinal();
            switch ((iOrdinal != 0 ? iOrdinal != 1 ? j5i.A03 : j5i.A01 : j5i.A02).intValue()) {
                case 1:
                    str4 = "modal_window";
                    break;
                case 2:
                    str4 = "embedded";
                    break;
                default:
                    str4 = null;
                    break;
            }
            surveyEventLoggingParam.A07 = str4;
            surveyEventLoggingParam.A00 = immutableMapCopyOf;
            if (AbstractC29281Ij.A0A(str4)) {
                throw new J06("The UXMode should not be null, please reconfigure SurveySessionDefinition");
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("surveyEventLoggingParam", surveyEventLoggingParam);
            C1E6.A0C(k4s.A04, new KJX(k4s, 30), C1ER.A00(C1EO.A00(bundleA0G, k4s.A02, CallerContext.A06(K4S.class), (BlueServiceOperationFactory) AbstractC272018e.A05(65947), C18M.A00(537), -1496091866), true));
        } catch (J06 e) {
            if (k4s.A06) {
                throw AnonymousClass001.A0L(e.getMessage());
            }
            C18960nH.A0M("Survey Remix: ", "%s: SurveySessionDefinition is misconfigured for %s, phase: %s.", e, AnonymousClass001.A0X(k4s), c58462jc.A15().A0m(), enumC39871IwG.mUXPhase);
        }
    }

    public void A01(C58462jc c58462jc, C32650FTk c32650FTk, ArrayList arrayList) {
        String strA0t = c58462jc.A0t(-686779482);
        if (AbstractC29281Ij.A0A(strA0t)) {
            this.A01.A00("remix_net_simon_post_answers_no_session_blob");
            return;
        }
        String strA0m = c58462jc.A15().A0m();
        C28051Cd c28051Cd = C41615JkV.A05;
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6 = new C2L6(c38941mF);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C4GG c4ggA0p = AbstractC36437HSs.A0p(((KH3) it.next()).A01);
            while (c4ggA0p.hasNext()) {
                AbstractC40188J4c abstractC40188J4c = (AbstractC40188J4c) c4ggA0p.next();
                if (abstractC40188J4c instanceof AbstractC39072Ifi) {
                    C77173i9 c77173i9 = new C77173i9(c38941mF);
                    String strA0t2 = abstractC40188J4c.A00.A0t(964289556);
                    C4GG it2 = ((AbstractC39072Ifi) abstractC40188J4c).A01().iterator();
                    while (it2.hasNext()) {
                        c77173i9.A0i(AnonymousClass001.A0h(it2));
                    }
                    c2l6.A0i(c77173i9, strA0t2);
                }
            }
        }
        String string = c2l6.toString();
        C77173i9 c77173i92 = new C77173i9(c38941mF);
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            KH3 kh3 = (KH3) it3.next();
            C77173i9 c77173i93 = new C77173i9(c38941mF);
            C4GG c4ggA0p2 = AbstractC36437HSs.A0p(kh3.A01);
            while (c4ggA0p2.hasNext()) {
                c77173i93.A0i(((AbstractC40188J4c) c4ggA0p2.next()).A00.A0t(964289556));
            }
            c77173i92.A0h(c77173i93);
        }
        String string2 = c77173i92.toString();
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(c32650FTk.A00);
        SurveyResponsePostingParam surveyResponsePostingParam = new SurveyResponsePostingParam();
        surveyResponsePostingParam.A04 = strA0m;
        surveyResponsePostingParam.A03 = strA0t;
        surveyResponsePostingParam.A05 = true;
        surveyResponsePostingParam.A01 = string;
        surveyResponsePostingParam.A02 = string2;
        surveyResponsePostingParam.A00 = immutableMapCopyOf;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("surveyResponsePostingParam", surveyResponsePostingParam);
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, this.A02, CallerContext.A06(K4S.class), blueServiceOperationFactory, C18M.A00(538), 1384635772), true);
        C1E6.A0C(this.A04, new KJX(this, 29), c1ezA00);
    }
}
