package p000X;

/* renamed from: X.CYs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26211CYs {
    public EnumC25951CKx A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C26211CYs) {
                C26211CYs c26211CYs = (C26211CYs) obj;
                if (!C24750yX.areEqual(this.A01, c26211CYs.A01) || this.A00 != c26211CYs.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FetchHSMVirtualDeviceInfoResponse(virtualDeviceId=");
        sbA0k.append(this.A01);
        sbA0k.append(", pinNormalizationStatus=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
