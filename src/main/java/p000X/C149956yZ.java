package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.6yZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149956yZ extends C0JW implements InterfaceC21909AcT {
    public BTI A00;
    public EnumC198289Yj A01;
    public String A02 = null;
    public String A03;
    public String A04;

    @NeverInline
    public C149956yZ(BTI bti, EnumC198289Yj enumC198289Yj, String str, String str2) {
        this.A04 = str;
        this.A03 = str2;
        this.A00 = bti;
        this.A01 = enumC198289Yj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C149956yZ) {
                C149956yZ c149956yZ = (C149956yZ) obj;
                if (!C24750yX.areEqual(this.A04, c149956yZ.A04) || !C24750yX.areEqual(this.A03, c149956yZ.A03) || !C24750yX.areEqual(this.A02, c149956yZ.A02) || !C24750yX.areEqual(this.A00, c149956yZ.A00) || this.A01 != c149956yZ.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, (((((AbstractC93734aB.A03(this.A04) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A02(this.A00)) * 31);
    }
}
