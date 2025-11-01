package p000X;

import com.facebook.user.model.User;

/* renamed from: X.G8o */
/* loaded from: classes7.dex */
public final class C34137G8o {
    public final C273418w A00 = C273518x.A00(66542);

    public final boolean A00(User user) {
        return user.A02() != C2MA.FULLY_BLOCKED && 172800000 - (((C182788iw) C273418w.A0D(this.A00)).now() - (user.A0Q * 1000)) > 0;
    }
}
