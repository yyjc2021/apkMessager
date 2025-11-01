package p000X;

import com.facebook.user.model.UserKey;

/* renamed from: X.4so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103544so {
    public final UserKey A00;
    public final Long A01;
    public final boolean A02;
    public final boolean A03;

    public C103544so(UserKey userKey, Long l, boolean z, boolean z2) {
        this.A00 = userKey;
        this.A03 = z;
        this.A02 = z2;
        this.A01 = l;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C103544so c103544so = (C103544so) obj;
                if (this.A03 == c103544so.A03 && this.A00.equals(c103544so.A00) && this.A02 == c103544so.A02) {
                    Long l = this.A01;
                    Long l2 = c103544so.A01;
                    if (l != null) {
                        if (!l.equals(l2)) {
                        }
                    } else if (l2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (((C18N.A06(this.A00) + (this.A03 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0)) * 31;
        Long l = this.A01;
        return iA06 + (l != null ? l.hashCode() : 0);
    }
}
