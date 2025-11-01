package p000X;

import android.database.Cursor;
import android.net.Uri;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.games.pushnotification.model.GamesPushNotificationSettings;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.model.threads.BookingRequestDetail;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadLabel;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.MontageThreadPreview;
import com.facebook.messaging.model.threads.NewFriendBumpThreadData;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ProfessionalMetadata;
import com.facebook.messaging.model.threads.ProfileSellingInvoice;
import com.facebook.messaging.model.threads.RelatedPageThreadData;
import com.facebook.messaging.model.threads.ThreadBookingRequests;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadMediaPreview;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.messaging.model.threads.ads.AdContextMediaAttachmentData;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerDataModel;
import com.facebook.proxygen.TraceFieldType;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.4nY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100954nY {
    public static final String[] A16;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public int A0S;
    public int A0T;
    public int A0U;
    public int A0V;
    public int A0W;
    public int A0X;
    public int A0Y;
    public int A0Z;
    public int A0a;
    public int A0b;
    public int A0c;
    public int A0d;
    public int A0e;
    public int A0f;
    public int A0g;
    public int A0h;
    public int A0i;
    public int A0j;
    public int A0k;
    public int A0l;
    public int A0m;
    public int A0n;
    public int A0o;
    public int A0p;
    public int A0q;
    public FbUserSession A0r;
    public C37991kY A0s;
    public C0M4 A0t;
    public C0M4 A0u;
    public C0M4 A0v;
    public C0M4 A0w;
    public C0M4 A0x;
    public C0M4 A0y;
    public C100834nM A0z;
    public Fv4 A10;
    public C100784nH A11;
    public C100824nL A12;
    public C7XU A13;
    public C100814nK A14;
    public C100904nT A15;

    static {
        String[] strArr = new String[55];
        System.arraycopy(new String[]{"name", "pic_hash", "pic", "missed_call_status", "custom_like_emoji", "custom_like_avatar_sticker_ikid", "outgoing_message_lifetime", "custom_nicknames", "last_message_id_if_sponsored", "group_chat_rank", "rtc_call_info", "rtc_room_info", "last_message_commerce_message_type", "is_thread_queue_enabled", "media_preview", "booking_requests", "last_call_ms", "last_sponsored_message_call_to_action", "last_message_admin_text_type", "marketplace_data", "new_friend_bump_data", "montage_thread_key", "inbox_to_montage_preview_message_id", "inbox_to_montage_preview_attachments", "inbox_to_montage_preview_text", "inbox_to_montage_preview_sticker_id", "inbox_to_montage_latest_message_timestamp_ms"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"inbox_to_montage_thread_read_watermark_timestamp_ms", "inbox_to_montage_sender", "optimistic_group_state", "ad_context_data", "games_push_notification_settings", "animated_thread_activity_banner", "last_message_breadcrumb_type", "last_message_breadcrumb_cta", "group_thread_subtype", "is_page_follow_up", "last_message_id", "ads_qp_update_data", "related_page_thread_data", "has_non_admin_message", "ad_client_token", "message_suggestion", "unbounded_unsend_limit_sec", "is_ignored_by_viewer", "is_viewer_allowed_to_add_members", "parent_thread_key", "last_missed_call_timestamp_ms", "is_last_missed_call_video", "last_missed_call_participant_ids", "community_chat_flags", "community_chat_direct_invite_permission", "is_viewer_thread_creator", "professional_metadata"}, 0, strArr, 27, 27);
        System.arraycopy(new String[]{"is_ai_agent_active"}, 0, strArr, 54, 1);
        A16 = strArr;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:97:0x02a4. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(JTL jtl, C2MQ c2mq) {
        EnumC50882Mq enumC50882Mq;
        ThreadRtcCallInfoData threadRtcCallInfoData;
        String strA00;
        MarketplaceThreadData marketplaceThreadData;
        NewFriendBumpThreadData newFriendBumpThreadData;
        C2U3 c2u3;
        AdContextData adContextData;
        ImmutableSet immutableSetBuild;
        ImmutableList immutableListA02;
        int i;
        ImmutableList immutableListM410of;
        ImmutableList immutableListA022;
        ThreadBookingRequests threadBookingRequests;
        long jA0A;
        Long lValueOf;
        String strA0K;
        FL4 fl4;
        Cursor cursor = jtl.A01;
        int i2 = this.A0g;
        if (!cursor.isNull(i2)) {
            c2mq.A1s = cursor.getString(i2);
        }
        int i3 = this.A0m;
        if (!cursor.isNull(i3)) {
            String string = cursor.getString(i3);
            if (Platform.stringIsNullOrEmpty(string)) {
                string = null;
            }
            c2mq.A1v = string;
        }
        int i4 = this.A0l;
        if (!cursor.isNull(i4)) {
            String string2 = cursor.getString(i4);
            Preconditions.checkNotNull(string2);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(string2);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c2mq.A0S = uriA04;
        }
        int i5 = this.A0W;
        if (!cursor.isNull(i5)) {
            String string3 = cursor.getString(i5);
            C7XU c7xu = this.A13;
            ThreadMediaPreview threadMediaPreview = null;
            if (!AbstractC29281Ij.A0A(string3)) {
                AbstractC38141kx abstractC38141kxA01 = c7xu.A00.A01(string3);
                AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA01.A0G("type");
                AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA01.A0G("thumbnail_uri");
                Preconditions.checkNotNull(abstractC38141kxA0G);
                FL4 fl4ValueOf = FL4.valueOf(abstractC38141kxA0G.A0K());
                if (abstractC38141kxA0G2 != null && (strA0K = abstractC38141kxA0G2.A0K()) != null) {
                    try {
                        Uri uriA042 = C0C4.A04(strA0K);
                        if (uriA042 != null) {
                            switch (fl4ValueOf.ordinal()) {
                                case 0:
                                    fl4 = FL4.A05;
                                    threadMediaPreview = new ThreadMediaPreview();
                                    threadMediaPreview.A01 = fl4;
                                    threadMediaPreview.A00 = uriA042;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    break;
                                case 1:
                                    fl4 = FL4.A08;
                                    threadMediaPreview = new ThreadMediaPreview();
                                    threadMediaPreview.A01 = fl4;
                                    threadMediaPreview.A00 = uriA042;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    break;
                                case 6:
                                    fl4 = FL4.A06;
                                    threadMediaPreview = new ThreadMediaPreview();
                                    threadMediaPreview.A01 = fl4;
                                    threadMediaPreview.A00 = uriA042;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    break;
                                default:
                                    throw new IllegalStateException();
                            }
                        }
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                }
            }
            c2mq.A0w = threadMediaPreview;
        }
        int i6 = cursor.getInt(this.A0Y);
        EnumC50882Mq[] enumC50882MqArr = EnumC50882Mq.A00;
        int length = enumC50882MqArr.length;
        int i7 = 0;
        while (true) {
            if (i7 < length) {
                enumC50882Mq = enumC50882MqArr[i7];
                if (enumC50882Mq.value != i6) {
                    i7++;
                }
            } else {
                enumC50882Mq = EnumC50882Mq.A03;
            }
        }
        c2mq.A09(enumC50882Mq);
        String string4 = cursor.getString(this.A08);
        int i8 = this.A09;
        String string5 = cursor.isNull(i8) ? null : cursor.getString(i8);
        NicknamesMap nicknamesMap = new NicknamesMap();
        if ("{}".equals(string5)) {
            string5 = null;
        }
        nicknamesMap.A01 = string5;
        c2mq.A07(new ThreadCustomization(nicknamesMap, cursor.getString(this.A07), string4));
        c2mq.A0F = cursor.getInt(this.A0j);
        int i9 = this.A0R;
        c2mq.A1q = cursor.isNull(i9) ? null : cursor.getString(i9);
        c2mq.A00 = cursor.getFloat(this.A0B);
        C100814nK c100814nK = this.A14;
        String string6 = cursor.getString(this.A0p);
        Long lValueOf2 = null;
        if (string6 == null) {
            threadRtcCallInfoData = null;
        } else {
            AbstractC38141kx abstractC38141kxA012 = c100814nK.A00.A01(string6);
            AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA012.A0G("last_update_timestamp");
            String strA0p = abstractC38141kxA012.A0G("call_state") != null ? AbstractC93744aC.A0p(abstractC38141kxA012, "call_state") : null;
            String str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            if (strA0p != null) {
                switch (strA0p.hashCode()) {
                    case -1164782942:
                        strA00 = C18M.A00(40);
                        if (strA0p.equals(strA00)) {
                            str = strA00;
                            break;
                        }
                        break;
                    case -221104551:
                        strA00 = C18M.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                        if (strA0p.equals(strA00)) {
                        }
                        break;
                    case 298203776:
                        strA00 = AbstractC76793hO.A00(321);
                        if (strA0p.equals(strA00)) {
                        }
                        break;
                    case 703640679:
                        strA00 = C18M.A00(126);
                        if (strA0p.equals(strA00)) {
                        }
                        break;
                    case 1987305342:
                        strA00 = C18M.A00(39);
                        if (strA0p.equals(strA00)) {
                        }
                        break;
                }
            }
            String strA0p2 = abstractC38141kxA012.A0G("server_info") != null ? AbstractC93744aC.A0p(abstractC38141kxA012, "server_info") : null;
            String strA0p3 = abstractC38141kxA012.A0G("initiator_id") != null ? AbstractC93744aC.A0p(abstractC38141kxA012, "initiator_id") : null;
            if (abstractC38141kxA012.A0G("will_expand_to_new_thread") != null) {
                boolean z = abstractC38141kxA012.A0G("will_expand_to_new_thread").A0S();
                if (abstractC38141kxA0G3 != null && abstractC38141kxA0G3.A0b()) {
                    lValueOf2 = Long.valueOf(abstractC38141kxA0G3.A0B());
                }
                threadRtcCallInfoData = new ThreadRtcCallInfoData(lValueOf2, str, strA0p3, strA0p2, z);
            }
        }
        Preconditions.checkNotNull(threadRtcCallInfoData);
        c2mq.A08(threadRtcCallInfoData);
        int i10 = this.A0P;
        c2mq.A1o = cursor.isNull(i10) ? null : cursor.getString(i10);
        int i11 = cursor.getInt(this.A0I);
        TriState triStateFromDbValue = i11 == 0 ? TriState.UNSET : TriState.fromDbValue(i11);
        c2mq.A0V = triStateFromDbValue;
        C2N6.A07(triStateFromDbValue, "isThreadQueueEnabled");
        C2MQ.A00(c2mq, "isThreadQueueEnabled");
        int i12 = this.A04;
        if (!cursor.isNull(i12)) {
            C100824nL c100824nL = this.A12;
            String string7 = cursor.getString(i12);
            Preconditions.checkNotNull(string7);
            if (string7 == null || "{}".equals(string7)) {
                threadBookingRequests = null;
            } else {
                C4n5 c4n5 = c100824nL.A00;
                AbstractC38141kx abstractC38141kxA013 = c4n5.A01(string7);
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                ImmutableList immutableList = ThreadBookingRequests.A04;
                int size = immutableList.size();
                for (int i13 = 0; i13 < size; i13++) {
                    E e = immutableList.get(i13);
                    String string8 = e.toString();
                    Locale locale = Locale.US;
                    String strA0Z = AbstractC10760Rg.A0Z(string8.toLowerCase(locale), "_booking_request_count");
                    AnonymousClass001.A1E(e, mapA0w2, (abstractC38141kxA013.A0G(strA0Z) == null || abstractC38141kxA013.A0I() == EnumC56012eo.NULL || (lValueOf = Long.valueOf(abstractC38141kxA013.A0G(strA0Z).A0A())) == null) ? 0 : lValueOf.intValue());
                    String strA002 = C100824nL.A00(abstractC38141kxA013, AbstractC10760Rg.A0Z(e.toString().toLowerCase(locale), "_booking_request_detail"));
                    if (strA002 != null && !"{}".equals(strA002)) {
                        AbstractC38141kx abstractC38141kxA014 = c4n5.A01(strA002);
                        if (abstractC38141kxA014.A0G("start_time_sec") == null || abstractC38141kxA014.A0I() == EnumC56012eo.NULL) {
                            jA0A = 0;
                            String strA003 = C100824nL.A00(abstractC38141kxA014, TraceFieldType.RequestID);
                            String strA004 = C100824nL.A00(abstractC38141kxA014, AnonymousClass000.A00(80));
                            EnumC40011Iya enumC40011Iya = (EnumC40011Iya) EnumHelper.A00(C100824nL.A00(abstractC38141kxA014, "booking_status"), EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            String strA005 = C100824nL.A00(abstractC38141kxA014, "localized_booking_status");
                            String strA006 = C100824nL.A00(abstractC38141kxA014, "page_name");
                            String strA007 = C100824nL.A00(abstractC38141kxA014, "page_id");
                            String strA008 = C100824nL.A00(abstractC38141kxA014, "localized_price");
                            String strA009 = C100824nL.A00(abstractC38141kxA014, "profile_pic_url");
                            String strA0010 = C100824nL.A00(abstractC38141kxA014, "user_id");
                            String strA0011 = C100824nL.A00(abstractC38141kxA014, "user_name");
                            BookingRequestDetail bookingRequestDetail = new BookingRequestDetail();
                            bookingRequestDetail.A07 = strA003;
                            bookingRequestDetail.A08 = strA004;
                            bookingRequestDetail.A01 = enumC40011Iya;
                            bookingRequestDetail.A02 = strA005;
                            bookingRequestDetail.A00 = jA0A;
                            bookingRequestDetail.A05 = strA006;
                            bookingRequestDetail.A04 = strA007;
                            bookingRequestDetail.A03 = strA008;
                            bookingRequestDetail.A06 = strA009;
                            bookingRequestDetail.A09 = strA0010;
                            bookingRequestDetail.A0A = strA0011;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            mapA0w.put(e, bookingRequestDetail);
                        } else {
                            jA0A = abstractC38141kxA014.A0G("start_time_sec").A0A();
                            if (Long.valueOf(jA0A) == null) {
                            }
                            String strA0032 = C100824nL.A00(abstractC38141kxA014, TraceFieldType.RequestID);
                            String strA0042 = C100824nL.A00(abstractC38141kxA014, AnonymousClass000.A00(80));
                            EnumC40011Iya enumC40011Iya2 = (EnumC40011Iya) EnumHelper.A00(C100824nL.A00(abstractC38141kxA014, "booking_status"), EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            String strA0052 = C100824nL.A00(abstractC38141kxA014, "localized_booking_status");
                            String strA0062 = C100824nL.A00(abstractC38141kxA014, "page_name");
                            String strA0072 = C100824nL.A00(abstractC38141kxA014, "page_id");
                            String strA0082 = C100824nL.A00(abstractC38141kxA014, "localized_price");
                            String strA0092 = C100824nL.A00(abstractC38141kxA014, "profile_pic_url");
                            String strA00102 = C100824nL.A00(abstractC38141kxA014, "user_id");
                            String strA00112 = C100824nL.A00(abstractC38141kxA014, "user_name");
                            BookingRequestDetail bookingRequestDetail2 = new BookingRequestDetail();
                            bookingRequestDetail2.A07 = strA0032;
                            bookingRequestDetail2.A08 = strA0042;
                            bookingRequestDetail2.A01 = enumC40011Iya2;
                            bookingRequestDetail2.A02 = strA0052;
                            bookingRequestDetail2.A00 = jA0A;
                            bookingRequestDetail2.A05 = strA0062;
                            bookingRequestDetail2.A04 = strA0072;
                            bookingRequestDetail2.A03 = strA0082;
                            bookingRequestDetail2.A06 = strA0092;
                            bookingRequestDetail2.A09 = strA00102;
                            bookingRequestDetail2.A0A = strA00112;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            mapA0w.put(e, bookingRequestDetail2);
                        }
                    }
                }
                threadBookingRequests = new ThreadBookingRequests(C100824nL.A00(abstractC38141kxA013, "page_id"), C100824nL.A00(abstractC38141kxA013, "page_name"), mapA0w2, mapA0w);
            }
            c2mq.A0t = threadBookingRequests;
        }
        int i14 = this.A0L;
        if (!cursor.isNull(i14)) {
            c2mq.A09 = cursor.getLong(i14);
        }
        String string9 = cursor.getString(this.A0M);
        if (string9 != null) {
            c2mq.A0I(GraphQLStringDefUtil.A00().AVe("GraphQLExtensibleMessageAdminTextType", string9));
        }
        int i15 = this.A0U;
        if (!cursor.isNull(i15) && (immutableListA022 = AbstractC34427GQy.A02(cursor.getString(i15))) != null && !immutableListA022.isEmpty()) {
            c2mq.A0X = (CallToAction) immutableListA022.get(0);
        }
        C100784nH c100784nH = this.A11;
        String string10 = cursor.getString(this.A0V);
        if (string10 == null || string10.equals("")) {
            marketplaceThreadData = null;
        } else {
            C0M4 c0m4 = c100784nH.A00;
            AbstractC38141kx abstractC38141kxA00 = C4n5.A00(c0m4, string10);
            ProfileSellingInvoice profileSellingInvoice = null;
            MarketplaceThreadUserData marketplaceThreadUserDataA00 = C100784nH.A00(c100784nH, AbstractC93744aC.A0q(abstractC38141kxA00, "buyer", null));
            MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadUserDataA00 != null ? marketplaceThreadUserDataA00 : null;
            MarketplaceThreadUserData marketplaceThreadUserDataA002 = C100784nH.A00(c100784nH, AbstractC93744aC.A0q(abstractC38141kxA00, "seller", null));
            MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadUserDataA002 != null ? marketplaceThreadUserDataA002 : null;
            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA00, "attached_invoice", null);
            String strAVe = null;
            if (strA0q != null && !strA0q.equals("")) {
                AbstractC38141kx abstractC38141kxA002 = C4n5.A00(c0m4, strA0q);
                String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA002, "id", null);
                String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA002, "invoice_status", null);
                if (strA0q3 != null && !AbstractC93744aC.A0q(abstractC38141kxA002, "invoice_status", null).equals("")) {
                    strAVe = GraphQLStringDefUtil.A00().AVe("GraphQLPaymentInvoiceStatusEnum", strA0q3);
                }
                profileSellingInvoice = new ProfileSellingInvoice();
                profileSellingInvoice.A00 = strA0q2;
                profileSellingInvoice.A01 = strAVe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA00, "for_sale_item_id", null);
            boolean zA1T = AbstractC93744aC.A1T(abstractC38141kxA00, "is_from_marketplace", false);
            String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA00, "conversation_id", null);
            boolean zA1T2 = AbstractC93744aC.A1T(abstractC38141kxA00, "is_seller_profile", false);
            boolean zA1T3 = AbstractC93744aC.A1T(abstractC38141kxA00, "is_seller_page", false);
            boolean zA1T4 = AbstractC93744aC.A1T(abstractC38141kxA00, "can_report", false);
            boolean zA1T5 = AbstractC93744aC.A1T(abstractC38141kxA00, "is_mark_as_paid_enabled", false);
            String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA00, "seller_added_labels", null);
            if (AbstractC29281Ij.A0A(strA0q6) || strA0q6.equals("[]")) {
                immutableListM410of = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = C4n5.A00(c0m4, strA0q6).iterator();
                while (it.hasNext()) {
                    AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
                    String strA0q7 = AbstractC93744aC.A0q(abstractC38141kx, "label_string", null);
                    String strA0q8 = AbstractC93744aC.A0q(abstractC38141kx, "label_type", null);
                    if (!AbstractC29281Ij.A0A(strA0q7) && !AbstractC29281Ij.A0A(strA0q8)) {
                        String strAVe2 = GraphQLStringDefUtil.A00().AVe("GraphQLMarketplaceThreadLabelType", strA0q8);
                        if (strAVe2 == null) {
                            strAVe2 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                        }
                        C2N6.A07(strA0q7, "labelString");
                        MarketplaceThreadLabel marketplaceThreadLabel = new MarketplaceThreadLabel();
                        C2N6.A07(strA0q7, "labelString");
                        marketplaceThreadLabel.A00 = strA0q7;
                        marketplaceThreadLabel.A01 = strAVe2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) marketplaceThreadLabel);
                    }
                }
                immutableListM410of = builder.build();
            }
            boolean zA1T6 = AbstractC93744aC.A1T(abstractC38141kxA00, "should_enable_p2p_for_thread", false);
            boolean zA1T7 = AbstractC93744aC.A1T(abstractC38141kxA00, "is_thread_rtc_eligible", false);
            boolean zA1T8 = AbstractC93744aC.A1T(abstractC38141kxA00, "is_seller_rtc_eligible", false);
            boolean zA1T9 = AbstractC93744aC.A1T(abstractC38141kxA00, "is_buyer_rtc_eligible", false);
            marketplaceThreadData = new MarketplaceThreadData();
            marketplaceThreadData.A02 = profileSellingInvoice;
            marketplaceThreadData.A00 = marketplaceThreadUserData;
            marketplaceThreadData.A06 = zA1T4;
            marketplaceThreadData.A04 = strA0q5;
            marketplaceThreadData.A05 = strA0q4;
            marketplaceThreadData.A07 = zA1T9;
            marketplaceThreadData.A08 = zA1T;
            marketplaceThreadData.A09 = zA1T5;
            marketplaceThreadData.A0A = zA1T3;
            marketplaceThreadData.A0B = zA1T2;
            marketplaceThreadData.A0C = zA1T8;
            marketplaceThreadData.A0D = zA1T7;
            marketplaceThreadData.A01 = marketplaceThreadUserData2;
            marketplaceThreadData.A03 = immutableListM410of;
            marketplaceThreadData.A0E = zA1T6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c2mq.A0l = marketplaceThreadData;
        C205669pI c205669pI = (C205669pI) this.A0v.get();
        String string11 = cursor.getString(this.A0h);
        if (string11 == null || string11.equals("")) {
            newFriendBumpThreadData = null;
        } else {
            AbstractC38141kx abstractC38141kxA003 = C4n5.A00(c205669pI.A00, string11);
            AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA003.A0G("expiration_timestamp");
            long jA03 = abstractC38141kxA0G4 != null ? C0FA.A03(abstractC38141kxA0G4, 0L) : 0L;
            AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA003.A0G("has_seen");
            boolean zA0L = abstractC38141kxA0G5 != null ? C0FA.A0L(abstractC38141kxA0G5, false) : false;
            newFriendBumpThreadData = new NewFriendBumpThreadData();
            newFriendBumpThreadData.A00 = jA03;
            newFriendBumpThreadData.A01 = zA0L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c2mq.A0n = newFriendBumpThreadData;
        int i16 = this.A0f;
        ThreadKey threadKeyA0Q = !cursor.isNull(i16) ? ThreadKey.A0Q(cursor.getString(i16), true) : null;
        c2mq.A0f = threadKeyA0Q;
        if (threadKeyA0Q != null && (i = this.A0b) >= 0 && !cursor.isNull(i)) {
            long j = cursor.getLong(this.A0Z);
            String string12 = cursor.getString(this.A0b);
            Preconditions.checkNotNull(string12);
            ParticipantInfo participantInfoA0I = AbstractC93764aE.A0I(cursor, (C100664n4) this.A0x.get(), this.A0c);
            Preconditions.checkNotNull(participantInfoA0I);
            ImmutableList immutableListA03 = ((C100674n6) this.A0t.get()).A03(cursor.getString(this.A0a), string12);
            C2A9 c2a9 = C2A9.A0N;
            Integer numA00 = AbstractC33158Fkv.A00(c2a9);
            Preconditions.checkNotNull(numA00);
            C24750yX.A0G(numA00, 1);
            if (string12 == null) {
                throw AnonymousClass001.A0P("messageId cannot be null");
            }
            int iIntValue = numA00.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 2) {
                    c2a9 = C2A9.A0A;
                } else if (iIntValue == 1) {
                    c2a9 = C2A9.A0M;
                } else {
                    if (iIntValue != 3) {
                        throw C18N.A16();
                    }
                    c2a9 = C2A9.A06;
                }
            }
            if (participantInfoA0I == null) {
                throw AnonymousClass001.A0P("senderInfo cannot be null");
            }
            c2mq.A0m = new MontageThreadPreview(immutableListA03.isEmpty() ? null : (Attachment) immutableListA03.get(0), c2a9, participantInfoA0I, null, null, string12, cursor.getString(this.A0d), cursor.getString(this.A0e), j);
        }
        int i17 = cursor.getInt(this.A0i);
        C2U3[] c2u3Arr = C2U3.A00;
        int length2 = c2u3Arr.length;
        int i18 = 0;
        while (true) {
            if (i18 < length2) {
                c2u3 = c2u3Arr[i18];
                if (c2u3.dbValue != i17) {
                    i18++;
                }
            } else {
                c2u3 = C2U3.A04;
            }
        }
        c2mq.A06(c2u3);
        C100834nM c100834nM = this.A0z;
        String string13 = cursor.getString(this.A01);
        if (AbstractC29281Ij.A0A(string13) || string13.equals("{}")) {
            adContextData = null;
        } else {
            AbstractC38141kx abstractC38141kxA004 = C4n5.A00(c100834nM.A00, string13);
            GD8 gd8 = new GD8();
            AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA004.A0G("ad_id");
            AbstractC38141kx abstractC38141kxA0G7 = abstractC38141kxA004.A0G("picture_url");
            AbstractC38141kx abstractC38141kxA0G8 = abstractC38141kxA004.A0G("subtitle");
            AbstractC38141kx abstractC38141kxA0G9 = abstractC38141kxA004.A0G("title");
            AbstractC38141kx abstractC38141kxA0G10 = abstractC38141kxA004.A0G("bad_ad_warning_status");
            int iA06 = abstractC38141kxA0G10 != null ? abstractC38141kxA0G10.A06() : 0;
            AbstractC38141kx abstractC38141kxA0G11 = abstractC38141kxA004.A0G("display_phone_number");
            AbstractC38141kx abstractC38141kxA0G12 = abstractC38141kxA004.A0G("call_phone_number");
            AbstractC38141kx abstractC38141kxA0G13 = abstractC38141kxA004.A0G("product_info");
            AbstractC38141kx abstractC38141kxA0G14 = abstractC38141kxA004.A0G("ad_context_media_attachments");
            gd8.A03 = abstractC38141kxA0G6 != null ? abstractC38141kxA0G6.A0L() : null;
            gd8.A01(abstractC38141kxA0G7 != null ? abstractC38141kxA0G7.A0L() : null);
            gd8.A08 = abstractC38141kxA0G8 != null ? abstractC38141kxA0G8.A0L() : null;
            gd8.A09 = abstractC38141kxA0G9 != null ? abstractC38141kxA0G9.A0L() : null;
            gd8.A00(C0RG.A00(6)[iA06]);
            gd8.A0D = AbstractC93744aC.A1T(abstractC38141kxA004, "pma_banner", false);
            gd8.A0E = AbstractC93744aC.A1T(abstractC38141kxA004, "should_show_banner_for_user", false);
            gd8.A0C = AbstractC93744aC.A1T(abstractC38141kxA004, "should_show_banner_for_mbs_thread", false);
            gd8.A0B = AbstractC93744aC.A1T(abstractC38141kxA004, "is_non_zero_ctx_result_available", false);
            gd8.A06 = abstractC38141kxA0G11 != null ? abstractC38141kxA0G11.A0L() : null;
            gd8.A05 = abstractC38141kxA0G12 != null ? abstractC38141kxA0G12.A0L() : null;
            gd8.A07 = abstractC38141kxA0G13 != null ? abstractC38141kxA0G13.A0L() : null;
            if (abstractC38141kxA0G14 != null) {
                ImmutableList.Builder builder2 = ImmutableList.builder();
                Iterator it2 = abstractC38141kxA0G14.iterator();
                while (it2.hasNext()) {
                    AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) it2.next();
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    String strA0q9 = AbstractC93744aC.A0q(abstractC38141kx2, "media_url", null);
                    String strA0q10 = AbstractC93744aC.A0q(abstractC38141kx2, "media_type", null);
                    if (strA0q10 == null) {
                        strA0q10 = "PHOTO";
                    }
                    builder2.add((Object) new AdContextMediaAttachmentData(strA0q10, strA0q9, AbstractC93764aE.A0e(ECE.A00(526), hashSetA0x, hashSetA0x)));
                }
                ImmutableList immutableListBuild = builder2.build();
                gd8.A01 = immutableListBuild;
                C2N6.A07(immutableListBuild, ECE.A00(416));
            }
            adContextData = new AdContextData(gd8);
        }
        c2mq.A0z = adContextData;
        int i19 = this.A02;
        if (!cursor.isNull(i19)) {
            Fv4 fv4 = this.A10;
            String string14 = cursor.getString(i19);
            if (!AbstractC29281Ij.A0A(string14) && !string14.equals("{}")) {
                AbstractC38141kx abstractC38141kxA005 = C4n5.A00(fv4.A00, string14);
                AbstractC38141kx abstractC38141kxA0G15 = abstractC38141kxA005.A0G("is_eligible");
                AbstractC38141kx abstractC38141kxA0G16 = abstractC38141kxA005.A0G("currency_code");
                AbstractC38141kx abstractC38141kxA0G17 = abstractC38141kxA005.A0G("currency_amount");
                AbstractC38141kx abstractC38141kxA0G18 = abstractC38141kxA005.A0G("conversion_type");
                AbstractC38141kx abstractC38141kxA0G19 = abstractC38141kxA005.A0G("timestamp");
                AbstractC38141kx abstractC38141kxA0G20 = abstractC38141kxA005.A0G("page_reply");
                AbstractC38141kx abstractC38141kxA0G21 = abstractC38141kxA005.A0G("icebreaker_key");
                AbstractC38141kx abstractC38141kxA0G22 = abstractC38141kxA005.A0G("icebreaker_message");
                AbstractC38141kx abstractC38141kxA0G23 = abstractC38141kxA005.A0G("upsell_title");
                AbstractC38141kx abstractC38141kxA0G24 = abstractC38141kxA005.A0G("upsell_description");
                AbstractC38141kx abstractC38141kxA0G25 = abstractC38141kxA005.A0G("upsell_primary_button_text");
                AbstractC38141kx abstractC38141kxA0G26 = abstractC38141kxA005.A0G("upsell_secondary_button_text");
                AbstractC38141kx abstractC38141kxA0G27 = abstractC38141kxA005.A0G("upsell_primary_button_uri");
                AbstractC38141kx abstractC38141kxA0G28 = abstractC38141kxA005.A0G("trigger_id");
                G63 g63 = new G63();
                if (abstractC38141kxA0G18 != null) {
                    String strA0L = abstractC38141kxA0G18.A0L();
                    g63.A02 = strA0L;
                    C2N6.A07(strA0L, ECE.A00(474));
                }
                if (abstractC38141kxA0G16 != null) {
                    String strA0L2 = abstractC38141kxA0G16.A0L();
                    g63.A03 = strA0L2;
                    C2N6.A07(strA0L2, "currencyCode");
                }
                if (abstractC38141kxA0G17 != null) {
                    g63.A00 = abstractC38141kxA0G17.A05();
                }
                if (abstractC38141kxA0G15 != null) {
                    g63.A0F = abstractC38141kxA0G15.A0S();
                }
                if (abstractC38141kxA0G19 != null) {
                    g63.A01 = abstractC38141kxA0G19.A0A();
                }
                if (abstractC38141kxA0G20 != null) {
                    g63.A06 = abstractC38141kxA0G20.A0K();
                }
                if (abstractC38141kxA0G21 != null) {
                    g63.A04 = abstractC38141kxA0G21.A0K();
                }
                if (abstractC38141kxA0G22 != null) {
                    g63.A05 = abstractC38141kxA0G22.A0K();
                }
                if (abstractC38141kxA0G23 != null) {
                    g63.A0E = abstractC38141kxA0G23.A0K();
                }
                if (abstractC38141kxA0G24 != null) {
                    g63.A0A = abstractC38141kxA0G24.A0K();
                }
                if (abstractC38141kxA0G25 != null) {
                    g63.A0B = abstractC38141kxA0G25.A0K();
                }
                if (abstractC38141kxA0G26 != null) {
                    g63.A0D = abstractC38141kxA0G26.A0K();
                }
                if (abstractC38141kxA0G27 != null) {
                    g63.A0C = abstractC38141kxA0G27.A0K();
                }
                if (abstractC38141kxA0G28 != null) {
                    g63.A09 = abstractC38141kxA0G28.A0K();
                }
                c2mq.A0j = new AdsConversionsQPData(g63);
            }
        }
        int i20 = this.A0A;
        if (!cursor.isNull(i20)) {
            C100904nT c100904nT = this.A15;
            String string15 = cursor.getString(i20);
            GamesPushNotificationSettings gamesPushNotificationSettings = null;
            if (string15 != null) {
                try {
                    gamesPushNotificationSettings = (GamesPushNotificationSettings) ((C47P) C273418w.A0D(c100904nT.A01)).A0N(new AbstractC64452vz<GamesPushNotificationSettings>() { // from class: X.7ME
                    }, string15);
                } catch (IOException unused3) {
                    C273418w.A06(c100904nT.A00).DBI("GamesPushNotificationSettingSerializer", "Failed to deserialize InstantGameChannel");
                }
            }
            c2mq.A0a = gamesPushNotificationSettings;
        }
        int i21 = this.A03;
        if (!cursor.isNull(i21)) {
            try {
                C37991kY c37991kY = this.A0s;
                String string16 = cursor.getString(i21);
                Preconditions.checkNotNull(string16);
                c2mq.A12 = (AnimatedThreadActivityBannerDataModel) c37991kY.A0S(string16, AnimatedThreadActivityBannerDataModel.class);
            } catch (Exception e2) {
                C18960nH.A0Q("InboxIterationResultBuilder", e2, "Failed to deserialize Animated Thread Banner");
            }
        }
        int i22 = this.A0O;
        String string17 = cursor.getString(i22);
        if (!cursor.isNull(i22) && string17 != null) {
            c2mq.A0J(GraphQLStringDefUtil.A00().AVe("GraphQLMessengerXMAGroupingType", string17));
        }
        int i23 = this.A0N;
        if (!cursor.isNull(i23) && (immutableListA02 = AbstractC34427GQy.A02(cursor.getString(i23))) != null && !immutableListA02.isEmpty()) {
            c2mq.A0W = (CallToAction) immutableListA02.get(0);
        }
        int i24 = this.A0C;
        if (!cursor.isNull(i24)) {
            String string18 = cursor.getString(i24);
            Preconditions.checkNotNull(string18);
            c2mq.A0U = (EnumC52332Tp) EnumHelper.A00(string18, EnumC52332Tp.A0E);
        }
        c2mq.A2T = AbstractC93764aE.A1H(cursor, this.A0H);
        int i25 = this.A0Q;
        c2mq.A1p = cursor.isNull(i25) ? null : cursor.getString(i25);
        int i26 = this.A0o;
        if (!cursor.isNull(i26)) {
            try {
                C37991kY c37991kY2 = this.A0s;
                String string19 = cursor.getString(i26);
                Preconditions.checkNotNull(string19);
                c2mq.A0s = (RelatedPageThreadData) c37991kY2.A0S(string19, RelatedPageThreadData.class);
            } catch (IOException e3) {
                C18960nH.A0Q("InboxIterationResultBuilder", e3, "Failed to deserialize Related Page Thread Data");
            }
        }
        c2mq.A2D = AbstractC93764aE.A1H(cursor, this.A0D);
        int i27 = this.A00;
        c2mq.A1f = cursor.isNull(i27) ? null : cursor.getString(i27);
        c2mq.A03 = cursor.getInt(this.A0q);
        int i28 = this.A0X;
        if (!cursor.isNull(i28)) {
            try {
                C37991kY c37991kY3 = this.A0s;
                String string20 = cursor.getString(i28);
                Preconditions.checkNotNull(string20);
                c2mq.A0b = (MessageSuggestedReply) c37991kY3.A0S(string20, MessageSuggestedReply.class);
            } catch (IOException e4) {
                C18960nH.A0Q("InboxIterationResultBuilder", e4, "Failed to deserialize Message Suggested Reply");
            }
        }
        int i29 = this.A0k;
        if (!cursor.isNull(i29)) {
            c2mq.A0g = ThreadKey.A0Q(cursor.getString(i29), true);
        }
        C7XT c7xt = (C7XT) this.A0u.get();
        String string21 = cursor.getString(this.A06);
        if (string21 == null) {
            immutableSetBuild = RegularImmutableSet.A05;
        } else {
            C1F6 c1f6 = new C1F6();
            try {
                JSONArray jSONArray = new JSONArray(string21);
                for (int i30 = 0; i30 < jSONArray.length(); i30++) {
                    c1f6.A08(EnumC22728AqY.valueOf(jSONArray.getString(i30)));
                }
            } catch (JSONException e5) {
                e5.printStackTrace();
                C18N.A0I(c7xt.A00).DBI("DbCommunityChatFlagsSerialization", AbstractC93744aC.A0u("deserializcommunitychatflags: Exception while parsing JSON community chat flags ]", e5));
            }
            immutableSetBuild = c1f6.build();
        }
        c2mq.A0H(immutableSetBuild);
        int i31 = this.A05;
        if (!cursor.isNull(i31)) {
            c2mq.A1N = C0RG.A00(2)[cursor.getInt(i31)];
        }
        c2mq.A2N = AbstractC93764aE.A1H(cursor, this.A0F);
        c2mq.A2Z = AbstractC93764aE.A1H(cursor, this.A0J);
        c2mq.A2a = AbstractC93764aE.A1H(cursor, this.A0K);
        c2mq.A0B = cursor.getLong(this.A0T);
        c2mq.A2P = AbstractC93764aE.A1H(cursor, this.A0G);
        c2mq.A19 = ((C27441CvA) this.A0w.get()).A00(cursor.getString(this.A0S));
        C2MQ.A00(c2mq, C18M.A00(468));
        C205679pJ c205679pJ = (C205679pJ) this.A0y.get();
        String string22 = cursor.getString(this.A0n);
        ProfessionalMetadata professionalMetadata = null;
        professionalMetadata = null;
        if (!AbstractC29281Ij.A0A(string22) && !string22.equals("{}")) {
            AbstractC38141kx abstractC38141kxA0G29 = C4n5.A00(c205679pJ.A00, string22).A0G("ctm_ad_id");
            String strA0L3 = abstractC38141kxA0G29 != null ? abstractC38141kxA0G29.A0L() : null;
            ProfessionalMetadata professionalMetadata2 = new ProfessionalMetadata();
            professionalMetadata2.A00 = strA0L3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            professionalMetadata = professionalMetadata2;
        }
        c2mq.A0r = professionalMetadata;
        c2mq.A2I = cursor.getInt(this.A0E) != 0;
    }
}
