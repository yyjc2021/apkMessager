package p000X;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6LC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6LC extends S0S {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final SparseArray A0E;
    public final SparseBooleanArray A0F;

    public C6LC(C6LA c6la) {
        S0S.A02(this, c6la);
        this.A0C = c6la.A0E;
        this.A06 = c6la.A08;
        this.A07 = c6la.A09;
        this.A05 = c6la.A07;
        this.A09 = c6la.A0B;
        this.A02 = c6la.A04;
        this.A03 = c6la.A05;
        this.A00 = c6la.A02;
        this.A01 = c6la.A03;
        this.A08 = c6la.A0A;
        this.A0B = c6la.A0D;
        this.A0D = c6la.A0F;
        this.A04 = c6la.A06;
        this.A0A = c6la.A0C;
        SparseArray sparseArray = c6la.A00;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.A0E = sparseArray2;
        this.A0F = c6la.A01.clone();
    }

    public static void A00(C6LC c6lc) {
        c6lc.A0C = true;
        c6lc.A06 = false;
        c6lc.A07 = true;
        c6lc.A05 = false;
        c6lc.A09 = true;
        c6lc.A02 = false;
        c6lc.A03 = false;
        c6lc.A00 = false;
        c6lc.A01 = false;
        c6lc.A08 = true;
        c6lc.A0B = true;
        c6lc.A0D = false;
        c6lc.A04 = true;
        c6lc.A0A = false;
    }

    @Override // p000X.S0S
    public /* bridge */ /* synthetic */ void A03(int i) {
        super.A03(i);
    }

    @Override // p000X.S0S
    public /* bridge */ /* synthetic */ void A04(Set set) {
        super.A04(set);
    }

    @Override // p000X.S0S
    public /* bridge */ /* synthetic */ void A05(String[] strArr) {
        super.A05(strArr);
    }

    @Override // p000X.S0S
    public /* bridge */ /* synthetic */ void A06(String[] strArr) {
        super.A06(strArr);
    }

    public void A07(int i, boolean z) {
        SparseBooleanArray sparseBooleanArray = this.A0F;
        if (sparseBooleanArray.get(i) != z) {
            if (z) {
                sparseBooleanArray.put(i, true);
            } else {
                sparseBooleanArray.delete(i);
            }
        }
    }

    public void A08(String str) {
        A05(str == null ? new String[0] : new String[]{str});
    }

    public void A09(String str) {
        A06(str == null ? new String[0] : new String[]{str});
    }

    public C6LC(Context context) {
        this.A0E = new SparseArray();
        this.A0F = new SparseBooleanArray();
        A00(this);
    }

    @Deprecated
    public C6LC() {
        this.A0E = new SparseArray();
        this.A0F = new SparseBooleanArray();
        A00(this);
    }
}
