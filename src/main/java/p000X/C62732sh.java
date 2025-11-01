package p000X;

import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.2sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62732sh extends AbstractC877746t {

    /* renamed from: $t */
    public final int f193$t;

    public C62732sh(int i) {
        this.f193$t = i;
    }

    @Override // p000X.AbstractC877746t
    public /* bridge */ /* synthetic */ String A01(Object obj) {
        switch (this.f193$t) {
            case 0:
                return ((User) obj).A17;
            case 1:
                return ((UserKey) obj).f3830id;
            case 2:
                C61622qr c61622qr = (C61622qr) obj;
                C24750yX.A0G(c61622qr, 0);
                String str = ((User) c61622qr.A01).A17;
                C24750yX.A0C(str);
                return str;
            default:
                return null;
        }
    }
}
