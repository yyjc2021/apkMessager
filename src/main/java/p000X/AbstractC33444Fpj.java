package p000X;

import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.Fpj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33444Fpj {
    public static final RestrictUserBottomSheetUserModel A00(User user) {
        C24750yX.A0G(user, 0);
        long jA0B = AbstractC22358AkJ.A0B(user);
        UserKey userKey = user.A0n;
        C24750yX.A0C(userKey);
        return new RestrictUserBottomSheetUserModel(user, userKey, AbstractC22358AkJ.A0y(user), jA0B, C5S5.A00(user));
    }
}
