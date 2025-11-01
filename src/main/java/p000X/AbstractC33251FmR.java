package p000X;

/* renamed from: X.FmR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33251FmR {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "update_selected_audience_type";
            case 2:
                return "remove_user_from_picked_users";
            case 3:
                return "start_creating_private_group_chat";
            case 4:
                return "finish_creating_public_group_chat";
            default:
                return "update_group_name";
        }
    }
}
