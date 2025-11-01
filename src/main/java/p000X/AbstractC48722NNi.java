package p000X;

import android.os.Bundle;
import android.util.SparseArray;
import android.view.autofill.AutofillValue;
import com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy;
import com.facebook.browser.lite.extensions.autofill.base.jsbridge.AutofillSharedJSBridgeProxy;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesSourceModel;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.NNi */
/* loaded from: classes9.dex */
public abstract class AbstractC48722NNi {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.0Fu] */
    public static final String A00(C48213Mw2 c48213Mw2) {
        ?? A10;
        C24750yX.A0G(c48213Mw2, 0);
        List list = (List) c48213Mw2.A0K.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ContactValuesSourceModel contactValuesSourceModel = ((ContactEntryModel) it.next()).A01;
            if (contactValuesSourceModel == null) {
                A10 = C05A.A0E();
            } else {
                C03R c03rA17 = C18N.A17("email", A01(contactValuesSourceModel.A09));
                C03R c03rA172 = C18N.A17("given-name", A01(contactValuesSourceModel.A0B));
                C03R c03rA173 = C18N.A17("family-name", A01(contactValuesSourceModel.A0A));
                C03R c03rA174 = C18N.A17("name", A01(contactValuesSourceModel.A0C));
                C03R c03rA175 = C18N.A17("address-line1", A01(contactValuesSourceModel.A04));
                C03R c03rA176 = C18N.A17("address-line2", A01(contactValuesSourceModel.A05));
                C03R c03rA177 = C18N.A17("address-line3", A01(contactValuesSourceModel.A06));
                C03R c03rA178 = C18N.A17("address-level1", A01(contactValuesSourceModel.A00));
                C03R c03rA179 = C18N.A17("address-level2", A01(contactValuesSourceModel.A01));
                C03R c03rA1710 = C18N.A17("address-level3", A01(contactValuesSourceModel.A02));
                C03R c03rA1711 = C18N.A17("address-level4", A01(contactValuesSourceModel.A03));
                C03R c03rA1712 = C18N.A17("postal-code", A01(contactValuesSourceModel.A0D));
                C03R c03rA1713 = C18N.A17("street-address", A01(contactValuesSourceModel.A0E));
                C03R c03rA1714 = C18N.A17("tel", A01(contactValuesSourceModel.A0F));
                C03R c03rA1715 = C18N.A17("tel-area-code", A01(contactValuesSourceModel.A0G));
                C03R c03rA1716 = C18N.A17("tel-country-code", A01(contactValuesSourceModel.A0H));
                C03R c03rA1717 = C18N.A17("tel-local", A01(contactValuesSourceModel.A0I));
                C03R c03rA1718 = C18N.A17("tel-local-prefix", A01(contactValuesSourceModel.A0J));
                C03R c03rA1719 = C18N.A17("tel-local-suffix", A01(contactValuesSourceModel.A0K));
                C03R c03rA1720 = C18N.A17("tel-national", A01(contactValuesSourceModel.A0L));
                C03R c03rA1721 = C18N.A17("country", A01(contactValuesSourceModel.A07));
                Integer num = contactValuesSourceModel.A08;
                Map mapA0D = C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, c03rA179, c03rA1710, c03rA1711, c03rA1712, c03rA1713, c03rA1714, c03rA1715, c03rA1716, c03rA1717, c03rA1718, c03rA1719, c03rA1720, c03rA1721, C18N.A17("country-name", num != null ? AbstractC110395Fj.A01(num) : null));
                A10 = C18N.A10();
                Iterator itA12 = AnonymousClass001.A12(mapA0D);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (entryA13.getValue() != null) {
                        AbstractC93754aD.A1P(A10, entryA13);
                    }
                }
            }
            AbstractC11850Vz.A05(A10.entrySet(), arrayListA0t);
        }
        return AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "[", "]", arrayListA0t, OPU.A00, -1);
    }

    public static String A01(Integer num) {
        if (num != null) {
            return AbstractC110395Fj.A01(num);
        }
        return null;
    }

    public static final void A02(ContactEntryModel contactEntryModel, NG9 ng9) {
        C48213Mw2 c48213Mw2 = ng9.A07;
        int iA01 = AnonymousClass001.A01(c48213Mw2.A08.A00.A00);
        if (iA01 != 0) {
            if (iA01 != 1) {
                throw C18N.A16();
            }
            String str = c48213Mw2.A04.A04;
            C99424kh c99424kh = ng9.A0D;
            SparseArray<AutofillValue> sparseArrayA00 = NNt.A00(ng9.A08, c99424kh, (!AbstractC44811L6q.A1V(c99424kh) || str == null) ? C100314mH.A04(contactEntryModel) : C100314mH.A00.A09(contactEntryModel, str));
            LVK lvk = ng9.A0M;
            if (lvk == null) {
                BTP btp = c48213Mw2.A08.A00;
                Integer num = C0RG.A0N;
                N4W.A01(ng9, btp, num, num);
                return;
            } else {
                M1G m1g = ((LVJ) lvk).A02;
                if (m1g == null) {
                    AbstractC44810L6p.A14();
                    throw C0RU.createAndThrow();
                }
                m1g.autofill(sparseArrayA00);
                N4W.A00(ng9, c48213Mw2.A08.A00);
                return;
            }
        }
        if (ng9.A03() == null) {
            NHD.A02(ng9.A0N, "jsBridgeProxy is null");
        }
        C48213Mw2 c48213Mw22 = ng9.A07;
        String str2 = c48213Mw22.A04.A03;
        C99424kh c99424kh2 = ng9.A0D;
        JSONObject jSONObject = new JSONObject((!AbstractC44811L6q.A1V(c99424kh2) || str2 == null) ? C100314mH.A04(contactEntryModel) : C100314mH.A00.A09(contactEntryModel, str2));
        boolean zA04 = AbstractC48726NNo.A04(ng9);
        C46094Lq3 c46094Lq3 = c48213Mw22.A00;
        if (!c46094Lq3.A03 || (!AbstractC44813L6s.A1D(c99424kh2) && !zA04)) {
            c46094Lq3.A03 = true;
            A04(ng9, jSONObject);
            return;
        }
        C46103LqF c46103LqF = ng9.A07.A04;
        Map map = c46103LqF.A08;
        if (map == null || map.get("selectedFieldValue") == null) {
            return;
        }
        String str3 = c46103LqF.A03;
        Object obj = jSONObject.get(str3);
        Map map2 = c46103LqF.A08;
        JSONObject jSONObject2 = new JSONObject(C18O.A0x(str3, C18O.A0x(map2 != null ? map2.get("selectedUid") : null, obj)));
        jSONObject2.put("is_tag_to_ids_and_value_map", true);
        A04(ng9, jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0112 A[PHI: r1
      0x0112: PHI (r1v10 X.4kh) = (r1v2 X.4kh), (r1v11 X.4kh) binds: [B:44:0x003e, B:40:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(ContactEntryModel contactEntryModel, NG9 ng9, BTK btk, int i, boolean z) {
        boolean z2;
        C99424kh c99424kh;
        boolean zA0Q = C24750yX.A0Q(0, ng9, contactEntryModel);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C46097Lq7 c46097Lq7 = c48213Mw2.A08;
        BTP btp = c46097Lq7.A00;
        C24750yX.A0G(btp, zA0Q ? 1 : 0);
        if (C24750yX.areEqual(NQJ.A0A(c48213Mw2, btp), C18N.A13("email"))) {
            c99424kh = ng9.A0D;
            if (!AbstractC48415N4c.A01(c99424kh)) {
                if (NQJ.A0G(c48213Mw2, (Integer) c46097Lq7.A00.A00)) {
                    c99424kh = ng9.A0D;
                    if (AbstractC44810L6p.A1T(c99424kh, AbstractC99644l3.A0O)) {
                        z2 = false;
                    }
                }
                z2 = true;
                N4d.A01(c48213Mw2, btk, C0RG.A0C);
                C0NX c0nx = ng9.A0N;
                c99424kh = ng9.A0D;
                NHD.A00(c48213Mw2, c99424kh, btk, null, c0nx, "onContactUsageAccepted");
                MHW mhw = MHW.A03;
                C48213Mw2 c48213Mw22 = ng9.A07;
                LinkedHashMap linkedHashMapA0m = AbstractC44813L6s.A0m("wallet_supplemented_data_value_sources", A00(c48213Mw22), AbstractC44813L6s.A0m("multiple_entries_selected_index", String.valueOf(i), N4V.A01(c48213Mw22)));
                boolean zA01 = NMV.A01(ng9);
                NHE.A00(new C46101LqC(null, null, null, null, null, null, null, null, AbstractC48725NNn.A00(c48213Mw22), EnumC99524kr.A03.value, linkedHashMapA0m, zA01), mhw, ng9, btk, "ACCEPTED_AUTOFILL");
                AbstractC48723NNk.A01(ng9, btk, false, null, null);
            }
        }
        NMQ.A00(ng9);
        if (z2) {
            AbstractC47052MbW.A00(c48213Mw2, contactEntryModel, c99424kh, zA0Q);
        }
        if (!AbstractC48725NNn.A04(contactEntryModel, ng9)) {
            List list = (List) ng9.A07.A0K.A02;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (AbstractC100254m8.A0A(((ContactEntryModel) it.next()).A00, contactEntryModel.A00)) {
                        N4S.A00(new C49110Ngg(contactEntryModel, ng9), contactEntryModel, EnumC46598MHg.A09, ng9);
                        break;
                    }
                }
            }
        }
        BTP btp2 = c46097Lq7.A00;
        C24750yX.A0G(btp2, 1);
        Integer num = C0RG.A0j;
        Integer num2 = C0RG.A05;
        Integer num3 = C0RG.A00;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, num2, num3, num3);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp2);
        NMT.A02(ng9, c99544ktA00, btp2);
        NG9.A01(ng9, c99544ktA00);
        if (!z) {
            N4S.A00(new C49111Ngh(ng9, 0), contactEntryModel, EnumC46598MHg.A08, ng9);
        }
        A02(contactEntryModel, ng9);
    }

    public static final void A04(NG9 ng9, JSONObject jSONObject) {
        C46094Lq3 c46094Lq3;
        String str;
        MXV mxvA02;
        Bundle bundleA09 = AbstractC44814L6t.A09(ng9.A07.A00.A01);
        AbstractC44814L6t.A13(bundleA09, jSONObject, "callback_result");
        AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxyA03 = ng9.A03();
        if (autofillSharedJSBridgeProxyA03 == null || (str = (c46094Lq3 = autofillSharedJSBridgeProxyA03.A03.A07.A00).A00) == null) {
            return;
        }
        if (str.equals("requestAutoFill")) {
            mxvA02 = BusinessExtensionJSBridgeCall.A02(bundleA09, autofillSharedJSBridgeProxyA03.A05);
            AutofillSharedJSBridgeProxy.A05(autofillSharedJSBridgeProxyA03, C0RG.A01, bundleA09.getString("callback_result"));
        } else {
            C18960nH.A0N("AutofillSharedJSBridgeProxy", "No valid callback found for call: %s", str);
            mxvA02 = null;
        }
        String str2 = c46094Lq3.A02;
        String str3 = autofillSharedJSBridgeProxyA03.A05;
        C24750yX.A0G(str3, 1);
        LVK lvkA0D = BrowserLiteJSBridgeProxy.A0D(autofillSharedJSBridgeProxyA03);
        if (lvkA0D == null || mxvA02 == null) {
            return;
        }
        lvkA0D.A0B(new OFJ(autofillSharedJSBridgeProxyA03, mxvA02, lvkA0D, str2, str3));
    }
}
