package p000X;

import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.57I */
/* loaded from: classes4.dex */
public final class C57I {
    public final String A00;
    public final String A01;
    public final String A02;

    public C57I(String str, String str2, String str3) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A00 = str2;
        this.A01 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57I) {
                C57I c57i = (C57I) obj;
                if (!C24750yX.areEqual(this.A02, c57i.A02) || !C24750yX.areEqual(this.A00, c57i.A00) || !C24750yX.areEqual(this.A01, c57i.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AbstractC93734aB.A03(this.A02) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A01)) * 31;
    }

    public String toString() {
        return AbstractC10760Rg.A17("Profile(userId=", this.A02, ", name=", this.A00, AbstractC165597oP.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), this.A01, ", userName=", null);
    }

    public C57I() {
        this("", "", "");
    }
}
