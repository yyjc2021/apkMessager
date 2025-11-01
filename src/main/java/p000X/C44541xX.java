package p000X;

import android.util.SparseArray;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: X.1xX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44541xX implements C49O {
    public final C44531xW A04;
    public final C49O A05;
    public final SparseArray A03 = new SparseArray();
    public int A02 = Integer.MAX_VALUE;
    public int A01 = -1;
    public int A00 = -1;

    public C44541xX(C44531xW c44531xW, C49O c49o) {
        this.A05 = c49o;
        this.A04 = c44531xW;
    }

    public static ArrayList A00(SparseArray sparseArray, int i, int i2) {
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = i; i3 < i + i2; i3++) {
            Object obj = sparseArray.get(i3);
            if (obj == null) {
                throw AnonymousClass001.A0P(String.format(Locale.US, "Index %d does not have a corresponding renderInfo", AnonymousClass001.A1Z(i3)));
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public void A01() {
        int i = this.A02;
        if (i != Integer.MAX_VALUE) {
            if (i == 1) {
                int i2 = this.A01;
                int i3 = this.A00;
                SparseArray sparseArray = this.A03;
                ArrayList arrayListA00 = A00(sparseArray, i2, i3);
                if (i3 > 1) {
                    this.A05.BUJ(arrayListA00, i2, i3);
                } else {
                    this.A05.BUG((C4Ln) sparseArray.get(i2), i2);
                }
            } else if (i == 2) {
                int i4 = this.A01;
                int i5 = this.A00;
                SparseArray sparseArray2 = this.A03;
                ArrayList arrayListA002 = A00(sparseArray2, i4, i5);
                if (i5 > 1) {
                    this.A05.DIv(arrayListA002, i4, i5);
                } else {
                    this.A05.DHU((C4Ln) sparseArray2.get(i4), i4);
                }
            } else if (i == 3) {
                int i6 = this.A00;
                C49O c49o = this.A05;
                int i7 = this.A01;
                if (i6 > 1) {
                    c49o.ANe(i7, i6);
                } else {
                    c49o.ANU(i7);
                }
            }
            this.A02 = Integer.MAX_VALUE;
            this.A03.clear();
        }
    }

    @Override // p000X.C49O
    public void AET(C3AL c3al) {
        this.A05.AET(c3al);
    }

    @Override // p000X.C49O
    public void ANU(int i) {
        int i2;
        if (this.A02 == 3 && (i2 = this.A01) >= i && i2 <= i + 1) {
            this.A00++;
            this.A01 = i;
        } else {
            A01();
            this.A01 = i;
            this.A00 = 1;
            this.A02 = 3;
        }
    }

    @Override // p000X.C49O
    @NeverInline
    public void ANe(int i, int i2) {
        A01();
        this.A05.ANe(i, i2);
    }

    @Override // p000X.C49O
    public void BUG(C4Ln c4Ln, int i) {
        int i2;
        int i3;
        int i4;
        if (this.A02 != 1 || i < (i2 = this.A01) || i > (i4 = i2 + (i3 = this.A00)) || i < i4) {
            A01();
            this.A01 = i;
            this.A00 = 1;
            this.A02 = 1;
        } else {
            this.A00 = i3 + 1;
            this.A01 = Math.min(i, i2);
        }
        this.A03.put(i, c4Ln);
    }

    @Override // p000X.C49O
    public void BUJ(List list, int i, int i2) {
        A01();
        this.A05.BUJ(list, i, i2);
    }

    @Override // p000X.C49O
    @NeverInline
    public void Bkb(int i, int i2) {
        A01();
        this.A05.Bkb(i, i2);
    }

    @Override // p000X.C49O
    public void Blj(InterfaceC90624Kt interfaceC90624Kt, boolean z) {
        this.A05.Blj(interfaceC90624Kt, z);
    }

    @Override // p000X.C49O
    public void CrK(int i, int i2) {
        this.A05.CrK(i, i2);
    }

    @Override // p000X.C49O
    public void CrL() {
        this.A05.CrL();
    }

    @Override // p000X.C49O
    public void Cra(Integer num, int i, int i2) {
        this.A05.Cra(num, i, i2);
    }

    @Override // p000X.C49O
    public void Crb(Integer num, Object obj) {
        this.A05.Crb(num, obj);
    }

    @Override // p000X.C49O
    public boolean DEB() {
        return this.A05.DEB();
    }

    @Override // p000X.C49O
    public void DHU(C4Ln c4Ln, int i) {
        int i2;
        int i3;
        int i4;
        if (this.A02 != 2 || i > (i3 = (i2 = this.A01) + this.A00) || (i4 = i + 1) < i2) {
            A01();
            this.A01 = i;
            this.A00 = 1;
            this.A02 = 2;
        } else {
            int iMin = Math.min(i, i2);
            this.A01 = iMin;
            this.A00 = Math.max(i3, i4) - iMin;
        }
        this.A03.put(i, c4Ln);
    }

    @Override // p000X.C49O
    public void DIv(List list, int i, int i2) {
        A01();
        this.A05.DIv(list, i, i2);
    }
}
