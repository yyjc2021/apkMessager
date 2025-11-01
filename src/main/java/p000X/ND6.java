package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ND6 {
    public NFV A00;
    public OZX A01;

    public static final C46089Lpu A00(BTR btr, ND6 nd6, String str, List list, boolean z) throws JSONException, IOException {
        C46089Lpu c46089Lpu;
        String strA03;
        C45845LlA c45845LlA;
        C45844Ll9 c45844Ll9;
        String str2;
        String str3;
        OZX ozx = nd6.A01;
        ozx.BfB("contacts_to_upload", String.valueOf(list.size()));
        ozx.BfB("is_full_upload", z ? "true" : "false");
        ozx.Bga("upload_contacts");
        NFV nfv = nd6.A00;
        C48063Msx c48063Msx = (C48063Msx) nfv.A07.getValue();
        String str4 = btr.A01;
        String str5 = ((FbUserSessionImpl) ((FbUserSession) nfv.A0D.getValue())).A02;
        String str6 = (String) nfv.A04.getValue();
        String str7 = (String) nfv.A08.getValue();
        C24750yX.A0J(str6, str7);
        C24750yX.A0G(str4, 5);
        try {
            GraphQlCallInput ezi = new EZI(83);
            ezi.A0A("user_id", str5);
            ezi.A0A("app_id", str6);
            ezi.A0A("fdid", str7);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C46118Lqn c46118Lqn = (C46118Lqn) it.next();
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(153);
                c58472jeA0H.A0A("name", c46118Lqn.A01);
                c58472jeA0H.A0A("first_name", c46118Lqn.A02);
                c58472jeA0H.A0A("record_id", c46118Lqn.A03);
                String str8 = c46118Lqn.A04;
                if (str8 != null) {
                    c58472jeA0H.A0A("last_name", str8);
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator itA10 = AbstractC22353AkE.A10(c46118Lqn.A00);
                while (itA10.hasNext()) {
                    C36550HYd c36550HYd = (C36550HYd) itA10.next();
                    C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(154);
                    c58472jeA0H2.A0A("cp_hash", c36550HYd.A02);
                    int iIntValue = ((Integer) c36550HYd.A00).intValue();
                    if (iIntValue != 0) {
                        if (iIntValue != 1) {
                            throw C18N.A16();
                        }
                        c58472jeA0H2.A0A("event", "remove");
                    }
                    if (((Integer) c36550HYd.A01) == C0RG.A00) {
                        c58472jeA0H2.A0A("type", PaymentDetailChangeTypes$Companion.EMAIL);
                        str2 = c36550HYd.A03;
                        str3 = "email_address";
                    } else {
                        c58472jeA0H2.A0A("type", "PHONE");
                        str2 = c36550HYd.A03;
                        str3 = "phone_number";
                    }
                    c58472jeA0H2.A0A(str3, str2);
                    arrayListA0t2.add(c58472jeA0H2);
                }
                c58472jeA0H.A0B("contact_points", arrayListA0t2);
                arrayListA0t.add(c58472jeA0H);
            }
            ezi.A0B("delta_contacts", arrayListA0t);
            ezi.A07("is_full_upload", Boolean.valueOf(z));
            ezi.A0A("client_snapshot_hash", str4);
            ezi.A0A(C18M.A00(1453), String.valueOf(AbstractC93734aB.A07(c48063Msx.A00.now())));
            ezi.A0A(Property.SYMBOL_Z_ORDER_SOURCE, str);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "cp_batch");
            GraphQLResult graphQLResult = (GraphQLResult) c48063Msx.A01.A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45846LlB.class, "XCCUContactPointUploadMutation", null, "cp_batch", "fbandroid", -726692156, 384, 125281339L, 125281339L, false, true))).get();
            C45846LlB c45846LlB = (C45846LlB) ((AbstractC1519679d) graphQLResult).A03;
            if (c45846LlB == null || (c45845LlA = (C45845LlA) c45846LlB.A0L(663138647, C45845LlA.class, -55954307)) == null || (c45844Ll9 = (C45844Ll9) AbstractC165607oQ.A0H(c45845LlA, C45844Ll9.class, 1826950951, 1185026304)) == null || !AbstractC22353AkE.A1X(c45844Ll9)) {
                List list2 = graphQLResult.A04;
                if (list2 == null || list2.isEmpty()) {
                    strA03 = "Contacts Upload GraphQL call failed";
                } else {
                    GraphQLError graphQLError = (GraphQLError) list2.get(0);
                    strA03 = graphQLError != null ? graphQLError.A03() : null;
                }
                c46089Lpu = new C46089Lpu(false, strA03, null);
            } else {
                c46089Lpu = new C46089Lpu(true, null, null);
            }
        } catch (Exception e) {
            C18960nH.A0H("XCCU", "Exception while uploading contacts: ", e);
            c46089Lpu = new C46089Lpu(false, e.getMessage(), null);
        }
        boolean z2 = c46089Lpu.A02;
        if (!z2) {
            return new C46089Lpu(z2, c46089Lpu.A01, null);
        }
        nd6.A01.Bga("update_snapshot");
        O1B o1b = (O1B) ((OZJ) nd6.A00.A06.getValue());
        AbstractMap abstractMap = (AbstractMap) btr.A00;
        C24750yX.A0G(abstractMap, 0);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Set setEntrySet = abstractMap.entrySet();
        C24750yX.A0C(setEntrySet);
        Iterator it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it2);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            C24750yX.A0C(value);
            C46080Lph c46080Lph = (C46080Lph) value;
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("contactId", c46080Lph.A00);
            jSONObjectA152.put("displayName", c46080Lph.A01);
            jSONObjectA152.put("firstName", c46080Lph.A02);
            jSONObjectA152.put("lastName", c46080Lph.A05);
            jSONObjectA152.put("hashWithoutContactPoints", c46080Lph.A04);
            JSONObject jSONObjectA0r = AbstractC44811L6q.A0r(c46080Lph.A03, "hash", jSONObjectA152);
            Iterator itA12 = AnonymousClass001.A12(c46080Lph.A06);
            while (itA12.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                String strA0j2 = AnonymousClass001.A0j(entryA132);
                BTO bto = (BTO) entryA132.getValue();
                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                jSONObjectA153.put("value", bto.A01);
                jSONObjectA153.put("hash", bto.A02);
                jSONObjectA153.put("type", 1 - AnonymousClass001.A01(bto.A00) != 0 ? "email" : "phone");
                jSONObjectA0r.put(strA0j2, jSONObjectA153);
            }
            jSONObjectA152.put("contactPoints", jSONObjectA0r);
            jSONObjectA15.put(strA0j, jSONObjectA152);
        }
        String strA032 = C24750yX.A03(jSONObjectA15);
        String str9 = o1b.A01;
        C24750yX.A0G(str9, 1);
        C0KJ.A01(AnonymousClass001.A0G(str9), strA032, AnonymousClass062.A05);
        C48327MzM c48327MzM = o1b.A00;
        String str10 = o1b.A03;
        String str11 = btr.A01;
        C24750yX.A0G(str10, 0);
        C24750yX.A0G(str11, 1);
        C0M4 c0m4 = c48327MzM.A00.A00;
        C48c c48cA0U = C18P.A0U(c0m4);
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        c48cA0U.CkF(C18O.A0K(c28051Cd, str10), str11);
        c48cA0U.commit();
        String str12 = o1b.A02;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C24750yX.A0G(str12, 0);
        C48c c48cA0U2 = C18P.A0U(c0m4);
        c48cA0U2.CkB(C18O.A0K(c28051Cd, str12), jCurrentTimeMillis);
        c48cA0U2.commit();
        return new C46089Lpu(true, null, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:245|(1:247)(2:249|(1:251)(8:252|(1:254)(4:256|(1:258)|259|(2:261|263)(1:262))|255|343|344|(1:346)|347|348))|248|354|264|352|265|266|(3:268|(4:271|(12:358|273|(1:275)(1:297)|276|(1:278)(1:296)|279|(1:281)(1:295)|282|(4:285|(5:365|287|(1:289)(2:291|(1:293)(3:360|298|299))|290|368)(1:367)|366|283)|364|294|363)(1:362)|361|269)|359)(1:302)|303|(3:312|(1:314)|315)(2:318|(1:320)(2:322|323))|321|343|344|(0)|347|348) */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x03a8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x03a9, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x03b6, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x03b9, code lost:
    
        if ((r1 instanceof java.io.IOException) != false) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x03bf, code lost:
    
        r1 = new p000X.C46089Lpu(false, "Failed to read contacts from disk", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:?, code lost:
    
        throw r1;
     */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0484: IGET (r0 I:X.NFV) = (r7 I:X.ND6) X.ND6.A00 X.NFV, block:B:342:0x0484 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x049c: IGET (r0 I:X.NFV) = (r7 I:X.ND6) X.ND6.A00 X.NFV, block:B:350:0x049c */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0495  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.ND6] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.ND6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C46089Lpu A01(ND6 nd6, Integer num, String str) throws Exception {
        C46089Lpu c46089Lpu;
        ?? r7;
        ?? r72;
        ND6 nd62;
        String str2;
        ND6 nd63;
        OZX ozx;
        NFV nfv;
        String strA03;
        C46089Lpu c46089Lpu2;
        C46089Lpu c46089Lpu3;
        Object obj;
        String str3;
        String str4;
        String str5;
        ArrayList arrayListA01;
        boolean z;
        HashMap mapA0w;
        Integer num2;
        C45848LlD c45848LlD;
        C45847LlC c45847LlC;
        C24750yX.A0G(num, 1);
        try {
            try {
                nd63 = nd6;
                ozx = nd63.A01;
                ((O19) ozx).A00.markerStart(614284135);
                ozx.BfB(Property.SYMBOL_Z_ORDER_SOURCE, str);
                ozx.BfB("upload_mode", 1 - num.intValue() != 0 ? "no_setting_check" : "full");
                ozx.Bga("check_device_permission");
                nfv = nd63.A00;
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.toString();
                }
                c46089Lpu = new C46089Lpu(false, message, null);
                r7.A00.A02();
                nd62 = r7;
            }
            if (nfv.A00.checkCallingOrSelfPermission("android.permission.READ_CONTACTS") != 0) {
                ozx.BfZ(true, "no_device_permission");
                c46089Lpu3 = new C46089Lpu(false, "No permission to read contacts", null);
            } else {
                ozx.Bga("get_root_hash");
                O1B o1b = (O1B) ((OZJ) nfv.A06.getValue());
                C48327MzM c48327MzM = o1b.A00;
                String str6 = o1b.A03;
                C24750yX.A0G(str6, 0);
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c48327MzM.A00);
                C28051Cd c28051Cd = AbstractC28041Cc.A04;
                String strBGH = fbSharedPreferencesA0B.BGH(C18O.A0K(c28051Cd, str6));
                if (strBGH == null) {
                    strBGH = "";
                }
                if (strBGH.equals("")) {
                    strBGH = null;
                }
                if (C24750yX.areEqual(strBGH, "")) {
                    strBGH = null;
                }
                ozx.Bga("get_contacts_data");
                OZI ozi = (OZI) nfv.A03.getValue();
                String str7 = (String) nfv.A08.getValue();
                String str8 = (String) nfv.A04.getValue();
                boolean zA1X = AbstractC93744aC.A1X(num, C0RG.A0C);
                C24750yX.A0G(str7, 0);
                C24750yX.A0G(str8, 1);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("fdid", str7);
                graphQlQueryParamSetA0U.A06("app_id", str8);
                graphQlQueryParamSetA0U.A04("check_xccu_setting", Boolean.valueOf(zA1X));
                GraphQLResult graphQLResult = (GraphQLResult) ((O1A) ozi).A00.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45849LlE.class, null, "XCCUGetContactsDataQuery", null, "fbandroid", null, -1848340318, 0, 4283593126L, 4283593126L, false, true))).get();
                C45849LlE c45849LlE = (C45849LlE) ((AbstractC1519679d) graphQLResult).A03;
                if (c45849LlE == null || (c45848LlD = (C45848LlD) c45849LlE.A0L(-883798192, C45848LlD.class, 602160689)) == null || (c45847LlC = (C45847LlC) AbstractC165607oQ.A0H(c45848LlD, C45847LlC.class, 1634575394, 1063271016)) == null) {
                    List list = graphQLResult.A04;
                    if (list == null || list.isEmpty()) {
                        strA03 = "Address Book GraphQL call failed";
                    } else {
                        GraphQLError graphQLError = (GraphQLError) list.get(0);
                        strA03 = graphQLError != null ? graphQLError.A03() : null;
                    }
                    c46089Lpu2 = new C46089Lpu(false, strA03, null);
                } else {
                    c46089Lpu2 = (!zA1X || C24750yX.areEqual(c45847LlC.A0v(GraphQLStringDefUtil.A00(), AbstractC165597oP.A00(130), -1310656349), "ON")) ? new C46089Lpu(true, null, new C22775ArS(c45847LlC.A0t(-867355061), AbstractC93764aE.A0R(c45847LlC, -1331412419), c45847LlC.getIntValue(1516249992) * 1000)) : new C46089Lpu(false, "XCCU setting is not ON", null);
                }
                if (!c46089Lpu2.A02 || (obj = c46089Lpu2.A00) == null) {
                    String str9 = c46089Lpu2.A01;
                    if (C24750yX.areEqual(str9, "XCCU setting is not ON")) {
                        O1B o1b2 = (O1B) ((OZJ) nd63.A00.A06.getValue());
                        String str10 = o1b2.A01;
                        C24750yX.A0G(str10, 0);
                        try {
                            AbstractC44811L6q.A1O(str10);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        C48327MzM c48327MzM2 = o1b2.A00;
                        c48327MzM2.A00(o1b2.A03);
                        c48327MzM2.A00(o1b2.A02);
                        ozx.BfZ(true, AbstractC56223RyW.A00(215));
                        c46089Lpu3 = new C46089Lpu(true, "XCCU setting is not ON", null);
                    } else {
                        String str11 = str9;
                        if (str9 == null) {
                            str11 = "server_error_unknown";
                        }
                        ozx.BfZ(false, str11);
                        c46089Lpu3 = new C46089Lpu(false, str9, null);
                    }
                } else {
                    C22775ArS c22775ArS = (C22775ArS) obj;
                    LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC16250gj.A1F((String) nfv.A0C.getValue()));
                    linkedHashSet.addAll((List) c22775ArS.A01);
                    ozx.Bga("create_contacts_builder");
                    NF2 nf2 = (NF2) nfv.A0A.getValue();
                    if (nf2 != null) {
                        ozx.Bga("read_contacts");
                        int iAgA = nfv.A02.AgA();
                        ((O19) ozx).A00.markerAnnotate(614284135, "contact_read_limit", iAgA);
                        BTR btrA02 = nf2.A02(ozx, linkedHashSet, iAgA);
                        ozx.Bga("read_contacts_end");
                        O1B o1b3 = (O1B) ((OZJ) nfv.A06.getValue());
                        C48327MzM c48327MzM3 = o1b3.A00;
                        String str12 = o1b3.A02;
                        C24750yX.A0G(str12, 0);
                        long jAxM = C273418w.A0B(c48327MzM3.A00).AxM(C18O.A0K(c28051Cd, str12), 0L);
                        Long lValueOf = jAxM == 0 ? null : Long.valueOf(jAxM);
                        String str13 = btrA02.A01;
                        String str14 = c22775ArS.A02;
                        OZX ozx2 = nd63.A01;
                        ozx2.Bga("root_hashes_comparison");
                        if (!C24750yX.areEqual(str13, str14) || !C24750yX.areEqual(str14, strBGH)) {
                            if (C24750yX.areEqual(str14, strBGH)) {
                                str4 = "current_addressbook_changed";
                            } else {
                                if (!C24750yX.areEqual(str14, str13)) {
                                    if (C24750yX.areEqual(str13, strBGH)) {
                                        str3 = "server_data_outdated";
                                    } else {
                                        if (c22775ArS.A00 > (lValueOf != null ? lValueOf.longValue() : 0L)) {
                                            str4 = "no_hashes_match_current_addressbook_changed";
                                        } else {
                                            str3 = "no_hashes_match";
                                        }
                                    }
                                    ozx2.Bga(str3);
                                    c46089Lpu = A00(btrA02, nd63, str, ((NEK) nd63.A00.A05.getValue()).A01(btrA02, new BTR("", AnonymousClass001.A0w())), true);
                                    nfv.A02();
                                    nd62 = nd63;
                                    OZX ozx3 = nd62.A01;
                                    boolean z2 = c46089Lpu.A02;
                                    str2 = c46089Lpu.A01;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    ozx3.BfZ(z2, str2);
                                    return c46089Lpu;
                                }
                                str5 = "stored_data_outdated";
                            }
                            ozx2.Bga(str4);
                            OZX ozx4 = nd63.A01;
                            ozx4.Bga("read_stored_contacts");
                            NFV nfv2 = nd63.A00;
                            String str15 = ((O1B) ((OZJ) nfv2.A06.getValue())).A01;
                            C24750yX.A0G(str15, 0);
                            String strA00 = C0KJ.A00(AnonymousClass001.A0G(str15), AnonymousClass062.A05);
                            if (strA00.length() != 0) {
                                mapA0w = AnonymousClass001.A0w();
                                JSONObject jSONObjectA18 = C18N.A18(strA00);
                                Iterator<String> itKeys = jSONObjectA18.keys();
                                C24750yX.A0C(itKeys);
                                while (itKeys.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(itKeys);
                                    if (strA0h != null) {
                                        JSONObject jSONObjectA13 = AbstractC44810L6p.A13(strA0h, jSONObjectA18);
                                        String strA0r = AbstractC44810L6p.A0r("contactId", jSONObjectA13);
                                        String string = jSONObjectA13.has("displayName") ? jSONObjectA13.getString("displayName") : null;
                                        String string2 = jSONObjectA13.has("firstName") ? jSONObjectA13.getString("firstName") : null;
                                        String string3 = jSONObjectA13.has("lastName") ? jSONObjectA13.getString("lastName") : null;
                                        String strA0r2 = AbstractC44810L6p.A0r("hashWithoutContactPoints", jSONObjectA13);
                                        String strA0r3 = AbstractC44810L6p.A0r("hash", jSONObjectA13);
                                        JSONObject jSONObjectA132 = AbstractC44810L6p.A13("contactPoints", jSONObjectA13);
                                        HashMap mapA0w2 = AnonymousClass001.A0w();
                                        Iterator<String> itKeys2 = jSONObjectA132.keys();
                                        C24750yX.A0C(itKeys2);
                                        while (itKeys2.hasNext()) {
                                            String strA0h2 = AnonymousClass001.A0h(itKeys2);
                                            if (strA0h2 != null) {
                                                JSONObject jSONObjectA133 = AbstractC44810L6p.A13(strA0h2, jSONObjectA132);
                                                String strA0r4 = AbstractC44810L6p.A0r("value", jSONObjectA133);
                                                String strA0r5 = AbstractC44810L6p.A0r("hash", jSONObjectA133);
                                                String strA0r6 = AbstractC44810L6p.A0r("type", jSONObjectA133);
                                                if (strA0r6.equals("email")) {
                                                    num2 = C0RG.A00;
                                                } else {
                                                    if (!strA0r6.equals("phone")) {
                                                        throw AbstractC10760Rg.A04("Unknown contact point type: ", strA0r6);
                                                    }
                                                    num2 = C0RG.A01;
                                                }
                                                mapA0w2.put(strA0h2, new BTO(num2, strA0r4, strA0r5));
                                            }
                                        }
                                        C46080Lph c46080Lph = new C46080Lph();
                                        c46080Lph.A00 = strA0r;
                                        c46080Lph.A01 = string;
                                        c46080Lph.A02 = string2;
                                        c46080Lph.A05 = string3;
                                        c46080Lph.A06 = mapA0w2;
                                        c46080Lph.A04 = strA0r2;
                                        c46080Lph.A03 = strA0r3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        mapA0w.put(strA0h, c46080Lph);
                                    }
                                }
                            } else {
                                mapA0w = AnonymousClass001.A0w();
                            }
                            C46089Lpu c46089Lpu4 = new C46089Lpu(true, null, mapA0w);
                            if (strBGH == null || !c46089Lpu4.A02) {
                                if (C24750yX.areEqual(c46089Lpu4.A01, "Failed to read contacts from disk")) {
                                    ozx4.BfB("contacts_parsing_error", "true");
                                }
                                arrayListA01 = ((NEK) nd63.A00.A05.getValue()).A01(btrA02, new BTR("", AnonymousClass001.A0w()));
                                z = true;
                            } else {
                                ozx4.Bga("calculate_delta");
                                NEK nek = (NEK) nfv2.A05.getValue();
                                Object obj2 = c46089Lpu4.A00;
                                if (obj2 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                arrayListA01 = nek.A01(btrA02, new BTR(strBGH, (HashMap) obj2));
                                z = false;
                            }
                            c46089Lpu = A00(btrA02, nd63, str, arrayListA01, z);
                            nfv.A02();
                            nd62 = nd63;
                            OZX ozx32 = nd62.A01;
                            boolean z22 = c46089Lpu.A02;
                            str2 = c46089Lpu.A01;
                            if (str2 == null) {
                            }
                            ozx32.BfZ(z22, str2);
                            return c46089Lpu;
                        }
                        str5 = "no_changes";
                        ozx2.Bga(str5);
                        c46089Lpu = A00(btrA02, nd63, str, C17700kr.A00, false);
                        nfv.A02();
                        nd62 = nd63;
                        OZX ozx322 = nd62.A01;
                        boolean z222 = c46089Lpu.A02;
                        str2 = c46089Lpu.A01;
                        if (str2 == null) {
                        }
                        ozx322.BfZ(z222, str2);
                        return c46089Lpu;
                    }
                    ozx.BfZ(false, "local_contacts_not_read");
                    c46089Lpu3 = new C46089Lpu(false, "Can not read local contacts", null);
                }
            }
            nfv.A02();
            return c46089Lpu3;
        } catch (Throwable th) {
            r72.A00.A02();
            throw th;
        }
    }
}
