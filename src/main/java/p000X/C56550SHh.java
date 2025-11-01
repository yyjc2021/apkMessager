package p000X;

import android.net.Uri;
import com.facebook.user.model.UserKey;

/* renamed from: X.SHh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56550SHh extends C0JW implements InterfaceC60066U6b {

    /* renamed from: $t */
    public final int f3323$t = 1;
    public final Object A00;
    public final String A01;

    public C56550SHh(UserKey userKey) {
        this(userKey, (String) null);
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f3323$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof C56550SHh)) {
            return false;
        }
        C56550SHh c56550SHh = (C56550SHh) obj;
        return c56550SHh.f3323$t == i && C24750yX.areEqual(this.A00, c56550SHh.A00) && C24750yX.areEqual(this.A01, c56550SHh.A01);
    }

    public int hashCode() {
        return C18N.A06(this.A00) + C18P.A05(this.A01);
    }

    public C56550SHh(String str, Uri uri) {
        C24750yX.A0G(uri, 1);
        this.A00 = uri;
        this.A01 = str;
    }

    public C56550SHh(UserKey userKey, String str) {
        this.A00 = userKey;
        this.A01 = str;
    }
}
