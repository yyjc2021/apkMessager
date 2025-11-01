package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.1O8 */
/* loaded from: classes2.dex */
public final class C1O8 {
    public static final String[] A02 = {"profile_pic_square", "aloha_proxy_users_owned", "display_name", "is_ig_creator_account", "is_ig_business_account", "first_name", "last_name", "restriction_type", "requires_multiway", "is_blocked_by_viewer", "is_message_blocked_by_viewer", "capabilities", "capabilities2", "fb_unblocked_since_timestamp_seconds", "work_user_foreign_entity_info", "messaging_actor_type"};
    public final C1Ae A00;
    public final C273418w A01;

    public C1O8(C1Ae c1Ae) {
        this.A00 = c1Ae;
        this.A01 = C273318u.A03(c1Ae.A00.A00, 67092);
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(FbUserSession fbUserSession, ImmutableList immutableList) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(immutableList, 1);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            User user = (User) it.next();
            User userA00 = ((C48332Ba) C1C7.A01(null, this.A00.A00.A00, fbUserSession, 65744)).A00(user.A0n);
            if (userA00 != null) {
                String[] strArr = A02;
                int i = 0;
                do {
                    String str = strArr[i];
                    if ((!"profile_pic_square".equals(str) || Objects.equal(user.A04(), userA00.A04())) && ((!"aloha_proxy_users_owned".equals(str) || Objects.equal(user.A0w, userA00.A0w)) && ((!"display_name".equals(str) || Objects.equal(userA00.A0a.displayName, user.A0a.displayName)) && ((!"is_ig_creator_account".equals(str) || Objects.equal(Boolean.valueOf(userA00.A24), Boolean.valueOf(user.A24))) && ((!"is_ig_business_account".equals(str) || Objects.equal(Boolean.valueOf(userA00.A23), Boolean.valueOf(user.A23))) && ((!"first_name".equals(str) || Objects.equal(userA00.A0a.firstName, user.A0a.firstName)) && ((!"last_name".equals(str) || Objects.equal(userA00.A0a.lastName, user.A0a.lastName)) && ((!"requires_multiway".equals(str) || userA00.A2K == user.A2K) && ((!"restriction_type".equals(str) || Objects.equal(userA00.A0s, user.A0s)) && ((!"is_blocked_by_viewer".equals(str) || Objects.equal(Boolean.valueOf(userA00.A1v), Boolean.valueOf(user.A1v))) && ((!"is_message_blocked_by_viewer".equals(str) || Objects.equal(Boolean.valueOf(userA00.A28), Boolean.valueOf(user.A28))) && ((!"capabilities".equals(str) || Objects.equal(Long.valueOf(userA00.A0N), Long.valueOf(user.A0N))) && ((!"capabilities2".equals(str) || Objects.equal(Long.valueOf(userA00.A0O), Long.valueOf(user.A0O))) && (!"fb_unblocked_since_timestamp_seconds".equals(str) || userA00.A0Q == user.A0Q)))))))))))))) {
                        if ("work_user_foreign_entity_info".equals(str)) {
                            WorkUserForeignEntityInfo workUserForeignEntityInfo = userA00.A0p;
                            EnumC28091Ch enumC28091Ch = workUserForeignEntityInfo != null ? workUserForeignEntityInfo.A00 : null;
                            WorkUserForeignEntityInfo workUserForeignEntityInfo2 = user.A0p;
                            if (Objects.equal(enumC28091Ch, workUserForeignEntityInfo2 != null ? workUserForeignEntityInfo2.A00 : null)) {
                                if (!"messaging_actor_type".equals(str) || Objects.equal(userA00.A0X, user.A0X)) {
                                    i++;
                                }
                            }
                        }
                    }
                } while (i < 16);
            }
            builder.add((Object) user);
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild == null || immutableListBuild.isEmpty()) {
            return;
        }
        ((C48332Ba) C1C7.A01(null, this.A00.A00.A00, fbUserSession, 65744)).A02(immutableListBuild, A02);
        ArrayList arrayList = new ArrayList();
        C4GG it2 = immutableListBuild.iterator();
        C24750yX.A0C(it2);
        while (it2.hasNext()) {
            arrayList.add(((User) it2.next()).A0n);
        }
        ((C2NI) this.A01.A00.get()).A02(arrayList);
    }
}
