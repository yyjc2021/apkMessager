package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class BVv extends C0JW implements InterfaceC30048E6l {
    public EnumC81763qp A00;
    public ThreadKey A01;
    public InterfaceC78183kB A02;
    public CharSequence A03;
    public CharSequence A04;
    public Double A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVv) {
                BVv bVv = (BVv) obj;
                if (!C24750yX.areEqual(this.A01, bVv.A01) || !C24750yX.areEqual(this.A04, bVv.A04) || !C24750yX.areEqual(this.A03, bVv.A03) || !C24750yX.areEqual(this.A06, bVv.A06) || !C24750yX.areEqual(this.A02, bVv.A02) || this.A00 != bVv.A00 || !C24750yX.areEqual(this.A05, bVv.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A02, (((AnonymousClass002.A03(this.A04, C18N.A06(this.A01)) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A05);
    }
}
