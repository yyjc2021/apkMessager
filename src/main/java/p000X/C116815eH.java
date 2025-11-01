package p000X;

import android.text.TextUtils;

/* renamed from: X.5eH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116815eH {
    public final String A00;
    public final boolean A01;
    public final boolean A02;

    public C116815eH(String str, boolean z, boolean z2) {
        this.A00 = str;
        this.A01 = z;
        this.A02 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && obj.getClass() == C116815eH.class) {
                C116815eH c116815eH = (C116815eH) obj;
                if (!TextUtils.equals(this.A00, c116815eH.A00) || this.A01 != c116815eH.A01 || this.A02 != c116815eH.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this.A00.hashCode() + 31) * 31) + (this.A01 ? 1231 : 1237)) * 31) + (this.A02 ? 1231 : 1237);
    }
}
