package p000X;

import android.database.Cursor;
import android.os.Parcelable;
import com.facebook.messaging.database.threads.MessageCursorUtil;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.payment.PaymentRequestData;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageParams;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.share.model.ComposerAppAttribution;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101664oi {
    public boolean A00 = false;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final int A0L;
    public final int A0M;
    public final int A0N;
    public final int A0O;
    public final int A0P;
    public final int A0Q;
    public final int A0R;
    public final int A0S;
    public final int A0T;
    public final int A0U;
    public final int A0V;
    public final int A0W;
    public final int A0X;
    public final int A0Y;
    public final int A0Z;
    public final int A0a;
    public final int A0b;
    public final int A0c;
    public final int A0d;
    public final int A0e;
    public final int A0f;
    public final int A0g;
    public final int A0h;
    public final int A0i;
    public final int A0j;
    public final int A0k;
    public final int A0l;
    public final int A0m;
    public final int A0n;
    public final int A0o;
    public final int A0p;
    public final int A0q;
    public final int A0r;
    public final int A0s;
    public final Cursor A0t;
    public final C82893st A0u;
    public final int A0v;
    public final int A0w;
    public final int A0x;
    public final int A0y;
    public final int A0z;
    public final int A10;
    public final int A11;
    public final int A12;
    public final int A13;
    public final int A14;
    public final int A15;
    public final int A16;
    public final int A17;
    public final int A18;
    public final int A19;
    public final int A1A;
    public final int A1B;
    public final int A1C;
    public final int A1D;
    public final int A1E;
    public final int A1F;
    public final int A1G;
    public final int A1H;
    public final int A1I;
    public final int A1J;
    public final int A1K;
    public final int A1L;
    public final int A1M;
    public final int A1N;
    public final int A1O;
    public final int A1P;
    public final int A1Q;
    public final int A1R;
    public final int A1S;
    public final int A1T;
    public final int A1U;
    public final /* synthetic */ MessageCursorUtil A1V;

    public C101664oi(Cursor cursor, MessageCursorUtil messageCursorUtil, C82893st c82893st) {
        this.A1V = messageCursorUtil;
        this.A0t = cursor;
        this.A0u = c82893st;
        this.A1R = cursor.getColumnIndex("thread_key");
        this.A17 = cursor.getColumnIndex(TraceFieldType.MsgId);
        this.A1Q = cursor.getColumnIndex("text");
        this.A1L = cursor.getColumnIndex("snippet");
        this.A1H = cursor.getColumnIndex("sender");
        this.A0L = cursor.getColumnIndex("is_not_forwardable");
        this.A1S = cursor.getColumnIndex("timestamp_ms");
        this.A1J = cursor.getColumnIndex("timestamp_sent_ms");
        this.A18 = cursor.getColumnIndex(TraceFieldType.MsgType);
        this.A0w = cursor.getColumnIndex("affected_users");
        this.A0x = cursor.getColumnIndex("attachments");
        this.A1K = cursor.getColumnIndex("shares");
        this.A1N = cursor.getColumnIndex("sticker_id");
        this.A1O = cursor.getColumnIndex("sticker_size");
        this.A1P = cursor.getColumnIndex("client_tags");
        this.A12 = cursor.getColumnIndex("extensible_message_data");
        this.A19 = cursor.getColumnIndex("offline_threading_id");
        this.A1M = cursor.getColumnIndex(Property.SYMBOL_Z_ORDER_SOURCE);
        this.A0y = cursor.getColumnIndex("channel_source");
        this.A1F = cursor.getColumnIndex("send_channel");
        this.A15 = cursor.getColumnIndex("is_non_authoritative");
        this.A1C = cursor.getColumnIndex("pending_send_media_attachment");
        this.A1I = cursor.getColumnIndex("sent_share_attachment");
        this.A0i = cursor.getColumnIndex("send_error");
        this.A0l = cursor.getColumnIndex("send_error_message");
        this.A0j = cursor.getColumnIndex("send_error_detail");
        this.A0n = cursor.getColumnIndex("send_error_original_exception");
        this.A0m = cursor.getColumnIndex("send_error_number");
        this.A0o = cursor.getColumnIndex("send_error_timestamp_ms");
        this.A0k = cursor.getColumnIndex("send_error_error_url");
        this.A1E = cursor.getColumnIndex("publicity");
        this.A11 = cursor.getColumnIndex("copy_message_id");
        this.A1G = cursor.getColumnIndex("send_queue_type");
        this.A1B = cursor.getColumnIndex("payment_transaction");
        this.A1A = cursor.getColumnIndex("payment_request");
        this.A14 = cursor.getColumnIndex("has_unavailable_attachment");
        this.A0z = cursor.getColumnIndex("app_attribution");
        this.A10 = cursor.getColumnIndex("content_app_attribution");
        this.A1U = cursor.getColumnIndex("tree_xma");
        this.A0F = cursor.getColumnIndex("admin_text_type");
        this.A0C = cursor.getColumnIndex("admin_text_theme_color");
        this.A0A = cursor.getColumnIndex("admin_text_should_show_theme_icon");
        this.A05 = cursor.getColumnIndex("admin_text_gradient_colors");
        this.A0D = cursor.getColumnIndex("admin_text_thread_icon_emoji");
        this.A06 = cursor.getColumnIndex("admin_text_nickname");
        this.A0B = cursor.getColumnIndex("admin_text_target_id");
        this.A0E = cursor.getColumnIndex("admin_text_thread_message_lifetime");
        this.A0Q = cursor.getColumnIndex("message_lifetime");
        this.A07 = cursor.getColumnIndex("admin_text_thread_rtc_event");
        this.A09 = cursor.getColumnIndex("admin_text_thread_rtc_server_info_data");
        this.A08 = cursor.getColumnIndex("admin_text_thread_rtc_is_video_call");
        this.A16 = cursor.getColumnIndex(TraceFieldType.isSponsored);
        this.A1T = cursor.getColumnIndex("unsent_timestamp_ms");
        this.A0q = cursor.getColumnIndex("unsendability_status");
        this.A02 = cursor.getColumnIndex("admin_text_thread_ad_properties");
        this.A04 = cursor.getColumnIndex("admin_text_game_score_data");
        this.A0I = cursor.getColumnIndex("commerce_message_type");
        this.A0N = cursor.getColumnIndex("admin_text_joinable_event_type");
        this.A0U = cursor.getColumnIndex("metadata_at_text_ranges");
        this.A0f = cursor.getColumnIndex("platform_metadata");
        this.A0O = cursor.getColumnIndex("admin_text_is_joinable_promo");
        this.A0Y = cursor.getColumnIndex("montage_reply_message_id");
        this.A0X = cursor.getColumnIndex("montage_reply_action");
        this.A0Z = cursor.getColumnIndex("montage_reply_message_media_type");
        this.A0a = cursor.getColumnIndex("montage_reply_story_media_type");
        this.A0b = cursor.getColumnIndex("montage_reply_story_name");
        this.A0c = cursor.getColumnIndex("montage_reply_story_type");
        this.A0d = cursor.getColumnIndex("montage_story_type");
        this.A0V = cursor.getColumnIndex("montage_attribution");
        this.A01 = cursor.getColumnIndex("generic_admin_message_extensible_data");
        this.A0h = cursor.getColumnIndex("reactions");
        this.A1D = cursor.getColumnIndex("profile_ranges");
        this.A0R = cursor.getColumnIndex("tree_message_replied_to_data");
        this.A0S = cursor.getColumnIndex("message_replied_to_id");
        this.A0T = cursor.getColumnIndex("message_replied_to_status");
        this.A0W = cursor.getColumnIndex("montage_metadata");
        this.A0s = cursor.getColumnIndex("work_bot_should_show_get_started_cta");
        this.A13 = cursor.getColumnIndex("genie_original_sender");
        this.A0v = cursor.getColumnIndex("ad_client_token");
        this.A0g = cursor.getColumnIndex("powerup_type");
        this.A0P = cursor.getColumnIndex("magic_word_ranges");
        this.A0p = cursor.getColumnIndex("admin_text_notification_messages_token_ent_id");
        this.A0r = cursor.getColumnIndex("admin_text_notification_messages_user_action_type");
        this.A0e = cursor.getColumnIndex("pinned_message_metadata");
        this.A0J = cursor.getColumnIndex("forward_score");
        this.A03 = cursor.getColumnIndex("admin_text_cta_text");
        this.A0H = cursor.getColumnIndex("admin_text_game_bot_message_management_user_action");
        this.A0M = cursor.getColumnIndex("is_takedown");
        this.A0K = cursor.getColumnIndex("admin_text_custom_update_mute_management_game_id");
        this.A0G = cursor.getColumnIndex("admin_text_custom_update_mute_management_user_action");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0658 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x043b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5QF A00(C101664oi c101664oi) throws Exception {
        boolean z;
        boolean z2;
        boolean z3;
        ImmutableMap immutableMapBuild;
        ImmutableMap immutableMapBuild2;
        C5QH c5qh;
        String string;
        String string2;
        C5QL c5ql;
        SendError sendError;
        String string3;
        EnumC114265Ym enumC114265Ym;
        String string4;
        Publicity publicity;
        String string5;
        String string6;
        PaymentTransactionData paymentTransactionData;
        String string7;
        String string8;
        SentShareAttachment sentShareAttachmentA01;
        ML4 ml4;
        Cursor cursor = c101664oi.A0t;
        String string9 = cursor.getString(c101664oi.A17);
        int i = c101664oi.A15;
        if (!cursor.isNull(i)) {
            z = cursor.getInt(i) != 0;
        }
        int i2 = c101664oi.A14;
        if (!cursor.isNull(i2)) {
            z2 = cursor.getInt(i2) != 0;
        }
        int i3 = c101664oi.A16;
        if (!cursor.isNull(i3)) {
            z3 = cursor.getInt(i3) != 0;
        }
        ThreadKey threadKeyA0Q = ThreadKey.A0Q(cursor.getString(c101664oi.A1R), true);
        String string10 = cursor.getString(c101664oi.A1U);
        MessageCursorUtil messageCursorUtil = c101664oi.A1V;
        C6GM c6gmA00 = messageCursorUtil.A0G.A00(string10);
        c101664oi.A00 = string10 != null && c6gmA00 == null;
        ImmutableList immutableListA00 = messageCursorUtil.A0E.A00(cursor.getString(c101664oi.A1K));
        C5QF c5qf = new C5QF();
        c5qf.A0D(string9);
        c5qf.A0V = threadKeyA0Q;
        C5QF.A00(c5qf, cursor.getString(c101664oi.A1Q));
        c5qf.A09(new SecretString(cursor.getString(c101664oi.A1L)));
        C100664n4 c100664n4 = messageCursorUtil.A0A;
        c5qf.A0L = AbstractC93764aE.A0I(cursor, c100664n4, c101664oi.A1H);
        c5qf.A05 = cursor.getLong(c101664oi.A1S);
        c5qf.A04 = cursor.getLong(c101664oi.A1J);
        c5qf.A05(C2A9.A00(cursor.getInt(c101664oi.A18)));
        c5qf.A0E(c100664n4.A02(cursor.getString(c101664oi.A0w)));
        c5qf.A0F(messageCursorUtil.A05.A03(cursor.getString(c101664oi.A0x), string9));
        c5qf.A0I(immutableListA00);
        c5qf.A1w = cursor.getString(c101664oi.A1N);
        c5qf.A1y = cursor.getString(c101664oi.A1O);
        C100734nC c100734nC = messageCursorUtil.A07;
        String string11 = cursor.getString(c101664oi.A1P);
        if (AbstractC29281Ij.A0A(string11)) {
            immutableMapBuild = RegularImmutableMap.A03;
        } else {
            ImmutableMap.Builder builderA0O = C18O.A0O();
            Iterator itA0Q = c100734nC.A00.A01(string11).A0Q();
            while (itA0Q.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                builderA0O.put(entryA13.getKey(), ((AbstractC38141kx) entryA13.getValue()).A0L());
            }
            immutableMapBuild = builderA0O.build();
        }
        c5qf.A0J(immutableMapBuild);
        C100744nD c100744nD = messageCursorUtil.A08;
        String string12 = cursor.getString(c101664oi.A12);
        if (AbstractC29281Ij.A0A(string12) || string12.equals("{}")) {
            immutableMapBuild2 = RegularImmutableMap.A03;
        } else {
            ImmutableMap.Builder builderA0O2 = C18O.A0O();
            Iterator itA0Q2 = c100744nD.A00.A01(string12).A0Q();
            while (itA0Q2.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA0Q2);
                builderA0O2.put(entryA132.getKey(), ((AbstractC38141kx) entryA132.getValue()).A0L());
            }
            immutableMapBuild2 = builderA0O2.build();
        }
        c5qf.A0K(immutableMapBuild2);
        c5qf.A1q = cursor.getString(c101664oi.A19);
        String string13 = cursor.getString(c101664oi.A1M);
        if (!Platform.stringIsNullOrEmpty(string13)) {
            switch (string13.hashCode()) {
                case 65:
                    if (string13.equals("A")) {
                        string13 = "montage_camera";
                        break;
                    }
                    break;
                case 66:
                    if (string13.equals("B")) {
                        string13 = "mobile";
                        break;
                    }
                    break;
                case 67:
                    if (string13.equals("C")) {
                        string13 = "chat";
                        break;
                    }
                    break;
                case 69:
                    if (string13.equals("E")) {
                        string13 = "email";
                        break;
                    }
                    break;
                case 72:
                    if (string13.equals("H")) {
                        string13 = "chat:web";
                        break;
                    }
                    break;
                case 76:
                    if (string13.equals("L")) {
                        string13 = ECE.A00(181);
                        break;
                    }
                    break;
                case 77:
                    if (string13.equals("M")) {
                        string13 = "messenger";
                        break;
                    }
                    break;
                case 79:
                    if (string13.equals("O")) {
                        string13 = "chat:orca";
                        break;
                    }
                    break;
                case 80:
                    if (string13.equals("P")) {
                        string13 = "montage_composition";
                        break;
                    }
                    break;
                case 81:
                    if (string13.equals("Q")) {
                        string13 = "quickcam photo";
                        break;
                    }
                    break;
                case 82:
                    if (string13.equals("R")) {
                        string13 = "orca_broadcast";
                        break;
                    }
                    break;
                case 83:
                    if (string13.equals("S")) {
                        string13 = "sms";
                        break;
                    }
                    break;
                case 84:
                    if (string13.equals("T")) {
                        string13 = "titan:web";
                        break;
                    }
                    break;
                case 86:
                    if (string13.equals("V")) {
                        string13 = "quickcam video";
                        break;
                    }
                    break;
                case 87:
                    if (string13.equals("W")) {
                        string13 = "web";
                        break;
                    }
                    break;
            }
        } else {
            string13 = null;
        }
        c5qf.A1v = string13;
        String string14 = cursor.getString(c101664oi.A0y);
        switch (string14.hashCode()) {
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                if (string14.equals("2")) {
                    c5qh = C5QH.C2DM;
                } else {
                    try {
                        c5qh = (C5QH) Enum.valueOf(C5QH.class, string14);
                    } catch (IllegalArgumentException e) {
                        throw C18N.A0r(AbstractC10760Rg.A0Z("Invalid ChannelSource string: ", string14), e);
                    }
                }
                c5qf.A03(c5qh);
                c5qf.A2C = z;
                c5qf.A0H(messageCursorUtil.A06.A02(cursor.getString(c101664oi.A1C)));
                C100714nA c100714nA = messageCursorUtil.A0D;
                string = cursor.getString(c101664oi.A1I);
                SentShareAttachment sentShareAttachment = null;
                if (!AbstractC29281Ij.A0A(string)) {
                    AbstractC38141kx abstractC38141kxA01 = c100714nA.A00.A01(string);
                    String strA0q = AbstractC93744aC.A0q(abstractC38141kxA01, "type", null);
                    FLS fls = FLS.A04;
                    FLS flsA00 = AbstractC33154Fkr.A00(strA0q);
                    if (flsA00 != null) {
                        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA01.A0G("attachment");
                        AbstractC33078Fja abstractC33078Fja = AbstractC33078Fja.$redex_init_class;
                        int iOrdinal = flsA00.ordinal();
                        if (iOrdinal == 0) {
                            sentShareAttachmentA01 = GF5.A01(c100714nA.A01.A03(abstractC38141kxA0G));
                        } else if (iOrdinal == 1) {
                            BigDecimal bigDecimal = CurrencyAmount.A02;
                            String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0G, "currency", null);
                            String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0G, "amount", null);
                            Preconditions.checkNotNull(strA0q3);
                            CurrencyAmount currencyAmount = new CurrencyAmount(strA0q2, new BigDecimal(strA0q3));
                            C48209Mvy c48209Mvy = new C48209Mvy();
                            c48209Mvy.A00 = currencyAmount;
                            String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0G, "senderCredentialId", null);
                            Preconditions.checkNotNull(strA0q4);
                            c48209Mvy.A0I = strA0q4;
                            String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0G, "recipientId", null);
                            Preconditions.checkNotNull(strA0q5);
                            c48209Mvy.A0G = strA0q5;
                            c48209Mvy.A0B = AbstractC93744aC.A0q(abstractC38141kxA0G, "memoText", null);
                            c48209Mvy.A0D = AbstractC93744aC.A0q(abstractC38141kxA0G, "pin", null);
                            c48209Mvy.A0L = AbstractC93744aC.A1T(abstractC38141kxA0G, "fromPaymentTrigger", false);
                            String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA0G, "offlineThreadingId", null);
                            Preconditions.checkNotNull(strA0q6);
                            c48209Mvy.A0C = strA0q6;
                            c48209Mvy.A0A = AbstractC93744aC.A0q(abstractC38141kxA0G, "groupThreadId", null);
                            if (AbstractC93744aC.A0q(abstractC38141kxA0G, "paymentMethodType", null) == null) {
                                ml4 = null;
                            } else {
                                InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(AbstractC93744aC.A0q(abstractC38141kxA0G, "paymentMethodType", null), ML4.values());
                                ML4 ml42 = ML4.A0A;
                                if (interfaceC50449OTeA00 == null) {
                                    interfaceC50449OTeA00 = ml42;
                                }
                                ml4 = (ML4) interfaceC50449OTeA00;
                            }
                            c48209Mvy.A02 = ml4;
                            c48209Mvy.A08 = AbstractC93744aC.A0q(abstractC38141kxA0G, "fundingOptionId", null);
                            SendPaymentMessageParams sendPaymentMessageParams = new SendPaymentMessageParams(c48209Mvy);
                            FLS fls2 = FLS.A04;
                            sentShareAttachmentA01 = new SentShareAttachment();
                            sentShareAttachmentA01.A01 = fls2;
                            sentShareAttachmentA01.A02 = null;
                            sentShareAttachmentA01.A03 = sendPaymentMessageParams;
                            sentShareAttachmentA01.A04 = null;
                            sentShareAttachmentA01.A00 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        sentShareAttachment = sentShareAttachmentA01;
                    }
                }
                c5qf.A0S = sentShareAttachment;
                string2 = cursor.getString(c101664oi.A0i);
                if (AbstractC29281Ij.A0A(string2)) {
                    if (string2 == null) {
                        c5ql = C5QL.NONE;
                    } else {
                        C5QL[] c5qlArrValues = C5QL.values();
                        int length = c5qlArrValues.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 < length) {
                                c5ql = c5qlArrValues[i4];
                                if (!Objects.equal(string2, c5ql.serializedString)) {
                                    i4++;
                                }
                            } else {
                                c5ql = C5QL.OTHER;
                            }
                        }
                    }
                    String string15 = cursor.getString(c101664oi.A0l);
                    String string16 = cursor.getString(c101664oi.A0j);
                    String string17 = cursor.getString(c101664oi.A0n);
                    int i5 = cursor.getInt(c101664oi.A0m);
                    if (Integer.valueOf(i5) == null) {
                        i5 = -1;
                    }
                    long j = cursor.getLong(c101664oi.A0o);
                    if (Long.valueOf(j) == null) {
                        j = -1;
                    }
                    sendError = new SendError(string16, i5, cursor.getString(c101664oi.A0k), string15, string17, j, c5ql);
                } else {
                    sendError = SendError.A08;
                }
                c5qf.A07(sendError);
                string3 = cursor.getString(c101664oi.A1F);
                if (AbstractC29281Ij.A0A(string3)) {
                    switch (string3.hashCode()) {
                        case 71:
                            if (!string3.equals("G")) {
                                try {
                                    enumC114265Ym = (EnumC114265Ym) Enum.valueOf(EnumC114265Ym.class, string3);
                                    break;
                                } catch (IllegalArgumentException e2) {
                                    AbstractC19000nL.A04("com.facebook.messaging.database.threads.MessageCursorUtil", "Failed to deserialize send channel", e2);
                                    enumC114265Ym = EnumC114265Ym.UNKNOWN;
                                    break;
                                }
                            } else {
                                enumC114265Ym = EnumC114265Ym.GRAPH;
                                break;
                            }
                        case 77:
                            if (string3.equals("M")) {
                                enumC114265Ym = EnumC114265Ym.MQTT;
                                break;
                            }
                            break;
                        case 83:
                            if (string3.equals("S")) {
                                enumC114265Ym = EnumC114265Ym.SMS;
                                break;
                            }
                            break;
                        case 85:
                            if (string3.equals("U")) {
                                enumC114265Ym = EnumC114265Ym.UNKNOWN;
                                break;
                            }
                            break;
                    }
                }
                c5qf.A04(enumC114265Ym);
                string4 = cursor.getString(c101664oi.A1E);
                Parcelable.Creator creator = Publicity.CREATOR;
                if (string4 != null) {
                    publicity = Publicity.A01;
                } else if (string4.equals("U")) {
                    publicity = Publicity.A03;
                } else if (string4.equals("L")) {
                    publicity = Publicity.A02;
                } else {
                    C4GG it = Publicity.A04.iterator();
                    while (it.hasNext()) {
                        publicity = (Publicity) it.next();
                        if (publicity.A00.equals(string4)) {
                        }
                    }
                    publicity = Publicity.A03;
                }
                c5qf.A06(publicity);
                c5qf.A1b = cursor.getString(c101664oi.A11);
                string5 = cursor.getString(c101664oi.A1G);
                PendingSendQueueKey pendingSendQueueKey = null;
                if (string5 != null) {
                    C2U8[] c2u8ArrValues = C2U8.values();
                    int length2 = c2u8ArrValues.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length2) {
                            C2U8 c2u8 = c2u8ArrValues[i6];
                            if (Objects.equal(c2u8.serializedValue, string5)) {
                                pendingSendQueueKey = new PendingSendQueueKey(c2u8, threadKeyA0Q);
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                c5qf.A0Q = pendingSendQueueKey;
                C100794nI c100794nI = messageCursorUtil.A0C;
                string6 = cursor.getString(c101664oi.A1B);
                if (AbstractC29281Ij.A0A(string6)) {
                    AbstractC38141kx abstractC38141kxA012 = c100794nI.A00.A01(string6);
                    paymentTransactionData = new PaymentTransactionData(AbstractC93734aB.A0u(abstractC38141kxA012, "id").A0K(), AbstractC93734aB.A0u(abstractC38141kxA012, "currency").A0K(), AbstractC93734aB.A0u(abstractC38141kxA012, "amount").A07(), AbstractC93734aB.A0u(abstractC38141kxA012, "from").A0B(), AbstractC93734aB.A0u(abstractC38141kxA012, "to").A0B());
                } else {
                    paymentTransactionData = null;
                }
                c5qf.A0P = paymentTransactionData;
                C100804nJ c100804nJ = messageCursorUtil.A0B;
                string7 = cursor.getString(c101664oi.A1A);
                PaymentRequestData paymentRequestData = null;
                if (!AbstractC29281Ij.A0A(string7)) {
                    AbstractC38141kx abstractC38141kxA013 = c100804nJ.A00.A01(string7);
                    String strA0p = abstractC38141kxA013.A0G("id") == null ? null : AbstractC93744aC.A0p(abstractC38141kxA013, "id");
                    long jA0B = abstractC38141kxA013.A0G("from") == null ? 0L : abstractC38141kxA013.A0G("from").A0B();
                    long jA0B2 = abstractC38141kxA013.A0G("to") != null ? abstractC38141kxA013.A0G("to").A0B() : 0L;
                    int iA07 = abstractC38141kxA013.A0G("amount") == null ? 0 : abstractC38141kxA013.A0G("amount").A07();
                    String strA0p2 = abstractC38141kxA013.A0G("currency") != null ? AbstractC93744aC.A0p(abstractC38141kxA013, "currency") : null;
                    PaymentRequestData paymentRequestData2 = new PaymentRequestData();
                    paymentRequestData2.A04 = strA0p;
                    paymentRequestData2.A02 = jA0B;
                    paymentRequestData2.A01 = jA0B2;
                    paymentRequestData2.A00 = iA07;
                    paymentRequestData2.A03 = strA0p2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    paymentRequestData = paymentRequestData2;
                }
                c5qf.A0O = paymentRequestData;
                c5qf.A26 = z2;
                C100764nF c100764nF = messageCursorUtil.A04;
                string8 = cursor.getString(c101664oi.A0z);
                ComposerAppAttribution composerAppAttribution = null;
                if (!AbstractC29281Ij.A0A(string8)) {
                    AbstractC38141kx abstractC38141kxA014 = c100764nF.A00.A01(string8);
                    composerAppAttribution = new ComposerAppAttribution(null, AbstractC93744aC.A0p(abstractC38141kxA014, "app_id"), AbstractC93744aC.A0p(abstractC38141kxA014, "app_key_hash"), null, AbstractC93764aE.A0Z(abstractC38141kxA014, "app_name"));
                }
                c5qf.A0g = composerAppAttribution;
                c5qf.A0A = c100764nF.A01(cursor.getString(c101664oi.A10));
                c5qf.A02(c6gmA00);
                c5qf.A2G = z3;
                c5qf.A06 = cursor.getLong(c101664oi.A1T);
                String string18 = cursor.getString(c101664oi.A1D);
                c5qf.A16 = (!Platform.stringIsNullOrEmpty(string18) || "[]".equals(string18)) ? ImmutableList.m410of() : ProfileRange.A01(messageCursorUtil.A00, string18);
                c5qf.A0K = AbstractC93764aE.A0I(cursor, c100664n4, c101664oi.A13);
                c5qf.A1X = cursor.getString(c101664oi.A0v);
                if (immutableListA00 != null && !immutableListA00.isEmpty()) {
                    c5qf.A07 = ((Share) immutableListA00.get(0)).A00;
                }
                return c5qf;
            case 65:
                if (string14.equals("A")) {
                    c5qh = C5QH.API;
                }
                c5qf.A03(c5qh);
                c5qf.A2C = z;
                c5qf.A0H(messageCursorUtil.A06.A02(cursor.getString(c101664oi.A1C)));
                C100714nA c100714nA2 = messageCursorUtil.A0D;
                string = cursor.getString(c101664oi.A1I);
                SentShareAttachment sentShareAttachment2 = null;
                if (!AbstractC29281Ij.A0A(string)) {
                }
                c5qf.A0S = sentShareAttachment2;
                string2 = cursor.getString(c101664oi.A0i);
                if (AbstractC29281Ij.A0A(string2)) {
                }
                c5qf.A07(sendError);
                string3 = cursor.getString(c101664oi.A1F);
                if (AbstractC29281Ij.A0A(string3)) {
                }
                c5qf.A04(enumC114265Ym);
                string4 = cursor.getString(c101664oi.A1E);
                Parcelable.Creator creator2 = Publicity.CREATOR;
                if (string4 != null) {
                }
                c5qf.A06(publicity);
                c5qf.A1b = cursor.getString(c101664oi.A11);
                string5 = cursor.getString(c101664oi.A1G);
                PendingSendQueueKey pendingSendQueueKey2 = null;
                if (string5 != null) {
                }
                c5qf.A0Q = pendingSendQueueKey2;
                C100794nI c100794nI2 = messageCursorUtil.A0C;
                string6 = cursor.getString(c101664oi.A1B);
                if (AbstractC29281Ij.A0A(string6)) {
                }
                c5qf.A0P = paymentTransactionData;
                C100804nJ c100804nJ2 = messageCursorUtil.A0B;
                string7 = cursor.getString(c101664oi.A1A);
                PaymentRequestData paymentRequestData3 = null;
                if (!AbstractC29281Ij.A0A(string7)) {
                }
                c5qf.A0O = paymentRequestData3;
                c5qf.A26 = z2;
                C100764nF c100764nF2 = messageCursorUtil.A04;
                string8 = cursor.getString(c101664oi.A0z);
                ComposerAppAttribution composerAppAttribution2 = null;
                if (!AbstractC29281Ij.A0A(string8)) {
                }
                c5qf.A0g = composerAppAttribution2;
                c5qf.A0A = c100764nF2.A01(cursor.getString(c101664oi.A10));
                c5qf.A02(c6gmA00);
                c5qf.A2G = z3;
                c5qf.A06 = cursor.getLong(c101664oi.A1T);
                String string182 = cursor.getString(c101664oi.A1D);
                if (Platform.stringIsNullOrEmpty(string182)) {
                    break;
                }
                c5qf.A16 = (!Platform.stringIsNullOrEmpty(string182) || "[]".equals(string182)) ? ImmutableList.m410of() : ProfileRange.A01(messageCursorUtil.A00, string182);
                c5qf.A0K = AbstractC93764aE.A0I(cursor, c100664n4, c101664oi.A13);
                c5qf.A1X = cursor.getString(c101664oi.A0v);
                if (immutableListA00 != null) {
                    c5qf.A07 = ((Share) immutableListA00.get(0)).A00;
                    break;
                }
                return c5qf;
            case 67:
                if (string14.equals("C")) {
                    c5qh = C5QH.CALL_LOG;
                }
                c5qf.A03(c5qh);
                c5qf.A2C = z;
                c5qf.A0H(messageCursorUtil.A06.A02(cursor.getString(c101664oi.A1C)));
                C100714nA c100714nA22 = messageCursorUtil.A0D;
                string = cursor.getString(c101664oi.A1I);
                SentShareAttachment sentShareAttachment22 = null;
                if (!AbstractC29281Ij.A0A(string)) {
                }
                c5qf.A0S = sentShareAttachment22;
                string2 = cursor.getString(c101664oi.A0i);
                if (AbstractC29281Ij.A0A(string2)) {
                }
                c5qf.A07(sendError);
                string3 = cursor.getString(c101664oi.A1F);
                if (AbstractC29281Ij.A0A(string3)) {
                }
                c5qf.A04(enumC114265Ym);
                string4 = cursor.getString(c101664oi.A1E);
                Parcelable.Creator creator22 = Publicity.CREATOR;
                if (string4 != null) {
                }
                c5qf.A06(publicity);
                c5qf.A1b = cursor.getString(c101664oi.A11);
                string5 = cursor.getString(c101664oi.A1G);
                PendingSendQueueKey pendingSendQueueKey22 = null;
                if (string5 != null) {
                }
                c5qf.A0Q = pendingSendQueueKey22;
                C100794nI c100794nI22 = messageCursorUtil.A0C;
                string6 = cursor.getString(c101664oi.A1B);
                if (AbstractC29281Ij.A0A(string6)) {
                }
                c5qf.A0P = paymentTransactionData;
                C100804nJ c100804nJ22 = messageCursorUtil.A0B;
                string7 = cursor.getString(c101664oi.A1A);
                PaymentRequestData paymentRequestData32 = null;
                if (!AbstractC29281Ij.A0A(string7)) {
                }
                c5qf.A0O = paymentRequestData32;
                c5qf.A26 = z2;
                C100764nF c100764nF22 = messageCursorUtil.A04;
                string8 = cursor.getString(c101664oi.A0z);
                ComposerAppAttribution composerAppAttribution22 = null;
                if (!AbstractC29281Ij.A0A(string8)) {
                }
                c5qf.A0g = composerAppAttribution22;
                c5qf.A0A = c100764nF22.A01(cursor.getString(c101664oi.A10));
                c5qf.A02(c6gmA00);
                c5qf.A2G = z3;
                c5qf.A06 = cursor.getLong(c101664oi.A1T);
                String string1822 = cursor.getString(c101664oi.A1D);
                c5qf.A16 = (!Platform.stringIsNullOrEmpty(string1822) || "[]".equals(string1822)) ? ImmutableList.m410of() : ProfileRange.A01(messageCursorUtil.A00, string1822);
                c5qf.A0K = AbstractC93764aE.A0I(cursor, c100664n4, c101664oi.A13);
                c5qf.A1X = cursor.getString(c101664oi.A0v);
                if (immutableListA00 != null) {
                }
                return c5qf;
            case 70:
                if (string14.equals("F")) {
                    c5qh = C5QH.FBNS;
                }
                c5qf.A03(c5qh);
                c5qf.A2C = z;
                c5qf.A0H(messageCursorUtil.A06.A02(cursor.getString(c101664oi.A1C)));
                C100714nA c100714nA222 = messageCursorUtil.A0D;
                string = cursor.getString(c101664oi.A1I);
                SentShareAttachment sentShareAttachment222 = null;
                if (!AbstractC29281Ij.A0A(string)) {
                }
                c5qf.A0S = sentShareAttachment222;
                string2 = cursor.getString(c101664oi.A0i);
                if (AbstractC29281Ij.A0A(string2)) {
                }
                c5qf.A07(sendError);
                string3 = cursor.getString(c101664oi.A1F);
                if (AbstractC29281Ij.A0A(string3)) {
                }
                c5qf.A04(enumC114265Ym);
                string4 = cursor.getString(c101664oi.A1E);
                Parcelable.Creator creator222 = Publicity.CREATOR;
                if (string4 != null) {
                }
                c5qf.A06(publicity);
                c5qf.A1b = cursor.getString(c101664oi.A11);
                string5 = cursor.getString(c101664oi.A1G);
                PendingSendQueueKey pendingSendQueueKey222 = null;
                if (string5 != null) {
                }
                c5qf.A0Q = pendingSendQueueKey222;
                C100794nI c100794nI222 = messageCursorUtil.A0C;
                string6 = cursor.getString(c101664oi.A1B);
                if (AbstractC29281Ij.A0A(string6)) {
                }
                c5qf.A0P = paymentTransactionData;
                C100804nJ c100804nJ222 = messageCursorUtil.A0B;
                string7 = cursor.getString(c101664oi.A1A);
                PaymentRequestData paymentRequestData322 = null;
                if (!AbstractC29281Ij.A0A(string7)) {
                }
                c5qf.A0O = paymentRequestData322;
                c5qf.A26 = z2;
                C100764nF c100764nF222 = messageCursorUtil.A04;
                string8 = cursor.getString(c101664oi.A0z);
                ComposerAppAttribution composerAppAttribution222 = null;
                if (!AbstractC29281Ij.A0A(string8)) {
                }
                c5qf.A0g = composerAppAttribution222;
                c5qf.A0A = c100764nF222.A01(cursor.getString(c101664oi.A10));
                c5qf.A02(c6gmA00);
                c5qf.A2G = z3;
                c5qf.A06 = cursor.getLong(c101664oi.A1T);
                String string18222 = cursor.getString(c101664oi.A1D);
                c5qf.A16 = (!Platform.stringIsNullOrEmpty(string18222) || "[]".equals(string18222)) ? ImmutableList.m410of() : ProfileRange.A01(messageCursorUtil.A00, string18222);
                c5qf.A0K = AbstractC93764aE.A0I(cursor, c100664n4, c101664oi.A13);
                c5qf.A1X = cursor.getString(c101664oi.A0v);
                if (immutableListA00 != null) {
                }
                return c5qf;
            case 76:
                if (string14.equals("L")) {
                    c5qh = C5QH.FBNS_LITE;
                }
                c5qf.A03(c5qh);
                c5qf.A2C = z;
                c5qf.A0H(messageCursorUtil.A06.A02(cursor.getString(c101664oi.A1C)));
                C100714nA c100714nA2222 = messageCursorUtil.A0D;
                string = cursor.getString(c101664oi.A1I);
                SentShareAttachment sentShareAttachment2222 = null;
                if (!AbstractC29281Ij.A0A(string)) {
                }
                c5qf.A0S = sentShareAttachment2222;
                string2 = cursor.getString(c101664oi.A0i);
                if (AbstractC29281Ij.A0A(string2)) {
                }
                c5qf.A07(sendError);
                string3 = cursor.getString(c101664oi.A1F);
                if (AbstractC29281Ij.A0A(string3)) {
                }
                c5qf.A04(enumC114265Ym);
                string4 = cursor.getString(c101664oi.A1E);
                Parcelable.Creator creator2222 = Publicity.CREATOR;
                if (string4 != null) {
                }
                c5qf.A06(publicity);
                c5qf.A1b = cursor.getString(c101664oi.A11);
                string5 = cursor.getString(c101664oi.A1G);
                PendingSendQueueKey pendingSendQueueKey2222 = null;
                if (string5 != null) {
                }
                c5qf.A0Q = pendingSendQueueKey2222;
                C100794nI c100794nI2222 = messageCursorUtil.A0C;
                string6 = cursor.getString(c101664oi.A1B);
                if (AbstractC29281Ij.A0A(string6)) {
                }
                c5qf.A0P = paymentTransactionData;
                C100804nJ c100804nJ2222 = messageCursorUtil.A0B;
                string7 = cursor.getString(c101664oi.A1A);
                PaymentRequestData paymentRequestData3222 = null;
                if (!AbstractC29281Ij.A0A(string7)) {
                }
                c5qf.A0O = paymentRequestData3222;
                c5qf.A26 = z2;
                C100764nF c100764nF2222 = messageCursorUtil.A04;
                string8 = cursor.getString(c101664oi.A0z);
                ComposerAppAttribution composerAppAttribution2222 = null;
                if (!AbstractC29281Ij.A0A(string8)) {
                }
                c5qf.A0g = composerAppAttribution2222;
                c5qf.A0A = c100764nF2222.A01(cursor.getString(c101664oi.A10));
                c5qf.A02(c6gmA00);
                c5qf.A2G = z3;
                c5qf.A06 = cursor.getLong(c101664oi.A1T);
                String string182222 = cursor.getString(c101664oi.A1D);
                c5qf.A16 = (!Platform.stringIsNullOrEmpty(string182222) || "[]".equals(string182222)) ? ImmutableList.m410of() : ProfileRange.A01(messageCursorUtil.A00, string182222);
                c5qf.A0K = AbstractC93764aE.A0I(cursor, c100664n4, c101664oi.A13);
                c5qf.A1X = cursor.getString(c101664oi.A0v);
                if (immutableListA00 != null) {
                }
                return c5qf;
            case 77:
                if (string14.equals("M")) {
                    c5qh = C5QH.MQTT;
                }
                c5qf.A03(c5qh);
                c5qf.A2C = z;
                c5qf.A0H(messageCursorUtil.A06.A02(cursor.getString(c101664oi.A1C)));
                C100714nA c100714nA22222 = messageCursorUtil.A0D;
                string = cursor.getString(c101664oi.A1I);
                SentShareAttachment sentShareAttachment22222 = null;
                if (!AbstractC29281Ij.A0A(string)) {
                }
                c5qf.A0S = sentShareAttachment22222;
                string2 = cursor.getString(c101664oi.A0i);
                if (AbstractC29281Ij.A0A(string2)) {
                }
                c5qf.A07(sendError);
                string3 = cursor.getString(c101664oi.A1F);
                if (AbstractC29281Ij.A0A(string3)) {
                }
                c5qf.A04(enumC114265Ym);
                string4 = cursor.getString(c101664oi.A1E);
                Parcelable.Creator creator22222 = Publicity.CREATOR;
                if (string4 != null) {
                }
                c5qf.A06(publicity);
                c5qf.A1b = cursor.getString(c101664oi.A11);
                string5 = cursor.getString(c101664oi.A1G);
                PendingSendQueueKey pendingSendQueueKey22222 = null;
                if (string5 != null) {
                }
                c5qf.A0Q = pendingSendQueueKey22222;
                C100794nI c100794nI22222 = messageCursorUtil.A0C;
                string6 = cursor.getString(c101664oi.A1B);
                if (AbstractC29281Ij.A0A(string6)) {
                }
                c5qf.A0P = paymentTransactionData;
                C100804nJ c100804nJ22222 = messageCursorUtil.A0B;
                string7 = cursor.getString(c101664oi.A1A);
                PaymentRequestData paymentRequestData32222 = null;
                if (!AbstractC29281Ij.A0A(string7)) {
                }
                c5qf.A0O = paymentRequestData32222;
                c5qf.A26 = z2;
                C100764nF c100764nF22222 = messageCursorUtil.A04;
                string8 = cursor.getString(c101664oi.A0z);
                ComposerAppAttribution composerAppAttribution22222 = null;
                if (!AbstractC29281Ij.A0A(string8)) {
                }
                c5qf.A0g = composerAppAttribution22222;
                c5qf.A0A = c100764nF22222.A01(cursor.getString(c101664oi.A10));
                c5qf.A02(c6gmA00);
                c5qf.A2G = z3;
                c5qf.A06 = cursor.getLong(c101664oi.A1T);
                String string1822222 = cursor.getString(c101664oi.A1D);
                c5qf.A16 = (!Platform.stringIsNullOrEmpty(string1822222) || "[]".equals(string1822222)) ? ImmutableList.m410of() : ProfileRange.A01(messageCursorUtil.A00, string1822222);
                c5qf.A0K = AbstractC93764aE.A0I(cursor, c100664n4, c101664oi.A13);
                c5qf.A1X = cursor.getString(c101664oi.A0v);
                if (immutableListA00 != null) {
                }
                return c5qf;
            case 80:
                if (string14.equals("P")) {
                    c5qh = C5QH.PUSH;
                }
                c5qf.A03(c5qh);
                c5qf.A2C = z;
                c5qf.A0H(messageCursorUtil.A06.A02(cursor.getString(c101664oi.A1C)));
                C100714nA c100714nA222222 = messageCursorUtil.A0D;
                string = cursor.getString(c101664oi.A1I);
                SentShareAttachment sentShareAttachment222222 = null;
                if (!AbstractC29281Ij.A0A(string)) {
                }
                c5qf.A0S = sentShareAttachment222222;
                string2 = cursor.getString(c101664oi.A0i);
                if (AbstractC29281Ij.A0A(string2)) {
                }
                c5qf.A07(sendError);
                string3 = cursor.getString(c101664oi.A1F);
                if (AbstractC29281Ij.A0A(string3)) {
                }
                c5qf.A04(enumC114265Ym);
                string4 = cursor.getString(c101664oi.A1E);
                Parcelable.Creator creator222222 = Publicity.CREATOR;
                if (string4 != null) {
                }
                c5qf.A06(publicity);
                c5qf.A1b = cursor.getString(c101664oi.A11);
                string5 = cursor.getString(c101664oi.A1G);
                PendingSendQueueKey pendingSendQueueKey222222 = null;
                if (string5 != null) {
                }
                c5qf.A0Q = pendingSendQueueKey222222;
                C100794nI c100794nI222222 = messageCursorUtil.A0C;
                string6 = cursor.getString(c101664oi.A1B);
                if (AbstractC29281Ij.A0A(string6)) {
                }
                c5qf.A0P = paymentTransactionData;
                C100804nJ c100804nJ222222 = messageCursorUtil.A0B;
                string7 = cursor.getString(c101664oi.A1A);
                PaymentRequestData paymentRequestData322222 = null;
                if (!AbstractC29281Ij.A0A(string7)) {
                }
                c5qf.A0O = paymentRequestData322222;
                c5qf.A26 = z2;
                C100764nF c100764nF222222 = messageCursorUtil.A04;
                string8 = cursor.getString(c101664oi.A0z);
                ComposerAppAttribution composerAppAttribution222222 = null;
                if (!AbstractC29281Ij.A0A(string8)) {
                }
                c5qf.A0g = composerAppAttribution222222;
                c5qf.A0A = c100764nF222222.A01(cursor.getString(c101664oi.A10));
                c5qf.A02(c6gmA00);
                c5qf.A2G = z3;
                c5qf.A06 = cursor.getLong(c101664oi.A1T);
                String string18222222 = cursor.getString(c101664oi.A1D);
                c5qf.A16 = (!Platform.stringIsNullOrEmpty(string18222222) || "[]".equals(string18222222)) ? ImmutableList.m410of() : ProfileRange.A01(messageCursorUtil.A00, string18222222);
                c5qf.A0K = AbstractC93764aE.A0I(cursor, c100664n4, c101664oi.A13);
                c5qf.A1X = cursor.getString(c101664oi.A0v);
                if (immutableListA00 != null) {
                }
                return c5qf;
            case 83:
                if (string14.equals("S")) {
                    c5qh = C5QH.SEND;
                }
                c5qf.A03(c5qh);
                c5qf.A2C = z;
                c5qf.A0H(messageCursorUtil.A06.A02(cursor.getString(c101664oi.A1C)));
                C100714nA c100714nA2222222 = messageCursorUtil.A0D;
                string = cursor.getString(c101664oi.A1I);
                SentShareAttachment sentShareAttachment2222222 = null;
                if (!AbstractC29281Ij.A0A(string)) {
                }
                c5qf.A0S = sentShareAttachment2222222;
                string2 = cursor.getString(c101664oi.A0i);
                if (AbstractC29281Ij.A0A(string2)) {
                }
                c5qf.A07(sendError);
                string3 = cursor.getString(c101664oi.A1F);
                if (AbstractC29281Ij.A0A(string3)) {
                }
                c5qf.A04(enumC114265Ym);
                string4 = cursor.getString(c101664oi.A1E);
                Parcelable.Creator creator2222222 = Publicity.CREATOR;
                if (string4 != null) {
                }
                c5qf.A06(publicity);
                c5qf.A1b = cursor.getString(c101664oi.A11);
                string5 = cursor.getString(c101664oi.A1G);
                PendingSendQueueKey pendingSendQueueKey2222222 = null;
                if (string5 != null) {
                }
                c5qf.A0Q = pendingSendQueueKey2222222;
                C100794nI c100794nI2222222 = messageCursorUtil.A0C;
                string6 = cursor.getString(c101664oi.A1B);
                if (AbstractC29281Ij.A0A(string6)) {
                }
                c5qf.A0P = paymentTransactionData;
                C100804nJ c100804nJ2222222 = messageCursorUtil.A0B;
                string7 = cursor.getString(c101664oi.A1A);
                PaymentRequestData paymentRequestData3222222 = null;
                if (!AbstractC29281Ij.A0A(string7)) {
                }
                c5qf.A0O = paymentRequestData3222222;
                c5qf.A26 = z2;
                C100764nF c100764nF2222222 = messageCursorUtil.A04;
                string8 = cursor.getString(c101664oi.A0z);
                ComposerAppAttribution composerAppAttribution2222222 = null;
                if (!AbstractC29281Ij.A0A(string8)) {
                }
                c5qf.A0g = composerAppAttribution2222222;
                c5qf.A0A = c100764nF2222222.A01(cursor.getString(c101664oi.A10));
                c5qf.A02(c6gmA00);
                c5qf.A2G = z3;
                c5qf.A06 = cursor.getLong(c101664oi.A1T);
                String string182222222 = cursor.getString(c101664oi.A1D);
                c5qf.A16 = (!Platform.stringIsNullOrEmpty(string182222222) || "[]".equals(string182222222)) ? ImmutableList.m410of() : ProfileRange.A01(messageCursorUtil.A00, string182222222);
                c5qf.A0K = AbstractC93764aE.A0I(cursor, c100664n4, c101664oi.A13);
                c5qf.A1X = cursor.getString(c101664oi.A0v);
                if (immutableListA00 != null) {
                }
                return c5qf;
        }
    }
}
