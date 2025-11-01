package p000X;

import com.google.common.base.Objects;

/* renamed from: X.N2p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48397N2p {
    public final String A00;
    public final String A01;

    public C48397N2p(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C48397N2p)) {
            return super.equals(obj);
        }
        C48397N2p c48397N2p = (C48397N2p) obj;
        return Objects.equal(this.A00, c48397N2p.A00) && Objects.equal(this.A01, c48397N2p.A01);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0k(this.A00, "_", this.A01);
    }
}
