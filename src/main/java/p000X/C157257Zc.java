package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C157257Zc {
    public int A00;
    public int A01;
    public Uri A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public C157257Zc(Uri uri, String str, String str2, String str3, String str4, int i, int i2) {
        this.A02 = uri;
        this.A06 = str4;
        this.A05 = str3;
        this.A01 = i2;
        this.A00 = i;
        this.A04 = str2;
        this.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C157257Zc) {
                C157257Zc c157257Zc = (C157257Zc) obj;
                if (!this.A02.equals(c157257Zc.A02) || !AbstractC57752iI.A00(this.A06, c157257Zc.A06) || !AbstractC57752iI.A00(this.A05, c157257Zc.A05) || this.A01 != c157257Zc.A01 || this.A00 != c157257Zc.A00 || !AbstractC57752iI.A00(this.A04, c157257Zc.A04) || !AbstractC57752iI.A00(this.A03, c157257Zc.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((C18N.A06(this.A02) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A05)) * 31) + this.A01) * 31) + this.A00) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A03);
    }
}
