package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* renamed from: X.BRl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23934BRl extends C0JW {
    public static final C23934BRl A07 = new C23934BRl(null, CJ1.A03, CJ2.A03, "", "", "", C17700kr.A00);
    public final ThreadKey A00;
    public final CJ1 A01;
    public final CJ2 A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final List A06;

    public C23934BRl(ThreadKey threadKey, CJ1 cj1, CJ2 cj2, String str, String str2, String str3, List list) {
        C24750yX.A0G(str, 1);
        AbstractC22363AkO.A1V(str2, str3, list, cj1, cj2);
        this.A04 = str;
        this.A05 = str2;
        this.A03 = str3;
        this.A06 = list;
        this.A01 = cj1;
        this.A02 = cj2;
        this.A00 = threadKey;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23934BRl) {
                C23934BRl c23934BRl = (C23934BRl) obj;
                if (!C24750yX.areEqual(this.A04, c23934BRl.A04) || !C24750yX.areEqual(this.A05, c23934BRl.A05) || !C24750yX.areEqual(this.A03, c23934BRl.A03) || !C24750yX.areEqual(this.A06, c23934BRl.A06) || this.A01 != c23934BRl.A01 || this.A02 != c23934BRl.A02 || !C24750yX.areEqual(this.A00, c23934BRl.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A06, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A04)))))) + AnonymousClass001.A00(this.A00);
    }
}
