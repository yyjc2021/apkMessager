package p000X;

import com.facebook.user.model.UserKey;

/* renamed from: X.BVw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23976BVw extends C0JW implements InterfaceC30048E6l {
    public EnumC81763qp A00;
    public BQ3 A01;
    public UserKey A02;
    public InterfaceC78183kB A03;
    public CharSequence A04;
    public CharSequence A05;
    public Double A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23976BVw) {
                C23976BVw c23976BVw = (C23976BVw) obj;
                if (!C24750yX.areEqual(this.A02, c23976BVw.A02) || !C24750yX.areEqual(this.A05, c23976BVw.A05) || !C24750yX.areEqual(this.A04, c23976BVw.A04) || !C24750yX.areEqual(this.A07, c23976BVw.A07) || !C24750yX.areEqual(this.A03, c23976BVw.A03) || !C24750yX.areEqual(this.A01, c23976BVw.A01) || this.A00 != c23976BVw.A00 || !C24750yX.areEqual(this.A06, c23976BVw.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A03, (((AnonymousClass002.A03(this.A05, C18N.A06(this.A02)) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A06);
    }
}
