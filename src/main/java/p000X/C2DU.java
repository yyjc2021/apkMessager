package p000X;

import android.util.SparseIntArray;

/* renamed from: X.2DU, reason: invalid class name */
/* loaded from: classes2.dex */
public class C2DU extends AbstractC89634Gc implements C4F3 {
    public final int[] A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2DU(AnonymousClass456 anonymousClass456, C2AW c2aw, InterfaceC876946j interfaceC876946j) {
        super(anonymousClass456, c2aw, interfaceC876946j);
        C24750yX.A0G(anonymousClass456, 1);
        C24750yX.A0G(c2aw, 2);
        C24750yX.A0G(interfaceC876946j, 3);
        SparseIntArray sparseIntArray = c2aw.A02;
        this.A00 = new int[sparseIntArray.size()];
        int size = sparseIntArray.size();
        for (int i = 0; i < size; i++) {
            this.A00[i] = sparseIntArray.keyAt(i);
        }
        this.A01.CmS(this);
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
    public /* bridge */ /* synthetic */ int A02(Object obj) {
        byte[] bArr = (byte[]) obj;
        C24750yX.A0G(bArr, 0);
        return bArr.length;
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ Object A03(int i) {
        return new byte[i];
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ void A05(Object obj) {
    }
}
