package p000X;

import com.facebook.common.util.TriState;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserEmailAddress;
import com.facebook.user.model.UserLightWeightStatus;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.profilepic.ProfilePicUriWithFilePath;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1Be */
/* loaded from: classes2.dex */
public final class C27831Be {
    public final C273418w A01 = C273518x.A00(66309);
    public final C273418w A02 = C273318u.A00(49393);
    public final C273418w A00 = C273518x.A00(65727);
    public final Object A03 = new Object();

    public static final InterfaceC056402f A00(C27831Be c27831Be, String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return ((C056302e) c27831Be.A01.A00.get()).A00(AbstractC10760Rg.A0Z("logged_in_", str));
    }

    public static final User A01(C27831Be c27831Be, String str) {
        ImmutableList immutableListM410of;
        UserLightWeightStatus userLightWeightStatus;
        InterfaceC056402f interfaceC056402fA00 = A00(c27831Be, str);
        if (interfaceC056402fA00 == null) {
            return null;
        }
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        String string = interfaceC056402fA00.getString("uid", null);
        if (string == null || string.length() == 0) {
            return null;
        }
        C1CP c1cp = new C1CP();
        c1cp.A01(enumC27841Bf, string);
        c1cp.A0S = new Name(interfaceC056402fA00.getString("first_name", null), interfaceC056402fA00.getString("last_name", null), interfaceC056402fA00.getString("name", null));
        int i = interfaceC056402fA00.getInt("birth_date_year", 0);
        int i2 = interfaceC056402fA00.getInt("birth_date_month", 0);
        int i3 = interfaceC056402fA00.getInt("birth_date_day", 0);
        c1cp.A06 = i;
        c1cp.A05 = i2;
        c1cp.A04 = i3;
        c1cp.A13 = interfaceC056402fA00.getString(ServerW3CShippingAddressConstants.CITY, null);
        c1cp.A1I = interfaceC056402fA00.getString("postal_code", null);
        c1cp.A1K = interfaceC056402fA00.getString(ServerW3CShippingAddressConstants.REGION, null);
        c1cp.A17 = interfaceC056402fA00.getString("current_location_prediction", null);
        String string2 = interfaceC056402fA00.getString("gender", null);
        int iA00 = 0;
        if (string2 != null && string2.length() != 0) {
            try {
                iA00 = C1CW.A00(string2);
            } catch (IllegalArgumentException e) {
                AbstractC19000nL.A04("UserDataStore", "Failed to parse gender from stored value", e);
            }
        }
        c1cp.A02 = iA00;
        c1cp.A1V = interfaceC056402fA00.getString("primary_contact", null);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableListBuild = null;
        Set stringSet = interfaceC056402fA00.getStringSet("emails", null);
        if (stringSet != null) {
            Iterator it = stringSet.iterator();
            while (it.hasNext()) {
                builder.add((Object) new UserEmailAddress((String) it.next()));
            }
            immutableListBuild = builder.build();
        }
        c1cp.A1Y = immutableListBuild;
        c1cp.A1S = interfaceC056402fA00.getString("phones", null);
        c1cp.A1U = interfaceC056402fA00.getString("pic_square", null);
        c1cp.A1J = interfaceC056402fA00.getString("profile_pic_square", null);
        c1cp.A0i = new ProfilePicUriWithFilePath(interfaceC056402fA00.getString("inbox_profile_pic_uri", null), interfaceC056402fA00.getString("inbox_profile_pic_file_path", null));
        c1cp.A1T = interfaceC056402fA00.getString("profile_pic_round", null);
        c1cp.A0u = interfaceC056402fA00.getString("pic_cover", null);
        c1cp.A01 = interfaceC056402fA00.getFloat("rank", 0.0f);
        c1cp.A0N = interfaceC056402fA00.contains("is_pushable") ? interfaceC056402fA00.getBoolean("is_pushable", false) ? TriState.YES : TriState.NO : TriState.UNSET;
        c1cp.A1c = interfaceC056402fA00.getBoolean("is_employee", false);
        c1cp.A1e = interfaceC056402fA00.getBoolean("is_work_user", false);
        c1cp.A1W = interfaceC056402fA00.getString("type", null);
        c1cp.A2H = interfaceC056402fA00.getBoolean("is_partial", false);
        c1cp.A2O = interfaceC056402fA00.getBoolean("messenger_only_user_has_password", false);
        c1cp.A2G = interfaceC056402fA00.getBoolean("is_minor", false);
        c1cp.A0O = interfaceC056402fA00.contains("profile_picture_is_silhouette") ? interfaceC056402fA00.getBoolean("profile_picture_is_silhouette", false) ? TriState.YES : TriState.NO : TriState.UNSET;
        c1cp.A1l = interfaceC056402fA00.getBoolean("has_profile_video", false);
        c1cp.A0K = interfaceC056402fA00.getLong("montage_thread_fbid", 0L);
        c1cp.A1r = interfaceC056402fA00.getBoolean("is_broadcast_recipient_holdout", false);
        c1cp.A1v = interfaceC056402fA00.getBoolean("is_deactivated_allowed_on_messenger", false);
        c1cp.A2D = interfaceC056402fA00.getBoolean("is_messenger_only_deactivated", false);
        Integer numA00 = null;
        String string3 = interfaceC056402fA00.getString("messenger_unified_stories_audience_mode", null);
        if (string3 != null) {
            try {
                numA00 = AbstractC28071Cf.A00(string3);
            } catch (IllegalArgumentException e2) {
                AbstractC19000nL.A04("UserDataStore", "Failed to parse messenger unified stories audience mode", e2);
            }
        }
        c1cp.A0r = numA00;
        c1cp.A2P = interfaceC056402fA00.getBoolean("messenger_should_show_unified_stories_nux", false);
        c1cp.A1k = interfaceC056402fA00.getBoolean("has_posted_to_messenger_stories", false);
        c1cp.A1j = interfaceC056402fA00.getBoolean("has_posted_to_facebook_stories", false);
        c1cp.A14 = interfaceC056402fA00.getString("messenger_connected_instagram_username", null);
        c1cp.A1n = interfaceC056402fA00.getBoolean("is_aloha_proxy_confirmed", false);
        String string4 = interfaceC056402fA00.getString("aloha_proxy_users_owned", null);
        if (string4 == null || string4.equals("[]")) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            try {
                immutableListM410of = (ImmutableList) C37991kY.A00().A0N(new AbstractC64452vz<ImmutableList<AlohaProxyUser>>() { // from class: X.36D
                }, string4);
            } catch (IOException e3) {
                throw C18N.A0r("Unexpected serialization exception", e3);
            }
        }
        c1cp.A0m = immutableListM410of;
        c1cp.A07 = interfaceC056402fA00.getInt("fb_friends_on_ig_count", 0);
        c1cp.A0f = new WorkUserForeignEntityInfo((EnumC28091Ch) EnumHelper.A00(interfaceC056402fA00.getString("work_user_foreign_entity_info", null), EnumC28091Ch.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), null);
        c1cp.A2M = interfaceC056402fA00.getBoolean("is_verified", false);
        c1cp.A0L = interfaceC056402fA00.getLong("registration_time", 0L);
        c1cp.A1O = interfaceC056402fA00.getString("username", null);
        c1cp.A18 = interfaceC056402fA00.getString("data_source", null);
        c1cp.A0z = interfaceC056402fA00.getString("account_status", null);
        c1cp.A1G = interfaceC056402fA00.getString("mme_referral_uri", null);
        c1cp.A09 = interfaceC056402fA00.getInt("key_is_in_story_holdout", 0);
        c1cp.A03 = interfaceC056402fA00.getInt("key_admined_page_count", 0);
        String string5 = interfaceC056402fA00.getString("key_lightweight_status", null);
        if (string5 == null || string5.equals("[]")) {
            userLightWeightStatus = null;
        } else {
            try {
                userLightWeightStatus = (UserLightWeightStatus) C37991kY.A00().A0N(new AbstractC64452vz<UserLightWeightStatus>() { // from class: X.36E
                }, string5);
            } catch (IOException e4) {
                throw C18N.A0r("Unexpected serialization exception", e4);
            }
        }
        c1cp.A0e = userLightWeightStatus;
        c1cp.A1P = interfaceC056402fA00.getString("username_for_profile", null);
        c1cp.A19 = interfaceC056402fA00.getString("delegate_page_id", null);
        c1cp.A08 = interfaceC056402fA00.getInt("user_friend_count", 0);
        User user = new User(c1cp);
        String str2 = user.A17;
        if (str.equals(str2)) {
            return user;
        }
        C273418w.A06(c27831Be.A00).DBI("UserDataStorage", AbstractC10760Rg.A0y("LoggedIn User retrieved from lightSharedPreferences with userId ", str2, " does not match the requested userId ", str, '.'));
        return null;
    }
}
