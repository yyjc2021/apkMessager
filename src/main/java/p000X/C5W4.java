package p000X;

import android.location.Location;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.PSIQueryDataMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.model.storyreply.StoryReplyMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5W4 */
/* loaded from: classes4.dex */
public final class C5W4 {
    public final C273418w A00 = C273518x.A00(68515);
    public final C273418w A02 = C273318u.A00(148195);
    public final C273418w A01 = C273518x.A00(65663);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:539:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:822:0x0660 A[Catch: JSONException -> 0x066d, TRY_ENTER, TryCatch #19 {JSONException -> 0x066d, blocks: (B:822:0x0660, B:823:0x0666), top: B:922:0x065e }] */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0666 A[Catch: JSONException -> 0x066d, TRY_LEAVE, TryCatch #19 {JSONException -> 0x066d, blocks: (B:822:0x0660, B:823:0x0666), top: B:922:0x065e }] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v16, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v19, types: [org.json.JSONArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A00(FbUserSession fbUserSession, ThreadKey threadKey, HeterogeneousMap heterogeneousMap, InterfaceC164647mX interfaceC164647mX, String str, List list) throws JSONException {
        boolean z;
        PiB piB;
        int iOrdinal;
        EZN ezn;
        EZP ezp;
        boolean z2;
        boolean z3;
        boolean z4;
        Double dValueOf;
        boolean z5;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata;
        String str2;
        String str3;
        String str4;
        Object jSONArray;
        Object jSONArray2;
        EZO ezo;
        String str5;
        JSONObject jSONObjectA15 = null;
        JSONObject jSONObjectA152 = null;
        JSONObject jSONObjectA153 = null;
        JSONObject jSONObjectA154 = null;
        jSONObjectA154 = null;
        JSONObject jSONObjectA155 = null;
        C24750yX.A0G(fbUserSession, 0);
        C5QY c5qy = new C5QY();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC11850Vz.A05(((InterfaceC162967jg) it.next()).AoV(interfaceC164647mX), arrayList);
            }
            List listA0i = AbstractC12100Xa.A0i(arrayList);
            C5QZ c5qz = new C5QZ();
            c5qz.A09(ImmutableList.copyOf((Collection) listA0i));
            try {
                c5qy.A00.put("logging_metadata", c5qz.A00);
            } catch (JSONException unused) {
            }
        }
        C186378pt c186378pt = (C186378pt) interfaceC164647mX.B09(C5W8.A00);
        if (c186378pt == null) {
            z = false;
        } else {
            jSONObjectA155 = AnonymousClass001.A15();
            String str6 = c186378pt.A01;
            try {
                if (str6 == null) {
                    AbstractC93734aB.A1Z("send_instance_id", jSONObjectA155);
                } else {
                    jSONObjectA155.put("send_instance_id", str6);
                }
            } catch (JSONException unused2) {
            }
            int i = c186378pt.A00;
            try {
                if (Integer.valueOf(i) == null) {
                    AbstractC93734aB.A1Z("send_instance_group_size", jSONObjectA155);
                } else {
                    jSONObjectA155.put("send_instance_group_size", i);
                }
            } catch (JSONException unused3) {
            }
            z = true;
        }
        try {
            if (z) {
                C24750yX.A0G(jSONObjectA155, 1);
                c5qy.A00.put("send_instance_metadata", jSONObjectA155);
            } else {
                c5qy.A00.put("send_instance_metadata", JSONObject.NULL);
            }
        } catch (JSONException unused4) {
        }
        C186368ps c186368ps = (C186368ps) interfaceC164647mX.B09(C5W9.A00);
        if (c186368ps != null && (str5 = c186368ps.A00) != null) {
            piB = (PiB) EnumHelper.A00(str5, PiB.A0Y);
            iOrdinal = piB != null ? piB.ordinal() : -1;
            boolean z6 = true;
            if (iOrdinal != 11) {
                StoryReplyMetadata storyReplyMetadata = (StoryReplyMetadata) interfaceC164647mX.B09(C159617e6.A00);
                if (storyReplyMetadata != null) {
                    JSONObject jSONObjectA156 = AnonymousClass001.A15();
                    JSONObject jSONObjectA157 = AnonymousClass001.A15();
                    String str7 = storyReplyMetadata.A01;
                    try {
                        if (str7 == null) {
                            AbstractC93734aB.A1Z("story_author_fbid", jSONObjectA157);
                        } else {
                            jSONObjectA157.put("story_author_fbid", str7);
                        }
                    } catch (JSONException unused5) {
                    }
                    String str8 = storyReplyMetadata.A00;
                    String strA00 = AbstractC56223RyW.A00(32);
                    try {
                        if (str8 == null) {
                            AbstractC93734aB.A1Z(strA00, jSONObjectA157);
                        } else {
                            jSONObjectA157.put(strA00, str8);
                        }
                    } catch (JSONException unused6) {
                    }
                    String str9 = storyReplyMetadata.A02;
                    Enum enumA00 = str9 != null ? EnumHelper.A00(str9, AnonymousClass392.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
                    try {
                        jSONObjectA157.put("story_reply_type", enumA00 == null ? JSONObject.NULL : enumA00.toString());
                    } catch (JSONException unused7) {
                    }
                    try {
                        jSONObjectA156.put("logging", jSONObjectA157);
                    } catch (JSONException unused8) {
                    }
                    ezp = new EZP("XMSGStoryReplyExtras", jSONObjectA156);
                } else {
                    ezp = null;
                    if (piB != null) {
                    }
                }
                ezo = new EZO();
                try {
                    if (ezp == null) {
                        AbstractC93734aB.A1Z("product_extras", ezo.A00);
                    } else {
                        ezo.A00.put("product_extras", ezp.A00);
                    }
                } catch (JSONException unused9) {
                }
                ezo.A03(piB, "product_type");
                try {
                    AbstractC93734aB.A1O(c5qy, ezo.A00, ECE.A00(654));
                } catch (JSONException unused10) {
                }
            } else {
                if (threadKey.A16()) {
                    C9IS c9is = (C9IS) interfaceC164647mX.B09(C28484Dba.A00);
                    EnumC198429Yx enumC198429YxA00 = C81T.A00(c9is);
                    String str10 = c9is != null ? c9is.A01 : null;
                    GenAIPromptContextMetadata genAIPromptContextMetadata = (GenAIPromptContextMetadata) interfaceC164647mX.B09(C28486Dbc.A00);
                    JSONObject jSONObjectA158 = AnonymousClass001.A15();
                    Object obj = genAIPromptContextMetadata != null ? genAIPromptContextMetadata.A06 : null;
                    try {
                        if (obj == null) {
                            AbstractC93734aB.A1Z("context_token", jSONObjectA158);
                        } else {
                            jSONObjectA158.put("context_token", obj);
                        }
                    } catch (JSONException unused11) {
                    }
                    Integer num = genAIPromptContextMetadata != null ? genAIPromptContextMetadata.A01 : null;
                    try {
                        if (num == null) {
                            AbstractC93734aB.A1Z("context_token_type", jSONObjectA158);
                        } else {
                            jSONObjectA158.put("context_token_type", num.intValue());
                        }
                    } catch (JSONException unused12) {
                    }
                    SubsequentSendMetadata subsequentSendMetadata = (SubsequentSendMetadata) interfaceC164647mX.B09(C81B.A00);
                    if (subsequentSendMetadata != null) {
                        boolean z7 = subsequentSendMetadata.A00;
                        C29071Hm c29071Hm = (C29071Hm) C1C7.A02(null, fbUserSession, 131496);
                        if (!C18N.A1X(C1CO.A08(), 36325665161108166L) && !C273418w.A0B(this.A01).Ac7(c29071Hm.A00("psi _has_indexing_finsihed"), false)) {
                            z6 = false;
                        }
                        PSIQueryDataMetadata pSIQueryDataMetadata = (PSIQueryDataMetadata) interfaceC164647mX.B09(C7e2.A00);
                        if (pSIQueryDataMetadata != null) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            Map map = pSIQueryDataMetadata.A05;
                            if (map != null) {
                                Iterator itA12 = AnonymousClass001.A12(map);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    Iterable<Map> iterable = (Iterable) entryA13.getValue();
                                    ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
                                    Object objA0c = "";
                                    for (Map map2 : iterable) {
                                        objA0c = AnonymousClass001.A0c("kFTSResultThreadNameKey", map2);
                                        if (objA0c == null) {
                                            objA0c = "";
                                        }
                                        C153787Gr c153787Gr = new C153787Gr();
                                        try {
                                            AbstractC93734aB.A1O(c153787Gr, "", "message_invoker_name");
                                        } catch (JSONException unused13) {
                                        }
                                        String strA0c = AnonymousClass001.A0c(AbstractC44809L6o.A00(56), map2);
                                        if (strA0c == null) {
                                            strA0c = "";
                                        }
                                        try {
                                            AbstractC93734aB.A1O(c153787Gr, strA0c, "message_sender_name");
                                        } catch (JSONException unused14) {
                                        }
                                        try {
                                            AbstractC93734aB.A1O(c153787Gr, objA0c, "message_thread_name");
                                        } catch (JSONException unused15) {
                                        }
                                        c153787Gr.A07("message_timestamp_ms", Long.valueOf(AbstractC93754aD.A0A(C18N.A0m("kFTSResultTimestampMsKey", map2))));
                                        c153787Gr.A03(EnumC25997CMr.TEXT, "message_type");
                                        String strA0c2 = AnonymousClass001.A0c("kFTSResultMessageKey", map2);
                                        if (strA0c2 == null) {
                                            strA0c2 = "";
                                        }
                                        try {
                                            AbstractC93734aB.A1O(c153787Gr, strA0c2, "message_text");
                                        } catch (JSONException unused16) {
                                        }
                                        arrayListA1R.add(new C153817Gu(c153787Gr.A00));
                                    }
                                    if (!arrayListA1R.isEmpty()) {
                                        JSONObject jSONObjectA159 = AnonymousClass001.A15();
                                        Object key = entryA13.getKey();
                                        if (key == null) {
                                            try {
                                                AbstractC93734aB.A1Z("thread_id", jSONObjectA159);
                                            } catch (JSONException unused17) {
                                            }
                                        } else {
                                            jSONObjectA159.put("thread_id", key);
                                        }
                                        try {
                                            jSONObjectA159.put(AnonymousClass000.A00(148), objA0c);
                                        } catch (JSONException unused18) {
                                        }
                                        try {
                                            JSONArray jSONArray3 = new JSONArray();
                                            Iterator it2 = arrayListA1R.iterator();
                                            while (it2.hasNext()) {
                                                jSONArray3.put(((EEM) it2.next()).A00);
                                            }
                                            jSONObjectA159.put("messages", jSONArray3);
                                        } catch (JSONException unused19) {
                                        }
                                        arrayListA0t.add(new C153807Gt(jSONObjectA159));
                                    }
                                }
                            }
                            z2 = true;
                            jSONObjectA153 = AnonymousClass001.A15();
                            Object obj2 = pSIQueryDataMetadata.A01;
                            try {
                                if (obj2 == null) {
                                    AbstractC93734aB.A1Z("response_message_id", jSONObjectA153);
                                } else {
                                    jSONObjectA153.put("response_message_id", obj2);
                                }
                            } catch (JSONException unused20) {
                            }
                            try {
                                JSONArray jSONArray4 = new JSONArray();
                                Iterator it3 = arrayListA0t.iterator();
                                while (it3.hasNext()) {
                                    jSONArray4.put(((EEM) it3.next()).A00);
                                }
                                jSONObjectA153.put("thread_messages", jSONArray4);
                            } catch (JSONException unused21) {
                            }
                            Object obj3 = pSIQueryDataMetadata.A03;
                            try {
                                if (obj3 == null) {
                                    AbstractC93734aB.A1Z("original_query_string", jSONObjectA153);
                                } else {
                                    jSONObjectA153.put("original_query_string", obj3);
                                }
                            } catch (JSONException unused22) {
                            }
                            Object obj4 = pSIQueryDataMetadata.A02;
                            if (obj4 != null) {
                                try {
                                    jSONObjectA153.put("consent_flow_message_content", obj4);
                                } catch (JSONException unused23) {
                                }
                            }
                            Object obj5 = pSIQueryDataMetadata.A04;
                            if (obj5 != null) {
                                try {
                                    jSONObjectA153.put(AbstractC165597oP.A00(41), obj5);
                                } catch (JSONException unused24) {
                                }
                            }
                            Long l = pSIQueryDataMetadata.A00;
                            if (l != null) {
                                Object string = l.toString();
                                try {
                                    if (string == null) {
                                        AbstractC93734aB.A1Z("response_message_timestamp_ms", jSONObjectA153);
                                    } else {
                                        jSONObjectA153.put("response_message_timestamp_ms", string);
                                    }
                                } catch (JSONException unused25) {
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        if (genAIPromptContextMetadata == null || (str2 = genAIPromptContextMetadata.A02) == null || str2.length() == 0 || (str3 = genAIPromptContextMetadata.A03) == null || str3.length() == 0 || (str4 = genAIPromptContextMetadata.A04) == null || str4.length() == 0) {
                            z3 = false;
                        } else {
                            jSONObjectA154 = AnonymousClass001.A15();
                            try {
                                jSONObjectA154.put("bot_request_id", str2);
                            } catch (JSONException unused26) {
                            }
                            try {
                                jSONObjectA154.put("bot_response_id", str3);
                            } catch (JSONException unused27) {
                            }
                            try {
                                jSONObjectA154.put("text", str4);
                            } catch (JSONException unused28) {
                            }
                            z3 = true;
                            Object obj6 = genAIPromptContextMetadata.A07;
                            try {
                                if (obj6 == null) {
                                    AbstractC93734aB.A1Z("followup_prompt_text", jSONObjectA154);
                                } else {
                                    jSONObjectA154.put("followup_prompt_text", obj6);
                                }
                            } catch (JSONException unused29) {
                            }
                            String str11 = genAIPromptContextMetadata.A09;
                            if (str11 != null && str11.length() != 0) {
                                JSONObject jSONObjectA1510 = AnonymousClass001.A15();
                                Object obj7 = genAIPromptContextMetadata.A05;
                                String strA002 = AbstractC22351AkC.A00(52);
                                try {
                                    if (obj7 == null) {
                                        AbstractC93734aB.A1Z(strA002, jSONObjectA1510);
                                    } else {
                                        jSONObjectA1510.put(strA002, obj7);
                                    }
                                } catch (JSONException unused30) {
                                }
                                Object obj8 = genAIPromptContextMetadata.A08;
                                String strA003 = AbstractC22351AkC.A00(85);
                                try {
                                    if (obj8 == null) {
                                        AbstractC93734aB.A1Z(strA003, jSONObjectA1510);
                                    } else {
                                        jSONObjectA1510.put(strA003, obj8);
                                    }
                                } catch (JSONException unused31) {
                                }
                                try {
                                    jSONObjectA1510.put("search_query", str11);
                                } catch (JSONException unused32) {
                                }
                                List list2 = genAIPromptContextMetadata.A0B;
                                try {
                                    if (list2 == null) {
                                        jSONArray2 = JSONObject.NULL;
                                    } else {
                                        jSONArray2 = new JSONArray();
                                        Iterator it4 = list2.iterator();
                                        while (it4.hasNext()) {
                                            jSONArray2.put(it4.next());
                                        }
                                    }
                                    jSONObjectA1510.put("search_result_uri", jSONArray2);
                                } catch (JSONException unused33) {
                                }
                                List list3 = genAIPromptContextMetadata.A0A;
                                try {
                                    if (list3 == null) {
                                        jSONArray = JSONObject.NULL;
                                    } else {
                                        jSONArray = new JSONArray();
                                        Iterator it5 = list3.iterator();
                                        while (it5.hasNext()) {
                                            jSONArray.put(it5.next());
                                        }
                                    }
                                    jSONObjectA1510.put("references_title", jSONArray);
                                } catch (JSONException unused34) {
                                }
                                try {
                                    jSONObjectA154.put("external_search_params", jSONObjectA1510);
                                } catch (JSONException unused35) {
                                }
                            }
                        }
                        C9IU c9iu = (C9IU) interfaceC164647mX.B09(AM2.A00);
                        List<BQD> list4 = c9iu != null ? (List) c9iu.A00 : null;
                        if (list4 == null || list4.isEmpty()) {
                            z4 = false;
                        } else {
                            ArrayList arrayListA1R2 = AnonymousClass177.A1R(list4);
                            for (BQD bqd : list4) {
                                C153787Gr c153787Gr2 = new C153787Gr();
                                try {
                                    AbstractC93734aB.A1O(c153787Gr2, "", "message_invoker_name");
                                } catch (JSONException unused36) {
                                }
                                String str12 = bqd.A03;
                                C24750yX.A0G(str12, 0);
                                try {
                                    AbstractC93734aB.A1O(c153787Gr2, str12, "message_sender_name");
                                } catch (JSONException unused37) {
                                }
                                String str13 = bqd.A05;
                                C24750yX.A0G(str13, 0);
                                try {
                                    AbstractC93734aB.A1O(c153787Gr2, str13, "message_thread_name");
                                } catch (JSONException unused38) {
                                }
                                c153787Gr2.A07("message_timestamp_ms", Long.valueOf(bqd.A00));
                                c153787Gr2.A03(EnumC25997CMr.TEXT, "message_type");
                                c153787Gr2.A08("message_text", bqd.A04);
                                ThreadKey threadKey2 = bqd.A01;
                                c153787Gr2.A04("is_message_thread_encrypted", Boolean.valueOf(threadKey2.A15()));
                                c153787Gr2.A08("message_thread_key", AbstractC93744aC.A0n(threadKey2));
                                c153787Gr2.A04("is_message_thread_one_to_one", Boolean.valueOf(threadKey2.A1F()));
                                arrayListA1R2.add(new C153797Gs(c153787Gr2.A00));
                            }
                            jSONObjectA15 = AnonymousClass001.A15();
                            z4 = true;
                            try {
                                JSONArray jSONArray5 = new JSONArray();
                                Iterator it6 = arrayListA1R2.iterator();
                                while (it6.hasNext()) {
                                    jSONArray5.put(((EEM) it6.next()).A00);
                                }
                                jSONObjectA15.put("intent_messages_metadata", jSONArray5);
                            } catch (JSONException unused39) {
                            }
                        }
                        C9IO c9io = (C9IO) interfaceC164647mX.B09(C28485Dbb.A00);
                        C18960nH.A0E("MessengerMessageSendDataclassParamsProvider", "AI Bot");
                        ezn = new EZN();
                        ezn.A08("thread_session_id", ((C2JA) C273418w.A0D(this.A00)).A01.toString());
                        ezn.A08("prompt_id", str10);
                        ezn.A03(enumC198429YxA00, AbstractC50862Ofx.A00(9));
                        ezn.A08("qpl_join_id", str);
                        QGP qgp = (QGP) C273418w.A0D(this.A02);
                        Double dValueOf2 = null;
                        if (C18N.A1X(C1CO.A03(), 72339824936488021L)) {
                            C48673NGf c48673NGfA03 = ((NNS) C273418w.A0D(qgp.A00)).A03("GenAiLocationUtil", MJh.A1u);
                            if (c48673NGfA03 != null) {
                                Location location = c48673NGfA03.A00;
                                dValueOf = Double.valueOf(location.getLatitude());
                                dValueOf2 = Double.valueOf(location.getLongitude());
                            } else {
                                dValueOf = null;
                            }
                            jSONObjectA152 = AnonymousClass001.A15();
                            try {
                                if (dValueOf == null) {
                                    AbstractC93734aB.A1Z(com.facebook.location.platform.api.Location.LATITUDE, jSONObjectA152);
                                } else {
                                    jSONObjectA152.put(com.facebook.location.platform.api.Location.LATITUDE, dValueOf.doubleValue());
                                }
                            } catch (JSONException unused40) {
                            }
                            try {
                                if (dValueOf2 == null) {
                                    AbstractC93734aB.A1Z("longitude", jSONObjectA152);
                                } else {
                                    jSONObjectA152.put("longitude", dValueOf2.doubleValue());
                                }
                            } catch (JSONException unused41) {
                            }
                            try {
                                jSONObjectA152.put("has_previous_perm_prompt", false);
                            } catch (JSONException unused42) {
                            }
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        try {
                            if (z5) {
                                AbstractC93734aB.A1O(ezn, jSONObjectA152, "location_extras");
                            } else {
                                AbstractC93734aB.A1Z("location_extras", ezn.A00);
                            }
                        } catch (JSONException unused43) {
                        }
                        try {
                            AbstractC93734aB.A1O(ezn, jSONObjectA158, "prompt_context");
                        } catch (JSONException unused44) {
                        }
                        ezn.A04("is_subsequent_send", Boolean.valueOf(z7));
                        try {
                            if (z3) {
                                C24750yX.A0G(jSONObjectA154, 1);
                                AbstractC93734aB.A1O(ezn, jSONObjectA154, "meta_ai_response_to_persist");
                            } else {
                                AbstractC93734aB.A1Z("meta_ai_response_to_persist", ezn.A00);
                            }
                        } catch (JSONException unused45) {
                        }
                        ezn.A04("enable_web_scraping", genAIPromptContextMetadata != null ? genAIPromptContextMetadata.A00 : null);
                        ezn.A08("contextual_thread_id", (heterogeneousMap == null || (threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10)) == null) ? null : threadViewAiBotParamsMetadata.A0B);
                        ezn.A07("client_prompt_timestamp", Long.valueOf(AbstractC93734aB.A07(System.currentTimeMillis())));
                        try {
                            if (z4) {
                                AbstractC93734aB.A1O(ezn, jSONObjectA15, "intent_detection_extras");
                            } else {
                                AbstractC93734aB.A1Z("intent_detection_extras", ezn.A00);
                            }
                        } catch (JSONException unused46) {
                        }
                        ezn.A08("bot_response_otid_override", c9io != null ? c9io.A00 : null);
                        ezn.A04("is_client_ready_for_psi", Boolean.valueOf(z6));
                        try {
                            if (z2) {
                                AbstractC93734aB.A1O(ezn, jSONObjectA153, "psi_query_data");
                            } else {
                                AbstractC93734aB.A1Z("psi_query_data", ezn.A00);
                            }
                        } catch (JSONException unused47) {
                        }
                    }
                } else {
                    if (threadKey.A1R() && (interfaceC164647mX instanceof C5W2)) {
                        ezn = new EZN();
                        if (C18N.A1X(C1CO.A08(), 36324475452675688L)) {
                            ezn.A08("contextual_thread_id", AbstractC93744aC.A0n(threadKey));
                            ezn.A08("contextual_message_id", ((AbstractC187088rA) interfaceC164647mX).A08);
                        }
                        if (C5WA.A00(((C5W2) interfaceC164647mX).A03)) {
                            ezn.A08("thread_session_id", ((C2JA) C273418w.A0D(this.A00)).A01.toString());
                        }
                    }
                    ezp = null;
                    if (piB != null) {
                        ezo = new EZO();
                        if (ezp == null) {
                        }
                        ezo.A03(piB, "product_type");
                        AbstractC93734aB.A1O(c5qy, ezo.A00, ECE.A00(654));
                    }
                }
                ezp = new EZP(ezn, "XMSGGenAIAssistantAPIExtras");
                ezo = new EZO();
                if (ezp == null) {
                }
                ezo.A03(piB, "product_type");
                AbstractC93734aB.A1O(c5qy, ezo.A00, ECE.A00(654));
            }
            return new C112725Qa(c5qy.A00).A01.toString();
        }
        piB = null;
        boolean z62 = true;
        if (iOrdinal != 11) {
        }
        return new C112725Qa(c5qy.A00).A01.toString();
    }
}
