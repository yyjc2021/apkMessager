package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupApprovalInfo;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.SyncedGroupData;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadJoinRequest;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayload;
import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4nX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100944nX {
    public static final String[] A1N;
    public static final String[] A1O;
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
    public int A0r;
    public int A0s;
    public int A0t;
    public int A0u;
    public int A0v;
    public int A0w;
    public int A0x;
    public int A0y;
    public int A0z;
    public int A10;
    public int A11;
    public int A12;
    public int A13;
    public int A14;
    public int A15;
    public int A16;
    public int A17;
    public int A18;
    public FbUserSession A19;
    public C0M4 A1A;
    public C0M4 A1B;
    public C0M4 A1C;
    public C0M4 A1D;
    public C0M4 A1E;
    public C0M4 A1F;
    public C100774nG A1G;
    public C100664n4 A1H;
    public ImmutableMap A1I;
    public C4G6 A1J;
    public InterfaceC12750aj A1K;
    public C4G6 A1L;
    public C4G6 A1M;

    static {
        String[] strArr = new String[80];
        System.arraycopy(new String[]{"thread_key", "legacy_thread_id", "sequence_id", "senders", "snippet", "snippet_sender", "admin_snippet", "timestamp_ms", "last_read_timestamp_ms", "approx_total_message_count", "unread_message_count", "can_reply_to", "cannot_reply_reason", "is_subscribed", "folder", "draft", "last_fetch_time_ms", "mute_until", "mute_calls_until", "initial_fetch_complete", "is_joinable", "requires_approval", "group_description", "is_discoverable", "room_privacy_mode", "room_associated_fb_group_id", "room_associated_fb_group_name"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"room_associated_photo_uri", "has_work_multi_company_associated_group", "approval_toggleable", "video_room_mode", "invite_uri", "room_creation_time", "group_thread_category", "are_admins_supported", "group_thread_add_mode", "group_thread_offline_threading_id", "personal_group_invite_link", "optimistic_group_state", "use_existing_group", "thread_associated_object_type", "can_participants_claim_admin", "group_approval_mode", "synced_fb_group_id", "synced_fb_group_status", "synced_fb_group_is_work_multi_company_group", "is_fuss_red_page", "is_disappearing_mode", "proactive_warning_dismiss_time", "vanish_mode_selected_mode", "is_thread_pinned", "theme_id", "theme_fallback_color", "theme_gradient_colors"}, 0, strArr, 27, 27);
        System.arraycopy(new String[]{"theme_accessibility_label", "thread_pin_timestamp", "group_associated_fb_group_visibility", "thread_connectivity_data", "unsendability_status", "group_thread_subtype", "last_message_timestamp_ms", "job_application_time", "has_non_admin_message", "reported_timestamp_ms", "reviewed_timestamp_ms", "policy_violation_content_visibility_value", "vanishing_mode_paired_timestamp_ms", "should_open_disappearing_mode", "disappearing_thread_key", "pinned_message_id", "pinned_message_snippet", "magic_words", "last_missed_call_timestamp_ms", "is_last_missed_call_video", "last_snippet_update_timestamp_ms", "is_xac_thread", "last_missed_call_participant_ids", "is_all_unread_message_missed_call_xma", "theme_payload_data", "thread_takedown_state"}, 0, strArr, 54, 26);
        A1N = strArr;
        A1O = strArr;
    }

    private void A00(JTL jtl) {
        int i;
        C02M.A05("CoreIterationResultBuilder.ensureParticipantsForWholeCursor", 1099011101);
        try {
            if (this.A1M == null || this.A1L == null || this.A1J == null) {
                this.A1M = new ArrayListMultimap();
                this.A1L = new ArrayListMultimap();
                this.A1J = new ArrayListMultimap();
                SQLiteDatabase sQLiteDatabaseAVx = ((C44A) this.A1K.get()).A00.AVx();
                SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
                JTL.A00(jtl);
                sQLiteQueryBuilder.setTables(GSS.A00(jtl.A03));
                Cursor cursorQuery = sQLiteQueryBuilder.query(sQLiteDatabaseAVx, null, null, null, null, null, null);
                try {
                    EWU ewu = new EWU(cursorQuery);
                    ewu.A0I = cursorQuery.getColumnIndexOrThrow("thread_key");
                    ewu.A0K = cursorQuery.getColumnIndexOrThrow("user_key");
                    ewu.A0D = cursorQuery.getColumnIndexOrThrow("name");
                    ewu.A0H = cursorQuery.getColumnIndexOrThrow("sms_participant_fbid");
                    ewu.A06 = cursorQuery.getColumnIndexOrThrow("is_commerce");
                    ewu.A0J = cursorQuery.getColumnIndexOrThrow("type");
                    ewu.A05 = cursorQuery.getColumnIndexOrThrow("is_admin");
                    ewu.A00 = cursorQuery.getColumnIndexOrThrow("admin_type");
                    ewu.A07 = cursorQuery.getColumnIndexOrThrow("is_pending_member");
                    ewu.A0A = cursorQuery.getColumnIndexOrThrow("last_read_receipt_time");
                    ewu.A0B = cursorQuery.getColumnIndexOrThrow("last_read_receipt_watermark_time");
                    ewu.A09 = cursorQuery.getColumnIndexOrThrow("last_delivered_receipt_time");
                    ewu.A08 = cursorQuery.getColumnIndexOrThrow("last_delivered_receipt_id");
                    ewu.A0F = cursorQuery.getColumnIndexOrThrow("request_timestamp_ms");
                    ewu.A03 = cursorQuery.getColumnIndexOrThrow("can_viewer_message_participant");
                    ewu.A04 = cursorQuery.getColumnIndexOrThrow("inviter_user_key");
                    ewu.A0E = cursorQuery.getColumnIndexOrThrow("request_source");
                    ewu.A0C = cursorQuery.getColumnIndexOrThrow("messaging_actor_type");
                    ewu.A0M = cursorQuery.getColumnIndexOrThrow("work_foreign_entity_info");
                    ewu.A0G = cursorQuery.getColumnIndexOrThrow("restriction_type");
                    ewu.A02 = cursorQuery.getColumnIndexOrThrow("birthday_month");
                    ewu.A01 = cursorQuery.getColumnIndexOrThrow("birthday_day");
                    ewu.A0L = cursorQuery.getColumnIndexOrThrow("username_for_profile");
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    while (ewu.hasNext()) {
                        C32793Fbz c32793Fbz = (C32793Fbz) ewu.next();
                        AbstractC33079Fjb abstractC33079Fjb = AbstractC33079Fjb.$redex_init_class;
                        int iIntValue = c32793Fbz.A06.intValue();
                        if (iIntValue == 0) {
                            this.A1M.Cjv(c32793Fbz.A01, c32793Fbz.A02);
                        } else if (iIntValue == 1) {
                            this.A1L.Cjv(c32793Fbz.A01, c32793Fbz.A02);
                        } else {
                            if (iIntValue != 2) {
                                throw AnonymousClass001.A0L("Improper Thread Participant Type");
                            }
                            C4G6 c4g6 = this.A1J;
                            ThreadKey threadKey = c32793Fbz.A01;
                            UserKey userKey = c32793Fbz.A04;
                            long j = c32793Fbz.A00;
                            UserKey userKey2 = c32793Fbz.A03;
                            Integer num = c32793Fbz.A05;
                            int iIntValue2 = num == null ? -1 : num.intValue();
                            C24750yX.A0G(userKey, 1);
                            ThreadJoinRequest threadJoinRequest = new ThreadJoinRequest();
                            threadJoinRequest.A03 = userKey;
                            threadJoinRequest.A01 = j;
                            threadJoinRequest.A02 = userKey2;
                            threadJoinRequest.A00 = iIntValue2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4g6.Cjv(threadKey, threadJoinRequest);
                        }
                    }
                    cursorQuery.close();
                    i = 2031240102;
                } finally {
                }
            } else {
                i = 1023460925;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(2000339738);
            throw th;
        }
    }

    public C2MQ A01(JTL jtl) {
        ThreadKey threadKeyA0Q = ThreadKey.A0Q(jtl.A01.getString(this.A10), true);
        C2MQ c2mq = new C2MQ();
        AnonymousClass066.A00(threadKeyA0Q);
        c2mq.A02(threadKeyA0Q);
        return c2mq;
    }

    public void A02(JTL jtl, C2MQ c2mq) {
        ImmutableList immutableListM410of;
        MessageDraft messageDraft;
        AbstractC38141kx abstractC38141kxA0G;
        SyncedGroupData syncedGroupData;
        C2U3 c2u3;
        CompositeThreadThemeInfo compositeThreadThemeInfo;
        ImmutableMap immutableMapCopyOf;
        Cursor cursor = jtl.A01;
        A00(jtl);
        if (this.A1I == null) {
            Cursor cursorQuery = ((C44A) this.A1K.get()).A00.AVx().query("thread_themes", null, null, null, null, null, null);
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            GDs gDs = (GDs) this.A1D.get();
            try {
                EWV ewv = new EWV(cursorQuery);
                ewv.A0l = gDs;
                ewv.A0G = cursorQuery.getColumnIndexOrThrow("id");
                ewv.A0N = cursorQuery.getColumnIndexOrThrow("large_background_uri");
                ewv.A0c = cursorQuery.getColumnIndexOrThrow("small_icon_asset_uri");
                ewv.A0O = cursorQuery.getColumnIndexOrThrow("large_icon_asset_uri");
                ewv.A0W = cursorQuery.getColumnIndexOrThrow("reaction_asset_ids");
                ewv.A0X = cursorQuery.getColumnIndexOrThrow("reaction_emojis");
                ewv.A0Y = cursorQuery.getColumnIndexOrThrow("reaction_kf_uris");
                ewv.A0b = cursorQuery.getColumnIndexOrThrow("small_reaction_static_uris");
                ewv.A0Z = cursorQuery.getColumnIndexOrThrow("small_reaction_static_uris");
                ewv.A0j = cursorQuery.getColumnIndexOrThrow("view_mode");
                ewv.A02 = cursorQuery.getColumnIndexOrThrow("background_gradient_colors");
                ewv.A0f = cursorQuery.getColumnIndexOrThrow("title_bar_background_color");
                ewv.A0e = cursorQuery.getColumnIndexOrThrow("title_bar_attribution_color");
                ewv.A0g = cursorQuery.getColumnIndexOrThrow("title_bar_button_tint_color");
                ewv.A03 = cursorQuery.getColumnIndexOrThrow("composer_background_color");
                ewv.A0J = cursorQuery.getColumnIndexOrThrow("inbound_message_gradient_colors");
                ewv.A0H = cursorQuery.getColumnIndexOrThrow("inbound_message_border_color");
                ewv.A0I = cursorQuery.getColumnIndexOrThrow("inbound_message_border_width");
                ewv.A0K = cursorQuery.getColumnIndexOrThrow("inbound_message_large_corner_radius");
                ewv.A0L = cursorQuery.getColumnIndexOrThrow("inbound_message_small_corner_radius");
                ewv.A0M = cursorQuery.getColumnIndexOrThrow("inbound_message_text_color");
                ewv.A0P = cursorQuery.getColumnIndexOrThrow("message_border_color");
                ewv.A0Q = cursorQuery.getColumnIndexOrThrow("message_border_width");
                ewv.A0R = cursorQuery.getColumnIndexOrThrow("message_large_corner_radius");
                ewv.A0S = cursorQuery.getColumnIndexOrThrow("message_small_corner_radius");
                ewv.A0T = cursorQuery.getColumnIndexOrThrow("message_text_color");
                ewv.A0B = cursorQuery.getColumnIndexOrThrow("fallback_color");
                ewv.A0D = cursorQuery.getColumnIndexOrThrow("gradient_colors");
                ewv.A00 = cursorQuery.getColumnIndexOrThrow("accessibility_label");
                ewv.A0h = cursorQuery.getColumnIndexOrThrow("title_bar_text_color");
                ewv.A04 = cursorQuery.getColumnIndexOrThrow("composer_input_background_color");
                ewv.A07 = cursorQuery.getColumnIndexOrThrow("composer_input_placeholder_color");
                ewv.A05 = cursorQuery.getColumnIndexOrThrow("composer_input_border_color");
                ewv.A06 = cursorQuery.getColumnIndexOrThrow("composer_input_border_width");
                ewv.A08 = cursorQuery.getColumnIndexOrThrow("composer_tint_color");
                ewv.A09 = cursorQuery.getColumnIndexOrThrow("composer_unselected_tint_color");
                ewv.A0A = cursorQuery.getColumnIndexOrThrow("delivery_receipt_color");
                ewv.A0d = cursorQuery.getColumnIndexOrThrow("tertiary_text_color");
                ewv.A0U = cursorQuery.getColumnIndexOrThrow("normal_theme_id");
                ewv.A01 = cursorQuery.getColumnIndexOrThrow("app_color_mode");
                ewv.A0F = cursorQuery.getColumnIndexOrThrow("hot_like_color");
                ewv.A0V = cursorQuery.getColumnIndexOrThrow("primary_button_background_color");
                ewv.A0k = cursorQuery.getColumnIndexOrThrow("voice_record_soundwave_color");
                ewv.A0a = cursorQuery.getColumnIndexOrThrow("reaction_pill_background_color");
                ewv.A0i = cursorQuery.getColumnIndexOrThrow("variant_hash");
                ewv.A0E = cursorQuery.getColumnIndexOrThrow("hash_providers");
                ewv.A0C = cursorQuery.getColumnIndexOrThrow("background_gradients");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                while (ewv.hasNext()) {
                    ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) ewv.next();
                    long j = threadThemeInfo.A0S;
                    Long lValueOf = Long.valueOf(j);
                    C56742gS c56742gS = (C56742gS) mapA0w.get(lValueOf);
                    if (c56742gS == null) {
                        c56742gS = new C56742gS();
                        mapA0w.put(lValueOf, c56742gS);
                    }
                    if (j == threadThemeInfo.A0T) {
                        c56742gS.A00(threadThemeInfo);
                    } else if ("DARK".equals(threadThemeInfo.AZN())) {
                        c56742gS.A00 = threadThemeInfo;
                    }
                    String str = threadThemeInfo.A0l;
                    if (!TextUtils.isEmpty(str)) {
                        Map mapA0w3 = (Map) mapA0w2.get(lValueOf);
                        if (mapA0w3 == null) {
                            mapA0w3 = AnonymousClass001.A0w();
                            mapA0w2.put(lValueOf, mapA0w3);
                        }
                        mapA0w3.put(str, threadThemeInfo);
                    }
                }
                cursorQuery.close();
                ImmutableMap.Builder builderA0O = C18O.A0O();
                Iterator itA10 = AnonymousClass001.A10(mapA0w);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    Object key = entryA13.getKey();
                    Map map = (Map) mapA0w2.get(key);
                    C56742gS c56742gS2 = (C56742gS) entryA13.getValue();
                    if (map != null && !map.isEmpty()) {
                        c56742gS2.A01(ImmutableMap.copyOf(map));
                    }
                    builderA0O.put(key, new CompositeThreadThemeInfo(c56742gS2));
                }
                this.A1I = builderA0O.build();
            } catch (Throwable th) {
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
        ThreadKey threadKeyA0Q = ThreadKey.A0Q(cursor.getString(this.A10), true);
        c2mq.A0L = cursor.getLong(this.A0p);
        ImmutableList immutableListA0S = AbstractC93764aE.A0S(this.A1M.AWR(threadKeyA0Q));
        c2mq.A0D(immutableListA0S);
        C24750yX.A0G(immutableListA0S, 0);
        C1F6 c1f6A01 = ImmutableSet.A01(C1CS.A00.size());
        Iterator<E> it = immutableListA0S.iterator();
        while (it.hasNext()) {
            c1f6A01.A08(AbstractC93734aB.A0j(it).A05.A0J);
        }
        c2mq.A1C = C18N.A0d(c1f6A01.build());
        ImmutableList immutableListA0S2 = AbstractC93764aE.A0S(this.A1L.AWR(threadKeyA0Q));
        c2mq.A17 = immutableListA0S2;
        C2N6.A07(immutableListA0S2, C18M.A00(332));
        C100664n4 c100664n4 = this.A1H;
        c2mq.A0E(c100664n4.A02(cursor.getString(this.A0o)));
        c2mq.A0e = AbstractC93764aE.A0I(cursor, c100664n4, this.A0r);
        c2mq.A21 = cursor.getString(this.A0q);
        c2mq.A1i = cursor.getString(this.A00);
        c2mq.A0N = cursor.getLong(this.A12);
        c2mq.A0C = cursor.getLong(this.A0Y);
        c2mq.A0A = cursor.getLong(this.A0V);
        c2mq.A05 = cursor.getLong(this.A02);
        c2mq.A0O = cursor.getLong(this.A13);
        c2mq.A29 = AnonymousClass001.A1N(cursor.getInt(this.A05));
        c2mq.A01((C2MO) EnumHelper.A00(cursor.getString(this.A06), C2MO.A0B));
        c2mq.A2W = AbstractC93764aE.A1H(cursor, this.A0R);
        c2mq.A0c = EnumC28011By.A00(cursor.getString(this.A0A));
        C100774nG c100774nG = this.A1G;
        String string = cursor.getString(this.A09);
        if (AbstractC29281Ij.A0A(string)) {
            messageDraft = null;
        } else {
            AbstractC38141kx abstractC38141kxA01 = c100774nG.A00.A01(string);
            String strA0K = AbstractC93734aB.A0u(abstractC38141kxA01, "text").A0K();
            int iA07 = abstractC38141kxA01.A0d("cursorPosition") ? AbstractC93734aB.A0u(abstractC38141kxA01, "cursorPosition").A07() : 0;
            if (abstractC38141kxA01.A0d("profile_ranges") && (abstractC38141kxA0G = abstractC38141kxA01.A0G("profile_ranges")) != null && abstractC38141kxA0G.A0U()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i = 0; i < abstractC38141kxA0G.A08(); i++) {
                    AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA0G.A0E(i);
                    if (abstractC38141kxA0E != null) {
                        ProfileRange profileRangeA00 = ProfileRange.A00(abstractC38141kxA0E);
                        Preconditions.checkNotNull(profileRangeA00);
                        builder.add((Object) profileRangeA00);
                    }
                }
                immutableListM410of = builder.build();
            } else {
                immutableListM410of = ImmutableList.m410of();
            }
            long jA0B = abstractC38141kxA01.A0d("draft_timestamp_ms") ? AbstractC93734aB.A0u(abstractC38141kxA01, "draft_timestamp_ms").A0B() : -1L;
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            if (abstractC38141kxA01.A0d("attachmentData")) {
                immutableListM410of2 = c100774nG.A01.A02(AbstractC93734aB.A0u(abstractC38141kxA01, "attachmentData").A0K());
            }
            Preconditions.checkNotNull(strA0K);
            messageDraft = new MessageDraft(immutableListM410of, strA0K, immutableListM410of2, iA07, jA0B);
        }
        c2mq.A0d = messageDraft;
        c2mq.A05(C2MM.A00(cursor.getLong(this.A0c)));
        c2mq.A04(C2MM.A00(cursor.getLong(this.A0b)));
        c2mq.A2O = AbstractC93764aE.A1H(cursor, this.A0L);
        Cursor cursor2 = jtl.A01;
        ImmutableList.m410of();
        boolean zA1N = AnonymousClass001.A1N(cursor2.getInt(this.A0m));
        boolean zA1H = AbstractC93764aE.A1H(cursor2, this.A01);
        A00(jtl);
        ImmutableList immutableListA0S3 = AbstractC93764aE.A0S(this.A1J.AWR(ThreadKey.A0Q(jtl.A01.getString(this.A10), true)));
        C24750yX.A0G(immutableListA0S3, 0);
        GroupApprovalInfo groupApprovalInfo = new GroupApprovalInfo(immutableListA0S3, zA1H, zA1N);
        Uri uriA04 = null;
        Uri uriA042 = null;
        ImmutableList.m410of();
        boolean zA1H2 = AbstractC93764aE.A1H(cursor2, this.A0P);
        boolean zA1H3 = AbstractC93764aE.A1H(cursor2, this.A0O);
        EnumC50912Mu enumC50912MuA00 = C3Ds.A00(cursor2.getInt(this.A0I));
        String string2 = cursor2.getString(this.A0f);
        int i2 = this.A0M;
        if (!cursor2.isNull(i2)) {
            try {
                uriA04 = C0C4.A04(cursor2.getString(i2));
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        int i3 = this.A0g;
        if (!cursor2.isNull(i3)) {
            try {
                uriA042 = C0C4.A04(cursor2.getString(i3));
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
        }
        C50902Mt c50902Mt = new C50902Mt();
        c50902Mt.A0D = AbstractC93764aE.A1H(cursor2, this.A17);
        c50902Mt.A06 = new JoinableInfo(uriA04, uriA042, groupApprovalInfo, enumC50912MuA00, string2, zA1H3, zA1H2);
        c50902Mt.A01 = cursor2.getLong(this.A07);
        c50902Mt.A0E = AbstractC93764aE.A1H(cursor2, this.A03);
        int i4 = this.A0y;
        if (!cursor2.isNull(i4)) {
            c50902Mt.A0C = cursor2.getString(i4);
        }
        int i5 = this.A0H;
        if (!cursor2.isNull(i5)) {
            c50902Mt.A0B = cursor2.getString(i5);
        }
        int i6 = this.A0J;
        if (!cursor2.isNull(i6)) {
            c50902Mt.A02 = cursor2.getLong(i6);
        }
        GroupThreadAssociatedObject groupThreadAssociatedObject = null;
        if (!cursor2.isNull(this.A0C)) {
            String string3 = cursor2.getString(this.A0x);
            EnumC30397ELg enumC30397ELg = EnumC30397ELg.A03;
            EnumC30397ELg enumC30397ELgA00 = AbstractC30393ELc.A00(string3);
            AbstractC33079Fjb abstractC33079Fjb = AbstractC33079Fjb.$redex_init_class;
            if (enumC30397ELgA00.ordinal() == 0) {
                long j2 = cursor2.getLong(this.A0C);
                EnumC30398ELh enumC30398ELh = EnumC30398ELh.A05;
                EnumC30398ELh enumC30398ELh2 = enumC30398ELh;
                int i7 = this.A0D;
                String string4 = cursor2.isNull(i7) ? null : cursor2.getString(i7);
                int i8 = this.A0G;
                String string5 = cursor2.isNull(i8) ? null : cursor2.getString(i8);
                int i9 = this.A0E;
                if (!cursor2.isNull(i9)) {
                    String string6 = cursor2.getString(i9);
                    Iterator<E> it2 = EnumC30398ELh.A00.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            enumC30398ELh2 = (EnumC30398ELh) it2.next();
                            if (C24750yX.areEqual(enumC30398ELh2.dbValue, string6)) {
                                break;
                            }
                        } else {
                            C18960nH.A0N("GroupThreadAssociatedFbGroup", "Unknown FbGroupVisibility read value of %s", string6);
                            enumC30398ELh2 = enumC30398ELh;
                            break;
                        }
                    }
                }
                int i10 = this.A0F;
                GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup = new GroupThreadAssociatedFbGroup(enumC30398ELh2, string4, string5, 0, 0, j2, cursor2.isNull(i10) ? false : AbstractC93764aE.A1H(cursor2, i10));
                long j3 = groupThreadAssociatedFbGroup.A03;
                String str2 = EnumC30397ELg.A03.typeName;
                C24750yX.A0G(str2, 1);
                groupThreadAssociatedObject = new GroupThreadAssociatedObject(groupThreadAssociatedFbGroup, str2, j3);
            }
        }
        c50902Mt.A04 = groupThreadAssociatedObject;
        c50902Mt.A0F = AbstractC93764aE.A1H(cursor2, this.A04);
        c50902Mt.A05 = cursor2.getInt(this.A0B) == 0 ? C2Mz.A03 : C2Mz.A02;
        int i11 = this.A0s;
        if (cursor2.isNull(i11) && cursor2.isNull(this.A0u) && cursor2.isNull(this.A0t)) {
            syncedGroupData = null;
        } else {
            long j4 = cursor2.isNull(i11) ? 0L : cursor2.getLong(i11);
            int i12 = this.A0u;
            String string7 = cursor2.isNull(i12) ? null : cursor2.getString(i12);
            int i13 = this.A0t;
            syncedGroupData = new SyncedGroupData(j4, string7, cursor2.isNull(i13) ? false : AbstractC93764aE.A1H(cursor2, i13));
        }
        c50902Mt.A07 = syncedGroupData;
        this.A1F.get();
        c50902Mt.A08 = null;
        c50902Mt.A0H = cursor2.getInt(this.A15) != 0;
        c2mq.A03(new GroupThreadData(c50902Mt));
        int i14 = cursor.getInt(this.A0d);
        C2U3[] c2u3Arr = C2U3.A00;
        int length = c2u3Arr.length;
        int i15 = 0;
        while (true) {
            if (i15 >= length) {
                c2u3 = C2U3.A04;
                break;
            }
            c2u3 = c2u3Arr[i15];
            if (c2u3.dbValue == i14) {
                break;
            } else {
                i15++;
            }
        }
        c2mq.A06(c2u3);
        c2mq.A0H = cursor.getLong(this.A0e);
        c2mq.A2X = AbstractC93764aE.A1H(cursor, this.A0S);
        Long lValueOf2 = Long.valueOf(cursor.getLong(this.A0v));
        ImmutableMap immutableMap = this.A1I;
        if (immutableMap == null || (compositeThreadThemeInfo = (CompositeThreadThemeInfo) immutableMap.get(lValueOf2)) == null) {
            compositeThreadThemeInfo = new CompositeThreadThemeInfo(new C56742gS());
        }
        this.A1E.get();
        c2mq.A0C(compositeThreadThemeInfo);
        c2mq.A0M = cursor.getLong(this.A0h);
        C7Y7 c7y7 = (C7Y7) this.A1B.get();
        String string8 = cursor.getString(this.A0z);
        ThreadConnectivityData threadConnectivityData = null;
        if (string8 != null) {
            try {
                threadConnectivityData = (ThreadConnectivityData) c7y7.A00.A0N(new FGV(c7y7), string8);
            } catch (IOException e) {
                C18N.A0I(c7y7.A01).softReport("DbThreadConnectivityDataSerialization", "Error trying to de-serialize ThreadConnectivityData", e);
            }
        }
        c2mq.A0u = threadConnectivityData;
        c2mq.A08 = cursor.getLong(this.A18);
        c2mq.A0G = cursor.getLong(this.A16);
        c2mq.A0J = cursor.getLong(this.A0l);
        c2mq.A0K = cursor.getLong(this.A0n);
        final C7Y8 c7y8 = (C7Y8) this.A1C.get();
        String string9 = cursor.getString(this.A0a);
        C02M.A05("DbThreadMagicWordsSerialization.deserializeMagicWords", -2007643323);
        try {
            ImmutableMap immutableMap2 = RegularImmutableMap.A03;
            ImmutableMap immutableMap3 = immutableMap2;
            if (string9 == null || string9.equals("{}") || string9.equals("[]")) {
                C02M.A00(-595662720);
                immutableMapCopyOf = immutableMap2;
            } else {
                try {
                    ImmutableMap immutableMap4 = (ImmutableMap) ((C37991kY) c7y8.A01.get()).A0N(new AbstractC64452vz<ImmutableMap<String, MagicWord>>() { // from class: X.36F
                    }, string9);
                    if (immutableMap4 != null) {
                        immutableMap3 = immutableMap4;
                    }
                } catch (IOException e2) {
                    C18N.A0I(c7y8.A00).softReport("DbThreadMagicWordsSerialization", "Error trying to de-serialize ImmutableMap<String, MagicWord>", e2);
                }
                HashMap mapA0w4 = AnonymousClass001.A0w();
                C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap3);
                while (c4ggA0S.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(c4ggA0S);
                    mapA0w4.put(((MagicWord) entryA132.getValue()).A03.toLowerCase(Locale.ROOT), entryA132.getValue());
                }
                immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w4);
                C02M.A00(1809790403);
            }
            c2mq.A0F(immutableMapCopyOf);
            GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
            String string10 = cursor.getString(this.A0k);
            if (string10 == null) {
                string10 = "";
            }
            c2mq.A0K(graphQLStringDefUtilA00.AVe("GraphQLPolicyViolationContentVisibility", string10));
            int i16 = this.A14;
            if (!cursor.isNull(i16)) {
                c2mq.A25 = cursor.getString(i16);
            }
            int i17 = this.A0K;
            if (!cursor.isNull(i17)) {
                c2mq.A0U = (EnumC52332Tp) EnumHelper.A00(cursor.getString(i17), EnumC52332Tp.A0E);
            }
            int i18 = this.A08;
            if (!cursor.isNull(i18)) {
                c2mq.A1l = cursor.getString(i18);
            }
            int i19 = this.A0i;
            if (!cursor.isNull(i19)) {
                c2mq.A1w = cursor.getString(i19);
            }
            int i20 = this.A0j;
            if (!cursor.isNull(i20)) {
                c2mq.A1x = cursor.getString(i20);
            }
            c2mq.A0B = cursor.getLong(this.A0X);
            c2mq.A2P = AbstractC93764aE.A1H(cursor, this.A0Q);
            c2mq.A19 = ((C27441CvA) this.A1A.get()).A00(cursor.getString(this.A0W));
            C2MQ.A00(c2mq, C18M.A00(468));
            c2mq.A0D = cursor.getLong(this.A0Z);
            c2mq.A2c = AbstractC93764aE.A1H(cursor, this.A0T);
            c2mq.A2J = cursor.getInt(this.A0N) != 0;
            final GDs gDs2 = (GDs) this.A1D.get();
            String string11 = cursor.getString(this.A0w);
            if (!AbstractC29281Ij.A0A(string11)) {
                try {
                    ImmutableMap immutableMap5 = (ImmutableMap) gDs2.A00.A0N(new AbstractC64452vz<ImmutableMap<String, ThreadThemePayload>>() { // from class: X.36G
                    }, string11);
                    if (immutableMap5 == null) {
                        immutableMap5 = immutableMap2;
                    }
                    immutableMap2 = immutableMap5;
                } catch (IOException e3) {
                    C18N.A0I(gDs2.A01).softReport(ECE.A00(40), AbstractC10760Rg.A0Z("Failed to deserialize thread theme payload map: ", string11), e3);
                }
            }
            c2mq.A0G(immutableMap2);
            int i21 = this.A11;
            if (cursor.isNull(i21)) {
                return;
            }
            c2mq.A1T = Integer.valueOf(cursor.getInt(i21));
        } catch (Throwable th3) {
            C02M.A00(1690903440);
            throw th3;
        }
    }
}
