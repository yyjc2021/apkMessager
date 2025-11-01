package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Lzf */
/* loaded from: classes9.dex */
public final class C46410Lzf extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b2  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        EnumC124815uB enumC124815uB;
        Integer numA0e;
        String str;
        boolean zA0Q = C24750yX.A0Q(0, quickPromotionDefinition, contextualFilter);
        String strA0c = AnonymousClass001.A0c("counter", contextualFilter.extraData);
        Map mapA0x = null;
        if (strA0c == null) {
            str = "no_counter_in_extra_data";
        } else {
            String strA0c2 = AnonymousClass001.A0c("operator", contextualFilter.extraData);
            if (strA0c2 != null) {
                InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
                C124825uC c124825uC = (C124825uC) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 98887);
                switch (strA0c.hashCode()) {
                    case -1862727917:
                        if (strA0c.equals("primary_action")) {
                            enumC124815uB = EnumC124815uB.A05;
                            numA0e = AbstractC18180ln.A0e(contextualFilter._value);
                            if (numA0e != null) {
                                mapA0x = C18O.A0x("value", contextualFilter._value);
                                str = "invalid_filter_value";
                                break;
                            } else {
                                int iA01 = c124825uC.A01(enumC124815uB, quickPromotionDefinition._promotionId);
                                int iHashCode = strA0c2.hashCode();
                                if (iHashCode == 1921) {
                                    if (strA0c2.equals("<=")) {
                                        if (iA01 <= numA0e.intValue()) {
                                        }
                                    }
                                    mapA0x = C18O.A0x("operator", strA0c2);
                                    str = "invalid_operator";
                                } else if (iHashCode != 1983) {
                                    switch (iHashCode) {
                                        case 60:
                                            if (strA0c2.equals("<")) {
                                                if (iA01 < numA0e.intValue()) {
                                                }
                                            }
                                            mapA0x = C18O.A0x("operator", strA0c2);
                                            str = "invalid_operator";
                                            break;
                                        case 61:
                                            if (strA0c2.equals(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR)) {
                                                if (iA01 == numA0e.intValue()) {
                                                }
                                            }
                                            mapA0x = C18O.A0x("operator", strA0c2);
                                            str = "invalid_operator";
                                            break;
                                        case 62:
                                            if (strA0c2.equals(">")) {
                                                if (iA01 > numA0e.intValue()) {
                                                }
                                            }
                                            mapA0x = C18O.A0x("operator", strA0c2);
                                            str = "invalid_operator";
                                            break;
                                        default:
                                            mapA0x = C18O.A0x("operator", strA0c2);
                                            str = "invalid_operator";
                                            break;
                                    }
                                } else {
                                    if (strA0c2.equals(">=")) {
                                        if (iA01 >= numA0e.intValue()) {
                                        }
                                    }
                                    mapA0x = C18O.A0x("operator", strA0c2);
                                    str = "invalid_operator";
                                }
                            }
                        }
                        mapA0x = C18O.A0x("counter", strA0c);
                        str = "invalid_counter";
                        break;
                    case -1406027381:
                        if (strA0c.equals("dismiss_action")) {
                            enumC124815uB = EnumC124815uB.A03;
                            numA0e = AbstractC18180ln.A0e(contextualFilter._value);
                            if (numA0e != null) {
                            }
                        }
                        mapA0x = C18O.A0x("counter", strA0c);
                        str = "invalid_counter";
                        break;
                    case -5095583:
                        if (strA0c.equals("secondary_action")) {
                            enumC124815uB = EnumC124815uB.A06;
                            numA0e = AbstractC18180ln.A0e(contextualFilter._value);
                            if (numA0e != null) {
                            }
                        }
                        mapA0x = C18O.A0x("counter", strA0c);
                        str = "invalid_counter";
                        break;
                    case 120623625:
                        if (strA0c.equals("impression")) {
                            enumC124815uB = EnumC124815uB.A04;
                            numA0e = AbstractC18180ln.A0e(contextualFilter._value);
                            if (numA0e != null) {
                            }
                        }
                        mapA0x = C18O.A0x("counter", strA0c);
                        str = "invalid_counter";
                        break;
                    default:
                        mapA0x = C18O.A0x("counter", strA0c);
                        str = "invalid_counter";
                        break;
                }
                return zA0Q;
            }
            str = "no_operator_in_extra_data";
        }
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(this.A01)).ACl(str, 533407287);
        if (mapA0x != null) {
            Iterator itA12 = AnonymousClass001.A12(mapA0x);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                interfaceC09250JqACl.A8c(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
        }
        interfaceC09250JqACl.report();
        return false;
    }
}
