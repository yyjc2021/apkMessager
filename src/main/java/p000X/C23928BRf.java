package p000X;

import android.net.Uri;
import java.util.List;

/* renamed from: X.BRf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23928BRf extends C0JW {
    public final int A00;
    public final int A01;
    public final Uri A02;
    public final String A03;
    public final List A04;

    public C23928BRf(Uri uri, String str, List list, int i, int i2) {
        C24750yX.A0G(list, 5);
        this.A02 = uri;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = str;
        this.A04 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23928BRf) {
                C23928BRf c23928BRf = (C23928BRf) obj;
                if (!C24750yX.areEqual(this.A02, c23928BRf.A02) || this.A01 != c23928BRf.A01 || this.A00 != c23928BRf.A00 || !C24750yX.areEqual(this.A03, c23928BRf.A03) || !C24750yX.areEqual(this.A04, c23928BRf.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, ((((((AnonymousClass001.A00(this.A02) * 31) + this.A01) * 31) + this.A00) * 31) + AbstractC93734aB.A04(this.A03)) * 31);
    }

    public C23928BRf() {
        this(null, null, C17700kr.A00, 0, 0);
    }
}
