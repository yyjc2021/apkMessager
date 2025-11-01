package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Eru, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31751Eru extends C0JW {
    public int A00;
    public ImmutableList A01;
    public boolean A03 = false;
    public boolean A02 = false;

    public C31751Eru(ImmutableList immutableList, int i) {
        this.A00 = i;
        this.A01 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31751Eru) {
                C31751Eru c31751Eru = (C31751Eru) obj;
                if (this.A00 != c31751Eru.A00 || !C24750yX.areEqual(this.A01, c31751Eru.A01) || this.A03 != c31751Eru.A03 || this.A02 != c31751Eru.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, this.A00 * 31), this.A03) + AbstractC56782gY.A02(this.A02);
    }
}
