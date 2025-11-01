package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gfr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34817Gfr implements HRQ {
    public ImmutableList A00;
    public String A01;

    public C34817Gfr(ImmutableList immutableList, String str) {
        this.A01 = str;
        C2N6.A07(immutableList, "sections");
        this.A00 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34817Gfr) {
                C34817Gfr c34817Gfr = (C34817Gfr) obj;
                if (!C24750yX.areEqual(this.A01, c34817Gfr.A01) || !C24750yX.areEqual(this.A00, c34817Gfr.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }
}
