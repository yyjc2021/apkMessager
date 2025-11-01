package p000X;

import android.net.Uri;

/* renamed from: X.ADs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21237ADs implements InterfaceC36427HSh {
    public final Uri A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public C21237ADs(Uri uri, String str, String str2, String str3, String str4, String str5) {
        this.A01 = str;
        C2N6.A07(str2, "id");
        this.A05 = str2;
        this.A00 = uri;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21237ADs) {
                C21237ADs c21237ADs = (C21237ADs) obj;
                if (!C24750yX.areEqual(this.A01, c21237ADs.A01) || !C24750yX.areEqual(this.A05, c21237ADs.A05) || !C24750yX.areEqual(this.A00, c21237ADs.A00) || !C24750yX.areEqual(this.A02, c21237ADs.A02) || !C24750yX.areEqual(this.A03, c21237ADs.A03) || !C24750yX.areEqual(this.A04, c21237ADs.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC36310HNl
    public String getId() {
        return this.A05;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A04(this.A05, C2N6.A03(this.A01))))));
    }
}
