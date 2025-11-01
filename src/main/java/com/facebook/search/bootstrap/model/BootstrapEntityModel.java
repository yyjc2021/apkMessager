package com.facebook.search.bootstrap.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC76793hO;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC121675o9;
import p000X.EnumC25982CMc;
import p000X.EnumC28091Ch;
import p000X.EnumC39391nP;
import p000X.EnumC40003IyS;
import p000X.EnumC46633MIp;
import p000X.EnumC56758SUs;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class BootstrapEntityModel {
    public double A00;
    public EnumC56758SUs A01;
    public EnumC121675o9 A02;
    public EnumC40003IyS A03;
    public EnumC25982CMc A04;
    public EnumC46633MIp A05;
    public EnumC28091Ch A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x005b A[Catch: Exception -> 0x0332, TryCatch #0 {Exception -> 0x0332, blocks: (B:3:0x0044, B:5:0x004e, B:6:0x0058, B:7:0x005b, B:11:0x0068, B:13:0x0070, B:14:0x0075, B:16:0x007d, B:17:0x0082, B:19:0x008e, B:20:0x0093, B:22:0x009b, B:23:0x00a4, B:25:0x00ac, B:26:0x00b5, B:28:0x00bd, B:29:0x00c6, B:31:0x00ce, B:32:0x00d3, B:34:0x00db, B:35:0x00e1, B:37:0x00e9, B:38:0x00f3, B:40:0x00fb, B:41:0x0101, B:43:0x0109, B:44:0x010f, B:46:0x0117, B:47:0x011d, B:49:0x0125, B:50:0x012b, B:52:0x0133, B:53:0x0139, B:55:0x0141, B:56:0x0147, B:58:0x014f, B:59:0x0155, B:61:0x015d, B:62:0x0163, B:64:0x016b, B:65:0x0171, B:67:0x0179, B:68:0x017f, B:70:0x0187, B:71:0x018d, B:73:0x0195, B:74:0x019b, B:76:0x01a3, B:77:0x01a9, B:79:0x01b1, B:80:0x01b7, B:82:0x01bf, B:83:0x01c5, B:85:0x01cd, B:86:0x01d3, B:88:0x01db, B:89:0x01e1, B:91:0x01ed, B:92:0x01f3, B:94:0x01fb, B:95:0x0201, B:97:0x0209, B:98:0x020f, B:100:0x0217, B:101:0x021d, B:103:0x0225, B:104:0x022f, B:106:0x0237, B:107:0x023d, B:109:0x0245, B:110:0x024f, B:112:0x0257, B:113:0x025d, B:115:0x0265, B:116:0x026b, B:118:0x0273, B:119:0x0279, B:121:0x0281, B:122:0x0287, B:124:0x028f, B:125:0x0295, B:127:0x029d, B:8:0x005e), top: B:133:0x0044 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC56758SUs enumC56758SUs = null;
            String strA04 = null;
            boolean zA1S = false;
            String strA042 = null;
            String strA043 = null;
            boolean zA1S2 = false;
            EnumC121675o9 enumC121675o9 = null;
            EnumC28091Ch enumC28091Ch = null;
            EnumC40003IyS enumC40003IyS = null;
            String strA044 = null;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            double dA12 = 0.0d;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            String strA048 = null;
            String strA049 = null;
            String strA0410 = null;
            String strA0411 = null;
            String strA0412 = null;
            String strA0413 = null;
            String strA0414 = null;
            String strA0415 = null;
            String strA0416 = null;
            String strA0417 = null;
            String strA0418 = null;
            String strA0419 = null;
            String strA0420 = null;
            String strA0421 = null;
            boolean zA1S6 = false;
            boolean zA1S7 = false;
            EnumC46633MIp enumC46633MIp = null;
            String strA0422 = null;
            String strA0423 = null;
            String strA0424 = null;
            String strA0425 = null;
            EnumC25982CMc enumC25982CMc = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1867586707:
                                if (!strA1q.equals("subtext")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA0422 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1706682789:
                                if (strA1q.equals("place_b_e_m_type")) {
                                    strA0418 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1649486200:
                                if (strA1q.equals(AbstractC22351AkC.A00(15))) {
                                    strA0423 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1518188409:
                                if (strA1q.equals("subscribe_status")) {
                                    enumC46633MIp = (EnumC46633MIp) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC46633MIp.class);
                                    break;
                                }
                                break;
                            case -1417004505:
                                if (strA1q.equals("account_claim_status")) {
                                    enumC56758SUs = (EnumC56758SUs) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56758SUs.class);
                                    break;
                                }
                                break;
                            case -1005738244:
                                if (strA1q.equals("group_join_state")) {
                                    enumC40003IyS = (EnumC40003IyS) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC40003IyS.class);
                                    break;
                                }
                                break;
                            case -1005190746:
                                if (strA1q.equals("hcm_match_criteria")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -759491028:
                                if (strA1q.equals("should_show_as_individual_result")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -617021961:
                                if (strA1q.equals("friendship_status")) {
                                    enumC121675o9 = (EnumC121675o9) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC121675o9.class);
                                    break;
                                }
                                break;
                            case -602624426:
                                if (strA1q.equals("place_b_e_m_location")) {
                                    strA0412 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -516859979:
                                if (strA1q.equals("place_b_e_m_checkins_subtext")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -331056603:
                                if (strA1q.equals("messenger_mentions_sharing_score")) {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -321053063:
                                if (strA1q.equals("show_hcm_experience")) {
                                    zA1S7 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -284928358:
                                if (strA1q.equals("place_b_e_m_timezone")) {
                                    strA0417 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -237480631:
                                if (strA1q.equals("place_b_e_m_category_icon_url")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -208523472:
                                if (strA1q.equals("alternate_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -162342085:
                                if (strA1q.equals("place_b_e_m_open_hours")) {
                                    strA0414 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -138247548:
                                if (strA1q.equals("place_b_e_m_location_subtext")) {
                                    strA0413 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA1q.equals("type")) {
                                    strA0424 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 10813788:
                                if (strA1q.equals("redirection_url")) {
                                    strA0421 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 50511102:
                                if (strA1q.equals("category")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 230229573:
                                if (strA1q.equals("place_b_e_m_first_line_items")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 298046496:
                                if (strA1q.equals("place_b_e_m_indicator_snippet_text")) {
                                    strA0411 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 338683180:
                                if (strA1q.equals("category_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 634093264:
                                if (strA1q.equals("place_b_e_m_indicator_snippet_color")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 908917545:
                                if (strA1q.equals(AbstractC76793hO.A00(59))) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 943149399:
                                if (strA1q.equals("place_b_e_m_social_context_snippets")) {
                                    strA0416 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 979929823:
                                if (strA1q.equals("place_b_e_m_second_line_items")) {
                                    strA0415 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1080406460:
                                if (strA1q.equals("is_show_page")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1252904783:
                                if (strA1q.equals("graph_q_l_work_foreign_entity_type")) {
                                    enumC28091Ch = (EnumC28091Ch) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC28091Ch.class);
                                    break;
                                }
                                break;
                            case 1565553213:
                                if (strA1q.equals("is_verified")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1700459158:
                                if (strA1q.equals("verification_status")) {
                                    enumC25982CMc = (EnumC25982CMc) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC25982CMc.class);
                                    break;
                                }
                                break;
                            case 1782139041:
                                if (strA1q.equals("profile_pic_uri")) {
                                    strA0420 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1855419682:
                                if (strA1q.equals("is_multi_company_group")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1919370462:
                                if (strA1q.equals("does_viewer_like")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2042525313:
                                if (strA1q.equals("vanity_u_r_l")) {
                                    strA0425 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2055318398:
                                if (strA1q.equals("place_b_e_m_indicator_snippet_icon_name")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2111057044:
                                if (strA1q.equals("place_b_e_m_visitors_subtext")) {
                                    strA0419 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, BootstrapEntityModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            BootstrapEntityModel bootstrapEntityModel = new BootstrapEntityModel();
            bootstrapEntityModel.A01 = enumC56758SUs;
            bootstrapEntityModel.A07 = strA04;
            bootstrapEntityModel.A0W = zA1S;
            bootstrapEntityModel.A08 = strA042;
            bootstrapEntityModel.A09 = strA043;
            bootstrapEntityModel.A0X = zA1S2;
            bootstrapEntityModel.A02 = enumC121675o9;
            bootstrapEntityModel.A06 = enumC28091Ch;
            bootstrapEntityModel.A03 = enumC40003IyS;
            bootstrapEntityModel.A0A = strA044;
            bootstrapEntityModel.A0Y = zA1S3;
            bootstrapEntityModel.A0Z = zA1S4;
            bootstrapEntityModel.A0a = zA1S5;
            bootstrapEntityModel.A00 = dA12;
            bootstrapEntityModel.A0B = strA045;
            bootstrapEntityModel.A0C = strA046;
            bootstrapEntityModel.A0D = strA047;
            bootstrapEntityModel.A0E = strA048;
            bootstrapEntityModel.A0F = strA049;
            bootstrapEntityModel.A0G = strA0410;
            bootstrapEntityModel.A0H = strA0411;
            bootstrapEntityModel.A0I = strA0412;
            bootstrapEntityModel.A0J = strA0413;
            bootstrapEntityModel.A0K = strA0414;
            bootstrapEntityModel.A0L = strA0415;
            bootstrapEntityModel.A0M = strA0416;
            bootstrapEntityModel.A0N = strA0417;
            bootstrapEntityModel.A0O = strA0418;
            bootstrapEntityModel.A0P = strA0419;
            bootstrapEntityModel.A0Q = strA0420;
            bootstrapEntityModel.A0R = strA0421;
            bootstrapEntityModel.A0b = zA1S6;
            bootstrapEntityModel.A0c = zA1S7;
            bootstrapEntityModel.A05 = enumC46633MIp;
            bootstrapEntityModel.A0S = strA0422;
            bootstrapEntityModel.A0T = strA0423;
            bootstrapEntityModel.A0U = strA0424;
            bootstrapEntityModel.A0V = strA0425;
            bootstrapEntityModel.A04 = enumC25982CMc;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bootstrapEntityModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            BootstrapEntityModel bootstrapEntityModel = (BootstrapEntityModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bootstrapEntityModel.A01, "account_claim_status");
            AbstractC39481nm.A0E(c4mk, "alternate_name", bootstrapEntityModel.A07);
            String strA00 = AbstractC76793hO.A00(59);
            boolean z = bootstrapEntityModel.A0W;
            c4mk.A16(strA00);
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "category", bootstrapEntityModel.A08);
            AbstractC39481nm.A0E(c4mk, "category_name", bootstrapEntityModel.A09);
            boolean z2 = bootstrapEntityModel.A0X;
            c4mk.A16("does_viewer_like");
            c4mk.A1D(z2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bootstrapEntityModel.A02, "friendship_status");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bootstrapEntityModel.A06, "graph_q_l_work_foreign_entity_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bootstrapEntityModel.A03, "group_join_state");
            AbstractC39481nm.A0E(c4mk, "hcm_match_criteria", bootstrapEntityModel.A0A);
            boolean z3 = bootstrapEntityModel.A0Y;
            c4mk.A16("is_multi_company_group");
            c4mk.A1D(z3);
            boolean z4 = bootstrapEntityModel.A0Z;
            c4mk.A16("is_show_page");
            c4mk.A1D(z4);
            boolean z5 = bootstrapEntityModel.A0a;
            c4mk.A16("is_verified");
            c4mk.A1D(z5);
            double d = bootstrapEntityModel.A00;
            c4mk.A16("messenger_mentions_sharing_score");
            c4mk.A0o(d);
            AbstractC39481nm.A0E(c4mk, "name", bootstrapEntityModel.A0B);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_category_icon_url", bootstrapEntityModel.A0C);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_checkins_subtext", bootstrapEntityModel.A0D);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_first_line_items", bootstrapEntityModel.A0E);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_indicator_snippet_color", bootstrapEntityModel.A0F);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_indicator_snippet_icon_name", bootstrapEntityModel.A0G);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_indicator_snippet_text", bootstrapEntityModel.A0H);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_location", bootstrapEntityModel.A0I);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_location_subtext", bootstrapEntityModel.A0J);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_open_hours", bootstrapEntityModel.A0K);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_second_line_items", bootstrapEntityModel.A0L);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_social_context_snippets", bootstrapEntityModel.A0M);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_timezone", bootstrapEntityModel.A0N);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_type", bootstrapEntityModel.A0O);
            AbstractC39481nm.A0E(c4mk, "place_b_e_m_visitors_subtext", bootstrapEntityModel.A0P);
            AbstractC39481nm.A0E(c4mk, "profile_pic_uri", bootstrapEntityModel.A0Q);
            AbstractC39481nm.A0E(c4mk, "redirection_url", bootstrapEntityModel.A0R);
            boolean z6 = bootstrapEntityModel.A0b;
            c4mk.A16("should_show_as_individual_result");
            c4mk.A1D(z6);
            boolean z7 = bootstrapEntityModel.A0c;
            c4mk.A16("show_hcm_experience");
            c4mk.A1D(z7);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bootstrapEntityModel.A05, "subscribe_status");
            AbstractC39481nm.A0E(c4mk, "subtext", bootstrapEntityModel.A0S);
            AbstractC39481nm.A0E(c4mk, AbstractC22351AkC.A00(15), bootstrapEntityModel.A0T);
            AbstractC39481nm.A0E(c4mk, "type", bootstrapEntityModel.A0U);
            AbstractC39481nm.A0E(c4mk, "vanity_u_r_l", bootstrapEntityModel.A0V);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bootstrapEntityModel.A04, "verification_status");
            c4mk.A0j();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BootstrapEntityModel) {
                BootstrapEntityModel bootstrapEntityModel = (BootstrapEntityModel) obj;
                if (this.A01 != bootstrapEntityModel.A01 || !C24750yX.areEqual(this.A07, bootstrapEntityModel.A07) || this.A0W != bootstrapEntityModel.A0W || !C24750yX.areEqual(this.A08, bootstrapEntityModel.A08) || !C24750yX.areEqual(this.A09, bootstrapEntityModel.A09) || this.A0X != bootstrapEntityModel.A0X || this.A02 != bootstrapEntityModel.A02 || this.A06 != bootstrapEntityModel.A06 || this.A03 != bootstrapEntityModel.A03 || !C24750yX.areEqual(this.A0A, bootstrapEntityModel.A0A) || this.A0Y != bootstrapEntityModel.A0Y || this.A0Z != bootstrapEntityModel.A0Z || this.A0a != bootstrapEntityModel.A0a || this.A00 != bootstrapEntityModel.A00 || !C24750yX.areEqual(this.A0B, bootstrapEntityModel.A0B) || !C24750yX.areEqual(this.A0C, bootstrapEntityModel.A0C) || !C24750yX.areEqual(this.A0D, bootstrapEntityModel.A0D) || !C24750yX.areEqual(this.A0E, bootstrapEntityModel.A0E) || !C24750yX.areEqual(this.A0F, bootstrapEntityModel.A0F) || !C24750yX.areEqual(this.A0G, bootstrapEntityModel.A0G) || !C24750yX.areEqual(this.A0H, bootstrapEntityModel.A0H) || !C24750yX.areEqual(this.A0I, bootstrapEntityModel.A0I) || !C24750yX.areEqual(this.A0J, bootstrapEntityModel.A0J) || !C24750yX.areEqual(this.A0K, bootstrapEntityModel.A0K) || !C24750yX.areEqual(this.A0L, bootstrapEntityModel.A0L) || !C24750yX.areEqual(this.A0M, bootstrapEntityModel.A0M) || !C24750yX.areEqual(this.A0N, bootstrapEntityModel.A0N) || !C24750yX.areEqual(this.A0O, bootstrapEntityModel.A0O) || !C24750yX.areEqual(this.A0P, bootstrapEntityModel.A0P) || !C24750yX.areEqual(this.A0Q, bootstrapEntityModel.A0Q) || !C24750yX.areEqual(this.A0R, bootstrapEntityModel.A0R) || this.A0b != bootstrapEntityModel.A0b || this.A0c != bootstrapEntityModel.A0c || this.A05 != bootstrapEntityModel.A05 || !C24750yX.areEqual(this.A0S, bootstrapEntityModel.A0S) || !C24750yX.areEqual(this.A0T, bootstrapEntityModel.A0T) || !C24750yX.areEqual(this.A0U, bootstrapEntityModel.A0U) || !C24750yX.areEqual(this.A0V, bootstrapEntityModel.A0V) || this.A04 != bootstrapEntityModel.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0V, C2N6.A04(this.A0U, C2N6.A04(this.A0T, C2N6.A04(this.A0S, (C2N6.A02(C2N6.A02(C2N6.A04(this.A0R, C2N6.A04(this.A0Q, C2N6.A04(this.A0P, C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A00(this.A00, C2N6.A02(C2N6.A02((C2N6.A02((C2N6.A04(this.A0A, (((((C2N6.A02(C2N6.A00(0.0d, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A02(C2N6.A04(this.A07, AbstractC165647oU.A08(this.A01) + 31), this.A0W)))), this.A0X) * 31) + AbstractC165647oU.A08(this.A02)) * 31) + AbstractC165647oU.A08(this.A06)) * 31) + AbstractC165647oU.A08(this.A03)) * 31 * 31) + 1237, this.A0Y) * 31) + 1237, this.A0Z), this.A0a))) * 31)))))))))))))))), this.A0b), this.A0c) * 31) + AbstractC165647oU.A08(this.A05)))));
        EnumC25982CMc enumC25982CMc = this.A04;
        return (iA04 * 31) + (enumC25982CMc != null ? enumC25982CMc.ordinal() : -1);
    }
}
