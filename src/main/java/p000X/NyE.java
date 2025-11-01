package p000X;

import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.privacy.zone.upf.nocton.AndroidPurposePolicyFlowsToEvaluator;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NyE implements OY9 {
    public final NLR A00;

    public NyE(NLR nlr) {
        this.A00 = nlr;
    }

    public static Object A00(NLL nll) {
        Optional optionalA00 = nll.A00(C03H.A00());
        return optionalA00.isPresent() ? optionalA00.get() : C46091Lpx.A02;
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 10:
                return "BOOLEAN_CHECK_SUBSTRING_OR_EQUALITY";
            case 11:
                return "BUCKETED_VALUE";
            case 12:
                return "FB_ANALYTICS";
            case 13:
                return "IAB_EVENT";
            case 14:
                return "IAB_FEATURE_PENDING_AUDIT__DO_NOT_USE";
            case 15:
                return "IAB_INTEGRITY_REPORT_SUSPICIOUS_LINK";
            case 16:
                return "IG_PROFILE_URL_CREATION";
            case 17:
                return "IG_RE_AUTH_URL_CREATION";
            case 18:
                return "IGD_OBC_LOGGING_OUT_OF_REFACTOR_SCOPE";
            case 19:
                return "MIB_LOGGING";
            case 20:
                return "MIGRATE_TO_ZONED_MUTABLE_VALUE";
            case 21:
                return "NOT_CONTAIN_SENSITIVE_DATA";
            case 22:
                return "NULL_CHECK";
            case 23:
                return "PASS_TO_EXTERNAL_LIBRARY";
            case 24:
                return "PASS_TO_INTERNAL_LIBRARY";
            case 25:
                return "SECURE_CONTEXT_LAUNCH_ACTIVITY";
            default:
                return "TEMPORARY_UNZONE_TO_MODIFY_ZONED_URL";
        }
    }

    private void A02(C46091Lpx c46091Lpx, C46091Lpx c46091Lpx2, String str) {
        String strA16;
        Integer num;
        String str2;
        boolean zA0Q = C24750yX.A0Q(0, c46091Lpx, c46091Lpx2);
        C47340MgT c47340MgT = AndroidPurposePolicyFlowsToEvaluator.Companion;
        ZonePolicy zonePolicy = c46091Lpx.A00;
        String strA00 = zonePolicy.A00();
        ZonePolicy zonePolicy2 = c46091Lpx2.A00;
        int iFlowsTo = AndroidPurposePolicyFlowsToEvaluator.flowsTo(strA00, zonePolicy2.A00(), C05A.A0E());
        if (iFlowsTo == 0 || iFlowsTo == zA0Q) {
            strA16 = AbstractC10760Rg.A16("FlowsTo ", iFlowsTo == zA0Q ? "pass" : "fail", ": ", zonePolicy.A00(), " !--> ", zonePolicy2.A00(), " for ", str);
            num = C0RG.A0N;
        } else {
            strA16 = AbstractC10760Rg.A13("FlowsTo evaluator error: ", zonePolicy.A00(), " !--> ", zonePolicy2.A00(), " for ", str);
            num = C0RG.A0C;
        }
        C5WF c5wf = c46091Lpx.A00.enforcementMode;
        C5WF c5wf2 = c46091Lpx2.A00.enforcementMode;
        C24750yX.A0G(c5wf, 0);
        C24750yX.A0G(c5wf2, zA0Q ? 1 : 0);
        for (C5WF c5wf3 : C5WF.values()) {
            if (c5wf3.priority == Math.min(c5wf.priority, c5wf2.priority)) {
                NLR nlr = this.A00;
                ZonePolicy zonePolicy3 = c46091Lpx.A00;
                C03R c03rA17 = C18N.A17("from", zonePolicy3.A00());
                ZonePolicy zonePolicy4 = c46091Lpx2.A00;
                C03R c03rA172 = C18N.A17("to", zonePolicy4.A00());
                C03R c03rA173 = C18N.A17("fromAsid", c46091Lpx.A01);
                C03R c03rA174 = C18N.A17("toAsid", c46091Lpx2.A01);
                C03R c03rA175 = C18N.A17("enforcementMode", c5wf3.toString());
                C03R c03rA176 = C18N.A17("fromPolicyVersion", zonePolicy3.A01());
                C03R c03rA177 = C18N.A17("toPolicyVersion", zonePolicy4.A01());
                if (iFlowsTo == 0) {
                    str2 = "False";
                } else if (iFlowsTo != zA0Q) {
                    switch (iFlowsTo) {
                        case -100:
                            str2 = "UnknownPolicy";
                            break;
                        case -99:
                            str2 = "EvaluatorError";
                            break;
                        case -98:
                            str2 = "MissingConsent";
                            break;
                        default:
                            throw AbstractC10760Rg.A03("Invalid value: ", iFlowsTo);
                    }
                } else {
                    str2 = "True";
                }
                C03R c03rA178 = C18N.A17("flowsToResult", str2);
                boolean z = true;
                if (iFlowsTo != zA0Q && c5wf3 != C5WF.A03) {
                    z = false;
                }
                Map mapA0D = C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, C18N.A17("finalResult", String.valueOf(z)));
                C24750yX.A0G(num, 0);
                C24750yX.A0G(strA16, zA0Q ? 1 : 0);
                OYT oytA02 = nlr.A02(num);
                if (oytA02.isSampled()) {
                    Iterator itA12 = AnonymousClass001.A12(mapA0D);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        oytA02.A8W(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                    }
                    oytA02.A5t(new C46674MLa(strA16));
                    oytA02.report();
                }
                if (iFlowsTo == zA0Q || c5wf3 == C5WF.A03) {
                    return;
                }
                C18960nH.A0F("ZoneImpl", strA16);
                throw new C79413mX(strA16);
            }
        }
        throw new NoSuchElementException(AbstractC22351AkC.A00(1));
    }

    @Override // p000X.OY9
    public AbstractC46712MMs Ct7(InterfaceC162707jE interfaceC162707jE, ZonePolicy zonePolicy, String str) {
        C46091Lpx c46091Lpx = new C46091Lpx();
        c46091Lpx.A00 = zonePolicy;
        c46091Lpx.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            NLL nll = NLL.A02;
            A02((C46091Lpx) A00(nll), c46091Lpx, "Run");
            HK8 hk8 = new HK8(interfaceC162707jE, zonePolicy, str, 24);
            ThreadLocal threadLocal = nll.A00;
            Optional optional = (Optional) threadLocal.get();
            threadLocal.set(new Present(c46091Lpx));
            C24750yX.A0F(optional);
            O62 o62 = new O62(nll, optional);
            try {
                Object objInvoke = hk8.invoke(c46091Lpx);
                o62.close();
                return (AbstractC46712MMs) objInvoke;
            } finally {
            }
        } catch (C79413mX e) {
            C46390LzI c46390LzI = new C46390LzI();
            c46390LzI.A00 = e;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46390LzI;
        }
    }

    @Override // p000X.OY9
    public AbstractC46712MMs DHJ(ZonedValue zonedValue) {
        ZonePolicy zonePolicy = zonedValue.A00;
        String str = zonedValue.A02;
        C46091Lpx c46091Lpx = new C46091Lpx();
        c46091Lpx.A00 = zonePolicy;
        c46091Lpx.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C46091Lpx c46091Lpx2 = (C46091Lpx) A00(NLL.A02);
        try {
            A02(c46091Lpx, c46091Lpx2, "Unwrap");
            String strA0Z = AbstractC10760Rg.A0Z("Unwrap ", "ZonedValue");
            NLR nlr = this.A00;
            Integer num = C0RG.A01;
            Map mapA0D = C05A.A0D(C18N.A17("from", c46091Lpx.A00.A00()), C18N.A17("to", c46091Lpx2.A00.A00()));
            C24750yX.A0G(num, 0);
            C24750yX.A0G(strA0Z, 1);
            OYT oytA02 = nlr.A02(num);
            if (oytA02.isSampled()) {
                Iterator itA12 = AnonymousClass001.A12(mapA0D);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    oytA02.A8W(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
                oytA02.A6j(strA0Z);
                oytA02.report();
            }
            return new C6E0(zonedValue.A01);
        } catch (C79413mX e) {
            C46390LzI c46390LzI = new C46390LzI();
            c46390LzI.A00 = e;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46390LzI;
        }
    }

    @Override // p000X.OY9
    public Object DHK(ZonedValue zonedValue, Integer num) {
        C24750yX.A0G(num, 1);
        OYT oytA02 = this.A00.A02(C0RG.A00);
        ZonePolicy zonePolicy = zonedValue.A00;
        zonePolicy.A00();
        if (oytA02.isSampled()) {
            ZonePolicy zonePolicy2 = ((C46091Lpx) A00(NLL.A02)).A00;
            String strA0k = AbstractC10760Rg.A0k("ZonedValue", " is unzoned for ", A01(num));
            C24750yX.A0G(strA0k, 1);
            oytA02.A5t(new C46674MLa(strA0k));
            oytA02.A8W("reason", A01(num));
            oytA02.A8W("from", zonePolicy.A00());
            oytA02.A8W("to", zonePolicy2.A00());
            oytA02.A8W("fromAsid", zonedValue.A02);
            oytA02.A8W("fromPolicyVersion", zonePolicy.A01());
            oytA02.A8W("toPolicyVersion", zonePolicy2.A01());
            oytA02.report();
        }
        return zonedValue.A01;
    }

    @Override // p000X.OY9
    public boolean isEnabled() {
        return true;
    }
}
