package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.GCs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34212GCs {
    public final C32968FgF A00;
    public final ImmutableList A01;
    public final ImmutableMap A02;
    public final String A03;
    public final boolean A04;

    public C34212GCs(G4F g4f) {
        ImmutableList immutableList = g4f.A01;
        C2N6.A07(immutableList, "blockListItems");
        this.A01 = immutableList;
        this.A00 = g4f.A00;
        ImmutableMap immutableMap = g4f.A02;
        C2N6.A07(immutableMap, "inProgressStateMap");
        this.A02 = immutableMap;
        this.A04 = g4f.A04;
        String str = g4f.A03;
        C2N6.A07(str, "pageTitle");
        this.A03 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34212GCs) {
                C34212GCs c34212GCs = (C34212GCs) obj;
                if (!C24750yX.areEqual(this.A01, c34212GCs.A01) || !C24750yX.areEqual(this.A00, c34212GCs.A00) || !C24750yX.areEqual(this.A02, c34212GCs.A02) || this.A04 != c34212GCs.A04 || !C24750yX.areEqual(this.A03, c34212GCs.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01))), this.A04));
    }
}
