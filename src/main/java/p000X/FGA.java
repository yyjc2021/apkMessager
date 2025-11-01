package p000X;

import com.facebook.orca.R$drawable.C01892;
import com.facebook.user.model.UserIdentifier;
import com.facebook.user.model.UserSmsIdentifier;

/* loaded from: classes7.dex */
public final class FGA extends AbstractC39269Iky {
    @Override // p000X.AbstractC39270Ikz
    public int A02() {
        UserIdentifier userIdentifier = ((AbstractC39269Iky) this).A00.A0l;
        if (!(userIdentifier instanceof UserSmsIdentifier) || userIdentifier == null) {
            return -1;
        }
        return C01892.token_field_purple;
    }
}
