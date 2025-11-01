package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.messengerextensions.model.MessengerExtensionProperties;
import com.facebook.messaging.games.model.InstantGameChannel;
import com.facebook.user.model.ManagingParent;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.model.WorkUserInfo;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.user.profilepic.ProfilePicUriWithFilePath;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4nf */
/* loaded from: classes4.dex */
public final class C101024nf {
    public final FbUserSession A00;
    public final C0M4 A01;
    public final C101004nd A04 = (C101004nd) AbstractC272018e.A05(49393);
    public final C0M4 A02 = new C271818c(131142);
    public final C101014ne A03 = (C101014ne) AbstractC272018e.A05(49394);

    public C101024nf(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        Integer num = C1C7.A00;
        this.A01 = new C29931Lm(fbUserSession, 32933);
    }

    public static void A00(SQLiteDatabase sQLiteDatabase) {
        try {
            AbstractC058503g.A03(sQLiteDatabase, 861501504);
        } catch (IllegalStateException e) {
            C18O.A0D().softReport("threads db closed", e);
        }
    }

    public void A01(List list) {
        String strA0T;
        String strA0T2;
        String strA00;
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A01);
        try {
            try {
                AbstractC058503g.A01(sQLiteDatabaseA0F, 353099427);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    User user = (User) it.next();
                    ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                    contentValuesA0A.put("user_key", user.A0n.A04());
                    Name name = user.A0a;
                    if (name != null) {
                        contentValuesA0A.put("first_name", name.firstName);
                        contentValuesA0A.put("last_name", name.lastName);
                        contentValuesA0A.put("name", name.displayName);
                    }
                    contentValuesA0A.put("username", user.A1S);
                    contentValuesA0A.put("messenger_call_log_third_party_id", user.A1M);
                    if (user.A04() != null) {
                        PicSquare picSquareA04 = user.A04();
                        C38941mF c38941mF = C38941mF.A00;
                        C77173i9 c77173i9 = new C77173i9(c38941mF);
                        C4GG it2 = picSquareA04.mPicSquareUrlsWithSizes.iterator();
                        while (it2.hasNext()) {
                            PicSquareUrlWithSize picSquareUrlWithSize = (PicSquareUrlWithSize) it2.next();
                            C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                            c2l6A0w.A0r("url", picSquareUrlWithSize.url);
                            c2l6A0w.A0n("size", picSquareUrlWithSize.size);
                            c77173i9.A0h(c2l6A0w);
                        }
                        AbstractC93744aC.A14(contentValuesA0A, c77173i9, "profile_pic_square");
                    }
                    C18N.A1B(contentValuesA0A, "is_messenger_user", user.A1j ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "allow_admin_create_appointment", user.A1d ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "is_commerce", user.A1e ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "is_partial", user.A2E ? 1 : 0);
                    contentValuesA0A.put("user_rank", Float.valueOf(user.A0A));
                    contentValuesA0A.put("profile_type", user.A1Z);
                    C1CR c1cr = user.A0X;
                    if (c1cr == C1CR.A0D) {
                        C18960nH.A03(C101024nf.class, "Writing an unset messaging actor type to thread users db");
                    }
                    contentValuesA0A.put("messaging_actor_type", c1cr.name());
                    AbstractC93744aC.A16(contentValuesA0A, "is_blocked_by_viewer", user.A1v);
                    AbstractC93744aC.A16(contentValuesA0A, "is_message_blocked_by_viewer", user.A28);
                    AbstractC93744aC.A16(contentValuesA0A, "is_pseudo_blocked_by_viewer", user.A2F);
                    AbstractC93744aC.A16(contentValuesA0A, "is_banned_by_page_viewer", user.A1u);
                    AbstractC93744aC.A15(contentValuesA0A, "fb_unblock_time", user.A0Q);
                    Integer num = user.A0z;
                    String string = null;
                    contentValuesA0A.put("commerce_page_type", num == null ? null : C3EZ.A00(num));
                    AbstractC93744aC.A16(contentValuesA0A, "can_viewer_message", user.A1m);
                    ImmutableList immutableList = user.A0t;
                    if (immutableList != null) {
                        C2L6 c2l6A0v = AbstractC93734aB.A0v();
                        c2l6A0v.A0s("commerce_faq_enabled", immutableList.contains(FL3.COMMERCE_FAQ_ENABLED));
                        c2l6A0v.A0s("in_messenger_shopping_enabled", immutableList.contains(FL3.IN_MESSENGER_SHOPPING_ENABLED));
                        c2l6A0v.A0s("commerce_nux_enabled", immutableList.contains(FL3.COMMERCE_NUX_ENABLED));
                        c2l6A0v.A0s("structured_menu_enabled", immutableList.contains(FL3.STRUCTURED_MENU_ENABLED));
                        c2l6A0v.A0s("user_control_topic_manage_enabled", immutableList.contains(FL3.USER_CONTROL_TOPIC_MANAGE_ENABLED));
                        c2l6A0v.A0s("null_state_cta_button_always_enabled", immutableList.contains(FL3.NULL_STATE_CTA_BUTTON_ALWAYS_ENABLED));
                        c2l6A0v.A0s("composer_input_disabled", immutableList.contains(FL3.COMPOSER_INPUT_DISABLED));
                        string = c2l6A0v.toString();
                    }
                    contentValuesA0A.put("commerce_page_settings", string);
                    AbstractC93744aC.A16(contentValuesA0A, "is_friend", user.A1h);
                    contentValuesA0A.put("friendship_status", user.A0e.name());
                    C18N.A1B(contentValuesA0A, "mutual_friends_count", user.A0J);
                    AbstractC93744aC.A15(contentValuesA0A, "last_fetch_time", user.A00);
                    contentValuesA0A.put("montage_thread_fbid", String.valueOf(user.A0R));
                    AbstractC93744aC.A16(contentValuesA0A, "is_messenger_bot", user.A1i);
                    AbstractC93744aC.A16(contentValuesA0A, "is_vc_endpoint", user.A1k);
                    AbstractC93744aC.A16(contentValuesA0A, "is_messenger_platform_bot", user.A2B);
                    AbstractC93744aC.A16(contentValuesA0A, "is_messenger_welcome_page_cta_enabled", user.A2C);
                    AbstractC93744aC.A16(contentValuesA0A, "is_business_active", user.A1w);
                    MessengerExtensionProperties messengerExtensionProperties = user.A0Y;
                    if (messengerExtensionProperties != null) {
                        C2L6 c2l6A0v2 = AbstractC93734aB.A0v();
                        c2l6A0v2.A0r("resume_url", messengerExtensionProperties.A02);
                        c2l6A0v2.A0r("resume_text", messengerExtensionProperties.A01);
                        c2l6A0v2.A0r("payment_policy", messengerExtensionProperties.A00);
                        contentValuesA0A.put("extension_properties", c2l6A0v2.toString());
                    }
                    AbstractC93744aC.A16(contentValuesA0A, "does_accept_user_feedback", user.A1o);
                    Integer num2 = user.A10;
                    if (num2 != null) {
                        contentValuesA0A.put("contact_relationship_status", AbstractC70523Lj.A02(num2));
                    }
                    Integer num3 = user.A13;
                    if (num3 != null) {
                        switch (num3.intValue()) {
                            case 1:
                                strA00 = "FOLLOWING";
                                break;
                            case 2:
                                strA00 = AbstractC165597oP.A00(66);
                                break;
                            default:
                                strA00 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                break;
                        }
                        contentValuesA0A.put("viewer_ig_follow_status", strA00);
                    }
                    AbstractC93744aC.A16(contentValuesA0A, "is_memorialized", user.A27);
                    AbstractC93744aC.A16(contentValuesA0A, "is_broadcast_recipient_holdout", user.A1c);
                    ImmutableList immutableList2 = user.A0x;
                    if (immutableList2 != null) {
                        contentValuesA0A.put("nested_menu_call_to_actions", AbstractC34427GQy.A03(immutableList2));
                    }
                    ImmutableList immutableList3 = user.A0y;
                    if (immutableList3 != null && !immutableList3.isEmpty()) {
                        C38941mF c38941mF2 = C38941mF.A00;
                        C77173i9 c77173i92 = new C77173i9(c38941mF2);
                        C4GG it3 = immutableList3.iterator();
                        while (it3.hasNext()) {
                            ManagingParent managingParent = (ManagingParent) it3.next();
                            C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF2);
                            c2l6A0w2.A0r("managing_parent_id", managingParent.mId);
                            c77173i92.A0h(c2l6A0w2);
                        }
                        AbstractC93744aC.A14(contentValuesA0A, c77173i92, "managing_ps");
                    }
                    InstantGameChannel instantGameChannel = user.A0Z;
                    if (instantGameChannel != null) {
                        C101014ne c101014ne = this.A03;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            c101014ne.A00.A0Y(byteArrayOutputStream, instantGameChannel);
                        } catch (IOException unused) {
                            C18N.A0I(c101014ne.A01).DBI("DbInstantGameChannelSerialization", "Failed to serialize InstantGameChannel");
                        }
                        String string2 = byteArrayOutputStream.toString();
                        if (!Platform.stringIsNullOrEmpty(string2)) {
                            contentValuesA0A.put("instant_game_channel", string2);
                        }
                    }
                    C18N.A1B(contentValuesA0A, "is_aloha_proxy_confirmed", user.A1s ? 1 : 0);
                    ImmutableList immutableList4 = user.A0v;
                    if (immutableList4 != null && !immutableList4.isEmpty()) {
                        try {
                            contentValuesA0A.put("aloha_proxy_user_owners", C37991kY.A00().A0T(immutableList4));
                        } catch (IOException e) {
                            throw C18N.A0r("Unexpected serialization exception", e);
                        }
                    }
                    AbstractC93744aC.A16(contentValuesA0A, "is_message_ignored_by_viewer", user.A29);
                    ImmutableList immutableList5 = user.A0w;
                    if (immutableList5 != null && !immutableList5.isEmpty()) {
                        try {
                            contentValuesA0A.put("aloha_proxy_users_owned", C37991kY.A00().A0T(immutableList5));
                        } catch (IOException e2) {
                            throw C18N.A0r("Unexpected serialization exception", e2);
                        }
                    }
                    C18N.A1B(contentValuesA0A, "is_conversation_ice_breaker_enabled", user.A1x ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "is_work_user", user.A1l ? 1 : 0);
                    contentValuesA0A.put("favorite_color", user.A1H);
                    C18N.A1B(contentValuesA0A, "is_viewer_managing_parent", user.A2H ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "is_verified", user.A2G ? 1 : 0);
                    ProfilePicUriWithFilePath profilePicUriWithFilePath = user.A2T;
                    if (profilePicUriWithFilePath != null) {
                        contentValuesA0A.put("inbox_profile_pic_uri", profilePicUriWithFilePath.profilePicUri);
                        contentValuesA0A.put("inbox_profile_pic_file_path", profilePicUriWithFilePath.filePath);
                    }
                    if (AnonymousClass001.A1U(this.A02.get())) {
                        WorkUserInfo workUserInfo = user.A0q;
                        if (workUserInfo == null) {
                            strA0T = null;
                        } else {
                            try {
                                strA0T = C37991kY.A00().A0T(workUserInfo);
                            } catch (IOException e3) {
                                throw C18N.A0r("Unexpected serialization exception", e3);
                            }
                        }
                        contentValuesA0A.put("work_info", strA0T);
                        WorkUserForeignEntityInfo workUserForeignEntityInfo = user.A0p;
                        if (workUserForeignEntityInfo == null) {
                            strA0T2 = null;
                        } else {
                            try {
                                strA0T2 = C37991kY.A00().A0T(workUserForeignEntityInfo);
                            } catch (IOException e4) {
                                throw C18N.A0r("Unexpected serialization exception", e4);
                            }
                        }
                        contentValuesA0A.put("work_foreign_entity_info", strA0T2);
                    }
                    C18N.A1B(contentValuesA0A, "is_ig_creator_account", user.A24 ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "is_ig_business_account", user.A23 ? 1 : 0);
                    C1CS c1cs = user.A0s;
                    if (c1cs != null) {
                        contentValuesA0A.put("restriction_type", c1cs.dbValue);
                    }
                    C18N.A1B(contentValuesA0A, "birthday_month", user.A0C);
                    C18N.A1B(contentValuesA0A, "birthday_day", user.A0B);
                    AbstractC93744aC.A15(contentValuesA0A, "contact_capabilities", user.A0N);
                    AbstractC93744aC.A15(contentValuesA0A, "contact_capabilities2", user.A0O);
                    AbstractC93744aC.A16(contentValuesA0A, "is_employee", user.A1f);
                    AbstractC93744aC.A16(contentValuesA0A, "is_interop_eligible", user.A25);
                    String str = user.A1T;
                    if (str != null) {
                        contentValuesA0A.put("username_for_profile", str);
                    }
                    String strA002 = AbstractC76793hO.A00(678);
                    AbstractC058503g.A00(1593183113);
                    sQLiteDatabaseA0F.replaceOrThrow(strA002, "", contentValuesA0A);
                    AbstractC058503g.A00(-1045975457);
                }
                sQLiteDatabaseA0F.setTransactionSuccessful();
            } catch (SQLException e5) {
                C18960nH.A06(C101024nf.class, "SQLException", e5);
                throw e5;
            } catch (IllegalStateException e6) {
                C18O.A0D().softReport("threads db closed", e6);
            }
        } finally {
            A00(sQLiteDatabaseA0F);
        }
    }
}
