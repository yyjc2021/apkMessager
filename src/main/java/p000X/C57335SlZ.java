package p000X;

import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.SlZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57335SlZ {
    public User A00;
    public UserKey A01;
    public String A02;
    public String A03;

    public final UserKey A00() {
        User user = this.A00;
        if (user != null) {
            return user.A0n;
        }
        UserKey userKey = this.A01;
        if (userKey != null) {
            return userKey;
        }
        C24750yX.A0O("key");
        throw C0RU.createAndThrow();
    }

    public final String A01() {
        String str;
        User user = this.A00;
        return (user == null || (str = user.A17) == null) ? this.A03 : str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C57335SlZ)) {
            return false;
        }
        User user = this.A00;
        return C24750yX.areEqual(user != null ? user.A17 : null, ((C57335SlZ) obj).A03);
    }

    public int hashCode() {
        String str;
        User user = this.A00;
        if (user == null || (str = user.A17) == null) {
            return 0;
        }
        return str.hashCode();
    }
}
