package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Byx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25583Byx extends AbstractC64162vT {

    @Comparable(type = 13)
    public EB8 A00;

    @Comparable(type = 13)
    public AtomicBoolean A01;

    @Comparable(type = 3)
    public boolean A02;

    @Comparable(type = 3)
    public boolean A03;

    @Comparable(type = 3)
    public boolean A04;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A04 = AbstractC165617oR.A1b(objArr, 0);
            return;
        }
        if (i == 1) {
            EB8 eb8 = this.A00;
            EB8 eb82 = (EB8) objArr[0];
            C24750yX.A0G(eb82, 1);
            if (!eb82.equals(eb8)) {
                eb8 = eb82;
            }
            this.A00 = eb8;
            return;
        }
        if (i == 2) {
            Boolean boolValueOf = Boolean.valueOf(this.A02);
            Boolean bool = (Boolean) objArr[0];
            if (!C24750yX.areEqual(bool, boolValueOf)) {
                boolValueOf = bool;
            }
            this.A02 = boolValueOf.booleanValue();
            return;
        }
        if (i == 3) {
            Boolean boolValueOf2 = Boolean.valueOf(this.A03);
            Boolean bool2 = (Boolean) objArr[0];
            if (!C24750yX.areEqual(bool2, boolValueOf2)) {
                boolValueOf2 = bool2;
            }
            this.A03 = boolValueOf2.booleanValue();
        }
    }
}
