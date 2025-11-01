package p000X;

import android.util.Pair;
import java.util.List;
import java.util.Set;

/* renamed from: X.23n */
/* loaded from: classes2.dex */
public final class C466623n implements C4D3 {
    public C20H A00;
    public boolean A01;
    public C4BD A02;
    public List A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final C466223j A07;
    public final C2G5 A08;
    public final Set A09;
    public final boolean A0A;
    public final boolean A0B;

    public C466623n(C466223j c466223j, C2G5 c2g5, C4BD c4bd, C20H c20h, Set set, int i, int i2, int i3, boolean z, boolean z2) {
        boolean z3;
        this.A06 = i;
        this.A07 = c466223j;
        this.A04 = i2;
        this.A05 = i3;
        this.A0B = z;
        this.A08 = c2g5;
        this.A0A = z2;
        this.A09 = set;
        this.A00 = c20h;
        this.A02 = c4bd;
        if (c4bd != null) {
            z3 = false;
            if (c4bd.A01.get() == 0) {
                z3 = true;
            }
        } else {
            z3 = false;
        }
        this.A01 = z3;
    }

    public final boolean A00() {
        C4BD c4bd;
        return this.A01 && !AbstractC42311tU.A01() && (c4bd = this.A02) != null && c4bd.A01.get() == 1;
    }

    @Override // p000X.C4D3
    public C466223j Acy() {
        return this.A07;
    }

    @Override // p000X.C4D3
    public List Amr() {
        return this.A03;
    }

    @Override // p000X.C4D3
    public int Avs() {
        return this.A04;
    }

    @Override // p000X.C4D3
    public int BBE() {
        return this.A05;
    }

    @Override // p000X.C4D3
    public int BL1() {
        return this.A06;
    }

    @Override // p000X.C4D3
    public C20H BL3() {
        return this.A00;
    }

    @Override // p000X.C4D3
    public boolean BUy() {
        return this.A0B;
    }

    @Override // p000X.C4D3
    public boolean BXu() {
        C4BD c4bd = this.A02;
        return c4bd != null && c4bd.A08;
    }

    @Override // p000X.C4D3
    public void ClP(C89744Gn c89744Gn, String str) {
        C24750yX.A0I(str, c89744Gn);
        List listA0t = this.A03;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
        }
        this.A03 = listA0t;
        listA0t.add(new Pair(str, c89744Gn));
    }
}
