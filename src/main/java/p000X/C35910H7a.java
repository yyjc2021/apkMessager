package p000X;

import com.facebook.user.model.User;
import com.google.common.base.Function;

/* renamed from: X.H7a, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35910H7a implements Function {
    public static final C35910H7a A00 = new C35910H7a();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        User user = (User) obj;
        C24750yX.A0G(user, 0);
        return user.A0a.displayName;
    }
}
