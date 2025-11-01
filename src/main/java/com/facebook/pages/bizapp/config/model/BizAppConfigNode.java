package com.facebook.pages.bizapp.config.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.L8J;
import p000X.MIG;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class BizAppConfigNode implements Parcelable {
    public static volatile BizAppBusinessPermissions A0i;
    public static volatile String A0j;
    public static final Parcelable.Creator CREATOR = L8J.A00(35);
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public MIG A0C;
    public BizAppBusinessPermissions A0D;
    public BusinessProfileAddress A0E;
    public ImmutableList A0F;
    public ImmutableList A0G;
    public ImmutableList A0H;
    public Boolean A0I;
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
    public String A0W;
    public String A0X;
    public Set A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:156:0x006f A[Catch: Exception -> 0x03bc, TryCatch #0 {Exception -> 0x03bc, blocks: (B:152:0x0058, B:154:0x0062, B:155:0x006c, B:156:0x006f, B:160:0x007c, B:162:0x0084, B:163:0x0089, B:165:0x0091, B:166:0x0096, B:168:0x009e, B:169:0x00a3, B:171:0x00ab, B:172:0x00b0, B:174:0x00b8, B:175:0x00bd, B:177:0x00c5, B:178:0x00ca, B:180:0x00d2, B:181:0x00d7, B:183:0x00df, B:184:0x00e4, B:186:0x00ec, B:187:0x00f1, B:189:0x00f9, B:190:0x00ff, B:192:0x0107, B:193:0x010d, B:195:0x0116, B:196:0x011e, B:198:0x0126, B:199:0x012c, B:201:0x0134, B:202:0x0141, B:204:0x0149, B:205:0x014f, B:207:0x0157, B:208:0x015d, B:210:0x0165, B:211:0x016b, B:213:0x0173, B:214:0x017d, B:216:0x0185, B:217:0x018f, B:219:0x0197, B:220:0x019d, B:222:0x01a5, B:223:0x01ab, B:225:0x01b3, B:226:0x01b9, B:228:0x01c1, B:229:0x01c7, B:231:0x01cf, B:232:0x01d5, B:234:0x01de, B:235:0x01eb, B:237:0x01f3, B:238:0x01f9, B:240:0x0201, B:241:0x0207, B:243:0x020f, B:244:0x021a, B:246:0x0222, B:247:0x0228, B:249:0x0230, B:250:0x023d, B:252:0x0245, B:253:0x0255, B:255:0x025d, B:256:0x0263, B:258:0x026b, B:259:0x0271, B:261:0x0279, B:262:0x027f, B:264:0x0287, B:265:0x0291, B:267:0x0299, B:268:0x029f, B:270:0x02a7, B:271:0x02ad, B:273:0x02b5, B:274:0x02bb, B:276:0x02c3, B:277:0x02c9, B:279:0x02d1, B:280:0x02d7, B:282:0x02df, B:283:0x02e5, B:285:0x02ed, B:286:0x02f3, B:288:0x02fb, B:157:0x0072), top: B:294:0x0058 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Boolean bool = null;
            BizAppBusinessPermissions bizAppBusinessPermissions = null;
            String strA04 = null;
            int iA1y = 0;
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            long jA16 = 0;
            boolean zA1S6 = false;
            boolean zA1S7 = false;
            boolean zA1S8 = false;
            long jA162 = 0;
            long jA163 = 0;
            long jA164 = 0;
            long jA165 = 0;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            long jA166 = 0;
            String strA048 = null;
            String strA049 = null;
            String strA0410 = null;
            BusinessProfileAddress businessProfileAddress = null;
            String strA0411 = null;
            long jA167 = 0;
            long jA168 = 0;
            long jA169 = 0;
            long jA1610 = 0;
            long jA1611 = 0;
            String strA0412 = null;
            MIG mig = null;
            boolean zA1S9 = false;
            ImmutableList immutableListA01 = null;
            String strA0413 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0z = "";
            String strA0414 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2050786320:
                                if (!strA1q.equals("linked_instagram_eimu_for_inbox")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    jA165 = abstractC78133k5.A16();
                                    break;
                                }
                            case -1774917088:
                                if (strA1q.equals("page_backed_instagram_asset_id")) {
                                    jA169 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -1714769302:
                                if (strA1q.equals("linked_instagram_iga_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1576983287:
                                if (strA1q.equals("has_seen_automated_activity_w_a_nux")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1289614679:
                                if (strA1q.equals("linked_instagram_username")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1240043809:
                                if (strA1q.equals("presence_id")) {
                                    jA1611 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -1112562549:
                                if (strA1q.equals("default_ad_account_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1092764362:
                                if (strA1q.equals("has_publishing_permission")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1022880633:
                                if (strA1q.equals("has_crossposting_permission")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1008424943:
                                if (strA1q.equals("is_delegate_page_with_linked_profile")) {
                                    zA1S7 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -995988030:
                                if (strA1q.equals("linked_whatsapp_id")) {
                                    jA167 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -907206904:
                                if (strA1q.equals("tab_list")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    break;
                                }
                                break;
                            case -789469291:
                                if (strA1q.equals("linked_page_name")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -731818284:
                                if (strA1q.equals("page_permissions")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    C2N6.A07(immutableListM410of, "pagePermissions");
                                    break;
                                }
                                break;
                            case -574787238:
                                if (strA1q.equals("linked_page_profile_pic_url")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -560576496:
                                if (strA1q.equals("linked_page_cover_photo_url")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -517882738:
                                if (strA1q.equals("is_ig_only_business_presence_node")) {
                                    zA1S8 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -334626234:
                                if (strA1q.equals("linked_whatsapp_business_profile_address")) {
                                    businessProfileAddress = (BusinessProfileAddress) AbstractC39481nm.A03(abstractC78133k5, c4mv, BusinessProfileAddress.class);
                                    break;
                                }
                                break;
                            case -320875034:
                                if (strA1q.equals("biz_a_i_onboarded")) {
                                    bool = (Boolean) AbstractC39481nm.A03(abstractC78133k5, c4mv, Boolean.class);
                                    break;
                                }
                                break;
                            case -160062607:
                                if (strA1q.equals("linked_instagram_profile_pic_url")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -133442180:
                                if (strA1q.equals("linked_page_id_through_onboarded_page")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -6994750:
                                if (strA1q.equals("has_consented_to_leads_manager_to_s")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "name");
                                    break;
                                }
                                break;
                            case 101179055:
                                if (strA1q.equals("has_seen_automated_activity_nux")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 149691182:
                                if (strA1q.equals("tool_readiness_status")) {
                                    strA0413 = AbstractC39481nm.A04(abstractC78133k5);
                                    hashSetA0x = AbstractC44815L6u.A0p(strA0413, "toolReadinessStatus", hashSetA0x);
                                    break;
                                }
                                break;
                            case 189699182:
                                if (strA1q.equals("linked_instagram_asset_id_for_inbox")) {
                                    jA162 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 259011162:
                                if (strA1q.equals("linked_page_cover_photo_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 359407374:
                                if (strA1q.equals("page_access_token")) {
                                    strA0414 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0414, "pageAccessToken");
                                    break;
                                }
                                break;
                            case 572216020:
                                if (strA1q.equals("is_delegate_page_with_linked_primary_profile")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 646966923:
                                if (strA1q.equals("supported_page_based_experiments")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    C2N6.A07(immutableListM410of2, "supportedPageBasedExperiments");
                                    break;
                                }
                                break;
                            case 675443333:
                                if (strA1q.equals("business_permissions")) {
                                    bizAppBusinessPermissions = (BizAppBusinessPermissions) AbstractC39481nm.A03(abstractC78133k5, c4mv, BizAppBusinessPermissions.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(bizAppBusinessPermissions, "businessPermissions", hashSetA0x);
                                    break;
                                }
                                break;
                            case 807765549:
                                if (strA1q.equals("linked_whatsapp_mailbox_id")) {
                                    jA168 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1041457991:
                                if (strA1q.equals("linked_instagram_business_id")) {
                                    jA163 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1335489701:
                                if (strA1q.equals("linked_page_id")) {
                                    jA166 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1410598218:
                                if (strA1q.equals("shared_access_with_page_status")) {
                                    mig = (MIG) AbstractC39481nm.A03(abstractC78133k5, c4mv, MIG.class);
                                    break;
                                }
                                break;
                            case 1566123426:
                                if (strA1q.equals("page_backed_instagram_eimu")) {
                                    jA1610 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1760805383:
                                if (strA1q.equals("displayed_tab_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1782139044:
                                if (strA1q.equals("profile_pic_url")) {
                                    strA0412 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1921287294:
                                if (strA1q.equals("linked_whatsapp_display_phone_number")) {
                                    strA0411 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1935779262:
                                if (strA1q.equals("should_render_as_profile_on_biz_tool")) {
                                    zA1S9 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1937761439:
                                if (strA1q.equals("linked_instagram_eimu")) {
                                    jA164 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1979195715:
                                if (strA1q.equals("instagram_business_profile_id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 2056916003:
                                if (strA1q.equals("linked_page_edit_page_info_url")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, BizAppConfigNode.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            BizAppConfigNode bizAppConfigNode = new BizAppConfigNode();
            bizAppConfigNode.A0I = bool;
            bizAppConfigNode.A0D = bizAppBusinessPermissions;
            bizAppConfigNode.A0J = strA04;
            bizAppConfigNode.A00 = iA1y;
            bizAppConfigNode.A0Z = zA1S;
            bizAppConfigNode.A0a = zA1S2;
            bizAppConfigNode.A0b = zA1S3;
            bizAppConfigNode.A0c = zA1S4;
            bizAppConfigNode.A0d = zA1S5;
            bizAppConfigNode.A01 = jA16;
            bizAppConfigNode.A0e = zA1S6;
            bizAppConfigNode.A0f = zA1S7;
            bizAppConfigNode.A0g = zA1S8;
            bizAppConfigNode.A02 = jA162;
            bizAppConfigNode.A03 = jA163;
            bizAppConfigNode.A04 = jA164;
            bizAppConfigNode.A05 = jA165;
            bizAppConfigNode.A0K = strA042;
            bizAppConfigNode.A0L = strA043;
            bizAppConfigNode.A0M = strA044;
            bizAppConfigNode.A0N = strA045;
            bizAppConfigNode.A0O = strA046;
            bizAppConfigNode.A0P = strA047;
            bizAppConfigNode.A06 = jA166;
            bizAppConfigNode.A0Q = strA048;
            bizAppConfigNode.A0R = strA049;
            bizAppConfigNode.A0S = strA0410;
            bizAppConfigNode.A0E = businessProfileAddress;
            bizAppConfigNode.A0T = strA0411;
            bizAppConfigNode.A07 = jA167;
            bizAppConfigNode.A08 = jA168;
            C2N6.A07(strA0z, "name");
            bizAppConfigNode.A0U = strA0z;
            C2N6.A07(strA0414, "pageAccessToken");
            bizAppConfigNode.A0V = strA0414;
            bizAppConfigNode.A09 = jA169;
            bizAppConfigNode.A0A = jA1610;
            C2N6.A07(immutableListM410of, "pagePermissions");
            bizAppConfigNode.A0F = immutableListM410of;
            bizAppConfigNode.A0B = jA1611;
            bizAppConfigNode.A0W = strA0412;
            bizAppConfigNode.A0C = mig;
            bizAppConfigNode.A0h = zA1S9;
            C2N6.A07(immutableListM410of2, "supportedPageBasedExperiments");
            bizAppConfigNode.A0G = immutableListM410of2;
            bizAppConfigNode.A0H = immutableListA01;
            bizAppConfigNode.A0X = strA0413;
            bizAppConfigNode.A0Y = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bizAppConfigNode;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            BizAppConfigNode bizAppConfigNode = (BizAppConfigNode) obj;
            c4mk.A0m();
            AbstractC39481nm.A09(c4mk, bizAppConfigNode.A0I, "biz_a_i_onboarded");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bizAppConfigNode.A00(), "business_permissions");
            AbstractC39481nm.A0E(c4mk, "default_ad_account_id", bizAppConfigNode.A0J);
            int i = bizAppConfigNode.A00;
            c4mk.A16("displayed_tab_count");
            c4mk.A0q(i);
            boolean z = bizAppConfigNode.A0Z;
            c4mk.A16("has_consented_to_leads_manager_to_s");
            c4mk.A1D(z);
            boolean z2 = bizAppConfigNode.A0a;
            c4mk.A16("has_crossposting_permission");
            c4mk.A1D(z2);
            boolean z3 = bizAppConfigNode.A0b;
            c4mk.A16("has_publishing_permission");
            c4mk.A1D(z3);
            boolean z4 = bizAppConfigNode.A0c;
            c4mk.A16("has_seen_automated_activity_nux");
            c4mk.A1D(z4);
            boolean z5 = bizAppConfigNode.A0d;
            c4mk.A16("has_seen_automated_activity_w_a_nux");
            c4mk.A1D(z5);
            long j = bizAppConfigNode.A01;
            c4mk.A16("instagram_business_profile_id");
            c4mk.A0u(j);
            boolean z6 = bizAppConfigNode.A0e;
            c4mk.A16("is_delegate_page_with_linked_primary_profile");
            c4mk.A1D(z6);
            boolean z7 = bizAppConfigNode.A0f;
            c4mk.A16("is_delegate_page_with_linked_profile");
            c4mk.A1D(z7);
            boolean z8 = bizAppConfigNode.A0g;
            c4mk.A16("is_ig_only_business_presence_node");
            c4mk.A1D(z8);
            long j2 = bizAppConfigNode.A02;
            c4mk.A16("linked_instagram_asset_id_for_inbox");
            c4mk.A0u(j2);
            long j3 = bizAppConfigNode.A03;
            c4mk.A16("linked_instagram_business_id");
            c4mk.A0u(j3);
            long j4 = bizAppConfigNode.A04;
            c4mk.A16("linked_instagram_eimu");
            c4mk.A0u(j4);
            long j5 = bizAppConfigNode.A05;
            c4mk.A16("linked_instagram_eimu_for_inbox");
            c4mk.A0u(j5);
            AbstractC39481nm.A0E(c4mk, "linked_instagram_iga_id", bizAppConfigNode.A0K);
            AbstractC39481nm.A0E(c4mk, "linked_instagram_profile_pic_url", bizAppConfigNode.A0L);
            AbstractC39481nm.A0E(c4mk, "linked_instagram_username", bizAppConfigNode.A0M);
            AbstractC39481nm.A0E(c4mk, "linked_page_cover_photo_id", bizAppConfigNode.A0N);
            AbstractC39481nm.A0E(c4mk, "linked_page_cover_photo_url", bizAppConfigNode.A0O);
            AbstractC39481nm.A0E(c4mk, "linked_page_edit_page_info_url", bizAppConfigNode.A0P);
            long j6 = bizAppConfigNode.A06;
            c4mk.A16("linked_page_id");
            c4mk.A0u(j6);
            AbstractC39481nm.A0E(c4mk, "linked_page_id_through_onboarded_page", bizAppConfigNode.A0Q);
            AbstractC39481nm.A0E(c4mk, "linked_page_name", bizAppConfigNode.A0R);
            AbstractC39481nm.A0E(c4mk, "linked_page_profile_pic_url", bizAppConfigNode.A0S);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bizAppConfigNode.A0E, "linked_whatsapp_business_profile_address");
            AbstractC39481nm.A0E(c4mk, "linked_whatsapp_display_phone_number", bizAppConfigNode.A0T);
            long j7 = bizAppConfigNode.A07;
            c4mk.A16("linked_whatsapp_id");
            c4mk.A0u(j7);
            long j8 = bizAppConfigNode.A08;
            c4mk.A16("linked_whatsapp_mailbox_id");
            c4mk.A0u(j8);
            AbstractC39481nm.A0E(c4mk, "name", bizAppConfigNode.A0U);
            AbstractC39481nm.A0E(c4mk, "page_access_token", bizAppConfigNode.A0V);
            long j9 = bizAppConfigNode.A09;
            c4mk.A16("page_backed_instagram_asset_id");
            c4mk.A0u(j9);
            long j10 = bizAppConfigNode.A0A;
            c4mk.A16("page_backed_instagram_eimu");
            c4mk.A0u(j10);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "page_permissions", bizAppConfigNode.A0F);
            long j11 = bizAppConfigNode.A0B;
            c4mk.A16("presence_id");
            c4mk.A0u(j11);
            AbstractC39481nm.A0E(c4mk, "profile_pic_url", bizAppConfigNode.A0W);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bizAppConfigNode.A0C, "shared_access_with_page_status");
            boolean z9 = bizAppConfigNode.A0h;
            c4mk.A16("should_render_as_profile_on_biz_tool");
            c4mk.A1D(z9);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "supported_page_based_experiments", bizAppConfigNode.A0G);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "tab_list", bizAppConfigNode.A0H);
            AbstractC39481nm.A0E(c4mk, "tool_readiness_status", bizAppConfigNode.A01());
            c4mk.A0j();
        }
    }

    public BizAppBusinessPermissions A00() {
        if (this.A0Y.contains("businessPermissions")) {
            return this.A0D;
        }
        if (A0i == null) {
            synchronized (this) {
                if (A0i == null) {
                    BizAppBusinessPermissions bizAppBusinessPermissions = new BizAppBusinessPermissions();
                    bizAppBusinessPermissions.A00 = false;
                    bizAppBusinessPermissions.A01 = false;
                    bizAppBusinessPermissions.A02 = false;
                    bizAppBusinessPermissions.A03 = false;
                    bizAppBusinessPermissions.A04 = false;
                    bizAppBusinessPermissions.A05 = false;
                    bizAppBusinessPermissions.A06 = false;
                    bizAppBusinessPermissions.A07 = false;
                    bizAppBusinessPermissions.A08 = false;
                    bizAppBusinessPermissions.A09 = false;
                    bizAppBusinessPermissions.A0A = false;
                    bizAppBusinessPermissions.A0B = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A0i = bizAppBusinessPermissions;
                }
            }
        }
        return A0i;
    }

    public String A01() {
        if (this.A0Y.contains("toolReadinessStatus")) {
            return this.A0X;
        }
        if (A0j == null) {
            synchronized (this) {
                if (A0j == null) {
                    A0j = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                }
            }
        }
        return A0j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BizAppConfigNode) {
                BizAppConfigNode bizAppConfigNode = (BizAppConfigNode) obj;
                if (!C24750yX.areEqual(this.A0I, bizAppConfigNode.A0I) || !C24750yX.areEqual(A00(), bizAppConfigNode.A00()) || !C24750yX.areEqual(this.A0J, bizAppConfigNode.A0J) || this.A00 != bizAppConfigNode.A00 || this.A0Z != bizAppConfigNode.A0Z || this.A0a != bizAppConfigNode.A0a || this.A0b != bizAppConfigNode.A0b || this.A0c != bizAppConfigNode.A0c || this.A0d != bizAppConfigNode.A0d || this.A01 != bizAppConfigNode.A01 || this.A0e != bizAppConfigNode.A0e || this.A0f != bizAppConfigNode.A0f || this.A0g != bizAppConfigNode.A0g || this.A02 != bizAppConfigNode.A02 || this.A03 != bizAppConfigNode.A03 || this.A04 != bizAppConfigNode.A04 || this.A05 != bizAppConfigNode.A05 || !C24750yX.areEqual(this.A0K, bizAppConfigNode.A0K) || !C24750yX.areEqual(this.A0L, bizAppConfigNode.A0L) || !C24750yX.areEqual(this.A0M, bizAppConfigNode.A0M) || !C24750yX.areEqual(this.A0N, bizAppConfigNode.A0N) || !C24750yX.areEqual(this.A0O, bizAppConfigNode.A0O) || !C24750yX.areEqual(this.A0P, bizAppConfigNode.A0P) || this.A06 != bizAppConfigNode.A06 || !C24750yX.areEqual(this.A0Q, bizAppConfigNode.A0Q) || !C24750yX.areEqual(this.A0R, bizAppConfigNode.A0R) || !C24750yX.areEqual(this.A0S, bizAppConfigNode.A0S) || !C24750yX.areEqual(this.A0E, bizAppConfigNode.A0E) || !C24750yX.areEqual(this.A0T, bizAppConfigNode.A0T) || this.A07 != bizAppConfigNode.A07 || this.A08 != bizAppConfigNode.A08 || !C24750yX.areEqual(this.A0U, bizAppConfigNode.A0U) || !C24750yX.areEqual(this.A0V, bizAppConfigNode.A0V) || this.A09 != bizAppConfigNode.A09 || this.A0A != bizAppConfigNode.A0A || !C24750yX.areEqual(this.A0F, bizAppConfigNode.A0F) || this.A0B != bizAppConfigNode.A0B || !C24750yX.areEqual(this.A0W, bizAppConfigNode.A0W) || this.A0C != bizAppConfigNode.A0C || this.A0h != bizAppConfigNode.A0h || !C24750yX.areEqual(this.A0G, bizAppConfigNode.A0G) || !C24750yX.areEqual(this.A0H, bizAppConfigNode.A0H) || !C24750yX.areEqual(A01(), bizAppConfigNode.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A04(this.A0H, C2N6.A04(this.A0G, C2N6.A02((C2N6.A04(this.A0W, C2N6.A01(C2N6.A04(this.A0F, C2N6.A01(C2N6.A01(C2N6.A04(this.A0V, C2N6.A04(this.A0U, C2N6.A01(C2N6.A01(C2N6.A04(this.A0T, C2N6.A04(this.A0E, C2N6.A04(this.A0S, C2N6.A04(this.A0R, C2N6.A04(this.A0Q, C2N6.A01(C2N6.A04(this.A0P, C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A01(C2N6.A01(C2N6.A01(C2N6.A01(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A01(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A0J, C2N6.A04(A00(), C2N6.A03(this.A0I))) * 31) + this.A00, this.A0Z), this.A0a), this.A0b), this.A0c), this.A0d), this.A01), this.A0e), this.A0f), this.A0g), this.A02), this.A03), this.A04), this.A05))))))), this.A06)))))), this.A07), this.A08))), this.A09), this.A0A)), this.A0B)) * 31) + AbstractC165647oU.A08(this.A0C), this.A0h))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93764aE.A0o(parcel, this.A0I);
        C18P.A0w(parcel, this.A0D, i);
        C18P.A10(parcel, this.A0J);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeInt(this.A0c ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0f ? 1 : 0);
        parcel.writeInt(this.A0g ? 1 : 0);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A03);
        parcel.writeLong(this.A04);
        parcel.writeLong(this.A05);
        C18P.A10(parcel, this.A0K);
        C18P.A10(parcel, this.A0L);
        C18P.A10(parcel, this.A0M);
        C18P.A10(parcel, this.A0N);
        C18P.A10(parcel, this.A0O);
        C18P.A10(parcel, this.A0P);
        parcel.writeLong(this.A06);
        C18P.A10(parcel, this.A0Q);
        C18P.A10(parcel, this.A0R);
        C18P.A10(parcel, this.A0S);
        C18P.A0w(parcel, this.A0E, i);
        C18P.A10(parcel, this.A0T);
        parcel.writeLong(this.A07);
        parcel.writeLong(this.A08);
        parcel.writeString(this.A0U);
        parcel.writeString(this.A0V);
        parcel.writeLong(this.A09);
        parcel.writeLong(this.A0A);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0F);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeLong(this.A0B);
        C18P.A10(parcel, this.A0W);
        C18P.A0x(parcel, this.A0C);
        parcel.writeInt(this.A0h ? 1 : 0);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0G);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        ImmutableList immutableList = this.A0H;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A0X);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0Y);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
