package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.IFa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38290IFa extends C0JW implements InterfaceC44090Kqv {
    public CallerContext A00;
    public EnumC39734Iu3 A01;
    public InterfaceC44241KtN A02;
    public String A03;
    public String A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38290IFa) {
                C38290IFa c38290IFa = (C38290IFa) obj;
                if (!C24750yX.areEqual(this.A04, c38290IFa.A04) || !C24750yX.areEqual(this.A03, c38290IFa.A03) || !C24750yX.areEqual(this.A00, c38290IFa.A00) || this.A01 != c38290IFa.A01 || this.A05 != c38290IFa.A05 || !C24750yX.areEqual(this.A02, c38290IFa.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04)))), this.A05) + AnonymousClass001.A00(this.A02);
    }
}
