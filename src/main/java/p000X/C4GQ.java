package p000X;

import android.util.SparseIntArray;

/* renamed from: X.4GQ */
/* loaded from: classes3.dex */
public abstract class C4GQ extends AbstractC89634Gc {
    public final int[] A00;

    public C4GQ(AnonymousClass456 anonymousClass456, C2AW c2aw, InterfaceC876946j interfaceC876946j) {
        super(anonymousClass456, c2aw, interfaceC876946j);
        SparseIntArray sparseIntArray = c2aw.A02;
        this.A00 = new int[sparseIntArray.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.A00;
            if (i >= iArr.length) {
                this.A01.CmS(this);
                return;
            } else {
                iArr[i] = sparseIntArray.keyAt(i);
                i++;
            }
        }
    }

    @Override // p000X.AbstractC89634Gc
    public int A01(int i) {
        if (i <= 0) {
            throw new C4YH(AnonymousClass001.A0Z(Integer.valueOf(i), "Invalid size: ", AnonymousClass001.A0k()));
        }
        for (int i2 : this.A00) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ boolean A06(Object obj) {
        C4JE c4je = (C4JE) obj;
        if (c4je != null) {
            return !c4je.isClosed();
        }
        C0CO.A02(c4je);
        throw C0RU.createAndThrow();
    }
}
