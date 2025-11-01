package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.4mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100324mI {
    public FbUserSession A00;
    public Integer A01;

    public boolean equals(Object obj) {
        return obj == this || (obj != null && (obj instanceof C100324mI) && ((C100324mI) obj).A01 == this.A01);
    }

    public int hashCode() {
        int iIntValue = this.A01.intValue();
        return 527 + (1 != iIntValue ? "NETWORK_FETCH" : "USE_CACHE_IF_POSSIBLE").hashCode() + iIntValue + 17;
    }
}
