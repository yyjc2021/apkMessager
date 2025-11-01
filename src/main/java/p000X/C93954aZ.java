package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;

/* renamed from: X.4aZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C93954aZ extends AbstractC93944aY {
    public final C29X A00;
    public final S2B A01;
    public final MigColorScheme A02;
    public final CharSequence A03;
    public final CharSequence A04;
    public final CharSequence A05;
    public final String A06;
    public final boolean A07;

    public C93954aZ(C29X c29x, S2B s2b, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, String str, boolean z) {
        this.A04 = charSequence;
        this.A05 = charSequence2;
        this.A07 = z;
        this.A01 = s2b;
        this.A02 = migColorScheme;
        this.A03 = charSequence3;
        this.A06 = str;
        this.A00 = c29x;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C93954aZ) {
                C93954aZ c93954aZ = (C93954aZ) obj;
                if (!C24750yX.areEqual(this.A04, c93954aZ.A04) || this.A07 != c93954aZ.A07 || !C24750yX.areEqual(this.A02, c93954aZ.A02) || !C24750yX.areEqual(this.A03, c93954aZ.A03) || !C24750yX.areEqual(this.A06, c93954aZ.A06) || !C24750yX.areEqual(this.A00, c93954aZ.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A04});
    }
}
