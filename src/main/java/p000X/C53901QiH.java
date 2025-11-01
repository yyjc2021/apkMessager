package p000X;

import android.graphics.Bitmap;
import android.util.SparseIntArray;

/* renamed from: X.QiH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53901QiH {
    public int A00;
    public int A01;
    public int A02;
    public int A03 = 3553;
    public int A04;
    public Bitmap A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final SparseIntArray A0A;

    public C53901QiH() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.A0A = sparseIntArray;
        sparseIntArray.put(10241, 9729);
        sparseIntArray.put(10240, 9729);
        sparseIntArray.put(10242, 33071);
        sparseIntArray.put(10243, 33071);
        this.A01 = -1;
        this.A09 = false;
        this.A07 = false;
        this.A06 = false;
    }

    public static QPw A00() {
        C53901QiH c53901QiH = new C53901QiH();
        c53901QiH.A03 = 36197;
        return new QPw(c53901QiH);
    }

    public static void A01(C53901QiH c53901QiH) {
        c53901QiH.A02(10241, 9729);
        c53901QiH.A02(10240, 9729);
        c53901QiH.A02(10242, 33071);
        c53901QiH.A02(10243, 33071);
    }

    public void A02(int i, int i2) {
        this.A0A.put(i, i2);
    }
}
