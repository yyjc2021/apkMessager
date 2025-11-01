package p000X;

import android.net.Uri;

/* renamed from: X.ADr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21236ADr implements InterfaceC36427HSh {
    public final Uri A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public C21236ADr(Uri uri, String str, String str2, String str3) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = uri;
        this.A03 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21236ADr) {
                C21236ADr c21236ADr = (C21236ADr) obj;
                if (C24750yX.areEqual(this.A01, c21236ADr.A01) && C24750yX.areEqual(this.A02, c21236ADr.A02)) {
                    "CONTACT_SHARE_XMA_PREVIEW_ID".equals("CONTACT_SHARE_XMA_PREVIEW_ID");
                    if (!C24750yX.areEqual(this.A00, c21236ADr.A00) || !C24750yX.areEqual(this.A03, c21236ADr.A03)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC36310HNl
    public String getId() {
        return "CONTACT_SHARE_XMA_PREVIEW_ID";
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A00, C18N.A07("CONTACT_SHARE_XMA_PREVIEW_ID", C2N6.A04(this.A02, C2N6.A03(this.A01)) * 31)));
    }
}
