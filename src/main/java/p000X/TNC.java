package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes11.dex */
public final class TNC {
    public Integer A01 = C0RG.A00;
    public SZG A00 = null;

    @Deprecated
    public TNC() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static boolean A00(TN2 tn2, TNC tnc) {
        boolean zA1T = C18O.A1T(tnc.A01());
        int iIntValue = tnc.A01.intValue();
        if (iIntValue != 2 && iIntValue != 3) {
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    throw AnonymousClass001.A0M(" is not a valid location", AbstractC44811L6q.A0o(tn2));
                }
                if (!zA1T || !tn2.A02) {
                }
            }
            return true;
        }
        return false;
    }

    @Deprecated
    public int A01() {
        SZG szg = this.A00;
        if (szg == null) {
            return 0;
        }
        return ((SAj) szg).A05.size();
    }

    @Deprecated
    public TN2 A02() {
        SZG szg = this.A00;
        if (szg == null) {
            return TN2.A03;
        }
        ImmutableList immutableList = ((SAj) szg).A04;
        return !immutableList.isEmpty() ? ((SgC) C18N.A0p(immutableList)).A01 : TN2.A05;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public TN2 A03() {
        SZG szg = this.A00;
        if (szg == null) {
            return TN2.A04;
        }
        ImmutableList immutableList = ((SAj) szg).A04;
        int size = immutableList.size();
        return size > 0 ? ((SgC) immutableList.get(size - 1)).A02 : TN2.A05;
    }

    @Deprecated
    public Object A04(int i) {
        Preconditions.checkElementIndex(i, A01());
        ImmutableList immutableList = ((SAj) this.A00).A05;
        Preconditions.checkElementIndex(i, immutableList.size());
        return immutableList.get(i);
    }
}
