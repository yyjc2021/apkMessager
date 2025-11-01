package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.04t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C061204t implements Serializable {
    public static final long serialVersionUID = 0;
    public String sha1Hash;
    public String sha256Hash;

    public boolean equals(Object obj) {
        if (obj instanceof C061204t) {
            return this.sha256Hash.equals(((C061204t) obj).sha256Hash);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sha256Hash});
    }

    public C061204t(String str) {
        if (str.length() != 43) {
            throw AnonymousClass001.A0V("Invalid SHA256 key hash - should be 256-bit.");
        }
        this.sha256Hash = str;
    }
}
