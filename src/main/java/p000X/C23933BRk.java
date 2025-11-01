package p000X;

import android.graphics.Bitmap;
import com.facebook.user.model.UserKey;

/* renamed from: X.BRk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23933BRk extends C0JW {
    public final Bitmap A00;
    public final UserKey A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public C23933BRk(Bitmap bitmap, UserKey userKey, String str, String str2, boolean z, boolean z2, boolean z3) {
        this.A03 = str;
        this.A00 = bitmap;
        this.A01 = userKey;
        this.A02 = str2;
        this.A06 = z;
        this.A05 = z2;
        this.A04 = z3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23933BRk) {
                C23933BRk c23933BRk = (C23933BRk) obj;
                if (!C24750yX.areEqual(this.A03, c23933BRk.A03) || !C24750yX.areEqual(this.A00, c23933BRk.A00) || !C24750yX.areEqual(this.A01, c23933BRk.A01) || !C24750yX.areEqual(this.A02, c23933BRk.A02) || this.A06 != c23933BRk.A06 || this.A05 != c23933BRk.A05 || this.A04 != c23933BRk.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(((((((C18P.A05(this.A03) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A04(this.A02)) * 31, this.A06), this.A05), this.A04);
    }

    public C23933BRk() {
        this(null, null, null, null, true, false, false);
    }
}
