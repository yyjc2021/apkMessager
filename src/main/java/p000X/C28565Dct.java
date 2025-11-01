package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.base.Objects;

/* renamed from: X.Dct, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28565Dct implements Comparable {
    public static final C28908Dij A0B = new C28908Dij();
    public final long A00;
    public final ThreadKey A01;
    public final C2MG A02;
    public final User A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C28565Dct(ThreadKey threadKey, C2MG c2mg, User user, Integer num, String str, String str2, String str3, long j, boolean z, boolean z2, boolean z3) {
        this.A03 = user;
        this.A05 = str;
        this.A02 = c2mg;
        this.A01 = threadKey;
        this.A04 = num;
        this.A06 = str2;
        this.A00 = j;
        this.A09 = z;
        this.A08 = z2;
        this.A07 = str3;
        this.A0A = z3;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C28908Dij c28908Dij = A0B;
        User user = this.A03;
        User user2 = ((C28565Dct) obj).A03;
        String strA0z = AbstractC22353AkE.A0z(user);
        if (strA0z == null) {
            strA0z = "";
        }
        String strA0z2 = AbstractC22353AkE.A0z(user2);
        if (strA0z2 == null) {
            strA0z2 = "";
        }
        return c28908Dij.A00.compare(strA0z, strA0z2);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C28565Dct)) {
            return false;
        }
        C28565Dct c28565Dct = (C28565Dct) obj;
        return Objects.equal(this.A03, c28565Dct.A03) && Objects.equal(this.A05, c28565Dct.A05) && this.A02 == c28565Dct.A02 && Objects.equal(this.A04, c28565Dct.A04) && Objects.equal(this.A06, c28565Dct.A06) && Objects.equal(Long.valueOf(this.A00), Long.valueOf(c28565Dct.A00)) && Objects.equal(this.A01, c28565Dct.A01) && Objects.equal(Boolean.valueOf(this.A09), Boolean.valueOf(c28565Dct.A09)) && Objects.equal(Boolean.valueOf(this.A08), Boolean.valueOf(c28565Dct.A08));
    }

    public int hashCode() {
        return C0CV.A02(this.A03, this.A05, this.A02, this.A01);
    }
}
