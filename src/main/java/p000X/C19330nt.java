package p000X;

import android.util.Base64;
import java.security.MessageDigest;
import java.util.Arrays;

/* renamed from: X.0nt */
/* loaded from: classes.dex */
public final class C19330nt {
    public final boolean A00;
    public final byte[] A01;

    public C19330nt(byte[] bArr, boolean z) {
        C24750yX.A0G(bArr, 1);
        this.A01 = bArr;
        this.A00 = z;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19330nt)) {
            return false;
        }
        C19330nt c19330nt = (C19330nt) obj;
        return MessageDigest.isEqual(this.A01, c19330nt.A01) && this.A00 == c19330nt.A00;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.A01)), Boolean.valueOf(this.A00)});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ExpectedAppCertificateHash(sha256=");
        sbA0k.append(Base64.encodeToString(this.A01, 10));
        sbA0k.append(", required=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
